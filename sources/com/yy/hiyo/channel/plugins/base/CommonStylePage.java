package com.yy.hiyo.channel.plugins.base;

import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.i;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class CommonStylePage extends c {

    @NotNull
    private final j k;

    public CommonStylePage(@NotNull AbsChannelWindow r2, @NotNull i r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        super(r2, r3);
        this.k = k.b(new CommonStylePage$topLayer$2(this));
    }

    @NotNull
    public final YYFrameLayout H() {
        return (YYFrameLayout) this.k.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.c
    @NotNull
    public View i(@NotNull AbsChannelWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        View r5 = LayoutInflater.from(r4.getContext()).inflate(R.layout.channel_page_common_template, r4.getBaseLayer(), false);
        Intrinsics.checkNotNullExpressionValue(r5, "from(window.context)\n   … window.baseLayer, false)");
        return r5;
    }
}
