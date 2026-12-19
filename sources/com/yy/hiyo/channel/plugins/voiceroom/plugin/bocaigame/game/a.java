package com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.game;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.utils.a1;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.game.prepare.BocaiGamePrepareView;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.g0;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.GamePreparePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements g0 {
    public a() {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.g0
    public void a(@NotNull View r2, @NotNull GamePreparePresenter r3) {
        Intrinsics.checkNotNullParameter(r2, "prepareContainer");
        Intrinsics.checkNotNullParameter(r3, "presenter");
        ViewGroup.LayoutParams r4 = r2.getLayoutParams();
        if ((r4 instanceof ConstraintLayout.LayoutParams) == false) goto L5;
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r4;
    L6:
        if (r5 != null) goto L8;
        return;
    L8:
        ((ViewGroup.MarginLayoutParams) r5).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) r5).rightMargin = 0;
        ((ViewGroup.MarginLayoutParams) r5).height = (a1.f().m() * 17) / 18;
        r2.setLayoutParams(r5);
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.g0
    @NotNull
    public p b(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        return new BocaiGamePrepareView(r4, null, 2, null);
    }
}
