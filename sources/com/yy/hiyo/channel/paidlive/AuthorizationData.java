package com.yy.hiyo.channel.paidlive;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AuthorizationData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "need_to_pay")
    @NotNull
    private AuthorizationStatus liveAuthorStatus;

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

    public AuthorizationData() {
        this.liveAuthorStatus = AuthorizationStatus.NO_LIMIT;
    }

    @NotNull
    public final AuthorizationStatus getLiveAuthorStatus() {
        return this.liveAuthorStatus;
    }

    public final void setLiveAuthorStatus(@NotNull AuthorizationStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("need_to_pay", r2);
    }
}
