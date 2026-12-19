package com.hiyo.sepservice.service;

import android.content.ServiceConnection;
import androidx.annotation.Keep;
import com.hiyo.sepservice.stat.SubprocessStat;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public interface IGameServiceConnection {
    @Nullable
    String getGameId();

    @NotNull
    ServiceConnection getRealConnection();

    @Nullable
    SubprocessStat getSubProcessStat();

    void setLauncherStageListener(@NotNull ILauncherStageListener r1);
}
