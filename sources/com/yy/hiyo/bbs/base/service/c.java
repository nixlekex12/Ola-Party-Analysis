package com.yy.hiyo.bbs.base.service;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface c extends com.hgrouter.service.b {
    void Cj(@NotNull BasePostInfo r1, @Nullable com.yy.hiyo.share.base.bean.c r2, int r3);

    void cB(@NotNull BasePostInfo r1, @NotNull com.yy.hiyo.share.base.bean.c r2, int r3);

    void iv(@NotNull String r1, @NotNull String r2, long r3, boolean r5, int r6, @NotNull String r7);

    void nE(@NotNull BasePostInfo r1, int r2);
}
