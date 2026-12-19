package com.yy.hiyo.bbs.bussiness.post.channelpost;

import androidx.lifecycle.t;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.q;
import com.yy.hiyo.bbs.base.service.g;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.bbs.bussiness.tag.bean.v;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.bbs.srv.mgr.GetChannelDigestPostsRes;
import net.ihago.bbs.srv.mgr.GetChannelPostsRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelPostVM {

    @NotNull
    public static final a h = null;

    @NotNull
    private final j a;
    private v b;

    @NotNull
    private final t<u<BasePostInfo>> c;

    @NotNull
    private final t<u<BasePostInfo>> d;

    @NotNull
    private final t<Boolean> e;

    @NotNull
    private String f;

    @NotNull
    private final List<BasePostInfo> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<GetChannelDigestPostsRes> {
        final /* synthetic */ v a;
        final /* synthetic */ boolean b;
        final /* synthetic */ ChannelPostVM c;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ v a;
            final /* synthetic */ GetChannelDigestPostsRes b;
            final /* synthetic */ boolean c;
            final /* synthetic */ ChannelPostVM d;

            public a(v r1, GetChannelDigestPostsRes r2, boolean r3, ChannelPostVM r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                v r0 = this.a;
                Long r1 = this.b.page.offset;
                Intrinsics.checkNotNullExpressionValue(r1, "it.page.offset");
                r0.g(r1.longValue());
                Long r2 = this.b.page.total;
                Intrinsics.checkNotNullExpressionValue(r2, "it.page.total");
                r0.i(r2.longValue());
                Long r3 = this.b.page.snap;
                Intrinsics.checkNotNullExpressionValue(r3, "it.page.snap");
                r0.h(r3.longValue());
                ArrayList r4 = new ArrayList();
                Iterator<PostInfo> r5 = this.b.posts.iterator();
            L4:
                if (r5.hasNext() == false) goto L9;
                PostInfo r6 = r5.next();
                q r7 = q.a;
                Intrinsics.checkNotNullExpressionValue(r6, "item");
                BasePostInfo r8 = r7.e(r6);
                if (r8 == null) goto L4;
                r4.add(r8);
                goto L4
            L9:
                if (this.c == false) goto L11;
                t r9 = ChannelPostVM.b(this.d);
                u r10 = new u(r4, this.a, null, 4, null);
            L12:
                r9.n(r10);
                return;
            L11:
                r9 = ChannelPostVM.c(this.d);
                r10 = new u(r4, this.a, null, 4, null);
                goto L12
            }
        }

        b(v r1, boolean r2, ChannelPostVM r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetChannelDigestPostsRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r7, @Nullable String r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (this.b == false) goto L5;
            t r10 = ChannelPostVM.b(this.c);
            Object r11 = new u(r.m(), new v(), null, 4, null);
        L6:
            r10.n(r11);
            return;
        L5:
            r10 = ChannelPostVM.a(this.c);
            r11 = Boolean.TRUE;
            goto L6
        }

        public void a(@Nullable GetChannelDigestPostsRes r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            if (r7 == null) goto L6;
            v r9 = this.a;
            boolean r0 = this.b;
            ChannelPostVM r1 = this.c;
            com.yy.weight.extensions.a.C2724a r4 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r9, r7, r0, r1), 0, r4.a());
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<GetChannelPostsRes> {
        final /* synthetic */ v a;
        final /* synthetic */ boolean b;
        final /* synthetic */ ChannelPostVM c;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ v a;
            final /* synthetic */ GetChannelPostsRes b;
            final /* synthetic */ boolean c;
            final /* synthetic */ ChannelPostVM d;

            public a(v r1, GetChannelPostsRes r2, boolean r3, ChannelPostVM r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                v r0 = this.a;
                Long r1 = this.b.page.offset;
                Intrinsics.checkNotNullExpressionValue(r1, "it.page.offset");
                r0.g(r1.longValue());
                Long r2 = this.b.page.total;
                Intrinsics.checkNotNullExpressionValue(r2, "it.page.total");
                r0.i(r2.longValue());
                Long r3 = this.b.page.snap;
                Intrinsics.checkNotNullExpressionValue(r3, "it.page.snap");
                r0.h(r3.longValue());
                m.l("ChannelPostVM", "offset: " + this.a.b() + ", total: " + this.a.d(), new Object[0]);
                ArrayList r4 = new ArrayList();
                Iterator<PostInfo> r5 = this.b.posts.iterator();
            L4:
                if (r5.hasNext() == false) goto L9;
                PostInfo r6 = r5.next();
                q r7 = q.a;
                Intrinsics.checkNotNullExpressionValue(r6, "item");
                BasePostInfo r8 = r7.e(r6);
                if (r8 == null) goto L4;
                r4.add(r8);
                goto L4
            L9:
                if (this.c == false) goto L11;
                t r9 = ChannelPostVM.b(this.d);
                u r10 = new u(r4, this.a, null, 4, null);
            L12:
                r9.n(r10);
                return;
            L11:
                r9 = ChannelPostVM.c(this.d);
                r10 = new u(r4, this.a, null, 4, null);
                goto L12
            }
        }

        c(v r1, boolean r2, ChannelPostVM r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetChannelPostsRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r7, @Nullable String r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (this.b == false) goto L5;
            t r10 = ChannelPostVM.b(this.c);
            Object r11 = new u(r.m(), new v(), null, 4, null);
        L6:
            r10.n(r11);
            return;
        L5:
            r10 = ChannelPostVM.a(this.c);
            r11 = Boolean.TRUE;
            goto L6
        }

        public void a(@Nullable GetChannelPostsRes r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            if (r7 == null) goto L6;
            v r9 = this.a;
            boolean r0 = this.b;
            ChannelPostVM r1 = this.c;
            com.yy.weight.extensions.a.C2724a r4 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r9, r7, r0, r1), 0, r4.a());
            return;
        }
    }

    static {
        h = new a(null);
    }

    public ChannelPostVM() {
        this.a = k.b(ChannelPostVM$channelPostService$2.INSTANCE);
        this.c = new t();
        this.d = new t();
        this.e = new t();
        this.f = "";
        this.g = new ArrayList();
    }

    public static final /* synthetic */ t a(ChannelPostVM r0) {
        return r0.e;
    }

    public static final /* synthetic */ t b(ChannelPostVM r0) {
        return r0.d;
    }

    public static final /* synthetic */ t c(ChannelPostVM r0) {
        return r0.c;
    }

    private final void e(String r4, v r5, boolean r6, long r7) {
        Page r8 = new Page.Builder().offset(Long.valueOf(r5.b())).limit(Long.valueOf(r7)).snap(Long.valueOf(r5.c())).build();
        g r9 = h();
        if (r9 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r8, "page");
        r9.w3(r8, r4, new b(r5, r6, this));
        return;
    }

    private final void g(String r4, v r5, boolean r6, long r7) {
        Page r8 = new Page.Builder().offset(Long.valueOf(r5.b())).limit(Long.valueOf(r7)).snap(Long.valueOf(r5.c())).build();
        g r9 = h();
        if (r9 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r8, "page");
        r9.xg(r8, r4, new c(r5, r6, this));
        return;
    }

    private final g h() {
        return (g) this.a.getValue();
    }

    public final void d(@NotNull String r8, long r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        this.f = r8;
        v r0 = new v();
        this.b = r0;
        r0.g(0);
        v r1 = this.b;
        if (r1 != null) goto L5;
        Intrinsics.x("pageInfo");
        r1 = null;
    L5:
        e(r8, r1, false, r9);
    }

    public final void f(@NotNull String r8, long r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        this.f = r8;
        v r0 = new v();
        this.b = r0;
        r0.g(0);
        v r1 = this.b;
        if (r1 != null) goto L5;
        Intrinsics.x("pageInfo");
        r1 = null;
    L5:
        g(r8, r1, false, r9);
    }

    @NotNull
    public final t<Boolean> i() {
        return this.e;
    }

    @NotNull
    public final t<u<BasePostInfo>> j() {
        return this.d;
    }

    @NotNull
    public final t<u<BasePostInfo>> k() {
        return this.c;
    }

    public final void l() {
        String r1 = this.f;
        v r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("pageInfo");
        r0 = null;
    L5:
        e(r1, r0, true, 8);
    }

    public final void m(long r10) {
        v r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("pageInfo");
        r0 = null;
    L5:
        r0.g(r10);
        String r4 = this.f;
        v r11 = this.b;
        if (r11 != null) goto L8;
        Intrinsics.x("pageInfo");
        v r5 = null;
    L9:
        g(r4, r5, true, 8);
        return;
    L8:
        r5 = r11;
        goto L9
    }
}
