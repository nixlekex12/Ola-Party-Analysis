package com.yy.hiyo.user.base.service;

import androidx.annotation.MainThread;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.user.base.basic.d;
import com.yy.hiyo.user.base.basic.e;
import com.yy.hiyo.user.base.moduledata.UserProfileData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends com.hgrouter.service.b {
    void Aq(@NotNull d r1);

    @MainThread
    @NotNull
    UserProfileData YL(long r1);

    @MainThread
    void Yt(long r1);

    void bg(long r1);

    @MainThread
    @NotNull
    f rM(@NotNull e r1, @NotNull h r2, @Nullable Integer r3);
}
