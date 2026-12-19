package com.yy.hiyo.channel.plugins.general.playpannel;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends YYConstraintLayout {
    public r(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        r3();
    }

    private final void r3() {
        View.inflate(getContext(), R.layout.layout_group_play_pannel_view, this);
    }

    @Nullable
    public final YYView getDragCloseBt() {
        return (YYView) findViewById(R.id.drag_bt);
    }

    @Nullable
    public final YYConstraintLayout getDragLayout() {
        return (YYConstraintLayout) findViewById(R.id.cl_panel_page);
    }

    @Nullable
    public final YYPlaceHolderView getGameHolderView() {
        return com.yy.weight.extensions.k.m(this, R.id.gameLayout);
    }

    @Nullable
    public final YYPlaceHolderView getGameVoiceSeatHolderView() {
        return com.yy.weight.extensions.k.m(this, R.id.gameVoiceSeatLayout);
    }

    @Nullable
    public final YYPlaceHolderView getVoiceSeatHolderView() {
        return com.yy.weight.extensions.k.m(this, R.id.voiceSeatLayout);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
