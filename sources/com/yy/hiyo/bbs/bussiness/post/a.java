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
import net.ihago.bbs.srv.mgr.HagoTVSceneType;
import net.ihago.bbs.srv.mgr.ListHagoTVVideoReq;
import net.ihago.bbs.srv.mgr.ListHagoTVVideoRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a implements com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;
    private static final long c = 0;

    @Nullable
    private static com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e d;
    private static boolean e;

    @Nullable
    private static Page f;

    @NotNull
    private static String g;

    @NotNull
    private static HagoTVSceneType h;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1090a extends k<ListHagoTVVideoRes> {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.a$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1091a implements Runnable {
            final /* synthetic */ ListHagoTVVideoRes a;

            public RunnableC1091a(ListHagoTVVideoRes r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.a.i(this.a);
            }
        }

        C1090a() {
            super("ListHagoTVVideoRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ListHagoTVVideoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r6, int r7) {
            super.u(r6, r7);
            a.d(false);
            a r1 = a.a;
            m.l(r1.h(), "ListHagoTVVideoRes onError=" + r6 + ", code=" + r7, new Object[0]);
            r1.i(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ListHagoTVVideoRes) r1, r2, r4);
        }

        public void x(@NotNull ListHagoTVVideoRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            a.d(false);
            a r0 = a.a;
            m.l(r0.h(), "ListHagoTVVideoRes onResponse code=" + r6, new Object[0]);
            if (q(r6) == false) goto L5;
            u.T(new RunnableC1091a(r5), 0, com.yy.weight.extensions.a.C2724a.b.a());
            return;
        L5:
            r0.i(null);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e r0 = a.c();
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
            com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e r0 = a.c();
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
        a = new a();
        b = "HagoTvPostListenerProxy";
        c = 10;
        g = "";
        h = HagoTVSceneType.Square_Scene;
    }

    private a() {
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e c() {
        return d;
    }

    public static final /* synthetic */ void d(boolean r0) {
        e = r0;
    }

    private final void g(Page r5) {
        ListHagoTVVideoReq.Builder r0 = new ListHagoTVVideoReq.Builder();
        if (r5 != null) goto L5;
        Page r1 = new Page.Builder().limit(Long.valueOf(c)).offset(0L).build();
    L6:
        ListHagoTVVideoReq r2 = r0.page(r1).tag(g).scene(Long.valueOf(h.getValue())).build();
        m.l(b, "begin requestmtvlist==== tagid =" + g + " page = " + r5, new Object[0]);
        r.o().M(r2, new C1090a());
        return;
    L5:
        r1 = r5;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d
    public void a(@Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e r1) {
        d = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d
    public void b() {
        if (e == true) goto L6;
        e = true;
        g(f);
        return;
    }

    public final void e(@Nullable BasePostInfo r2, @NotNull HagoTVSceneType r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        if (r2 == null) goto L6;
        String r4 = r2.getTagId();
        if (r4 == null) goto L6;
    L7:
        g = r4;
        h = r3;
        f = null;
        m.l(b, "INIT TAGINFO " + g + "  " + h, new Object[0]);
        return;
    L6:
        r4 = "";
        goto L7
    }

    public final void f() {
        d = null;
        e = false;
        f = null;
        g = "";
    }

    @NotNull
    public final String h() {
        return b;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.ArrayList] */
    public final void i(@Nullable ListHagoTVVideoRes r9) {
        if (r9 != null) goto L6;
        Runnable r10 = new b();
    L5:
        u.X(r10, 0);
        return;
    L6:
        f = r9.page;
        String r2 = r9.next_tag;
        Intrinsics.checkNotNullExpressionValue(r2, "message.next_tag");
        g = r2;
        Ref$ObjectRef r3 = new Ref$ObjectRef();
        r3.element = new ArrayList();
        List<PostInfo> r4 = r9.posts;
        Intrinsics.checkNotNullExpressionValue(r4, "message.posts");
        Iterator<T> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L12;
        PostInfo r6 = (PostInfo) r5.next();
        q r7 = q.a;
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        String r8 = r9.token;
        Intrinsics.checkNotNullExpressionValue(r8, "message.token");
        BasePostInfo r11 = r7.f(r6, r8);
        if (r11 == null) goto L8;
        ((List) r3.element).add(r11);
        goto L8
    L12:
        m.l(b, "REQUEST LIST==== " + ((List) r3.element).size(), new Object[0]);
        r10 = new c(r3);
        goto L5
    }
}
