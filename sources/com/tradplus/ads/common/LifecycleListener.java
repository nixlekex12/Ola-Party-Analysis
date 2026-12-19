package com.tradplus.ads.common;

import android.app.Activity;

/* JADX INFO: loaded from: classes4.dex */
public interface LifecycleListener {
    void onBackPressed(Activity r1);

    void onCreate(Activity r1);

    void onDestroy(Activity r1);

    void onPause(Activity r1);

    void onRestart(Activity r1);

    void onResume(Activity r1);

    void onStart(Activity r1);

    void onStop(Activity r1);
}
