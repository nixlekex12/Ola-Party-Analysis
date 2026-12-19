package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.android.billingclient.api.i1;
import com.bytedance.JProtect;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceUtils {
    private static final AtomicBoolean IP = null;
    private static volatile boolean Jd = false;
    private static int Ju = 0;
    private static int Mxy = 0;
    private static volatile boolean NB = false;
    private static int Wyp = 0;
    private static volatile long icD = 0;
    private static int kj = 0;
    public static String pvs = "";
    private static int qh;
    private static volatile boolean sUS;
    private static int so;
    private static volatile boolean vG;
    private static long yiw;

    public static class AudioInfoReceiver extends BroadcastReceiver {
        static final CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.Mxy.yiw> pvs = null;

        static {
            pvs = new CopyOnWriteArrayList();
        }

        public AudioInfoReceiver() {
        }

        private static void icD(Context r2) {
            if (DeviceUtils.kj() == true) goto L11;
            if (r2 == null) goto L12;
            IntentFilter r0 = new IntentFilter();     // Catch: Throwable -> L8
            r0.addAction("android.media.VOLUME_CHANGED_ACTION");     // Catch: Throwable -> L8
            r0.addAction("android.intent.action.HEADSET_PLUG");     // Catch: Throwable -> L8
            r2.registerReceiver(new AudioInfoReceiver(), r0);     // Catch: Throwable -> L8
            DeviceUtils.icD(true);     // Catch: Throwable -> L8
            return;
        L13:
            return;
        L12:
            return;
        }

        public static void icD(com.bytedance.sdk.openadsdk.Mxy.yiw r1) {
            if (r1 != null) goto L4;
            return;
        L4:
            pvs.remove(r1);
        }

        static /* synthetic */ void pvs(Context r0) {
            icD(r0);
        }

        public static void pvs(com.bytedance.sdk.openadsdk.Mxy.yiw r2) {
            if (r2 == null) goto L8;
            CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.Mxy.yiw> r0 = pvs;
            if (r0.contains(r2) == true) goto L9;
            r0.add(r2);
            return;
        L9:
            return;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            if (r4 != null) goto L21;
            return;
        L21:
            if ("android.media.VOLUME_CHANGED_ACTION".equals(r4.getAction()) == false) goto L17;
            if (r4.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) != 3) goto L23;
            DeviceUtils.icD(r4.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0));     // Catch: Exception -> L20
            Iterator<com.bytedance.sdk.openadsdk.Mxy.yiw> r5 = pvs.iterator();     // Catch: Exception -> L20
        L10:
            if (r5.hasNext() == false) goto L13;
            r5.next().pvs(DeviceUtils.Ju());     // Catch: Exception -> L20
            goto L10
        L13:
            if (DeviceUtils.IP() == 0) goto L24;
            DeviceUtils.vG((int) ((((double) DeviceUtils.Ju()) / ((double) DeviceUtils.IP())) * 100.0d));     // Catch: Exception -> L20
            return;
        L24:
            return;
        L23:
            return;
        L17:
            if ("android.intent.action.HEADSET_PLUG".equals(r4.getAction()) == false) goto L25;
            DeviceUtils.Jd(r4.getIntExtra("state", 0));     // Catch: Exception -> L20
            return;
        L25:
            return;
        }
    }

    static class icD extends BroadcastReceiver {
        icD() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            if ("android.intent.action.SCREEN_ON".equals(r3.getAction()) == false) goto L8;
            boolean r4 = true;
        L5:
            DeviceUtils.pvs(r4);
            return;
        L8:
            if ("android.intent.action.SCREEN_OFF".equals(r3.getAction()) == false) goto L11;
            r4 = false;
            goto L5
        L11:
            if ("android.intent.action.USER_PRESENT".equals(r3.getAction()) == false) goto L14;
            DeviceUtils.pvs(System.currentTimeMillis());
            return;
        }
    }

    private static class pvs extends BroadcastReceiver {
        private pvs() {
        }

        private static void icD(Context r3) {
            int r0 = Build.VERSION.SDK_INT;
            if (r3 == null) goto L10;
            IntentFilter r1 = new IntentFilter();
            r1.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            r1.addAction("huawei.intent.action.POWER_MODE_CHANGED_ACTION");
            if (r0 < 33) goto L8;
            i1.a(r3, new pvs(), r1, 2);
            return;
        L8:
            r3.registerReceiver(new pvs(), r1);
            return;
        }

        static /* synthetic */ void pvs(Context r0) {
            icD(r0);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            if (r4 == null) goto L16;
            if (r3 != null) goto L6;
            return;
        L6:
            if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(r4.getAction()) == false) goto L10;
            DeviceUtils.Ju(r3);
            return;
        L10:
            if ("huawei.intent.action.POWER_MODE_CHANGED_ACTION".equals(r4.getAction()) == false) goto L17;
            int r0 = 0;
            if (r4.getIntExtra("state", 0) != 1) goto L14;
            r0 = 1;
        L14:
            DeviceUtils.pvs(r0);
            return;
        L17:
            return;
        }
    }

    public static class vG implements Runnable {
        public vG() {
        }

        @Override // java.lang.Runnable
        public void run() {
            final AdvertisingIdClient.Info r1 = AdvertisingIdClient.getAdvertisingIdInfo(com.bytedance.sdk.openadsdk.core.mnm.pvs());     // Catch: Throwable -> L14 IOException -> L17
            if (r1 != null) goto L6;
            int r3 = -1;
        L11:
            if (r3 == (-1)) goto L22;
            com.bytedance.sdk.openadsdk.core.vG.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()).pvs("limit_ad_track", r3);     // Catch: Throwable -> L14 IOException -> L17
            return;
        L22:
            return;
        L6:
            if (r1.isLimitAdTrackingEnabled() == false) goto L8;
            r3 = 1;
        L9:
            DeviceUtils.pvs(r1);     // Catch: Throwable -> L14 IOException -> L17
            com.bytedance.sdk.openadsdk.core.settings.mnm.pvs(new AnonymousClass1(this, r1));     // Catch: Throwable -> L14 IOException -> L17
            goto L11
        L8:
            r3 = 0;
        L17:
            e = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("TTAD.DeviceUtils", "getLmtTask error : signaling connection to Google Play Services failed.", e);
            return;
        L14:
            th = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("TTAD.DeviceUtils", th.getMessage());
        }
    }

    static {
        icD = System.currentTimeMillis();
        vG = false;
        Jd = false;
        NB = false;
        sUS = true;
        yiw = 0;
        IP = new AtomicBoolean(false);
    }

    static /* synthetic */ int IP() {
        return Mxy;
    }

    private static int IP(Context r2) {
        int r3 = r2.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        if (r3 != 32) goto L9;
        return 1;
    L9:
        if (r3 != 16) goto L12;
        return 0;
    L12:
        return -1;
    }

    static /* synthetic */ int Jd(int r0) {
        kj = r0;
        return r0;
    }

    public static int Jd(Context r1) {
        if (vG(r1) == false) goto L7;
        return 3;
    L7:
        if (icD(r1) == false) goto L10;
        return 2;
    L10:
        return 1;
    }

    public static String Jd() {
        String r0 = Locale.getDefault().toLanguageTag();
        if (TextUtils.isEmpty(r0) == true) goto L5;
        return r0;
    L5:
        return "";
    }

    static /* synthetic */ int Ju() {
        return Wyp;
    }

    static /* synthetic */ void Ju(Context r0) {
        zM(r0);
    }

    public static int Mxy() {
        return Mxy;
    }

    public static String Mxy(Context r2) {
        if (TextUtils.isEmpty(pvs) == false) goto L6;
        pvs = com.bytedance.sdk.openadsdk.core.vG.pvs(r2).icD("framework_name", "");
    L6:
        return pvs;
    }

    public static float NB() {
        int r0 = -1;
        Context r1 = com.bytedance.sdk.openadsdk.core.mnm.pvs();     // Catch: Throwable -> L7
        if (r1 == null) goto L9;
        r0 = Settings.System.getInt(r1.getContentResolver(), "screen_brightness", -1);     // Catch: Throwable -> L7
    L9:
        if (r0 >= 0) goto L13;
        return -1.0f;
    L13:
        return Math.round((r0 / 255.0f) * 10.0f) / 10.0f;
    L7:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.DeviceUtils", th.getMessage());
        goto L9
    }

    public static JSONObject NB(Context r1) {
        return pvs(r1, false);
    }

    private static void OT(Context r3) {
        final Context r0 = r3.getApplicationContext();
        if (r0 != null) goto L5;
        return;
    L5:
        final Handler r2 = null;
        ContentObserver r1 = new AnonymousClass2(r2, r0);
        r3.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/POWER_SAVE_MODE_OPEN"), false, r1);
    }

    @JProtect
    public static void Wyp() {
        new vG().run();
        Context r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        if (r0 == null) goto L17;
        int r1 = yiw.pvs();
        com.bytedance.sdk.openadsdk.core.vG.pvs(r0).pvs("cpu_count", r1);
        int r2 = yiw.pvs(yiw.pvs());
        com.bytedance.sdk.openadsdk.core.vG.pvs(r0).pvs("cpu_max_frequency", r2);
        int r3 = yiw.icD(yiw.pvs());
        com.bytedance.sdk.openadsdk.core.vG.pvs(r0).pvs("cpu_min_frequency", r3);
        String r4 = jlb.Mxy();
        if (r4 == null) goto L7;
        com.bytedance.sdk.openadsdk.core.vG.pvs(r0).pvs("total_memory", r4);
    L7:
        long r5 = jlb.Wyp();
        com.bytedance.sdk.openadsdk.core.vG.pvs(r0).pvs("total_internal_storage", r5);
        long r6 = com.bytedance.sdk.component.utils.IP.pvs();
        com.bytedance.sdk.openadsdk.core.vG.pvs(r0).pvs("free_internal_storage", r6);
        long r7 = jlb.qh();
        com.bytedance.sdk.openadsdk.core.vG.pvs(r0).pvs("total_sdcard_storage", r7);
        boolean r8 = jlb.kj();
        com.bytedance.sdk.openadsdk.core.vG.pvs(r0).pvs("is_root", r8 ? 1 : 0);
        if (TextUtils.isEmpty(Mxy(r0)) == true) goto L15;
    L13:
        qh();
        cR(r0);
        Ju = uc(r0);
        return;
    L15:
        Class.forName("com.unity3d.player.UnityPlayer");     // Catch: ClassNotFoundException -> L11
        pvs = "unity";     // Catch: ClassNotFoundException -> L11
    L12:
        com.bytedance.sdk.openadsdk.core.vG.pvs(r0).pvs("framework_name", pvs);
    L11:
        pvs = "native";
        goto L12
    }

    public static void Wyp(Context r0) {
        AudioInfoReceiver.pvs(r0);
    }

    private static int bNS(Context r0) {
        return kj;
    }

    private static void cR(Context r4) {
        AudioManager r5 = (AudioManager) r4.getSystemService("audio");     // Catch: Throwable -> L4
        Mxy = r5.getStreamMaxVolume(3);     // Catch: Throwable -> L4
        int r6 = r5.getStreamVolume(3);     // Catch: Throwable -> L4
        Wyp = r6;     // Catch: Throwable -> L4
        qh = (int) ((((double) r6) / ((double) Mxy)) * 100.0d);     // Catch: Throwable -> L4
        return;
    }

    static /* synthetic */ int icD(int r0) {
        Wyp = r0;
        return r0;
    }

    private static void icD(AdvertisingIdClient.Info r2) {
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().ae("gaid") == true) goto L5;
        return;
    L5:
        if (IP.getAndSet(true) == true) goto L11;
        String r3 = r2.getId();
        if (TextUtils.isEmpty(r3) == true) goto L12;
        com.com.bytedance.overseas.sdk.icD.pvs.pvs().icD(r3);
        com.com.bytedance.overseas.sdk.icD.pvs.pvs(r3);
        com.bytedance.sdk.openadsdk.core.NB.vG.pvs(r3);
        return;
    L12:
        return;
    }

    private static void icD(JSONObject r2) throws JSONException {
        r2.put("model", Build.MODEL);
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().ae("gaid") == false) goto L6;
        r2.put("gaid", com.com.bytedance.overseas.sdk.icD.pvs.pvs().icD());
        return;
    }

    @JProtect
    public static boolean icD() {
        if ((SystemClock.elapsedRealtime() - yiw) < 20000) goto L12;
        yiw = SystemClock.elapsedRealtime();
        PowerManager r0 = (PowerManager) com.bytedance.sdk.openadsdk.core.mnm.pvs().getSystemService("power");     // Catch: Throwable -> L9
        if (r0 == null) goto L12;
        sUS = r0.isInteractive();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.DeviceUtils", th.getMessage());
    L12:
        return sUS;
    }

    public static boolean icD(Context r2) {
        if ((r2.getResources().getConfiguration().screenLayout & 15) < 3) goto L11;
        return true;
    L11:
        return false;
    L12:
        return false;
    }

    static /* synthetic */ boolean icD(boolean r0) {
        Jd = r0;
        return r0;
    }

    static /* synthetic */ int kj(Context r0) {
        return uc(r0);
    }

    static /* synthetic */ boolean kj() {
        return Jd;
    }

    private static float mnm(Context r0) {
        return r0.getResources().getDisplayMetrics().density;
    }

    static /* synthetic */ int pvs(int r0) {
        Ju = r0;
        return r0;
    }

    public static long pvs() {
        return icD;
    }

    static /* synthetic */ long pvs(long r0) {
        icD = r0;
        return r0;
    }

    @JProtect
    public static JSONObject pvs(Context r10, boolean r11) {
        JSONObject r3 = new JSONObject();
        r3.put("sys_adb_status", sUS(r10));     // Catch: Exception -> L23
        pvs(r3);     // Catch: Exception -> L23
        r3.put("type", Jd(r10));     // Catch: Exception -> L23
        int r5 = 1;
        r3.put("os", 1);     // Catch: Exception -> L23
        r3.put("os_version", Build.VERSION.RELEASE);     // Catch: Exception -> L23
        r3.put("vendor", Build.MANUFACTURER);     // Catch: Exception -> L23
        r3.put("conn_type", jlb.kj(r10));     // Catch: Exception -> L23
        r3.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.Jd.vG());     // Catch: Exception -> L23
        r3.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.Jd.icD());     // Catch: Exception -> L23
        r3.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.Jd.Jd());     // Catch: Exception -> L23
        r3.put("screen_width", Pj.vG(r10));     // Catch: Exception -> L23
        r3.put("screen_height", Pj.Jd(r10));     // Catch: Exception -> L23
        r3.put("sec_did", com.bytedance.sdk.openadsdk.core.NB.vG.sUS());     // Catch: Exception -> L23
        com.bytedance.sdk.openadsdk.core.settings.sUS r4 = com.bytedance.sdk.openadsdk.core.mnm.Jd();     // Catch: Exception -> L23
        if (r4.ae("boot") == false) goto L6;
        r3.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));     // Catch: Exception -> L23
        r3.put("power_on_time", String.valueOf(SystemClock.elapsedRealtime()));     // Catch: Exception -> L23
    L6:
        r3.put("uuid", com.bytedance.sdk.openadsdk.core.qh.vG(r10));     // Catch: Exception -> L23
        r3.put("rom_version", ny.pvs());     // Catch: Exception -> L23
        r3.put("sys_compiling_time", com.bytedance.sdk.openadsdk.core.qh.icD(r10));     // Catch: Exception -> L23
        r3.put("timezone", jlb.cR());     // Catch: Exception -> L23
        r3.put("language", com.bytedance.sdk.openadsdk.core.qh.pvs());     // Catch: Exception -> L23
        r3.put("carrier_name", ZhG.pvs());     // Catch: Exception -> L23
        if (r11 == false) goto L9;
        String r12 = jlb.pvs(r10);     // Catch: Exception -> L23
    L10:
        r3.put("total_mem", String.valueOf(Long.parseLong(r12) * 1024));     // Catch: Exception -> L23
        r3.put("locale_language", Jd());     // Catch: Exception -> L23
        r3.put("screen_bright", Math.ceil(NB() * 10.0f) / 10.0d);     // Catch: Exception -> L23
        if (icD() == false) goto L13;
        r5 = 0;
    L13:
        r3.put("is_screen_off", r5);     // Catch: Exception -> L23
        r3.put("cpu_num", yiw.pvs(r10));     // Catch: Exception -> L23
        r3.put("cpu_max_freq", yiw.icD(r10));     // Catch: Exception -> L23
        r3.put("cpu_min_freq", yiw.vG(r10));     // Catch: Exception -> L23
        NB.pvs r13 = NB.pvs();     // Catch: Exception -> L23
        r3.put("battery_remaining_pct", (int) r13.icD);     // Catch: Exception -> L23
        r3.put("is_charging", r13.pvs);     // Catch: Exception -> L23
        r3.put("total_space", String.valueOf(jlb.vG(r10)));     // Catch: Exception -> L23
        r3.put("free_space_in", String.valueOf(jlb.Jd(r10)));     // Catch: Exception -> L23
        r3.put("sdcard_size", String.valueOf(jlb.NB(r10)));     // Catch: Exception -> L23
        r3.put("rooted", jlb.sUS(r10));     // Catch: Exception -> L23
        r3.put("enable_assisted_clicking", sUS());     // Catch: Exception -> L23
        r3.put("force_language", com.bytedance.sdk.component.utils.uc.pvs(r10, "tt_choose_language"));     // Catch: Exception -> L23
        r3.put("airplane", yiw(r10));     // Catch: Exception -> L23
        r3.put("darkmode", IP(r10));     // Catch: Exception -> L23
        r3.put("headset", bNS(r10));     // Catch: Exception -> L23
        r3.put("ringmute", so(r10));     // Catch: Exception -> L23
        r3.put("screenscale", mnm(r10));     // Catch: Exception -> L23
        r3.put("volume", so());     // Catch: Exception -> L23
        r3.put("low_power_mode", vA(r10));     // Catch: Exception -> L23
        if (r4.ae("mnc") == false) goto L17;
        r3.put("mnc", ZhG.vG());     // Catch: Exception -> L23
    L17:
        if (r4.ae("mcc") == false) goto L19;
        r3.put("mcc", ZhG.icD());     // Catch: Exception -> L23
    L19:
        r3.put("act", com.bytedance.sdk.openadsdk.core.act.pvs.icD(r10));     // Catch: Exception -> L23
        r3.put("act_event", com.bytedance.sdk.openadsdk.core.act.pvs.pvs());     // Catch: Exception -> L23
        String r14 = com.bytedance.sdk.openadsdk.core.NB.vG.Jd();     // Catch: Exception -> L23
        if (TextUtils.isEmpty(r14) == true) goto L22;
        r3.put("sof_chara", r14);     // Catch: Exception -> L23
        goto L22
    L9:
        r12 = jlb.icD(r10);     // Catch: Exception -> L23
    L22:
        return r3;
    }

    public static void pvs(Context r3) {
        if (vG == true) goto L9;
        icD r0 = new icD();     // Catch: Throwable -> L6
        IntentFilter r1 = new IntentFilter();     // Catch: Throwable -> L6
        r1.addAction("android.intent.action.SCREEN_ON");     // Catch: Throwable -> L6
        r1.addAction("android.intent.action.SCREEN_OFF");     // Catch: Throwable -> L6
        r1.addAction("android.intent.action.USER_PRESENT");     // Catch: Throwable -> L6
        r3.getApplicationContext().registerReceiver(r0, r1);     // Catch: Throwable -> L6
        vG = true;     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    static /* synthetic */ void pvs(AdvertisingIdClient.Info r0) {
        icD(r0);
    }

    private static void pvs(JSONObject r0) throws JSONException {
        icD(r0);
    }

    static /* synthetic */ boolean pvs(boolean r0) {
        sUS = r0;
        return r0;
    }

    public static void qh() {
        int r0 = ((AudioManager) com.bytedance.sdk.openadsdk.core.mnm.pvs().getSystemService("audio")).getRingerMode();     // Catch: Throwable -> L11
        if (r0 != 2) goto L6;
        so = 1;     // Catch: Throwable -> L11
        return;
    L6:
        if (r0 != 1) goto L9;
        so = 2;     // Catch: Throwable -> L11
        return;
    L9:
        so = 0;     // Catch: Throwable -> L11
        return;
    }

    public static void qh(Context r2) {
        if (NB == true) goto L18;
        if (r2 == null) goto L19;
        Context r3 = r2.getApplicationContext();
        if (r3 != null) goto L16;
        return;
    L16:
        if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI") == false) goto L12;
        OT(r3);     // Catch: Throwable -> L15
    L13:
        NB = true;     // Catch: Throwable -> L15
        return;
    L12:
        pvs.pvs(r3);     // Catch: Throwable -> L15
    L20:
        return;
    L19:
        return;
    }

    private static int rCZ(Context r4) {
        String r0 = Build.MANUFACTURER;     // Catch: Throwable -> L16
        int r2 = 1;
        if (r0.equalsIgnoreCase("XIAOMI") == false) goto L10;
        if (Settings.System.getInt(r4.getContentResolver(), "POWER_SAVE_MODE_OPEN") == 1) goto L15;
    L7:
        r2 = 0;
    L15:
        return r2;
    L10:
        if (r0.equalsIgnoreCase("HUAWEI") == true) goto L13;
        return 0;
    L13:
        if (Settings.System.getInt(r4.getContentResolver(), "SmartModeStatus") != 4) goto L7;
    L16:
        return -1;
    }

    public static int sUS() {
        AccessibilityManager r0 = (AccessibilityManager) com.bytedance.sdk.openadsdk.core.mnm.pvs().getSystemService("accessibility");
        if (r0 != null) goto L7;
        return -1;
    L7:
        if (r0.isEnabled() == false) goto L10;
        return 1;
    L10:
        return 0;
    }

    public static int sUS(Context r2) {
        if (r2 != null) goto L10;
        return -1;
    L10:
        return Settings.Secure.getInt(r2.getContentResolver(), "adb_enabled", -1);
    L7:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.DeviceUtils", th.getMessage());
        return -1;
    }

    public static int so() {
        return qh;
    }

    public static int so(Context r0) {
        return so;
    }

    private static int uc(Context r3) {
        if (r3 != null) goto L18;
        return 0;
    L18:
        String r1 = Build.MANUFACTURER;     // Catch: Throwable -> L17
        if (r1.equalsIgnoreCase("XIAOMI") == true) goto L16;
        if (r1.equalsIgnoreCase("HUAWEI") == true) goto L16;
        if (((PowerManager) r3.getSystemService("power")).isPowerSaveMode() == false) goto L14;
        return 1;
    L14:
        return 0;
    L16:
        return rCZ(r3);
    L17:
        return 0;
    }

    private static int vA(Context r0) {
        return Ju;
    }

    public static int vG() {
        return com.bytedance.sdk.openadsdk.core.vG.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()).icD("limit_ad_track", -1);
    }

    static /* synthetic */ int vG(int r0) {
        qh = r0;
        return r0;
    }

    public static boolean vG(Context r2) {
        if ((r2.getResources().getConfiguration().uiMode & 15) != 4) goto L11;
        return true;
    L11:
        return false;
    L12:
        return false;
    }

    public static int yiw() {
        return Wyp;
    }

    public static int yiw(Context r2) {
        if (Settings.Global.getInt(r2.getContentResolver(), "airplane_mode_on", 0) == 0) goto L6;
        return 1;
    L6:
        return 0;
    L7:
        return -1;
    }

    private static void zM(Context r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        final Context r3 = r2.getApplicationContext();
        final String r1 = "DeviceUtils_get_low_power_mode";
        ae.icD(new AnonymousClass1(r1, r3));
    }
}
