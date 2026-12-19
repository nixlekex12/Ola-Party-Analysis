package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.common.zzag;
import com.google.errorprone.annotations.RestrictedInheritance;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
@RestrictedInheritance(allowedOnPath = ".*javatests/com/google/android/gmscore/integ/client/common/robolectric/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public class GmsSignatureVerifier {
    private static final zzab zza = null;
    private static final zzab zzb = null;
    private static final HashMap zzc = null;

    static {
        zzz r0 = new zzz();
        r0.zzd("com.google.android.gms");
        r0.zza(204200000);
        zzl r1 = zzn.zzd;
        r0.zzc(zzag.zzn(r1.zzf(), zzn.zzb.zzf()));
        zzl r2 = zzn.zzc;
        r0.zzb(zzag.zzn(r2.zzf(), zzn.zza.zzf()));
        zza = r0.zze();
        zzz r3 = new zzz();
        r3.zzd("com.android.vending");
        r3.zza(82240000);
        r3.zzc(zzag.zzm(r1.zzf()));
        r3.zzb(zzag.zzm(r2.zzf()));
        zzb = r3.zze();
        zzc = new HashMap();
    }
}
