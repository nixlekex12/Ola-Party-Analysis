package com.yy.hiyo.bbs.bussiness.mixmodule;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.j;
import com.yy.hiyo.bbs.base.q;
import com.yy.hiyo.bbs.bussiness.common.c0;
import com.yy.hiyo.bbs.bussiness.common.g0;
import com.yy.hiyo.bbs.bussiness.common.s;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetLikePostInfoReq;
import net.ihago.bbs.srv.mgr.GetLikePostInfoRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class LikePostPresenter extends BasePresenter<h> implements j {

    @NotNull
    private final com.yy.appbase.safelivedata.a<c0> a;

    @NotNull
    private Page b;

    @SourceDebugExtension
    public static final class a extends k<GetLikePostInfoRes> {
        final /* synthetic */ LikePostPresenter g;

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.mixmodule.LikePostPresenter$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1088a implements Runnable {
            final /* synthetic */ LikePostPresenter a;
            final /* synthetic */ GetLikePostInfoRes b;

            public RunnableC1088a(LikePostPresenter r1, GetLikePostInfoRes r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                LikePostPresenter r0 = this.a;
                Page r1 = this.b.page;
                Intrinsics.checkNotNullExpressionValue(r1, "message.page");
                LikePostPresenter.Xe(r0, r1);
                List<PostInfo> r2 = this.b.posts;
                ArrayList r3 = new ArrayList();
                if (r2 == null) goto L8;
                Intrinsics.checkNotNullExpressionValue(r2, "topicList");
                Iterator<T> r4 = r2.iterator();
            L6:
                if (r4.hasNext() == false) goto L8;
                PostInfo r5 = (PostInfo) r4.next();
                q r6 = q.a;
                Intrinsics.checkNotNullExpressionValue(r5, "it");
                BasePostInfo r7 = r6.e(r5);
                Intrinsics.e(r7);
                r3.add(r7);
            L8:
                com.yy.appbase.safelivedata.a<c0> r8 = this.a.Ye();
                Long r9 = this.b.page.offset;
                Intrinsics.checkNotNullExpressionValue(r9, "message.page.offset");
                long r10 = r9.longValue();
                Long r11 = this.b.page.total;
                Intrinsics.checkNotNullExpressionValue(r11, "message.page.total");
                if (r10 >= r11.longValue()) goto L11;
                boolean r12 = true;
            L12:
                r8.n(new com.yy.hiyo.bbs.bussiness.common.a(r3, r12));
                return;
            L11:
                r12 = false;
                goto L12
            }
        }

        a(LikePostPresenter r1) {
            this.g = r1;
            super("GetLikePostInfoReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetLikePostInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.g.Ye().n(new g0(null, 1, null));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetLikePostInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetLikePostInfoRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L6;
            LikePostPresenter r5 = this.g;
            com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
            u.T(new RunnableC1088a(r5, r3), 0, r0.a());
            return;
        }
    }

    @SourceDebugExtension
    public static final class b extends k<GetLikePostInfoRes> {
        final /* synthetic */ LikePostPresenter g;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ LikePostPresenter a;
            final /* synthetic */ GetLikePostInfoRes b;

            public a(LikePostPresenter r1, GetLikePostInfoRes r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                LikePostPresenter r0 = this.a;
                Page r1 = this.b.page;
                Intrinsics.checkNotNullExpressionValue(r1, "message.page");
                LikePostPresenter.Xe(r0, r1);
                List<PostInfo> r2 = this.b.posts;
                ArrayList r3 = new ArrayList();
                if (r2 == null) goto L8;
                Intrinsics.checkNotNullExpressionValue(r2, "topicList");
                Iterator<T> r4 = r2.iterator();
            L6:
                if (r4.hasNext() == false) goto L8;
                PostInfo r5 = (PostInfo) r4.next();
                q r6 = q.a;
                Intrinsics.checkNotNullExpressionValue(r5, "it");
                BasePostInfo r7 = r6.e(r5);
                Intrinsics.e(r7);
                r3.add(r7);
            L8:
                com.yy.appbase.safelivedata.a<c0> r8 = this.a.Ye();
                Long r9 = this.b.page.offset;
                Intrinsics.checkNotNullExpressionValue(r9, "message.page.offset");
                long r10 = r9.longValue();
                Long r11 = this.b.page.total;
                Intrinsics.checkNotNullExpressionValue(r11, "message.page.total");
                if (r10 >= r11.longValue()) goto L11;
                boolean r12 = true;
            L12:
                r8.n(new s(r3, r12));
                return;
            L11:
                r12 = false;
                goto L12
            }
        }

        b(LikePostPresenter r1) {
            this.g = r1;
            super("GetLikePostInfoReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetLikePostInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.g.Ye().n(new g0(null, 1, null));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetLikePostInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetLikePostInfoRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L6;
            LikePostPresenter r5 = this.g;
            com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
            u.T(new a(r5, r3), 0, r0.a());
            return;
        }
    }

    public LikePostPresenter() {
        this.a = new com.yy.appbase.safelivedata.a();
        Page r0 = new Page.Builder().offset(0L).snap(0L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().offset(0)\n        .snap(0).build()");
        this.b = r0;
    }

    public static final /* synthetic */ void Xe(LikePostPresenter r0, Page r1) {
        r0.b = r1;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void C() {
        j.a.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void T() {
        j.a.d(this);
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<c0> Ye() {
        return this.a;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void h() {
        j.a.a(this);
        GetLikePostInfoReq r0 = new GetLikePostInfoReq.Builder().page(this.b).build();
        r.o().M(r0, new a(this));
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void i() {
        j.a.c(this);
        GetLikePostInfoReq r0 = new GetLikePostInfoReq.Builder().page(new Page.Builder().offset(0L).snap(this.b.snap).build()).build();
        r.o().M(r0, new b(this));
    }
}
