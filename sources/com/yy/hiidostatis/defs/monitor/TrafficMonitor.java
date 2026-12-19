package com.yy.hiidostatis.defs.monitor;

import android.content.Context;
import com.yy.hiidostatis.inner.util.a;

/* JADX INFO: loaded from: classes5.dex */
public final enum TrafficMonitor extends Enum<TrafficMonitor> {
    private static final /* synthetic */ TrafficMonitor[] $VALUES = null;
    public static final TrafficMonitor instance = null;
    private int appUid;
    private long endAlr;
    private long endAls;
    private long endApr;
    private long endAps;
    private long startAlr;
    private long startAls;
    private long startApr;
    private long startAps;

    static {
        TrafficMonitor r0 = new TrafficMonitor("instance", 0);
        instance = r0;
        $VALUES = new TrafficMonitor[]{r0};
    }

    private TrafficMonitor(String r1, int r2) {
        super(r1, r2);
    }

    public static TrafficMonitor valueOf(String r1) {
        return (TrafficMonitor) Enum.valueOf(TrafficMonitor.class, r1);
    }

    public static TrafficMonitor[] values() {
        return (TrafficMonitor[]) $VALUES.clone();
    }

    public void end() {
        this.endAls = a.H();
        this.endAlr = a.G();
        this.endAps = a.J(this.appUid);
        this.endApr = a.I(this.appUid);
    }

    public long getAlr() {
        long r0 = this.endAlr;
        long r2 = this.startAlr;
        if ((r0 - r2) >= 0) goto L6;
        return 0;
    L6:
        return r0 - r2;
    }

    public long getAls() {
        long r0 = this.endAls;
        long r2 = this.startAls;
        if ((r0 - r2) >= 0) goto L6;
        return 0;
    L6:
        return r0 - r2;
    }

    public long getApr() {
        long r0 = this.endApr;
        long r2 = this.startApr;
        if ((r0 - r2) >= 0) goto L6;
        return 0;
    L6:
        return r0 - r2;
    }

    public long getAps() {
        long r0 = this.endAps;
        long r2 = this.startAps;
        if ((r0 - r2) >= 0) goto L6;
        return 0;
    L6:
        return r0 - r2;
    }

    public void init(Context r1) {
        this.appUid = a.i(r1);
    }

    public void start() {
        this.startAls = a.H();
        this.startAlr = a.G();
        this.startAps = a.J(this.appUid);
        this.startApr = a.I(this.appUid);
        this.endAls = 0;
        this.endAlr = 0;
        this.endAps = 0;
        this.endApr = 0;
    }
}
