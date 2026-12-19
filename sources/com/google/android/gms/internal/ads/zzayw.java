package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayw extends zzazs {
    public zzayw(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "FLgp79R6LGLnWDio6G1XBjsjORgKSjLkdakyn5bigQludVyQtVZMhDAlppvakfKf", "oPDFFWKd1EuWWR8iem/Fb2LK/5grpy+LhaDBlMcgIHs=", r11, r12, 24);
    }

    private final void zzc() {
        AdvertisingIdClient r0 = this.zzb.zzh();
        if (r0 == null) goto L25;
        AdvertisingIdClient.Info r1 = r0.getInfo();     // Catch: IOException -> L20
        String r2 = r1.getId();     // Catch: IOException -> L20
        int r3 = zzayh.zza;     // Catch: IOException -> L20
        if (r2 != null) goto L8;
    L10:
        if (r2 == null) goto L19;
        zzatp r4 = this.zze;     // Catch: IOException -> L20
        monitor-enter(r4);     // Catch: IOException -> L20
        this.zze.zzt(r2);     // Catch: Throwable -> L16
        this.zze.zzs(r1.isLimitAdTrackingEnabled());     // Catch: Throwable -> L16
        this.zze.zzu(zzatx.zzf);     // Catch: Throwable -> L16
        monitor-exit(r4);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;     // Catch: IOException -> L20
        goto L26
    L19:
        return;
    L8:
        if (r2.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$") == false) goto L10;
        UUID r5 = UUID.fromString(r2);     // Catch: IOException -> L20
        byte[] r6 = new byte[16];     // Catch: IOException -> L20
        ByteBuffer r7 = ByteBuffer.wrap(r6);     // Catch: IOException -> L20
        r7.putLong(r5.getMostSignificantBits());     // Catch: IOException -> L20
        r7.putLong(r5.getLeastSignificantBits());     // Catch: IOException -> L20
        r2 = zzavo.zza(r6, true);     // Catch: IOException -> L20
    L26:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzazs, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzl();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        if (this.zzb.zzq() == true) goto L12;
        zzatp r0 = this.zze;
        monitor-enter(r0);
        this.zze.zzt((String) this.zzf.invoke(null, new Object[]{this.zzb.zzb()}));     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    public final Void zzl() throws Exception {
        if (this.zzb.zzr() == false) goto L7;
        super.zzl();
        return null;
    L7:
        if (this.zzb.zzq() == false) goto L9;
        zzc();
    L9:
        return null;
    }
}
