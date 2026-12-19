package com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank;

import androidx.lifecycle.LiveData;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends com.yy.hiyo.mvp.base.e {
    @NotNull
    LiveData<List<e>> J8();

    void M6(long r1);

    @NotNull
    LiveData<List<e>> M8();

    @NotNull
    LiveData<Boolean> Me();

    void Tb(@NotNull k r1);

    @NotNull
    LiveData<d> ae();

    void loadMore();

    void u8(@NotNull e r1);
}
