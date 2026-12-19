package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private static boolean pvs;

    static {
    }

    public static boolean icD(Context r9, String r10, com.bytedance.sdk.openadsdk.core.model.cR r11, int r12, String r13, boolean r14) {
        Intent r15 = pvs(r9, r10, r11, r12, null, null, r13, r14, true);     // Catch: Throwable -> L9
        if ((r9 instanceof Activity) == true) goto L6;
        r15.addFlags(268435456);     // Catch: Throwable -> L9
    L6:
        r9.startActivity(r15);     // Catch: Throwable -> L9
        return true;
    L9:
        return false;
    }

    private static Intent pvs(Context r9, String r10, com.bytedance.sdk.openadsdk.core.model.cR r11, int r12, @Nullable PAGNativeAd r13, PangleAd r14, String r15, boolean r16) {
        return pvs(r9, r10, r11, r12, r13, r14, r15, r16, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Intent pvs(Context r1, String r2, com.bytedance.sdk.openadsdk.core.model.cR r3, int r4, @Nullable PAGNativeAd r5, PangleAd r6, String r7, boolean r8, boolean r9) {
        if (r9 == false) goto L4;
    L14:
        if (r9 == false) goto L16;
    L26:
        Intent r10 = new Intent(r1, TTLandingPageActivity.class);
    L27:
        r10.putExtra(RemoteMessageConst.Notification.URL, r2);
        r10.putExtra("gecko_id", r3.tQ());
        r10.putExtra("web_title", r3.qd());
        r10.putExtra(HianalyticsBaseData.SDK_VERSION, BuildConfig.VERSION_CODE);
        r10.putExtra("adid", r3.neB());
        r10.putExtra("log_extra", r3.HWd());
        com.bytedance.sdk.openadsdk.multipro.icD.pvs r11 = null;
        if (r3.ea() != null) goto L30;
        String r12 = null;
    L31:
        r10.putExtra("icon_url", r12);
        r10.putExtra("event_tag", r7);
        r10.putExtra("source", r4);
        if ((r1 instanceof Activity) == true) goto L35;
        r10.addFlags(268435456);
    L35:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L37;
        r10.putExtra("multi_process_materialmeta", r3.wjr().toString());
    L39:
        if (r3.Ye() == 5) goto L45;
        if (r3.Ye() == 15) goto L45;
        if (r3.Ye() == 50) goto L45;
    L63:
        return r10;
    L45:
        if (r5 == 0) goto L55;
        if ((r5 instanceof com.bytedance.sdk.openadsdk.multipro.icD.pvs.InterfaceC0256pvs) == false) goto L50;
        r11 = ((com.bytedance.sdk.openadsdk.multipro.icD.pvs.InterfaceC0256pvs) r5).sUS();
    L52:
        if (r11 == null) goto L55;
        r10.putExtra("multi_process_data", r11.pvs().toString());
        goto L55
    L50:
        if ((r5 instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.pvs) == false) goto L52;
        r11 = ((com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.pvs) r5).icD();
    L55:
        if ((r6 instanceof com.bytedance.sdk.openadsdk.core.bannerexpress.vG) == false) goto L59;
        r11 = ((com.bytedance.sdk.openadsdk.core.bannerexpress.vG) r6).vG();
        if (r11 == null) goto L59;
        r10.putExtra("multi_process_data", r11.pvs().toString());
    L59:
        if (r11 == null) goto L63;
        r10.putExtra("video_is_auto_play", r11.Jd);
        if (com.bytedance.sdk.component.utils.Ju.Jd() == false) goto L63;
        r11.pvs().toString();
        goto L63
    L37:
        OT.pvs().sUS();
        OT.pvs().pvs(r3);
        goto L39
    L30:
        r12 = r3.ea().pvs();
        goto L31
    L16:
        if (r3.jhZ() != 3) goto L26;
        if (r3.mnm() == 2) goto L24;
        if (r3.mnm() != 1) goto L26;
        if (pvs == false) goto L26;
    L24:
        if (r3.pQ() == true) goto L26;
        r10 = new Intent(r1, TTVideoLandingPageLink2Activity.class);
        goto L27
    L4:
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.icD(r3) == false) goto L14;
        if (r5 != 0) goto L7;
        if (r6 == null) goto L14;
    L7:
        r10 = new Intent(r1, TTPlayableLandingPageActivity.class);
        r10.putExtra("ad_pending_download", pvs(r3, r8));
        String r13 = com.bytedance.sdk.openadsdk.core.model.rCZ.NB(r3);
        if (TextUtils.isEmpty(r13) == true) goto L27;
        if (r13.contains("?") == false) goto L13;
        StringBuilder r14 = new StringBuilder();
        r14.append(r13);
        String r15 = "&orientation=portrait";
    L12:
        r14.append(r15);
        r2 = r14.toString();
        goto L27
    L13:
        r14 = new StringBuilder();
        r14.append(r13);
        r15 = "?orientation=portrait";
        goto L12
    }

    private static com.bytedance.sdk.openadsdk.Wyp.pvs.icD pvs(int r2, com.bytedance.sdk.openadsdk.core.model.cR r3) {
        com.bytedance.sdk.openadsdk.Wyp.pvs.icD r0 = new com.bytedance.sdk.openadsdk.Wyp.pvs.icD();
        r0.pvs(com.bytedance.sdk.openadsdk.icD.icD.pvs.pvs);
        r0.pvs(r3);
        r0.icD(jlb.pvs(r3));
        r0.pvs(r2);
        r0.pvs(false);
        r0.icD(r3.jhZ());
        return r0;
    }

    private static String pvs(com.bytedance.sdk.openadsdk.core.model.cR r1) {
        if (r1.SJ() == false) goto L9;
        if (r1.ig() == null) goto L9;
        return r1.ig().Mxy();
    L9:
        return r1.CjQ();
    }

    private static String pvs(com.bytedance.sdk.openadsdk.core.model.qh r1, com.bytedance.sdk.openadsdk.core.model.cR r2) {
        if (TextUtils.isEmpty(r1.icD()) == true) goto L6;
        return r1.icD();
    L6:
        return pvs(r2);
    }

    public static void pvs(boolean r0) {
        pvs = r0;
    }

    public static boolean pvs(Context r13, com.bytedance.sdk.openadsdk.core.model.cR r14, int r15, @Nullable PAGNativeAd r16, @Nullable PangleAd r17, String r18, @Nullable com.com.bytedance.overseas.sdk.pvs.vG r19, boolean r20, int r21) {
        com.bytedance.sdk.openadsdk.icD.vG.pvs(pvs(-1, r14));
        boolean r2 = false;
        if (r13 == null) goto L57;
        if (r14 == null) goto L57;
        if (r15 == (-1)) goto L57;
        com.bytedance.sdk.openadsdk.core.model.qh r11 = r14.Zm();
        HashMap r12 = new HashMap();
        if (r14.xyK() == 0) goto L11;
    L14:
        if (r21 != 0) goto L16;
    L18:
        if (r11 != null) goto L20;
    L46:
        String r0 = pvs(r14);
    L47:
        String r9 = r0;
        if (r14.xyK() != 0) goto L56;
        if (TextUtils.isEmpty(r9) == true) goto L56;
        if (r9.contains("play.google.com/store") == false) goto L56;
        String r1 = r9.substring(r9.indexOf("?id=") + 4);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(pvs(4, r14));
        return com.com.bytedance.overseas.sdk.pvs.icD.pvs(r13, r9, r1, r18, r14);
    L56:
        return pvs(r13, r14, r15, r16, r17, r18, r20, r9);
    L20:
        if (TextUtils.isEmpty(r11.pvs()) == true) goto L46;
        int r3 = 2;
        if (pvs(r13, r14, r15, r18, r20, r12) == false) goto L26;
    L23:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(pvs(r3, r14));
        return true;
    L26:
        if (r11.vG() != 2) goto L40;
        if (r14.Ye() == 5) goto L40;
        if (r14.Ye() == 15) goto L40;
        if (r19 == null) goto L38;
        r3 = 3;
        if (r19.pvs() == false) goto L35;
    L36:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r14, r18, "open_fallback_url", r12);
        goto L23
    L35:
        if (r19.NB() == true) goto L36;
        r0 = pvs(r11, r14);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(pvs(3, r14));
    L45:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r14, r18, "open_fallback_url", r12);
        goto L47
    L38:
        r0 = pvs(r11, r14);
    L40:
        if (r11.vG() == 1) goto L42;
    L44:
        r0 = pvs(r14);
        goto L45
    L42:
        if (TextUtils.isEmpty(r11.icD()) == true) goto L44;
        r0 = r11.icD();
        goto L45
    L16:
        if (r14.SJ() == false) goto L18;
        r12.put("dsp_click_type", Integer.valueOf(r21));
        goto L18
    L11:
        if (r21 < 11) goto L13;
        r2 = true;
    L13:
        r12.put("dpl_probability_jump", Boolean.valueOf(r2));
    L57:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(pvs(1, r14));
        return false;
    }

    public static boolean pvs(Context r10, com.bytedance.sdk.openadsdk.core.model.cR r11, int r12, PAGNativeAd r13, PangleAd r14, String r15, boolean r16, String r17) {
        if (TextUtils.isEmpty(r17) == true) goto L5;
    L9:
        int r0 = r11.jhZ();
        if (r0 == 2) goto L17;
        if (r0 == 8) goto L17;
        com.bytedance.sdk.component.utils.icD.pvs(r10, pvs(r10, r17, r11, r12, r13, r14, r15, r16), null);
        pvs = false;
        return true;
    L17:
        return com.bytedance.sdk.openadsdk.utils.cR.pvs(r10, r17, r11, com.bytedance.sdk.openadsdk.icD.icD.pvs.pvs);
    L5:
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.icD(r11) == true) goto L9;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(pvs(5, r11));
        return false;
    }

    public static boolean pvs(Context r16, com.bytedance.sdk.openadsdk.core.model.cR r17, int r18, String r19, boolean r20, Map<String, Object> r21) {
        if (r17 != null) goto L5;
        return false;
    L5:
        com.bytedance.sdk.openadsdk.core.model.qh r0 = r17.Zm();
        if (r0 != null) goto L8;
    L53:
        if (r0 != null) goto L55;
        int r1 = -1;
    L56:
        if (r0 == null) goto L58;
        JSONObject r2 = r0.Jd();
    L59:
        Jd.pvs(r17, r19, r1, r2);
        return false;
    L58:
        r2 = null;
        goto L59
    L55:
        r1 = -2;
        goto L56
    L8:
        if (TextUtils.isEmpty(r0.pvs()) == true) goto L53;
        if (r21 != null) goto L12;
        Map<String, Object> r3 = new HashMap();
    L13:
        String r4 = r0.pvs();
        Uri r5 = Uri.parse(r4);
        Intent r6 = new Intent("android.intent.action.VIEW");
        r6.setData(r5);
        if (jlb.so(r16) == false) goto L67;
        jlb.icD r7 = jlb.icD(r16, r6);
        if (r7.icD > 0) goto L18;
        JSONObject r8 = new JSONObject();
        r8.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, r6.toString());     // Catch: Exception -> L61
        r8.put("can_query_install", 1);     // Catch: Exception -> L61
    L43:
        Jd.pvs(r17, r19, -3, r8);
    L52:
        return false;
    L18:
        if (mnm.Jd().so() == false) goto L20;
        jlb.pvs(r17, r19);
    L20:
        ComponentName r12 = r6.resolveActivity(r16.getPackageManager());
        if ((r16 instanceof Activity) == true) goto L23;
        r6.addFlags(268435456);
    L23:
        r3.put("can_query_install", 1);
        if (r12 == null) goto L26;
        r3.put("resolved_activity", r12.getPackageName() + "/" + r12.getClassName());
    L26:
        r3.put("matched_count", Integer.valueOf(r7.icD));
        r3.put(RemoteMessageConst.Notification.URL, r4);
        if (r7.pvs == null) goto L29;
        r3.put("target_component", r7.pvs.getPackageName() + "/" + r7.pvs.getClassName());
        r6.setComponent(r7.pvs);
    L29:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r17, r19, "open_url_app", r3);
        r16.startActivity(r6);     // Catch: Exception -> L32
        com.bytedance.sdk.openadsdk.icD.kj.pvs().pvs(r3).pvs(r17, r19);     // Catch: Exception -> L32
        com.bytedance.sdk.openadsdk.icD.vG.pvs("dp_start_act_success", r17, r19, r3);     // Catch: Exception -> L32
        return true;
    L32:
        e = move-exception;
        JSONObject r9 = new JSONObject();
        r9.put("exception", e.getMessage());     // Catch: Exception -> L36
        r9.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, r6.toString());     // Catch: Exception -> L36
        r9.put("can_query_install", 1);     // Catch: Exception -> L36
    L37:
        Jd.pvs(r17, r19, -4, r9);
        if (mnm.Jd().so() == true) goto L40;
        pvs(r16, r17.CjQ(), r17, r18, r19, r20);
        com.bytedance.sdk.component.utils.Ju.pvs("WebHelper", "openDetailPage() -> context.startActivity(intent) fail :", e);
    L40:
        return false;
    L67:
        if (mnm.Jd().so() == false) goto L48;
        jlb.pvs(r17, r19);     // Catch: Throwable -> L62
    L48:
        if ((r16 instanceof Activity) == true) goto L50;
        r6.addFlags(268435456);     // Catch: Throwable -> L62
    L50:
        r3.put("can_query_install", 0);     // Catch: Throwable -> L62
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r17, r19, "open_url_app", r3);     // Catch: Throwable -> L62
        r16.startActivity(r6);     // Catch: Throwable -> L62
        com.bytedance.sdk.openadsdk.icD.kj.pvs().pvs(r3).pvs(r17, r19);     // Catch: Throwable -> L62
        return true;
    L12:
        r3 = r21;
        goto L13
    }

    public static boolean pvs(Context r8, String r9, com.bytedance.sdk.openadsdk.core.model.cR r10, int r11, String r12, boolean r13) {
        r8.startActivity(pvs(r8, r9, r10, r11, null, null, r12, r13));     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }

    private static boolean pvs(com.bytedance.sdk.openadsdk.core.model.cR r2, boolean r3) {
        if (r3 == true) goto L5;
        return false;
    L5:
        if (r2 != null) goto L7;
    L11:
        return false;
    L7:
        if (r2.jhZ() != 4) goto L11;
        return com.bytedance.sdk.openadsdk.core.model.rCZ.icD(r2);
    }
}
