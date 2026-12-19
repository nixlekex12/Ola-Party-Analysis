package com.google.android.gms.internal.ads;

import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqt extends zzfqp {
    public zzfqt(zzfqi r1, HashSet r2, JSONObject r3, long r4) {
        super(r1, r2, r3, r4);
    }

    private final void zzc(String r5) {
        zzfpe r0 = zzfpe.zza();
        if (r0 == null) goto L10;
        Iterator r1 = r0.zzc().iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        zzfon r2 = (zzfon) r1.next();
        if (this.zza.contains(r2.zzh()) == false) goto L6;
        r2.zzg().zzd(r5, this.zzc);
        goto L6
    L16:
        return;
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ Object doInBackground(Object[] r1) {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfqq, android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(Object r1) {
        String r2 = (String) r1;
        zzc(r2);
        super.zza(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzfqq
    protected final void zza(String r1) {
        zzc(r1);
        super.zza(r1);
    }
}
