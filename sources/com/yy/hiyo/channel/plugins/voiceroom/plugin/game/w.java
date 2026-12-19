package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.utils.a1;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.GamePreparePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.GamePrepareView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class w implements g0 {
    public w() {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.g0
    public void a(@NotNull View r3, @NotNull GamePreparePresenter r4) {
        Intrinsics.checkNotNullParameter(r3, "prepareContainer");
        Intrinsics.checkNotNullParameter(r4, "presenter");
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        if ((r0 instanceof ConstraintLayout.LayoutParams) == false) goto L5;
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
    L6:
        if (r1 != null) goto L9;
        return;
    L9:
        if (r4.E8() == false) goto L11;
        ((ViewGroup.MarginLayoutParams) r1).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) r1).rightMargin = 0;
        int r5 = (a1.f().m() * 5) / 8;
    L12:
        ((ViewGroup.MarginLayoutParams) r1).height = r5;
        r3.setLayoutParams(r1);
        return;
    L11:
        ((ViewGroup.MarginLayoutParams) r1).leftMargin = com.yy.base.utils.w0.d(10.0f);
        ((ViewGroup.MarginLayoutParams) r1).rightMargin = com.yy.base.utils.w0.d(10.0f);
        r5 = com.yy.base.utils.w0.d(150.0f);
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.g0
    @NotNull
    public com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new GamePrepareView(r2);
    }
}
