package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcqw implements zzbqa {
    private final Context zza;
    private final zzbaj zzb;
    private final PowerManager zzc;

    public zzcqw(Context r1, zzbaj r2) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = (PowerManager) r1.getSystemService("power");
    }

    public final JSONObject zza(zzcqz r13) throws JSONException {
        JSONArray r0 = new JSONArray();
        JSONObject r1 = new JSONObject();
        zzbam r2 = r13.zzf;
        if (r2 != null) goto L6;
        JSONObject r14 = new JSONObject();
    L28:
        r0.put(r14);
        r1.put("units", r0);
        return r1;
    L6:
        if (this.zzb.zzd() == null) goto L31;
        boolean r3 = r2.zza;
        JSONObject r4 = new JSONObject();
        r4.put("afmaVersion", this.zzb.zzb()).put("activeViewJSON", this.zzb.zzd()).put("timestamp", r13.zzd).put("adFormat", this.zzb.zza()).put("hashCode", this.zzb.zzc()).put("isMraid", false).put("isStopped", false).put("isPaused", r13.zzb).put("isNative", this.zzb.zze()).put("isScreenOn", this.zzc.isInteractive()).put("appMuted", com.google.android.gms.ads.internal.zzu.zzr().zze()).put("appVolume", com.google.android.gms.ads.internal.zzu.zzr().zza()).put("deviceVolume", com.google.android.gms.ads.internal.util.zzac.zzb(this.zza.getApplicationContext()));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfQ)).booleanValue() == false) goto L15;
        AudioManager r5 = (AudioManager) this.zza.getApplicationContext().getSystemService("audio");
        if (r5 != null) goto L12;
        Integer r6 = null;
    L13:
        if (r6 == null) goto L15;
        r4.put("audioMode", r6);
        goto L15
    L12:
        r6 = Integer.valueOf(r5.getMode());
    L15:
        Rect r7 = new Rect();
        Display r8 = ((WindowManager) this.zza.getSystemService("window")).getDefaultDisplay();
        r7.right = r8.getWidth();
        r7.bottom = r8.getHeight();
        r4.put("windowVisibility", r2.zzb).put("isAttachedToWindow", r3).put("viewBox", new JSONObject().put("top", r2.zzc.top).put("bottom", r2.zzc.bottom).put("left", r2.zzc.left).put("right", r2.zzc.right)).put("adBox", new JSONObject().put("top", r2.zzd.top).put("bottom", r2.zzd.bottom).put("left", r2.zzd.left).put("right", r2.zzd.right)).put("globalVisibleBox", new JSONObject().put("top", r2.zze.top).put("bottom", r2.zze.bottom).put("left", r2.zze.left).put("right", r2.zze.right)).put("globalVisibleBoxVisible", r2.zzf).put("localVisibleBox", new JSONObject().put("top", r2.zzg.top).put("bottom", r2.zzg.bottom).put("left", r2.zzg.left).put("right", r2.zzg.right)).put("localVisibleBoxVisible", r2.zzh).put("hitBox", new JSONObject().put("top", r2.zzi.top).put("bottom", r2.zzi.bottom).put("left", r2.zzi.left).put("right", r2.zzi.right)).put("screenDensity", this.zza.getResources().getDisplayMetrics().density);
        r4.put("isVisible", r13.zza);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbq)).booleanValue() == false) goto L25;
        JSONArray r9 = new JSONArray();
        List r10 = r2.zzk;
        if (r10 == null) goto L23;
        Iterator r11 = r10.iterator();
    L21:
        if (r11.hasNext() == false) goto L23;
        Rect r12 = (Rect) r11.next();
        r9.put(new JSONObject().put("top", r12.top).put("bottom", r12.bottom).put("left", r12.left).put("right", r12.right));
    L23:
        r4.put("scrollableContainerBoxes", r9);
    L25:
        if (TextUtils.isEmpty(r13.zze) == true) goto L27;
        r4.put("doneReasonCode", "u");
    L27:
        r14 = r4;
        goto L28
    L31:
        throw new JSONException("Active view Info cannot be null.");
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final /* bridge */ /* synthetic */ JSONObject zzb(Object r1) throws JSONException {
        return zza((zzcqz) r1);
    }
}
