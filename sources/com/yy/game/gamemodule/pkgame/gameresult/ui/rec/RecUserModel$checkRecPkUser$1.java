package com.yy.game.gamemodule.pkgame.gameresult.ui.rec;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.unifyconfig.config.p8;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.proto.f;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.game.srv.result.GameMode;
import net.ihago.game.srv.result.RecomGameUsersReq;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
final class RecUserModel$checkRecPkUser$1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ Function1<List<a>, Unit> $callback;
    final /* synthetic */ GameInfo $gameInfo;

    /* JADX WARN: Multi-variable type inference failed */
    RecUserModel$checkRecPkUser$1(GameInfo r1, Function1<? super List<a>, Unit> r2) {
        this.$gameInfo = r1;
        this.$callback = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1) {
        invoke(r1.intValue());
        return Unit.a;
    }

    public final void invoke(int r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append("已关注人数: ");
        r0.append(r7);
        r0.append(", 配置人数：");
        p8.a r2 = p8.b;
        r0.append(r2.b());
        m.l("RecUserModel", r0.toString(), new Object[0]);
        if (r7 < r2.b()) goto L6;
        m.l("RecUserModel", "已关注人数: " + r7 + ", 超出" + r2.b(), new Object[0]);
        return;
    L6:
        RecomGameUsersReq r8 = new RecomGameUsersReq.Builder().game_mode(Integer.valueOf(GameMode.EGM_PK.getValue())).gid(this.$gameInfo.gid).build();
        p0.a r1 = p0.a;
        Object r3 = net.ihago.game.srv.result.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r8, HiAnalyticsConstant.Direction.REQUEST);
        f<RES> r9 = ((net.ihago.game.srv.result.a) ((l) r3)).b(r8).a();
        final Function1<List<a>, Unit> r4 = this.$callback;
        final GameInfo r5 = this.$gameInfo;
        r9.a(new AnonymousClass1(r4, r5)).a(AnonymousClass2.INSTANCE);
    }
}
