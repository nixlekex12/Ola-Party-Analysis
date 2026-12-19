package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqu extends zzfqp {
    public zzfqu(zzfqi r1, HashSet r2, JSONObject r3, long r4) {
        super(r1, r2, r3, r4);
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ Object doInBackground(Object[] r2) {
        zzfqi r3 = this.zzd;
        if (zzfpy.zzg(this.zzb, r3.zza()) == false) goto L6;
        return null;
    L6:
        this.zzd.zze(this.zzb);
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfqq, android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ void onPostExecute(Object r1) {
        zza((String) r1);
    }

    @Override // com.google.android.gms.internal.ads.zzfqq
    protected final void zza(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L12;
        zzfpe r0 = zzfpe.zza();
        if (r0 == null) goto L12;
        Iterator r1 = r0.zzc().iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        zzfon r2 = (zzfon) r1.next();
        if (this.zza.contains(r2.zzh()) == false) goto L8;
        r2.zzg().zzh(r5, this.zzc);
    L12:
        super.zza(r5);
    }
}
