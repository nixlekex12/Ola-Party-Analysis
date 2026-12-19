package com.yy.hiyo.bbs.bussiness.tag.channels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.bbs.bussiness.tag.bean.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final a f = null;

    @NotNull
    private final String a;

    @NotNull
    private final t<Boolean> b;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.bean.i> c;

    @NotNull
    private final v d;

    @NotNull
    private final t<Boolean> e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.channels.b$b, reason: collision with other inner class name */
    public static final class C1119b implements com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> {
        final /* synthetic */ b a;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.bussiness.tag.bean.i>>> b;

        C1119b(b r1, t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.bussiness.tag.bean.i>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            this.a.c().q(Boolean.FALSE);
            this.a.b().q(Boolean.valueOf(this.a.a().e()));
            this.b.q(com.yy.appbase.common.m.a.a(r3, r5));
        }

        public void b(@Nullable u<com.yy.hiyo.bbs.bussiness.tag.bean.i> r5) {
            this.a.c().q(Boolean.FALSE);
            ArrayList r0 = new ArrayList();
            if (r5 == null) goto L5;
            this.a.a().h(r5.b().c());
            this.a.a().g(r5.b().b());
            this.a.a().i(r5.b().d());
            r0.addAll(r5.a());
        L5:
            this.a.d().addAll(r0);
            this.a.b().q(Boolean.valueOf(this.a.a().e()));
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r0, this.a.a().e())));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(u<com.yy.hiyo.bbs.bussiness.tag.bean.i> r1) {
            b(r1);
        }
    }

    public static final class c implements com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> {
        final /* synthetic */ b a;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.bussiness.tag.bean.i>>> b;

        c(b r1, t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.bussiness.tag.bean.i>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            this.a.c().q(Boolean.FALSE);
            this.a.b().q(Boolean.valueOf(this.a.a().e()));
            this.b.q(com.yy.appbase.common.m.a.a(r3, r5));
        }

        public void b(@Nullable u<com.yy.hiyo.bbs.bussiness.tag.bean.i> r5) {
            this.a.c().q(Boolean.FALSE);
            this.a.d().clear();
            ArrayList r0 = new ArrayList();
            if (r5 != null) goto L5;
            this.a.a().h(0);
            this.a.a().g(0);
            this.a.a().i(0);
        L6:
            this.a.d().addAll(r0);
            this.a.b().q(Boolean.valueOf(this.a.a().e()));
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.j(r0, this.a.a().e())));
            return;
        L5:
            this.a.a().h(r5.b().c());
            this.a.a().g(r5.b().b());
            this.a.a().i(r5.b().d());
            r0.addAll(r5.a());
            goto L6
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(u<com.yy.hiyo.bbs.bussiness.tag.bean.i> r1) {
            b(r1);
        }
    }

    static {
        f = new a(null);
    }

    public b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        this.a = r2;
        t<Boolean> r3 = new t();
        this.b = r3;
        this.c = new ArrayList();
        this.d = new v();
        this.e = new t();
        r3.q(Boolean.FALSE);
    }

    @NotNull
    public final v a() {
        return this.d;
    }

    @NotNull
    public final t<Boolean> b() {
        return this.e;
    }

    @NotNull
    public final t<Boolean> c() {
        return this.b;
    }

    @NotNull
    public final List<com.yy.hiyo.bbs.bussiness.tag.bean.i> d() {
        return this.c;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.bussiness.tag.bean.i>>> e() {
        this.b.q(Boolean.TRUE);
        t r0 = new t();
        com.yy.hiyo.bbs.bussiness.tag.channels.c.a.c(this.a, this.d, new C1119b(this, r0));
        return r0;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.bussiness.tag.bean.i>>> f() {
        this.b.q(Boolean.TRUE);
        t r0 = new t();
        v r1 = new v();
        r1.h(this.d.c());
        r1.g(0);
        com.yy.hiyo.bbs.bussiness.tag.channels.c.a.c(this.a, r1, new c(this, r0));
        return r0;
    }
}
