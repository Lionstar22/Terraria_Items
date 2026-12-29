package me.carson.terrariaItems.projectilesFolder;

import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import me.carson.terrariaItems.debuffsFolder.DebuffManager;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.damage.DamageSource;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.*;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

public abstract class BoomerangProjectile {

    protected final Plugin plugin;
    protected final int damage;
    protected final int boomerangs;
    protected final int duration;
    protected final double speed;
    protected final String texture;
    protected final String id;
    protected final int bounces;
    protected final Particle.DustOptions particle;
    protected final double homingDistance;
    public final DebuffManager debuffManager=DebuffManager.getInstance();
    private static final HashMap<UUID, ArrayList<ItemDisplay>> boomerangMap = new HashMap<>();

    public BoomerangProjectile(Plugin plugin, int damage,double speed,int duration, int bounces,int boomerangs, double homingDistance, String texture, String id, Particle.DustOptions particle) {
        this.plugin = plugin;
        this.texture = texture;
        this.id = id;
        this.duration=duration;
        this.damage=damage;
        this.boomerangs=boomerangs;
        this.speed=speed;
        this.bounces = bounces;
        this.particle = particle;
        this.homingDistance=homingDistance;
    }

    public Boolean createBoomerang(Player player) {
        if(!canAddBoomerang(player)){return false;}
        Location loc = player.getEyeLocation();
        loc.add(loc.getDirection().normalize().multiply(0.3));

        Vector dir = player.getEyeLocation().getDirection();

        dir.normalize().multiply(speed);

        loc.setDirection(dir);

        ItemDisplay proj = (ItemDisplay) player.getWorld().spawnEntity(loc, EntityType.ITEM_DISPLAY);

        ItemStack item = new ItemStack(Material.IRON_NUGGET);
        ItemMeta meta = item.getItemMeta();
        meta.setItemModel(new NamespacedKey("terraria", texture));
        item.setItemMeta(meta);

        proj.setItemStack(item);
        proj.setItemDisplayTransform(ItemDisplay.ItemDisplayTransform.HEAD);
        NamespacedKey key = new NamespacedKey(plugin, id);
        proj.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, 1);
        proj.setInterpolationDuration(0);
        proj.setTeleportDuration(2);
        proj.setInterpolationDelay(-1);
        faceDirection(proj, dir);
        addBoomerang(player,proj);
        moveBoomerangForward(player, proj, dir);
        return true;
    }

    public void moveBoomerangForward(Player player, ItemDisplay proj, Vector dir) {
        final int[] tick = {0};
        final Vector[] direction = {dir};
        final int[] blocksBounced = {0};
        ArrayList<Entity> hitEntities = new ArrayList<>();
        final float[] spinAngle = {0f};

        Bukkit.getScheduler().runTaskTimer(plugin, task -> {
            if (proj.isDead()) {
                task.cancel();
                return;
            }

            tick[0]++;
            if (tick[0] >= duration) {
                moveBoomerangBackwards(player, proj, direction[0]);
                task.cancel();
                return;
            }

            //block handling
            Location now = proj.getLocation();
            Location next = now.clone().add(direction[0]);
            float dist = (float) now.distance(next);

            RayTraceResult result = player.getWorld().rayTrace(now, direction[0], dist, FluidCollisionMode.NEVER, true, 0.3, e -> (e.getType() != proj.getType()) && (e != player) && !(hitEntities.contains(e)));
            if (result != null) {
                if (result.getHitBlock() != null) {
                    if(!result.getHitBlock().isPassable() && result.getHitBlockFace()!=null){
                        hitBlockEffect(result.getHitBlock());
                        if(blocksBounced[0]>=bounces){
                            moveBoomerangBackwards(player, proj, direction[0]);
                            task.cancel();
                            return;
                        }else{
                            blocksBounced[0]++;
                            direction[0] =bounce(direction[0],result.getHitBlockFace());
                            next = now.clone().add(direction[0]);
                            hitEntities.clear();
                        }
                    }
                }
                if (result.getHitEntity() != null) {
                    if (result.getHitEntity() instanceof LivingEntity target) {
                        if (target.getType() != EntityType.PLAYER) {
                            target.setNoDamageTicks(0);
                        }
                        DamageSource source = DamageSource.builder(DamageType.PLAYER_ATTACK).withCausingEntity(player).withDirectEntity(player).build();
                        target.damage((damage), source);
                        hitEntityEffect(target, player);
                        hitEntities.add(target);
                        moveBoomerangBackwards(player, proj, direction[0]);
                        task.cancel();
                        return;
                    }
                }
            }
            Vector norm = direction[0].clone().normalize();
            float yaw = (float) Math.toDegrees(Math.atan2(-norm.getX(), norm.getZ()));
            float pitch = (float) Math.toDegrees(Math.asin(-norm.getY()));
            next.setYaw(yaw);
            next.setPitch(pitch);
            spinProjectile(proj,spinAngle,20);
            proj.teleport(next);

            if (particle != null&&tick[0]>2) {
                proj.getWorld().spawnParticle(Particle.DUST, now, 1, 0, 0, 0, 0,particle);
            }
        }, 1L, 1L);
    }

    private void moveBoomerangBackwards(Player player, ItemDisplay proj, Vector dir) {
        final int[] tick = {0};
        final Vector[] direction = {dir};
        ArrayList<Entity> hitEntities = new ArrayList<>();
        final float[] spinAngle = {0f};

        Bukkit.getScheduler().runTaskTimer(plugin, task -> {
            if (proj.isDead()) {
                removeBoomerang(player, proj);
                task.cancel();
                return;
            }

            tick[0]++;
            if (tick[0] >= duration*2) {
                removeBoomerang(player, proj);
                task.cancel();
                return;
            }

            Location returnLoc = player.getEyeLocation();
            returnLoc.add(new Vector(0,-0.5,0));
            Vector right = returnLoc.getDirection().crossProduct(new Vector(0, 1, 0)).normalize();
            returnLoc.add(right.multiply(0.3));

            Vector toPlayer = returnLoc.toVector().subtract(proj.getLocation().toVector());
            direction[0] = toPlayer.normalize().multiply(direction[0].length());

            Location now = proj.getLocation();
            Location next = now.clone().add(direction[0]);
            float dist = (float) now.distance(next);

                RayTraceResult result = player.getWorld().rayTrace(now, direction[0], dist, FluidCollisionMode.NEVER, true, 0.3, e -> (e.getType() != proj.getType()) && !(hitEntities.contains(e)));
                if (result != null) {
                    if (result.getHitEntity() == player) {
                        removeBoomerang(player, proj);
                        task.cancel();
                        return;
                    }
                    if (result.getHitEntity() != null) {
                        if (result.getHitEntity() instanceof LivingEntity target) {
                            if (target.getType() != EntityType.PLAYER) {
                                target.setNoDamageTicks(0);
                            }
                            DamageSource source = DamageSource.builder(DamageType.PLAYER_ATTACK).withCausingEntity(player).withDirectEntity(player).build();
                            target.damage(damage, source);
                            hitEntityEffect(target, player);
                            hitEntities.add(target);
                        }
                    }
                }


            Vector norm = direction[0].clone().normalize();
            float yaw = (float) Math.toDegrees(Math.atan2(-norm.getX(), norm.getZ()));
            float pitch = (float) Math.toDegrees(Math.asin(-norm.getY()));
            next.setYaw(yaw);
            next.setPitch(pitch);
            spinProjectile(proj,spinAngle,20);
            proj.teleport(next);
        }, 1L, 1L);
    }

    private void addBoomerang(Player player, ItemDisplay itemDisplay){
        UUID uuid =player.getUniqueId();
        ArrayList<ItemDisplay> list=boomerangMap.get(uuid);
        if (list == null) {
            ArrayList<ItemDisplay> boomerangList= new ArrayList<>();
            boomerangList.add(itemDisplay);
            boomerangMap.put(uuid,boomerangList);
        }else{
            list.add(itemDisplay);
            boomerangMap.put(uuid,list);
        }
    }

    private Boolean canAddBoomerang(Player player){
        UUID uuid =player.getUniqueId();
        ArrayList<ItemDisplay> list=boomerangMap.get(uuid);
        return list==null|| list.isEmpty() || (list.size() < boomerangs);
    }

    public void removeBoomerang(Player player, ItemDisplay itemDisplay){
        UUID uuid= player.getUniqueId();
        ArrayList<ItemDisplay> list=boomerangMap.get(uuid);
        list.remove(itemDisplay);
        itemDisplay.remove();
        if(list.isEmpty()){
            boomerangMap.remove(uuid);
        }else {
            boomerangMap.put(uuid,list);
        }
    }

    public void faceDirection(ItemDisplay proj, Vector dir) {
        Vector norm = dir.clone().normalize();

        float yaw = (float) Math.toDegrees(Math.atan2(-norm.getX(), norm.getZ()));
        float pitch = (float) Math.toDegrees(Math.asin(-norm.getY()));

        Location loc = proj.getLocation();
        loc.setYaw(yaw);
        loc.setPitch(pitch);
        proj.teleport(loc);
    }

    public void spinProjectile(ItemDisplay proj, float[] spinAngle, float spinSpeed) {
        spinAngle[0] = (spinAngle[0] + spinSpeed) % 360f;
        double rad = Math.toRadians(spinAngle[0]);
        float cos = (float) Math.cos(rad);
        float sin = (float) Math.sin(rad);

        org.joml.Matrix4f spinMatrix = new org.joml.Matrix4f(
                cos, 0, -sin, 0,
                0, 1,    0, 0,
                sin, 0,  cos, 0,
                0, 0,    0, 1
        );

        proj.setTransformationMatrix(spinMatrix);
    }

    public Vector bounce(Vector currentDir, BlockFace face) {
        Vector v = currentDir.clone();
        switch (face) {
            case EAST, WEST   -> v.setX(-v.getX());
            case UP, DOWN     -> v.setY(-v.getY());
            case NORTH, SOUTH -> v.setZ(-v.getZ());
        }
        return v;
    }

    public abstract void hitEntityEffect(LivingEntity entity,Player player);

    public abstract void hitBlockEffect(Block block);

}
