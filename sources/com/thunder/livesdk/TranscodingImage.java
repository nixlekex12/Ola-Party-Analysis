package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class TranscodingImage {
    public float alpha;
    public int height;
    public int scale;
    public String url;
    public int width;
    public int x;
    public int y;

    public TranscodingImage() {
        this.url = "";
        this.alpha = 1.0f;
    }

    public String toString() {
        return "[TranscodingImage: x " + this.x + ", y " + this.y + ", width " + this.width + ", height " + this.height + ", url " + this.url + ", scale " + this.scale + ", alpha " + this.alpha + "]";
    }
}
