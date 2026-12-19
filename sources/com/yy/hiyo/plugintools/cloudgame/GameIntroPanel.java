package com.yy.hiyo.plugintools.cloudgame;

import android.content.Context;
import android.widget.RelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class GameIntroPanel extends l {
    public GameIntroPanel(@NotNull Context r4, @NotNull String r5, @NotNull CloudGameToolPresenter r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "presenter");
        super(r4);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        setContent(new GameIntroView(r4, r5, r6, new AnonymousClass1(this)), r0);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    public static final /* synthetic */ void U(GameIntroPanel r0, boolean r1) {
        r0.hide(r1);
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
