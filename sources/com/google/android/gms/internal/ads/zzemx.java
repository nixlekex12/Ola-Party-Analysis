package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzemx implements zzehl {
    private final zzehn zza;
    private final zzehr zzb;
    private final zzflt zzc;
    private final zzgge zzd;

    public zzemx(zzflt r1, zzgge r2, zzehn r3, zzehr r4) {
        this.zzc = r1;
        this.zzd = r2;
        this.zzb = r4;
        this.zza = r3;
    }

    @VisibleForTesting
    static final String zze(String r2, int r3) {
        return "Error from: " + r2 + ", code: " + r3;
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(final zzfhf r7, final zzfgt r8) {
        Iterator r1 = r8.zzu.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        String r2 = (String) r1.next();
        final zzeho r3 = this.zza.zza(r2, r8.zzw);     // Catch: zzfhv -> L8
    L10:
        if (r3 == null) goto L12;
        zzccn r4 = new zzccn();
        zzemw r5 = new zzemw(this, r3, r4);
        r3.zzc.zza(r5);
        if (r8.zzN == false) goto L19;
        Bundle r6 = r7.zza.zza.zzd.zzm;
        Bundle r9 = r6.getBundle(AdMobAdapter.class.getName());
        if (r9 != null) goto L18;
        r9 = new Bundle();
        r6.putBundle(AdMobAdapter.class.getName(), r9);
    L18:
        r9.putBoolean("render_test_ad_label", true);
    L19:
        zzflt r0 = this.zzc;
        zzfln r10 = zzfln.zzq;
        return zzfld.zzd(new zzemu(this, r7, r8, r3), this.zzd, r10, r0).zzb(zzfln.zzr).zzd(r4).zzb(zzfln.zzs).zze(new zzemv(this, r7, r8, r3)).zza();
    L12:
        return zzgft.zzg(new zzekn("Unable to instantiate mediation adapter class."));
    L9:
        r3 = null;
        goto L10
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final boolean zzb(zzfhf r1, zzfgt r2) {
        if (r2.zzu.isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }

    final /* synthetic */ Object zzc(zzfhf r1, zzfgt r2, zzeho r3, Void r4) throws Exception {
        return this.zzb.zza(r1, r2, r3);
    }

    final /* synthetic */ void zzd(zzfhf r2, zzfgt r3, zzeho r4) throws Exception {
        this.zzb.zzb(r2, r3, r4);
    }
}
