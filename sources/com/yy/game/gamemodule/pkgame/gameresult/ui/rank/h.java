package com.yy.game.gamemodule.pkgame.gameresult.ui.rank;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements com.yy.framework.core.ui.dialog.frame.f {
    public h() {
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        b(r0, r1);
    }

    private static final void b(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.X0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        View r0 = LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_game_rank_rule, null, false);
        r0.findViewById(R.id.icon_close).setOnClickListener(new g(r5));
        r5.setContentView(r0);
    }
}
