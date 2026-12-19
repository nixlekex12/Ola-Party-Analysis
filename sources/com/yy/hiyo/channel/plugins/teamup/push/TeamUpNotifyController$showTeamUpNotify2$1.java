package com.yy.hiyo.channel.plugins.teamup.push;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.service.m1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class TeamUpNotifyController$showTeamUpNotify2$1 extends Lambda implements Function2<Class<m1>, com.yy.base.taskexecutor.job.e<m1>, Unit> {
    public static final TeamUpNotifyController$showTeamUpNotify2$1 INSTANCE = null;

    static {
        INSTANCE = new TeamUpNotifyController$showTeamUpNotify2$1();
    }

    TeamUpNotifyController$showTeamUpNotify2$1() {
        super(2);
    }

    public static /* synthetic */ void a(com.yy.base.taskexecutor.job.e r0, m1 r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(com.yy.base.taskexecutor.job.e r1, m1 r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.onResult(r2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Class<m1> r1, com.yy.base.taskexecutor.job.e<m1> r2) {
        invoke2(r1, r2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Class<m1> r3, @NotNull final com.yy.base.taskexecutor.job.e<m1> r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "callback");
        ServiceManagerProxy.c().d(r3, new i(r4));
    }
}
