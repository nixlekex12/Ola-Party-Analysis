package com.yy.hiyo.bbs.bussiness.post;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.q;
import com.yy.hiyo.bbs.bussiness.common.g0;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.ListSquareVideoReq;
import net.ihago.bbs.srv.mgr.ListSquareVideoRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class g implements com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d {

    @NotNull
    public static final g a = null;

    @NotNull
    private static final String b = null;
    private static final long c = 0;

    @Nullable
    private static com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e d;
    private static boolean e;

    @Nullable
    private static Page f;

    @Nullable
    private static String g;

    @SourceDebugExtension
    public static final class a extends k<ListSquareVideoRes> {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.g$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1095a implements Runnable {
            final /* synthetic */ ListSquareVideoRes a;

            public RunnableC1095a(ListSquareVideoRes r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                g.a.i(this.a);
            }
        }

        a() {
            super("ListSquareVideoRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ListSquareVideoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r6, int r7) {
            super.u(r6, r7);
            g r0 = g.a;
            r0.h(false);
            m.l(r0.f(), "ListSquareVideoRes onError=" + r6 + ", code=" + r7, new Object[0]);
            r0.i(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ListSquareVideoRes) r1, r2, r4);
        }

        public void x(@NotNull ListSquareVideoRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            g r9 = g.a;
            r9.h(false);
            m.l(r9.f(), "ListSquareVideoRes onResponse code=" + r6, new Object[0]);
            if (q(r6) == false) goto L5;
            u.T(new RunnableC1095a(r5), 0, com.yy.weight.extensions.a.C2724a.b.a());
            return;
        L5:
            r9.i(null);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e r0 = g.c();
            if (r0 == null) goto L6;
            r0.Qb(new g0(null, 1, null));
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Ref$ObjectRef a;

        public c(Ref$ObjectRef r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e r0 = g.c();
            if (r0 == null) goto L10;
            T r2 = this.a.element;
            List r3 = (List) r2;
            if (((List) r2).size() <= 0) goto L7;
            boolean r4 = true;
        L8:
            r0.Qb(new com.yy.hiyo.bbs.bussiness.common.a(r3, r4));
            return;
        L7:
            r4 = false;
            goto L8
        }
    }

    static {
        a = new g();
        b = "PureVideoPostListenerProxy";
        c = 10;
    }

    private g() {
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e c() {
        return d;
    }

    private final void e(Page r4) {
        ListSquareVideoReq.Builder r0 = new ListSquareVideoReq.Builder();
        if (r4 != null) goto L5;
        r4 = new Page.Builder().limit(Long.valueOf(c)).offset(0L).build();
    L5:
        ListSquareVideoReq r5 = r0.page(r4).post_id(g).build();
        r.o().M(r5, new a());
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d
    public void a(@Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e r1) {
        d = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d
    public void b() {
        if (e == true) goto L6;
        e = true;
        e(f);
        return;
    }

    public final void d() {
        d = null;
        e = false;
        f = null;
        g = null;
    }

    @NotNull
    public final String f() {
        return b;
    }

    public final void g(@Nullable String r1) {
        g = r1;
    }

    public final void h(boolean r1) {
        e = r1;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.ArrayList] */
    public final void i(@Nullable ListSquareVideoRes r9) {
        if (r9 != null) goto L6;
        Runnable r10 = new b();
    L5:
        u.X(r10, 0);
        return;
    L6:
        f = r9.page;
        Ref$ObjectRef r2 = new Ref$ObjectRef();
        r2.element = new ArrayList();
        List<PostInfo> r3 = r9.posts;
        Intrinsics.checkNotNullExpressionValue(r3, "message.posts");
        Iterator<T> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L12;
        PostInfo r5 = (PostInfo) r4.next();
        q r6 = q.a;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        String r7 = r9.token;
        Intrinsics.checkNotNullExpressionValue(r7, "message.token");
        BasePostInfo r8 = r6.f(r5, r7);
        if (r8 == null) goto L8;
        ((List) r2.element).add(r8);
        goto L8
    L12:
        m.l(b, "REQUEST LIST==== " + ((List) r2.element).size(), new Object[0]);
        r10 = new c(r2);
        goto L5
    }
}
