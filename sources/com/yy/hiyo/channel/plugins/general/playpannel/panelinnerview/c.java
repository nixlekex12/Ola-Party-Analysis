package com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends YYConstraintLayout {
    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        r3();
    }

    private final void r3() {
        View.inflate(getContext(), R.layout.layout_group_play_panel_game_voice_seat_view, this);
    }

    @Nullable
    public final YYPlaceHolderView getVoiceSeatHolderView() {
        return k.m(this, R.id.voiceSeatPanelLayout);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
