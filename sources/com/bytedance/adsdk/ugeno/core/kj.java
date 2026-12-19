package com.bytedance.adsdk.ugeno.core;

/* JADX INFO: loaded from: classes.dex */
public final enum kj extends Enum<kj> {
    public static final kj IP = null;
    public static final kj Jd = null;
    public static final kj Ju = null;
    public static final kj Mxy = null;
    public static final kj NB = null;
    public static final kj Wyp = null;
    public static final kj bNS = null;
    public static final kj cR = null;
    public static final kj icD = null;
    public static final kj kj = null;
    public static final kj mnm = null;
    public static final kj pvs = null;
    public static final kj qh = null;
    private static final /* synthetic */ kj[] rCZ = null;
    public static final kj sUS = null;
    public static final kj so = null;
    public static final kj vA = null;
    public static final kj vG = null;
    public static final kj yiw = null;
    private int uc;
    private String zM;

    static {
        kj r0 = new kj("UNKNOWN_EVENT", 0, "UNKNOWN_EVENT", 0);
        pvs = r0;
        kj r1 = new kj("TAP_EVENT", 1, "onTap", 1);
        icD = r1;
        kj r3 = new kj("LONG_TAP_EVENT", 2, "onLongTap", 2);
        vG = r3;
        kj r5 = new kj("SHAKE_EVENT", 3, "onShake", 3);
        Jd = r5;
        kj r7 = new kj("SLIDE_EVENT", 4, "onSlide", 4);
        NB = r7;
        kj r9 = new kj("EXPOSURE_EVENT", 5, "onExposure", 5);
        sUS = r9;
        kj r11 = new kj("SCROLL_EVENT", 6, "onScroll", 6);
        yiw = r11;
        kj r13 = new kj("PULL_TO_REFRESH_EVENT", 7, "onPullToRefresh", 7);
        so = r13;
        kj r12 = new kj("LOAD_MORE_EVENT", 8, "onLoadMore", 8);
        Mxy = r12;
        kj r10 = new kj("TIMER", 9, "onTimer", 9);
        Wyp = r10;
        kj r8 = new kj("DELAY", 10, "onDelay", 10);
        qh = r8;
        kj r6 = new kj("ANIMATION", 11, "onAnimation", 11);
        kj = r6;
        kj r4 = new kj("VIDEO_PROGRESS", 12, "onVideoProgress", 12);
        Ju = r4;
        kj r2 = new kj("VIDEO_PAUSE", 13, "onVideoPause", 13);
        IP = r2;
        kj r14 = new kj("VIDEO_RESUME", 14, "onVideoResume", 14);
        bNS = r14;
        kj r15 = new kj("VIDEO_FINISH", 15, "onVideoFinish", 15);
        mnm = r15;
        kj r16 = new kj("VIDEO_PLAY", 16, "onVideoPlay", 16);
        vA = r16;
        kj r17 = new kj("DOWN_EVENT", 17, "onDown", 17);
        cR = r17;
        rCZ = new kj[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17};
    }

    private kj(String r1, int r2, String r3, int r4) {
        super(r1, r2);
        this.zM = r3;
        this.uc = r4;
    }

    public static kj pvs(String r5) {
        kj[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        kj r3 = r0[r2];
        if (r3.zM.equals(r5) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        return pvs;
    }

    public static kj valueOf(String r1) {
        return (kj) Enum.valueOf(kj.class, r1);
    }

    public static kj[] values() {
        return (kj[]) rCZ.clone();
    }

    public int pvs() {
        return this.uc;
    }
}
