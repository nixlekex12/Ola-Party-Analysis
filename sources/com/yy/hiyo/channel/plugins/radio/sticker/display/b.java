package com.yy.hiyo.channel.plugins.radio.sticker.display;

import android.view.View;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.yy.hiyo.channel.cbase.context.pagelifecycle.d {
    void Ga(@NotNull List<com.yy.hiyo.channel.plugins.radio.sticker.base.a> r1);

    @NotNull
    View getView();

    void i6(boolean r1);

    void setPresenter(@NotNull a r1);
}
