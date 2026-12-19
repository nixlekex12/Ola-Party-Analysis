package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzcaa implements zzcaf {
    public static final /* synthetic */ int zzb = 0;
    private static final List zzc = null;

    @VisibleForTesting
    boolean zza;
    private final zzhgn zzd;
    private final LinkedHashMap zze;
    private final List zzf;
    private final List zzg;
    private final Context zzh;
    private final zzcac zzi;
    private final Object zzj;
    private HashSet zzk;
    private boolean zzl;
    private boolean zzm;
    private final zzcab zzn;

    static {
        zzc = Collections.synchronizedList(new ArrayList());
    }

    public zzcaa(Context r3, VersionInfoParcel r4, zzcac r5, @Nullable String r6, zzcab r7) {
        this.zzf = new ArrayList();
        this.zzg = new ArrayList();
        this.zzj = new Object();
        this.zzk = new HashSet();
        this.zzl = false;
        this.zzm = false;
        Preconditions.checkNotNull(r5, "SafeBrowsing config is not present.");
        if (r3.getApplicationContext() == null) goto L5;
        r3 = r3.getApplicationContext();
    L5:
        this.zzh = r3;
        this.zze = new LinkedHashMap();
        this.zzn = r7;
        this.zzi = r5;
        Iterator r8 = r5.zze.iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        this.zzk.add(((String) r8.next()).toLowerCase(Locale.ENGLISH));
        goto L7
    L9:
        this.zzk.remove("cookie".toLowerCase(Locale.ENGLISH));
        zzhgn r9 = zzhjh.zzc();
        r9.zzj(zzhim.zzi);
        r9.zzk(r6);
        r9.zzh(r6);
        zzhgo r10 = zzhgp.zzc();
        String r11 = this.zzi.zza;
        if (r11 == null) goto L12;
        r10.zza(r11);
    L12:
        r9.zzg((zzhgp) r10.zzbn());
        zzhis r12 = zzhit.zzc();
        r12.zzc(Wrappers.packageManager(this.zzh).isCallerInstantApp());
        String r13 = r4.afmaVersion;
        if (r13 == null) goto L15;
        r12.zza(r13);
    L15:
        long r14 = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzh);
        if (r14 <= 0) goto L18;
        r12.zzb(r14);
    L18:
        r9.zzf((zzhit) r12.zzbn());
        this.zzd = r9;
    }

    static /* bridge */ /* synthetic */ List zzc() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final zzcac zza() {
        return this.zzi;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzb(Map r11) throws Exception {
        if (r11 == null) goto L35;
        Iterator r1 = r11.keySet().iterator();     // Catch: JSONException -> L79
    L7:
        if (r1.hasNext() == false) goto L35;
        String r2 = (String) r1.next();     // Catch: JSONException -> L79
        JSONArray r3 = new JSONObject((String) r11.get(r2)).optJSONArray("matches");     // Catch: JSONException -> L79
        if (r3 == null) goto L7;
        Object r4 = this.zzj;     // Catch: JSONException -> L79
        monitor-enter(r4);     // Catch: JSONException -> L79
        int r5 = r3.length();     // Catch: Throwable -> L31
        Object r6 = this.zzj;     // Catch: Throwable -> L31
        monitor-enter(r6);     // Catch: Throwable -> L31
        zzhiq r7 = (zzhiq) this.zze.get(r2);     // Catch: Throwable -> L28
        monitor-exit(r6);     // Catch: Throwable -> L28
        if (r7 != null) goto L20;
        zzcae.zza("Cannot find the corresponding resource object for " + r2);     // Catch: Throwable -> L31
    L18:
        monitor-exit(r4);     // Catch: Throwable -> L31
        goto L7
    L20:
        boolean r8 = false;
        int r9 = 0;
    L21:
        if (r9 >= r5) goto L23;
        r7.zza(r3.getJSONObject(r9).getString("threat_type"));     // Catch: Throwable -> L31
        r9 = r9 + 1;     // Catch: Throwable -> L31
        goto L21
    L23:
        boolean r10 = this.zza;     // Catch: Throwable -> L31
        if (r5 <= 0) goto L26;
        r8 = true;
    L26:
        this.zza = r8 | r10;     // Catch: Throwable -> L31
        goto L18
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;     // Catch: JSONException -> L79
    L79:
        e = move-exception;
        if (((Boolean) zzbgs.zzb.zze()).booleanValue() == false) goto L84;
        com.google.android.gms.ads.internal.util.client.zzm.zzf("Failed to get SafeBrowsing metadata", e);
    L84:
        return zzgft.zzg(new Exception("Safebrowsing report transmission failed."));
    L35:
        if (this.zza == false) goto L44;
        Object r12 = this.zzj;     // Catch: JSONException -> L79
        monitor-enter(r12);     // Catch: JSONException -> L79
        this.zzd.zzj(zzhim.zzj);     // Catch: Throwable -> L41
        monitor-exit(r12);     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        throw th;     // Catch: JSONException -> L79
    L44:
        boolean r13 = this.zza;     // Catch: JSONException -> L79
        if (r13 == false) goto L49;
        if (this.zzi.zzg == false) goto L49;
    L55:
        Object r14 = this.zzj;     // Catch: JSONException -> L79
        monitor-enter(r14);     // Catch: JSONException -> L79
        Iterator r15 = this.zze.values().iterator();     // Catch: Throwable -> L74
    L59:
        if (r15.hasNext() == false) goto L61;
        this.zzd.zzc((zzhir) ((zzhiq) r15.next()).zzbn());     // Catch: Throwable -> L74
        goto L59
    L61:
        this.zzd.zza(this.zzf);     // Catch: Throwable -> L74
        this.zzd.zzb(this.zzg);     // Catch: Throwable -> L74
        if (zzcae.zzb() == false) goto L68;
        StringBuilder r16 = new StringBuilder("Sending SB report\n  url: " + this.zzd.zzm() + "\n  clickUrl: " + this.zzd.zzl() + "\n  resources: \n");     // Catch: Throwable -> L74
        Iterator r17 = this.zzd.zzn().iterator();     // Catch: Throwable -> L74
    L65:
        if (r17.hasNext() == false) goto L67;
        zzhir r18 = (zzhir) r17.next();     // Catch: Throwable -> L74
        r16.append("    [");     // Catch: Throwable -> L74
        r16.append(r18.zzc());     // Catch: Throwable -> L74
        r16.append("] ");     // Catch: Throwable -> L74
        r16.append(r18.zzg());     // Catch: Throwable -> L74
        goto L65
    L67:
        zzcae.zza(r16.toString());     // Catch: Throwable -> L74
    L68:
        byte[] r19 = ((zzhjh) this.zzd.zzbn()).zzaV();     // Catch: Throwable -> L74
        com.google.common.util.concurrent.m r0 = new com.google.android.gms.ads.internal.util.zzbq(this.zzh).zzb(1, this.zzi.zzb, null, r19);     // Catch: Throwable -> L74
        if (zzcae.zzb() == false) goto L71;
        r0.addListener(new zzbzx(), zzcci.zza);     // Catch: Throwable -> L74
    L71:
        com.google.common.util.concurrent.m r20 = zzgft.zzm(r0, new zzbzy(), zzcci.zzf);     // Catch: Throwable -> L74
        monitor-exit(r14);     // Catch: Throwable -> L74
    L102:
        return r20;
    L74:
        th = move-exception;
        throw th;     // Catch: JSONException -> L79
    L49:
        if (this.zzm == true) goto L51;
    L52:
        if (r13 == true) goto L78;
        if (this.zzi.zzd == true) goto L55;
    L78:
        return zzgft.zzh(null);
    L51:
        if (this.zzi.zzf == true) goto L55;
        goto L52
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzd(String r7, Map r8, int r9) {
        Object r0 = this.zzj;
        monitor-enter(r0);
        if (r9 != 3) goto L9;
        this.zzm = true;     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;
    L9:
        if (this.zze.containsKey(r7) == false) goto L16;
        if (r9 != 3) goto L14;
        zzhip r10 = zzhip.zzd;     // Catch: Throwable -> L39
        if (r10 == null) goto L14;
        ((zzhiq) this.zze.get(r7)).zzb(r10);     // Catch: Throwable -> L39
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L39
        return;
    L16:
        zzhiq r1 = zzhir.zze();     // Catch: Throwable -> L39
        zzhip r11 = zzhip.zzb(r9);     // Catch: Throwable -> L39
        if (r11 == null) goto L19;
        r1.zzb(r11);     // Catch: Throwable -> L39
    L19:
        r1.zzc(this.zze.size());     // Catch: Throwable -> L39
        r1.zze(r7);     // Catch: Throwable -> L39
        zzhhe r12 = zzhhh.zzc();     // Catch: Throwable -> L39
        if (this.zzk.isEmpty() == true) goto L36;
        if (r8 == null) goto L36;
        Iterator r13 = r8.entrySet().iterator();     // Catch: Throwable -> L39
    L24:
        if (r13.hasNext() == false) goto L36;
        Map.Entry r2 = (Map.Entry) r13.next();     // Catch: Throwable -> L39
        if (r2.getKey() == null) goto L28;
        String r3 = (String) r2.getKey();     // Catch: Throwable -> L39
    L30:
        if (r2.getValue() == null) goto L32;
        String r4 = (String) r2.getValue();     // Catch: Throwable -> L39
    L33:
        String r5 = r3.toLowerCase(Locale.ENGLISH);     // Catch: Throwable -> L39
        if (this.zzk.contains(r5) == false) goto L24;
        zzhhc r6 = zzhhd.zzc();     // Catch: Throwable -> L39
        r6.zza(zzhac.zzw(r3));     // Catch: Throwable -> L39
        r6.zzb(zzhac.zzw(r4));     // Catch: Throwable -> L39
        r12.zza((zzhhd) r6.zzbn());     // Catch: Throwable -> L39
        goto L24
    L32:
        r4 = "";
        goto L33
    L28:
        r3 = "";
    L36:
        r1.zzd((zzhhh) r12.zzbn());     // Catch: Throwable -> L39
        this.zze.put(r7, r1);     // Catch: Throwable -> L39
        monitor-exit(r0);     // Catch: Throwable -> L39
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zze() {
        Object r0 = this.zzj;
        monitor-enter(r0);
        this.zze.keySet();     // Catch: Throwable -> L7
        com.google.common.util.concurrent.m r1 = zzgft.zzh(Collections.emptyMap());     // Catch: Throwable -> L7
        zzgfa r2 = new zzbzv(this);     // Catch: Throwable -> L7
        zzgge r3 = zzcci.zzf;     // Catch: Throwable -> L7
        com.google.common.util.concurrent.m r4 = zzgft.zzn(r1, r2, r3);     // Catch: Throwable -> L7
        com.google.common.util.concurrent.m r5 = zzgft.zzo(r4, 10, TimeUnit.SECONDS, zzcci.zzd);     // Catch: Throwable -> L7
        zzgft.zzr(r4, new zzbzz(this, r5), r3);     // Catch: Throwable -> L7
        zzc.add(r5);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzf(Bitmap r4) {
        zzgzz r0 = zzhac.zzt();
        r4.compress(Bitmap.CompressFormat.PNG, 0, r0);
        Object r5 = this.zzj;
        monitor-enter(r5);
        zzhgn r1 = this.zzd;     // Catch: Throwable -> L7
        zzhif r2 = zzhij.zzc();     // Catch: Throwable -> L7
        r2.zza(r0.zzb());     // Catch: Throwable -> L7
        r2.zzb("image/png");     // Catch: Throwable -> L7
        r2.zzc(zzhii.zzb);     // Catch: Throwable -> L7
        r1.zzi((zzhij) r2.zzbn());     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzg(View r8) {
        if (this.zzi.zzc == true) goto L6;
        return;
    L6:
        if (this.zzl == true) goto L49;
        com.google.android.gms.ads.internal.zzu.zzp();
        final Bitmap r1 = null;
        if (r8 != null) goto L45;
    L33:
        if (r1 != null) goto L36;
        zzcae.zza("Failed to capture the webview bitmap.");
        return;
    L36:
        this.zzl = true;
        Runnable r9 = new zzbzw(this, r1);
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) goto L40;
        r9.run();
        return;
    L40:
        zzcci.zza.execute(r9);
        return;
    L45:
        boolean r2 = r8.isDrawingCacheEnabled();     // Catch: RuntimeException -> L19
        r8.setDrawingCacheEnabled(true);     // Catch: RuntimeException -> L19
        Bitmap r3 = r8.getDrawingCache();     // Catch: RuntimeException -> L19
        if (r3 == null) goto L14;
        Bitmap r4 = Bitmap.createBitmap(r3);     // Catch: RuntimeException -> L19
    L47:
        r8.setDrawingCacheEnabled(r2);     // Catch: RuntimeException -> L17
    L22:
        if (r4 == null) goto L43;
        r1 = r4;
        goto L33
    L43:
        int r5 = r8.getWidth();     // Catch: RuntimeException -> L30
        int r6 = r8.getHeight();     // Catch: RuntimeException -> L30
        if (r5 == 0) goto L28;
        if (r6 == 0) goto L28;
        Bitmap r7 = Bitmap.createBitmap(r8.getWidth(), r8.getHeight(), Bitmap.Config.RGB_565);     // Catch: RuntimeException -> L30
        Canvas r10 = new Canvas(r7);     // Catch: RuntimeException -> L30
        r8.layout(0, 0, r5, r6);     // Catch: RuntimeException -> L30
        r8.draw(r10);     // Catch: RuntimeException -> L30
        r1 = r7;
    L42:
    L28:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Width or height of view is zero");     // Catch: RuntimeException -> L30
    L30:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Fail to capture the webview", e);
    L17:
        e = e;
    L21:
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Fail to capture the web view", e);
        goto L22
    L14:
        r4 = null;
    L19:
        e = e;
        r4 = null;
        goto L21
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final void zzh(String r3) {
        Object r0 = this.zzj;
        monitor-enter(r0);
        if (r3 != null) goto L6;
        this.zzd.zzd();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L6:
        this.zzd.zze(r3);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcaf
    public final boolean zzi() {
        if (PlatformVersion.isAtLeastKitKat() == true) goto L5;
        return false;
    L5:
        if (this.zzi.zzc == true) goto L7;
        return false;
    L7:
        if (this.zzl == true) goto L13;
        return true;
    L13:
        return false;
    }
}
