package com.yy.hiyo.translate.base.callback;

import com.yy.hiyo.translate.base.data.bean.JTransTextData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a {
    void a(@NotNull JTransTextData r1, boolean r2);

    void onFailed(int r1, @NotNull String r2);
}
