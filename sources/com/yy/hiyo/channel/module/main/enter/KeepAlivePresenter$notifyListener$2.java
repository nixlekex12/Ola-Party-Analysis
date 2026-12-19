package com.yy.hiyo.channel.module.main.enter;

import com.yy.framework.core.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class KeepAlivePresenter$notifyListener$2 extends Lambda implements Function0<com.yy.framework.core.t> {
    final /* synthetic */ KeepAlivePresenter this$0;

    KeepAlivePresenter$notifyListener$2(KeepAlivePresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(KeepAlivePresenter r0, y r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(KeepAlivePresenter r4, y r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L12;
        Object r6 = r5.b;
        if (r6 == null) goto L20;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Boolean");
        KeepAlivePresenter.mf(r4, ((Boolean) r6).booleanValue());
        return;
    L20:
        return;
    L12:
        if (r5 != null) goto L14;
    L16:
        r0 = false;
    L17:
        if (r0 == false) goto L22;
        KeepAlivePresenter.kf(r4);
        return;
    L22:
        return;
    L14:
        if (r5.a != com.yy.hiyo.channel.service.media.a.a.a()) goto L16;
    L5:
        if (r5.a != com.yy.framework.core.e.e) goto L7;
        r2 = true;
        goto L8
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.framework.core.t invoke() {
        final KeepAlivePresenter r0 = this.this$0;
        return new o(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.framework.core.t invoke() {
        return invoke();
    }
}
