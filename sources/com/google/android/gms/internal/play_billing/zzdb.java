package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzdb {
    private static final zzda zza = null;
    private static final zzda zzb = null;

    static {
        zzda r0 = (zzda) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L4
    L5:
        zza = r0;
        zzb = new zzda();
        return;
    L4:
        r0 = null;
        goto L5
    }

    static zzda zza() {
        return zza;
    }

    static zzda zzb() {
        return zzb;
    }
}
