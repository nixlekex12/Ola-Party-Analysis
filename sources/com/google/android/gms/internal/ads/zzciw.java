package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzciw extends MutableContextWrapper {

    @Nullable
    private Activity zza;
    private Context zzb;
    private Context zzc;

    public zzciw(Context r1) {
        super(r1);
        setBaseContext(r1);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String r2) {
        return this.zzc.getSystemService(r2);
    }

    @Override // android.content.MutableContextWrapper
    public final void setBaseContext(Context r3) {
        Context r0 = r3.getApplicationContext();
        this.zzb = r0;
        if ((r3 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r3;
    L6:
        this.zza = r1;
        this.zzc = r3;
        super.setBaseContext(r0);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent r2) {
        Activity r0 = this.zza;
        if (r0 == null) goto L6;
        r0.startActivity(r2);
        return;
    L6:
        r2.setFlags(268435456);
        this.zzb.startActivity(r2);
    }

    @Nullable
    public final Activity zza() {
        return this.zza;
    }

    public final Context zzb() {
        return this.zzc;
    }
}
