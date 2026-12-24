package com.gabid.ezaciancraft.client.renderer.models;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelTubePressureValve extends ModelBase {

    private static final float scaleModelRender = 0.0625f;

    public ModelRenderer shape1;
    public ModelRenderer shape2;
    public ModelRenderer shape5;
    public ModelRenderer shape5_1;
    public ModelRenderer shape3;
    public ModelRenderer shape3_1;
    public ModelRenderer shape3_2;
    public ModelRenderer shape3_3;
    public ModelRenderer lev;
    public ModelRenderer bar;

    public ModelTubePressureValve() {
        this.textureWidth = 64;
        this.textureHeight = 32;
        this.shape3_2 = new ModelRenderer(this, 0, 7);
        this.shape3_2.setRotationPoint(-5.0F, 16.0F, -2.0F);
        this.shape3_2.addBox(0.5F, 0.0F, 0.0F, 1, 2, 4, 0.0F);
        this.setRotateAngle(shape3_2, 0.7853981633974483F, 0.0F, 0.0F);
        this.shape5_1 = new ModelRenderer(this, 30, 0);
        this.shape5_1.setRotationPoint(-3.0F, 13.0F, -8.0F);
        this.shape5_1.addBox(0.0F, 0.0F, 0.0F, 6, 6, 1, 0.0F);
        this.shape3 = new ModelRenderer(this, 0, 7);
        this.shape3.setRotationPoint(4.0F, 16.0F, -2.0F);
        this.shape3.addBox(-0.5F, -0.1F, 0.0F, 1, 2, 4, 0.0F);
        this.setRotateAngle(shape3, 0.7853981633974483F, 0.0F, 0.0F);
        this.shape1 = new ModelRenderer(this, 0, 0);
        this.shape1.setRotationPoint(-4.0F, 12.0F, -7.0F);
        this.shape1.addBox(0.0F, 0.0F, 0.0F, 8, 8, 14, 0.0F);
        this.shape3_3 = new ModelRenderer(this, 0, 7);
        this.shape3_3.setRotationPoint(-5.0F, 16.0F, -2.0F);
        this.shape3_3.addBox(0.6F, -2.0F, 0.0F, 1, 2, 4, 0.0F);
        this.setRotateAngle(shape3_3, -0.7853981633974483F, 0.0F, 0.0F);
        this.shape3_1 = new ModelRenderer(this, 0, 7);
        this.shape3_1.setRotationPoint(4.0F, 16.0F, -2.0F);
        this.shape3_1.addBox(-0.6F, -2.1F, 0.0F, 1, 2, 4, 0.0F);
        this.setRotateAngle(shape3_1, -0.7853981633974483F, 0.0F, 0.0F);
        this.shape2 = new ModelRenderer(this, 0, 22);
        this.shape2.setRotationPoint(-3.0F, 20.0F, -3.0F);
        this.shape2.addBox(0.0F, 0.0F, 0.0F, 6, 1, 6, 0.0F);
        this.shape5 = new ModelRenderer(this, 0, 0);
        this.shape5.setRotationPoint(-3.0F, 13.0F, 7.0F);
        this.shape5.addBox(0.0F, 0.0F, 0.0F, 6, 6, 1, 0.0F);
        this.lev = new ModelRenderer(this, 0, 24);
        this.lev.setRotationPoint(0.0F, 24.0F, 0.0F);
        this.lev.addBox(-0.5F, -3.0F, -0.5F, 1, 3, 1, 0.0F);
        this.bar = new ModelRenderer(this, 24, 25);
        this.bar.setRotationPoint(0.0F, 24.0F, 0.0F);
        this.bar.addBox(-1.5F, -0.5F, -1.5F, 3, 1, 3, 0.0F);
    }

    public void renderBase() {
        this.shape3_2.render(scaleModelRender);
        this.shape5_1.render(scaleModelRender);
        this.shape3.render(scaleModelRender);
        this.shape5.render(scaleModelRender);
        this.shape3_1.render(scaleModelRender);
        this.shape1.render(scaleModelRender);
        this.shape3_3.render(scaleModelRender);
        this.shape2.render(scaleModelRender);
    }

    public void renderValveKey() {
        this.bar.render(scaleModelRender);
        this.lev.render(scaleModelRender);
    }

    /**
     * This is a helper function from Tabula to set the rotation of model parts
     */
    public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
