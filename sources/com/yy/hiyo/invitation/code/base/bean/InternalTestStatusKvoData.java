package com.yy.hiyo.invitation.code.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class InternalTestStatusKvoData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "status_data")
    @NotNull
    private com.yy.hiyo.invitation.code.base.bean.a statusData;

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

    public InternalTestStatusKvoData() {
        this.statusData = new com.yy.hiyo.invitation.code.base.bean.a(false, false, 3, null);
    }

    @NotNull
    public final com.yy.hiyo.invitation.code.base.bean.a getStatusData() {
        return this.statusData;
    }

    public final void setStatusData(@NotNull com.yy.hiyo.invitation.code.base.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("status_data", r2);
    }
}
