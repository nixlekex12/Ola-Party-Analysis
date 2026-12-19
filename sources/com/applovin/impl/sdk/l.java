package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.applovin.impl.aa;
import com.applovin.impl.b4;
import com.applovin.impl.ba;
import com.applovin.impl.bc;
import com.applovin.impl.c4;
import com.applovin.impl.dm;
import com.applovin.impl.kn;
import com.applovin.impl.oj;
import com.applovin.impl.qi;
import com.applovin.impl.qj;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.th;
import com.applovin.impl.tr;
import com.applovin.impl.x3;
import com.applovin.impl.xp;
import com.applovin.impl.y3;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {
    private static final AtomicReference i = null;
    private static final AtomicReference j = null;
    private final k a;
    private final t b;
    private final Context c;
    private final Map d;
    private final Object e;
    private final Map f;
    private boolean g;
    private final AtomicReference h;

    class a implements dm.a {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.dm.a
        public void a(com.applovin.impl.l0.a r2) {
            l.a().set(r2);
        }
    }

    public static class b {
        public final String a;
        public final int b;

        public b(String r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public static class c {
        public int a;
        public int b;
        public Boolean c;

        public c() {
            this.a = -1;
            this.b = -1;
            this.c = null;
        }
    }

    static {
        i = new AtomicReference();
        j = new AtomicReference();
    }

    protected l(k r2) {
        this.e = new Object();
        this.h = new AtomicReference();
        if (r2 == null) goto L7;
        this.a = r2;
        this.b = r2.L();
        this.c = k.k();
        this.d = y();
        this.f = x();
        return;
    L7:
        throw new IllegalArgumentException("No sdk specified");
    }

    private Map E() {
        return zp.a(a(null, true, false));
    }

    private JSONArray H() {
        if (x3.f() == true) goto L5;
        JSONArray r0 = new JSONArray();
        JsonUtils.putStringIfValid(r0, Build.CPU_ABI);
        JsonUtils.putStringIfValid(r0, Build.CPU_ABI2);
        return r0;
    L5:
        return CollectionUtils.toJSONArray(Build.SUPPORTED_ABIS);
    }

    private boolean I() {
        if (b() == true) goto L7;
        if (c() == true) goto L7;
        return false;
    L7:
        return true;
    L13:
        return false;
    }

    private boolean J() {
        if (x3.h() == true) goto L5;
        return false;
    L5:
        ConnectivityManager r0 = (ConnectivityManager) this.c.getSystemService("connectivity");
        if (r0 != null) goto L17;
    L16:
        return false;
    L17:
        if (m1.a(r0) != 3) goto L19;
        return true;
    L19:
        return false;
    L12:
        th = move-exception;
        this.a.L();
        if (t.a() == false) goto L16;
        this.a.L().a("DataCollector", "Unable to collect constrained network info.", th);
        goto L16
    }

    private Boolean K() {
        if (x3.i() == true) goto L7;
        return null;
    L7:
        return Boolean.valueOf(k1.a(this.c.getResources().getConfiguration()));
    }

    private /* synthetic */ void M() {
        this.h.set(n());
    }

    private Map a(Map r7, boolean r8) {
        Map r9 = CollectionUtils.map(r7);
        Point r3 = x3.b(this.c);
        r9.put("dx", Integer.valueOf(r3.x));
        r9.put("dy", Integer.valueOf(r3.y));
        if (r8 == false) goto L10;
        com.applovin.impl.l0.a r4 = (com.applovin.impl.l0.a) i.get();
        if (r4 == null) goto L8;
        O();
    L11:
        String r5 = r4.a();
        if (StringUtils.isValidString(r5) == false) goto L14;
        r9.put("idfa", r5);
    L14:
        r9.put("dnt", Boolean.valueOf(r4.c()));
        r9.put("dnt_code", r4.b().b());
        b r6 = (b) j.get();
        if (((Boolean) this.a.a(oj.J3)).booleanValue() == false) goto L18;
        if (r6 == null) goto L18;
        r9.put("idfv", r6.a);
        r9.put("idfv_scope", Integer.valueOf(r6.b));
    L18:
        Boolean r10 = y3.b().b(this.c);
        if (r10 == null) goto L21;
        r9.put("huc", r10);
    L21:
        Boolean r11 = y3.c().b(this.c);
        if (r11 == null) goto L24;
        r9.put("aru", r11);
    L24:
        Boolean r12 = y3.a().b(this.c);
        if (r12 == null) goto L28;
        r9.put("dns", r12);
    L28:
        if (((Boolean) this.a.a(oj.W3)).booleanValue() == false) goto L31;
        c r13 = h();
        CollectionUtils.putIntegerIfValid("act", Integer.valueOf(r13.a), r9);
        CollectionUtils.putIntegerIfValid("acm", Integer.valueOf(r13.b), r9);
        CollectionUtils.putBooleanIfValid("sowpie", r13.c, r9);
    L31:
        if (((Boolean) this.a.a(oj.e4)).booleanValue() == false) goto L34;
        r9.put("mtl", Integer.valueOf(this.a.f0().getLastTrimMemoryLevel()));
    L34:
        if (((Boolean) this.a.a(oj.h4)).booleanValue() == false) goto L36;
        r9.put("adr", Boolean.valueOf(I()));
    L36:
        if (r8 == false) goto L38;
        Integer r14 = (Integer) this.h.get();
    L39:
        if (r14 == null) goto L41;
        r9.put("volume", r14);
    L41:
        CollectionUtils.putBooleanIfValid("ma", r(), r9);
        CollectionUtils.putBooleanIfValid("spo", s(), r9);
        CollectionUtils.putBooleanIfValid("aif", Boolean.valueOf(!this.a.f0().isApplicationPaused()), r9);
        CollectionUtils.putLongIfValid("af_ts_ms", Long.valueOf(this.a.f0().getAppEnteredForegroundTimeMillis()), r9);
        CollectionUtils.putLongIfValid("ab_ts_ms", Long.valueOf(this.a.f0().getAppEnteredBackgroundTimeMillis()), r9);
        r9.put("sb", Integer.valueOf((int) ((Settings.System.getInt(this.c.getContentResolver(), "screen_brightness") / 255.0f) * 100.0f)));     // Catch: Settings.SettingNotFoundException -> L44
    L49:
        if (((Boolean) this.a.a(oj.k4)).booleanValue() == false) goto L56;
        if (zp.d(this.a) == false) goto L56;
        tr.a(this.a);
        String r15 = tr.a();
        if (StringUtils.isValidString(r15) == false) goto L56;
        r9.put("ua", r15);
    L56:
        if (((Boolean) this.a.a(oj.x4)).booleanValue() == false) goto L59;
        tr.b(this.a);
        CollectionUtils.putIntegerIfValid("wvvc", Integer.valueOf(tr.d()), r9);
        CollectionUtils.putStringIfValid("wvv", tr.c(), r9);
        CollectionUtils.putStringIfValid("wvpn", tr.b(), r9);
    L59:
        if (((Boolean) this.a.a(oj.Y3)).booleanValue() == false) goto L67;
        r9.put("fs", Long.valueOf(Environment.getDataDirectory().getFreeSpace()));     // Catch: Throwable -> L62
        r9.put("tds", Long.valueOf(Environment.getDataDirectory().getTotalSpace()));     // Catch: Throwable -> L62
    L62:
        th = move-exception;
        r9.put("fs", -1);
        r9.put("tds", -1);
        if (t.a() == false) goto L67;
        this.b.a("DataCollector", "Unable to collect total & free space.", th);
    L67:
        if (((Boolean) this.a.a(oj.Z3)).booleanValue() == false) goto L74;
        ActivityManager.MemoryInfo r16 = zp.a((ActivityManager) this.c.getSystemService("activity"));
        String r0 = "lmt";
        if (r16 == null) goto L71;
        r9.put("fm", Long.valueOf(r16.availMem));
        r9.put("tm", Long.valueOf(r16.totalMem));
        r9.put("lmt", Long.valueOf(r16.threshold));
        r0 = "lm";
        Object r17 = Boolean.valueOf(r16.lowMemory);
    L72:
        r9.put(r0, r17);
        goto L74
    L71:
        r9.put("fm", -1);
        r9.put("tm", -1);
        r17 = -1;
    L74:
        if (((Boolean) this.a.a(oj.a4)).booleanValue() == false) goto L81;
        if (x3.a("android.permission.READ_PHONE_STATE", this.c) == false) goto L81;
        if (x3.h() == false) goto L81;
        r9.put("rat", Integer.valueOf(l1.a((TelephonyManager) this.c.getSystemService("phone"))));
    L81:
        if (((Boolean) this.a.a(oj.X3)).booleanValue() == false) goto L85;
        String r18 = w();
        if (TextUtils.isEmpty(r18) == true) goto L85;
        r9.put("so", r18);
    L85:
        r9.put("orientation_lock", g());
        if (((Boolean) this.a.a(oj.b4)).booleanValue() == false) goto L89;
        r9.put("vs", Boolean.valueOf(zp.j()));
    L89:
        if (x3.f() == false) goto L94;
        PowerManager r19 = (PowerManager) this.c.getSystemService("power");
        if (r19 == null) goto L94;
        r9.put("lpm", Integer.valueOf(r19.isPowerSaveMode() ? 1 : 0));
    L94:
        if (((Boolean) this.a.a(oj.l4)).booleanValue() == false) goto L99;
        if (this.a.e0() == null) goto L99;
        r9.put("da", Float.valueOf(this.a.e0().a()));
    L99:
        if (((Boolean) this.a.a(oj.m4)).booleanValue() == true) goto L101;
    L103:
        r9.put("mute_switch", Integer.valueOf(this.a.m().a()));
        r9.put("network", c4.g(this.a));
        String r20 = m();
        if (StringUtils.isValidString(r20) == false) goto L106;
        r9.put("kb", r20);
    L106:
        ArrayService r21 = this.a.l();
        if (r21.isAppHubInstalled() == true) goto L109;
    L112:
        return r9;
    L109:
        if (r21.getIsDirectDownloadEnabled() == null) goto L111;
        r9.put("ah_dd_enabled", r21.getIsDirectDownloadEnabled());
    L111:
        r9.put("ah_sdk_version_code", Long.valueOf(r21.getAppHubVersionCode()));
        r9.put("ah_random_user_token", StringUtils.emptyIfNull(r21.getRandomUserToken()));
        r9.put("ah_sdk_package_name", StringUtils.emptyIfNull(r21.getAppHubPackageName()));
        goto L112
    L101:
        if (this.a.e0() == null) goto L103;
        r9.put("dm", Float.valueOf(this.a.e0().b()));
    L44:
        e = move-exception;
        if (t.a() == false) goto L49;
        this.b.a("DataCollector", "Unable to collect screen brightness", e);
        goto L49
    L38:
        r14 = n();
        goto L39
    L8:
        if (zp.h() == false) goto L10;
        r4 = new com.applovin.impl.l0.a();
        r9.put("inc", Boolean.TRUE);
    L10:
        r4 = f();
        goto L11
    }

    static /* synthetic */ AtomicReference a() {
        return i;
    }

    public static void a(com.applovin.impl.l0.a r1) {
        i.set(r1);
    }

    public static void a(b r1) {
        j.set(r1);
    }

    public static /* synthetic */ void a(l r0) {
        r0.M();
    }

    private void a(Map r7) {
        if (((Boolean) this.a.a(oj.c4)).booleanValue() == false) goto L8;
        if (r7.containsKey("af") == true) goto L8;
        r7.put("af", Long.valueOf(d()));
    L8:
        if (((Boolean) this.a.a(oj.d4)).booleanValue() == false) goto L13;
        if (r7.containsKey("font") == true) goto L13;
        r7.put("font", Float.valueOf(o()));
    L13:
        if (((Boolean) this.a.a(oj.k4)).booleanValue() == false) goto L18;
        if (zp.d(this.a) == false) goto L18;
        tr.a(this.a);
    L18:
        if (((Boolean) this.a.a(oj.x4)).booleanValue() == false) goto L21;
        tr.b(this.a);
    L21:
        if (((Boolean) this.a.a(oj.j4)).booleanValue() == false) goto L26;
        if (r7.containsKey("sua") == true) goto L26;
        r7.put("sua", System.getProperty("http.agent"));
    L26:
        if (((Boolean) this.a.a(oj.f4)).booleanValue() == false) goto L31;
        if (r7.containsKey("network_restricted") == true) goto L31;
        r7.put("network_restricted", Boolean.valueOf(J()));
    L31:
        if (((Boolean) this.a.a(oj.n4)).booleanValue() == false) goto L44;
        boolean r2 = true;
        if (this.c.getResources().getConfiguration().keyboard != 2) goto L35;
        boolean r0 = true;
    L36:
        boolean r1 = this.c.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE");
        boolean r4 = this.c.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        if (r0 == false) goto L41;
        if (r1 == true) goto L42;
        if (r4 == false) goto L41;
    L42:
        r7.put("is_pc", Boolean.valueOf(r2));
    L41:
        r2 = false;
        goto L42
    L35:
        r0 = false;
    L44:
        if (((Boolean) this.a.a(oj.z4)).booleanValue() == false) goto L47;
        CollectionUtils.putStringIfValid("oglv", D(), r7);
        return;
    }

    private boolean a(String r2) {
        if (b(r2) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private int b(String r2) {
        return Settings.Secure.getInt(this.c.getContentResolver(), r2);
    L4:
        return -1;
    }

    public static /* synthetic */ void b(l r0, AppLovinBidTokenCollectionListener r1) {
        r0.b(r1);
    }

    private /* synthetic */ void b(AppLovinBidTokenCollectionListener r6) {
        String r1 = C();     // Catch: Throwable -> L15
        if (StringUtils.isValidString(r1) == false) goto L10;
        this.a.L();
        if (t.a() == false) goto L9;
        this.a.L().a("DataCollector", "Successfully retrieved bid token");
    L9:
        bc.a(r6, r1);
        return;
    L10:
        this.a.L();
        if (t.a() == false) goto L13;
        this.a.L().b("DataCollector", "Empty bid token");
    L13:
        bc.b(r6, "Empty bid token");
        return;
    L15:
        th = move-exception;
        if (t.a() == false) goto L19;
        this.b.a("DataCollector", "Failed to collect bid token", th);
    L19:
        this.a.B().a("DataCollector", "collectBidToken", th);
        bc.b(r6, "Failed to collect bid token");
    }

    private boolean b() {
        String r0 = Build.TAGS;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.contains(c("lz}$blpz")) == false) goto L7;
        return true;
    }

    private String c(String r8) {
        int r0 = r8.length();
        int[] r1 = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] r2 = new char[r0];
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L9;
        r2[r3] = r8.charAt(r3);
        int r4 = 9;
    L5:
        if (r4 < 0) goto L7;
        r2[r3] = (char) (r2[r3] ^ r1[r4]);
        r4 = r4 - 1;
        goto L5
    L7:
        r3 = r3 + 1;
        goto L3
    L9:
        return new String(r2);
    }

    private boolean c() {
        String[] r0 = {"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        int r2 = 0;
    L4:
        if (r2 >= 9) goto L10;
        if (new File(c(r0[r2])).exists() == true) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    private long d() {
        List r0 = Arrays.asList(StringUtils.emptyIfNull(Settings.Secure.getString(this.c.getContentResolver(), "enabled_accessibility_services")).split(":"));
        if (r0.contains("AccessibilityMenuService") == false) goto L5;
        long r1 = 256;
    L7:
        if (r0.contains("SelectToSpeakService") == false) goto L10;
        r1 = r1 | 512;
    L10:
        if (r0.contains("SoundAmplifierService") == false) goto L13;
        r1 = r1 | 2;
    L13:
        if (r0.contains("SpeechToTextAccessibilityService") == false) goto L16;
        r1 = r1 | 128;
    L16:
        if (r0.contains("SwitchAccessService") == false) goto L19;
        r1 = r1 | 4;
    L19:
        if ((this.c.getResources().getConfiguration().uiMode & 48) != 32) goto L22;
        r1 = r1 | 1024;
    L22:
        if (a("accessibility_enabled") == false) goto L25;
        r1 = r1 | 8;
    L25:
        if (a("touch_exploration_enabled") == false) goto L28;
        r1 = r1 | 16;
    L28:
        if (x3.f() == false) goto L36;
        if (a("accessibility_display_inversion_enabled") == false) goto L33;
        r1 = r1 | 32;
    L33:
        if (a("skip_first_use_hints") == false) goto L36;
        r1 = r1 | 64;
    L36:
        if (a("lock_screen_allow_remote_input") == false) goto L39;
        r1 = r1 | 2048;
    L39:
        if (a("enabled_accessibility_audio_description_by_default") == false) goto L42;
        r1 = r1 | 4096;
    L42:
        if (a("accessibility_shortcut_on_lock_screen") == false) goto L45;
        r1 = r1 | 8192;
    L45:
        if (a("wear_talkback_enabled") == false) goto L48;
        r1 = r1 | 16384;
    L48:
        if (a("hush_gesture_used") == false) goto L51;
        r1 = r1 | 32768;
    L51:
        if (a("high_text_contrast_enabled") == false) goto L54;
        r1 = r1 | 65536;
    L54:
        if (a("accessibility_display_magnification_enabled") == false) goto L57;
        r1 = r1 | 131072;
    L57:
        if (a("accessibility_display_magnification_navbar_enabled") == false) goto L60;
        r1 = r1 | 262144;
    L60:
        if (a("accessibility_captioning_enabled") == false) goto L63;
        r1 = r1 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
    L63:
        if (a("accessibility_display_daltonizer_enabled") == false) goto L66;
        r1 = r1 | 1048576;
    L66:
        if (a("accessibility_autoclick_enabled") == false) goto L69;
        r1 = r1 | 2097152;
    L69:
        if (a("accessibility_large_pointer_icon") == false) goto L72;
        r1 = r1 | 4194304;
    L72:
        if (a("reduce_bright_colors_activated") == false) goto L75;
        r1 = r1 | 8388608;
    L75:
        if (a("reduce_bright_colors_persist_across_reboots") == false) goto L78;
        r1 = r1 | 16777216;
    L78:
        if (a("tty_mode_enabled") == false) goto L81;
        r1 = r1 | 33554432;
    L81:
        if (a("rtt_calling_mode") == false) goto L84;
        r1 = r1 | 67108864;
    L84:
        if (a("accessibility_floating_menu_fade_enabled") == false) goto L87;
        r1 = r1 | 134217728;
    L87:
        if (a("accessibility_show_window_magnification_prompt") == false) goto L90;
        r1 = r1 | 268435456;
    L90:
        if (a("accessibility_floating_menu_migration_tooltip_prompt") == false) goto L92;
        r1 = r1 | 536870912;
    L92:
        int r2 = b("accessibility_magnification_mode");
        if (r2 != 0) goto L96;
        long r4 = 1073741824;
    L95:
        r1 = r1 | r4;
    L104:
        int r3 = b("accessibility_button_mode");
        if (r3 != 0) goto L108;
        long r5 = 17179869184L;
    L107:
        r1 = r1 | r5;
    L110:
        int r6 = b("accessibility_floating_menu_size");
        if (r6 != 0) goto L114;
        long r7 = 68719476736L;
    L113:
        r1 = r1 | r7;
    L116:
        int r8 = b("accessibility_floating_menu_icon_type");
        if (r8 != 0) goto L120;
        long r9 = 274877906944L;
    L122:
        return r1 | r9;
    L120:
        if (r8 != 1) goto L123;
        r9 = 549755813888L;
        goto L122
    L123:
        return r1;
    L114:
        if (r6 != 1) goto L116;
        r7 = 137438953472L;
        goto L113
    L108:
        if (r3 != 1) goto L110;
        r5 = 34359738368L;
        goto L107
    L96:
        if (r2 != 1) goto L99;
        r4 = 2147483648L;
        goto L95
    L99:
        if (r2 != 2) goto L102;
        r4 = 4294967296L;
        goto L95
    L102:
        if (r2 != 3) goto L104;
        r4 = 8589934592L;
        goto L95
    L5:
        r1 = 0;
        goto L7
    }

    private String g() {
        int r0 = AppLovinSdkUtils.getOrientation(this.c);
        if (r0 != 1) goto L6;
        return "portrait";
    L6:
        if (r0 != 2) goto L8;
        return "landscape";
    L8:
        return "none";
    }

    private c h() {
        c r0 = new c();
        Intent r1 = this.c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r1 == null) goto L5;
        int r3 = r1.getIntExtra("level", -1);
    L6:
        if (r1 == null) goto L8;
        int r4 = r1.getIntExtra("scale", -1);
    L9:
        if (r3 <= 0) goto L12;
        if (r4 <= 0) goto L12;
        r0.b = (int) ((r3 / r4) * 100.0f);
    L13:
        if (r1 == null) goto L15;
        int r5 = r1.getIntExtra("status", -1);
    L16:
        r0.a = r5;
        boolean r6 = false;
        if (x3.d() == false) goto L22;
        if (Settings.Global.getInt(this.c.getContentResolver(), "stay_on_while_plugged_in", -1) > 0) goto L23;
    L24:
        r0.c = Boolean.valueOf(r6);
        return r0;
    L23:
        r6 = true;
        goto L24
    L22:
        if (((r1.getIntExtra("plugged", -1) & 1) | 14) <= 0) goto L24;
    L15:
        r5 = -1;
    L12:
        r0.b = -1;
        goto L13
    L8:
        r4 = -1;
        goto L9
    L5:
        r3 = -1;
        goto L6
    }

    private String i() {
        TelephonyManager r0 = (TelephonyManager) this.c.getSystemService("phone");
        if (r0 == null) goto L14;
        return r0.getNetworkOperatorName();
    L6:
        th = move-exception;
        if (t.a() == false) goto L15;
        this.b.a("DataCollector", "Unable to collect carrier", th);
        return "";
    L15:
        return "";
    L14:
        return "";
    }

    private String k() {
        TelephonyManager r0 = (TelephonyManager) this.c.getSystemService("phone");
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getSimCountryIso().toUpperCase(Locale.ENGLISH);
    }

    private String m() {
        if (x3.h() == true) goto L17;
        return null;
    L17:
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L16
        LocaleList r2 = androidx.appcompat.app.d.a(this.c.getResources().getConfiguration());     // Catch: Throwable -> L16
        int r3 = 0;
    L7:
        if (r3 >= androidx.browser.customtabs.f.a(r2)) goto L10;
        r0.append(androidx.browser.customtabs.g.a(r2, r3));     // Catch: Throwable -> L16
        r0.append(",");     // Catch: Throwable -> L16
        r3 = r3 + 1;     // Catch: Throwable -> L16
        goto L7
    L10:
        if (r0.length() > 0) goto L12;
    L14:
        return r0.toString();
    L12:
        if (r0.charAt(r0.length() - 1) != ',') goto L14;
        r0.deleteCharAt(r0.length() - 1);     // Catch: Throwable -> L16
    L16:
        return null;
    }

    private Integer n() {
        AudioManager r0 = (AudioManager) this.c.getSystemService("audio");
        if (r0 != null) goto L13;
        return null;
    L13:
        return Integer.valueOf((int) (r0.getStreamVolume(3) * ((Float) this.a.a(oj.i4)).floatValue()));
    L8:
        th = move-exception;
        this.a.L();
        if (t.a() == false) goto L12;
        this.a.L().a("DataCollector", "Unable to collect device volume", th);
    L12:
        return null;
    }

    private float o() {
        return Settings.System.getFloat(this.c.getContentResolver(), "font_scale");
    L4:
        e = move-exception;
        if (t.a() == false) goto L12;
        this.b.a("DataCollector", "Error collecting font scale", e);
        return -1.0f;
    L12:
        return -1.0f;
    }

    private boolean p() {
        SensorManager r0 = (SensorManager) this.c.getSystemService("sensor");
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getDefaultSensor(4) == null) goto L7;
        return true;
    }

    private Map q() {
        HashMap r0 = new HashMap();
        CollectionUtils.putIntegerIfValid("IABTCF_gdprApplies", this.a.m0().g(), r0);
        CollectionUtils.putStringIfValid("IABTCF_TCString", this.a.m0().k(), r0);
        CollectionUtils.putStringIfValid("IABTCF_AddtlConsent", this.a.m0().c(), r0);
        return r0;
    }

    private Boolean r() {
        AudioManager r0 = (AudioManager) this.c.getSystemService("audio");
        if (r0 != null) goto L7;
        return null;
    L7:
        return Boolean.valueOf(r0.isMusicActive());
    }

    private Boolean s() {
        AudioManager r0 = (AudioManager) this.c.getSystemService("audio");
        if (r0 != null) goto L7;
        return null;
    L7:
        return Boolean.valueOf(r0.isSpeakerphoneOn());
    }

    private String t() {
        TelephonyManager r0 = (TelephonyManager) this.c.getSystemService("phone");
        if (r0 == null) goto L14;
        String r1 = r0.getNetworkOperator();     // Catch: Throwable -> L6
        return r1.substring(0, Math.min(3, r1.length()));
    L6:
        th = move-exception;
        if (t.a() == false) goto L15;
        this.b.a("DataCollector", "Unable to collect mobile country code", th);
        return "";
    L15:
        return "";
    L14:
        return "";
    }

    private String u() {
        TelephonyManager r0 = (TelephonyManager) this.c.getSystemService("phone");
        if (r0 == null) goto L14;
        String r1 = r0.getNetworkOperator();     // Catch: Throwable -> L6
        return r1.substring(Math.min(3, r1.length()));
    L6:
        th = move-exception;
        if (t.a() == false) goto L15;
        this.b.a("DataCollector", "Unable to collect mobile network code", th);
        return "";
    L15:
        return "";
    L14:
        return "";
    }

    private String w() {
        AudioManager r0 = (AudioManager) this.c.getSystemService("audio");
        if (r0 == null) goto L29;
        StringBuilder r1 = new StringBuilder();
        if (x3.g() == false) goto L10;
        AudioDeviceInfo[] r2 = i1.a(r0, 2);
        int r3 = r2.length;
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L19;
        r1.append(j1.a(r2[r4]));
        r1.append(",");
        r4 = r4 + 1;
    L19:
        if (r1.length() > 0) goto L21;
    L23:
        String r5 = r1.toString();
        if (TextUtils.isEmpty(r5) == true) goto L26;
    L28:
        return r5;
    L26:
        if (t.a() == false) goto L28;
        this.b.a("DataCollector", "No sound outputs detected");
        goto L28
    L21:
        if (r1.charAt(r1.length() - 1) != ',') goto L23;
        r1.deleteCharAt(r1.length() - 1);
        goto L23
    L10:
        if (r0.isWiredHeadsetOn() == false) goto L13;
        r1.append(3);
        r1.append(",");
    L13:
        if (r0.isBluetoothScoOn() == false) goto L16;
        r1.append(7);
        r1.append(",");
    L16:
        if (r0.isBluetoothA2dpOn() == false) goto L19;
        r1.append(8);
        goto L19
    L29:
        return null;
    }

    private Map x() {
        HashMap r0 = new HashMap();
        PackageManager r1 = this.c.getPackageManager();
        ApplicationInfo r2 = this.c.getApplicationInfo();
        long r3 = new File(r2.sourceDir).lastModified();
        String r5 = null;
        PackageInfo r6 = r1.getPackageInfo(this.c.getPackageName(), 0);     // Catch: Throwable -> L7
        r5 = r1.getInstallerPackageName(r2.packageName);     // Catch: Throwable -> L6
    L8:
        r0.put("app_name", r1.getApplicationLabel(r2));
        Object r4 = "";
        if (r6 == null) goto L11;
        String r7 = r6.versionName;
    L12:
        r0.put("app_version", r7);
        if (r6 == null) goto L15;
        int r8 = r6.versionCode;
    L16:
        r0.put("app_version_code", Integer.valueOf(r8));
        r0.put("package_name", r2.packageName);
        r0.put("vz", StringUtils.toShortSHA1Hash(r2.packageName));
        if (r5 != null) goto L20;
        r5 = "";
    L20:
        r0.put("installer_name", r5);
        r0.put("tg", xp.a(this.a));
        r0.put("debug", Boolean.valueOf(zp.c(this.a)));
        r0.put("ia", Long.valueOf(r3));
        r0.put("alts_ms", Long.valueOf(k.j()));
        r0.put("j8", Boolean.valueOf(k.B0()));
        r0.put("ps_tpg", Boolean.valueOf(th.d(this.c)));
        r0.put("ps_apg", Boolean.valueOf(th.b(this.c)));
        r0.put("ps_capg", Boolean.valueOf(th.c(this.c)));
        r0.put("ps_aipg", Boolean.valueOf(th.a(this.c)));
        k r9 = this.a;
        qj r10 = qj.f;
        Long r11 = (Long) r9.a(r10);
        if (r11 == null) goto L23;
        r0.put("ia_v2", r11);
    L24:
        r0.put(HianalyticsBaseData.SDK_VERSION, AppLovinSdk.VERSION);
        r0.put("omid_sdk_version", this.a.Y().c());
        CollectionUtils.putStringIfValid("ad_review_sdk_version", com.applovin.impl.v.b(), r0);
        r0.put("api_did", this.a.a(oj.g));
        if (r6 == null) goto L27;
        r4 = Long.valueOf(r6.firstInstallTime);
    L27:
        r0.put("first_install_v3_ms", r4);
        r0.put("target_sdk", Integer.valueOf(r2.targetSdkVersion));
        r0.put("epv", Integer.valueOf(zp.f()));
        return r0;
    L23:
        this.a.b(r10, Long.valueOf(r3));
        goto L24
    L15:
        r8 = -1;
        goto L16
    L11:
        r7 = "";
    L7:
        r6 = null;
        goto L8
    }

    private Map y() {
        HashMap r2 = new HashMap(34);
        r2.put("api_level", Integer.valueOf(Build.VERSION.SDK_INT));
        r2.put("brand", Build.MANUFACTURER);
        r2.put("brand_name", Build.BRAND);
        r2.put("hardware", Build.HARDWARE);
        r2.put("sim", Boolean.valueOf(AppLovinSdkUtils.isEmulator()));
        r2.put("aida", Boolean.valueOf(com.applovin.impl.l0.a()));
        r2.put("locale", Locale.getDefault().toString());
        r2.put("model", Build.MODEL);
        r2.put("os", Build.VERSION.RELEASE);
        r2.put("platform", v());
        r2.put("revision", Build.DEVICE);
        r2.put("tz_offset", Double.valueOf(z()));
        r2.put("gy", Boolean.valueOf(p()));
        r2.put("country_code", k());
        r2.put("mcc", t());
        r2.put("mnc", u());
        r2.put("carrier", i());
        r2.put("is_tablet", Boolean.valueOf(AppLovinSdkUtils.isTablet(this.c)));
        r2.put("tv", Boolean.valueOf(AppLovinSdkUtils.isTv(this.c)));
        r2.put("pc", Integer.valueOf(Runtime.getRuntime().availableProcessors()));
        r2.put("hdr", K());
        r2.put("supported_abis", H());
        DisplayMetrics r3 = this.c.getResources().getDisplayMetrics();
        if (r3 == null) goto L7;
        r2.put("adns", Float.valueOf(r3.density));
        r2.put("adnsd", Integer.valueOf(r3.densityDpi));
        r2.put("xdpi", Float.valueOf(r3.xdpi));
        r2.put("ydpi", Float.valueOf(r3.ydpi));
        Point r4 = x3.b(this.c);
        r2.put("screen_size_in", Double.valueOf(Math.sqrt(Math.pow(r4.x, 2.0d) + Math.pow(r4.y, 2.0d)) / ((double) r3.xdpi)));
        x3.a r5 = x3.a(this.c, this.a);
        if (r5 == null) goto L7;
        r2.put("tl_cr", Integer.valueOf(r5.c()));
        r2.put("tr_cr", Integer.valueOf(r5.d()));
        r2.put("bl_cr", Integer.valueOf(r5.a()));
        r2.put("br_cr", Integer.valueOf(r5.b()));
    L7:
        r2.put("bt_ms", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        r2.put("tbalsi_ms", Long.valueOf(this.a.J() - k.j()));
        CollectionUtils.putBooleanIfValid("psase", Boolean.valueOf(th.e(this.c)), r2);
        CollectionUtils.putStringIfValid("process_name", zp.b(this.c), r2);
        CollectionUtils.putBooleanIfValid("is_main_process", zp.g(this.c), r2);
        PackageInfo r6 = this.c.getPackageManager().getPackageInfo("com.android.vending", 0);     // Catch: Throwable -> L10
        r2.put("ps_version", r6.versionName);     // Catch: Throwable -> L10
        r2.put("ps_version_code", Integer.valueOf(r6.versionCode));     // Catch: Throwable -> L10
    L11:
        a(r2);
        return r2;
    L10:
        r2.put("ps_version", "");
        r2.put("ps_version_code", -1);
        goto L11
    }

    private double z() {
        return Math.round((((double) TimeZone.getDefault().getOffset(new Date().getTime())) * 10.0d) / 3600000.0d) / 10.0d;
    }

    public Map A() {
        Map r0 = CollectionUtils.map(this.f);
        r0.put("first_install", Boolean.valueOf(this.a.z0()));
        r0.put("first_install_v2", Boolean.valueOf(!this.a.w0()));
        r0.put("test_ads", Boolean.valueOf(this.g));
        r0.put("muted", Boolean.valueOf(this.a.g0().isMuted()));
        if (((Boolean) this.a.a(oj.K3)).booleanValue() == false) goto L6;
        CollectionUtils.putStringIfValid("cuid", this.a.t0().c(), r0);
    L6:
        if (((Boolean) this.a.a(oj.N3)).booleanValue() == false) goto L9;
        r0.put("compass_random_token", this.a.p());
    L9:
        if (((Boolean) this.a.a(oj.P3)).booleanValue() == false) goto L12;
        r0.put("applovin_random_token", this.a.c0());
    L12:
        if (this.a.r0() == null) goto L16;
        String r1 = this.a.r0().getName();
        if (StringUtils.isValidString(r1) == false) goto L16;
        r0.put("user_segment_name", r1);
    L16:
        r0.putAll(q());
        if (this.a.b0() == null) goto L19;
        CollectionUtils.putJsonArrayIfValid("ps_topics", this.a.b0().a(), r0);
    L19:
        return r0;
    }

    public b B() {
        return (b) j.get();
    }

    protected String C() {
        String r2 = Base64.encodeToString(new JSONObject(E()).toString().getBytes(Charset.defaultCharset()), 2);
        if (((Boolean) this.a.a(oj.l5)).booleanValue() == true) goto L5;
        return r2;
    L5:
        return qi.b(r2, zp.a(this.a), qi.a.a(((Integer) this.a.a(oj.m5)).intValue()), this.a.d0(), this.a);
    }

    public String D() {
        ActivityManager r0 = (ActivityManager) this.c.getSystemService("activity");
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getDeviceConfigurationInfo().getGlEsVersion();
    }

    public Map F() {
        return CollectionUtils.map(this.f);
    }

    public Map G() {
        return CollectionUtils.map(this.d);
    }

    public boolean L() {
        return this.g;
    }

    public Map N() {
        if (this.a.g0().isLocationCollectionEnabled() == true) goto L6;
        return null;
    L6:
        if (((Boolean) this.a.a(oj.I4)).booleanValue() == true) goto L8;
        return null;
    L8:
        HashMap r0 = new HashMap();
        s r1 = this.a.K();
        boolean r2 = r1.e();
        r0.put("loc_services_enabled", Boolean.valueOf(r2));
        if (r2 == true) goto L11;
        return r0;
    L11:
        r0.put("loc_auth", Boolean.valueOf(r1.c()));
        if (r1.d() == false) goto L14;
        double r3 = r1.a();
        k r4 = this.a;
        oj r5 = oj.K4;
        r0.put("loc_lat", zp.a(r3, ((Integer) r4.a(r5)).intValue()));
        r0.put("loc_long", zp.a(r1.b(), ((Integer) this.a.a(r5)).intValue()));
    L14:
        return r0;
    }

    public void O() {
        sm r0 = this.a.l0();
        dm r1 = new dm(this.a, new a(this));
        sm.b r2 = sm.b.f;
        r0.a(r1, r2);
        this.a.l0().a(new kn(this.a, true, "setDeviceVolume", new n1(this)), r2);
    }

    public void P() {
        Object r0 = this.e;
        monitor-enter(r0);
        a(this.d);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public Map a(Map r6, boolean r7, boolean r8) {
        HashMap r0 = new HashMap(64);
        Map r9 = a(r7);
        Map r1 = A();
        Map r2 = j();
        Map r3 = N();
        Map r4 = this.a.k0();
        if (r8 == false) goto L15;
        r0.put("device_info", r9);
        r0.put("app_info", r1);
        if (r2 == null) goto L7;
        r0.put("connection_info", r2);
    L7:
        if (r6 == null) goto L9;
        r0.put("ad_info", r6);
    L9:
        if (r3 == null) goto L11;
        r0.put("location_info", r3);
    L11:
        if (r4 != null) goto L13;
    L26:
        r0.put("accept", "custom_size,launch_app,video");
        r0.put("format", "json");
        CollectionUtils.putStringIfValid("mediation_provider", this.a.Q(), r0);
        CollectionUtils.putStringIfValid("mediation_provider_v2", this.a.A(), r0);
        CollectionUtils.putStringIfValid("plugin_version", (String) this.a.a(oj.U3), r0);
        CollectionUtils.putLongIfValid("tssf_ms", Long.valueOf(this.a.o0()), r0);
        if (((Boolean) this.a.a(oj.j5)).booleanValue() == true) goto L29;
        r0.put("sdk_key", this.a.d0());
    L29:
        r0.putAll(e());
        if (((Boolean) this.a.a(oj.L4)).booleanValue() == false) goto L32;
        ba r10 = this.a.F();
        r0.put("li", Long.valueOf(r10.b(aa.e)));
        r0.put("si", Long.valueOf(r10.b(aa.h)));
        r0.put("mad", Long.valueOf(r10.b(aa.f)));
        r0.put("msad", Long.valueOf(r10.b(aa.i)));
        r0.put("pf", Long.valueOf(r10.b(aa.m)));
        r0.put("mpf", Long.valueOf(r10.b(aa.t)));
        r0.put("gpf", Long.valueOf(r10.b(aa.n)));
        r0.put("asoac", Long.valueOf(r10.b(aa.r)));
    L32:
        r0.put("rid", UUID.randomUUID().toString());
        return r0;
    L13:
        if (r4.isEmpty() == true) goto L26;
        r0.put("targeting_data", r4);
        goto L26
    L15:
        r0.putAll(r9);
        r0.putAll(r1);
        if (r2 == null) goto L18;
        r0.putAll(r2);
    L18:
        if (r6 == null) goto L20;
        r0.putAll(r6);
    L20:
        if (r3 == null) goto L22;
        r0.putAll(r3);
    L22:
        if (r4 == null) goto L26;
        if (r4.isEmpty() == true) goto L26;
        r0.putAll(r4);
        goto L26
    }

    public Map a(boolean r3) {
        Object r0 = this.e;
        monitor-enter(r0);
        Map r1 = CollectionUtils.map(this.d);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return a(r1, r3);
    L8:
        th = move-exception;
        throw th;
    }

    protected void a(final AppLovinBidTokenCollectionListener r6) {
        Boolean r0 = (Boolean) this.a.a(oj.V3);
        this.a.l0().a(new kn(this.a, r0.booleanValue(), "DataCollector", new o1(this, r6)), sm.b.a);
    }

    public Map e() {
        HashMap r0 = new HashMap();
        r0.put("sc", this.a.a(oj.q));
        r0.put("sc2", this.a.a(oj.r));
        r0.put("sc3", this.a.a(oj.s));
        r0.put("server_installed_at", this.a.a(oj.t));
        CollectionUtils.putStringIfValid("persisted_data", (String) this.a.a(qj.H), r0);
        return r0;
    }

    public com.applovin.impl.l0.a f() {
        com.applovin.impl.l0.a r0 = com.applovin.impl.l0.b(this.c);
        if (r0 != null) goto L7;
        return new com.applovin.impl.l0.a();
    L7:
        if (((Boolean) this.a.a(oj.I3)).booleanValue() == true) goto L9;
        r0 = new com.applovin.impl.l0.a();
    L15:
        String r2 = null;
        if (this.a.C0().get() == false) goto L19;
        List<String> r1 = this.a.g0().getTestDeviceAdvertisingIds();
    L22:
        if (r1 == null) goto L32;
        String r3 = r0.a();
        if (StringUtils.isValidString(r3) == false) goto L26;
        this.g = r1.contains(r3);
    L26:
        b r4 = B();
        if (r4 == null) goto L30;
        r2 = r4.a;
    L30:
        if (StringUtils.isValidString(r2) == false) goto L34;
        boolean r5 = r1.contains(r2) | this.g;
    L33:
        this.g = r5;
    L34:
        return r0;
    L32:
        r5 = false;
        goto L33
    L19:
        if (this.a.I() == null) goto L21;
        r1 = this.a.I().getTestDeviceAdvertisingIds();
        goto L22
    L21:
        r1 = null;
        goto L22
    L9:
        if (r0.c() == true) goto L11;
    L13:
        i.set(r0);
        goto L15
    L11:
        if (((Boolean) this.a.a(oj.H3)).booleanValue() == true) goto L13;
        r0.a("");
        goto L13
    }

    public Map j() {
        b4.d r0 = this.a.r().a();
        if (r0 != null) goto L6;
        return null;
    L6:
        HashMap r1 = new HashMap(4);
        r1.put("lrm_ts_ms", String.valueOf(r0.c()));
        r1.put("lrm_url", r0.d());
        r1.put("lrm_ct_ms", String.valueOf(r0.a()));
        r1.put("lrm_rs", String.valueOf(r0.b()));
        return r1;
    }

    public Map l() {
        return a(false);
    }

    public String v() {
        if (AppLovinSdkUtils.isFireOS(this.c) == false) goto L5;
        return "fireos";
    L5:
        return "android";
    }
}
