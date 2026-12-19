package com.yy.hiyo.cactivity.base.service;

import androidx.annotation.WorkerThread;
import net.ihago.channel.srv.callact.ActInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface c {
    @WorkerThread
    @Nullable
    ActInfo a(@NotNull String r1);

    void b(@NotNull ActInfo r1);
}
