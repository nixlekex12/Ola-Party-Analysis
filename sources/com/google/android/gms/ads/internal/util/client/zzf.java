package com.google.android.gms.ads.internal.util.client;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.search.SearchAdView;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgt;
import com.google.android.gms.internal.ads.zzfuv;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzf {
    public static final Handler zza = null;
    private static final String zzb = null;
    private static final String zzc = null;
    private static final String zzd = null;
    private static final String zze = null;
    private static final String zzf = null;
    private static final String zzg = null;
    private float zzh;

    static {
        zza = new zzfuv(Looper.getMainLooper());
        zzb = AdView.class.getName();
        zzc = InterstitialAd.class.getName();
        zzd = AdManagerAdView.class.getName();
        zze = AdManagerInterstitialAd.class.getName();
        zzf = SearchAdView.class.getName();
        zzg = AdLoader.class.getName();
    }

    public zzf() {
        this.zzh = -1.0f;
    }

    @Nullable
    private static String zzA(String r9, String r10) {
        int r1 = 0;
    L4:
        if (r1 >= 2) goto L9;
        MessageDigest r2 = MessageDigest.getInstance(r10);     // Catch: ArithmeticException -> L7 NoSuchAlgorithmException -> L8
        r2.update(r9.getBytes());     // Catch: ArithmeticException -> L7 NoSuchAlgorithmException -> L8
    L6:
        return String.format(Locale.US, "%032X", new Object[]{new BigInteger(1, r2.digest())});
    L7:
        return null;
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return null;
    }

    private final JSONArray zzB(Collection r3) throws JSONException {
        JSONArray r0 = new JSONArray();
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        zzC(r0, r4.next());
        goto L4
    L6:
        return r0;
    }

    private final void zzC(JSONArray r2, @Nullable Object r3) throws JSONException {
        if ((r3 instanceof Bundle) == false) goto L8;
        Object r4 = zzi((Bundle) r3);
    L5:
        r2.put(r4);
        return;
    L8:
        if ((r3 instanceof Map) == false) goto L11;
        r4 = zzj((Map) r3);
        goto L5
    L11:
        if ((r3 instanceof Collection) == false) goto L14;
        r4 = zzB((Collection) r3);
        goto L5
    L14:
        if ((r3 instanceof Object[]) == false) goto L16;
        r4 = zzh((Object[]) r3);
        goto L5
    L16:
        r2.put(r3);
    }

    private final void zzD(JSONObject r6, String r7, @Nullable Object r8) throws JSONException {
        zzbeg r0 = zzbep.zzt;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        r7 = String.valueOf(r7);
    L6:
        if ((r8 instanceof Bundle) == false) goto L11;
        Object r9 = zzi((Bundle) r8);
    L8:
        r6.put(r7, r9);
        return;
    L11:
        if ((r8 instanceof Map) == false) goto L14;
        r9 = zzj((Map) r8);
        goto L8
    L14:
        if ((r8 instanceof Collection) == false) goto L18;
        r7 = String.valueOf(r7);
        Collection r10 = (Collection) r8;
    L16:
        r9 = zzB(r10);
        goto L8
    L18:
        if ((r8 instanceof Object[]) == false) goto L20;
        r10 = Arrays.asList((Object[]) r8);
        goto L16
    L20:
        int r1 = 0;
        if ((r8 instanceof int[]) == false) goto L31;
        int[] r11 = (int[]) r8;
        if (r11 != null) goto L25;
        Integer[] r12 = new Integer[0];
    L29:
        r9 = zzh(r12);
        goto L8
    L25:
        int r2 = r11.length;
        Integer[] r3 = new Integer[r2];
    L26:
        if (r1 >= r2) goto L28;
        r3[r1] = Integer.valueOf(r11[r1]);
        r1 = r1 + 1;
        goto L26
    L28:
        r12 = r3;
        goto L29
    L31:
        if ((r8 instanceof double[]) == false) goto L41;
        double[] r13 = (double[]) r8;
        if (r13 != null) goto L35;
        Double[] r14 = new Double[0];
    L39:
        r9 = zzh(r14);
        goto L8
    L35:
        int r4 = r13.length;
        Double[] r5 = new Double[r4];
    L36:
        if (r1 >= r4) goto L38;
        r5[r1] = Double.valueOf(r13[r1]);
        r1 = r1 + 1;
        goto L36
    L38:
        r14 = r5;
        goto L39
    L41:
        if ((r8 instanceof long[]) == false) goto L51;
        long[] r15 = (long[]) r8;
        if (r15 != null) goto L45;
        Long[] r16 = new Long[0];
    L49:
        r9 = zzh(r16);
        goto L8
    L45:
        int r17 = r15.length;
        Long[] r18 = new Long[r17];
    L46:
        if (r1 >= r17) goto L48;
        r18[r1] = Long.valueOf(r15[r1]);
        r1 = r1 + 1;
        goto L46
    L48:
        r16 = r18;
        goto L49
    L51:
        if ((r8 instanceof boolean[]) == false) goto L60;
        boolean[] r19 = (boolean[]) r8;
        if (r19 != null) goto L55;
        Boolean[] r20 = new Boolean[0];
    L59:
        r9 = zzh(r20);
        goto L8
    L55:
        int r21 = r19.length;
        Boolean[] r22 = new Boolean[r21];
    L56:
        if (r1 >= r21) goto L58;
        r22[r1] = Boolean.valueOf(r19[r1]);
        r1 = r1 + 1;
        goto L56
    L58:
        r20 = r22;
        goto L59
    L60:
        r6.put(r7, r8);
    }

    private static final void zzE(ViewGroup r3, com.google.android.gms.ads.internal.client.zzq r4, @Nullable String r5, int r6, int r7) {
        if (r3.getChildCount() == 0) goto L5;
        return;
    L5:
        Context r0 = r3.getContext();
        TextView r1 = new TextView(r0);
        r1.setGravity(17);
        r1.setText(r5);
        r1.setTextColor(r6);
        r1.setBackgroundColor(r7);
        FrameLayout r8 = new FrameLayout(r0);
        r8.setBackgroundColor(r6);
        int r9 = zzy(r0, 3);
        r8.addView(r1, new FrameLayout.LayoutParams(r4.zzf - r9, r4.zzc - r9, 17));
        r3.addView(r8, r4.zzf, r4.zzc);
    }

    public static int zza(Context r1, int r2) {
        if (r1 != null) goto L5;
        return -1;
    L5:
        if (r1.getApplicationContext() == null) goto L7;
        r1 = r1.getApplicationContext();
    L7:
        Resources r3 = r1.getResources();
        if (r3 == null) goto L21;
        DisplayMetrics r0 = r3.getDisplayMetrics();
        if (r0 == null) goto L23;
        Configuration r4 = r3.getConfiguration();
        if (r4 == null) goto L24;
        int r5 = r4.orientation;
        if (r2 != 0) goto L16;
        r2 = r5;
    L16:
        if (r2 != r5) goto L20;
        int r6 = r0.heightPixels;
    L19:
        return Math.round(r6 / r0.density);
    L20:
        r6 = r0.widthPixels;
        goto L19
    L24:
        return -1;
    L23:
        return -1;
    L21:
        return -1;
    }

    @Nullable
    public static ActivityManager.MemoryInfo zzc(Context r1) {
        if (r1 == null) goto L10;
        ActivityManager r2 = (ActivityManager) r1.getSystemService("activity");
        if (r2 == null) goto L8;
        ActivityManager.MemoryInfo r0 = new ActivityManager.MemoryInfo();
        r2.getMemoryInfo(r0);
        return r0;
    L8:
        return null;
    L10:
        return null;
    }

    public static AdSize zzd(Context r0, int r1, int r2, int r3) {
        int r4 = zza(r0, r3);
        if (r4 == (-1)) goto L5;
        int r5 = Math.min(90, Math.round(r4 * 0.15f));
        if (r1 <= 655) goto L11;
        float r6 = r1 / 728.0f;
        float r7 = 90.0f;
    L9:
        int r8 = Math.round(r6 * r7);
    L21:
        return new AdSize(r1, Math.max(Math.min(r8, r5), 50));
    L11:
        if (r1 <= 632) goto L14;
        r8 = 81;
        goto L21
    L14:
        if (r1 <= 526) goto L17;
        r6 = r1 / 468.0f;
        r7 = 60.0f;
        goto L9
    L17:
        if (r1 <= 432) goto L19;
        r8 = 68;
        goto L21
    L19:
        r6 = r1 / 320.0f;
        r7 = 50.0f;
        goto L9
    L5:
        return AdSize.INVALID;
    }

    public static String zze() {
        UUID r0 = UUID.randomUUID();
        byte[] r1 = BigInteger.valueOf(r0.getLeastSignificantBits()).toByteArray();
        byte[] r2 = BigInteger.valueOf(r0.getMostSignificantBits()).toByteArray();
        String r3 = new BigInteger(1, r1).toString();
        int r5 = 0;
    L4:
        if (r5 >= 2) goto L7;
        MessageDigest r6 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L8
        r6.update(r1);     // Catch: NoSuchAlgorithmException -> L8
        r6.update(r2);     // Catch: NoSuchAlgorithmException -> L8
        byte[] r8 = new byte[8];     // Catch: NoSuchAlgorithmException -> L8
        System.arraycopy(r6.digest(), 0, r8, 0, 8);     // Catch: NoSuchAlgorithmException -> L8
        r3 = new BigInteger(1, r8).toString();     // Catch: NoSuchAlgorithmException -> L8
    L6:
        r5 = r5 + 1;
        goto L4
    L7:
        return r3;
    }

    @Nullable
    public static String zzf(String r1) {
        return zzA(r1, "MD5");
    }

    @Nullable
    public static String zzg(String r1) {
        return zzA(r1, "SHA-256");
    }

    @VisibleForTesting
    public static boolean zzp(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return false;
    L7:
        return r1.startsWith((String) zzbgt.zzd.zze());
    }

    public static final int zzq(DisplayMetrics r1, int r2) {
        return (int) TypedValue.applyDimension(1, r2, r1);
    }

    @Nullable
    @VisibleForTesting
    public static final String zzr(StackTraceElement[] r5, String r6) {
        int r0 = 0;
    L3:
        int r1 = r0 + 1;
        if (r1 >= r5.length) goto L21;
        StackTraceElement r2 = r5[r0];
        String r3 = r2.getClassName();
        if ("loadAd".equalsIgnoreCase(r2.getMethodName()) == false) goto L20;
        if (zzb.equalsIgnoreCase(r3) == true) goto L19;
        if (zzc.equalsIgnoreCase(r3) == true) goto L19;
        if (zzd.equalsIgnoreCase(r3) == true) goto L19;
        if (zze.equalsIgnoreCase(r3) == true) goto L19;
        if (zzf.equalsIgnoreCase(r3) == true) goto L19;
        if (zzg.equalsIgnoreCase(r3) == false) goto L20;
    L19:
        String r7 = r5[r1].getClassName();
    L22:
        if (r6 == null) goto L35;
        StringTokenizer r4 = new StringTokenizer(r6, ".");
        StringBuilder r8 = new StringBuilder();
        if (r4.hasMoreElements() == false) goto L31;
        r8.append(r4.nextToken());
        int r9 = 2;
    L26:
        if (r9 <= 0) goto L30;
        if (r4.hasMoreElements() == false) goto L30;
        r8.append(".");
        r8.append(r4.nextToken());
        r9 = r9 - 1;
    L30:
        r6 = r8.toString();
    L31:
        if (r7 == null) goto L35;
        if (r7.contains(r6) == true) goto L35;
        return r7;
    L35:
        return null;
    L20:
        r0 = r1;
        goto L3
    L21:
        r7 = null;
        goto L22
    }

    public static final boolean zzs() {
        zzbeg r0 = zzbep.zzlt;
        boolean r1 = ((Boolean) zzba.zzc().zza(r0)).booleanValue();
        if (Build.VERSION.SDK_INT < 31) goto L15;
        String r2 = Build.FINGERPRINT;
        if (r2.contains("generic") == false) goto L7;
    L13:
        return true;
    L7:
        if (r2.contains("emulator") == true) goto L13;
        if (r1 == true) goto L10;
        return false;
    L10:
        if (Build.HARDWARE.contains("ranchu") == false) goto L18;
        return true;
    L18:
        return false;
    L15:
        return Build.DEVICE.startsWith("generic");
    }

    public static final boolean zzt(Context r1, int r2) {
        if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(r1, r2) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean zzu(Context r2) {
        int r3 = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(r2, 12451000);
        if (r3 != 0) goto L5;
        return true;
    L5:
        if (r3 == 2) goto L11;
        return false;
    L11:
        return true;
    }

    public static final boolean zzv() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        return true;
    L6:
        return false;
    }

    public static final int zzw(DisplayMetrics r0, int r1) {
        return Math.round(r1 / r0.density);
    }

    public static final void zzx(Context r1, @Nullable String r2, String r3, Bundle r4, boolean r5, zze r6) {
        Context r7 = r1.getApplicationContext();
        if (r7 != null) goto L5;
        r7 = r1;
    L5:
        r4.putString("os", Build.VERSION.RELEASE);
        r4.putString("api", String.valueOf(Build.VERSION.SDK_INT));
        r4.putString(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r7.getPackageName());
        if (r2 != null) goto L8;
        r2 = GoogleApiAvailabilityLight.getInstance().getApkVersion(r1) + ".241806000";
    L8:
        r4.putString("js", r2);
        Uri.Builder r8 = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("id", "gmob-apps");
        Iterator<String> r9 = r4.keySet().iterator();
    L10:
        if (r9.hasNext() == false) goto L12;
        String r10 = r9.next();
        r8.appendQueryParameter(r10, r4.getString(r10));
        goto L10
    L12:
        r6.zza(r8.toString());
    }

    public static final int zzy(Context r0, int r1) {
        return zzq(r0.getResources().getDisplayMetrics(), r1);
    }

    @Nullable
    public static final String zzz(Context r1) {
        ContentResolver r2 = r1.getContentResolver();
        if (r2 != null) goto L5;
        String r3 = null;
    L6:
        if (r3 != null) goto L8;
    L9:
        r3 = "emulator";
    L11:
        return zzA(r3, "MD5");
    L8:
        if (zzs() == false) goto L11;
    L5:
        r3 = Settings.Secure.getString(r2, "android_id");
        goto L6
    }

    public final int zzb(Context r3, int r4) {
        if (this.zzh >= 0.0f) goto L19;
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L6:
        if (this.zzh >= 0.0f) goto L13;
        WindowManager r5 = (WindowManager) r3.getSystemService("window");     // Catch: Throwable -> L15
        if (r5 != null) goto L12;
        monitor-exit(this);     // Catch: Throwable -> L15
        return 0;
    L12:
        Display r6 = r5.getDefaultDisplay();     // Catch: Throwable -> L15
        DisplayMetrics r0 = new DisplayMetrics();     // Catch: Throwable -> L15
        r6.getMetrics(r0);     // Catch: Throwable -> L15
        this.zzh = r0.density;     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
    L19:
        return Math.round(r4 / this.zzh);
    }

    @VisibleForTesting
    final JSONArray zzh(Object[] r5) throws JSONException {
        JSONArray r0 = new JSONArray();
        int r1 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        zzC(r0, r5[r2]);
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    public final JSONObject zzi(Bundle r5) throws JSONException {
        JSONObject r0 = new JSONObject();
        Iterator<String> r1 = r5.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        zzD(r0, r2, r5.get(r2));
        goto L4
    L6:
        return r0;
    }

    public final JSONObject zzj(Map r5) throws JSONException {
        JSONObject r0 = new JSONObject();     // Catch: ClassCastException -> L8
        Iterator r1 = r5.keySet().iterator();     // Catch: ClassCastException -> L8
    L4:
        if (r1.hasNext() == false) goto L7;
        String r2 = (String) r1.next();     // Catch: ClassCastException -> L8
        zzD(r0, r2, r5.get(r2));     // Catch: ClassCastException -> L8
        goto L4
    L7:
        return r0;
    L8:
        e = move-exception;
        throw new JSONException("Could not convert map to JSON: ".concat(String.valueOf(e.getMessage())));
    }

    public final JSONObject zzk(@Nullable Bundle r2, JSONObject r3) {
        if (r2 == null) goto L11;
        return zzi(r2);
    L6:
        e = move-exception;
        zzm.zzh("Error converting Bundle to JSON", e);
        return null;
    L11:
        return null;
    }

    public final void zzl(JSONObject r5, JSONObject r6) throws JSONException {
        Iterator<String> r0 = r6.keys();
    L4:
        if (r0.hasNext() == false) goto L13;
        String r1 = r0.next();
        Object r2 = r6.get(r1);
        Object r3 = r5.get(r1);     // Catch: JSONException -> L12
        if (JSONObject.class.isInstance(r3) == false) goto L4;
        if (JSONObject.class.isInstance(r2) == false) goto L4;
        zzl((JSONObject) r3, (JSONObject) r2);
    L12:
        r5.put(r1, r2);
        goto L4
    }

    public final void zzm(ViewGroup r2, com.google.android.gms.ads.internal.client.zzq r3, @Nullable String r4, @Nullable String r5) {
        if (r5 == null) goto L4;
        zzm.zzj(r5);
    L4:
        zzE(r2, r3, r4, -65536, -16777216);
    }

    public final void zzn(ViewGroup r3, com.google.android.gms.ads.internal.client.zzq r4, @Nullable String r5) {
        zzE(r3, r4, "Ads by Google", -16777216, -1);
    }

    public final void zzo(Context r7, @Nullable String r8, String r9, Bundle r10, boolean r11) {
        zzx(r7, r8, "gmob-apps", r10, true, new zzc(this));
    }
}
