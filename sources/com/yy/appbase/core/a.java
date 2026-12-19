package com.yy.appbase.core;

import android.app.Activity;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class a extends d {
    public static final int AFTER_ENV_INIT = 0;
    public static final int ENSURE_KVO_MODULE = 0;
    private boolean hasHandleAfterEnvInit;

    static {
        AFTER_ENV_INIT = c.generateEventID();
        ENSURE_KVO_MODULE = c.generateEventID();
    }

    public a() {
    }

    public void afterEnvInit() {
    }

    @Override // com.yy.appbase.core.d, com.yy.appbase.core.e, com.yy.appbase.core.b, com.yy.appbase.core.c
    public void handleTimeEvent(int r2) {
        if (AFTER_ENV_INIT == r2) goto L5;
        super.handleTimeEvent(r2);
        return;
    L5:
        if (this.hasHandleAfterEnvInit == true) goto L9;
        this.hasHandleAfterEnvInit = true;
        afterEnvInit();
        return;
    }

    @Override // com.hgrouter.lifecycle.h
    public void onMainActivityCreate(@NonNull Activity r1) {
        super.onMainActivityCreate(r1);
        afterEnvInit();
    }
}
