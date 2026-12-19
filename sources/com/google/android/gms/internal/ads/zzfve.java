package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
class zzfve {
    static final String zza = null;
    final zzfvf zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;

    static {
        zza = new UUID(0, 0).toString();
    }

    zzfve(Context r1, String r2, String r3, String r4) {
        this.zzb = zzfvf.zzb(r1);
        this.zzc = r2;
        this.zzd = r2.concat("_3p");
        this.zze = r3;
        this.zzf = r3.concat("_3p");
        this.zzg = r4;
    }

    private final String zzh(String r4, String r5, String r6) {
        if (r5 == null) goto L7;
        if (r6 == null) goto L7;
        return UUID.nameUUIDFromBytes((r4 + r5 + r6).getBytes(StandardCharsets.UTF_8)).toString();
    L7:
        String r7 = this.zzg;
        StringBuilder r1 = new StringBuilder();
        r1.append(r7);
        r1.append(": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is ");
        String r8 = "null";
        if (r5 != null) goto L10;
        String r9 = "null";
    L11:
        r1.append(r9);
        r1.append(", hashKey is ");
        if (r6 == null) goto L15;
        r8 = "not null";
    L15:
        r1.append(r8);
        throw new IllegalArgumentException(r1.toString());
    L10:
        r9 = "not null";
        goto L11
    }

    final long zza(boolean r4) {
        if (r4 == false) goto L4;
        String r5 = this.zzf;
    L6:
        return this.zzb.zza(r5, -1);
    L4:
        r5 = this.zze;
        goto L6
    }

    final zzfvd zzb(@Nullable String r9, @Nullable String r10, long r11, boolean r13) throws IOException {
        boolean r0 = true;
        if (r9 != null) goto L47;
    L18:
        if (r9 != null) goto L21;
        r0 = false;
    L21:
        long r1 = System.currentTimeMillis();
        if (r1 < 0) goto L45;
        long r3 = zza(r0);
        if (r3 != (-1)) goto L27;
    L37:
        String r12 = zze(r0);
        if (r12 != null) goto L43;
        if (r13 == true) goto L43;
        return zzc(r9, r10);
    L43:
        return new zzfvd(r12, zza(r0));
    L27:
        if (r1 >= r3) goto L34;
        zzfvf r14 = this.zzb;
        if (r0 == false) goto L31;
        String r15 = this.zzf;
    L32:
        r14.zzd(r15, Long.valueOf(r1));
        goto L37
    L31:
        r15 = this.zze;
        goto L32
    L34:
        if (r1 < (r3 + r11)) goto L37;
        return zzc(r9, r10);
    L45:
        throw new IllegalStateException(this.zzg.concat(": Invalid negative current timestamp. Updating PAID failed"));
    L47:
        UUID.fromString(r9);     // Catch: IllegalArgumentException -> L46
        if (r9.equals(zza) == true) goto L17;
        String r2 = zze(true);
        String r4 = this.zzb.zzc("paid_3p_hash_key", null);
        if (r2 == null) goto L18;
        if (r4 == null) goto L18;
        if (r2.equals(zzh(r9, r10, r4)) == true) goto L18;
        return zzc(r9, r10);
    L17:
        return new zzfvd();
    }

    final zzfvd zzc(String r4, String r5) throws IOException {
        if (r4 != null) goto L6;
        String r6 = UUID.randomUUID().toString();
        boolean r7 = false;
    L5:
        return zzd(r6, r7);
    L6:
        String r0 = UUID.randomUUID().toString();
        this.zzb.zzd("paid_3p_hash_key", r0);
        r6 = zzh(r4, r5, r0);
        r7 = true;
        goto L5
    }

    final zzfvd zzd(String r6, boolean r7) throws IOException {
        long r0 = System.currentTimeMillis();
        if (r0 < 0) goto L15;
        zzfvf r2 = this.zzb;
        if (r7 == false) goto L7;
        String r3 = this.zzf;
    L8:
        r2.zzd(r3, Long.valueOf(r0));
        zzfvf r4 = this.zzb;
        if (r7 == false) goto L11;
        String r8 = this.zzd;
    L12:
        r4.zzd(r8, r6);
        return new zzfvd(r6, r0);
    L11:
        r8 = this.zzc;
        goto L12
    L7:
        r3 = this.zze;
        goto L8
    L15:
        throw new IllegalStateException(this.zzg.concat(": Invalid negative current timestamp. Updating PAID failed"));
    }

    final String zze(boolean r3) {
        if (r3 == false) goto L4;
        String r4 = this.zzd;
    L6:
        return this.zzb.zzc(r4, null);
    L4:
        r4 = this.zzc;
        goto L6
    }

    final void zzf(boolean r3) throws IOException {
        if (r3 == false) goto L4;
        String r0 = this.zzf;
    L5:
        this.zzb.zze(r0);
        zzfvf r1 = this.zzb;
        if (r3 == false) goto L8;
        String r4 = this.zzd;
    L9:
        r1.zze(r4);
        return;
    L8:
        r4 = this.zzc;
        goto L9
    L4:
        r0 = this.zze;
        goto L5
    }

    final boolean zzg(boolean r2) {
        return this.zzb.zzg(this.zzc);
    }
}
