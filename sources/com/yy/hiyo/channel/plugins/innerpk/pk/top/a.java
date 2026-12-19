package com.yy.hiyo.channel.plugins.innerpk.pk.top;

import android.content.Context;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.audiopk.pk.top.PkTopView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends PkTopView {
    public a(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        getVoiceView().setVisibility(8);
        getOwnerRoomTip().setText(x0.k(R.string.short_inner_pk_left_title));
        getOtherRoomTip().setText(x0.k(R.string.short_inner_pk_right_title));
        getGotoOtherRoom().setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.top.PkTopView
    public void K3(int r1, @Nullable String r2) {
        super.K3(r1, r2);
        getGotoOtherRoom().setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.top.PkTopView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
