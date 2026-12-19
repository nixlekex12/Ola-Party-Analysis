package com.yy.hiyo.linkmic.business.receiveinvite;

import androidx.lifecycle.LiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends com.yy.hiyo.mvp.base.e {
    void I8(boolean r1, long r2, @NotNull Function2<? super Integer, ? super Long, Unit> r4);

    void L4(boolean r1, long r2, @NotNull Function2<? super Integer, ? super Long, Unit> r4);

    @NotNull
    LiveData<String> V2();

    void We();

    boolean c();

    long l1();

    @NotNull
    LiveData<String> r7();
}
