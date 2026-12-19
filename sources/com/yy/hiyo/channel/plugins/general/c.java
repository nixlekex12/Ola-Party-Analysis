package com.yy.hiyo.channel.plugins.general;

import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.i;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends CommonStylePage {
    public c(@NotNull AbsChannelWindow r2, @NotNull i r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonStylePage, com.yy.hiyo.channel.cbase.c
    @NotNull
    public View i(@NotNull AbsChannelWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        View r5 = LayoutInflater.from(r4.getContext()).inflate(R.layout.channel_page_general_channel, r4.getBaseLayer(), false);
        Intrinsics.checkNotNullExpressionValue(r5, "from(window.context)\n   … window.baseLayer, false)");
        return r5;
    }
}
