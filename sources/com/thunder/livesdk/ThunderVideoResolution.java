package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderVideoResolution {
    public static final ThunderVideoResolution TVR_1080x1920 = null;
    public static final ThunderVideoResolution TVR_1280x720 = null;
    public static final ThunderVideoResolution TVR_1920x1080 = null;
    public static final ThunderVideoResolution TVR_240x320 = null;
    public static final ThunderVideoResolution TVR_320x240 = null;
    public static final ThunderVideoResolution TVR_360x480 = null;
    public static final ThunderVideoResolution TVR_480x360 = null;
    public static final ThunderVideoResolution TVR_480x640 = null;
    public static final ThunderVideoResolution TVR_640x480 = null;
    public static final ThunderVideoResolution TVR_720x1280 = null;
    public int height;
    public int width;

    static {
        TVR_320x240 = new ThunderVideoResolution(320, 240);
        TVR_240x320 = new ThunderVideoResolution(240, 320);
        TVR_480x360 = new ThunderVideoResolution(480, 360);
        TVR_360x480 = new ThunderVideoResolution(360, 480);
        TVR_640x480 = new ThunderVideoResolution(640, 480);
        TVR_480x640 = new ThunderVideoResolution(480, 640);
        TVR_1280x720 = new ThunderVideoResolution(1280, 720);
        TVR_720x1280 = new ThunderVideoResolution(720, 1280);
        TVR_1920x1080 = new ThunderVideoResolution(1920, 1080);
        TVR_1080x1920 = new ThunderVideoResolution(1080, 1920);
    }

    public ThunderVideoResolution() {
    }

    public ThunderVideoResolution(int r1, int r2) {
        this.width = r1;
        this.height = r2;
    }
}
