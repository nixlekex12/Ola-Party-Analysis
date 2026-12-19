package com.yy.hiyo.bbs.base.service;

import androidx.annotation.MainThread;
import com.yy.hiyo.bbs.base.bean.d1;
import com.yy.hiyo.bbs.base.bean.e1;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface d extends com.hgrouter.service.b {
    @MainThread
    @NotNull
    List<e1> Mk(@NotNull d1 r1);

    @MainThread
    void Oi(@NotNull d1 r1);

    @MainThread
    boolean iz(@NotNull d1 r1);

    @MainThread
    void xb(@Nullable com.yy.appbase.common.c r1);
}
