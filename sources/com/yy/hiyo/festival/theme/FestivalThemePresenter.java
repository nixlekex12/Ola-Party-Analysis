package com.yy.hiyo.festival.theme;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class FestivalThemePresenter extends ThemePresenter {
    public FestivalThemePresenter() {
    }

    @Override // com.yy.hiyo.channel.component.theme.ThemePresenter, com.yy.hiyo.channel.component.theme.a
    @NotNull
    public LiveData<ThemeItemBean> f0() {
        return new t();
    }
}
