package woowz.lib.survivaltools.constants;

import net.minecraft.world.entity.EntityAttachment;
import net.minecraft.world.entity.EntityAttachments;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;

import java.util.Map;

public class MPlayerPoses {
    public static float PLAYER_HEIGHT = 2f;
    public static float PLAYER_HEIGHT_CRAWL = 1.6f;
    public static float PLAYER_WIDTH = 0.4f;
    public static float PLAYER_EYEHEIGHT = 1.75f;
    public static float PLAYER_EYEHEIGHT_CRAWL = 1.45f;
    public static float PLAYER_EYEHEIGHT_LAY = PLAYER_WIDTH;
    public static Vec3 DEFAULT_VEHICLE_ATTACHMENT = new Vec3(0.0, 0.6, 0.0);
    public static EntityDimensions STANDING_DIMENSIONS = EntityDimensions.scalable(PLAYER_WIDTH, PLAYER_HEIGHT).withEyeHeight(PLAYER_EYEHEIGHT).withAttachments(EntityAttachments.builder().attach(EntityAttachment.VEHICLE, DEFAULT_VEHICLE_ATTACHMENT));
    public static EntityDimensions SLEEPING_DIMENSIONS = EntityDimensions.fixed(0.2F, 0.2F).withEyeHeight(0.2F);
    public static Map<Pose, EntityDimensions> POSES = Map.ofEntries(
            Map.entry(Pose.STANDING, STANDING_DIMENSIONS),
            Map.entry(Pose.SLEEPING, SLEEPING_DIMENSIONS),
            Map.entry(Pose.FALL_FLYING, EntityDimensions.scalable(PLAYER_WIDTH, PLAYER_WIDTH).withEyeHeight(PLAYER_EYEHEIGHT_LAY)),
            Map.entry(Pose.SWIMMING, EntityDimensions.scalable(PLAYER_WIDTH, PLAYER_WIDTH).withEyeHeight(PLAYER_EYEHEIGHT_LAY)),
            Map.entry(Pose.SPIN_ATTACK, EntityDimensions.scalable(PLAYER_WIDTH, PLAYER_WIDTH).withEyeHeight(PLAYER_EYEHEIGHT_LAY)),
            Map.entry(Pose.CROUCHING, EntityDimensions.scalable(PLAYER_WIDTH, PLAYER_HEIGHT_CRAWL).withEyeHeight(PLAYER_EYEHEIGHT_CRAWL).withAttachments(EntityAttachments.builder().attach(EntityAttachment.VEHICLE, DEFAULT_VEHICLE_ATTACHMENT))),
            Map.entry(Pose.DYING, EntityDimensions.fixed(0.2F, 0.2F).withEyeHeight(PLAYER_EYEHEIGHT))
    );
}
