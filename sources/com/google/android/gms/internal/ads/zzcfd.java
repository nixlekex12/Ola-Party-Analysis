package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcfd implements zzblp {
    private boolean zza;

    public zzcfd() {
    }

    private static int zzb(Context r1, Map r2, String r3, int r4) {
        String r5 = (String) r2.get(r3);
        if (r5 == null) goto L8;
        com.google.android.gms.ads.internal.client.zzay.zzb();     // Catch: NumberFormatException -> L6
        r4 = com.google.android.gms.ads.internal.util.client.zzf.zzy(r1, Integer.parseInt(r5));     // Catch: NumberFormatException -> L6
    L6:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not parse " + r3 + " in a video GMSG: " + r5);
    L8:
        if (com.google.android.gms.ads.internal.util.zze.zzc() == false) goto L10;
        com.google.android.gms.ads.internal.util.zze.zza("Parse pixels for " + r3 + ", got string " + r5 + ", int " + r4 + ".");
    L10:
        return r4;
    }

    private static void zzc(zzcds r5, Map r6) {
        String r0 = (String) r6.get("minBufferMs");
        String r1 = (String) r6.get("maxBufferMs");
        String r2 = (String) r6.get("bufferForPlaybackMs");
        String r3 = (String) r6.get("bufferForPlaybackAfterRebufferMs");
        String r7 = (String) r6.get("socketReceiveBufferSize");
        if (r0 != null) goto L16;
    L5:
        if (r1 == null) goto L7;
        r5.zzA(Integer.parseInt(r1));     // Catch: NumberFormatException -> L14
    L7:
        if (r2 == null) goto L9;
        r5.zzy(Integer.parseInt(r2));     // Catch: NumberFormatException -> L14
    L9:
        if (r3 == null) goto L11;
        r5.zzz(Integer.parseInt(r3));     // Catch: NumberFormatException -> L14
    L11:
        if (r7 == null) goto L18;
        r5.zzD(Integer.parseInt(r7));     // Catch: NumberFormatException -> L14
        return;
    L14:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(String.format("Could not parse buffer parameters in loadControl video GMSG: (%s, %s)", new Object[]{r0, r1}));
        return;
    L18:
        return;
    L16:
        r5.zzB(Integer.parseInt(r0));     // Catch: NumberFormatException -> L14
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r22, Map r23) {
        zzcee r2 = (zzcee) r22;
        String r3 = (String) r23.get("action");
        if (r3 != null) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Action missing from video GMSG.");
        return;
    L7:
        if (r23.containsKey("playerId") == false) goto L9;
        Integer r4 = Integer.valueOf(Integer.parseInt((String) r23.get("playerId")));
    L11:
        if (r2.zzo() == null) goto L13;
        Integer r5 = r2.zzo().zzb();
    L14:
        int r9 = 0;
        if (r4 == null) goto L25;
        if (r5 == null) goto L25;
        if (r4.equals(r5) == true) goto L25;
        if (r3.equals("load") == true) goto L25;
        com.google.android.gms.ads.internal.util.client.zzm.zzi(String.format(Locale.US, "Event intended for player %s, but sent to player %d - event ignored", new Object[]{r4, r5}));
        return;
    L25:
        if (com.google.android.gms.ads.internal.util.client.zzm.zzm(3) == false) goto L28;
        JSONObject r6 = new JSONObject(r23);
        r6.remove("google.afma.Notify_dt");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Video GMSG: " + r3 + " " + r6.toString());
    L28:
        if (r3.equals("background") == false) goto L38;
        String r1 = (String) r23.get(RemoteMessageConst.Notification.COLOR);
        if (TextUtils.isEmpty(r1) == false) goto L227;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Color parameter missing from background video GMSG.");
        return;
    L227:
        r2.setBackgroundColor(Color.parseColor(r1));     // Catch: IllegalArgumentException -> L35
        return;
    L35:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Invalid color parameter in background video GMSG.");
        return;
    L38:
        if (r3.equals("playerBackground") == false) goto L48;
        String r7 = (String) r23.get(RemoteMessageConst.Notification.COLOR);
        if (TextUtils.isEmpty(r7) == false) goto L217;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Color parameter missing from playerBackground video GMSG.");
        return;
    L217:
        r2.zzB(Color.parseColor(r7));     // Catch: IllegalArgumentException -> L45
        return;
    L45:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Invalid color parameter in playerBackground video GMSG.");
        return;
    L48:
        if (r3.equals("decoderProps") == false) goto L58;
        String r8 = (String) r23.get("mimeTypes");
        if (r8 != null) goto L53;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("No MIME types specified for decoder properties inspection.");
        HashMap r10 = new HashMap();
        r10.put("event", "decoderProps");
        r10.put("error", "missingMimeTypes");
        r2.zzd("onVideoEvent", r10);
        return;
    L53:
        HashMap r11 = new HashMap();
        String[] r12 = r8.split(",");
        int r13 = r12.length;
    L54:
        if (r9 >= r13) goto L56;
        String r14 = r12[r9];
        r11.put(r14, com.google.android.gms.ads.internal.util.zzcn.zza(r14.trim()));
        r9 = r9 + 1;
        goto L54
    L56:
        HashMap r15 = new HashMap();
        r15.put("event", "decoderProps");
        r15.put("mimeTypes", r11);
        r2.zzd("onVideoEvent", r15);
        return;
    L58:
        zzcdt r16 = r2.zzo();
        if (r16 != null) goto L62;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not get underlay container for a video GMSG.");
        return;
    L62:
        boolean r17 = r3.equals("new");
        boolean r18 = r3.equals("position");
        if (r17 == true) goto L180;
        if (r18 == true) goto L180;
        zzcif r19 = r2.zzq();
        if (r19 != null) goto L69;
    L83:
        zzcds r20 = r16.zza();
        if (r20 != null) goto L88;
        HashMap r21 = new HashMap();
        r21.put("event", "no_video_view");
        r2.zzd("onVideoEvent", r21);
        return;
    L88:
        if (r3.equals("click") == false) goto L92;
        Context r24 = r2.getContext();
        int r25 = zzb(r24, r23, "x", 0);
        float r110 = zzb(r24, r23, "y", 0);
        long r26 = SystemClock.uptimeMillis();
        MotionEvent r27 = MotionEvent.obtain(r26, r26, 0, r25, r110, 0);
        r20.zzx(r27);
        r27.recycle();
        return;
    L92:
        if (r3.equals("currentTime") == false) goto L102;
        String r28 = (String) r23.get(CrashHianalyticsData.TIME);
        if (r28 != null) goto L223;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Time parameter missing from currentTime video GMSG.");
        return;
    L223:
        r20.zzw((int) (Float.parseFloat(r28) * 1000.0f));     // Catch: NumberFormatException -> L99
        return;
    L99:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not parse time parameter from currentTime video GMSG: ".concat(r28));
        return;
    L102:
        if (r3.equals("hide") == false) goto L106;
        r20.setVisibility(4);
        return;
    L106:
        if (r3.equals("remove") == false) goto L110;
        r20.setVisibility(8);
        return;
    L110:
        if (r3.equals("load") == false) goto L114;
        r20.zzr(r4);
        return;
    L114:
        if (r3.equals("loadControl") == false) goto L118;
        zzc(r20, r23);
        return;
    L118:
        if (r3.equals("muted") == false) goto L126;
        if (Boolean.parseBoolean((String) r23.get("muted")) == false) goto L123;
        r20.zzs();
        return;
    L123:
        r20.zzI();
        return;
    L126:
        if (r3.equals("pause") == false) goto L130;
        r20.zzu();
        return;
    L130:
        if (r3.equals("play") == false) goto L134;
        r20.zzv();
        return;
    L134:
        if (r3.equals("show") == false) goto L138;
        r20.setVisibility(0);
        return;
    L138:
        if (r3.equals("src") == false) goto L159;
        String r29 = (String) r23.get("src");
        if (r23.containsKey("periodicReportIntervalMs") == true) goto L213;
    L141:
        Integer r30 = null;
    L145:
        String[] r31 = {r29};
        String r32 = (String) r23.get("demuxed");
        if (r32 != null) goto L219;
    L154:
        if (r30 == null) goto L156;
        r2.zzA(r30.intValue());
    L156:
        r20.zzE(r29, r31);
        return;
    L219:
        JSONArray r33 = new JSONArray(r32);     // Catch: JSONException -> L153
        String[] r34 = new String[r33.length()];     // Catch: JSONException -> L153
        int r111 = 0;
    L149:
        if (r111 >= r33.length()) goto L152;
        r34[r111] = r33.getString(r111);     // Catch: JSONException -> L153
        r111 = r111 + 1;
        goto L149
    L152:
        r31 = r34;
    L153:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Malformed demuxed URL list for playback: ".concat(r32));
        r31 = new String[]{r29};
        goto L154
    L213:
        r30 = Integer.valueOf(Integer.parseInt((String) r23.get("periodicReportIntervalMs")));     // Catch: NumberFormatException -> L144
    L144:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ".concat(String.valueOf((String) r23.get("periodicReportIntervalMs"))));
        goto L141
    L159:
        if (r3.equals("touchMove") == false) goto L165;
        Context r35 = r2.getContext();
        r20.zzH(zzb(r35, r23, "dx", 0), zzb(r35, r23, "dy", 0));
        if (this.zza == true) goto L231;
        r2.zzu();
        this.zza = true;
        return;
    L231:
        return;
    L165:
        if (r3.equals("volume") == false) goto L175;
        String r36 = (String) r23.get("volume");
        if (r36 != null) goto L221;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Level parameter missing from volume video GMSG.");
        return;
    L221:
        r20.zzG(Float.parseFloat(r36));     // Catch: NumberFormatException -> L172
        return;
    L172:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not parse volume parameter from volume video GMSG: ".concat(r36));
        return;
    L175:
        if (r3.equals("watermark") == false) goto L178;
        r20.zzn();
        return;
    L178:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unknown video action: ".concat(r3));
        return;
    L69:
        if (r3.equals("timeupdate") == false) goto L79;
        String r37 = (String) r23.get("currentTime");
        if (r37 != null) goto L225;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("currentTime parameter missing from timeupdate video GMSG.");
        return;
    L225:
        r19.zzt(Float.parseFloat(r37));     // Catch: NumberFormatException -> L76
        return;
    L76:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not parse currentTime parameter from timeupdate video GMSG: ".concat(r37));
        return;
    L79:
        if (r3.equals("skip") == false) goto L83;
        r19.zzu();
        return;
    L180:
        Context r38 = r2.getContext();
        int r39 = zzb(r38, r23, "x", 0);
        int r112 = zzb(r38, r23, "y", 0);
        int r40 = zzb(r38, r23, "w", -1);
        zzbeg r41 = zzbep.zzdR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r41)).booleanValue() == false) goto L186;
        if (r40 != (-1)) goto L184;
        int r42 = r2.zzh();
    L190:
        int r43 = zzb(r38, r23, "h", -1);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r41)).booleanValue() == false) goto L196;
        int r44 = r2.zzg();
        if (r43 == (-1)) goto L215;
    L199:
        r44 = Math.min(r43, r44);
    L215:
        int r113 = Integer.parseInt((String) r23.get("player"));     // Catch: NumberFormatException -> L202
    L203:
        boolean r114 = Boolean.parseBoolean((String) r23.get("spherical"));
        if (r17 == true) goto L206;
    L211:
        r16.zzc(r39, r112, r42, r44);
        return;
    L206:
        if (r16.zza() != null) goto L211;
        r16.zzd(r39, r112, r42, r44, r113, r114, new zzced((String) r23.get("flags")));
        zzcds r45 = r16.zza();
        if (r45 == null) goto L232;
        zzc(r45, r23);
        return;
    L232:
        return;
    L202:
        r113 = 0;
        goto L203
    L196:
        if (com.google.android.gms.ads.internal.util.zze.zzc() == false) goto L198;
        com.google.android.gms.ads.internal.util.zze.zza("Calculate height with original height " + r43 + ", videoHost.getVideoBoundingHeight() " + r2.zzg() + ", y " + r112 + ".");
    L198:
        r44 = r2.zzg() - r112;
        goto L199
    L184:
        int r115 = r2.zzh();
    L189:
        r42 = Math.min(r40, r115);
        goto L190
    L186:
        if (com.google.android.gms.ads.internal.util.zze.zzc() == false) goto L188;
        com.google.android.gms.ads.internal.util.zze.zza("Calculate width with original width " + r40 + ", videoHost.getVideoBoundingWidth() " + r2.zzh() + ", x " + r39 + ".");
    L188:
        r115 = r2.zzh() - r39;
        goto L189
    L13:
        r5 = null;
        goto L14
    L9:
        r4 = null;
        goto L11
    }
}
