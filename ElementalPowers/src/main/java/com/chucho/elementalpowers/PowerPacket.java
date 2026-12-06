package com.chucho.elementalpowers;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.LightningBoltEntity;
import net.minecraft.entity.projectile.SmallFireballEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.World;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.List;
import java.util.function.Supplier;

public class PowerPacket {
    private final int powerId;

    public PowerPacket(int powerId) {
        this.powerId = powerId;
    }

    public static void encode(PowerPacket packet, PacketBuffer buffer) {
        buffer.writeVarInt(packet.powerId);
    }

    public static PowerPacket decode(PacketBuffer buffer) {
        return new PowerPacket(buffer.readVarInt());
    }

    public static void handle(PowerPacket packet, Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayerEntity player = context.getSender();
            if (player != null && packet.powerId >= 0 && packet.powerId <= 5) {
                usePower(player, packet.powerId);
            }
        });
        context.setPacketHandled(true);
    }

    private static void usePower(ServerPlayerEntity player, int id) {
        World world = player.level;
        Vector3d look = player.getLookAngle();

        switch (id) {
            case 0: // Fire: launch a small fireball
                SmallFireballEntity fireball = new SmallFireballEntity(
                        world, player, look.x, look.y, look.z);
                fireball.setPos(player.getX() + look.x * 1.5D,
                        player.getEyeY() - 0.2D + look.y * 1.5D,
                        player.getZ() + look.z * 1.5D);
                world.addFreshEntity(fireball);
                break;

            case 1: // Ice: slow nearby creatures
                for (LivingEntity target : nearby(player, 6.0D)) {
                    target.addEffect(new EffectInstance(Effects.SLOWNESS, 160, 3));
                    target.addEffect(new EffectInstance(Effects.WEAKNESS, 100, 0));
                }
                break;

            case 2: // Lightning: strike the nearest creature in range
                LivingEntity nearest = null;
                double bestDistance = 10.0D * 10.0D;
                for (LivingEntity target : nearby(player, 10.0D)) {
                    double distance = player.distanceToSqr(target);
                    if (distance < bestDistance) {
                        nearest = target;
                        bestDistance = distance;
                    }
                }
                if (nearest != null) {
                    LightningBoltEntity bolt = new LightningBoltEntity(
                            world, nearest.getX(), nearest.getY(), nearest.getZ(), false);
                    world.addFreshEntity(bolt);
                }
                break;

            case 3: // Wind: push nearby creatures away
                for (LivingEntity target : nearby(player, 5.0D)) {
                    target.knockback(1.8F,
                            player.getX() - target.getX(),
                            player.getZ() - target.getZ());
                }
                break;

            case 4: // Shadow: damage and briefly blind nearby creatures
                for (LivingEntity target : nearby(player, 4.0D)) {
                    target.hurt(DamageSource.MAGIC, 4.0F);
                    target.addEffect(new EffectInstance(Effects.BLINDNESS, 80, 0));
                }
                break;

            case 5: // Teleport: short forward blink
                Vector3d destination = player.position().add(look.scale(5.0D));
                player.teleportTo(destination.x, destination.y, destination.z);
                break;

            default:
                break;
        }
    }

    private static List<LivingEntity> nearby(ServerPlayerEntity player, double radius) {
        AxisAlignedBB area = player.getBoundingBox().inflate(radius);
        return player.level.getEntitiesOfClass(LivingEntity.class, area,
                entity -> entity != player && entity.isAlive());
    }
}
