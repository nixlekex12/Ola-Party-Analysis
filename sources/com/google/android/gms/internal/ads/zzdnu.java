package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzdnu implements zzdmb {

    @Nullable
    private final zzbru zza;
    private final zzdad zzb;
    private final zzczj zzc;
    private final zzdhg zzd;
    private final Context zze;
    private final zzfgt zzf;
    private final VersionInfoParcel zzg;
    private final zzfho zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    @Nullable
    private final zzbrq zzl;

    @Nullable
    private final zzbrr zzm;

    public zzdnu(@Nullable zzbrq r2, @Nullable zzbrr r3, @Nullable zzbru r4, zzdad r5, zzczj r6, zzdhg r7, Context r8, zzfgt r9, VersionInfoParcel r10, zzfho r11) {
        this.zzk = true;
        this.zzl = r2;
        this.zzm = r3;
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r9;
        this.zzg = r10;
        this.zzh = r11;
    }

    private final void zzb(View r2) {
        zzbru r0 = this.zza;     // Catch: RemoteException -> L26
        if (r0 != null) goto L5;
    L10:
        zzbrq r1 = this.zzl;     // Catch: RemoteException -> L26
        if (r1 != null) goto L13;
    L18:
        zzbrr r3 = this.zzm;     // Catch: RemoteException -> L26
        if (r3 != null) goto L21;
        return;
    L21:
        if (r3.zzv() == true) goto L33;
        this.zzm.zzq(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L26
        this.zzc.onAdClicked();     // Catch: RemoteException -> L26
        zzbeg r4 = zzbep.zzkM;     // Catch: RemoteException -> L26
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L34;
        this.zzd.zzdG();     // Catch: RemoteException -> L26
        return;
    L34:
        return;
    L33:
        return;
    L13:
        if (r1.zzx() == true) goto L18;
        this.zzl.zzs(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L26
        this.zzc.onAdClicked();     // Catch: RemoteException -> L26
        zzbeg r5 = zzbep.zzkM;     // Catch: RemoteException -> L26
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L31;
        this.zzd.zzdG();     // Catch: RemoteException -> L26
        return;
    L31:
        return;
    L5:
        if (r0.zzA() == true) goto L10;
        this.zza.zzw(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L26
        this.zzc.onAdClicked();     // Catch: RemoteException -> L26
        zzbeg r6 = zzbep.zzkM;     // Catch: RemoteException -> L26
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L30;
        this.zzd.zzdG();     // Catch: RemoteException -> L26
        return;
    L30:
        return;
    L26:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to call handleClick", e);
    }

    private static final HashMap zzc(Map r4) {
        HashMap r0 = new HashMap();
        if (r4 == null) goto L13;
        monitor-enter(r4);
        Iterator r1 = r4.entrySet().iterator();     // Catch: Throwable -> L14
    L8:
        if (r1.hasNext() == false) goto L12;
        Map.Entry r2 = (Map.Entry) r1.next();     // Catch: Throwable -> L14
        View r3 = (View) ((WeakReference) r2.getValue()).get();     // Catch: Throwable -> L14
        if (r3 == null) goto L8;
        r0.put((String) r2.getKey(), r3);     // Catch: Throwable -> L14
        goto L8
    L12:
        monitor-exit(r4);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L13:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final boolean zzA() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final boolean zzB() {
        return this.zzf.zzM;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final boolean zzC(Bundle r1) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    @Nullable
    public final JSONObject zze(View r1, Map r2, Map r3, @Nullable ImageView.ScaleType r4) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    @Nullable
    public final JSONObject zzf(View r1, Map r2, Map r3, @Nullable ImageView.ScaleType r4) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzg() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzh() {
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzi() {
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzj(@Nullable com.google.android.gms.ads.internal.client.zzcw r1) {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzk(View r1, @Nullable View r2, @Nullable Map r3, @Nullable Map r4, boolean r5, @Nullable ImageView.ScaleType r6) {
        if (this.zzj == true) goto L5;
    L7:
        zzb(r1);
        return;
    L5:
        if (this.zzf.zzM == false) goto L7;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzl(String r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzm(Bundle r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzo(View r1, View r2, Map r3, Map r4, boolean r5, @Nullable ImageView.ScaleType r6, int r7) {
        if (this.zzj == true) goto L8;
        String r8 = "Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.";
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r8);
        return;
    L8:
        if (this.zzf.zzM == true) goto L10;
        r8 = "Custom click reporting for 3p ads failed. Ad unit id not in allow list.";
        goto L5
    L10:
        zzb(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzp() {
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzq(@Nullable View r2, @Nullable Map r3, @Nullable Map r4, @Nullable ImageView.ScaleType r5) {
    L26:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to call recordImpression", e);
        return;
    L3:
        if (this.zzi == true) goto L6;
        this.zzi = com.google.android.gms.ads.internal.zzu.zzs().zzn(this.zze, this.zzg.afmaVersion, this.zzf.zzD.toString(), this.zzh.zzf);     // Catch: RemoteException -> L26
    L6:
        if (this.zzk == false) goto L30;
        zzbru r6 = this.zza;     // Catch: RemoteException -> L26
        if (r6 != null) goto L11;
    L14:
        zzbrq r7 = this.zzl;     // Catch: RemoteException -> L26
        if (r7 != null) goto L17;
    L20:
        zzbrr r8 = this.zzm;     // Catch: RemoteException -> L26
        if (r8 != null) goto L23;
        return;
    L23:
        if (r8.zzw() == true) goto L32;
        this.zzm.zzr();     // Catch: RemoteException -> L26
        this.zzb.zza();     // Catch: RemoteException -> L26
        return;
    L32:
        return;
    L17:
        if (r7.zzy() == true) goto L20;
        this.zzl.zzt();     // Catch: RemoteException -> L26
        this.zzb.zza();     // Catch: RemoteException -> L26
        return;
    L11:
        if (r6.zzB() == true) goto L14;
        this.zza.zzx();     // Catch: RemoteException -> L26
        this.zzb.zza();     // Catch: RemoteException -> L26
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzr() {
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzs(View r1, MotionEvent r2, @Nullable View r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzt(Bundle r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzu(View r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzv() {
        this.zzj = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzw(com.google.android.gms.ads.internal.client.zzcs r1) {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzx(zzbjp r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzy(View r9, @Nullable Map r10, @Nullable Map r11, View.OnTouchListener r12, View.OnClickListener r13) {
        IObjectWrapper r14 = ObjectWrapper.wrap(r9);     // Catch: RemoteException -> L67
        JSONObject r15 = this.zzf.zzak;     // Catch: RemoteException -> L67
        boolean r0 = true;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzby)).booleanValue() == true) goto L5;
    L55:
        this.zzk = r0;     // Catch: RemoteException -> L67
        HashMap r16 = zzc(r10);     // Catch: RemoteException -> L67
        HashMap r17 = zzc(r11);     // Catch: RemoteException -> L67
        zzbru r18 = this.zza;     // Catch: RemoteException -> L67
        if (r18 == null) goto L59;
        r18.zzy(r14, ObjectWrapper.wrap(r16), ObjectWrapper.wrap(r17));     // Catch: RemoteException -> L67
        return;
    L59:
        zzbrq r19 = this.zzl;     // Catch: RemoteException -> L67
        if (r19 == null) goto L63;
        r19.zzv(r14, ObjectWrapper.wrap(r16), ObjectWrapper.wrap(r17));     // Catch: RemoteException -> L67
        this.zzl.zzu(r14);     // Catch: RemoteException -> L67
        return;
    L63:
        zzbrr r110 = this.zzm;     // Catch: RemoteException -> L67
        if (r110 == null) goto L91;
        r110.zzt(r14, ObjectWrapper.wrap(r16), ObjectWrapper.wrap(r17));     // Catch: RemoteException -> L67
        this.zzm.zzs(r14);     // Catch: RemoteException -> L67
        return;
    L91:
        return;
    L5:
        if (r15.length() == 0) goto L55;
        if (r10 != null) goto L9;
        Map r111 = new HashMap();     // Catch: RemoteException -> L67
    L10:
        if (r11 != null) goto L12;
        Map r2 = new HashMap();     // Catch: RemoteException -> L67
    L13:
        HashMap r3 = new HashMap();     // Catch: RemoteException -> L67
        r3.putAll(r111);     // Catch: RemoteException -> L67
        r3.putAll(r2);     // Catch: RemoteException -> L67
        Iterator<String> r112 = r15.keys();     // Catch: RemoteException -> L67
    L15:
        if (r112.hasNext() == false) goto L55;
        String r4 = r112.next();     // Catch: RemoteException -> L67
        JSONArray r5 = r15.optJSONArray(r4);     // Catch: RemoteException -> L67
        if (r5 == null) goto L15;
        WeakReference r6 = (WeakReference) r3.get(r4);     // Catch: RemoteException -> L67
        if (r6 == null) goto L20;
        Object r7 = r6.get();     // Catch: RemoteException -> L67
        if (r7 == null) goto L20;
        Class<?> r8 = r7.getClass();     // Catch: RemoteException -> L67
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbz)).booleanValue() == true) goto L27;
    L72:
        ArrayList r20 = new ArrayList();     // Catch: JSONException -> L70 RemoteException -> L67
        com.google.android.gms.ads.internal.util.zzbw.zzc(r5, r20);     // Catch: JSONException -> L70 RemoteException -> L67
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: JSONException -> L70 RemoteException -> L67
        ClassLoader r21 = this.zze.getClassLoader();     // Catch: JSONException -> L70 RemoteException -> L67
        Iterator r22 = r20.iterator();     // Catch: JSONException -> L70 RemoteException -> L67
    L50:
        if (r22.hasNext() == false) goto L20;
        if (Class.forName((String) r22.next(), false, r21).isAssignableFrom(r8) == false) goto L50;
    L27:
        if (r4.equals("3010") == false) goto L72;
        zzbru r23 = this.zza;     // Catch: RemoteException -> L67
        Object r24 = null;
        if (r23 != null) goto L76;
        zzbrq r25 = this.zzl;     // Catch: RemoteException -> L67
        if (r25 == null) goto L38;
        IObjectWrapper r26 = r25.zzk();     // Catch: Throwable -> L33
    L43:
        if (r26 == null) goto L45;
        r24 = ObjectWrapper.unwrap(r26);     // Catch: RemoteException -> L67
    L45:
        if (r24 == null) goto L20;
        r8 = r24.getClass();     // Catch: RemoteException -> L67
        goto L72
    L38:
        zzbrr r27 = this.zzm;     // Catch: RemoteException -> L67
        if (r27 == null) goto L42;
        r26 = r27.zzj();     // Catch: Throwable -> L33
        goto L43
    L42:
        r26 = null;
        goto L43
    L76:
        r26 = r23.zzn();     // Catch: Throwable -> L33
    L20:
        r0 = false;
        goto L55
    L12:
        r2 = r11;
        goto L13
    L9:
        r111 = r10;
    L67:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to call trackView", e);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzz(View r1, @Nullable Map r2) {
        IObjectWrapper r3 = ObjectWrapper.wrap(r1);     // Catch: RemoteException -> L14
        zzbru r4 = this.zza;     // Catch: RemoteException -> L14
        if (r4 == null) goto L6;
        r4.zzz(r3);     // Catch: RemoteException -> L14
        return;
    L6:
        zzbrq r5 = this.zzl;     // Catch: RemoteException -> L14
        if (r5 == null) goto L10;
        r5.zzw(r3);     // Catch: RemoteException -> L14
        return;
    L10:
        zzbrr r6 = this.zzm;     // Catch: RemoteException -> L14
        if (r6 == null) goto L18;
        r6.zzu(r3);     // Catch: RemoteException -> L14
        return;
    L18:
        return;
    L14:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to call untrackView", e);
    }
}
