package com.yy.hiyo.user.profile.bbs;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.data.BBSBlockBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import common.Page;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetUserPostInfoRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NewUserPostListVM {

    @NotNull
    public static final a l = null;
    private final long a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private e c;

    @NotNull
    private final t<d<e0>> d;

    @NotNull
    private final t<d<e0>> e;

    @NotNull
    private final t<Boolean> f;

    @NotNull
    private final t<com.yy.hiyo.user.profile.bbs.data.a> g;

    @NotNull
    private final t<com.yy.hiyo.bbs.base.bean.d> h;

    @NotNull
    private final List<BasePostInfo> i;
    private volatile long j;
    private volatile long k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<GetUserPostInfoRes> {
        final /* synthetic */ boolean a;
        final /* synthetic */ NewUserPostListVM b;
        final /* synthetic */ e c;

        b(boolean r1, NewUserPostListVM r2, e r3) {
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
            if (this.a == false) goto L5;
            NewUserPostListVM.k(this.b, 0);
            t r10 = NewUserPostListVM.d(this.b);
            Object r11 = new d(r.m(), new e(), null, 4, null);
        L6:
            r10.n(r11);
            return;
        L5:
            NewUserPostListVM.l(this.b, 0);
            r10 = NewUserPostListVM.b(this.b);
            r11 = Boolean.TRUE;
            goto L6
        }

        public void a(@Nullable GetUserPostInfoRes r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            if (this.a == false) goto L8;
            if (NewUserPostListVM.e(this.b) == 0) goto L10;
            com.yy.hiyo.bbs.base.a.a.h(10, NewUserPostListVM.e(this.b), "no_token");
            NewUserPostListVM.k(this.b, 0);
        L10:
            this.b.x(r7, this.a, this.c);
            return;
        L8:
            if (NewUserPostListVM.g(this.b) == 0) goto L10;
            com.yy.hiyo.bbs.base.a.a.j(10, NewUserPostListVM.g(this.b), "no_token");
            NewUserPostListVM.l(this.b, 0);
            goto L10
        }
    }

    static {
        l = new a(null);
    }

    public NewUserPostListVM(long r1) {
        this.a = r1;
        this.b = kotlin.k.b(NewUserPostListVM$userPostListService$2.INSTANCE);
        this.d = new t();
        this.e = new t();
        this.f = new t();
        this.g = new t();
        this.h = new t();
        this.i = new ArrayList();
    }

    public static /* synthetic */ void a(Function1 r0, ArrayList r1) {
        z(r0, r1);
    }

    public static final /* synthetic */ t b(NewUserPostListVM r0) {
        return r0.f;
    }

    public static final /* synthetic */ t c(NewUserPostListVM r0) {
        return r0.g;
    }

    public static final /* synthetic */ t d(NewUserPostListVM r0) {
        return r0.e;
    }

    public static final /* synthetic */ long e(NewUserPostListVM r2) {
        return r2.k;
    }

    public static final /* synthetic */ List f(NewUserPostListVM r0) {
        return r0.i;
    }

    public static final /* synthetic */ long g(NewUserPostListVM r2) {
        return r2.j;
    }

    public static final /* synthetic */ t h(NewUserPostListVM r0) {
        return r0.h;
    }

    public static final /* synthetic */ t i(NewUserPostListVM r0) {
        return r0.d;
    }

    public static final /* synthetic */ String j(NewUserPostListVM r0) {
        return r0.r();
    }

    public static final /* synthetic */ void k(NewUserPostListVM r0, long r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void l(NewUserPostListVM r0, long r1) {
        r0.j = r1;
    }

    private final String r() {
        com.yy.hiyo.bbs.base.service.g r0 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        if (r0 == null) goto L11;
        LiveData<com.yy.hiyo.bbs.base.bean.b> r1 = r0.w1();
        if (r1 == null) goto L11;
        com.yy.hiyo.bbs.base.bean.b r2 = r1.f();
        if (r2 == null) goto L11;
        String r3 = r2.w();
        if (r3 == null) goto L11;
    L13:
        if (kotlin.text.h.C(r3) == true) goto L17;
        String r4 = String.format(r3, Arrays.copyOf(new Object[]{Long.valueOf(this.a)}, 1));
        Intrinsics.checkNotNullExpressionValue(r4, "format(this, *args)");
        return r4;
    L17:
        return "";
    L11:
        r3 = "";
        goto L13
    }

    public static /* synthetic */ void u(NewUserPostListVM r0, long r1, boolean r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r3 = false;
    L5:
        r0.t(r1, r3);
    }

    private final void v(long r8, e r10, PostInfo r11, boolean r12) {
        if (r12 == true) goto L11;
        List<BasePostInfo> r0 = this.i;
        monitor-enter(r0);
        this.i.clear();     // Catch: Throwable -> L8
        Unit r1 = Unit.a;     // Catch: Throwable -> L8
        monitor-exit(r0);
    L8:
        th = move-exception;
        throw th;
    L11:
        Page r5 = new Page.Builder().offset(Long.valueOf(r10.a())).limit(6L).snap(Long.valueOf(r10.b())).build();
        com.yy.hiyo.bbs.base.service.g r2 = w();
        if (r2 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue(r5, "page");
        r2.HB(r8, r11, r5, new b(r12, this, r10));
        return;
    }

    private final com.yy.hiyo.bbs.base.service.g w() {
        return (com.yy.hiyo.bbs.base.service.g) this.b.getValue();
    }

    private final void y(final Function1<? super ArrayList<BBSBlockBean>, Unit> r4) {
        o r0 = (o) ServiceManagerProxy.getService(o.class);
        if (r0 == null) goto L5;
        com.yy.appbase.data.j r1 = r0.Pk(BBSBlockBean.class);
    L6:
        if (r1 == null) goto L8;
        r1.F(new l(r4));
        return;
    L8:
        r4.invoke(null);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void z(Function1 r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.invoke(r2);
    }

    public final void A(long r11) {
        if (this.c != null) goto L5;
        this.c = new e();
    L5:
        this.k = System.currentTimeMillis();
        com.yy.hiyo.bbs.base.a.a.g(10, this.k);
        e r7 = this.c;
        Intrinsics.e(r7);
        v(r11, r7, null, true);
    }

    @NotNull
    public final t<Boolean> m() {
        return this.f;
    }

    @NotNull
    public final t<com.yy.hiyo.user.profile.bbs.data.a> n() {
        return this.g;
    }

    @NotNull
    public final t<d<e0>> o() {
        return this.e;
    }

    @NotNull
    public final t<com.yy.hiyo.bbs.base.bean.d> p() {
        return this.h;
    }

    @NotNull
    public final t<d<e0>> q() {
        return this.d;
    }

    public final long s() {
        return this.a;
    }

    public final void t(long r10, boolean r12) {
        if (r12 == false) goto L4;
        this.j = System.currentTimeMillis();
        com.yy.hiyo.bbs.base.a.a.i(10, this.j);
    L4:
        e r6 = new e();
        this.c = r6;
        Intrinsics.e(r6);
        v(r10, r6, null, false);
    }

    public final void x(@Nullable final GetUserPostInfoRes r8, final boolean r9, @NotNull final e r10) {
        Intrinsics.checkNotNullParameter(r10, "pageInfo");
        if (r9 == true) goto L12;
        List<BasePostInfo> r0 = this.i;
        monitor-enter(r0);
        this.i.clear();     // Catch: Throwable -> L9
        Unit r1 = Unit.a;     // Catch: Throwable -> L9
        monitor-exit(r0);
    L9:
        th = move-exception;
        throw th;
    L12:
        if (r8 == null) goto L17;
        y(new NewUserPostListVM$handlePostData$2$1(r10, r8, r9, r8, this));
        return;
    }
}
