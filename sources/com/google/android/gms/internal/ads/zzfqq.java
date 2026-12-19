package com.google.android.gms.internal.ads;

import android.os.AsyncTask;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfqq extends AsyncTask {
    private zzfqr zza;
    protected final zzfqi zzd;

    public zzfqq(zzfqi r1) {
        this.zzd = r1;
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(Object r1) {
        zza((String) r1);
    }

    protected void zza(String r1) {
        zzfqr r2 = this.zza;
        if (r2 == null) goto L6;
        r2.zza(this);
        return;
    }

    public final void zzb(zzfqr r1) {
        this.zza = r1;
    }
}
