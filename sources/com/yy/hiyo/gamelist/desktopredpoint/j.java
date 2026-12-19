package com.yy.hiyo.gamelist.desktopredpoint;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.act.api.returnusers.ActionInfo;
import net.ihago.act.api.returnusers.ActionType;
import net.ihago.act.api.returnusers.ReportLoginReq;
import net.ihago.act.api.returnusers.ReportLoginRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class j {

    @NotNull
    public static final j a = null;

    public static final class a extends com.yy.hiyo.proto.callback.d<ReportLoginRsp> {
        final /* synthetic */ com.yy.appbase.callback.b<k> d;

        a(com.yy.appbase.callback.b<k> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            m((ReportLoginRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.logger.m.d("ReflowModel", "reportLogin error, code:" + r4 + ", reason:" + r3, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.d("ReflowModel", "reportLogin timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ReportLoginRsp r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void m(@Nullable ReportLoginRsp r4) {
            super.e(r4);
            if (r4 == null) goto L6;
            ActionType r1 = r4.action;
            Intrinsics.checkNotNullExpressionValue(r1, "message.action");
            ActionInfo r5 = r4.info;
            Intrinsics.checkNotNullExpressionValue(r5, "message.info");
            k r0 = new k(r1, r5);
            this.d.O1(r0, new Object[0]);
            return;
        }

        public void n(@NotNull ReportLoginRsp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L5;
            ActionType r5 = r3.action;
            Intrinsics.checkNotNullExpressionValue(r5, "message.action");
            ActionInfo r7 = r3.info;
            Intrinsics.checkNotNullExpressionValue(r7, "message.info");
            k r8 = new k(r5, r7);
            this.d.O1(r8, new Object[0]);
            return;
        L5:
            this.d.W8((int) r4, r6, new Object[0]);
        }
    }

    static {
        a = new j();
    }

    private j() {
    }

    public final void a(boolean r7, @NotNull com.yy.appbase.callback.b<k> r8) {
        Intrinsics.checkNotNullParameter(r8, "callback");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        IGameService r1 = (IGameService) r0.U(IGameService.class);
        if (r1 == null) goto L7;
        List<String> r2 = r1.SK();
    L8:
        if (r2 != null) goto L10;
        r2 = kotlin.collections.r.m();
    L10:
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L12:
        if (r4.hasNext() == false) goto L23;
        String r5 = (String) r4.next();
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L18;
        com.yy.hiyo.game.service.i r9 = (com.yy.hiyo.game.service.i) r6.U(com.yy.hiyo.game.service.i.class);
        if (r9 == null) goto L18;
        GameInfo r10 = r9.getGameInfoByGid(r5);
    L19:
        if (r10 == null) goto L12;
        if (r10.getGameMode() != 1) goto L12;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r3.add(r5);
    L18:
        r10 = null;
        goto L19
    L23:
        com.yy.hiyo.proto.r.o().M(new ReportLoginReq.Builder().is_red(Boolean.valueOf(r7)).games(kotlin.collections.r.N0(r3, 20)).build(), new a(r8));
        return;
    L7:
        r2 = null;
        goto L8
    }
}
