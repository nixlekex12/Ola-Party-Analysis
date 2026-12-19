package com.google.android.gms.internal.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.android.billingclient.api.i1;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes3.dex */
public final class zao extends ContextCompat {
    @Nullable
    @ResultIgnorabilityUnspecified
    @Deprecated
    public static Intent zaa(Context r2, @Nullable BroadcastReceiver r3, IntentFilter r4) {
        if (zan.zaa() == false) goto L11;
        if (true == zan.zaa()) goto L7;
        int r0 = 0;
    L9:
        return i1.a(r2, r3, r4, r0);
    L7:
        r0 = 2;
        goto L9
    L11:
        return r2.registerReceiver(r3, r4);
    }
}
