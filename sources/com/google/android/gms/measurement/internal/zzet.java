package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzet {
    protected static final AtomicReference zza = null;
    protected static final AtomicReference zzb = null;
    protected static final AtomicReference zzc = null;
    private final zzes zzd;

    static {
        zza = new AtomicReference();
        zzb = new AtomicReference();
        zzc = new AtomicReference();
    }

    public zzet(zzes r1) {
        this.zzd = r1;
    }

    private static final String zzg(String r3, String[] r4, String[] r5, AtomicReference r6) {
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r5);
        Preconditions.checkNotNull(r6);
        int r2 = 0;
        if (r4.length != r5.length) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0);
    L8:
        if (r2 >= r4.length) goto L24;
        if (zzlp.zzal(r3, r4[r2]) == true) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        monitor-enter(r6);
        String[] r7 = (String[]) r6.get();     // Catch: Throwable -> L20
        if (r7 != null) goto L15;
        r7 = new String[r5.length];     // Catch: Throwable -> L20
        r6.set(r7);     // Catch: Throwable -> L20
    L15:
        String r1 = r7[r2];     // Catch: Throwable -> L20
        if (r1 != null) goto L18;
        r1 = r5[r2] + "(" + r4[r2] + ")";     // Catch: Throwable -> L20
        r7[r2] = r1;     // Catch: Throwable -> L20
    L18:
        monitor-exit(r6);     // Catch: Throwable -> L20
        return r1;
    L20:
        th = move-exception;
        throw th;
    L24:
        return r3;
    L5:
        r0 = false;
        goto L6
    }

    protected final String zza(Object[] r7) {
        if (r7 != null) goto L5;
        return "[]";
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("[");
        int r1 = r7.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L17;
        Object r3 = r7[r2];
        if ((r3 instanceof Bundle) == false) goto L10;
        String r4 = zzb((Bundle) r3);
    L11:
        if (r4 == null) goto L16;
        if (r0.length() == 1) goto L15;
        r0.append(", ");
    L15:
        r0.append(r4);
    L16:
        r2 = r2 + 1;
        goto L6
    L10:
        r4 = String.valueOf(r3);
        goto L11
    L17:
        r0.append("]");
        return r0.toString();
    }

    protected final String zzb(Bundle r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if (this.zzd.zza() == false) goto L8;
        StringBuilder r0 = new StringBuilder();
        r0.append("Bundle[{");
        Iterator<String> r1 = r6.keySet().iterator();
    L11:
        if (r1.hasNext() == false) goto L26;
        String r2 = r1.next();
        if (r0.length() == 8) goto L15;
        r0.append(", ");
    L15:
        r0.append(zze(r2));
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        Object r3 = r6.get(r2);
        if ((r3 instanceof Bundle) == false) goto L19;
        String r4 = zza(new Object[]{r3});
    L25:
        r0.append(r4);
        goto L11
    L19:
        if ((r3 instanceof Object[]) == false) goto L22;
        r4 = zza((Object[]) r3);
        goto L25
    L22:
        if ((r3 instanceof ArrayList) == false) goto L24;
        r4 = zza(((ArrayList) r3).toArray());
        goto L25
    L24:
        r4 = String.valueOf(r3);
        goto L25
    L26:
        r0.append("}]");
        return r0.toString();
    L8:
        return r6.toString();
    }

    protected final String zzc(zzav r3) {
        if (this.zzd.zza() == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("origin=");
        r0.append(r3.zzc);
        r0.append(",name=");
        r0.append(zzd(r3.zza));
        r0.append(",params=");
        zzat r4 = r3.zzb;
        if (r4 != null) goto L10;
        String r5 = null;
    L13:
        r0.append(r5);
        return r0.toString();
    L10:
        if (this.zzd.zza() == true) goto L12;
        r5 = r4.toString();
        goto L13
    L12:
        r5 = zzb(r4.zzc());
        goto L13
    L5:
        return r3.toString();
    }

    protected final String zzd(String r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (this.zzd.zza() == true) goto L9;
        return r4;
    L9:
        return zzg(r4, zzhf.zzc, zzhf.zza, zza);
    }

    protected final String zze(String r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (this.zzd.zza() == true) goto L9;
        return r4;
    L9:
        return zzg(r4, zzhg.zzb, zzhg.zza, zzb);
    }

    protected final String zzf(String r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (this.zzd.zza() == true) goto L9;
        return r4;
    L9:
        if (r4.startsWith("_exp_") == false) goto L13;
        return "experiment_id(" + r4 + ")";
    L13:
        return zzg(r4, zzhh.zzb, zzhh.zza, zzc);
    }
}
