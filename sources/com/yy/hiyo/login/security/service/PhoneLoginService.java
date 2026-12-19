package com.yy.hiyo.login.security.service;

import com.yy.base.logger.m;
import com.yy.base.utils.z0;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class PhoneLoginService implements com.yy.hiyo.login.service.b {

    @NotNull
    private final j a;

    public PhoneLoginService() {
        this.a = k.b(PhoneLoginService$rpcService$2.INSTANCE);
    }

    private final c b() {
        return (c) this.a.getValue();
    }

    @Override // com.yy.hiyo.login.service.b
    public void t4(@NotNull String r4, @NotNull final Function2<? super Boolean, ? super Integer, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "password");
        Intrinsics.checkNotNullParameter(r5, "callback");
        final String r6 = z0.g(r4);
        m.l("PhoneLoginService", "requestSetPassword hash " + r6, new Object[0]);
        c r0 = b();
        Intrinsics.checkNotNullExpressionValue(r6, "hash");
        r0.e(new d(r6)).a().a(new PhoneLoginService$requestSetPassword$1(r6, r5)).a(new PhoneLoginService$requestSetPassword$2(r5));
    }
}
