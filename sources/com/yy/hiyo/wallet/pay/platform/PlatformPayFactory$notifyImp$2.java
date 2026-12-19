package com.yy.hiyo.wallet.pay.platform;

import com.yy.framework.core.t;
import com.yy.framework.core.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class PlatformPayFactory$notifyImp$2 extends Lambda implements Function0<t> {
    public static final PlatformPayFactory$notifyImp$2 INSTANCE = null;

    static {
        INSTANCE = new PlatformPayFactory$notifyImp$2();
    }

    PlatformPayFactory$notifyImp$2() {
        super(0);
    }

    public static /* synthetic */ void a(y r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(y r1) {
        PlatformPayFactory.a(PlatformPayFactory.a, r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final t invoke() {
        return new a();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ t invoke() {
        return invoke();
    }
}
