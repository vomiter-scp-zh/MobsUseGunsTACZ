package com.vomiter.mobstacz.mixin.client;

import com.vomiter.mobstacz.client.animation.IGunPoseModelAccess;
import net.minecraft.client.model.IllagerModel;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;


@Mixin(IllagerModel.class)
public abstract class IllagerModelGunPoseAccessMixin implements IGunPoseModelAccess {
    @Shadow @Final private ModelPart head;
    @Shadow @Final private ModelPart rightArm;
    @Shadow @Final private ModelPart leftArm;
    @Shadow @Final private ModelPart root;

    @Override
    public ModelPart mtacz$getHead() {
        return head;
    }

    @Override
    public ModelPart mtacz$getBody() {
        return root.getChild("body");
    }

    @Override
    public ModelPart mtacz$getRightArm() {
        return rightArm;
    }

    @Override
    public ModelPart mtacz$getLeftArm() {
        return leftArm;
    }
}