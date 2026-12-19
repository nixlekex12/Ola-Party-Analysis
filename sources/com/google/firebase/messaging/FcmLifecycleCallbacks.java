package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
class FcmLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private final Set<Intent> seenIntents;

    FcmLifecycleCallbacks() {
        this.seenIntents = Collections.newSetFromMap(new WeakHashMap());
    }

    public static /* synthetic */ void a(FcmLifecycleCallbacks r0, Intent r1) {
        r0.lambda$onActivityCreated$0(r1);
    }

    private /* synthetic */ void lambda$onActivityCreated$0(Intent r1) {
        logNotificationOpen(r1);
    }

    private void logNotificationOpen(Intent r4) {
        Bundle r0 = null;
        Bundle r5 = r4.getExtras();     // Catch: RuntimeException -> L7
        if (r5 == null) goto L10;
        r0 = r5.getBundle("gcm.n.analytics_data");     // Catch: RuntimeException -> L7
    L10:
        if (MessagingAnalytics.shouldUploadScionMetrics(r0) == false) goto L15;
        MessagingAnalytics.logNotificationOpen(r0);
        return;
    L15:
        return;
    L7:
        e = move-exception;
        Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e);
        goto L10
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @SuppressLint({"ThreadPoolCreation"})
    public void onActivityCreated(Activity r2, Bundle r3) {
        final Intent r4 = r2.getIntent();
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.seenIntents.add(r4) == true) goto L8;
        return;
    L8:
        if (Build.VERSION.SDK_INT > 25) goto L10;
        new Handler(Looper.getMainLooper()).post(new f(this, r4));
        return;
    L10:
        logNotificationOpen(r4);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r2) {
        if (r2.isFinishing() == false) goto L6;
        this.seenIntents.remove(r2.getIntent());
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r1) {
    }
}
