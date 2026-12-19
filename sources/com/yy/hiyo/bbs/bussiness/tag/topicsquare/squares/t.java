package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import androidx.lifecycle.LiveData;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.b1;
import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface t extends com.yy.hiyo.mvp.base.e {
    @NotNull
    LiveData<List<k>> D8();

    @NotNull
    LiveData<Boolean> G6();

    void O4();

    boolean Qe();

    @NotNull
    LiveData<TagBean> T2();

    @NotNull
    LiveData<Pair<Boolean, com.yy.architecture.c<List<Object>>>> Wc(@NotNull k r1);

    @NotNull
    LiveData<Pair<Boolean, com.yy.architecture.c<List<Object>>>> X9(@NotNull k r1);

    void Y5(@NotNull k r1, @NotNull TagBean r2, int r3);

    boolean a5();

    void c4();

    void g3(@NotNull k r1, @NotNull TagBean r2, int r3);

    void h9(@NotNull k r1, @NotNull g0 r2);

    @NotNull
    LiveData<Integer> j6();

    void onPageSelected(int r1);

    @NotNull
    LiveData<Boolean> w3();

    @Nullable
    String w8();

    @NotNull
    b1 x();

    void y2();

    void y5(@NotNull k r1);

    void za(@NotNull k r1, int r2, @NotNull g0 r3);
}
