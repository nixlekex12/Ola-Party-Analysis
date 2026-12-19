package com.yy.hiyo.game.framework.core.gameview;

import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import com.yy.base.logger.m;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.base.gamemode.IGameDownloadInterface;
import com.yy.hiyo.game.base.gamemode.IGameMessageInterface;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.framework.core.gameview.b;
import com.yy.hiyo.game.framework.engine.g;
import com.yy.hiyo.game.service.bean.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class BaseGameView<T extends b> implements e<T>, c, g, t {

    @NotNull
    private final T a;

    @Nullable
    private com.yy.hiyo.game.service.protocol.c b;
    protected j c;

    @Nullable
    private d d;

    @Nullable
    private com.yy.hiyo.game.framework.engine.e f;

    @NotNull
    private final kotlin.j g;

    public BaseGameView(@NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, "gameView");
        this.a = r2;
        this.g = k.b(new BaseGameView$mDialogManager$2(this));
    }

    private final h y() {
        return (h) this.g.getValue();
    }

    private final void z(ViewGroup r4) {
        m.d("baseGame", "开始加载引擎", new Object[0]);
        this.f = com.yy.hiyo.game.framework.engine.c.b(x().O9(), v());
        z.i().p(com.yy.framework.core.e.o, this);
        d r0 = this.d;
        IGameDownloadInterface r1 = null;
        if (r0 == null) goto L9;
        com.yy.hiyo.game.framework.engine.e r2 = this.f;
        if (r2 == null) goto L7;
        IGameMessageInterface r3 = r2.p2();
    L8:
        r0.qr(r3);
        goto L9
    L7:
        r3 = null;
    L9:
        d r5 = this.d;
        if (r5 == null) goto L15;
        com.yy.hiyo.game.framework.engine.e r6 = this.f;
        if (r6 == null) goto L14;
        r1 = r6.s2();
    L14:
        r5.YH(r1);
    L15:
        com.yy.hiyo.game.framework.engine.e r7 = this.f;
        if (r7 == null) goto L18;
        r7.q2(this);
    L18:
        com.yy.hiyo.game.framework.engine.e r8 = this.f;
        if (r8 == null) goto L22;
        r8.r2(r4);
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    @CallSuper
    public void A() {
        m.d("baseGame", "开始加载游戏界面", new Object[0]);
        com.yy.hiyo.game.service.protocol.c r0 = this.b;
        if (r0 == null) goto L5;
        r0.onGameViewInit(v());
    L5:
        x().A();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void A0() {
        x().A0();
    }

    protected final void B(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void B0() {
        x().B0();
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void D2() {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.D2();
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void E(@Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable IGameDialogCallback r5) {
        x().E(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    @Nullable
    public SurfaceView F0() {
        d r0 = this.d;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.F0();
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void H1(int r2, @Nullable String r3) {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.H1(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void J2(int r2, @Nullable String r3) {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.J2(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.c
    @NotNull
    public j K2() {
        return v();
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void M0() {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.M0();
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void R0(int r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11) {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.R0(r7, r8, r9, r10, r11);
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void Z1(@Nullable CocoViewBean r2) {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.Z1(r2);
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    @Nullable
    public com.yy.hiyo.game.framework.core.base.b a() {
        d r0 = this.d;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.Xs();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.c
    public void b(int r1) {
        c.a.a(this, r1);
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void c(@Nullable String r2, @NotNull String[] r3) {
        Intrinsics.checkNotNullParameter(r3, "pkglist");
        com.yy.hiyo.game.framework.engine.e r0 = this.f;
        if (r0 == null) goto L6;
        r0.c(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void d(@Nullable com.yy.hiyo.game.service.protocol.c r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void e(@Nullable d r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    @CallSuper
    public void f() {
        m.d("baseGame", "开始展示游戏界面", new Object[0]);
        x().setGameWindowCallback(this);
        com.yy.hiyo.game.service.protocol.c r0 = this.b;
        if (r0 == null) goto L6;
        r0.onGameViewAttach(v());
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void g(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "gameRunningContext");
        B(r2);
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void g1(@Nullable com.yy.appbase.common.c r2) {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.g1(r2);
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    @NotNull
    public h getDialogLinkManager() {
        return y();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    @Nullable
    public e0 getViewPanelLayer() {
        return x().getViewPanelLayer();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    @Nullable
    public AbsGameWindow h() {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void i() {
        x().f9();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void j() {
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void k(boolean r1) {
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    @Nullable
    public com.yy.hiyo.game.framework.container.component.a l() {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    @CallSuper
    public void m() {
        m.d("baseGame", "销毁游戏界面", new Object[0]);
        com.yy.hiyo.game.service.protocol.c r0 = this.b;
        if (r0 == null) goto L6;
        r0.onGameViewDetach(v());
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void n() {
        x().Y();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        Intrinsics.e(r2);
        if (r2.a != com.yy.framework.core.e.o) goto L8;
        com.yy.hiyo.game.framework.engine.e r3 = this.f;
        if (r3 == null) goto L9;
        r3.onLowMemory();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void o() {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.pn();
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void onExitGameFailure(int r2, @Nullable String r3) {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.onExitGameFailure(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void onExitGameSuccess() {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.onExitGameSuccess();
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void onGameReady() {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.onGameReady();
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public /* synthetic */ boolean onPreHandleTouchEvent(MotionEvent r1) {
        return com.yy.hiyo.game.framework.engine.f.a(this, r1);
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void onStartGameSuccess() {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.onStartGameSuccess();
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void onTryDownloadFile(@Nullable String r2, int r3) {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.onTryDownloadFile(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void p(boolean r1, @NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "curTopWin");
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    @NotNull
    public T q() {
        return (T) x();
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    @NotNull
    public j r() {
        return v();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.c
    public void s(int r2) {
        switch(r2) {
            case 0: goto L15;
            case 1: goto L14;
            case 2: goto L11;
            case 3: goto L8;
            case 4: goto L4;
            case 5: goto L11;
            case 6: goto L8;
            default: goto L26;
        };
    L4:
        com.yy.hiyo.game.framework.engine.e r3 = this.f;
        if (r3 == null) goto L7;
        r3.onDestroy();
    L7:
        z.i().t(com.yy.framework.core.e.o, this);
        return;
    L8:
        com.yy.hiyo.game.framework.engine.e r4 = this.f;
        if (r4 == null) goto L20;
        r4.onPause();
        return;
    L20:
        return;
    L11:
        com.yy.hiyo.game.framework.engine.e r5 = this.f;
        if (r5 == null) goto L22;
        r5.onResume();
        return;
    L22:
        return;
    L14:
        z(x().getContainer());
        return;
    L15:
        d r6 = this.d;
        if (r6 == null) goto L25;
        r6.hn(x().getCommonCallback());
        return;
    L25:
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void t(int r3) {
        if (this.f == null) goto L7;
        m.d("baseGame", "[引擎加载]引擎开始退出", new Object[0]);
        com.yy.hiyo.game.framework.engine.e r4 = this.f;
        if (r4 == null) goto L11;
        r4.r();
        return;
    L11:
        return;
    L7:
        m.d("baseGame", "[引擎加载]引擎开始退出，view为空", new Object[0]);
        d r5 = this.d;
        if (r5 == null) goto L13;
        r5.onExitGameSuccess();
        return;
    }

    @Override // com.yy.hiyo.game.framework.engine.g
    public void t0() {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.t0();
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.e
    public void u() {
        x().M2();
    }

    @NotNull
    protected final j v() {
        j r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("gameContext");
        return null;
    }

    @Nullable
    public final com.yy.hiyo.game.framework.engine.e w() {
        return this.f;
    }

    @NotNull
    protected T x() {
        return this.a;
    }
}
