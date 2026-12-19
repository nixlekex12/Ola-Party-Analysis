package com.yy.hiyo.bbs.bussiness.musicmaster;

import androidx.lifecycle.t;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.q;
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
import net.ihago.bbs.srv.mgr.GetUserPostInfoRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class MusicMasterListVM {

    @NotNull
    public static final a i = null;

    @NotNull
    private final j a;
    private v b;

    @NotNull
    private final t<u<BasePostInfo>> c;

    @NotNull
    private final t<u<BasePostInfo>> d;

    @NotNull
    private final t<Boolean> e;
    private long f;

    @NotNull
    private String g;

    @NotNull
    private final List<BasePostInfo> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<GetUserPostInfoRes> {
        final /* synthetic */ v a;
        final /* synthetic */ boolean b;
        final /* synthetic */ MusicMasterListVM c;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ v a;
            final /* synthetic */ GetUserPostInfoRes b;
            final /* synthetic */ boolean c;
            final /* synthetic */ MusicMasterListVM d;

            public a(v r1, GetUserPostInfoRes r2, boolean r3, MusicMasterListVM r4) {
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
                if (r5.hasNext() == false) goto L27;
                PostInfo r6 = r5.next();
                q r7 = q.a;
                Intrinsics.checkNotNullExpressionValue(r6, "item");
                BasePostInfo r8 = r7.e(r6);
                if (r8 == null) goto L4;
                Iterator r9 = MusicMasterListVM.c(this.d).iterator();
            L9:
                if (r9.hasNext() == false) goto L23;
                Object r10 = r9.next();
                BasePostInfo r11 = (BasePostInfo) r10;
                String r12 = r11.getPostId();
                boolean r13 = false;
                if (r12 != null) goto L13;
            L16:
                boolean r14 = true;
            L17:
                if (r14 == true) goto L21;
                if (Intrinsics.c(r11.getPostId(), r8.getPostId()) == false) goto L21;
                r13 = true;
            L21:
                if (r13 == false) goto L9;
            L24:
                if (r10 != null) goto L4;
                r4.add(r8);
                MusicMasterListVM.c(this.d).add(r8);
                goto L4
            L13:
                if (r12.length() == 0) goto L16;
                r14 = false;
                goto L17
            L23:
                r10 = null;
                goto L24
            L27:
                if (this.c == false) goto L29;
                t r15 = MusicMasterListVM.b(this.d);
                u r16 = new u(r4, this.a, null, 4, null);
            L30:
                r15.n(r16);
                return;
            L29:
                r15 = MusicMasterListVM.d(this.d);
                r16 = new u(r4, this.a, null, 4, null);
                goto L30
            }
        }

        b(v r1, boolean r2, MusicMasterListVM r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetUserPostInfoRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r7, @Nullable String r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (this.b == false) goto L5;
            t r10 = MusicMasterListVM.b(this.c);
            Object r11 = new u(r.m(), new v(), null, 4, null);
        L6:
            r10.n(r11);
            return;
        L5:
            r10 = MusicMasterListVM.a(this.c);
            r11 = Boolean.TRUE;
            goto L6
        }

        public void a(@Nullable GetUserPostInfoRes r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            if (r7 == null) goto L6;
            v r9 = this.a;
            boolean r0 = this.b;
            MusicMasterListVM r1 = this.c;
            com.yy.weight.extensions.a.C2724a r4 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r9, r7, r0, r1), 0, r4.a());
            return;
        }
    }

    static {
        i = new a(null);
    }

    public MusicMasterListVM() {
        this.a = k.b(MusicMasterListVM$userPostListService$2.INSTANCE);
        this.c = new t();
        this.d = new t();
        this.e = new t();
        this.g = "";
        this.h = new ArrayList();
    }

    public static final /* synthetic */ t a(MusicMasterListVM r0) {
        return r0.e;
    }

    public static final /* synthetic */ t b(MusicMasterListVM r0) {
        return r0.d;
    }

    public static final /* synthetic */ List c(MusicMasterListVM r0) {
        return r0.h;
    }

    public static final /* synthetic */ t d(MusicMasterListVM r0) {
        return r0.c;
    }

    private final void g(long r10, v r12, PostInfo r13, boolean r14) {
        if (r14 == true) goto L4;
        this.h.clear();
    L4:
        Page r5 = new Page.Builder().offset(Long.valueOf(r12.b())).snap(Long.valueOf(r12.c())).build();
        com.yy.hiyo.bbs.base.service.g r1 = j();
        if (r1 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r5, "page");
        r1.in(r10, r13, r5, 1, new b(r12, r14, this));
        return;
    }

    private final com.yy.hiyo.bbs.base.service.g j() {
        return (com.yy.hiyo.bbs.base.service.g) this.a.getValue();
    }

    @NotNull
    public final t<Boolean> e() {
        return this.e;
    }

    @NotNull
    public final t<u<BasePostInfo>> f() {
        return this.d;
    }

    public final void h(long r8) {
        this.f = r8;
        v r0 = new v();
        this.b = r0;
        r0.g(0);
        v r1 = this.b;
        if (r1 != null) goto L5;
        Intrinsics.x("pageInfo");
        r1 = null;
    L5:
        g(r8, r1, null, false);
    }

    @NotNull
    public final t<u<BasePostInfo>> i() {
        return this.c;
    }

    public final void k() {
        long r1 = this.f;
        v r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("pageInfo");
        r0 = null;
    L5:
        g(r1, r0, null, true);
    }
}
