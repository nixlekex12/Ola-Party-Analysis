package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import android.view.View;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GameRoomHolder extends BaseViewHolder {

    @NotNull
    private final CustomViewFlipper b;

    public GameRoomHolder(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2);
        View r3 = getView(R.id.flipper);
        Intrinsics.checkNotNullExpressionValue(r3, "getView(R.id.flipper)");
        this.b = (CustomViewFlipper) r3;
    }

    @NotNull
    public final CustomViewFlipper s() {
        return this.b;
    }

    public final void t() {
        this.b.s();
    }

    public final void u() {
        this.b.l();
    }
}
