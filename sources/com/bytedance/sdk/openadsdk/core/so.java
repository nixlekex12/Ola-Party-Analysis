package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public class so {
    public static final Set<String> icD = null;
    public static kj pvs;
    private static boolean vA;
    private Integer IP;

    @NonNull
    private String Jd;
    private Bitmap Ju;

    @Nullable
    private String Mxy;

    @NonNull
    private String NB;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs> OT;
    private int Wyp;
    private Integer bNS;
    private int cR;
    private boolean kj;
    private Integer mnm;
    private boolean qh;
    private com.bytedance.sdk.openadsdk.core.video.icD.vG rCZ;
    private int sUS;

    @Nullable
    private String so;
    private String uc;
    private boolean vG;
    private boolean yiw;
    private boolean zM;

    private static class pvs {
        private static final so pvs = null;

        static {
            pvs = new so(null);
        }

        static /* synthetic */ so pvs() {
            return pvs;
        }
    }

    static {
        icD = new AnonymousClass1();
    }

    private so() {
        this.qh = true;
        com.bykv.vk.openvk.component.video.api.sUS.pvs.pvs(mnm.pvs());     // Catch: Throwable -> L5
        return;
    }

    /* synthetic */ so(AnonymousClass1 r1) {
        this();
    }

    public static boolean NB(String r1) {
        if (com.bytedance.sdk.openadsdk.utils.OT.pvs == true) goto L5;
        return false;
    L5:
        if (r1.contains("sp_full_screen_video") == false) goto L7;
        return false;
    L7:
        if (r1.contains("sp_reward_video") == false) goto L9;
        return false;
    L9:
        if (r1.contains("tt_openad") == false) goto L11;
        return false;
    L11:
        if (r1.contains("pag_sp_bad_par") == true) goto L20;
        return true;
    L20:
        return false;
    }

    public static boolean OT() {
        return vA;
    }

    @NonNull
    public static so icD() {
        return pvs.pvs();
    }

    static /* synthetic */ void icD(so r0, Integer r1, int r2) {
        r0.icD(r1, r2);
    }

    private void icD(Integer r5, int r6) {
        if (r5 == null) goto L5;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "tt_gdpr", Integer.valueOf(r6));
        com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().pvs(4, true);
        return;
    L5:
        if (com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "tt_gdpr", -1) == r6) goto L10;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "tt_gdpr", Integer.valueOf(r6));
        com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().pvs(4, true);
        return;
    }

    public static void ny() {
        if (Build.VERSION.SDK_INT == 26) goto L5;
        return;
    L5:
        if ("MI 6".equals(Build.MODEL) == false) goto L9;
        vA = true;
        return;
    }

    private String pvs(Context r3) {
        PackageManager r0 = r3.getApplicationContext().getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L4
        return (String) r0.getApplicationLabel(r0.getApplicationInfo(r3.getPackageName(), TJ.FLAG_FORCESSE3));
    L4:
        return "";
    }

    public static String pvs(String r6, long r7) {
        if (TextUtils.isEmpty(r6) == false) goto L15;
        return null;
    L15:
        JSONObject r8 = so(r6);     // Catch: JSONException -> L12
        if (r8 != null) goto L8;
        return null;
    L8:
        long r2 = r8.getLong(CrashHianalyticsData.TIME);     // Catch: JSONException -> L12
        if ((System.currentTimeMillis() - r2) > r7) goto L14;
        return r8.getString("value");
    L14:
        return null;
    L12:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.GlobalInfo", e.getMessage());
        goto L14
    }

    public static void pvs(kj r0) {
        pvs = r0;
    }

    static /* synthetic */ void pvs(so r0, Integer r1, int r2) {
        r0.pvs(r1, r2);
    }

    private void pvs(Integer r5, int r6) {
        if (r5 == null) goto L5;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "sdk_coppa", Integer.valueOf(r6));
        com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().pvs(3, true);
        return;
    L5:
        if (com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "sdk_coppa", -1) == r6) goto L10;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "sdk_coppa", Integer.valueOf(r6));
        com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().pvs(3, true);
        return;
    }

    public static void pvs(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L15;
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L9
        r0.put("value", r4);     // Catch: JSONException -> L9
        r0.put(CrashHianalyticsData.TIME, System.currentTimeMillis());     // Catch: JSONException -> L9
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_file", r3, r0.toString());     // Catch: JSONException -> L9
        return;
    L9:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.GlobalInfo", e.getMessage());
        return;
    }

    private static void sUS(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        kj r3 = pvs;
        if (r3 == null) goto L7;
        r3.fail(4000, "appid cannot be empty");
    L7:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.GlobalInfo", "appid cannot be empty");
    }

    private static JSONObject so(String r2) {
        String r3 = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("sp_global_file", r2, null);
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return null;
    L10:
        return new JSONObject(r3);
    L7:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.GlobalInfo", e.getMessage());
        return null;
    }

    static /* synthetic */ void vG(so r0, Integer r1, int r2) {
        r0.vG(r1, r2);
    }

    private void vG(Integer r5, int r6) {
        if (r5 == null) goto L5;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "global_ccpa", Integer.valueOf(r6));
        com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().pvs(5, true);
        return;
    L5:
        if (com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "global_ccpa", -1) == r6) goto L10;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "global_ccpa", Integer.valueOf(r6));
        com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().pvs(5, true);
        return;
    }

    private static void yiw(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (r2.length() <= 1000) goto L12;
        kj r3 = pvs;
        if (r3 == null) goto L9;
        r3.fail(4000, "Data is very long, the longest is 1000");
    L9:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
        return;
    }

    public com.bytedance.sdk.openadsdk.core.video.icD.vG IP() {
        if (this.rCZ != null) goto L6;
        this.rCZ = new com.bytedance.sdk.openadsdk.core.video.icD.vG(10, 8);
    L6:
        return this.rCZ;
    }

    @Nullable
    public String Jd() {
        if (TextUtils.isEmpty(this.Jd) == false) goto L8;
        String r0 = pvs(HiAnalyticsConstant.BI_KEY_APP_ID, Long.MAX_VALUE);
        if (TextUtils.isEmpty(r0) == true) goto L8;
        this.Jd = r0;
    L8:
        return this.Jd;
    }

    public void Jd(int r4) {
        if (r4 != 0) goto L4;
    L6:
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "global_coppa", Integer.valueOf(r4));
        this.cR = r4;
        return;
    L4:
        if (r4 == 1) goto L6;
        r4 = -99;
        goto L6
    }

    public void Jd(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L9;
        TTDislikeListView.pvs(6, r2);
        return;
    L9:
        if (this.OT == null) goto L13;
        this.OT.remove(r2);
        return;
    }

    public int Ju() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L7;
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_file", "title_bar_theme", 0);
    L7:
        return this.Wyp;
    }

    public int Mxy() {
        int r0 = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "global_coppa", -99);
        this.cR = r0;
        if (r0 != (-99)) goto L6;
        this.cR = yiw();
    L6:
        return this.cR;
    }

    @NonNull
    public String NB() {
        if (TextUtils.isEmpty(this.NB) == false) goto L6;
        this.NB = pvs(mnm.pvs());
    L6:
        return this.NB;
    }

    public void NB(int r4) {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L5;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_file", "title_bar_theme", Integer.valueOf(r4));
    L5:
        this.Wyp = r4;
    }

    public boolean Wyp() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L7;
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_file", "is_paid", false);
    L7:
        return this.yiw;
    }

    public boolean bNS() {
        return true;
    }

    public boolean cR() {
        return "com.union_test.internationad".equals(jlb.NB());
    }

    public void icD(final int r4) {
        if (r4 != 0) goto L4;
    L7:
        final Integer r0 = this.IP;
        if (r0 != null) goto L10;
    L12:
        this.IP = Integer.valueOf(r4);
        if (com.bytedance.sdk.openadsdk.utils.ae.NB() == true) goto L16;
        pvs(r0, r4);
        return;
    L16:
        Ju.icD().post(new AnonymousClass2(this, r0, r4));
        return;
    L10:
        if (r0.intValue() != r4) goto L12;
        return;
    L4:
        if (r4 == 1) goto L7;
        if (r4 == (-1)) goto L7;
    }

    public void icD(@Nullable final String r3) {
        yiw(r3);
        if (com.bytedance.sdk.openadsdk.utils.ae.NB() == false) goto L6;
        Ju.icD().post(new AnonymousClass4(this, r3));
    L8:
        this.Mxy = r3;
        return;
    L6:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L8;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_file", "extra_data", r3);
        goto L8
    }

    public void icD(boolean r3) {
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_file", "sdk_activate_init", Boolean.valueOf(r3));
    }

    @Nullable
    public String kj() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L7;
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("sp_global_file", "extra_data", null);
    L7:
        return this.Mxy;
    }

    public Bitmap mnm() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L7;
        return com.bytedance.sdk.component.utils.Jd.pvs(com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("sp_global_file", "pause_icon", null));
    L7:
        return this.Ju;
    }

    public void pvs(int r4) {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L5;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_icon_id", "icon_id", Integer.valueOf(r4));
    L5:
        this.sUS = r4;
    }

    public void pvs(@NonNull String r2) {
        sUS(r2);
        this.Jd = r2;
        if (TextUtils.isEmpty(r2) == true) goto L6;
        pvs(HiAnalyticsConstant.BI_KEY_APP_ID, r2);
        com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Jd(7);
        return;
    }

    public void pvs(String r3, com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs r4) {
        if (TextUtils.isEmpty(r3) == true) goto L25;
        if (r4 != null) goto L6;
        return;
    L6:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L10;
        TTDislikeListView.pvs(6, r3, r4);
        return;
    L10:
        if (this.OT == null) goto L12;
    L21:
        this.OT.put(r3, r4);
        return;
    L12:
        monitor-enter(so.class);
    L18:
        th = move-exception;
        throw th;
    L14:
        if (this.OT != null) goto L16;
        this.OT = new ConcurrentHashMap();     // Catch: Throwable -> L18
    L16:
        monitor-exit(so.class);     // Catch: Throwable -> L18
        goto L21
    }

    public void pvs(boolean r1) {
        this.zM = r1;
    }

    public boolean pvs() {
        return this.zM;
    }

    @Nullable
    public String qh() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L7;
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("sp_global_file", "keywords", null);
    L7:
        return this.so;
    }

    public void rCZ() {
    L8:
        e = move-exception;
        e.getMessage();
        return;
    L3:
        if (this.OT != null) goto L5;
        return;
    L5:
        if (this.OT.size() != 0) goto L14;
        this.OT = null;     // Catch: NullPointerException -> L8
        return;
    }

    public int sUS() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L7;
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_icon_id", "icon_id", 0);
    L7:
        return this.sUS;
    }

    public void sUS(final int r4) {
        if (r4 != 0) goto L4;
    L7:
        final Integer r0 = this.mnm;
        if (r0 != null) goto L10;
    L12:
        this.mnm = Integer.valueOf(r4);
        if (com.bytedance.sdk.openadsdk.utils.ae.NB() == true) goto L16;
        vG(r0, r4);
        return;
    L16:
        Ju.icD().post(new AnonymousClass5(this, r0, r4));
        return;
    L10:
        if (r0.intValue() != r4) goto L12;
        return;
    L4:
        if (r4 == 1) goto L7;
        if (r4 == (-1)) goto L7;
    }

    public int so() {
        Integer r0 = this.bNS;
        if (r0 == null) goto L7;
        return r0.intValue();
    L7:
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "tt_gdpr", -1);
    }

    public int uc() {
        Integer r0 = this.mnm;
        if (r0 == null) goto L7;
        return r0.intValue();
    L7:
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "global_ccpa", -1);
    }

    public boolean vA() {
        return icD.contains(this.Jd);
    }

    public com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs vG(String r2) {
        if (this.OT == null) goto L7;
        if (r2 != null) goto L6;
        return null;
    L6:
        return this.OT.get(r2);
    L7:
        return null;
    }

    public void vG(final int r4) {
        if (r4 != 1) goto L5;
        r4 = 0;
    L7:
        if (r4 == 0) goto L11;
        if (r4 == 1) goto L11;
        if (r4 == (-1)) goto L11;
        return;
    L11:
        final Integer r0 = this.bNS;
        if (r0 != null) goto L14;
    L16:
        this.bNS = Integer.valueOf(r4);
        if (com.bytedance.sdk.openadsdk.utils.ae.NB() == true) goto L20;
        icD(r0, r4);
        return;
    L20:
        Ju.icD().post(new AnonymousClass3(this, r0, r4));
        return;
    L14:
        if (r0.intValue() != r4) goto L16;
        return;
    L5:
        if (r4 != 0) goto L7;
        r4 = 1;
        goto L7
    }

    public void vG(boolean r1) {
        this.vG = r1;
    }

    public boolean vG() {
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_file", "sdk_activate_init", true);
    }

    public int yiw() {
        Integer r0 = this.IP;
        if (r0 == null) goto L7;
        return r0.intValue();
    L7:
        return com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("sp_global_privacy", "sdk_coppa", -1);
    }

    public String zM() {
        if (TextUtils.isEmpty(this.uc) == false) goto L5;
        String r0 = com.bytedance.sdk.openadsdk.utils.Mxy.pvs();
        this.uc = r0;
        if (TextUtils.isEmpty(r0) == false) goto L9;
        String r1 = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.Mxy.pvs(r1);
        this.uc = r1;
        return r1;
    L9:
        return this.uc;
    L5:
        return this.uc;
    }
}
