package com.duowan.hiyo.virtualscene.module.diy;

import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.duowan.hiyo.virtualscene.module.GameMessagePresent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DiyAppHandle implements com.duowan.hiyo.dress.base.diy.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final IComGameCallAppCallBack a;

    @NotNull
    private final VirtualSceneMvpContext b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements IAppCallGameCallback {
        final /* synthetic */ DiyAppHandle a;
        final /* synthetic */ n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.a, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DiyAppHandle a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DiyAppHandle r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DiyAppHandle.j(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(DiyAppHandle r1, n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.a, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            m.l("DiyAppHandle", "exitDiyMaterials callback=" + r4, new Object[0]);
            DiyAppHandle r0 = this.a;
            n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.a, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DiyAppHandle.j(r0, r4, r1);
        }
    }

    public static final class c extends com.google.gson.reflect.a<JsonParam<com.duowan.hiyo.dress.base.diy.bean.c>> {
        c() {
        }
    }

    public static final class d extends com.google.gson.reflect.a<JsonParam<com.duowan.hiyo.dress.base.diy.bean.a>> {
        d() {
        }
    }

    public static final class e extends com.google.gson.reflect.a<JsonParam<com.duowan.hiyo.dress.base.diy.bean.h>> {
        e() {
        }
    }

    @SourceDebugExtension
    public static final class f implements IAppCallGameCallback {
        final /* synthetic */ DiyAppHandle a;
        final /* synthetic */ n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.a, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DiyAppHandle a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DiyAppHandle r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DiyAppHandle.j(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        f(DiyAppHandle r1, n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.a, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            m.l("DiyAppHandle", "makeDiyColor rollbackAsync callback=" + r4, new Object[0]);
            DiyAppHandle r0 = this.a;
            n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.a, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DiyAppHandle.j(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class g implements IAppCallGameCallback {
        final /* synthetic */ DiyAppHandle a;
        final /* synthetic */ n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.a, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DiyAppHandle a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DiyAppHandle r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DiyAppHandle.j(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        g(DiyAppHandle r1, n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.a, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            m.l("DiyAppHandle", "makeDiyMaterials rollbackAsync callback=" + r4, new Object[0]);
            DiyAppHandle r0 = this.a;
            n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.a, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DiyAppHandle.j(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class h implements IAppCallGameCallback {
        final /* synthetic */ DiyAppHandle a;
        final /* synthetic */ n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.h, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DiyAppHandle a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DiyAppHandle r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DiyAppHandle.k(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        h(DiyAppHandle r1, n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.h, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            m.l("DiyAppHandle", "recoverDiyMaterials callback=" + r4, new Object[0]);
            DiyAppHandle r0 = this.a;
            n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.h, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DiyAppHandle.k(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class i implements IAppCallGameCallback {
        final /* synthetic */ DiyAppHandle a;
        final /* synthetic */ n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.h, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DiyAppHandle a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DiyAppHandle r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DiyAppHandle.k(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        i(DiyAppHandle r1, n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.h, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            m.l("DiyAppHandle", "rollbackDiyMaterials callback=" + r4, new Object[0]);
            DiyAppHandle r0 = this.a;
            n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.h, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DiyAppHandle.k(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class j implements IAppCallGameCallback {
        final /* synthetic */ DiyAppHandle a;
        final /* synthetic */ n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.h, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DiyAppHandle a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DiyAppHandle r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DiyAppHandle.k(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        j(DiyAppHandle r1, n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.h, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            m.l("DiyAppHandle", "saveDiyMaterials callback=" + r4, new Object[0]);
            DiyAppHandle r0 = this.a;
            n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.h, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DiyAppHandle.k(r0, r4, r1);
        }
    }

    @SourceDebugExtension
    public static final class k implements IAppCallGameCallback {
        final /* synthetic */ DiyAppHandle a;
        final /* synthetic */ n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.c, Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ DiyAppHandle a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            public a(DiyAppHandle r1, String r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DiyAppHandle.i(this.a, this.b, this.c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        k(DiyAppHandle r1, n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.c, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.callback.IAppCallGameCallback
        public void onCallback(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            m.l("DiyAppHandle", "uploadGameDiyResource callback=" + r4, new Object[0]);
            DiyAppHandle r0 = this.a;
            n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.c, Unit> r1 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r0, r4, r1));
            return;
        L5:
            DiyAppHandle.i(r0, r4, r1);
        }
    }

    static {
        c = new a(null);
    }

    public DiyAppHandle(@NotNull IComGameCallAppCallBack r2, @NotNull VirtualSceneMvpContext r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ void i(DiyAppHandle r0, String r1, n r2) {
        r0.l(r1, r2);
    }

    public static final /* synthetic */ void j(DiyAppHandle r0, String r1, n r2) {
        r0.m(r1, r2);
    }

    public static final /* synthetic */ void k(DiyAppHandle r0, String r1, n r2) {
        r0.n(r1, r2);
    }

    private final void l(String r3, final n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.c, Unit> r4) {
        Object r0 = com.yy.base.utils.json.a.k(r3, new c().getType());
        if ((r0 instanceof JsonParam) == false) goto L5;
        final JsonParam r1 = (JsonParam) r0;
    L6:
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.w(this, new DiyAppHandle$gameCallback$1(r4, r1));
        return;
    L8:
        String r5 = "game callback param illegal " + r3;
        if (com.yy.base.utils.g.e() == true) goto L13;
        m.d("DiyAppHandle", r5, new Object[0]);
        return;
    L13:
        throw new IllegalStateException(r5);
    L5:
        r1 = null;
        goto L6
    }

    private final void m(String r3, final n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.a, Unit> r4) {
        Object r0 = com.yy.base.utils.json.a.k(r3, new d().getType());
        if ((r0 instanceof JsonParam) == false) goto L5;
        final JsonParam r1 = (JsonParam) r0;
    L6:
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.w(this, new DiyAppHandle$gameCommonCallback$1(r4, r1));
        return;
    L8:
        String r5 = "game callback param illegal " + r3;
        if (com.yy.base.utils.g.e() == true) goto L13;
        m.d("DiyAppHandle", r5, new Object[0]);
        return;
    L13:
        throw new IllegalStateException(r5);
    L5:
        r1 = null;
        goto L6
    }

    private final void n(String r3, final n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.h, Unit> r4) {
        Object r0 = com.yy.base.utils.json.a.k(r3, new e().getType());
        if ((r0 instanceof JsonParam) == false) goto L5;
        final JsonParam r1 = (JsonParam) r0;
    L6:
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.w(this, new DiyAppHandle$gameRollCallback$1(r4, r1));
        return;
    L8:
        String r5 = "game callback param illegal " + r3;
        if (com.yy.base.utils.g.e() == true) goto L13;
        m.d("DiyAppHandle", r5, new Object[0]);
        return;
    L13:
        throw new IllegalStateException(r5);
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.duowan.hiyo.dress.base.diy.a
    public void a(@Nullable n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.h, Unit> r4) {
        ((GameMessagePresent) this.b.getPresenter(GameMessagePresent.class)).af("{}", AppNotifyGameDefine.saveDiyMaterials, new j(this, r4));
    }

    @Override // com.duowan.hiyo.dress.base.diy.a
    public void b() {
        m.l("DiyAppHandle", "onDiyClose", new Object[0]);
        this.a.callGame("{}");
        ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).r();
    }

    @Override // com.duowan.hiyo.dress.base.diy.a
    public void c(@Nullable n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.h, Unit> r5) {
        String r0 = com.yy.base.utils.json.a.o(new com.duowan.hiyo.dress.base.diy.bean.f());
        GameMessagePresent r1 = (GameMessagePresent) this.b.getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r0, "json");
        r1.af(r0, AppNotifyGameDefine.diyMaterialsRollback, new h(this, r5));
    }

    @Override // com.duowan.hiyo.dress.base.diy.a
    public void d(@Nullable n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.c, Unit> r4) {
        ((GameMessagePresent) this.b.getPresenter(GameMessagePresent.class)).af("{}", AppNotifyGameDefine.uploadGameDiyResource, new k(this, r4));
    }

    @Override // com.duowan.hiyo.dress.base.diy.a
    public void e(@NotNull String r4, @Nullable n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.a, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.COLOR);
        String r6 = com.yy.base.utils.json.a.o(new com.duowan.hiyo.dress.base.diy.bean.b(r4));
        GameMessagePresent r0 = (GameMessagePresent) this.b.getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r6, "json");
        r0.af(r6, AppNotifyGameDefine.MakeDiyColor, new f(this, r5));
    }

    @Override // com.duowan.hiyo.dress.base.diy.a
    public void f(@NotNull com.duowan.hiyo.dress.base.diy.bean.d r4, @Nullable n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.a, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "info");
        String r6 = com.yy.base.utils.json.a.o(r4);
        GameMessagePresent r0 = (GameMessagePresent) this.b.getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r6, "json");
        r0.af(r6, AppNotifyGameDefine.makeDiyMaterials, new g(this, r5));
    }

    @Override // com.duowan.hiyo.dress.base.diy.a
    public void g(@Nullable n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.h, Unit> r5) {
        String r0 = com.yy.base.utils.json.a.o(new com.duowan.hiyo.dress.base.diy.bean.g());
        GameMessagePresent r1 = (GameMessagePresent) this.b.getPresenter(GameMessagePresent.class);
        Intrinsics.checkNotNullExpressionValue(r0, "json");
        r1.af(r0, AppNotifyGameDefine.diyMaterialsRollback, new i(this, r5));
    }

    @Override // com.duowan.hiyo.dress.base.diy.a
    public void h(@Nullable n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.diy.bean.a, Unit> r4) {
        ((GameMessagePresent) this.b.getPresenter(GameMessagePresent.class)).af("{}", AppNotifyGameDefine.exitDiyMaterials, new b(this, r4));
    }
}
