package com.google.android.play.core.splitcompat;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class SplitCompatApplication extends Application {
    public SplitCompatApplication() {
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context r1) {
        super.attachBaseContext(r1);
        SplitCompat.install(this);
    }
}
