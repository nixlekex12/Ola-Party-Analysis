package com.yy.hiyo.game.framework.core.gameview;

import com.yy.appbase.ui.widget.volume.VolumeViewManager;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.service.bean.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class f extends BaseGameView<AbsGameWindow> {

    @NotNull
    private final AbsGameWindow h;

    @NotNull
    private final a i;

    @NotNull
    private final String j;

    public interface a {
        void a(@NotNull AbstractWindow r1);

        void b(@NotNull AbstractWindow r1);
    }

    public f(@NotNull AbsGameWindow r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "gameView");
        Intrinsics.checkNotNullParameter(r3, "mWindowGameViewCallback");
        super(r2);
        this.h = r2;
        this.i = r3;
        this.j = "WindowGameView";
    }

    @NotNull
    protected AbsGameWindow C() {
        return this.h;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.BaseGameView, com.yy.hiyo.game.framework.core.gameview.c
    public void b(int r2) {
        com.yy.hiyo.game.framework.engine.e r0 = w();
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.BaseGameView, com.yy.hiyo.game.framework.core.gameview.e
    public void f() {
        super.f();
        String r0 = this.j;
        StringBuilder r1 = new StringBuilder();
        r1.append("showView gameInfo:");
        j r2 = v();
        if (r2 == null) goto L5;
        GameInfo r3 = r2.getGameInfo();
    L6:
        r1.append(r3);
        m.l(r0, r1.toString(), new Object[0]);
        j r4 = v();
        if (r4 == null) goto L13;
        GameInfo r5 = r4.getGameInfo();
        if (r5 == null) goto L13;
        if (r5.getScreenDire() != 2) goto L13;
        boolean r6 = true;
    L14:
        if (r6 == false) goto L16;
        C().setScreenOrientationType(0);
    L17:
        this.i.a(C());
        return;
    L16:
        C().setScreenOrientationType(3);
    L13:
        r6 = false;
        goto L14
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.BaseGameView, com.yy.hiyo.game.framework.core.gameview.e
    @Nullable
    public AbsGameWindow h() {
        return C();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.BaseGameView, com.yy.hiyo.game.framework.core.gameview.e
    public void k(boolean r4) {
        VolumeViewManager.INSTANCE.showVolumeView(C().getExtLayer(), r4, 2);
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.BaseGameView, com.yy.hiyo.game.framework.core.gameview.e
    public void m() {
        super.m();
        AbsGameWindow r0 = C();
        this.i.b(r0);
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.BaseGameView, com.yy.hiyo.game.framework.core.gameview.e
    public void p(boolean r2, @NotNull AbstractWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "curTopWin");
        super.p(r2, r3);
        if (r2 == false) goto L9;
        if (Intrinsics.c(C(), r3) == false) goto L7;
        C().Ic();
        return;
    L7:
        m.d(this.j, "Activity游戏窗口不在栈顶", new Object[0]);
        return;
    L9:
        if (Intrinsics.c(C(), r3) == false) goto L14;
        C().Fc();
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.BaseGameView
    public /* bridge */ /* synthetic */ b x() {
        return C();
    }
}
