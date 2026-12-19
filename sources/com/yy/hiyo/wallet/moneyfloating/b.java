package com.yy.hiyo.wallet.moneyfloating;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.floatingwindow.EOriginType;
import net.ihago.money.api.floatingwindow.ReportUserCloseReq;
import net.ihago.money.api.floatingwindow.ReportUserCloseRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    public static final class a extends k<ReportUserCloseRes> {
        a() {
            super("Floatingwindow.ReportUserCloseRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportUserCloseRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportUserCloseRes) r1, r2, r4);
        }

        public void x(@NotNull ReportUserCloseRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            m.l("MoneyFloatingModel", "reportUserClose code=%s, msg=%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public b() {
    }

    private final EOriginType a(int r3) {
        EOriginType r0 = EOriginType.EOriginTypeAct;
        if (r3 != r0.getValue()) goto L6;
        return r0;
    L6:
        return EOriginType.EOriginTypeGame;
    }

    public final void b(@NotNull String r2, @NotNull String r3, @NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "sname");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r4, "gameId");
        ReportUserCloseReq r7 = new ReportUserCloseReq.Builder().from_sname(r2).msg_id(r3).origin(a(r5)).game_id(r4).act_type(Integer.valueOf(r6)).build();
        r.o().M(r7, new a());
    }
}
