package com.metabolt;

/* JADX INFO: loaded from: classes4.dex */
public class MTBFaceShapeInfo {
    private float[] faceShapes;
    private int gender;

    public MTBFaceShapeInfo(float[] r1, int r2) {
        this.gender = r2;
        this.faceShapes = r1;
    }

    public float[] getFaceShapes() {
        return this.faceShapes;
    }

    public int getGender() {
        return this.gender;
    }
}
