package com.yy.game.gamemodule.activity.mpl;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.r;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.activity.srv.mpl.PkResult;
import net.ihago.activity.srv.mpl.ResultPageReq;
import net.ihago.activity.srv.mpl.ResultPageRes;
import net.ihago.activity.srv.mpl.SingleResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;

    public interface a {
        void onFail(@NotNull String r1);

        void onSuccess(@NotNull List<e> r1);
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.activity.mpl.b$b, reason: collision with other inner class name */
    public static final class C0870b extends com.yy.hiyo.proto.callback.d<ResultPageRes> {
        final /* synthetic */ a d;
        final /* synthetic */ int f;

        C0870b(a r1, int r2) {
            this.d = r1;
            this.f = r2;
        }

        public static /* synthetic */ void m(a r0) {
            q(r0);
        }

        public static /* synthetic */ void n(a r0, String r1) {
            p(r0, r1);
        }

        private static final void p(a r1, String r2) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            r1.onFail(r2);
        }

        private static final void q(a r1) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.onFail("timeout");
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable final String r4, int r5) {
            m.l("MPLDataModel", "getResultPage error:" + r4, new Object[0]);
            final a r6 = this.d;
            u.W(new c(r6, r4));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            m.l("MPLDataModel", "getResultPage timeout", new Object[0]);
            final a r4 = this.d;
            u.W(new d(r4));
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ResultPageRes r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull ResultPageRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            if (r.u(r3) == true) goto L10;
            a r4 = this.d;
            if (r5 != null) goto L7;
            String r6 = "";
        L8:
            r4.onFail(r6);
            m.l("MPLDataModel", "getResultPage failed:" + r5, new Object[0]);
            return;
        L7:
            r6 = r5;
            goto L8
        L10:
            m.l("MPLDataModel", "getResultPage success:,pkResultList:" + r2.pkResult + ",singleResultList:" + r2.singleResults, new Object[0]);
            int r7 = this.f;
            if (r7 != 1) goto L13;
            f r8 = f.a;
            List<PkResult> r9 = r2.pkResult;
            Intrinsics.checkNotNullExpressionValue(r9, "message.pkResult");
            List<e> r10 = r8.a(r9);
        L18:
            this.d.onSuccess(r10);
            return;
        L13:
            if (r7 != 3) goto L16;
            f r11 = f.a;
            List<SingleResult> r12 = r2.singleResults;
            Intrinsics.checkNotNullExpressionValue(r12, "message.singleResults");
            r10 = r11.b(r12);
            goto L18
        L16:
            throw new IllegalArgumentException("not allowed gameMode");
        }
    }

    static {
        a = new b();
    }

    private b() {
    }

    public final void a(@NotNull a r2, long r3, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r5, "roomId");
        ResultPageReq r4 = new ResultPageReq.Builder().roomId(r5).uid(Long.valueOf(r3)).build();
        m.l("MPLDataModel", "roomid : " + r5, new Object[0]);
        r.o().M(r4, new C0870b(r2, r6));
    }
}
