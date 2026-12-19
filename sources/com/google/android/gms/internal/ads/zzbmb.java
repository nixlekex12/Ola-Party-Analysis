package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbmb implements zzblp {

    @Nullable
    private final com.google.android.gms.ads.internal.zzb zza;

    @Nullable
    private final zzdvc zzb;
    private final com.google.android.gms.ads.internal.util.client.zzr zzc;

    @Nullable
    private final zzbud zzd;

    @Nullable
    private final zzefz zze;

    @Nullable
    private final zzcqd zzf;
    private com.google.android.gms.ads.internal.overlay.zzy zzg;
    private final zzgge zzh;

    public zzbmb(com.google.android.gms.ads.internal.zzb r2, zzbud r3, zzefz r4, zzdvc r5, zzcqd r6) {
        this.zzh = zzcci.zzf;
        this.zza = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzb = r5;
        this.zzc = new com.google.android.gms.ads.internal.util.client.zzr(null);
        this.zzf = r6;
    }

    public static int zzb(Map r1) {
        String r2 = (String) r1.get("o");
        if (r2 != null) goto L5;
        return -1;
    L5:
        if ("p".equalsIgnoreCase(r2) == false) goto L9;
        return 7;
    L9:
        if ("l".equalsIgnoreCase(r2) == false) goto L13;
        return 6;
    L13:
        if ("c".equalsIgnoreCase(r2) == false) goto L18;
        return 14;
    L18:
        return -1;
    }

    @VisibleForTesting
    static Uri zzc(Context r2, zzaxd r3, Uri r4, View r5, @Nullable Activity r6, @Nullable zzfhs r7) {
        if (r3 != null) goto L19;
        return r4;
    L19:
        zzbeg r0 = zzbep.zzlW;     // Catch: Exception -> L14 zzaxe -> L17
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        if (r7 == null) goto L11;
        if (r3.zze(r4) == false) goto L18;
        r4 = r7.zza(r4, r2, r5, r6);     // Catch: Exception -> L14 zzaxe -> L17
    L18:
    L11:
        if (r3.zze(r4) == false) goto L18;
        r4 = r3.zza(r4, r2, r5, r6);     // Catch: Exception -> L14 zzaxe -> L17
    L14:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "OpenGmsgHandler.maybeAddClickSignalsToUri");
    L16:
        return r4;
    }

    @VisibleForTesting
    static Uri zzd(Uri r3) {
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error adding click uptime parameter to url: ".concat(String.valueOf(r3.toString())), e);
    L8:
        return r3;
    L3:
        if (r3.getQueryParameter("aclk_ms") == null) goto L8;
        String r0 = String.valueOf(SystemClock.uptimeMillis());     // Catch: UnsupportedOperationException -> L6
        return r3.buildUpon().appendQueryParameter("aclk_upms", r0).build();
    }

    static /* bridge */ /* synthetic */ void zze(zzbmb r0, String r1, com.google.android.gms.ads.internal.client.zza r2, Map r3, String r4) {
        r0.zzh(r1, r2, r3, r4);
    }

    public static boolean zzf(Map r1) {
        return "1".equals(r1.get("custom_close"));
    }

    static /* bridge */ /* synthetic */ void zzg(zzbmb r0, int r1) {
        r0.zzm(r1);
    }

    private final void zzh(String r29, com.google.android.gms.ads.internal.client.zza r30, Map r31, String r32) {
        zzchd r10 = (zzchd) r30;
        zzfgt r0 = r10.zzD();
        zzfgw r2 = r10.zzR();
        boolean r11 = false;
        if (r0 == null) goto L6;
        if (r2 == null) goto L6;
        String r3 = r2.zzb;
        boolean r12 = r0.zzaj;
        String r13 = r3;
    L7:
        zzbeg r1 = zzbep.zzkK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L10;
    L14:
        boolean r6 = true;
    L15:
        zzbeg r4 = zzbep.zzmH;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == true) goto L18;
    L22:
        boolean r14 = false;
    L24:
        if ("expand".equalsIgnoreCase(r32) == false) goto L32;
        if (r10.zzaF() == false) goto L29;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot expand WebView that is already expanded.");
        return;
    L29:
        zzk(false);
        ((zzcin) r30).zzaL(zzf(r31), zzb(r31), r6);
        return;
    L32:
        if ("webapp".equalsIgnoreCase(r32) == false) goto L46;
        zzk(false);
        zzbeg r5 = zzbep.zzlR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == true) goto L36;
    L38:
        boolean r19 = false;
    L39:
        zzcin r15 = (zzcin) r30;
        boolean r16 = zzf(r31);
        int r17 = zzb(r31);
        if (r29 == null) goto L43;
        r15.zzaN(r16, r17, r29, r6, r19);
        return;
    L43:
        r15.zzaM(r16, r17, (String) r31.get("html"), (String) r31.get("baseurl"), r6);
        return;
    L36:
        if (Objects.equals(r31.get("is_allowed_for_lock_screen"), "1") == false) goto L38;
        r19 = true;
        goto L39
    L46:
        if ("chrome_custom_tab".equalsIgnoreCase(r32) == false) goto L74;
        r10.getContext();
        zzbeg r7 = zzbep.zzeB;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L54;
        zzbeg r8 = zzbep.zzeF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L53;
        com.google.android.gms.ads.internal.util.zze.zza("User opt out chrome custom tab.");
        goto L54
    L53:
        r11 = true;
    L54:
        boolean r9 = zzbfm.zzg(r10.getContext());
        if (r11 == false) goto L71;
        if (r9 == true) goto L58;
        zzm(4);
        goto L71
    L58:
        zzk(true);
        if (TextUtils.isEmpty(r29) == false) goto L62;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot open browser with null or empty url");
        zzm(7);
        return;
    L62:
        Uri r18 = Uri.parse(r29);
        Uri r20 = zzd(zzc(r10.getContext(), r10.zzI(), r18, r10.zzF(), r10.zzi(), r10.zzS()));
        if (r12 == true) goto L65;
    L69:
        this.zzg = new zzbly(this);
        ((zzcin) r30).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(null, r20.toString(), null, null, null, null, null, null, ObjectWrapper.wrap(this.zzg).asBinder(), true), r6, r14);
        return;
    L65:
        if (this.zze == null) goto L69;
        if (zzl(r30, r10.getContext(), r20.toString(), r13) == false) goto L69;
        return;
    L71:
        r31.put("use_first_package", "true");
        r31.put("use_running_process", "true");
        zzj(r30, r31, r12, r13, r6, r14);
        return;
    L74:
        if ("app".equalsIgnoreCase(r32) == false) goto L81;
        if ("true".equalsIgnoreCase((String) r31.get("system_browser")) == false) goto L81;
        zzj(r30, r31, r12, r13, r6, r14);
        return;
    L81:
        if ("open_app".equalsIgnoreCase(r32) == false) goto L101;
        zzbeg r21 = zzbep.zzio;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r21)).booleanValue() == false) goto L159;
        zzk(true);
        String r22 = (String) r31.get("p");
        if (r22 != null) goto L88;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Package name missing from open app action.");
        return;
    L88:
        if (r12 == true) goto L90;
    L93:
        PackageManager r23 = r10.getContext().getPackageManager();
        if (r23 != null) goto L97;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot get package manager from open app action.");
        return;
    L97:
        Intent r24 = r23.getLaunchIntentForPackage(r22);
        if (r24 == null) goto L161;
        ((zzcin) r30).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(r24, this.zzg), r6, r14);
        return;
    L161:
        return;
    L90:
        if (this.zze == null) goto L93;
        if (zzl(r30, r10.getContext(), r22, r13) == false) goto L93;
        return;
    L159:
        return;
    L101:
        zzk(true);
        String r25 = (String) r31.get("intent_url");
        Intent r26 = null;
        if (TextUtils.isEmpty(r25) == false) goto L157;
    L107:
        Intent r27 = r26;
        if (r27 != null) goto L110;
    L119:
        zzbeg r28 = zzbep.zziG;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r28)).booleanValue() == true) goto L122;
    L126:
        boolean r110 = false;
    L127:
        HashMap r33 = new HashMap();
        if (r110 == false) goto L130;
        HashMap r111 = r33;
        this.zzg = new zzblz(this, r6, r30, r33, r31);
        boolean r112 = false;
    L132:
        if (r27 == null) goto L143;
        if (r12 == true) goto L135;
    L141:
        ((zzcin) r30).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(r27, this.zzg), r112, r14);
        return;
    L135:
        if (this.zze == null) goto L141;
        if (zzl(r30, r10.getContext(), r27.getData().toString(), r13) == false) goto L141;
        if (r110 == false) goto L162;
        r111.put((String) r31.get("event_id"), Boolean.TRUE);
        ((zzbok) r30).zzd("openIntentAsync", r111);
        return;
    L162:
        return;
    L143:
        boolean r34 = r14;
        if (TextUtils.isEmpty(r29) == true) goto L146;
        Uri r210 = Uri.parse(r29);
        String r35 = zzd(zzc(r10.getContext(), r10.zzI(), r210, r10.zzF(), r10.zzi(), r10.zzS())).toString();
    L147:
        if (r12 == true) goto L149;
    L155:
        String r211 = r35;
        ((zzcin) r30).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc((String) r31.get("i"), r211, (String) r31.get("m"), (String) r31.get("p"), (String) r31.get("c"), (String) r31.get("f"), (String) r31.get("e"), this.zzg), r112, r34);
        return;
    L149:
        if (this.zze == null) goto L155;
        if (zzl(r30, r10.getContext(), r35, r13) == false) goto L155;
        if (r110 == false) goto L163;
        r111.put((String) r31.get(r5), Boolean.TRUE);
        ((zzbok) r30).zzd("openIntentAsync", r111);
        return;
    L163:
        return;
    L146:
        r35 = r29;
        goto L147
    L130:
        r111 = r33;
        r112 = r6;
        goto L132
    L122:
        if ("intent_async".equalsIgnoreCase(r32) == false) goto L126;
        if (r31.containsKey("event_id") == false) goto L126;
        r110 = true;
        goto L127
    L110:
        if (r27.getData() == null) goto L119;
        Uri r36 = r27.getData();
        if (Uri.EMPTY.equals(r36) == true) goto L119;
        Uri r37 = zzd(zzc(r10.getContext(), r10.zzI(), r36, r10.zzF(), r10.zzi(), r10.zzS()));
        if (TextUtils.isEmpty(r27.getType()) == true) goto L118;
        zzbeg r38 = zzbep.zzip;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r38)).booleanValue() == false) goto L118;
        r27.setDataAndType(r37, r27.getType());
    L118:
        r27.setData(r37);
        goto L119
    L157:
        r26 = Intent.parseUri(r25, 0);     // Catch: URISyntaxException -> L105
    L105:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error parsing the url: ".concat(String.valueOf(r25)), e);
        goto L107
    L18:
        if (r31.containsKey("ig_cl") == false) goto L22;
        if (((String) r31.get("ig_cl")).equals("true") == false) goto L22;
        r14 = true;
        goto L24
    L10:
        if (r31.containsKey("sc") == false) goto L14;
        if (((String) r31.get("sc")).equals("0") == false) goto L14;
        r6 = false;
    L6:
        r13 = "";
        r12 = false;
        goto L7
    }

    private final void zzi(Context r8, String r9, String r10) {
        this.zze.zzc(r9);
        zzdvc r2 = this.zzb;
        if (r2 == null) goto L6;
        zzegk.zzc(r8, r2, this.zze, r9, "dialog_not_shown", zzgbf.zze("dialog_not_shown_reason", r10));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v23, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    private final void zzj(com.google.android.gms.ads.internal.client.zza r20, Map r21, boolean r22, String r23, boolean r24, boolean r25) {
        boolean r3 = true;
        zzk(true);
        zzchd r4 = (zzchd) r20;
        Context r11 = r4.getContext();
        zzaxd r12 = r4.zzI();
        View r13 = r4.zzF();
        zzfhs r14 = r4.zzS();
        ActivityManager r15 = (ActivityManager) r11.getSystemService("activity");
        String r5 = (String) r21.get("u");
        Object r16 = null;
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L4:
        ?? r2 = r16;
    L51:
        if (r22 == true) goto L53;
    L59:
        com.google.android.gms.ads.internal.client.zza r6 = r20;
    L65:
        ((zzcin) r6).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(r2, this.zzg), r24, r25);     // Catch: ActivityNotFoundException -> L62
        return;
    L62:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(e.getMessage());
        return;
    L53:
        if (this.zze == null) goto L59;
        if (r2 == 0) goto L59;
        r6 = r20;
        if (zzl(r6, r4.getContext(), r2.getData().toString(), r23) == false) goto L65;
        return;
    L5:
        Uri r7 = zzd(zzc(r11, r12, Uri.parse(r5), r13, null, r14));
        boolean r17 = Boolean.parseBoolean((String) r21.get("use_first_package"));
        boolean r18 = Boolean.parseBoolean((String) r21.get("use_running_process"));
        if (Boolean.parseBoolean((String) r21.get("use_custom_tabs")) == true) goto L12;
        zzbeg r8 = zzbep.zzez;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == true) goto L12;
        r3 = false;
    L12:
        if ("http".equalsIgnoreCase(r7.getScheme()) == false) goto L17;
        Uri.Builder r9 = r7.buildUpon().scheme("https");
    L14:
        r16 = r9.build();
    L15:
        ?? r10 = r16;
        ArrayList r19 = new ArrayList();
        Intent r26 = zzbma.zza(r7, r11, r12, r13, r14);
        Intent r27 = zzbma.zza(r10, r11, r12, r13, r14);
        if (r3 == false) goto L22;
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzo(r11, r26);
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzo(r11, r27);
    L22:
        ArrayList r28 = r19;
        ResolveInfo r29 = zzbma.zzd(r26, r19, r11, r12, r13, r14);
        if (r29 != null) goto L25;
        if (r27 == null) goto L32;
        ResolveInfo r30 = zzbma.zzc(r27, r11, r12, r13, r14);
        if (r30 == null) goto L32;
        Intent r31 = zzbma.zzb(r26, r30, r11, r12, r13, r14);
        ResolveInfo r32 = zzbma.zzc(r31, r11, r12, r13, r14);
        r2 = r31;
        if (r32 != null) goto L51;
    L32:
        if (r28.isEmpty() == true) goto L50;
        if (r18 == false) goto L47;
        if (r15 == null) goto L47;
        List<ActivityManager.RunningAppProcessInfo> r33 = r15.getRunningAppProcesses();
        if (r33 == null) goto L47;
        int r34 = r28.size();
        int r110 = 0;
    L39:
        if (r110 >= r34) goto L47;
        ArrayList r35 = r28;
        ResolveInfo r36 = (ResolveInfo) r35.get(r110);
        Iterator<ActivityManager.RunningAppProcessInfo> r37 = r33.iterator();
    L41:
        int r111 = r110 + 1;
        if (r37.hasNext() == false) goto L46;
        if (r37.next().processName.equals(r36.activityInfo.packageName) == false) goto L41;
        r29 = r36;
        goto L25
    L46:
        r28 = r35;
        r110 = r111;
    L47:
        ArrayList r38 = r28;
        if (r17 == false) goto L50;
        r29 = (ResolveInfo) r38.get(0);
    L50:
        r2 = r26;
    L25:
        r16 = zzbma.zzb(r26, r29, r11, r12, r13, r14);
        goto L4
    L17:
        if ("https".equalsIgnoreCase(r7.getScheme()) == false) goto L15;
        r9 = r7.buildUpon().scheme("http");
        goto L14
    }

    private final void zzk(boolean r2) {
        zzbud r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.zza(r2);
        return;
    }

    private final boolean zzl(com.google.android.gms.ads.internal.client.zza r9, Context r10, String r11, String r12) {
        zzdvc r1 = this.zzb;
        if (r1 == null) goto L6;
        zzegk.zzc(r10, r1, this.zze, r12, "offline_open", new HashMap());
    L6:
        if (com.google.android.gms.ads.internal.zzu.zzo().zzA(r10) == false) goto L9;
        this.zze.zzh(this.zzc, r12);
        return false;
    L9:
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.util.zzbt r0 = com.google.android.gms.ads.internal.util.zzt.zzz(r10);
        com.google.android.gms.ads.internal.zzu.zzp();
        boolean r2 = androidx.core.app.u0.d(r10).a();
        boolean r3 = com.google.android.gms.ads.internal.zzu.zzq().zzi(r10, "offline_notification_channel");
        zzchd r4 = (zzchd) r9;
        if (r4.zzO().zzi() == true) goto L12;
    L14:
        boolean r5 = false;
    L15:
        if (r2 == true) goto L28;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (androidx.core.app.u0.d(r10).a() == false) goto L20;
    L26:
        zzi(r10, r12, "notifications_disabled");
        return false;
    L20:
        if (Build.VERSION.SDK_INT >= 33) goto L22;
        zzbeg r6 = zzbep.zziz;
    L24:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L26;
    L22:
        r6 = zzbep.zziy;
    L28:
        if (r3 == false) goto L31;
        zzi(r10, r12, "notification_channel_disabled");
        return false;
    L31:
        if (r0 != null) goto L34;
        zzi(r10, r12, "work_manager_unavailable");
        return false;
    L34:
        if (r5 == false) goto L37;
        zzi(r10, r12, "ad_no_activity");
        return false;
    L37:
        zzbeg r7 = zzbep.zziw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == true) goto L42;
        zzi(r10, r12, "notification_flow_disabled");
        return false;
    L42:
        if (r4.zzL() != null) goto L44;
    L51:
        ((zzcin) r9).zzaK(r12, r11, 14);
    L52:
        r9.onAdClicked();
        return true;
    L44:
        if (r4.zzi() == null) goto L51;
        zzegl r8 = zzegm.zze();
        r8.zza(r4.zzi());
        r8.zzb(null);
        r8.zzc(r12);
        r8.zzd(r11);
        zzegm r13 = r8.zze();
        r4.zzL().zzf(r13);     // Catch: Exception -> L48
    L48:
        e = move-exception;
        zzi(r10, r12, e.getMessage());
        return false;
    L12:
        if (r4.zzi() != null) goto L14;
        r5 = true;
        goto L15
    }

    private final void zzm(int r4) {
        zzdvc r0 = this.zzb;
        if (r0 != null) goto L5;
        return;
    L5:
        zzdvb r1 = r0.zza();
        r1.zzb("action", "cct_action");
        switch(r4) {
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            default: goto L7;
        };
    L7:
        String r5 = "WRONG_EXP_SETUP";
    L15:
        r1.zzb("cct_open_status", r5);
        r1.zzf();
        return;
    L8:
        r5 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        goto L15
    L9:
        r5 = "EMPTY_URL";
        goto L15
    L10:
        r5 = "ACTIVITY_NOT_FOUND";
        goto L15
    L11:
        r5 = "CCT_READY_TO_OPEN";
        goto L15
    L12:
        r5 = "CCT_NOT_SUPPORTED";
        goto L15
    L13:
        r5 = "CONTEXT_NULL";
        goto L15
    L14:
        r5 = "CONTEXT_NOT_AN_ACTIVITY";
        goto L15
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r5, Map r6) {
        com.google.android.gms.ads.internal.client.zza r7 = (com.google.android.gms.ads.internal.client.zza) r5;
        String r0 = (String) r6.get("u");
        Map r1 = new HashMap();
        zzchd r2 = (zzchd) r7;
        if (r2.zzD() == null) goto L5;
        r1 = r2.zzD().zzax;
    L5:
        String r3 = zzcaw.zzc(r0, r2.getContext(), true, r1);
        String r4 = (String) r6.get("a");
        if (r4 != null) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Action missing from an open GMSG.");
        return;
    L9:
        com.google.android.gms.ads.internal.zzb r8 = this.zza;
        if (r8 != null) goto L12;
    L16:
        zzbeg r9 = zzbep.zzka;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue() == true) goto L19;
    L23:
        com.google.common.util.concurrent.m r10 = zzgft.zzh(r3);
    L24:
        zzgft.zzr(r10, new zzblx(this, r6, r7, r4), this.zzh);
        return;
    L19:
        if (this.zzf == null) goto L23;
        if (zzcqd.zzj(r3) == false) goto L23;
        r10 = this.zzf.zzb(r3, com.google.android.gms.ads.internal.client.zzay.zze());
        goto L24
    L12:
        if (r8.zzc() == true) goto L16;
        this.zza.zzb(r3);
    }
}
