package com.yy.hiyo.gamelist.home.tag;

import androidx.lifecycle.LiveData;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface r extends com.yy.hiyo.mvp.base.e {
    void Qa();

    @NotNull
    LiveData<List<PageInfo>> S4();

    int Sa();

    @NotNull
    LiveData<Boolean> W0();

    void b9(@NotNull PageInfo r1);

    @NotNull
    LiveData<List<m>> gb();

    @NotNull
    com.yy.appbase.safelivedata.a<String> vc();

    @NotNull
    com.yy.hiyo.gamelist.base.bean.f x();
}
