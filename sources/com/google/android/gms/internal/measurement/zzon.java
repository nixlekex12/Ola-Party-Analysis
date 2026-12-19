package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzon implements zzom {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;
    public static final zzhy zzc = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = r0.zzf("measurement.client.sessions.check_on_reset_and_enable2", true);
        zzb = r0.zzf("measurement.client.sessions.check_on_startup", true);
        zzc = r0.zzf("measurement.client.sessions.start_session_before_view_screen", true);
    }

    public zzon() {
    }

    @Override // com.google.android.gms.internal.measurement.zzom
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzom
    public final boolean zzb() {
        return ((Boolean) zza.zzb()).booleanValue();
    }
}
