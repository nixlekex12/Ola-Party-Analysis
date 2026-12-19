package com.yy.game.gamemodule.argame;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class v {

    @NotNull
    private final a a;

    @NotNull
    private final String b;

    @Nullable
    private com.yy.hiyo.videorecord.e c;

    @NotNull
    private String d;

    @NotNull
    private String e;
    private boolean f;

    @NotNull
    private final androidx.lifecycle.t<Boolean> g;
    private boolean h;

    @NotNull
    private String i;

    @NotNull
    private final com.yy.hiyo.videorecord.e.c j;

    public interface a {
        void a();

        void b();

        @Nullable
        ViewGroup getContainer();

        void p1();
    }

    public static final class b implements com.yy.hiyo.videorecord.e.a {
        final /* synthetic */ v a;

        b(v r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.e.a
        public void onError() {
            this.a.q(false);
        }

        @Override // com.yy.hiyo.videorecord.e.a
        public void onSuccess() {
            this.a.q(false);
            v r0 = this.a;
            v.e(r0, r0.m());
        }
    }

    public static final class c implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ v a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.hiyo.videorecord.e.a c;

        public static final class a implements com.yy.hiyo.videorecord.e.a {
            final /* synthetic */ v a;
            final /* synthetic */ com.yy.hiyo.videorecord.e.a b;

            a(v r1, com.yy.hiyo.videorecord.e.a r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.videorecord.e.a
            public void onError() {
                com.yy.base.logger.m.d(v.d(this.a), "添加合成视屏失败", new Object[0]);
                this.b.onError();
            }

            @Override // com.yy.hiyo.videorecord.e.a
            public void onSuccess() {
                com.yy.base.logger.m.l(v.d(this.a), "添加合成视屏成功", new Object[0]);
                this.b.onSuccess();
            }
        }

        c(v r1, String r2, com.yy.hiyo.videorecord.e.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "filePath");
            com.yy.hiyo.videorecord.e r0 = v.c(this.a);
            if (r0 == null) goto L6;
            r0.b(this.b, r6, new a(this.a, this.c));
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            this.c.onError();
        }
    }

    public static final class d implements com.yy.hiyo.videorecord.e.c {
        final /* synthetic */ v a;

        d(v r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.e.c
        public void onComplete() {
            this.a.l().a();
        }

        @Override // com.yy.hiyo.videorecord.e.c
        public void onError() {
        }

        @Override // com.yy.hiyo.videorecord.e.c
        public void onStart() {
            this.a.l().b();
        }
    }

    public static final class e implements com.yy.hiyo.videorecord.e.c {
        final /* synthetic */ v a;
        final /* synthetic */ com.yy.hiyo.videorecord.e.c b;

        e(v r1, com.yy.hiyo.videorecord.e.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.videorecord.e.c
        public void onComplete() {
            this.a.n().n(Boolean.FALSE);
            com.yy.hiyo.videorecord.e.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onComplete();
            return;
        }

        @Override // com.yy.hiyo.videorecord.e.c
        public void onError() {
            this.a.n().n(Boolean.FALSE);
            com.yy.hiyo.videorecord.e.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError();
            return;
        }

        @Override // com.yy.hiyo.videorecord.e.c
        public void onStart() {
        }
    }

    public static final class f implements com.yy.hiyo.videorecord.e.b {
        final /* synthetic */ v a;
        final /* synthetic */ String b;

        f(v r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.videorecord.e.b
        public void onPrepared() {
            this.a.r(true);
            v.b(this.a, this.b);
        }
    }

    public v(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "mCallback");
        this.a = r2;
        this.b = "VideoPreviewPresent";
        this.d = "";
        this.e = "";
        this.g = new androidx.lifecycle.t();
        this.i = "";
        this.j = new d(this);
    }

    public static /* synthetic */ void a(v r0, View r1) {
        j(r0, r1);
    }

    public static final /* synthetic */ void b(v r0, String r1) {
        r0.g(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.videorecord.e c(v r0) {
        return r0.c;
    }

    public static final /* synthetic */ String d(v r0) {
        return r0.b;
    }

    public static final /* synthetic */ void e(v r0, com.yy.hiyo.videorecord.e.c r1) {
        r0.o(r1);
    }

    private final void g(String r4) {
        if (com.yy.appbase.extension.a.a(this.g.f()) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.videorecord.bean.a r0 = new com.yy.hiyo.videorecord.bean.a();
        if (this.i.length() <= 0) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L14;
        r0.d(this.i);
        com.yy.hiyo.videorecord.e r2 = this.c;
        if (r2 == null) goto L14;
        r2.d(r0);
    L14:
        if (p1.E(r4) == false) goto L16;
        o(this.j);
        return;
    L16:
        this.h = true;
        h(r4, new b(this));
        return;
    L8:
        r1 = false;
        goto L9
    }

    private final void h(String r4, com.yy.hiyo.videorecord.e.a r5) {
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.game.framework.f.a;
        Intrinsics.checkNotNullExpressionValue(r1, "ar_bg_yellow");
        r0.c(r1, new c(this, r4, r5));
    }

    private final void i(com.yy.hiyo.videorecord.e.b r4, String r5) {
        com.yy.base.logger.m.l(this.b, "createEditPlayer", new Object[0]);
        ViewGroup r0 = this.a.getContainer();
        if (r0 == null) goto L5;
        com.yy.hiyo.videorecord.e r1 = ((com.yy.hiyo.videorecord.s) ServiceManagerProxy.c().U(com.yy.hiyo.videorecord.s.class)).xl();
        r1.c(r0, r5, r4);
        this.c = r1;
    L5:
        com.yy.hiyo.videorecord.e r6 = this.c;
        if (r6 == null) goto L9;
        r6.setOnClickListener(new u(this));
        return;
    }

    private static final void j(v r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.p1();
    }

    private final void o(com.yy.hiyo.videorecord.e.c r3) {
        com.yy.hiyo.videorecord.e r0 = this.c;
        if (r0 == null) goto L5;
        r0.a(new e(this, r3));
    L5:
        this.g.n(Boolean.TRUE);
        if (r3 == null) goto L9;
        r3.onStart();
        return;
    }

    public final void f() {
        com.yy.base.logger.m.l(this.b, "changePreviewStatus , isPrepared" + this.f + "\nisCombineing=" + this.h + "\nisplaying=" + this.g, new Object[0]);
        if (this.f == true) goto L5;
        return;
    L5:
        if (com.yy.appbase.extension.a.a(this.g.f()) == false) goto L11;
        com.yy.hiyo.videorecord.e r0 = this.c;
        if (r0 == null) goto L9;
        r0.pause();
    L9:
        this.g.n(Boolean.FALSE);
        return;
    L11:
        if (this.h == true) goto L16;
        o(this.j);
        return;
    }

    public final void k() {
        com.yy.base.logger.m.d(this.b, "deatroy", new Object[0]);
        com.yy.hiyo.videorecord.e r0 = this.c;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.c = null;
    }

    @NotNull
    public final a l() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.videorecord.e.c m() {
        return this.j;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> n() {
        return this.g;
    }

    public final synchronized void p(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "previewPath");     // Catch: Throwable -> L12
        Intrinsics.checkNotNullParameter(r6, "combinePath");     // Catch: Throwable -> L12
        Intrinsics.checkNotNullParameter(r7, "musicPath");     // Catch: Throwable -> L12
        com.yy.base.logger.m.l(this.b, "preView " + r5 + ", comPath=" + r6, new Object[0]);     // Catch: Throwable -> L12
        this.d = r5;     // Catch: Throwable -> L12
        this.e = r6;     // Catch: Throwable -> L12
        this.i = r7;     // Catch: Throwable -> L12
        if (this.c != null) goto L7;
        i(new f(this, r6), r5);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L7:
        if (this.f == false) goto L9;
        g(r6);     // Catch: Throwable -> L12
        goto L10
    L9:
        com.yy.base.logger.m.d(this.b, "还未初始化成功，不允许操作预览播放器", new Object[0]);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final void q(boolean r1) {
        this.h = r1;
    }

    public final void r(boolean r1) {
        this.f = r1;
    }
}
