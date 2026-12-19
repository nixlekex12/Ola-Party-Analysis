package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzays extends zzazs {
    private static final zzazt zzi = null;
    private final Context zzj;

    static {
        zzi = new zzazt();
    }

    public zzays(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13, Context r14, zzatg r15) {
        super(r8, "iz9pI8M74OdFMOjBXhk6CVKK/c29GtinDT3TfbuphLdYOSnoV+Rg8WuW9whaa7rD", "AMztxBQmasdCMrU1nlH2RhtlfSPsjcYFxTHFmKvCDYM=", r11, r12, 27);
        this.zzj = r14;
    }

    private final String zzc() {
        if (this.zzb.zzl() == null) goto L5;
        this.zzb.zzl().get();     // Catch: Throwable -> L13
    L5:
        zzaus r0 = this.zzb.zzc();     // Catch: Throwable -> L13
        if (r0 != null) goto L8;
        return null;
    L8:
        if (r0.zzar() == false) goto L16;
        return r0.zzi();
    L16:
        return null;
    L17:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        AtomicReference r0 = zzi.zza(this.zzj.getPackageName());
        monitor-enter(r0);
        zzavp r1 = (zzavp) r0.get();     // Catch: Throwable -> L56
        if (r1 == null) goto L13;
        if (zzayh.zzd(r1.zza) == true) goto L13;
        if (r1.zza.equals("E") == true) goto L13;
        if (r1.zza.equals("0000000000000000000000000000000000000000000000000000000000000000") == true) goto L13;
    L45:
        zzavp r2 = (zzavp) r0.get();     // Catch: Throwable -> L56
        monitor-exit(r0);     // Catch: Throwable -> L56
        zzatp r3 = this.zze;
        monitor-enter(r3);
        if (r2 != null) goto L59;
    L51:
        monitor-exit(r3);     // Catch: Throwable -> L53
        return;
    L53:
        th = move-exception;
        throw th;
    L59:
        this.zze.zzz(r2.zza);     // Catch: Throwable -> L53
        this.zze.zzae(r2.zzb);     // Catch: Throwable -> L53
        this.zze.zzag(r2.zzc);     // Catch: Throwable -> L53
        this.zze.zzj(r2.zzd);     // Catch: Throwable -> L53
        this.zze.zzy(r2.zze);     // Catch: Throwable -> L53
    L13:
        if (zzayh.zzd(null) == true) goto L15;
        zzatl r4 = zzatl.zze;     // Catch: Throwable -> L56
    L17:
        if (r4 != zzatl.zzc) goto L19;
        boolean r5 = true;
    L20:
        Boolean r6 = Boolean.valueOf(r5);     // Catch: Throwable -> L56
        Boolean r7 = (Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcu);     // Catch: Throwable -> L56
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzct)).booleanValue() == false) goto L23;
        String r8 = zzb();     // Catch: Throwable -> L56
    L25:
        if (r7.booleanValue() == true) goto L27;
    L31:
        zzavp r9 = new zzavp((String) this.zzf.invoke(null, new Object[]{this.zzj, r6, r8}));     // Catch: Throwable -> L56
        if (zzayh.zzd(r9.zza) == false) goto L34;
    L35:
        int r10 = r4.ordinal();     // Catch: Throwable -> L56
        if (r10 != 3) goto L38;
        String r11 = zzc();     // Catch: Throwable -> L56
        if (zzayh.zzd(r11) == true) goto L44;
        r9.zza = r11;     // Catch: Throwable -> L56
    L44:
        r0.set(r9);     // Catch: Throwable -> L56
        goto L45
    L38:
        if (r10 != 4) goto L44;
        throw null;     // Catch: Throwable -> L56
    L34:
        if (r9.zza.equals("E") == false) goto L44;
    L27:
        if (this.zzb.zzp() == false) goto L31;
        if (zzayh.zzd(r8) == false) goto L31;
        r8 = zzc();     // Catch: Throwable -> L56
        goto L31
    L23:
        r8 = null;
        goto L25
    L19:
        r5 = false;
        goto L20
    L15:
        zzayh.zzd(null);     // Catch: Throwable -> L56
        Boolean.FALSE.booleanValue();     // Catch: Throwable -> L56
        r4 = zzatl.zzc;     // Catch: Throwable -> L56
    L56:
        th = move-exception;
        throw th;
    }

    protected final String zzb() {
        CertificateFactory r1 = CertificateFactory.getInstance("X.509");     // Catch: Throwable -> L14
        zzbeg r2 = zzbep.zzcv;     // Catch: Throwable -> L14
        byte[] r3 = zzayh.zzf((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2));     // Catch: Throwable -> L14
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L14
        r7.add(r1.generateCertificate(new ByteArrayInputStream(r3)));     // Catch: Throwable -> L14
        if (Build.TYPE.equals("user") == true) goto L6;
        zzbeg r4 = zzbep.zzcw;     // Catch: Throwable -> L14
        r7.add(r1.generateCertificate(new ByteArrayInputStream(zzayh.zzf((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)))));     // Catch: Throwable -> L14
    L6:
        Context r5 = this.zzj;     // Catch: Throwable -> L14
        String r6 = r5.getPackageName();     // Catch: Throwable -> L14
        this.zzb.zzk();     // Catch: Throwable -> L14
        if (Build.VERSION.SDK_INT <= 30) goto L9;
    L11:
        final zzggm r8 = zzggm.zze();     // Catch: Throwable -> L14
        g.a(r5.getPackageManager(), r6, false, 8, r7, new zzazu(r8));     // Catch: Throwable -> L14
        return (String) r8.get();
    L9:
        if (Build.VERSION.CODENAME.equals("S") == true) goto L11;
        return null;
    L18:
        return null;
    }
}
