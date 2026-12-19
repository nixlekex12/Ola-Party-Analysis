package com.yy.hiyo.bbs.base.service;

import androidx.lifecycle.LiveData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.a0;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.base.bean.y0;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.bbs.srv.mgr.GetSquareTagEnterRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface b extends com.hgrouter.service.b {

    public static final class a {
        @NotNull
        public static LiveData<com.yy.hiyo.bbs.base.bean.b> a(@NotNull b r0) {
            return ((g) ServiceManagerProxy.getService(g.class)).w1();
        }
    }

    void Fe(@NotNull w0 r1);

    void HL(@NotNull String r1, @Nullable Object r2);

    @NotNull
    LiveData<Boolean> IE();

    void Nf(@NotNull y0 r1);

    void Rx(boolean r1, @NotNull Function1<? super TagBean, Unit> r2);

    @Nullable
    a0 Z7();

    @NotNull
    com.yy.hiyo.bbs.base.m dM(@NotNull com.yy.hiyo.mvp.base.h r1);

    void f3(@Nullable a0 r1);

    @NotNull
    IHomeTabModule k();

    @NotNull
    com.yy.hiyo.bbs.base.m ks(@NotNull com.yy.hiyo.mvp.base.h r1);

    void un(@NotNull com.yy.appbase.callback.b<GetSquareTagEnterRes> r1);

    @NotNull
    LiveData<com.yy.hiyo.bbs.base.bean.b> w1();
}
