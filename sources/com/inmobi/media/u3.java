package com.inmobi.media;

import android.annotation.SuppressLint;
import android.app.NotificationManager;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public final class u3 {

    @NotNull
    public static final u3 a = null;
    public static final /* synthetic */ kotlin.reflect.l<Object>[] b = null;
    public static long c;

    @Nullable
    public static String d;

    @NotNull
    public static final g1 e = null;

    @NotNull
    public static final g1 f = null;

    @NotNull
    public static final String g = null;

    @NotNull
    public static final Pair<String, String> h = null;

    @NotNull
    public static final String i = null;

    @NotNull
    public static final String j = null;

    public static final class a {
        public final long a;
        public final long b;
        public final long c;

        public a(long r1, long r3, long r5) {
            this.a = r1;
            this.b = r3;
            this.c = r5;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof a) == true) goto L8;
            return false;
        L8:
            a r9 = (a) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (this.c == r9.c) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
        }

        @NotNull
        public String toString() {
            return "DeviceMemoryInfo(maxHeapSize=" + this.a + ", freeHeapSize=" + this.b + ", currentHeapSize=" + this.c + ')';
        }
    }

    public static final class b extends Lambda implements Function0<Integer> {
        public static final b a = null;

        static {
            a = new b();
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Integer invoke() {
            Context r0 = vc.d();
            AudioManager r1 = null;
            if (r0 != null) goto L5;
            Object r2 = null;
        L7:
            if ((r2 instanceof AudioManager) == false) goto L9;
            r1 = (AudioManager) r2;
        L9:
            if (r1 != null) goto L11;
            int r3 = 0;
        L13:
            return Integer.valueOf(r3);
        L11:
            r3 = r1.getStreamVolume(3);
            goto L13
        L5:
            r2 = r0.getSystemService("audio");
            goto L7
        }
    }

    public static final class c extends Lambda implements Function0<Integer> {
        public static final c a = null;

        static {
            a = new c();
        }

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Integer invoke() {
            Context r0 = vc.d();
            AudioManager r1 = null;
            if (r0 != null) goto L5;
            Object r2 = null;
        L7:
            if ((r2 instanceof AudioManager) == false) goto L9;
            r1 = (AudioManager) r2;
        L9:
            if (r1 != null) goto L11;
            int r3 = 15;
        L13:
            return Integer.valueOf(r3);
        L11:
            r3 = r1.getStreamMaxVolume(3);
            goto L13
        L5:
            r2 = r0.getSystemService("audio");
            goto L7
        }
    }

    static {
        b = new kotlin.reflect.l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(u3.class, "maxDeviceVolume", "getMaxDeviceVolume()I", 0)), kotlin.jvm.internal.z.i(new PropertyReference1Impl(u3.class, "curDeviceVolume", "getCurDeviceVolume()I", 0))};
        a = new u3();
        c = -1;
        e = new g1(15, c.a, false, false, 12);
        f = new g1(0, b.a, true, false, 8);
        String r0 = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(r0, "RELEASE");
        g = r0;
        h = new Pair("d-api-lev", Intrinsics.o("", Integer.valueOf(Build.VERSION.SDK_INT)));
        String r1 = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(r1, "MANUFACTURER");
        i = r1;
        String r2 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r2, "MODEL");
        j = r2;
    }

    public u3() {
    }

    @JvmStatic
    @ChecksSdkIntAtLeast
    public static final boolean A() {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        return true;
    L5:
        return false;
    }

    public static final void H() {
        StatFs r0 = new StatFs(Environment.getDataDirectory().getAbsolutePath());     // Catch: Exception -> L8
        StatFs r1 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());     // Catch: Exception -> L8
        long r2 = r0.getAvailableBytes();     // Catch: Exception -> L8
        long r3 = r1.getAvailableBytes() + r2;     // Catch: Exception -> L8
        if (Environment.getExternalStorageState().equals("mounted") == false) goto L6;
        r2 = r3;
    L6:
        c = r2.a(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        g2 r4 = new g2(e);
        w5.a.a(r4);
    }

    public static final void J() {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = r0.getSystemService("storagestats");
        if (r1 == null) goto L31;
        StorageStatsManager r2 = (StorageStatsManager) r1;
        Object r3 = r0.getSystemService("storage");
        if (r3 == null) goto L29;
        List r4 = ok.a((StorageManager) r3);
        Intrinsics.checkNotNullExpressionValue(r4, "storageManager.storageVolumes");
        long r5 = 0;
        Iterator r6 = r4.iterator();
    L11:
        if (r6.hasNext() == false) goto L26;
        StorageVolume r7 = (StorageVolume) r6.next();
        String r8 = pk.a(r7);
        if (r8 == null) goto L14;
        if (r8.length() != 34) goto L11;
        UUID r9 = UUID.fromString(r8);
        String r10 = "fromString(\n            …Str\n                    )";
    L15:
        Intrinsics.checkNotNullExpressionValue(r9, r10);
        if (qk.a(r7).equals("mounted") == false) goto L11;
        r5 = r5 + sk.a(r2, r9);
    L24:
        e = move-exception;
        g2 r11 = new g2(e);
        w5.a.a(r11);
        goto L11
    L14:
        r9 = StorageManager.UUID_DEFAULT;
        r10 = "UUID_DEFAULT";
        goto L15
    L26:
        c = r2.a(r5);
        return;
    L29:
        throw new NullPointerException("null cannot be cast to non-null type android.os.storage.StorageManager");
    L31:
        throw new NullPointerException("null cannot be cast to non-null type android.app.usage.StorageStatsManager");
    }

    public static final void L() {
        StatFs r0 = new StatFs(Environment.getDataDirectory().getAbsolutePath());     // Catch: Exception -> L8
        StatFs r1 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());     // Catch: Exception -> L8
        float r2 = r0.getBlockCountLong() * r0.getBlockSizeLong();     // Catch: Exception -> L8
        float r3 = (r1.getBlockCountLong() * r1.getBlockSizeLong()) + r2;     // Catch: Exception -> L8
        if (Environment.getExternalStorageState().equals("mounted") == false) goto L6;
        r2 = r3;
    L6:
        d = Intrinsics.o("", Float.valueOf(r2 / 1048576));     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        w5.a.a(new g2(e));
    }

    public static final void N() {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = r0.getSystemService("storagestats");
        if (r1 == null) goto L31;
        StorageStatsManager r2 = (StorageStatsManager) r1;
        Object r3 = r0.getSystemService("storage");
        if (r3 == null) goto L29;
        List r4 = ok.a((StorageManager) r3);
        Intrinsics.checkNotNullExpressionValue(r4, "storageManager.storageVolumes");
        long r5 = 0;
        Iterator r6 = r4.iterator();
    L11:
        if (r6.hasNext() == false) goto L26;
        StorageVolume r7 = (StorageVolume) r6.next();
        String r8 = pk.a(r7);
        if (r8 == null) goto L14;
        if (r8.length() != 34) goto L11;
        UUID r9 = UUID.fromString(r8);
        String r10 = "{\n                    UU…uidStr)\n                }";
    L15:
        Intrinsics.checkNotNullExpressionValue(r9, r10);
        if (qk.a(r7).equals("mounted") == false) goto L11;
        r5 = r5 + rk.a(r2, r9);
    L24:
        e = move-exception;
        g2 r11 = new g2(e);
        w5.a.a(r11);
        goto L11
    L14:
        r9 = StorageManager.UUID_DEFAULT;
        r10 = "{\n                    St…DEFAULT\n                }";
        goto L15
    L26:
        d = Intrinsics.o("", Long.valueOf(r2.a(r5)));
        return;
    L29:
        throw new NullPointerException("null cannot be cast to non-null type android.os.storage.StorageManager");
    L31:
        throw new NullPointerException("null cannot be cast to non-null type android.app.usage.StorageStatsManager");
    }

    @NotNull
    public static final String q() {
        int r0 = a.p();
        if (r0 != 0) goto L6;
        return "carrier";
    L6:
        if (r0 != 1) goto L8;
        return "wifi";
    L8:
        return "NIL";
    }

    @JvmStatic
    public static /* synthetic */ void r() {
    }

    @JvmStatic
    @ChecksSdkIntAtLeast
    public static final boolean y() {
        return true;
    }

    @JvmStatic
    @ChecksSdkIntAtLeast
    public static final boolean z() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return true;
    L5:
        return false;
    }

    @ChecksSdkIntAtLeast
    public final boolean B() {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        return true;
    L5:
        return false;
    }

    @ChecksSdkIntAtLeast
    public final boolean C() {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        return true;
    L5:
        return false;
    }

    @ChecksSdkIntAtLeast
    public final boolean D() {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        return true;
    L5:
        return false;
    }

    @ChecksSdkIntAtLeast
    public final boolean E() {
        if (Build.VERSION.SDK_INT < 31) goto L5;
        return true;
    L5:
        return false;
    }

    @ChecksSdkIntAtLeast
    public final boolean F() {
        if (Build.VERSION.SDK_INT < 33) goto L5;
        return true;
    L5:
        return false;
    }

    public final void G() {
        vc.a(new xk());
    }

    @RequiresApi
    public final void I() {
        vc.a(new yk());
    }

    public final void K() {
        vc.a(new wk());
    }

    @RequiresApi
    public final void M() {
        vc.a(new vk());
    }

    public final int a(@Nullable Context r3, boolean r4) {
        if (r3 == null) goto L12;
        if (r4 == true) goto L12;
        int r5 = ((Number) f.getValue(this, b[1])).intValue();
        int r6 = m();
        if (r6 > 0) goto L11;
        Intrinsics.checkNotNullExpressionValue(u3.class.getSimpleName(), "DeviceInfo::class.java.simpleName");
        return 0;
    L11:
        return (r5 * 100) / r6;
    L12:
        return 0;
    }

    @NotNull
    public final a a() {
        Runtime r0 = Runtime.getRuntime();
        long r2 = r0.maxMemory();
        long r4 = r0.freeMemory();
        return new a(r2, r4, r2 - r4);
    }

    @NotNull
    public final String a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Object r3 = r2.getSystemService("phone");
        if ((r3 instanceof TelephonyManager) == false) goto L5;
        TelephonyManager r4 = (TelephonyManager) r3;
    L6:
        if (r4 == null) goto L10;
        String r5 = r4.getNetworkOperatorName();
        if (r5 == null) goto L10;
        return r5;
    L10:
        return "";
    L5:
        r4 = null;
        goto L6
    }

    @NotNull
    public final Map<String, String> a(boolean r5) {
        HashMap r0 = new HashMap();
        r0.put("os-v", g);     // Catch: Exception -> L5
        String r2 = Build.BRAND;     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "BRAND");     // Catch: Exception -> L5
        r0.put("d-brand-name", r2);     // Catch: Exception -> L5
        r0.put("d-manufacturer-name", i);     // Catch: Exception -> L5
        r0.put("d-model-name", j);     // Catch: Exception -> L5
        r0.put("d-nettype-raw", o());     // Catch: Exception -> L5
        String r3 = Locale.getDefault().toString();     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "getDefault().toString()");     // Catch: Exception -> L5
        r0.put("d-localization", r3);     // Catch: Exception -> L5
        String r4 = Locale.getDefault().getLanguage();     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "getDefault().language");     // Catch: Exception -> L5
        r0.put("d-language", r4);     // Catch: Exception -> L5
        r0.put("d-media-volume", String.valueOf(a(vc.d(), r5)));     // Catch: Exception -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(u3.class.getSimpleName(), "DeviceInfo::class.java.simpleName");
        Intrinsics.o("SDK encountered unexpected error in getting device info; ", e.getMessage());
        goto L7
    }

    @Nullable
    public final Pair<String, String> b() {
        Context r0 = vc.d();
        if (r0 != null) goto L6;
        return null;
    L6:
        boolean r2 = false;
        if (Settings.Global.getInt(r0.getContentResolver(), "airplane_mode_on", 0) == 0) goto L10;
        r2 = true;
    L10:
        if (r2 == false) goto L12;
        Pair<String, String> r1 = new Pair("d-airplane-m", "1");
    L13:
        return r1;
    L12:
        r1 = new Pair("d-airplane-m", "0");
        goto L13
    }

    @NotNull
    public final Pair<String, String> c() {
        return h;
    }

    @Nullable
    public final Pair<String, String> d() {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        I();
    L6:
        long r0 = c;
        if (r0 != (-1)) goto L9;
        return null;
    L9:
        return new Pair("d-av-disk", String.valueOf(r0));
    L5:
        G();
        goto L6
    }

    public final long e() {
        return c;
    }

    @Nullable
    public final Pair<String, String> f() {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return null;
    L5:
        Intent r1 = r0.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int r2 = -1;
        if (r1 == null) goto L10;
        r2 = r1.getIntExtra("status", -1);
    L10:
        if (r2 != 2) goto L12;
        String r3 = "1";
    L14:
        return new Pair("d-bat-chrg", r3);
    L12:
        r3 = "0";
        goto L14
    }

    @Nullable
    public final Pair<String, String> g() {
        Context r0 = vc.d();
        Integer r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        Intent r2 = r0.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r2 == null) goto L10;
        r1 = Integer.valueOf((int) ((r2.getIntExtra("level", -1) * 100) / r2.getIntExtra("scale", -1)));
    L10:
        return new Pair("d-bat-lev", Intrinsics.o("", r1));
    }

    @Nullable
    public final Pair<String, String> h() {
        Context r0 = vc.d();
        if (r0 != null) goto L6;
        return null;
    L6:
        Object r1 = r0.getSystemService("power");
        if (r1 == null) goto L14;
        if (((PowerManager) r1).isPowerSaveMode() == false) goto L12;
        return new Pair("d-bat-sav", "1");
    L12:
        return new Pair("d-bat-sav", "0");
    L14:
        throw new NullPointerException("null cannot be cast to non-null type android.os.PowerManager");
    }

    @Nullable
    public final Pair<String, String> i() {
        int r0 = Resources.getSystem().getConfiguration().uiMode & 48;
        if (r0 != 16) goto L5;
        String r1 = "0";
    L11:
        return new Pair("d-drk-m", r1);
    L5:
        if (r0 == 32) goto L8;
        return null;
    L8:
        r1 = "1";
        goto L11
    }

    @Nullable
    public final Pair<String, String> j() {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return null;
    L5:
        Object r1 = r0.getSystemService(RemoteMessageConst.NOTIFICATION);
        if (r1 == null) goto L21;
        NotificationManager r2 = (NotificationManager) r1;
        if (Build.VERSION.SDK_INT < 23) goto L25;
        int r3 = uk.a(r2);     // Catch: Exception -> L22
        if (r3 != 2) goto L12;
    L16:
        String r4 = "1";
    L17:
        return new Pair("d-dnd", r4);
    L12:
        if (r3 == 3) goto L16;
        if (r3 == 4) goto L16;
        r4 = "0";
    L26:
        return null;
    L25:
        return null;
    L21:
        throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
    }

    @Nullable
    public final Pair<String, String> k() {
        ArrayList r0 = new ArrayList();
        Context r1 = vc.d();
        if (r1 != null) goto L6;
        return null;
    L6:
        Object r2 = r1.getSystemService("input_method");
        if (r2 == null) goto L33;
        InputMethodManager r3 = (InputMethodManager) r2;
        List<InputMethodInfo> r4 = r3.getEnabledInputMethodList();
        Intrinsics.checkNotNullExpressionValue(r4, "imm.enabledInputMethodList");
        Iterator<InputMethodInfo> r5 = r4.iterator();
    L10:
        if (r5.hasNext() == false) goto L30;
        List<InputMethodSubtype> r6 = r3.getEnabledInputMethodSubtypeList(r5.next(), true);
        Intrinsics.checkNotNullExpressionValue(r6, "imm.getEnabledInputMethodSubtypeList(method, true)");
        Iterator<InputMethodSubtype> r7 = r6.iterator();
    L13:
        if (r7.hasNext() == false) goto L10;
        InputMethodSubtype r8 = r7.next();
        if (Intrinsics.c(r8.getMode(), "keyboard") == false) goto L13;
        boolean r9 = false;
        if (Build.VERSION.SDK_INT < 24) goto L24;
        String r10 = tk.a(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "submethod.languageTag");
        if (r10.length() <= 0) goto L21;
        boolean r11 = true;
    L22:
        if (r11 == false) goto L24;
        String r12 = Locale.forLanguageTag(tk.a(r8)).getLanguage();
    L25:
        Intrinsics.checkNotNullExpressionValue(r12, "language");
        if (r12.length() <= 0) goto L28;
        r9 = true;
    L28:
        if (r9 == false) goto L13;
        r0.add(r12);
        goto L13
    L21:
        r11 = false;
    L24:
        r12 = new Locale(r8.getLocale()).getLanguage();
        goto L25
    L30:
        String r13 = new JSONArray(r0).toString();
        Intrinsics.checkNotNullExpressionValue(r13, "JSONArray(list).toString()");
        return new Pair("d-key-lang", r13);
    L33:
        throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
    }

    @NotNull
    public final String l() {
        return i;
    }

    public final int m() {
        return ((Number) e.getValue(this, b[0])).intValue();
    }

    @NotNull
    public final String n() {
        return j;
    }

    @SuppressLint({"MissingPermission", "NewApi"})
    public final String o() {
        Context r0 = vc.d();
        if (r0 != null) goto L6;
        return "";
    L6:
        if (cb.a(r0, "android.permission.ACCESS_NETWORK_STATE") == false) goto L47;
        Object r1 = r0.getSystemService("connectivity");
        if ((r1 instanceof ConnectivityManager) == false) goto L10;
        ConnectivityManager r2 = (ConnectivityManager) r1;
    L11:
        if (r2 == null) goto L48;
        NetworkInfo r3 = r2.getActiveNetworkInfo();
        if (r3 != null) goto L15;
        return "";
    L15:
        if (Build.VERSION.SDK_INT >= 28) goto L23;
        int r4 = r3.getType();
        int r5 = r3.getSubtype();
        if (r4 == 0) goto L21;
        if (r4 == 1) goto L50;
        String r6 = String.valueOf(r4);
    L51:
        return r6;
    L50:
        return "1";
    L21:
        StringBuilder r7 = new StringBuilder();
        r7.append(r4);
        r7.append('|');
        r7.append(r5);
        r6 = r7.toString();
        goto L51
    L23:
        NetworkCapabilities r8 = r2.getNetworkCapabilities(androidx.work.impl.constraints.trackers.e.a(r2));
        if (r8 != null) goto L26;
        return "";
    L26:
        if (r8.hasTransport(0) == false) goto L29;
        r6 = Intrinsics.o("0|", Integer.valueOf(r3.getSubtype()));
        goto L51
    L29:
        if (r8.hasTransport(1) == true) goto L50;
        if (r8.hasTransport(2) == false) goto L35;
        r6 = "7";
        goto L51
    L35:
        if (r8.hasTransport(3) == false) goto L38;
        r6 = "9";
        goto L51
    L38:
        if (r8.hasTransport(4) == false) goto L41;
        r6 = "17";
        goto L51
    L41:
        if (r8.hasTransport(5) == false) goto L44;
        r6 = "10";
        goto L51
    L44:
        if (r8.hasTransport(6) == false) goto L46;
        r6 = "11";
        goto L51
    L46:
        r6 = "8";
        goto L51
    L48:
        return "";
    L10:
        r2 = null;
        goto L11
    L47:
        return "";
    }

    public final int p() {
        String r0 = o();
        if (kotlin.text.h.P(r0, "0", false, 2, null) == false) goto L6;
        return 0;
    L6:
        if (kotlin.text.h.P(r0, "1", false, 2, null) == false) goto L9;
        return 1;
    L9:
        return 2;
    }

    @NotNull
    public final String s() {
        return g;
    }

    @Nullable
    public final Pair<String, String> t() {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        M();
    L6:
        String r0 = d;
        if (r0 != null) goto L11;
        return null;
    L11:
        return new Pair("d-tot-disk", r0);
    L5:
        K();
        goto L6
    }

    @Nullable
    public final Pair<String, String> u() {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return null;
    L5:
        Intent r1 = r0.registerReceiver(null, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        boolean r2 = true;
        if (r1 != null) goto L9;
    L11:
        r2 = false;
    L13:
        if (r2 == false) goto L16;
        return new Pair("d-w-h", "1");
    L16:
        return new Pair("d-w-h", "0");
    L9:
        if (r1.getIntExtra("state", 0) != 1) goto L11;
        goto L11
    }

    @WorkerThread
    public final void v() {
        d();
        t();
        m();
    }

    @ChecksSdkIntAtLeast
    public final boolean w() {
        return true;
    }

    @ChecksSdkIntAtLeast
    public final boolean x() {
        return true;
    }
}
