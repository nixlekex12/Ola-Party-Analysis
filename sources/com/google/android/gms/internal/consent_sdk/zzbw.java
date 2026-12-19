package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.ContextWrapper;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbw extends ContextWrapper {
    private Activity zza;

    public zzbw(Application r1) {
        super(r1);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String r2) {
        Activity r0 = this.zza;
        if (r0 == null) goto L7;
        return r0.getSystemService(r2);
    L7:
        return super.getSystemService(r2);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent r2) {
        Activity r0 = this.zza;
        if (r0 == null) goto L6;
        r0.startActivity(r2);
        return;
    L6:
        r2.setFlags(268435456);
        super.startActivity(r2);
    }

    public final void zza(Activity r1) {
        this.zza = r1;
    }
}
