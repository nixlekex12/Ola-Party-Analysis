package com.yy.hiyo.newhome.v5.dialog;

import androidx.annotation.MainThread;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    @MainThread
    void dismiss();

    @NotNull
    a getPriority();

    @MainThread
    void show();
}
