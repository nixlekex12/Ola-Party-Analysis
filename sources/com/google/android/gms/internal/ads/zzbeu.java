package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbeu {

    @VisibleForTesting
    final BlockingQueue zza;

    @VisibleForTesting
    final LinkedHashMap zzb;

    @VisibleForTesting
    final Map zzc;

    @VisibleForTesting
    String zzd;

    @VisibleForTesting
    Context zze;

    @VisibleForTesting
    String zzf;
    private final HashSet zzg;
    private AtomicBoolean zzh;
    private File zzi;

    public zzbeu() {
        this.zza = new ArrayBlockingQueue(100);
        this.zzb = new LinkedHashMap();
        this.zzc = new HashMap();
        this.zzg = new HashSet(Arrays.asList(new String[]{"noop", "activeViewPingSent", "viewabilityChanged", "visibilityChanged"}));
    }

    public static /* synthetic */ void zzc(zzbeu r3) {
    L9:
        zzbfe r0 = (zzbfe) r3.zza.take();     // Catch: InterruptedException -> L6
        zzbfd r1 = r0.zza();     // Catch: InterruptedException -> L6
        if (TextUtils.isEmpty(r1.zzb()) == true) goto L9;
        r3.zzg(r3.zzb(r3.zzb, r0.zzb()), r1);
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("CsiReporter:reporter interrupted", e);
    }

    private final void zzg(Map r5, zzbfd r6) {
        Uri.Builder r1 = Uri.parse(this.zzd).buildUpon();
        Iterator r7 = r5.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Map.Entry r2 = (Map.Entry) r7.next();
        r1.appendQueryParameter((String) r2.getKey(), (String) r2.getValue());
        goto L4
    L6:
        String r8 = r1.build().toString();
        if (r6 == null) goto L16;
        StringBuilder r3 = new StringBuilder(r8);
        if (TextUtils.isEmpty(r6.zzb()) == true) goto L12;
        r3.append("&it=");
        r3.append(r6.zzb());
    L12:
        if (TextUtils.isEmpty(r6.zza()) == true) goto L14;
        r3.append("&blat=");
        r3.append(r6.zza());
    L14:
        r8 = r3.toString();
    L16:
        if (this.zzh.get() == false) goto L49;
        File r9 = this.zzi;
        if (r9 == null) goto L47;
        FileOutputStream r4 = null;
        FileOutputStream r10 = new FileOutputStream(r9, true);     // Catch: Throwable -> L31 IOException -> L33
        r10.write(r8.getBytes());     // Catch: Throwable -> L27 IOException -> L29
        r10.write(10);     // Catch: Throwable -> L27 IOException -> L29
        r10.close();     // Catch: IOException -> L24
        return;
    L24:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("CsiReporter: Cannot close file: sdk_csi_data.txt.", e);
        return;
    L29:
        e = e;
        r4 = r10;
    L34:
        com.google.android.gms.ads.internal.util.client.zzm.zzk("CsiReporter: Cannot write to file: sdk_csi_data.txt.", e);     // Catch: Throwable -> L31
        if (r4 == null) goto L63;
        r4.close();     // Catch: IOException -> L38
        return;
    L38:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("CsiReporter: Cannot close file: sdk_csi_data.txt.", e);
        return;
    L63:
        return;
    L27:
        th = th;
        r4 = r10;
    L41:
        if (r4 != null) goto L51;
    L46:
        throw th;
    L51:
        r4.close();     // Catch: IOException -> L44
    L44:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("CsiReporter: Cannot close file: sdk_csi_data.txt.", e);
    L33:
        e = e;
    L31:
        th = th;
        goto L41
    L47:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("CsiReporter: File doesn't exist. Cannot write CSI data to file.");
        return;
    L49:
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzL(this.zze, this.zzf, r8);
    }

    public final zzbfa zza(String r2) {
        zzbfa r3 = (zzbfa) this.zzc.get(r2);
        if (r3 == null) goto L6;
        return r3;
    L6:
        return zzbfa.zza;
    }

    final Map zzb(Map r5, @Nullable Map r6) {
        LinkedHashMap r0 = new LinkedHashMap(r5);
        Iterator r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Map.Entry r8 = (Map.Entry) r7.next();
        String r1 = (String) r8.getKey();
        String r9 = (String) r8.getValue();
        String r2 = (String) r0.get(r1);
        r0.put(r1, zza(r1).zza(r2, r9));
        goto L4
    L6:
        return r0;
    }

    public final void zzd(Context r2, String r3, String r4, Map r5) {
        this.zze = r2;
        this.zzf = r3;
        this.zzd = r4;
        AtomicBoolean r6 = new AtomicBoolean(false);
        this.zzh = r6;
        r6.set(((Boolean) zzbgf.zzc.zze()).booleanValue());
        if (this.zzh.get() == false) goto L7;
        File r7 = Environment.getExternalStorageDirectory();
        if (r7 == null) goto L7;
        this.zzi = new File(zzftv.zza(zzftu.zza(), r7, "sdk_csi_data.txt"));
    L7:
        Iterator r8 = r5.entrySet().iterator();
    L9:
        if (r8.hasNext() == false) goto L11;
        Map.Entry r9 = (Map.Entry) r8.next();
        this.zzb.put((String) r9.getKey(), (String) r9.getValue());
        goto L9
    L11:
        zzcci.zza.execute(new zzbet(this));
        Map r10 = this.zzc;
        zzbfa r11 = zzbfa.zzb;
        r10.put("action", r11);
        this.zzc.put("ad_format", r11);
        this.zzc.put("e", zzbfa.zzc);
    }

    public final void zze(String r4) {
        if (this.zzg.contains(r4) == false) goto L5;
        return;
    L5:
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("sdkVersion", this.zzf);
        r0.put("ue", r4);
        zzg(zzb(this.zzb, r0), null);
    }

    public final boolean zzf(zzbfe r2) {
        return this.zza.offer(r2);
    }
}
