package com.yy.transvod.player.common;

/* JADX INFO: loaded from: classes10.dex */
public class MixVideoExtraInfo {
    public float alpha;
    public int canvasH;
    public int canvasW;
    public int content;
    public int cropH;
    public int cropW;
    public int cropX;
    public int cropY;
    public int height;
    public int layoutH;
    public int layoutW;
    public int layoutX;
    public int layoutY;
    public String uid;
    public String url;
    public int width;
    public int zOrder;

    public MixVideoExtraInfo() {
        this.uid = "";
        this.url = "";
    }

    public static native void nativeClassInit();

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L9;
        return false;
    L9:
        if ((r8 instanceof MixVideoExtraInfo) == false) goto L53;
        MixVideoExtraInfo r9 = (MixVideoExtraInfo) r8;
        String r2 = this.uid;
        String r3 = r9.uid;
        if (r2 == r3) goto L16;
        if (r2 == null) goto L53;
        if (r3 == null) goto L53;
        if (r2.equals(r3) == false) goto L53;
    L16:
        String r4 = this.url;
        String r5 = r9.url;
        if (r4 == r5) goto L23;
        if (r4 == null) goto L53;
        if (r5 == null) goto L53;
        if (r4.equals(r5) == false) goto L53;
    L23:
        if (this.width != r9.width) goto L53;
        if (this.height != r9.height) goto L53;
        if (this.cropX != r9.cropX) goto L53;
        if (this.cropY != r9.cropY) goto L53;
        if (this.cropW != r9.cropW) goto L53;
        if (this.cropH != r9.cropH) goto L53;
        if (this.layoutX != r9.layoutX) goto L53;
        if (this.layoutY != r9.layoutY) goto L53;
        if (this.layoutW != r9.layoutW) goto L53;
        if (this.layoutH != r9.layoutH) goto L53;
        if (this.canvasW != r9.canvasW) goto L53;
        if (this.canvasH != r9.canvasH) goto L53;
        if (this.zOrder != r9.zOrder) goto L53;
        if (Math.abs(this.alpha - r9.alpha) >= 1.0E-6d) goto L53;
        if (this.content != r9.content) goto L53;
        return true;
    L53:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("MixVideoExtraInfo: ");
        r0.append(" uid=");
        String r1 = this.uid;
        String r2 = "null";
        if (r1 != null) goto L5;
        r1 = "null";
    L5:
        r0.append(r1);
        r0.append(" url=");
        String r3 = this.url;
        if (r3 == null) goto L9;
        r2 = r3;
    L9:
        r0.append(r2);
        r0.append(" width=");
        r0.append(this.width);
        r0.append(" height=");
        r0.append(this.height);
        r0.append(" cropX=");
        r0.append(this.cropX);
        r0.append(" cropY=");
        r0.append(this.cropY);
        r0.append(" cropW=");
        r0.append(this.cropW);
        r0.append(" cropH=");
        r0.append(this.cropH);
        r0.append(" layoutX=");
        r0.append(this.layoutX);
        r0.append(" layoutY=");
        r0.append(this.layoutY);
        r0.append(" layoutW=");
        r0.append(this.layoutW);
        r0.append(" layoutH=");
        r0.append(this.layoutH);
        r0.append(" cavasW=");
        r0.append(this.canvasW);
        r0.append(" cavasH=");
        r0.append(this.canvasH);
        r0.append(" zOrder=");
        r0.append(this.zOrder);
        r0.append(" alpha=");
        r0.append(this.alpha);
        r0.append(" content=");
        r0.append(this.content);
        return r0.toString();
    }
}
