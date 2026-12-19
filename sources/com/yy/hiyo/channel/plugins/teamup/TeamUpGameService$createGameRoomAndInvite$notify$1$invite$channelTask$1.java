package com.yy.hiyo.channel.plugins.teamup;

import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class TeamUpGameService$createGameRoomAndInvite$notify$1$invite$channelTask$1 extends Lambda implements Function2<Class<com.yy.hiyo.channel.base.l>, com.yy.base.taskexecutor.job.e<com.yy.hiyo.channel.base.l>, Unit> {
    public static final TeamUpGameService$createGameRoomAndInvite$notify$1$invite$channelTask$1 INSTANCE = null;

    static {
        INSTANCE = new TeamUpGameService$createGameRoomAndInvite$notify$1$invite$channelTask$1();
    }

    TeamUpGameService$createGameRoomAndInvite$notify$1$invite$channelTask$1() {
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
    public /* bridge */ /* synthetic */ Unit invoke(Class<com.yy.hiyo.channel.base.l> r1, com.yy.base.taskexecutor.job.e<com.yy.hiyo.channel.base.l> r2) {
        invoke2(r1, r2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Class<com.yy.hiyo.channel.base.l> r3, @NotNull final com.yy.base.taskexecutor.job.e<com.yy.hiyo.channel.base.l> r4) {
        Intrinsics.checkNotNullParameter(r3, "clazz");
        Intrinsics.checkNotNullParameter(r4, "callback");
        ServiceManagerProxy.c().d(r3, new m(r4));
    }
}
