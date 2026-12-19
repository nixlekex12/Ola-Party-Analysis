package com.yy.hiyo.ktvtool.panel;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends com.yy.hiyo.channel.cbase.module.ktv.base.j<com.yy.hiyo.ktvtool.base.inter.operator.b> {
    void J0();

    void W6(com.yy.hiyo.ktvtool.base.callback.f r1);

    void b0();

    List<View> getScrollViews();

    @Nullable
    View getSongLibView();

    void i5(String r1, b r2);
}
