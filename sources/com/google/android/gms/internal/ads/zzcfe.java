package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcfe implements zzblp {
    public zzcfe() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r8, Map r9) {
        zzcee r10 = (zzcee) r8;
        zzcif r0 = r10.zzq();
        if (r0 == null) goto L25;
    L9:
        float r11 = Float.parseFloat((String) r9.get("duration"));     // Catch: NumberFormatException -> L5 NullPointerException -> L7
        boolean r4 = "1".equals(r9.get("muted"));     // Catch: NumberFormatException -> L5 NullPointerException -> L7
        float r1 = Float.parseFloat((String) r9.get("currentTime"));     // Catch: NumberFormatException -> L5 NullPointerException -> L7
        int r2 = Integer.parseInt((String) r9.get("playbackState"));     // Catch: NumberFormatException -> L5 NullPointerException -> L7
        int r5 = 0;
        if (r2 < 0) goto L14;
        if (r2 > 3) goto L14;
        r5 = r2;
    L14:
        String r12 = (String) r9.get("aspectRatio");     // Catch: NumberFormatException -> L5 NullPointerException -> L7
        if (TextUtils.isEmpty(r12) == false) goto L17;
        float r6 = 0.0f;
    L19:
        if (com.google.android.gms.ads.internal.util.client.zzm.zzm(3) == false) goto L21;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Video Meta GMSG: currentTime : " + r1 + " , duration : " + r11 + " , isMuted : " + r4 + " , playbackState : " + r5 + " , aspectRatio : " + r12);     // Catch: NumberFormatException -> L5 NullPointerException -> L7
    L21:
        r0.zzc(r1, r11, r5, r4, r6);     // Catch: NumberFormatException -> L5 NullPointerException -> L7
        return;
    L7:
        e = e;
    L23:
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to parse videoMeta message.", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "VideoMetaGmsgHandler.onGmsg");
        return;
    L5:
        e = e;
        goto L23
    L17:
        r6 = Float.parseFloat(r12);     // Catch: NumberFormatException -> L5 NullPointerException -> L7
        goto L19
    L25:
        zzcif r7 = new zzcif(r10, Float.parseFloat((String) r9.get("duration")), "1".equals(r9.get("customControlsAllowed")), "1".equals(r9.get("clickToExpandAllowed")));     // Catch: NumberFormatException -> L5 NullPointerException -> L7
        r10.zzC(r7);     // Catch: NumberFormatException -> L5 NullPointerException -> L7
        r0 = r7;
        goto L9
    }
}
