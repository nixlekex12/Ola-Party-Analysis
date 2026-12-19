package com.joyy.hiyo.setting.security.other;

import com.yy.appbase.account.LoginTypeData;
import com.yy.base.logger.m;
import com.yy.socialplatformbase.d;
import com.yy.socialplatformbase.data.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class OtherAuth {

    @NotNull
    private final LoginTypeData a;

    public OtherAuth(@NotNull LoginTypeData r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.a = r2;
    }

    public static final /* synthetic */ LoginTypeData a(OtherAuth r0) {
        return r0.a;
    }

    public final void b(@NotNull final Function1<? super b, Unit> r4, @NotNull final Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "doOnSuccess");
        Intrinsics.checkNotNullParameter(r5, "doOnError");
        m.l("AccountSecurity.OtherAuth", "auth " + this.a, new Object[0]);
        a.a(this.a).p(new OtherAuth$auth$1(this, r4, r5));
    }

    public final void c(@NotNull b r2, @NotNull final Function1<? super d, Unit> r3, @NotNull final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "authorizedData");
        Intrinsics.checkNotNullParameter(r3, "doOnSuccess");
        Intrinsics.checkNotNullParameter(r4, "doOnError");
        a.a(this.a).j(new OtherAuth$requestUserInfo$1(r3, r4));
    }
}
