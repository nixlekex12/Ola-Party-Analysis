package com.yy.hiyo.linkmic.business.linker;

import androidx.lifecycle.LiveData;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.weight.YYPlaceHolderView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends com.yy.hiyo.mvp.base.e, androidx.lifecycle.m {
    @NotNull
    LiveData<Boolean> A3();

    void S();

    @NotNull
    LiveData<Boolean> W();

    @NotNull
    LiveData<UserInfoKS> Y2();

    @NotNull
    LiveData<Boolean> d9();

    long i0();

    void n5(boolean r1, @NotNull YYPlaceHolderView r2);

    @NotNull
    LiveData<Boolean> t2();

    void x0(long r1);
}
