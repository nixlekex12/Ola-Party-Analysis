package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.content.f;
import com.android.billingclient.api.i1;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.a;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.google.android.gms.common.ConnectionResult;
import com.huawei.hms.android.HwBuildEx;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class mnm implements IP.pvs, sUS {
    private static boolean Mxy;
    public static String icD;
    public static String pvs;
    private static final qh rCZ = null;
    private static final String sUS = null;
    private static final com.bytedance.sdk.component.so.so so = null;
    static final ConcurrentHashMap<String, Integer> vG = null;
    private static final ConcurrentLinkedQueue<bNS.pvs> zM = null;
    private NB.icD<JSONObject> CvL;
    private volatile boolean IP;
    final NB.icD<ConcurrentHashMap<String, Integer>> Jd;
    private final AtomicBoolean Ju;
    NB.icD<com.bytedance.sdk.openadsdk.icD.pvs.IP> NB;
    private final BroadcastReceiver OT;
    private final Wyp Wyp;
    private final NB.icD<Map<String, Integer>> ZhG;
    private boolean bNS;
    private boolean cR;
    private final NB.icD<Set<String>> dX;
    private final Set<String> dyT;
    private final Ju kj;
    private int mnm;
    private final Runnable ny;
    private final com.bytedance.sdk.openadsdk.core.settings.pvs qh;
    private Mxy uc;
    private int vA;
    private Set<String> yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.mnm$11, reason: invalid class name */
    class AnonymousClass11 extends BroadcastReceiver {
        private final Runnable icD;
        final /* synthetic */ mnm pvs;

        AnonymousClass11(mnm r1) {
            this.pvs = r1;
            this.icD = new AnonymousClass1(this);
        }

        static /* synthetic */ Runnable pvs(AnonymousClass11 r0) {
            return r0.icD;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, final Intent r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            final String r0 = "setting_receiver";
            ae.icD(new AnonymousClass2(this, r0, r3));
        }
    }

    private static final class pvs {
        static final mnm pvs = null;

        static {
            pvs = new mnm(null);
        }
    }

    static {
        sUS = jlb.IP();
        final String r1 = "TemplateReInitTask";
        so = new AnonymousClass1(r1);
        pvs = "";
        icD = "IABTCF_TCString";
        Mxy = false;
        zM = new ConcurrentLinkedQueue();
        rCZ = new qh();
        vG = new ConcurrentHashMap();
    }

    private mnm() {
        this.yiw = Collections.synchronizedSet(new HashSet());
        this.Wyp = new Wyp();
        this.qh = new com.bytedance.sdk.openadsdk.core.settings.pvs();
        this.kj = new Ju(new AnonymousClass6(this));
        this.Ju = new AtomicBoolean(false);
        this.IP = false;
        this.bNS = false;
        this.mnm = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.vA = 10;
        AnonymousClass11 r0 = new AnonymousClass11(this);
        this.OT = r0;
        this.ny = new AnonymousClass12(this);
        this.Jd = new AnonymousClass13(this);
        this.ZhG = new AnonymousClass2(this);
        this.dyT = new HashSet();
        this.dX = new AnonymousClass3(this);
        this.CvL = new AnonymousClass4(this);
        this.NB = new AnonymousClass5(this);
        Context r1 = com.bytedance.sdk.openadsdk.core.mnm.pvs();     // Catch: Exception -> L9
        IntentFilter r2 = new IntentFilter();     // Catch: Exception -> L9
        r2.addAction("_dataChanged");     // Catch: Exception -> L9
        if (Build.VERSION.SDK_INT < 33) goto L7;
        i1.a(r1, r0, r2, 4);     // Catch: Exception -> L9
        return;
    L7:
        r1.registerReceiver(r0, r2);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.SdkSettings", "", e);
    }

    /* synthetic */ mnm(AnonymousClass1 r1) {
        this();
    }

    public static boolean BiC() {
        return Mxy;
    }

    static /* synthetic */ ConcurrentLinkedQueue Irm() {
        return zM;
    }

    @Nullable
    private static SharedPreferences Jd(Context r0) {
        return PreferenceManager.getDefaultSharedPreferences(r0);
    L4:
        return null;
    }

    private String LEC() {
        return this.kj.pvs("force_language", "");
    }

    private long LHy() {
        long r0 = this.kj.pvs("req_inter_min", 600000);
        if (r0 >= 0) goto L5;
        return 600000;
    L5:
        if (r0 <= 86400000) goto L8;
        return 600000;
    L8:
        return r0;
    }

    public static sUS Lxj() {
        if (com.bytedance.sdk.openadsdk.core.mnm.pvs() != null) goto L7;
        IllegalStateException r0 = new IllegalStateException("context is null");
        Log.e("Pangle", "context is null", r0);
        ApmHelper.reportCustomError("context is null", "context is null", r0);
        return rCZ;
    L7:
        return pvs.pvs;
    }

    private Set<String> MA() {
        return (Set) this.kj.pvs("perf_con_applog_send", this.dyT, this.dX);
    }

    public static int icD(Context r3) {
        if (r3 == null) goto L14;
        SharedPreferences r4 = Jd(r3);
        if (r4 == null) goto L16;
        int r0 = r4.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE);
        int r2 = r4.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE);
        if (r0 != Integer.MIN_VALUE) goto L10;
        if (r2 != Integer.MIN_VALUE) goto L10;
        boolean r1 = false;
    L11:
        if (r1 == true) goto L13;
        return -2;
    L13:
        return r4.getInt("IABTCF_gdprApplies", -1);
    L10:
        r1 = true;
        goto L11
    L16:
        return -2;
    L14:
        return -2;
    }

    static /* synthetic */ int icD(mnm r0, int r1) {
        r0.mnm = r1;
        return r1;
    }

    private static void icD(int r3, boolean r4) {
        Context r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        if (r0 == null) goto L9;
        Intent r1 = new Intent();     // Catch: Throwable -> L6
        r1.setPackage(r0.getPackageName());     // Catch: Throwable -> L6
        r1.setAction("_tryFetRemoDat");     // Catch: Throwable -> L6
        r1.putExtra("_force", r4);     // Catch: Throwable -> L6
        r1.putExtra("_source", r3);     // Catch: Throwable -> L6
        r0.sendBroadcast(r1);     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    static /* synthetic */ boolean icD(boolean r0) {
        Mxy = r0;
        return r0;
    }

    public static void nS() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L5;
        return;
    L5:
        Context r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        if (r0 == null) goto L14;
        Intent r1 = new Intent();     // Catch: Throwable -> L9
        r1.setPackage(r0.getPackageName());     // Catch: Throwable -> L9
        r1.setAction("_dataChanged");     // Catch: Throwable -> L9
        r0.sendBroadcast(r1);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.SdkSettings", "", th);
        return;
    }

    static /* synthetic */ int pvs(mnm r0, int r1) {
        r0.vA = r1;
        return r1;
    }

    static /* synthetic */ Ju pvs(mnm r0) {
        return r0.kj;
    }

    public static void pvs(bNS.pvs r2) {
        ConcurrentLinkedQueue<bNS.pvs> r0 = zM;
        if (r0.contains(r2) == true) goto L6;
        r0.add(r2);
        return;
    }

    static /* synthetic */ String qVe() {
        return sUS;
    }

    private static int vG(boolean r0) {
        if (r0 == false) goto L5;
        return 20;
    L5:
        return 5;
    }

    public static String vG(Context r2) {
        if (r2 == null) goto L8;
        SharedPreferences r3 = Jd(r2);
        if (r3 == null) goto L8;
        return r3.getString(icD, "");
    L8:
        return "";
    }

    private long wr() {
        return this.kj.pvs("last_req_time", 0);
    }

    private int xa() {
        return this.kj.pvs("coppa", -99);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean ABo() {
        if (this.kj.pvs("bus_con_url_check", 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int AEt() {
        return this.kj.pvs("perf_con_drawable_code", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean Ayu() {
        if (this.kj.pvs("perf_con_apm_native", Integer.MAX_VALUE) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean BSi() {
        if (this.kj.pvs("privacy_debug_unlock", 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public JSONObject Ca() {
        return (JSONObject) this.kj.pvs("video_cache_config", null, NB.pvs);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean CjQ() {
        return this.kj.pvs("bus_con_dislike_report_raw", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String CvL() {
        return this.kj.pvs("playableLoadH5Url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean CvL(String r2) {
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().Gp(r2).bNS != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int Cwg() {
        int r0 = this.kj.pvs("perf_con_webview_preload_cache_v3", 0);
        if (r0 >= 0) goto L6;
        return 0;
    L6:
        if (r0 <= 5) goto L8;
        return 5;
    L8:
        int r1 = qd();
        if (r0 <= r1) goto L11;
        return r1;
    L11:
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int EFw() {
        int r0 = this.kj.pvs("bus_con_auto_click_delay", 3000);
        if (r0 > 0) goto L6;
        return 3000;
    L6:
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String FFl() {
        return this.kj.pvs("bus_con_express_host", "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public JSONObject FN() {
        return (JSONObject) this.kj.pvs("perf_con_thread_pool_config", new JSONObject(), this.CvL);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public Set<String> GcG() {
        return (Set) this.kj.pvs("perf_con_drop2rt_skip_label_list", Collections.emptySet(), NB.icD);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int Gp() {
        int r0 = this.kj.pvs("fetch_tpl_timeout_ctrl", 3000);
        if (r0 > 0) goto L6;
        return 3000;
    L6:
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    @NonNull
    public icD Gp(String r1) {
        return vG.pvs(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean HWd() {
        if (com.bytedance.sdk.component.adexpress.Jd.icD.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()) == true) goto L6;
        return false;
    L6:
        return this.kj.pvs("support_rtl", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public Set<String> IP() {
        return MA();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean IP(String r2) {
        if (Ju(r2) != 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int Jd() {
        return this.kj.pvs("max_tpl_cnts", 100);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public void Jd(@TTSdkSettings.FETCH_REQUEST_SOURCE int r2) {
        pvs(r2, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean Jd(String r1) {
        return Gp(r1).ae;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int Ju(String r1) {
        return Gp(String.valueOf(r1)).so;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean Ju() {
        if (this.kj.pvs("support_mem_dynamic", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean MY() {
        if (this.kj.pvs("perf_con_adlog_turn_off_retry_stats", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean Mnp() {
        if (this.kj.pvs("bus_con_rewardedfull_link", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int Mxy(String r1) {
        if (r1 != null) goto L6;
        return ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
    L6:
        return Gp(r1).mnm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean Mxy() {
        if (this.kj.pvs("support_tnc", 1) != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        return true;
    L8:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    @Nullable
    public JSONObject NB() {
        return (JSONObject) this.kj.pvs("digest", null, NB.pvs);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean NB(String r4) {
        int r5 = Gp(r4).NB;
        if (r5 == 1) goto L12;
        if (r5 == 2) goto L8;
        return false;
    L8:
        if (com.bytedance.sdk.component.utils.mnm.vG(com.bytedance.sdk.openadsdk.core.mnm.pvs()) == 0) goto L10;
        return true;
    L10:
        return false;
    L12:
        return com.bytedance.sdk.component.utils.mnm.Jd(com.bytedance.sdk.openadsdk.core.mnm.pvs());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int OT(String r1) {
        return Gp(r1).CvL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    @NonNull
    public Mxy OT() {
        Mxy r0 = this.uc;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Mxy r1 = (Mxy) this.Wyp.pvs("mediation_init_conf", Mxy.pvs, new AnonymousClass9(this));
        this.uc = r1;
        return r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean Oa() {
        if (this.kj.pvs("perf_con_is_new_net_thread", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String OhP() {
        return this.kj.pvs("dc", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean OyE() {
        if (this.kj.pvs("global_rate", 1.0f) != 1.0f) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String Pj() {
        return this.kj.pvs("ads_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean RGX() {
        if (this.kj.pvs("bus_con_video_keep_screen_on", 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int RKd() {
        return this.kj.pvs("perf_con_close_button_delay_check_time", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int SE() {
        return this.kj.pvs("vbtt", 5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int SJ() {
        return this.kj.pvs("bus_con_arbitrage_loading_timeout", HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String Tdd() {
        return this.kj.pvs("bus_con_check_clz", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int UYh() {
        int r0 = this.kj.pvs("bus_con_token_thread_count", 4);
        if (r0 > 0) goto L5;
        return 4;
    L5:
        if (r0 <= 30) goto L8;
        return 4;
    L8:
        return r0;
    }

    void VVr() {
        if (IP.pvs() == true) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.core.Ju.icD().removeCallbacks(this.ny);
        long r0 = LHy();
        com.bytedance.sdk.openadsdk.core.Ju.icD().postDelayed(this.ny, r0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean Wby() {
        if (this.kj.pvs("perf_con_adlog_turn_off_retry_ad", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int Wyp(String r1) {
        return Gp(r1).qh;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String Wyp() {
        return this.kj.pvs("ab_test_version", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int Ye() {
        return this.kj.pvs("bus_con_send_log_type", 1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public long ZhG() {
        return this.kj.pvs("duration", 10000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean ZhG(String r1) {
        return Gp(r1).gA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public void Zm() {
        this.bNS = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean ZsW() {
        if (this.kj.pvs("bus_con_sec_type", Integer.MAX_VALUE) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int ae() {
        int r0 = this.kj.pvs("fetch_tpl_second", 0);
        if (r0 > 0) goto L6;
        return 0;
    L6:
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean ae(@NonNull String r5) {
        Set r0 = (Set) this.kj.pvs("privacy_fields_allowed", Collections.emptySet(), NB.icD);
        if (r0.isEmpty() == false) goto L19;
        int r1 = jlb.mnm();
        if (r1 != 1) goto L7;
    L17:
        return true;
    L7:
        if (r1 == 2) goto L12;
        if (r1 == 3) goto L12;
        return false;
    L12:
        if ("mcc".equals(r5) == true) goto L17;
        if ("mnc".equals(r5) == true) goto L17;
        return false;
    L19:
        return r0.contains(r5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int bNS() {
        MA();
        return this.vA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int bNS(String r1) {
        return Gp(r1).Wyp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int cGU() {
        return this.kj.pvs("blank_detect_rate", 30);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public JSONObject cR(String r5) {
        JSONObject r1 = null;
        JSONObject r2 = new JSONObject(this.kj.pvs("core_settings", ""));     // Catch: JSONException -> L8
        r2.put("ad_slot_setting", Gp(r5).ea);     // Catch: JSONException -> L6
        return r2;
    L6:
        e = e;
        r1 = r2;
    L9:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.SdkSettings", new Object[]{"getCoreSettingJsonObj", e.getMessage()});
        return r1;
    L8:
        e = e;
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean cR() {
        return this.kj.pvs("support_gzip", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String cRf() {
        return this.kj.pvs("app_log_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean cnN() {
        return this.IP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int dX(String r1) {
        return Gp(r1).dx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public yiw dX() {
        return (yiw) this.kj.pvs("insert_js_config", yiw.pvs, new AnonymousClass10(this));
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean dx() {
        return this.kj.icD();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int dyT() {
        return this.kj.pvs("max", 50);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean dyT(String r1) {
        return Gp(r1).jlb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean ea() {
        int r0 = this.qh.pvs("perf_con_apm", 100);
        if (r0 != 0) goto L6;
        return false;
    L6:
        if (r0 < 0) goto L13;
        if (r0 >= 100) goto L13;
        if (r0 <= ((int) (Math.random() * 100.0d))) goto L12;
        return true;
    L12:
        return false;
    L13:
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean elv() {
        return this.kj.pvs("bus_con_adshow_check_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int gA(String r5) {
        Map r0 = (Map) this.kj.pvs("perf_con_applog_rate", null, this.ZhG);
        if (r0 == null) goto L12;
        Integer r6 = (Integer) r0.get(r5);
        if (r6 == null) goto L12;
        if (r6.intValue() < 0) goto L12;
        if (r6.intValue() > 100) goto L12;
        return r6.intValue();
    L12:
        return 100;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public void gA() {
        String r0 = LEC();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        if (r0.equals("zh-Hant") == false) goto L7;
        com.bytedance.sdk.component.utils.Wyp.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs(), "zh", "tw");
    L13:
        TTAdDislikeToast.pvs();     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.SdkSettings", th.getMessage());
        return;
    L7:
        com.bytedance.sdk.component.utils.Wyp.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs(), r0, null);
        goto L13
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String gSd() {
        return this.kj.pvs("policy_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int icD(int r1) {
        return Gp(String.valueOf(r1)).icD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int icD(String r5) {
        Map r0 = (Map) this.kj.pvs("perf_con_stats_rate", vG, this.Jd);
        if (r0 == null) goto L12;
        Integer r6 = (Integer) r0.get(r5);
        if (r6 == null) goto L12;
        if (r6.intValue() < 0) goto L12;
        if (r6.intValue() > 100) goto L12;
        return r6.intValue();
    L12:
        return 100;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    @WorkerThread
    public synchronized void icD() {
        monitor-enter(this);
        SystemClock.elapsedRealtime();     // Catch: Throwable -> L12
        if (this.IP == true) goto L6;
        boolean r0 = true;
    L7:
        this.Wyp.pvs(this.IP);     // Catch: Throwable -> L12
        this.qh.pvs(this.IP);     // Catch: Throwable -> L12
        this.kj.pvs(this.IP);     // Catch: Throwable -> L12
        vG.pvs(r0);     // Catch: Throwable -> L12
        com.bytedance.sdk.openadsdk.core.so.icD().Jd(xa());     // Catch: Throwable -> L12
        this.IP = true;     // Catch: Throwable -> L12
        SystemClock.elapsedRealtime();     // Catch: Throwable -> L12
        if (r0 == false) goto L10;
        com.bytedance.sdk.openadsdk.core.Ju.icD().postDelayed(new AnonymousClass7(this), 1000);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L6:
        r0 = false;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public void icD(JSONObject r3, NB.pvs r4) {
        if (r3.has("is_gdpr_user") == true) goto L5;
        return;
    L5:
        int r1 = -1;
        int r5 = r3.optInt("is_gdpr_user", -1);
        if (r5 != (-1)) goto L8;
    L11:
        r1 = r5;
    L12:
        r4.pvs("isGdprUser", r1);
        return;
    L8:
        if (r5 == 1) goto L11;
        if (r5 == 0) goto L11;
        goto L11
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public float ig() {
        return this.kj.pvs("bus_con_arbitrage_loading_alpha", 1.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int jhZ() {
        return this.kj.pvs("isGdprUser", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int jlb() {
        return this.kj.pvs("disable_rotate_banner_on_dislike", Integer.MAX_VALUE);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean joF() {
        if (this.kj.pvs("read_video_from_cache", 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int kj() {
        return this.kj.pvs("splash_video_load_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean kj(String r1) {
        if (Gp(r1).ny == null) goto L6;
        return true;
    L6:
        return false;
    L11:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean mRq() {
        return this.kj.pvs("bus_con_collect_arbitrage", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int mnm() {
        MA();
        return this.mnm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean mnm(String r1) {
        if (Gp(r1).OT != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String[] neB() {
        Set<String> r1 = this.yiw;     // Catch: Throwable -> L21
        if (r1 != null) goto L6;
    L7:
        JSONArray r2 = new JSONArray(this.kj.pvs("gecko_hosts", null));     // Catch: Throwable -> L21
        if (r2.length() == 0) goto L13;
        int r3 = 0;
    L11:
        if (r3 >= r2.length()) goto L13;
        this.yiw.add(r2.getString(r3));     // Catch: Throwable -> L21
        r3 = r3 + 1;     // Catch: Throwable -> L21
    L13:
        Set<String> r4 = Ju.pvs(this.yiw);     // Catch: Throwable -> L21
        this.yiw = r4;     // Catch: Throwable -> L21
        if (r4 == null) goto L20;
        if (r4.size() == 0) goto L20;
    L18:
        return (String[]) this.yiw.toArray(new String[0]);
    L6:
        if (r1.size() != 0) goto L18;
    L20:
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int ny(String r1) {
        return Gp(r1).Gp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean ny() {
        if (this.kj.pvs("landingpage_new_style", -1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String od() {
        return this.kj.pvs("dyn_draw_engine_url", sUS);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String pR() {
        return this.kj.pvs("dual_event_url", null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int pvs(int r1) {
        return Gp(String.valueOf(r1)).Pj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int pvs(String r2) {
        if (r2 != null) goto L6;
        return 0;
    L6:
        return com.bytedance.sdk.openadsdk.core.mnm.Jd().Gp(r2).zM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int pvs(String r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = Gp(r2).dyT;
        if (r4 == (-1)) goto L9;
        return r4;
    L9:
        return vG(r3);
    L4:
        return vG(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public void pvs() {
        vG.pvs();     // Catch: Throwable -> L17
        this.kj.vG();     // Catch: Throwable -> L17
        this.Wyp.vG();     // Catch: Throwable -> L17
        this.qh.vG();     // Catch: Throwable -> L17
        Context r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs();     // Catch: Throwable -> L17
        int r1 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L17
        if (r1 < 24) goto L6;
        File r4 = new File(f.a(r0), "shared_prefs");     // Catch: Throwable -> L17
    L7:
        File r2 = new File(r4, "tt_sdk_settings.xml");     // Catch: Throwable -> L17
        if (r2.exists() == true) goto L10;
        return;
    L10:
        if (r2.isFile() == false) goto L20;
        String r5 = r2.getName().replace(".xml", "");     // Catch: Throwable -> L17
        if (r1 < 24) goto L15;
        a.a(r0, r5);     // Catch: Throwable -> L17
        return;
    L15:
        r0.getSharedPreferences(r5, 0).edit().clear().apply();     // Catch: Throwable -> L17
        com.bytedance.sdk.component.utils.sUS.vG(r2);     // Catch: Throwable -> L17
        return;
    L20:
        return;
    L6:
        r4 = new File(r0.getDatabasePath("1").getParentFile().getParentFile(), "shared_prefs");     // Catch: Throwable -> L17
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public void pvs(@TTSdkSettings.FETCH_REQUEST_SOURCE int r11, boolean r12) {
        if (com.bytedance.sdk.openadsdk.core.Ju.NB() == true) goto L33;
        if (r11 == 1) goto L33;
        if (r11 == 2) goto L33;
        if (r12 == false) goto L34;
        this.cR = true;
        return;
    L34:
        return;
    L33:
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.so.icD().Jd()) == false) goto L13;
        return;
    L13:
        if (this.cR == false) goto L17;
        this.cR = false;     // Catch: Throwable -> L32
        if (r12 == true) goto L17;
        r12 = true;
    L17:
        long r4 = wr();     // Catch: Throwable -> L32
        long r6 = System.currentTimeMillis();     // Catch: Throwable -> L32
        long r8 = LHy();     // Catch: Throwable -> L32
        long r7 = r6 - r4;     // Catch: Throwable -> L32
        if (r12 == true) goto L24;
        if (r7 >= r8) goto L24;
        com.bytedance.sdk.openadsdk.core.sUS.pvs.pvs();     // Catch: Throwable -> L32
        return;
    L24:
        if (IP.pvs() == true) goto L28;
        icD(r11, r12);     // Catch: Throwable -> L32
        return;
    L28:
        if (this.Ju.compareAndSet(false, true) == true) goto L30;
        return;
    L30:
        ae.icD(new IP(this, this.kj, new NB[]{this.Wyp, this.qh}));     // Catch: Throwable -> L32
        com.bytedance.sdk.openadsdk.core.Ju.icD().removeCallbacks(this.ny);     // Catch: Throwable -> L32
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public void pvs(long r3) {
        this.kj.pvs().pvs("last_req_time", r3).pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public void pvs(Context r4) {
        IntentFilter r0 = new IntentFilter();
        r0.addAction("_tryFetRemoDat");
    L8:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.SdkSettings", "", e);
    L11:
        if (cnN() == false) goto L17;
        Jd(1);
        VVr();
        return;
    L17:
        return;
    L4:
        if (Build.VERSION.SDK_INT < 33) goto L6;
        i1.a(r4, this.OT, r0, 4);     // Catch: Exception -> L8
    L14:
        goto L11
    L6:
        r4.registerReceiver(this.OT, r0);     // Catch: Exception -> L8
        goto L14
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public void pvs(JSONObject r6, NB.pvs r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.has("dyn_draw_engine_url") == false) goto L16;
        Ju r1 = this.kj;
        String r2 = sUS;
        String r3 = r1.pvs("dyn_draw_engine_url", r2);
        final String r8 = r6.optString("dyn_draw_engine_url", r2);
        if (TextUtils.isEmpty(r3) == false) goto L9;
    L13:
        r7.pvs("dyn_draw_engine_url", r8);
        return;
    L9:
        if (TextUtils.isEmpty(r8) == true) goto L13;
        if (r8.equals(r3) == true) goto L13;
        com.bytedance.sdk.openadsdk.core.Ju.icD().postDelayed(new AnonymousClass8(this, r8), 5000);
        goto L13
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.IP.pvs
    public void pvs(boolean r3) {
        this.Ju.set(false);
        VVr();
        if (r3 == false) goto L6;
        nS();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean pvs(PangleEncryptConstant.CryptDataScene r3) {
        if (r3 != PangleEncryptConstant.CryptDataScene.GET_ADS) goto L5;
    L13:
        Ju r4 = this.kj;
        String r0 = "perf_con_crypt_V4_get_ad";
    L11:
        return r4.pvs(r0, false);
    L5:
        if (r3 == PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN) goto L13;
        if (r3 != PangleEncryptConstant.CryptDataScene.APP_LOG) goto L12;
        r4 = this.kj;
        r0 = "perf_con_crypt_V4_applog";
        goto L11
    L12:
        r4 = this.kj;
        r0 = "perf_con_crypt_V4";
        goto L11
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int qD() {
        return this.kj.pvs("ivrv_downward", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int qd() {
        int r0 = this.kj.pvs("perf_con_webview_cache_count_v3", 0);
        if (r0 >= 0) goto L5;
        return 0;
    L5:
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int qh() {
        return this.kj.pvs("load_callback_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int qh(String r1) {
        return Gp(r1).kj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int rCZ(String r1) {
        return Gp(r1).dX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String rCZ() {
        return this.kj.pvs("ab_test_param", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int rW() {
        int r0 = this.kj.pvs("perf_con_webview_preload_cache", 0);
        if (r0 >= 0) goto L6;
        return 0;
    L6:
        if (r0 <= 5) goto L8;
        return 5;
    L8:
        int r1 = thO();
        if (r0 <= r1) goto L11;
        return r1;
    L11:
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public long rcB() {
        long r0 = this.kj.pvs("bus_con_tnc_interval", 600000);
        if (r0 < 10000) goto L5;
        return r0;
    L5:
        return 10000;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String sP() {
        return this.qh.pvs("apm_url", "pangolin16.sgsnssdk.com");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public com.bytedance.sdk.openadsdk.icD.pvs.IP sR() {
        return (com.bytedance.sdk.openadsdk.icD.pvs.IP) this.kj.pvs("perf_con_track_url_strategy", com.bytedance.sdk.openadsdk.icD.pvs.IP.pvs, this.NB);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public long sUS() {
        return this.kj.pvs("data_time", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean sUS(String r2) {
        if (Gp(r2).yiw != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean so() {
        if (this.kj.pvs("if_both_open", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean so(String r2) {
        if (r2 != null) goto L6;
        return true;
    L6:
        if (Gp(r2).IP != 1) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int sq() {
        int r0 = this.kj.pvs("privacy_personalized_ad", Integer.MAX_VALUE);
        if (r0 == Integer.MAX_VALUE) goto L5;
        return r0;
    L5:
        int r1 = jlb.mnm();
        if (r1 == 1) goto L13;
        if (r1 == 2) goto L13;
        if (r1 == 3) goto L12;
        return 0;
    L12:
        return 1;
    L13:
        return 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public long tCd() {
        return this.kj.pvs("perf_con_adlog_expire_time", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int tQ() {
        return this.kj.pvs("perf_con_thread_stack_size", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int thO() {
        int r0 = this.kj.pvs("perf_con_webview_cache_count", 0);
        if (r0 >= 0) goto L5;
        return 0;
    L5:
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int uc() {
        return this.kj.pvs("loadedCallbackOpportunity", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean uc(String r1) {
        return Gp(r1).rCZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean vA() {
        return this.kj.pvs("allow_blind_mode_request_ad", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean vA(String r3) {
        if (r3 != null) goto L6;
        return true;
    L6:
        if (DeviceUtils.so(com.bytedance.sdk.openadsdk.core.mnm.pvs()) != 0) goto L9;
        return true;
    L9:
        if (Gp(r3).Ju != 1) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int vG(int r1) {
        return Gp(String.valueOf(r1)).Mxy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public String vG() {
        return this.kj.pvs("aes_key", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean vG(String r2) {
        if (Gp(r2).vG != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean wjr() {
        if (this.kj.pvs("perf_con_use_new_thread_pool", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean yWX() {
        int r0 = this.kj.pvs("privacy_ad_enable", Integer.MAX_VALUE);
        if (r0 != 1) goto L6;
        return true;
    L6:
        if (r0 != 0) goto L8;
        return false;
    L8:
        int r1 = jlb.mnm();
        if (r1 != 1) goto L11;
    L15:
        return true;
    L11:
        if (r1 == 2) goto L15;
        if (r1 == 3) goto L15;
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int yhq() {
        return this.kj.pvs("bus_con_behavior_count", 300);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int yiw(String r1) {
        return Gp(r1).cR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public void yiw() {
        this.kj.pvs().pvs("tt_sdk_settings").pvs("ab_test_param").pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public int zM(String r1) {
        return Gp(r1).uc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.sUS
    public boolean zM() {
        return this.kj.pvs("ad_revenue_enable", false);
    }
}
