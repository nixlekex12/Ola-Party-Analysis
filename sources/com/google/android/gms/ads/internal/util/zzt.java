package com.google.android.gms.ads.internal.util;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsIntent;
import com.android.billingclient.api.i1;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbfm;
import com.google.android.gms.internal.ads.zzbgt;
import com.google.android.gms.internal.ads.zzbyf;
import com.google.android.gms.internal.ads.zzcgu;
import com.google.android.gms.internal.ads.zzcig;
import com.google.android.gms.internal.ads.zzdsg;
import com.google.android.gms.internal.ads.zzfgt;
import com.google.android.gms.internal.ads.zzfgw;
import com.google.android.gms.internal.ads.zzfuv;
import com.google.android.gms.internal.ads.zzfxr;
import com.google.android.gms.internal.ads.zzfyt;
import com.google.android.gms.internal.ads.zzgft;
import com.google.android.gms.internal.ads.zzhlh;
import com.google.common.util.concurrent.m;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public final class zzt {
    public static final zzfuv zza = null;
    private final AtomicReference zzb;
    private final AtomicReference zzc;
    private final AtomicReference zzd;
    private final AtomicBoolean zze;
    private boolean zzf;
    private final Object zzg;

    @GuardedBy
    private String zzh;
    private volatile String zzi;
    private boolean zzj;
    private boolean zzk;
    private final Executor zzl;

    static {
        zza = new zzf(Looper.getMainLooper());
    }

    public zzt() {
        this.zzb = new AtomicReference(null);
        this.zzc = new AtomicReference(null);
        this.zzd = new AtomicReference(new Bundle());
        this.zze = new AtomicBoolean();
        this.zzf = true;
        this.zzg = new Object();
        this.zzj = false;
        this.zzk = false;
        this.zzl = com.yy.base.taskexecutor.hook.a.h("\u200bcom.google.android.gms.ads.internal.util.zzt", "com.google.android.gms.ads.internal.util.zzt#<init>");
    }

    public static final boolean zzA(Context r1, String r2) {
        Context r3 = zzbyf.zza(r1);
        String r0 = r3.getPackageName();
        if (Wrappers.packageManager(r3).checkPermission(r2, r0) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean zzB(Context r0) {
        return DeviceProperties.isBstar(r0);
    L4:
        return false;
    }

    public static final boolean zzC(String r6) {
        if (com.google.android.gms.ads.internal.util.client.zzl.zzk() == true) goto L5;
        return false;
    L5:
        zzbeg r0 = zzbep.zzeV;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
        return false;
    L8:
        zzbeg r1 = zzbep.zzeX;
        String r2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1);
        if (r2.isEmpty() == true) goto L16;
        String[] r3 = r2.split(";");
        int r4 = r3.length;
        int r5 = 0;
    L11:
        if (r5 >= r4) goto L16;
        if (r3[r5].equals(r6) == true) goto L14;
        r5 = r5 + 1;
        goto L11
    L14:
        return false;
    L16:
        zzbeg r7 = zzbep.zzeW;
        String r8 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7);
        if (r8.isEmpty() == false) goto L19;
        return true;
    L19:
        String[] r9 = r8.split(";");
        int r10 = r9.length;
        int r11 = 0;
    L20:
        if (r11 >= r10) goto L25;
        if (r9[r11].equals(r6) == true) goto L23;
        r11 = r11 + 1;
        goto L20
    L23:
        return true;
    L25:
        return false;
    }

    public static final boolean zzD(Context r1) {
        if (r1 != null) goto L5;
        return false;
    L5:
        KeyguardManager r2 = zzX(r1);
        if (r2 != null) goto L8;
    L11:
        return false;
    L8:
        if (r2.isKeyguardLocked() == false) goto L11;
        return true;
    }

    public static final boolean zzE(Context r3) {
        r3.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi");     // Catch: Throwable -> L5 ClassNotFoundException -> L8
        return false;
    L8:
        return true;
    L5:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error loading class.", th);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "AdUtil.isLiteSdk");
        return false;
    }

    public static final boolean zzF() {
        int r0 = Process.myUid();
        if (r0 != 0) goto L5;
        return true;
    L5:
        if (r0 == 1000) goto L11;
        return false;
    L11:
        return true;
    }

    public static final boolean zzG(Context r6) {
        ActivityManager r1 = (ActivityManager) r6.getSystemService("activity");     // Catch: Throwable -> L28
        KeyguardManager r2 = (KeyguardManager) r6.getSystemService("keyguard");     // Catch: Throwable -> L28
        if (r1 == null) goto L27;
        if (r2 == null) goto L27;
        List<ActivityManager.RunningAppProcessInfo> r3 = r1.getRunningAppProcesses();     // Catch: Throwable -> L28
        if (r3 != null) goto L10;
        return false;
    L10:
        Iterator<ActivityManager.RunningAppProcessInfo> r4 = r3.iterator();     // Catch: Throwable -> L28
    L12:
        if (r4.hasNext() == false) goto L37;
        ActivityManager.RunningAppProcessInfo r5 = r4.next();     // Catch: Throwable -> L28
        if (Process.myPid() != r5.pid) goto L12;
        if (r5.importance == 100) goto L18;
        return true;
    L18:
        if (r2.inKeyguardRestrictedInputMode() == true) goto L34;
        PowerManager r7 = (PowerManager) r6.getSystemService("power");     // Catch: Throwable -> L28
        if (r7 == null) goto L35;
        if (r7.isScreenOn() == false) goto L36;
        return false;
    L36:
        return true;
    L35:
        return true;
    L34:
        return true;
    L37:
        return true;
    L27:
        return false;
    }

    public static final boolean zzH(Context r2) {
        Bundle r3 = zzY(r2);     // Catch: RemoteException -> L10
        String r1 = r3.getString("com.google.android.gms.ads.INTEGRATION_MANAGER");     // Catch: RemoteException -> L10
        if (TextUtils.isEmpty(zzZ(r3)) == false) goto L9;
        if (TextUtils.isEmpty(r1) == true) goto L9;
        return true;
    L9:
        return false;
    }

    public static final boolean zzI(Context r5) {
        if ((r5 instanceof Activity) == true) goto L5;
        return false;
    L5:
        Window r6 = ((Activity) r5).getWindow();
        if (r6 != null) goto L8;
    L18:
        return false;
    L8:
        if (r6.getDecorView() == null) goto L18;
        Rect r0 = new Rect();
        Rect r2 = new Rect();
        r6.getDecorView().getGlobalVisibleRect(r0, null);
        r6.getDecorView().getWindowVisibleDisplayFrame(r2);
        if (r0.bottom == 0) goto L18;
        if (r2.bottom == 0) goto L18;
        if (r0.top != r2.top) goto L18;
        return true;
    }

    public static final void zzJ(View r17, int r18, MotionEvent r19) {
        View r0 = r17;
        int[] r2 = new int[2];
        Rect r3 = new Rect();
        String r4 = r17.getContext().getPackageName();     // Catch: Exception -> L31
        if ((r0 instanceof zzdsg) == false) goto L7;
        r0 = ((zzdsg) r0).getChildAt(0);     // Catch: Exception -> L31
    L7:
        if ((r0 instanceof com.google.android.gms.ads.formats.zzj) == false) goto L9;
    L12:
        String r5 = "NATIVE";
        int r8 = 1;
    L14:
        if (r0.getLocalVisibleRect(r3) == false) goto L16;
        int r9 = r3.width();     // Catch: Exception -> L31
        int r6 = r3.height();     // Catch: Exception -> L31
    L17:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Exception -> L31
        long r10 = zzw(r0);     // Catch: Exception -> L31
        r0.getLocationOnScreen(r2);     // Catch: Exception -> L31
        int r12 = r2[0];     // Catch: Exception -> L31
        int r7 = r2[1];     // Catch: Exception -> L31
        String r14 = "none";
        if ((r0 instanceof zzcig) == false) goto L23;
        zzfgw r13 = ((zzcig) r0).zzR();     // Catch: Exception -> L31
        if (r13 == null) goto L23;
        String r15 = r13.zzb;     // Catch: Exception -> L31
        r0.setContentDescription(r15 + ":" + r0.hashCode());     // Catch: Exception -> L31
    L25:
        if ((r0 instanceof zzcgu) == false) goto L29;
        zzfgt r1 = ((zzcgu) r0).zzD();     // Catch: Exception -> L31
        if (r1 == null) goto L29;
        r5 = zzfgt.zza(r1.zzb);     // Catch: Exception -> L31
        r8 = r1.zzf;     // Catch: Exception -> L31
        r14 = r1.zzF;     // Catch: Exception -> L31
    L29:
        com.google.android.gms.ads.internal.util.client.zzm.zzi(String.format(Locale.US, "<Ad hashCode=%d, package=%s, adNetCls=%s, gwsQueryId=%s, format=%s, impType=%d, class=%s, x=%d, y=%d, width=%d, height=%d, vWidth=%d, vHeight=%d, alpha=%d, state=%s>", new Object[]{Integer.valueOf(r0.hashCode()), r4, r14, r15, r5, Integer.valueOf(r8), r0.getClass().getName(), Integer.valueOf(r12), Integer.valueOf(r7), Integer.valueOf(r0.getWidth()), Integer.valueOf(r0.getHeight()), Integer.valueOf(r9), Integer.valueOf(r6), Long.valueOf(r10), Integer.toString(r18, 2)}));     // Catch: Exception -> L31
        return;
    L23:
        r15 = "none";
        goto L25
    L16:
        r6 = 0;
        r9 = 0;
        goto L17
    L9:
        if ((r0 instanceof NativeAdView) == true) goto L12;
        r5 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        r8 = 0;
    L31:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failure getting view location.", e);
    }

    public static final AlertDialog.Builder zzK(Context r2) {
        com.google.android.gms.ads.internal.zzu.zzq();
        return new AlertDialog.Builder(r2, R.style.Theme.Material.Dialog.Alert);
    }

    public static final void zzL(Context r2, String r3, String r4) {
        ArrayList r0 = new ArrayList();
        r0.add(r4);
        Iterator r5 = r0.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        new zzca(r2, r3, (String) r5.next()).zzb();
        goto L4
    }

    public static final void zzM(Context r1, Throwable r2) {
        if (r1 == null) goto L12;
        if (((Boolean) zzbgt.zzb.zze()).booleanValue() == false) goto L11;
        CrashUtils.addDynamiteErrorToDropBox(r1, r2);
        return;
    L11:
        return;
    L13:
        return;
    }

    public static final String zzN(InputStreamReader r4) throws IOException {
        StringBuilder r0 = new StringBuilder(Segment.SIZE);
        char[] r1 = new char[2048];
    L3:
        int r2 = r4.read(r1);
        if (r2 == (-1)) goto L7;
        r0.append(r1, 0, r2);
        goto L3
    L7:
        return r0.toString();
    }

    public static final int zzO(String r1) {
        return Integer.parseInt(r1);
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not parse value:".concat(e.toString()));
        return 0;
    }

    @Nullable
    public static final Map zzP(Uri r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r4.getQueryParameterNames().iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        String r2 = r1.next();
        if (TextUtils.isEmpty(r2) == true) goto L7;
        r0.put(r2, r4.getQueryParameter(r2));
        goto L7
    L11:
        return r0;
    }

    public static final int[] zzQ(Activity r3) {
        Window r4 = r3.getWindow();
        if (r4 == null) goto L9;
        View r5 = r4.findViewById(R.id.content);
        if (r5 == null) goto L9;
        return new int[]{r5.getWidth(), r5.getHeight()};
    L9:
        return zzu();
    }

    public static final int[] zzR(Activity r6) {
        Window r0 = r6.getWindow();
        if (r0 == null) goto L7;
        View r1 = r0.findViewById(R.id.content);
        if (r1 == null) goto L7;
        int[] r4 = {r1.getTop(), r1.getBottom()};
    L9:
        return new int[]{com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r6, r4[0]), com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r6, r4[1])};
    L7:
        r4 = zzu();
        goto L9
    }

    public static final boolean zzS(View r5, PowerManager r6, KeyguardManager r7) {
        if (com.google.android.gms.ads.internal.zzu.zzp().zzf == true) goto L12;
        if (r7 == null) goto L12;
        if (r7.inKeyguardRestrictedInputMode() == false) goto L12;
        if (zzn(r5) == true) goto L12;
        boolean r8 = false;
    L13:
        long r3 = zzw(r5);
        if (r5.getVisibility() == 0) goto L16;
    L33:
        return false;
    L16:
        if (r5.isShown() == false) goto L33;
        if (r6 != null) goto L19;
    L20:
        if (r8 == false) goto L33;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbm)).booleanValue() == false) goto L28;
        if (r5.getLocalVisibleRect(new Rect()) == true) goto L28;
        if (r5.getGlobalVisibleRect(new Rect()) == false) goto L33;
    L28:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkD)).booleanValue() == true) goto L30;
        return true;
    L30:
        if (r3 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkF)).intValue()) goto L33;
        return true;
    L19:
        if (r6.isScreenOn() == false) goto L33;
    L12:
        r8 = true;
        goto L13
    }

    public static final void zzT(Context r2, Intent r3) {
        zzbeg r0 = zzbep.zzkX;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L11;
        zzab(r2, r3);
        return;
    L11:
        zzab(r2, r3);     // Catch: SecurityException -> L6
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdUtil.startActivityWithUnknownContext");
    }

    public static final void zzU(Context r4, Uri r5) {
        Intent r0 = new Intent("android.intent.action.VIEW", r5);     // Catch: ActivityNotFoundException -> L4
        Bundle r1 = new Bundle();     // Catch: ActivityNotFoundException -> L4
        r0.putExtras(r1);     // Catch: ActivityNotFoundException -> L4
        zzo(r4, r0);     // Catch: ActivityNotFoundException -> L4
        r1.putString("com.android.browser.application_id", r4.getPackageName());     // Catch: ActivityNotFoundException -> L4
        r4.startActivity(r0);     // Catch: ActivityNotFoundException -> L4
        com.google.android.gms.ads.internal.util.client.zzm.zze("Opening " + r5.toString() + " in a new browser.");     // Catch: ActivityNotFoundException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("No browser is found.", e);
    }

    public static final int[] zzV(Activity r5) {
        int[] r0 = zzQ(r5);
        return new int[]{com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r5, r0[0]), com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r5, r0[1])};
    }

    public static final boolean zzW(View r2, Context r3) {
        Context r0 = r3.getApplicationContext();
        if (r0 == null) goto L5;
        PowerManager r1 = (PowerManager) r0.getSystemService("power");
    L7:
        return zzS(r2, r1, zzX(r3));
    L5:
        r1 = null;
        goto L7
    }

    @Nullable
    private static KeyguardManager zzX(Context r1) {
        Object r2 = r1.getSystemService("keyguard");
        if (r2 != null) goto L5;
        return null;
    L5:
        if ((r2 instanceof KeyguardManager) == true) goto L7;
        return null;
    L7:
        return (KeyguardManager) r2;
    }

    @Nullable
    private static Bundle zzY(Context r2) throws RemoteException {
        return Wrappers.packageManager(r2).getApplicationInfo(r2.getPackageName(), TJ.FLAG_FORCESSE3).metaData;
    L4:
        e = move-exception;
        zze.zzb("Error getting metadata", e);
        return null;
    }

    private static String zzZ(Bundle r1) {
        if (r1 == null) goto L14;
        String r2 = r1.getString("com.google.android.gms.ads.APPLICATION_ID");
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return "";
    L7:
        if (r2.matches("^ca-app-pub-[0-9]{16}~[0-9]{10}$") == false) goto L9;
    L10:
        return r2;
    L9:
        if (r2.matches("^/\\d+~.+$") == true) goto L10;
        return "";
    L14:
        return "";
    }

    public static int zza(int r2) {
        if (r2 < 5000) goto L5;
        return r2;
    L5:
        if (r2 <= 0) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("HTTP timeout too low: " + r2 + " milliseconds. Reverting to default timeout: 60000 milliseconds.");
        return 60000;
    L9:
        return 60000;
    }

    private static boolean zzaa(String r3, AtomicReference r4, String r5) {
        if (TextUtils.isEmpty(r3) == false) goto L13;
        return false;
    L13:
        Pattern r0 = (Pattern) r4.get();     // Catch: PatternSyntaxException -> L12
        if (r0 != null) goto L8;
    L9:
        r0 = Pattern.compile(r5);     // Catch: PatternSyntaxException -> L12
        r4.set(r0);     // Catch: PatternSyntaxException -> L12
    L10:
        return r0.matcher(r3).matches();
    L8:
        if (r5.equals(r0.pattern()) == true) goto L10;
    L12:
        return false;
    }

    private static final void zzab(Context r1, Intent r2) {
        r1.startActivity(r2);     // Catch: Throwable -> L4
        return;
    L4:
        r2.addFlags(268435456);
        r1.startActivity(r2);
    }

    private static final String zzac(final Context r3, String r4) {
        if (r4 == null) goto L31;
        zzck r0 = zzck.zza();     // Catch: Exception -> L14
        if (TextUtils.isEmpty(r0.zza) == true) goto L7;
    L12:
        String r1 = r0.zza;     // Catch: Exception -> L14
    L16:
        if (TextUtils.isEmpty(r1) == false) goto L19;
        r1 = WebSettings.getDefaultUserAgent(r3);
    L19:
        if (TextUtils.isEmpty(r1) == false) goto L21;
        r1 = zzq();
    L21:
        String r5 = r1 + " (Mobile; " + r4;
    L26:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdUtil.getUserAgent");
    L29:
        return r5.concat(")");
    L23:
        if (Wrappers.packageManager(r3).isCallerInstantApp() == false) goto L29;
        r5 = r5 + ";aia";     // Catch: Exception -> L26
        goto L29
    L7:
        if (ClientLibraryUtils.isPackageSide() == false) goto L10;
        Object r2 = zzch.zza(r3, new zzci(r3));     // Catch: Exception -> L14
    L11:
        r0.zza = (String) r2;     // Catch: Exception -> L14
        goto L12
    L10:
        final Context r6 = GooglePlayServicesUtilLight.getRemoteContext(r3);     // Catch: Exception -> L14
        r2 = zzch.zza(r3, new zzcj(r6, r3));     // Catch: Exception -> L14
    L14:
        r1 = null;
        goto L16
    L31:
        return zzq();
    }

    public static List zzd() {
        zzbeg r0 = zzbep.zza;
        List r1 = com.google.android.gms.ads.internal.client.zzba.zza().zzb();
        ArrayList r2 = new ArrayList();
        Iterator r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L12;
        String r4 = (String) r3.next();
        Iterator r5 = zzfyt.zzc(zzfxr.zzc(',')).zzd(r4).iterator();
    L7:
        if (r5.hasNext() == false) goto L4;
        r2.add(Long.valueOf((String) r5.next()));     // Catch: NumberFormatException -> L11
    L11:
        zze.zza("Experiment ID is not a number");
        goto L7
    L12:
        return r2;
    }

    static /* bridge */ /* synthetic */ void zze(zzt r0, boolean r1) {
        r0.zzf = r1;
    }

    public static final boolean zzn(View r2) {
        View r3 = r2.getRootView();
        WindowManager.LayoutParams r0 = null;
        if (r3 != null) goto L5;
    L4:
        Activity r4 = null;
    L9:
        if (r4 != null) goto L11;
        return false;
    L11:
        Window r5 = r4.getWindow();
        if (r5 == null) goto L15;
        r0 = r5.getAttributes();
    L15:
        if (r0 != null) goto L17;
    L20:
        return false;
    L17:
        if ((r0.flags & 524288) == 0) goto L20;
        return true;
    L5:
        Context r6 = r3.getContext();
        if ((r6 instanceof Activity) == false) goto L4;
        r4 = (Activity) r6;
        goto L9
    }

    public static final void zzo(Context r3, Intent r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getExtras() == null) goto L7;
        Bundle r0 = r4.getExtras();
    L8:
        r0.putBinder("android.support.customtabs.extra.SESSION", null);
        r0.putString("com.android.browser.application_id", r3.getPackageName());
        r4.putExtras(r0);
        return;
    L7:
        r0 = new Bundle();
        goto L8
    }

    public static final String zzp(Context r1) throws RemoteException {
        if (r1.getApplicationContext() == null) goto L6;
        r1 = r1.getApplicationContext();
    L6:
        return zzZ(zzY(r1));
    }

    static final String zzq() {
        StringBuilder r0 = new StringBuilder(256);
        r0.append("Mozilla/5.0 (Linux; U; Android");
        String r1 = Build.VERSION.RELEASE;
        if (r1 == null) goto L5;
        r0.append(" ");
        r0.append(r1);
    L5:
        r0.append("; ");
        r0.append(Locale.getDefault());
        String r2 = Build.DEVICE;
        if (r2 == null) goto L10;
        r0.append("; ");
        r0.append(r2);
        String r3 = Build.DISPLAY;
        if (r3 == null) goto L10;
        r0.append(" Build/");
        r0.append(r3);
    L10:
        r0.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return r0.toString();
    }

    public static final String zzr() {
        String r0 = Build.MANUFACTURER;
        String r1 = Build.MODEL;
        if (r1.startsWith(r0) == false) goto L6;
        return r1;
    L6:
        return r0 + " " + r1;
    }

    @Nullable
    public static final Integer zzs(Context r1) {
        Object r2 = r1.getSystemService("display");
        if ((r2 instanceof DisplayManager) == true) goto L5;
        return null;
    L5:
        return Integer.valueOf(((DisplayManager) r2).getDisplays().length);
    }

    public static final DisplayMetrics zzt(WindowManager r1) {
        DisplayMetrics r0 = new DisplayMetrics();
        r1.getDefaultDisplay().getMetrics(r0);
        return r0;
    }

    protected static final int[] zzu() {
        return new int[]{0, 0};
    }

    public static final Map zzv(String r7) {
        HashMap r0 = new HashMap();
        JSONObject r1 = new JSONObject(r7);     // Catch: JSONException -> L18
        Iterator<String> r8 = r1.keys();
    L6:
        if (r8.hasNext() == false) goto L17;
        String r2 = r8.next();
        HashSet r3 = new HashSet();
        JSONArray r4 = r1.optJSONArray(r2);
        if (r4 == null) goto L6;
        int r5 = 0;
    L11:
        if (r5 >= r4.length()) goto L16;
        String r6 = r4.optString(r5);
        if (r6 == null) goto L15;
        r3.add(r6);
    L15:
        r5 = r5 + 1;
        goto L11
    L16:
        r0.put(r2, r3);
        goto L6
    L17:
        return r0;
    L18:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdUtil.getMapOfFileNamesToKeysFromJsonString");
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.ViewParent] */
    public static final long zzw(View r3) {
        float r0 = Float.MAX_VALUE;
    L3:
        float r2 = 0.0f;
        if ((r3 instanceof View) == false) goto L8;
        View r4 = (View) r3;
        r0 = Math.min(r0, r4.getAlpha());
        r3 = r4.getParent();
        if (r0 > 0.0f) goto L3;
    L8:
        if (r0 < 0.0f) goto L12;
        r2 = r0;
    L12:
        return Math.round(r2 * 100.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final WebResourceResponse zzx(Context r5, String r6, String r7) {
        HashMap r2 = new HashMap();     // Catch: TimeoutException -> L7 InterruptedException -> L9 ExecutionException -> L11 Throwable -> L13
        r2.put("User-Agent", com.google.android.gms.ads.internal.zzu.zzp().zzc(r5, r6));     // Catch: TimeoutException -> L7 InterruptedException -> L9 ExecutionException -> L11 Throwable -> L13
        r2.put("Cache-Control", "max-stale=3600");     // Catch: TimeoutException -> L7 InterruptedException -> L9 ExecutionException -> L11 Throwable -> L13
        String r8 = (String) new zzbq(r5).zzb(0, r7, r2, null).get(60, TimeUnit.SECONDS);     // Catch: TimeoutException -> L7 InterruptedException -> L9 ExecutionException -> L11 Throwable -> L13
        if (r8 == null) goto L15;
        return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(r8.getBytes("UTF-8")));
    L15:
        return null;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not fetch MRAID JS.", e);
        goto L15
    }

    public static final String zzy() {
        Resources r0 = com.google.android.gms.ads.internal.zzu.zzo().zze();
        if (r0 != null) goto L7;
        return "Test Ad";
    L7:
        return r0.getString(com.live.party.R.string.s7);
    }

    @Nullable
    public static final zzbt zzz(Context r3) {
        Object r4 = r3.getClassLoader().loadClass("com.google.android.gms.ads.internal.util.WorkManagerUtil").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L16
        if ((r4 instanceof IBinder) == true) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Instantiated WorkManagerUtil not instance of IBinder.");
        return null;
    L8:
        IBinder r5 = (IBinder) r4;
        if (r5 == null) goto L22;
        IInterface r0 = r5.queryLocalInterface("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
        if ((r0 instanceof zzbt) == false) goto L15;
        return (zzbt) r0;
    L15:
        return new zzbr(r5);
    L22:
        return null;
    L16:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "Failed to instantiate WorkManagerUtil");
        return null;
    }

    public final m zzb(final Uri r2) {
        return zzgft.zzj(new zzn(r2), this.zzl);
    }

    public final String zzc(Context r3, String r4) {
        zzbeg r0 = zzbep.zzlk;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        Object r1 = this.zzg;
        monitor-enter(r1);
        String r2 = this.zzh;     // Catch: Throwable -> L19
        if (r2 == null) goto L16;
        monitor-exit(r1);     // Catch: Throwable -> L19
        return r2;
    L16:
        String r5 = zzac(r3, r4);     // Catch: Throwable -> L19
        this.zzh = r5;     // Catch: Throwable -> L19
        monitor-exit(r1);     // Catch: Throwable -> L19
        return r5;
    L19:
        th = move-exception;
        throw th;
    L5:
        if (this.zzi != null) goto L7;
        this.zzi = zzac(r3, r4);
        return this.zzi;
    L7:
        return this.zzi;
    }

    public final void zzf(Context r1, String r2, boolean r3, HttpURLConnection r4, boolean r5, int r6) {
        int r7 = zza(r6);
        com.google.android.gms.ads.internal.util.client.zzm.zzi("HTTP timeout: " + r7 + " milliseconds.");
        r4.setConnectTimeout(r7);
        r4.setInstanceFollowRedirects(false);
        r4.setReadTimeout(r7);
        if (TextUtils.isEmpty(r4.getRequestProperty("User-Agent")) == false) goto L5;
        r4.setRequestProperty("User-Agent", zzc(r1, r2));
    L5:
        r4.setUseCaches(false);
    }

    final /* synthetic */ void zzg(Context r1, String r2, SharedPreferences r3, String r4) {
        this.zzd.set(zzad.zzb(r1, r2));
    }

    public final void zzh(final Context r7, @Nullable final String r8, String r9, Bundle r10, boolean r11) {
        com.google.android.gms.ads.internal.zzu.zzp();
        r10.putString("device", zzr());
        zzbeg r12 = zzbep.zza;
        r10.putString("eids", TextUtils.join(",", com.google.android.gms.ads.internal.client.zzba.zza().zza()));
        if (r10.isEmpty() == false) goto L5;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Empty or null bundle.");
    L9:
        com.google.android.gms.ads.internal.client.zzay.zzb();
        com.google.android.gms.ads.internal.util.client.zzf.zzx(r7, r8, "gmob-apps", r10, true, new zzl(r7, r8));
        return;
    L5:
        zzbeg r13 = zzbep.zzkA;
        final String r14 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r13);
        if (this.zze.getAndSet(true) == true) goto L8;
        this.zzd.set(zzad.zza(r7, r14, new zzm(this, r7, r14)));
    L8:
        r10.putAll((Bundle) this.zzd.get());
        goto L9
    }

    public final boolean zzi(String r3) {
        zzbeg r0 = zzbep.zzab;
        String r1 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0);
        return zzaa(r3, this.zzb, r1);
    }

    public final boolean zzj(String r3) {
        zzbeg r0 = zzbep.zzac;
        String r1 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0);
        return zzaa(r3, this.zzc, r1);
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final boolean zzk(Context r5) {
        if (this.zzk == false) goto L6;
        return false;
    L6:
        IntentFilter r0 = new IntentFilter();
        r0.addAction("com.google.android.ads.intent.DEBUG_LOGGING_ENABLEMENT_CHANGED");
        zzbep.zza(r5);
        zzbeg r1 = zzbep.zzkW;
        zzp r2 = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L9;
    L11:
        r5.getApplicationContext().registerReceiver(new zzq(this, r2), r0);
    L12:
        this.zzk = true;
        return true;
    L9:
        if (Build.VERSION.SDK_INT < 33) goto L11;
        i1.a(r5.getApplicationContext(), new zzq(this, r2), r0, 4);
        goto L12
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final boolean zzl(Context r5) {
        if (this.zzj == false) goto L6;
        return false;
    L6:
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.USER_PRESENT");
        r0.addAction("android.intent.action.SCREEN_OFF");
        zzbep.zza(r5);
        zzbeg r1 = zzbep.zzkW;
        zzr r2 = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L9;
    L11:
        r5.getApplicationContext().registerReceiver(new zzs(this, r2), r0);
    L12:
        this.zzj = true;
        return true;
    L9:
        if (Build.VERSION.SDK_INT < 33) goto L11;
        i1.a(r5.getApplicationContext(), new zzs(this, r2), r0, 4);
        goto L12
    }

    public final int zzm(Context r7, Uri r8) {
        if (r7 != null) goto L6;
        zze.zza("Trying to open chrome custom tab on a null context");
        return 3;
    L6:
        if ((r7 instanceof Activity) == true) goto L8;
        zze.zza("Chrome Custom Tabs can only work with Activity context.");
        int r0 = 2;
    L9:
        zzbeg r1 = zzbep.zzeC;
        Boolean r3 = (Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1);
        zzbeg r4 = zzbep.zzeD;
        if (true != r3.equals(com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4))) goto L12;
        r0 = 9;
    L12:
        if (r0 == 0) goto L16;
        Intent r2 = new Intent("android.intent.action.VIEW");
        r2.setData(r8);
        r2.addFlags(268435456);
        r7.startActivity(r2);
        return r0;
    L16:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L19;
        zzbfm r5 = new zzbfm();
        r5.zze(new zzo(this, r5, r7, r8));
        r5.zzb((Activity) r7);
    L19:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L23;
        CustomTabsIntent r6 = new CustomTabsIntent.b().a();
        r6.a.setPackage(zzhlh.zza(r7));
        r6.a(r7, r8);
        return 5;
    L23:
        return 5;
    L8:
        r0 = 0;
        goto L9
    }
}
