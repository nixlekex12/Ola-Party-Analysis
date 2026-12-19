package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class PullParams {
    private boolean allowCache;
    private boolean nextFromColdData;

    @SerializedName(alternate = {"limit"}, value = "num")
    private final long num;
    private long offset;
    private long snap;
    private long total;

    public PullParams() {
        this(0, 0, 0, 7, null);
    }

    public PullParams(long r1, long r3, long r5) {
        this.num = r1;
        this.offset = r3;
        this.snap = r5;
        this.allowCache = true;
    }

    public /* synthetic */ PullParams(long r7, long r9, long r11, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 1) == 0) goto L5;
        long r2 = 0;
    L7:
        if ((r13 & 2) == 0) goto L9;
        long r4 = 0;
    L11:
        if ((r13 & 4) == 0) goto L13;
        long r12 = 0;
    L14:
        this(r2, r4, r12);
        return;
    L13:
        r12 = r11;
        goto L14
    L9:
        r4 = r9;
        goto L11
    L5:
        r2 = r7;
        goto L7
    }

    public final boolean getAllowCache() {
        return this.allowCache;
    }

    public final boolean getNextFromColdData() {
        return this.nextFromColdData;
    }

    public final long getNum() {
        return this.num;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final long getSnap() {
        return this.snap;
    }

    public final long getTotal() {
        return this.total;
    }

    public final void setAllowCache(boolean r1) {
        this.allowCache = r1;
    }

    public final void setNextFromColdData(boolean r1) {
        this.nextFromColdData = r1;
    }

    public final void setOffset(long r1) {
        this.offset = r1;
    }

    public final void setSnap(long r1) {
        this.snap = r1;
    }

    public final void setTotal(long r1) {
        this.total = r1;
    }
}
