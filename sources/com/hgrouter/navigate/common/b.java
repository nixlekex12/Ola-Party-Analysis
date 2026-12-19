package com.hgrouter.navigate.common;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class b extends com.hgrouter.navigate.core.h {
    public b(@NonNull Context r1, @NonNull String r2) {
        super(r1, r2);
    }

    @NonNull
    private synchronized Bundle s() {
        monitor-enter(this);
        Bundle r0 = (Bundle) d(Bundle.class, "com.hgrouter.navigate.activity.intent_extra", null);     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = new Bundle();     // Catch: Throwable -> L8
        m("com.hgrouter.navigate.activity.intent_extra", r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.hgrouter.navigate.core.h
    public /* bridge */ /* synthetic */ com.hgrouter.navigate.core.h p(String r1) {
        return u(r1);
    }

    public b t(String r2, Bundle r3) {
        s().putBundle(r2, r3);
        return this;
    }

    public b u(String r1) {
        return (b) super.p(r1);
    }
}
