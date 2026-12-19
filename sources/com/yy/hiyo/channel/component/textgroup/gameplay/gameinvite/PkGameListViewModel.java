package com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.callback.x;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class PkGameListViewModel extends BasePresenter<PkGamePanelContext> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final t<com.yy.architecture.b<List<GameInfo>>> a;

    @NotNull
    private final j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.google.gson.reflect.a<List<? extends GameInfo>> {
        b() {
        }
    }

    public static final class c extends com.google.gson.reflect.a<List<? extends GameInfo>> {
        c() {
        }
    }

    static {
        c = new a(null);
    }

    public PkGameListViewModel() {
        this.a = new t();
        this.b = k.b(new PkGameListViewModel$pkGameListChangedListener$2(this));
    }

    public static /* synthetic */ void Xe(PkGameListViewModel r0, List r1) {
        m761if(r0, r1);
    }

    public static /* synthetic */ void Ye(PkGameListViewModel r0) {
        hf(r0);
    }

    public static /* synthetic */ void Ze(List r0) {
        mf(r0);
    }

    public static /* synthetic */ void af(PkGameListViewModel r0) {
        jf(r0);
    }

    public static final /* synthetic */ t bf(PkGameListViewModel r0) {
        return r0.a;
    }

    public static final /* synthetic */ void cf(PkGameListViewModel r0) {
        r0.gf();
    }

    public static final /* synthetic */ void df(PkGameListViewModel r0, List r1) {
        r0.lf(r1);
    }

    private final x ff() {
        return (x) this.b.getValue();
    }

    private final void gf() {
        u.q(new f(this));
    }

    private static final void hf(final PkGameListViewModel r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        final List r0 = (List) com.yy.base.utils.json.a.l(com.yy.base.utils.filestorage.b.l().t(true, "PkGameList_" + com.yy.appbase.account.b.n()), new b().getType());     // Catch: Exception -> L5
        u.W(new g(r4, r0));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        u.W(new h(r4));
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private static final void m761if(PkGameListViewModel r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        t<com.yy.architecture.b<List<GameInfo>>> r3 = r1.a;
        if (r2 != null) goto L6;
        com.yy.architecture.b<List<GameInfo>> r4 = com.yy.architecture.b.a("no file cache", null);
    L9:
        r3.q(r4);
        return;
    L6:
        if (r2.isEmpty() == false) goto L8;
        r2 = r.m();
    L8:
        r4 = com.yy.architecture.b.c(r2);
        goto L9
    }

    private static final void jf(PkGameListViewModel r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.a.q(com.yy.architecture.b.a("parse json error", null));
    }

    private final void lf(final List<? extends GameInfo> r2) {
        u.q(new e(r2));
    }

    private static final void mf(List r4) {
        Intrinsics.checkNotNullParameter(r4, "$item");
        String r5 = com.yy.base.utils.json.a.p(r4, new c().getType());
        com.yy.base.utils.filestorage.b.l().D(true, r5, "PkGameList_" + com.yy.appbase.account.b.n());
    }

    @NotNull
    public final LiveData<com.yy.architecture.b<List<GameInfo>>> ef() {
        return this.a;
    }

    public void kf(@NotNull PkGamePanelContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        this.a.q(com.yy.architecture.b.b(null));
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L8;
        com.yy.hiyo.game.service.i r5 = (com.yy.hiyo.game.service.i) r4.U(com.yy.hiyo.game.service.i.class);
        if (r5 == null) goto L9;
        r5.addPkGameInfoListener(ff(), true);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L9;
        r1.removePkGameInfoListener();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        kf((PkGamePanelContext) r1);
    }
}
