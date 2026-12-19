package com.yy.hiyo.game.framework.container.window;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.q4;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.framework.container.ui.loading.d;
import com.yy.hiyo.game.framework.core.gameview.c;
import com.yy.hiyo.game.framework.engine.e;
import com.yy.hiyo.game.framework.engine.g;
import com.yy.hiyo.game.framework.k;
import com.yy.hiyo.game.framework.wight.h;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.mvp.base.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public abstract class AbsGameWindow extends DefaultWindow implements com.yy.hiyo.game.framework.core.gameview.b {
    public static String m;
    boolean a;
    e b;
    public d c;
    protected c d;
    private g f;
    private h g;
    private j h;
    private com.yy.hiyo.game.framework.wight.g i;
    public x j;
    private com.yy.appbase.common.c k;
    private Runnable l;

    class a implements Runnable {
        final /* synthetic */ AbsGameWindow a;

        a(AbsGameWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("AbsGameWindow", "releaseFreeProcess", new Object[0]);
            com.yy.hiyo.game.framework.engine.d.a.g();
        }
    }

    public AbsGameWindow(Context r1, g0 r2, AbstractWindow.WindowLayerType r3, b r4) {
        super(r1, r2, r3, "Game");
        this.j = x.a(this);
        this.l = new a(this);
        setWindowType(103);
        setNeedFullScreen(true, false);
        wc(getExtLayer());
    }

    private boolean Bc() {
        AbstractWindow r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.c().U(com.yy.appbase.service.h.class)).mN().k2().f();
        if (r0 == null) goto L7;
        if (r0 != this) goto L6;
        return false;
    L6:
        return r0.isTransparent();
    L7:
        return false;
    }

    private /* synthetic */ void Cc(j r3, boolean r4) {
        if (r3 != null) goto L4;
    L13:
        k.b("baseGame", "游戏view加载失败，context null or game info null");
        return;
    L4:
        if (r3.getGameInfo() == null) goto L13;
        GameInfo r5 = r3.getGameInfo();
        c r0 = this.d;
        if (r0 == null) goto L9;
        r0.s(1);
    L9:
        m = r5.getGid();
        if (r4 == false) goto L15;
        Kc(r5);
        return;
    }

    @Nullable
    private RecycleImageView getLoadbgImg() {
        d r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getGameLoadingBackground();
    }

    public static /* synthetic */ void uc(AbsGameWindow r0, j r1, boolean r2) {
        r0.Cc(r1, r2);
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void A() {
        c r0 = this.d;
        if (r0 == null) goto L6;
        xc(r0.K2(), null);
        return;
    }

    public void A0() {
        d r0 = this.c;
        if (r0 == null) goto L6;
        r0.Y();
        this.c.i0();
        return;
    }

    public void Ac(final j r1, com.yy.hiyo.game.service.protocol.c r2, final boolean r3) {
        this.h = r1;
        this.k = new com.yy.hiyo.game.framework.container.window.a(this, r1, r3);
        c r4 = this.d;
        if (r4 == null) goto L6;
        r4.s(0);
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void B0() {
        com.yy.hiyo.game.framework.wight.g r0 = this.i;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void E(String r9, String r10, String r11, IGameDialogCallback r12) {
        if (this.i != null) goto L5;
        this.i = new com.yy.hiyo.game.framework.wight.g();
    L5:
        f r0 = null;
        h r1 = this.g;
        if (r1 == null) goto L8;
        r0 = r1.a(this.h, r12);
    L8:
        com.yy.hiyo.game.framework.wight.g r2 = this.i;
        Context r3 = getContext();
        r2.c(r3, r9, r10, r11, r0, r12);
    }

    public d Ec() {
        return new d(getContext());
    }

    public void Fc() {
        if (this.a == false) goto L9;
        m.l("AbsGameWindow", "GameWindowLife onActivityPause", new Object[0]);
        c r1 = this.d;
        if (r1 == null) goto L7;
        r1.s(6);
    L7:
        this.a = false;
        return;
    }

    public void Ic() {
        if (this.a == true) goto L9;
        m.l("AbsGameWindow", "GameWindowLife onActivityResume", new Object[0]);
        c r0 = this.d;
        if (r0 == null) goto L7;
        r0.s(5);
    L7:
        this.a = true;
        return;
    }

    public abstract void Jc(@Nullable RecycleImageView r1);

    public void Kc(GameInfo r5) {
        d r0 = getLoadingPage();
        getExtLayer().removeView(r0);
        r0.setVisibility(0);
        getExtLayer().addView(r0, new ViewGroup.LayoutParams(-1, -1));
        r0.onShow();
        r0.k0(r5);
        Jc(getLoadbgImg());
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void M2() {
        onShown();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    @NotNull
    public Context O9() {
        return getContext();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void Y() {
        onDetached();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void f9() {
        onHidden();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    @Nullable
    public com.yy.appbase.common.c getCommonCallback() {
        return this.k;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    @NotNull
    public ViewGroup getContainer() {
        return getBaseLayer();
    }

    @Nullable
    public com.yy.hiyo.game.service.bean.c getEngineContext() {
        e r0 = this.b;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.o2();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    @NotNull
    public ViewGroup getFunContainer() {
        return getBarLayer();
    }

    public final d getLoadingPage() {
        if (this.c != null) goto L6;
        this.c = Ec();
    L6:
        return this.c;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    @NotNull
    public e0 getViewPanelLayer() {
        return getPanelLayer();
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        m.l("AbsGameWindow", "GameWindowLife onAttach", new Object[0]);
        com.yy.framework.core.ui.e r1 = this.mWindowInfo;
        if (r1 == null) goto L5;
        r1.E(false);
    L5:
        int r0 = q4.b.a();
        if (r0 <= 0) goto L9;
        u.r(this.l, r0);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        m.l("AbsGameWindow", "GameWindowLife onDetached", new Object[0]);
        u.Z(this.l);
        B0();
        c r0 = this.d;
        if (r0 == null) goto L5;
        r0.s(4);
    L5:
        m = null;
    }

    @Override // com.yy.framework.core.ui.r
    public final void onHidden() {
        if (Bc() == true) goto L8;
        super.onHidden();
        m.l("AbsGameWindow", "GameWindowLife onHidden", new Object[0]);
        c r0 = this.d;
        if (r0 == null) goto L7;
        r0.s(3);
    L7:
        this.a = false;
        return;
    L8:
        m.w("AbsGameWindow", "GameWindowLife onHidden ignored on transparent window", new Object[0]);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        m.l("AbsGameWindow", "GameWindowLife onShown", new Object[0]);
        c r0 = this.d;
        if (r0 == null) goto L5;
        r0.s(2);
    L5:
        this.a = true;
    }

    public void setExitDialogFactory(h r1) {
        this.g = r1;
    }

    public void setGameViewCallback(g r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void setGameWindowCallback(@Nullable c r1) {
        this.d = r1;
    }

    public abstract void wc(RelativeLayout r1);

    public void xc(j r2, com.yy.hiyo.game.service.protocol.c r3) {
        Ac(r2, r3, true);
    }
}
