package com.yy.hiyo.bbs.base.service;

import android.annotation.SuppressLint;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.z0;
import com.yy.webservice.event.JsEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ClassComment"})
public interface j extends com.hgrouter.service.b {
    void Bv(@NotNull String r1, @Nullable com.yy.hiyo.bbs.base.callback.i r2);

    void Fy(@NotNull String r1, boolean r2, @NotNull com.yy.appbase.callback.b<Unit> r3);

    void GA(@NotNull String r1, @NotNull String r2, int r3, @NotNull com.yy.appbase.callback.b<List<TagBean>> r4);

    void Ij(@NotNull String r1);

    void Jf(@NotNull String r1, @NotNull List<? extends UserInfoKS> r2);

    void La(@NotNull List<String> r1, @NotNull com.yy.appbase.callback.b<List<z0>> r2);

    void Nb(@NotNull String r1, @Nullable com.yy.hiyo.bbs.base.callback.g r2);

    void QK(@NotNull List<String> r1, @Nullable com.yy.hiyo.bbs.base.callback.h r2);

    @NotNull
    JsEvent[] WB(@NotNull com.yy.framework.core.m r1);

    void Yp(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull com.yy.hiyo.bbs.base.callback.a r4);

    void eI(@NotNull String r1, @NotNull com.yy.appbase.callback.b<Unit> r2);

    boolean hk(@NotNull String r1, long r2);

    void iC(long r1, @NotNull String r3, @NotNull String r4, @NotNull TagBean r5, @NotNull com.yy.appbase.callback.b<Unit> r6);

    void iL(@NotNull String r1, @NotNull com.yy.appbase.callback.b<Unit> r2);

    @Nullable
    TagBean oN(@NotNull String r1);

    void su(int r1, @NotNull Function1<? super List<TagBean>, Unit> r2);

    void tD(@NotNull String r1, @Nullable com.yy.hiyo.bbs.base.callback.g r2);

    void vF(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull com.yy.hiyo.bbs.base.callback.a r5);
}
