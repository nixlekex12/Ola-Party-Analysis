package com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble;

import com.yy.appbase.data.relation.RelationInfo;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class SeatFollowPresenter$follow$1 extends Lambda implements Function1<RelationInfo, Unit> {
    final /* synthetic */ SeatFollowPresenter this$0;

    SeatFollowPresenter$follow$1(SeatFollowPresenter r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ void a(SeatFollowPresenter r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(SeatFollowPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.S1();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RelationInfo r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull RelationInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        m.l("FollowBubble", "follow success ", new Object[0]);
        final SeatFollowPresenter r5 = this.this$0;
        u.X(new f(r5), 2000);
    }
}
