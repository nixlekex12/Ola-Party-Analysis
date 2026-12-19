package com.yy.hiyo.share.report;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.account.b;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.activity.srv.baseactivity.ShareCallBackReq;
import net.ihago.activity.srv.baseactivity.ShareCallBackRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.share.report.a$a, reason: collision with other inner class name */
    public static final class C2344a extends k<ShareCallBackRes> {
        C2344a() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ShareCallBackRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("ShareReporter", "ShareCallBackReq error, code=" + r4 + ", msg=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ShareCallBackRes) r1, r2, r4);
        }

        public void x(@NotNull ShareCallBackRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull String r4, @NotNull ShareFrom r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.FROM);
        ShareCallBackReq r6 = new ShareCallBackReq.Builder().uid(Long.valueOf(b.n())).url(r4).type(Integer.valueOf(r5.getValue())).build();
        r.o().H(r6, new C2344a());
    }
}
