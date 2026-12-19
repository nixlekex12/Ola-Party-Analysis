package com.yy.hiyo.videorecord.video.preload;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final enum LoadStatus extends Enum<LoadStatus> {
    private static final /* synthetic */ LoadStatus[] $VALUES = null;
    public static final LoadStatus CLEARED = null;
    public static final LoadStatus COMPLETED = null;
    public static final LoadStatus FINISHED = null;
    public static final LoadStatus LOADING = null;
    public static final LoadStatus PAUSED = null;
    public static final LoadStatus STARTED = null;
    public static final LoadStatus UNKNOWN = null;

    @Nullable
    private c loadLevel;
    private final int status;

    private static final /* synthetic */ LoadStatus[] $values() {
        return new LoadStatus[]{UNKNOWN, STARTED, LOADING, PAUSED, FINISHED, COMPLETED, CLEARED};
    }

    static {
        UNKNOWN = new LoadStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0, null, 2, null);
        c r12 = null;
        int r13 = 2;
        DefaultConstructorMarker r14 = null;
        STARTED = new LoadStatus("STARTED", 1, 1, r12, r13, r14);
        c r5 = null;
        int r6 = 2;
        DefaultConstructorMarker r7 = null;
        LOADING = new LoadStatus("LOADING", 2, 2, r5, r6, r7);
        PAUSED = new LoadStatus("PAUSED", 3, 3, r12, r13, r14);
        FINISHED = new LoadStatus("FINISHED", 4, 4, r5, r6, r7);
        COMPLETED = new LoadStatus("COMPLETED", 5, 5, r12, r13, r14);
        CLEARED = new LoadStatus("CLEARED", 6, 6, r5, r6, r7);
        $VALUES = $values();
    }

    private LoadStatus(String r1, int r2, int r3, c r4) {
        super(r1, r2);
        this.status = r3;
        this.loadLevel = r4;
    }

    /* synthetic */ LoadStatus(String r1, int r2, int r3, c r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    public static LoadStatus valueOf(String r1) {
        return (LoadStatus) Enum.valueOf(LoadStatus.class, r1);
    }

    public static LoadStatus[] values() {
        return (LoadStatus[]) $VALUES.clone();
    }

    @Nullable
    public final c getLoadLevel() {
        return this.loadLevel;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setLoadLevel(@Nullable c r1) {
        this.loadLevel = r1;
    }
}
