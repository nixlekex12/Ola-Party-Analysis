package com.yy.hiyo.bbs.bussiness.tag.square;

import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l1 {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.bbs.base.bean.a1 a;

    @NotNull
    private final androidx.lifecycle.t<Boolean> b;

    @NotNull
    private final List<com.yy.hiyo.bbs.base.bean.e0> c;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.bean.v d;
    private long e;
    private boolean f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> {
        final /* synthetic */ l1 a;
        final /* synthetic */ androidx.lifecycle.t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> b;

        b(l1 r1, androidx.lifecycle.t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("BbsSquareTopicPageDataRepository", "requestLoadMore(" + this.a.a() + ") error, code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.c().q(Boolean.FALSE);
            this.b.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r6) {
            com.yy.base.logger.m.l("BbsSquareTopicPageDataRepository", "requestLoadMore(" + this.a.a() + ") success", new Object[0]);
            com.yy.base.logger.m.o();
            this.a.c().q(Boolean.FALSE);
            ArrayList r0 = new ArrayList();
            if (r6 == null) goto L20;
            this.a.a().h(r6.b().c());
            this.a.a().g(r6.b().b());
            this.a.a().i(r6.b().d());
            LinkedHashSet r1 = new LinkedHashSet();
            Iterator<T> r2 = this.a.e().iterator();
        L6:
            if (r2.hasNext() == false) goto L12;
            com.yy.hiyo.bbs.base.bean.e0 r3 = (com.yy.hiyo.bbs.base.bean.e0) r2.next();
            if ((r3 instanceof BasePostInfo) == false) goto L6;
            String r4 = ((BasePostInfo) r3).getPostId();
            if (r4 == null) goto L6;
            r1.add(r4);
            goto L6
        L12:
            Iterator<T> r7 = r6.a().iterator();
        L14:
            if (r7.hasNext() == false) goto L20;
            com.yy.hiyo.bbs.base.bean.e0 r5 = (com.yy.hiyo.bbs.base.bean.e0) r7.next();
            if ((r5 instanceof BasePostInfo) == false) goto L19;
            if (kotlin.collections.r.Y(r1, ((BasePostInfo) r5).getPostId()) == true) goto L14;
        L19:
            r0.add(r5);
        L20:
            this.a.e().addAll(r0);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r0, this.a.a().e())));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r1) {
            b(r1);
        }
    }

    public static final class c implements com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> {
        final /* synthetic */ l1 a;
        final /* synthetic */ androidx.lifecycle.t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> b;

        c(l1 r1, androidx.lifecycle.t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("BbsSquareTopicPageDataRepository", "requestRefresh error, code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.c().q(Boolean.FALSE);
            this.b.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r5) {
            com.yy.base.logger.m.l("BbsSquareTopicPageDataRepository", "requestRefresh success", new Object[0]);
            com.yy.base.logger.m.o();
            this.a.h(true);
            this.a.c().q(Boolean.FALSE);
            this.a.e().clear();
            ArrayList r0 = new ArrayList();
            if (r5 == null) goto L5;
            this.a.a().h(r5.b().c());
            this.a.a().g(r5.b().b());
            this.a.a().i(r5.b().d());
            r0.addAll(r5.a());
        L6:
            this.a.e().addAll(r0);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.j(r0, this.a.a().e())));
            this.a.i(System.currentTimeMillis());
            return;
        L5:
            this.a.a().h(0);
            this.a.a().g(0);
            this.a.a().i(0);
            goto L6
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r1) {
            b(r1);
        }
    }

    static {
        g = new a(null);
    }

    public l1(@NotNull com.yy.hiyo.bbs.base.bean.a1 r2) {
        Intrinsics.checkNotNullParameter(r2, "topic");
        this.a = r2;
        androidx.lifecycle.t<Boolean> r3 = new androidx.lifecycle.t();
        this.b = r3;
        this.c = new ArrayList();
        this.d = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
        r3.q(Boolean.FALSE);
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.v a() {
        return this.d;
    }

    public final boolean b() {
        return this.f;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> c() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.bbs.base.bean.a1 d() {
        return this.a;
    }

    @NotNull
    public final List<com.yy.hiyo.bbs.base.bean.e0> e() {
        return this.c;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> f() {
        com.yy.base.logger.m.l("BbsSquareTopicPageDataRepository", "requestLoadMore(" + this.d + ')', new Object[0]);
        this.b.q(Boolean.TRUE);
        androidx.lifecycle.t r0 = new androidx.lifecycle.t();
        w0.i(w0.a, this.a.a(), this.d, new b(this, r0), false, 8, null);
        return r0;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> g(boolean r6) {
        this.b.q(Boolean.TRUE);
        androidx.lifecycle.t r0 = new androidx.lifecycle.t();
        com.yy.hiyo.bbs.bussiness.tag.bean.v r1 = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
        r1.h(this.d.c());
        r1.g(0);
        com.yy.base.logger.m.l("BbsSquareTopicPageDataRepository", "requestRefresh", new Object[0]);
        w0.a.h(this.a.a(), r1, new c(this, r0), r6);
        return r0;
    }

    public final void h(boolean r1) {
        this.f = r1;
    }

    public final void i(long r1) {
        this.e = r1;
    }
}
