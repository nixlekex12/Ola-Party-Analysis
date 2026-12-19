package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {
    public f() {
    }

    @Override // com.bumptech.glide.manager.d
    @NonNull
    public c a(@NonNull Context r4, @NonNull c.a r5) {
        if (ContextCompat.checkSelfPermission(r4, "android.permission.ACCESS_NETWORK_STATE") != 0) goto L5;
        boolean r0 = true;
    L7:
        if (com.bumptech.glide.util.m.u("ConnectivityMonitor", 3) == false) goto L12;
        if (r0 == false) goto L10;
        String r1 = "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor";
    L11:
        Log.d("ConnectivityMonitor", r1);
        goto L12
    L10:
        r1 = "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor";
    L12:
        if (r0 == false) goto L15;
        return new e(r4, r5);
    L15:
        return new n();
    L5:
        r0 = false;
        goto L7
    }
}
