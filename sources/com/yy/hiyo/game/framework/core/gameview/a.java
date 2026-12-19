package com.yy.hiyo.game.framework.core.gameview;

import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseGameView<com.yy.hiyo.game.framework.container.component.a> {

    @NotNull
    private final InterfaceC1828a h;

    @NotNull
    private final String i;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.core.gameview.a$a, reason: collision with other inner class name */
    public interface InterfaceC1828a {
        @Nullable
        ViewGroup getParent();
    }

    public a(@NotNull com.yy.hiyo.game.framework.container.component.a r2, @NotNull InterfaceC1828a r3) {
        Intrinsics.checkNotNullParameter(r2, "gameView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.h = r3;
        this.i = "ComponentGameView";
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.BaseGameView, com.yy.hiyo.game.framework.core.gameview.e
    public void f() {
        super.f();
        x().f(this.h.getParent(), v());
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.BaseGameView, com.yy.hiyo.game.framework.core.gameview.e
    @Nullable
    public com.yy.hiyo.game.framework.container.component.a l() {
        return x();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.BaseGameView, com.yy.hiyo.game.framework.core.gameview.e
    public void p(boolean r2, @NotNull AbstractWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "curTopWin");
        super.p(r2, r3);
        if (r2 == true) goto L5;
        x().d();
        return;
    L5:
        if (x().a() != null) goto L7;
    L9:
        m.d(this.i, "game view component not at top window", new Object[0]);
        return;
    L7:
        if (Intrinsics.c(x().a(), r3.getName()) == false) goto L9;
        x().e();
    }
}
