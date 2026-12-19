package com.yy.hiyo.im.session.ui.window.chattab.page.channel;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class ImChannelPartyViewB$cancelStickOnTop$1 extends Lambda implements Function2<com.yy.appbase.service.c0, com.yy.base.taskexecutor.job.e<com.yy.hiyo.channel.base.l>, Unit> {
    public static final ImChannelPartyViewB$cancelStickOnTop$1 INSTANCE = null;

    static {
        INSTANCE = new ImChannelPartyViewB$cancelStickOnTop$1();
    }

    ImChannelPartyViewB$cancelStickOnTop$1() {
        super(2);
    }

    public static /* synthetic */ void a(com.yy.base.taskexecutor.job.e r0, com.yy.hiyo.channel.base.l r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(com.yy.base.taskexecutor.job.e r1, com.yy.hiyo.channel.base.l r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.onResult(r2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(com.yy.appbase.service.c0 r1, com.yy.base.taskexecutor.job.e<com.yy.hiyo.channel.base.l> r2) {
        invoke2(r1, r2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(com.yy.appbase.service.c0 r3, @NotNull final com.yy.base.taskexecutor.job.e<com.yy.hiyo.channel.base.l> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        r3.d(com.yy.hiyo.channel.base.l.class, new u(r4));
    }
}
