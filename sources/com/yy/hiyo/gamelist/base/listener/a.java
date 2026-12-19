package com.yy.hiyo.gamelist.base.listener;

import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface a<T> {
    @UiThread
    void onHomeDataChanged(@Nullable List<? extends T> r1, boolean r2);
}
