package com.yy.hiyo.bbs.bussiness.tag.square;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetPostToolGuideReq;
import net.ihago.bbs.srv.mgr.GetPostToolGuideRes;
import net.ihago.bbs.srv.mgr.PostGuideInfoClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 {

    @NotNull
    public static final r0 a = null;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.k<GetPostToolGuideRes> {
        final /* synthetic */ com.yy.appbase.common.f<PostGuideInfoClient> g;

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.r0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1123a implements Runnable {
            final /* synthetic */ com.yy.appbase.common.f a;
            final /* synthetic */ GetPostToolGuideRes b;

            public RunnableC1123a(com.yy.appbase.common.f r1, GetPostToolGuideRes r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onSuccess(this.b.guide_info);
            }
        }

        a(com.yy.appbase.common.f<PostGuideInfoClient> r1) {
            this.g = r1;
            super("Ibbs.GetPostToolGuideRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPostToolGuideRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.l("BbsSquarePostToolGuideDataFetcher", "fetchPostGuideDataAsync error, code=" + r5 + ", msg=" + r4, new Object[0]);
            com.yy.appbase.common.f<PostGuideInfoClient> r0 = this.g;
            long r1 = (long) r5;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.a(r1, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPostToolGuideRes) r1, r2, r4);
        }

        public void x(@NotNull GetPostToolGuideRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("BbsSquarePostToolGuideDataFetcher", "fetchPostGuideDataAsync result: " + r4.result + " guide_info=" + r4.guide_info + ' ', new Object[0]);
            if (q(r5) == false) goto L5;
            com.yy.base.taskexecutor.u.X(new RunnableC1123a(this.g, r4), 0);
            return;
        L5:
            com.yy.appbase.common.f<PostGuideInfoClient> r6 = this.g;
            if (r7 != null) goto L8;
            r7 = "";
        L8:
            r6.a(r5, r7);
        }
    }

    static {
        a = new r0();
    }

    private r0() {
    }

    public static /* synthetic */ void a(com.yy.appbase.common.f r0) {
        c(r0);
    }

    private static final void c(com.yy.appbase.common.f r1) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        a.d(r1);
    }

    private final void d(com.yy.appbase.common.f<PostGuideInfoClient> r4) {
        com.yy.base.logger.m.l("BbsSquarePostToolGuideDataFetcher", "fetchPostGuideDataAsync", new Object[0]);
        GetPostToolGuideReq r0 = new GetPostToolGuideReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new a(r4));
    }

    public final void b(@NotNull final com.yy.appbase.common.f<PostGuideInfoClient> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.base.taskexecutor.u.q(new q0(r2));
    }
}
