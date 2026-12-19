package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderVideoEncodeParam {
    public int codeRate;
    public int codecType;
    public int encodedType;
    public int frameRate;
    public int height;
    public int mode;
    public int width;

    public ThunderVideoEncodeParam() {
    }

    public String toString() {
        return "{ThunderVideoEncodeParam mode:" + this.mode + ", width:" + this.width + ", height:" + this.height + ", frameRate:" + this.frameRate + ", codeRate:" + this.codeRate + ", encodedType:" + this.encodedType + ", codecType:" + this.codecType + "}";
    }
}
