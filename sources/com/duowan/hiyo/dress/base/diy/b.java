package com.duowan.hiyo.dress.base.diy;

import com.duowan.hiyo.dress.base.diy.bean.DiyModuleData;
import com.duowan.hiyo.dress.base.diy.bean.i;
import com.yy.appbase.data.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends com.hgrouter.service.b {
    void Je(boolean r1, @Nullable com.yy.base.callback.a<n<String>> r2);

    void Ly(boolean r1);

    void VJ(@NotNull com.duowan.hiyo.virtualmall.resource.a r1);

    void ZE(boolean r1, @NotNull String r2, @NotNull String r3, @Nullable com.yy.appbase.callback.b<com.duowan.hiyo.virtualmall.resource.a> r4);

    @Nullable
    com.duowan.hiyo.virtualmall.resource.a fK();

    void fM(@NotNull com.duowan.hiyo.dress.base.diy.bean.c r1, @NotNull com.yy.appbase.callback.b<i> r2);

    @NotNull
    DiyModuleData getData();

    void r();
}
