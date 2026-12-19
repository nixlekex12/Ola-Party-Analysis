package com.yy.hiidostatis.defs.monitor;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes5.dex */
public final enum ScreenMonitor extends Enum<ScreenMonitor> {
    private static final /* synthetic */ ScreenMonitor[] $VALUES = null;
    public static final ScreenMonitor instance = null;
    private int click;
    private long lastClickTime;
    private int slide;
    private float x1;
    private float x2;
    private float y1;
    private float y2;

    static {
        ScreenMonitor r0 = new ScreenMonitor("instance", 0);
        instance = r0;
        $VALUES = new ScreenMonitor[]{r0};
    }

    private ScreenMonitor(String r1, int r2) {
        super(r1, r2);
    }

    private void clickCount() {
        long r0 = System.currentTimeMillis();
        long r2 = this.lastClickTime;
        if (r2 != 0) goto L5;
    L6:
        this.click++;
    L7:
        this.lastClickTime = r0;
        return;
    L5:
        if ((r0 - r2) <= 200) goto L7;
        goto L6
    }

    private void slideCount() {
        this.slide++;
    }

    public static ScreenMonitor valueOf(String r1) {
        return (ScreenMonitor) Enum.valueOf(ScreenMonitor.class, r1);
    }

    public static ScreenMonitor[] values() {
        return (ScreenMonitor[]) $VALUES.clone();
    }

    public int getClick() {
        return this.click;
    }

    public int getSlide() {
        return this.slide;
    }

    public void onTouchEvent(MotionEvent r4) {
        if (r4.getAction() != 0) goto L6;
        clickCount();
        this.x1 = r4.getX();
        this.y1 = r4.getY();
    L6:
        if (r4.getAction() != 1) goto L19;
        this.x2 = r4.getX();
        float r5 = r4.getY();
        this.y2 = r5;
        float r0 = this.y1;
        if ((r0 - r5) <= 50.0f) goto L11;
    L9:
        slideCount();
        return;
    L11:
        if ((r5 - r0) > 50.0f) goto L9;
        float r6 = this.x1;
        float r1 = this.x2;
        if ((r6 - r1) > 50.0f) goto L9;
        if ((r1 - r6) > 50.0f) goto L9;
        return;
    }

    public void reset() {
        this.slide = 0;
        this.click = 0;
    }
}
