package com.yy.hiyo.channel.plugins.audiopk.invite.ui;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class InviteFloatNotice$countdownTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ InviteFloatNotice this$0;

    InviteFloatNotice$countdownTask$2(InviteFloatNotice r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(InviteFloatNotice r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(InviteFloatNotice r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.appbase.floatnotice.a r0 = InviteFloatNotice.e(r5);
        if (r0 == null) goto L5;
        long r1 = r0.l();
    L7:
        if (r1 <= 1000) goto L10;
        InviteFloatNotice.m(r5, r1 - ((long) 1000));
        return;
    L10:
        return;
    L5:
        r1 = 0;
        goto L7
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final InviteFloatNotice r0 = this.this$0;
        return new f(r0);
    }
}
