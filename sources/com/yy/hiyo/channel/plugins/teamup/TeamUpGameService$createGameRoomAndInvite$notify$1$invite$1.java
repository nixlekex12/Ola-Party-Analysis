package com.yy.hiyo.channel.plugins.teamup;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class TeamUpGameService$createGameRoomAndInvite$notify$1$invite$1 extends Lambda implements Function2<Class<g0>, com.yy.base.taskexecutor.job.e<g0>, Unit> {
    public static final TeamUpGameService$createGameRoomAndInvite$notify$1$invite$1 INSTANCE = null;

    static {
        INSTANCE = new TeamUpGameService$createGameRoomAndInvite$notify$1$invite$1();
    }

    TeamUpGameService$createGameRoomAndInvite$notify$1$invite$1() {
        super(2);
    }

    public static /* synthetic */ void a(com.yy.base.taskexecutor.job.e r0, g0 r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(com.yy.base.taskexecutor.job.e r1, g0 r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.onResult(r2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Class<g0> r1, com.yy.base.taskexecutor.job.e<g0> r2) {
        invoke2(r1, r2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Class<g0> r3, @NotNull final com.yy.base.taskexecutor.job.e<g0> r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "callback");
        ServiceManagerProxy.c().d(r3, new l(r4));
    }
}
