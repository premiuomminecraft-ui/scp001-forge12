package com.example.gateguardian.client;

import com.example.gateguardian.GateGuardianEntity;
import com.example.gateguardian.GateGuardianMod;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Corpo del Guardiano.
 *
 * Ogni parte dichiara il proprio "padre" e la propria posizione nello spazio:
 * e' questa gerarchia che tiene le braccia ai lati e l'aureola sopra la testa.
 */
public class GateGuardianModel extends HierarchicalModel<GateGuardianEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            new ResourceLocation(GateGuardianMod.MODID, "gate_guardian"), "main");

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart halo;
    private final ModelPart torso;
    private final ModelPart hips;
    private final ModelPart robe;
    public final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightForearm;
    private final ModelPart leftForearm;

    public GateGuardianModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.halo = head.getChild("halo");
        this.torso = root.getChild("torso");
        this.hips = torso.getChild("hips");
        this.robe = hips.getChild("robe");
        this.rightArm = torso.getChild("right_arm");
        this.leftArm = torso.getChild("left_arm");
        this.rightForearm = rightArm.getChild("right_forearm");
        this.leftForearm = leftArm.getChild("left_forearm");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.5F, -9, -4.5F, 9, 9, 9)
                .texOffs(0, 72).addBox(-5, -10, -5, 10, 2, 10)
                .texOffs(0, 72).addBox(-3.5F, -5.5F, -5.2F, 2.5F, 1.5F, 1)
                .texOffs(0, 72).addBox(1, -5.5F, -5.2F, 2.5F, 1.5F, 1),
                PartPose.offset(0, -4, 0));
        head.addOrReplaceChild("halo", CubeListBuilder.create()
                .texOffs(0, 104).addBox(-6, -1.5F, -6, 12, 1.5F, 12),
                PartPose.offset(0, -12.5F, 0));

        PartDefinition torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5, 0, -3, 10, 13, 6)
                .texOffs(0, 72).addBox(-6, 2, -3.5F, 12, 6, 7)
                .texOffs(0, 72).addBox(-6.5F, 8, -3.5F, 13, 3, 7),
                PartPose.offset(0, -4, 0));

        PartDefinition hips = torso.addOrReplaceChild("hips", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5, 0, -3, 10, 5, 6),
                PartPose.offset(0, 13, 0));
        hips.addOrReplaceChild("robe", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-7, 0, -4, 14, 20, 8)
                .texOffs(0, 72).addBox(-2, 0, -4.4F, 4, 18, 1),
                PartPose.offset(0, 0, 0));

        PartDefinition right = torso.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-2, 0, -2.5F, 5, 11, 5)
                .texOffs(0, 72).addBox(-2.5F, -1, -3, 6, 4, 6),
                PartPose.offset(-6, 1, 0));
        right.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-2, 0, -2.5F, 4, 11, 4)
                .texOffs(0, 72).addBox(-2.5F, 10, -3, 5, 2, 5),
                PartPose.offset(-0.5F, 11, 0));

        PartDefinition left = torso.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-3, 0, -2.5F, 5, 11, 5)
                .texOffs(0, 72).addBox(-3.5F, -1, -3, 6, 4, 6),
                PartPose.offset(6, 1, 0));
        left.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-2, 0, -2.5F, 4, 11, 4)
                .texOffs(0, 72).addBox(-2.5F, 10, -3, 5, 2, 5),
                PartPose.offset(0.5F, 11, 0));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(GateGuardianEntity entity, float limbSwing, float limbAmount,
                          float age, float headYaw, float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float breath = Mth.sin(age * 0.06F);
        head.yRot = headYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD + breath * 0.02F;
        halo.yRot = age * 0.02F;

        rightArm.xRot = -0.6F + breath * 0.03F;
        rightArm.yRot = 0.25F;
        rightArm.zRot = -0.08F;
        rightForearm.xRot = -1.05F;
        leftArm.xRot = breath * 0.05F - 0.1F;
        leftArm.zRot = 0.1F;
        leftForearm.xRot = -0.15F;
        robe.xRot = Mth.sin(age * 0.05F) * 0.03F;

        float t = entity.attackTime + (age - entity.tickCount);
        switch (entity.getAttack()) {
            case GateGuardianEntity.AWAKENING:
                float open = WingAnim.smooth(t, 0F, GateGuardianEntity.AWAKEN_END);
                head.xRot = -0.55F * open;
                rightArm.zRot = -0.9F * open;
                leftArm.zRot = 0.9F * open;
                rightForearm.xRot = -0.6F * open;
                torso.xRot = -0.08F * open;
                break;
            case GateGuardianEntity.SWEEP:
                float raise = WingAnim.smooth(t, 0F, 11F);
                float hit = WingAnim.smooth(t, 12F, 17F);
                rightArm.xRot = Mth.lerp(hit, Mth.lerp(raise, -0.6F, -2.5F), -0.7F);
                rightArm.yRot = Mth.lerp(hit, 0.25F + raise * 0.7F, -0.95F);
                torso.yRot = rightArm.yRot * 0.3F;
                if (entity.getPhase() >= 2 && t > 19F) {
                    rightArm.yRot = Mth.lerp(WingAnim.smooth(t, 20F, 26F), -0.95F, 1F);
                    rightArm.xRot = -1.35F;
                }
                break;
            case GateGuardianEntity.CLEAVE:
                float up = WingAnim.smooth(t, 0F, 18F);
                float down = WingAnim.smooth(t, 18F, 22F);
                rightArm.xRot = Mth.lerp(down, Mth.lerp(up, -0.6F, -2.9F), 0.35F);
                rightForearm.xRot = -1.05F + up * 0.8F - down * 1.2F;
                head.xRot = 0.45F * down;
                break;
            case GateGuardianEntity.DASH:
                rightArm.xRot = Mth.lerp(WingAnim.smooth(t, 16F, 21F), 0.9F, -0.8F);
                leftArm.xRot = 0.85F;
                robe.xRot = 0.9F * WingAnim.smooth(t, 16F, 22F);
                torso.xRot = 0.35F;
                break;
            case GateGuardianEntity.PILLARS:
                leftArm.xRot = -2.9F * WingAnim.smooth(t, 0F, 14F);
                leftArm.zRot = 0.5F;
                head.xRot = -0.45F;
                break;
            case GateGuardianEntity.DIVINE_JUDGMENT:
            case GateGuardianEntity.WRATH_OF_EDEN:
                float spread = WingAnim.smooth(t, 0F, 30F);
                rightArm.zRot = -0.9F - 0.6F * spread;
                leftArm.zRot = 0.9F + 0.6F * spread;
                rightArm.xRot = Mth.lerp(spread, -0.6F, 0.25F);
                leftArm.xRot = Mth.lerp(spread, -0.1F, 0.25F);
                head.xRot = -0.6F * spread;
                torso.xRot = -0.12F * spread;
                break;
            case GateGuardianEntity.TRANSITION:
                float morph = WingAnim.smooth(t, 0F, 60F);
                rightArm.xRot = Mth.lerp(morph, -0.6F, -1.4F);
                leftArm.xRot = Mth.lerp(morph, -0.1F, -1.4F);
                rightArm.zRot = -0.9F - 0.9F * morph;
                leftArm.zRot = 0.9F + 0.9F * morph;
                head.xRot = Mth.lerp(morph, 0F, 0.7F);
                torso.xRot = 0.25F * morph;
                break;
            default:
                break;
        }

        if (entity.getPhase() == 3) {
            float wrath = Mth.sin(age * 0.12F) * 0.04F;
            torso.xRot += wrath;
            rightArm.xRot += wrath * 0.5F;
        }

        if (entity.deathTime > 0) {
            float faded = WingAnim.smooth(entity.deathTime, 0F, 45F);
            rightArm.zRot = -0.9F - 0.8F * faded;
            leftArm.zRot = 0.9F + 0.8F * faded;
            head.xRot = -0.75F * faded;
            torso.xRot = -0.18F * faded;
        }
    }
}
