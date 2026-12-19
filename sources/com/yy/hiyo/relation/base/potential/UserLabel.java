package com.yy.hiyo.relation.base.potential;

import com.yy.appbase.unifyconfig.config.l5;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class UserLabel extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_ac_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<String> acList;

    @KvoFieldAnnotation(name = "kvo_have_cafe")
    private boolean cafe;
    private long curTime;

    @KvoFieldAnnotation(name = "kvo_high_device")
    private boolean highDevice;
    private int requestStatus;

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

    public UserLabel() {
        this.acList = new com.yy.base.event.kvo.list.a(this, "kvo_ac_list");
        this.requestStatus = -1;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<String> getAcList() {
        return this.acList;
    }

    public final boolean getCafe() {
        return this.cafe;
    }

    public final long getCurTime() {
        return this.curTime;
    }

    public final boolean getHighDevice() {
        return this.highDevice;
    }

    public final int getRequestStatus() {
        return this.requestStatus;
    }

    public final boolean hasUpdate() {
        if ((System.currentTimeMillis() - this.curTime) > (l5.b.b() * 60000)) goto L5;
        return true;
    L5:
        return false;
    }

    public final void setAcList(@NotNull com.yy.base.event.kvo.list.a<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.acList = r2;
    }

    public final void setCafe(boolean r2) {
        setValue("kvo_have_cafe", Boolean.valueOf(r2));
    }

    public final void setCurTime(long r1) {
        this.curTime = r1;
    }

    public final void setHighDevice(boolean r2) {
        setValue("kvo_high_device", Boolean.valueOf(r2));
    }

    public final void setRequestStatus(int r1) {
        this.requestStatus = r1;
    }
}
