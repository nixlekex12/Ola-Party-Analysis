package com.yy.hiyo.tools.revenue.argift;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.ReportARGiftReq;
import net.ihago.channel.srv.mgr.ReportARGiftRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    public static final class a extends com.yy.hiyo.proto.callback.d<ReportARGiftRes> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ReportARGiftRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ReportARGiftRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
        }
    }

    public c() {
    }

    public final void a(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        ReportARGiftReq.Builder r4 = new ReportARGiftReq.Builder().cid(r2);
        if (r3 < 2) goto L5;
        boolean r5 = true;
    L6:
        ReportARGiftReq r6 = r4.close(Boolean.valueOf(r5)).build();
        r.o().M(r6, new a());
        return;
    L5:
        r5 = false;
        goto L6
    }
}
