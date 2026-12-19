package com.yy.hiyo.gamelist.home.tag;

import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public interface IMvpModule {
    @NotNull
    com.yy.hiyo.mvp.base.e getPresenter();

    @NotNull
    <T extends com.yy.hiyo.mvp.base.g<com.yy.hiyo.mvp.base.e>> T getView(@NotNull FragmentActivity r1);
}
