package com.yy.hiyo.push.base;

import android.app.Activity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface c extends com.hgrouter.service.b {
    @NotNull
    /* JADX INFO: renamed from: getPushHelper */
    a mo790getPushHelper();

    @Nullable
    e getUnReadHandler();

    void setUnReadHandler(@NotNull e r1);

    void uploadFcmClickEvtToHiido(@Nullable Activity r1, long r2, long r4);
}
