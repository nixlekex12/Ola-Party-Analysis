package com.yy.hiyo.matchlistbase.ac;

import android.os.SystemClock;
import android.text.TextUtils;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class AcData extends e {

    @NotNull
    public static final a Companion = null;
    private int bannerId;

    @KvoFieldAnnotation(name = "kvo_match_ac_data_end_time")
    private long endTime;

    @KvoFieldAnnotation(name = "kvo_match_ac_data_has_update")
    private boolean hasUpdate;

    @KvoFieldAnnotation(name = "kvo_match_ac_data_jump_url")
    @NotNull
    private String jumpUrl;

    @KvoFieldAnnotation(name = "kvo_match_ac_data_start_time")
    private long startTime;

    @KvoFieldAnnotation(name = "kvo_match_ac_data_url")
    @NotNull
    private String url;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public AcData() {
        this.url = "";
        this.jumpUrl = "";
    }

    private final long getCurrentTime() {
        if (r.o().r() == 0) goto L5;
        long r0 = SystemClock.elapsedRealtime() - r.o().h();
        return r.o().r() + r0;
    L5:
        return System.currentTimeMillis();
    }

    public static /* synthetic */ boolean isActivity$default(AcData r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return r0.isActivity(r1);
    }

    public final int getBannerId() {
        return this.bannerId;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final boolean getHasUpdate() {
        return this.hasUpdate;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final boolean idVail() {
        if (TextUtils.isEmpty(this.jumpUrl) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(this.url) == true) goto L11;
        return true;
    L11:
        return false;
    }

    public final boolean isActivity(boolean r9) {
        if (r9 == false) goto L5;
    L9:
        long r1 = getCurrentTime() / ((long) 1000);
        m.l("AcData", "cur:" + r1 + " start:" + this.startTime + " end:" + this.endTime, new Object[0]);
        long r4 = this.startTime;
        if (r1 <= this.endTime) goto L12;
    L14:
        return false;
    L12:
        if (r4 > r1) goto L14;
        return true;
    L5:
        if (this.startTime != (-1)) goto L7;
    L8:
        return true;
    L7:
        if (this.endTime != (-1)) goto L9;
        goto L8
    }

    public final void resetData() {
        setHasUpdate(false);
        setUrl("");
        setJumpUrl("");
        setStartTime(0);
        setEndTime(0);
        this.bannerId = 0;
    }

    public final void setBannerId(int r1) {
        this.bannerId = r1;
    }

    public final void setEndTime(long r1) {
        setValue("kvo_match_ac_data_end_time", Long.valueOf(r1));
    }

    public final void setHasUpdate(boolean r2) {
        setValue("kvo_match_ac_data_has_update", Boolean.valueOf(r2));
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_match_ac_data_jump_url", r2);
    }

    public final void setStartTime(long r1) {
        setValue("kvo_match_ac_data_start_time", Long.valueOf(r1));
    }

    public final void setUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_match_ac_data_url", r2);
    }
}
