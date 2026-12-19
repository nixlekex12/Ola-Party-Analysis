package com.bytedance.sdk.openadsdk.icD;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.rCZ;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.gA;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {

    public static class pvs {
        public static void pvs(final int r10, final int r11, final int r12, final int r13, final cR r14, String r15, final int r16) {
            if (r15 != null) goto L4;
            return;
        L4:
            if (TextUtils.isEmpty(r14.tQ()) == true) goto L9;
            vG.pvs(System.currentTimeMillis(), r14, r15, "landing_page_resource_detail", new AnonymousClass4(r14, r10, r16, r11, r12, r13));
            return;
        }

        public static void pvs(final int r8, final int r9, cR r10) {
            String r0 = jlb.pvs(r10);
            if (r0 != null) goto L5;
            return;
        L5:
            vG.pvs(System.currentTimeMillis(), r10, r0 + "_landingpage", "local_res_hit_rate", new AnonymousClass2(r9, r8));
        }

        public static void pvs(final long r9, final cR r11, String r12, final ILoader r13, final String r14) {
            if (r12 != null) goto L4;
            return;
        L4:
            vG.pvs(System.currentTimeMillis(), r11, r12, "landingpage_init", new AnonymousClass3(r13, r14, r11, r9));
        }

        public static void pvs(String r8, final JSONObject r9, cR r10) {
            String r0 = jlb.pvs(r10);
            if (r0 != null) goto L5;
            return;
        L5:
            vG.pvs(System.currentTimeMillis(), r10, r0 + "_landingpage", r8, new AnonymousClass1(r9));
        }
    }

    public vG() {
    }

    public static void Jd(cR r6, final com.bytedance.sdk.openadsdk.Wyp.pvs.pvs r7, final String r8) {
        pvs(System.currentTimeMillis(), r6, r8, "web_behavior_scroll", new AnonymousClass27(r7, r8));
    }

    @DungeonFlag
    private static void Jd(final cR r9, final String r10, final String r11, final JSONObject r12) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r10) == false) goto L6;
        return;
    L6:
        if (r9.Mvw() == false) goto L11;
        if ("show".equals(r10) == false) goto L11;
        return;
    L11:
        if ("show".equals(r10) == false) goto L13;
        r9.so(true);
    L13:
        final long r3 = System.currentTimeMillis();
        final String r2 = "onShow";
        pvs(new AnonymousClass44(r2, r3, r9, r11, r10, r12));
    }

    public static void NB(cR r6, final com.bytedance.sdk.openadsdk.Wyp.pvs.pvs r7, final String r8) {
        pvs(System.currentTimeMillis(), r6, r8, "web_behavior_click", new AnonymousClass28(r7, r8));
    }

    public static void icD(final long r6, final cR r8, String r9, final String r10) {
        pvs(System.currentTimeMillis(), r8, r9, "endcard_feeling_duraion", new AnonymousClass21(r6, r8, r10));
    }

    public static void icD(cR r6, final com.bytedance.sdk.openadsdk.Wyp.pvs.pvs r7, final String r8) {
        pvs(System.currentTimeMillis(), r6, r8, "web_behavior_load", new AnonymousClass25(r7, r8));
    }

    public static void icD(final cR r6, String r7) {
        pvs(System.currentTimeMillis(), r6, r7, "picture_click", new AnonymousClass12(r6));
    }

    public static void icD(cR r6, String r7, final int r8) {
        pvs(System.currentTimeMillis(), r6, r7, "check_meta", new AnonymousClass6(r8));
    }

    public static void icD(cR r1, String r2, int r3, JSONObject r4) {
        if (r4 != null) goto L8;
        r4 = new JSONObject();
    L8:
        r4.put("type", r3);     // Catch: JSONException -> L7
    L5:
        icD(r1, r2, "download_app_ad_track", r4);
    }

    public static void icD(cR r9, String r10, final long r11) {
        if (r9 != null) goto L5;
        return;
    L5:
        if (r11 > 0) goto L7;
        return;
    L7:
        if (r11 >= 200000) goto L12;
        pvs(System.currentTimeMillis(), r9, r10, "video_click_duration", new AnonymousClass3(r11));
        return;
    }

    public static void icD(cR r6, String r7, String r8, final JSONObject r9) {
        pvs(System.currentTimeMillis(), r6, r7, r8, new AnonymousClass17(r9));
    }

    public static void icD(cR r6, String r7, String r8, final JSONObject r9, final long r10) {
        if (r6 == null) goto L7;
        if (r9 == null) goto L8;
        pvs(System.currentTimeMillis(), r6, r7, r8, new AnonymousClass32(r9, r10));
        return;
    L8:
        return;
    }

    public static void icD(cR r2, String r3, JSONObject r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        pvs(r2, r3, -1, r4);
    }

    @WorkerThread
    public static void pvs() {
        Class.forName(vG.class.getName());     // Catch: ClassNotFoundException -> L4
        return;
    }

    public static void pvs(final long r7, final cR r9, String r10) {
        if (r9 != null) goto L5;
        return;
    L5:
        if (cR.vG(r9) == true) goto L7;
        return;
    L7:
        if (r9.TN() == null) goto L12;
        pvs(System.currentTimeMillis(), r9, r10, "endcard_close", new AnonymousClass29(r9, r7));
        return;
    }

    @DungeonFlag
    public static void pvs(long r6, cR r8, String r9, String r10) {
        pvs(r6, r8, r9, r10, null);
    }

    @DungeonFlag
    public static void pvs(final long r9, final cR r11, final String r12, final String r13, final com.bytedance.sdk.openadsdk.Wyp.vG.pvs r14) {
        if (r11 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r12) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r13) == false) goto L9;
        return;
    L9:
        if (pvs(r11.jMV(), r13) == false) goto L11;
        return;
    L11:
        pvs(new AnonymousClass20(r13, r14, r11, r9, r12, r13));
    }

    public static void pvs(long r6, cR r8, String r9, String r10, final JSONObject r11, yiw r12, com.bytedance.sdk.openadsdk.icD.icD.pvs r13) {
        pvs(r6, r8, r9, r10, new AnonymousClass43(r11));
    }

    public static void pvs(final com.bytedance.sdk.component.so.so r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (ae.NB() == false) goto L9;
        com.bytedance.sdk.component.utils.so.pvs().post(new AnonymousClass37(r2));
        return;
    L9:
        if (ae.sUS() == true) goto L12;
        ae.icD(r2, 10);
        return;
    L12:
        r2.run();
    }

    public static void pvs(final com.bytedance.sdk.openadsdk.Wyp.pvs.icD r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.icD() == null) goto L14;
        final cR r3 = r7.icD();
        final int r0 = r3.jhZ();
        if (r0 != 2) goto L9;
    L10:
        pvs(System.currentTimeMillis(), r3, r7.vG(), "open_browser", new AnonymousClass38(r7, r0, r3));
        return;
    L9:
        if (r0 == 8) goto L10;
        return;
    }

    public static void pvs(cR r2) {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.qh.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs())) == true) goto L6;
        com.bytedance.sdk.openadsdk.icD.pvs.Jd.pvs(com.bytedance.sdk.openadsdk.mnm.pvs.pvs(r2.OyE(), true), 1, r2.neB());
        return;
    }

    public static void pvs(cR r6, final com.bytedance.sdk.openadsdk.Wyp.pvs.pvs r7, final String r8) {
        pvs(System.currentTimeMillis(), r6, r8, "web_behavior_keyword", new AnonymousClass24(r7, r8));
    }

    public static void pvs(final cR r6, String r7) {
        pvs(System.currentTimeMillis(), r6, r7, "endcard_load_start", new AnonymousClass11(r6));
    }

    public static void pvs(cR r6, String r7, final int r8) {
        pvs(System.currentTimeMillis(), r6, r7, "open_url_h5", new AnonymousClass1(r8));
    }

    public static void pvs(cR r6, String r7, final int r8, final long r9) {
        pvs(System.currentTimeMillis(), r6, r7, "video_choose", new AnonymousClass15(r8, r9));
    }

    public static void pvs(cR r6, final String r7, final int r8, final String r9) {
        pvs(System.currentTimeMillis(), r6, r7, "arbitrage_load_start", new AnonymousClass8(r8, r9, r7));
    }

    public static void pvs(cR r6, final String r7, final int r8, final String r9, final float r10) {
        pvs(System.currentTimeMillis(), r6, r7, "arbitrage_load_finish", new AnonymousClass9(r8, r9, r10, r7));
    }

    public static void pvs(cR r13, final String r14, final int r15, final String r16, final long r17, final boolean r19, final int r20, final long r21) {
        pvs(System.currentTimeMillis(), r13, r14, "arbitrage_loading", new AnonymousClass4(r15, r16, r17, r19, r20, r21, r14));
    }

    public static void pvs(cR r9, final String r10, final int r11, final String r12, final String r13, final int r14) {
        pvs(System.currentTimeMillis(), r9, r10, "arbitrage_load_url", new AnonymousClass10(r11, r12, r13, r14, r10));
    }

    public static void pvs(cR r1, String r2, int r3, JSONObject r4) {
        if (r4 != null) goto L8;
        r4 = new JSONObject();
    L8:
        r4.put("type", r3);     // Catch: JSONException -> L7
    L5:
        icD(r1, r2, "open_ad_land_page_links", r4);
    }

    public static void pvs(final cR r6, String r7, final long r8) {
        pvs(System.currentTimeMillis(), r6, r7, "endcard_load_finish", new AnonymousClass22(r6, r8));
    }

    public static void pvs(final cR r9, String r10, final long r11, final int r13, final int r14) {
        pvs(System.currentTimeMillis(), r9, r10, "load", new AnonymousClass41(r9, r14, r13, r11));
    }

    public static void pvs(final cR r10, String r11, final long r12, final int r14, final String r15, final String r16) {
        pvs(System.currentTimeMillis(), r10, r11, "endcard_load_fail", new AnonymousClass33(r10, r16, r14, r15, r12));
    }

    public static void pvs(cR r6, String r7, final long r8, final JSONObject r10) {
        pvs(System.currentTimeMillis(), r6, "open_ad", r7, new AnonymousClass36(r8, r10));
    }

    public static void pvs(cR r6, String r7, final long r8, final boolean r10) {
        pvs(System.currentTimeMillis(), r6, r7, "lp_loading", new AnonymousClass5(r10, r8));
    }

    public static void pvs(final cR r9, final String r10, final gA r11) {
        if (r9 != null) goto L4;
        return;
    L4:
        final long r1 = r11.vG();
        pvs(System.currentTimeMillis(), r9, r10, "stay_duration", new AnonymousClass2(r1, r11, r10, r9));
    }

    public static void pvs(cR r6, String r7, final String r8) {
        pvs(System.currentTimeMillis(), r6, r7, "show_error", new AnonymousClass30(r8));
    }

    public static void pvs(cR r11, String r12, final String r13, final long r14, final int r16, JSONObject r17, final yiw r18) {
        if (r17 != null) goto L4;
        final JSONObject r7 = new JSONObject();
    L5:
        pvs(System.currentTimeMillis(), r11, r12, r13, new AnonymousClass16(r14, r16, r13, r18, r7));
        return;
    L4:
        r7 = r17;
        goto L5
    }

    public static void pvs(cR r6, String r7, String r8, final long r9, final JSONObject r11) {
        if (r6 == null) goto L7;
        if (r11 == null) goto L8;
        pvs(System.currentTimeMillis(), r6, r7, r8, new AnonymousClass31(r9, r11));
        return;
    L8:
        return;
    }

    @DungeonFlag
    public static void pvs(final cR r15, final String r16, final String r17, final String r18, final long r19, final long r21, final JSONObject r23, final boolean r24) {
        if (r15 != null) goto L5;
        return;
    L5:
        if (pvs(r15.jMV(), r18) == false) goto L7;
        return;
    L7:
        final long r9 = System.currentTimeMillis();
        final String r1 = "sendJsAdEvent";
        pvs(new AnonymousClass35(r1, r15, r23, r18, r24, r17, r19, r9, r16, r21));
    }

    public static void pvs(final cR r6, String r7, String r8, final Map<String, Object> r9) {
        pvs(System.currentTimeMillis(), r6, r7, r8, new AnonymousClass19(r9, r6));
    }

    public static void pvs(cR r6, String r7, String r8, final JSONObject r9) {
        pvs(System.currentTimeMillis(), r6, r7, r8, new AnonymousClass14(r9));
        if ("click".equals(r8) == false) goto L6;
        rCZ.vG(r6);
        return;
    }

    public static void pvs(cR r6, String r7, String r8, final JSONObject r9, final long r10) {
        pvs(System.currentTimeMillis(), r6, r7, r8, new AnonymousClass18(r9, r10));
    }

    @DungeonFlag
    public static void pvs(cR r1, String r2, JSONObject r3) {
        Jd(r1, "show", r2, r3);
    }

    public static void pvs(cR r9, String r10, final boolean r11, final boolean r12, final boolean r13, final boolean r14, final int r15) {
        pvs(System.currentTimeMillis(), r9, r10, "start_show_endcard", new AnonymousClass39(r11, r12, r13, r14, r15));
    }

    public static void pvs(final cR r13, final boolean r14, String r15, final String r16, final long r17, final String r19, final String r20, final int r21, final String r22) {
        pvs(System.currentTimeMillis(), r13, r15, "load_ugen_template", new AnonymousClass40(r20, r14, r13, r16, r19, r21, r22, r17));
    }

    public static void pvs(String r0, long r1) {
        com.bytedance.sdk.openadsdk.core.Jd.vG.pvs(r0, r1);
    }

    @DungeonFlag
    public static void pvs(final String r12, final cR r13, final com.bytedance.sdk.openadsdk.core.model.Wyp r14, final String r15, final boolean r16, final Map<String, Object> r17, final int r18) {
        final long r3 = System.currentTimeMillis();
        final String r1 = "onClick";
        pvs(new AnonymousClass13(r1, r13, r3, r15, r12, r14, r16, r18, r17));
    }

    @DungeonFlag
    public static void pvs(final String r7, final cR r8, final String r9, final yiw r10) {
        if (r8 == null) goto L9;
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.pvs() == false) goto L11;
        pvs(System.currentTimeMillis(), r8, r9, "ad_show_time", new AnonymousClass45(r7, r10, r9, r8));
        return;
    L11:
        return;
    }

    public static void pvs(String r6, cR r7, String r8, final Map<String, Object> r9) {
        pvs(System.currentTimeMillis(), r7, r8, r6, new AnonymousClass42(r9));
    }

    private static boolean pvs(int r7, String r8) {
        Set<String> r1 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().GcG();     // Catch: Throwable -> L19
        if (r7 != 1) goto L9;
        if (r1 == null) goto L9;
        if (r1.contains(r8) == false) goto L9;
        return true;
    L9:
        int r9 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().gA(r8);     // Catch: Throwable -> L19
        if (r9 != 0) goto L13;
        return true;
    L13:
        if (r9 == 100) goto L24;
        if (((int) ((Math.random() * 100.0d) + 1.0d)) <= r9) goto L25;
        return true;
    L25:
        return false;
    L24:
        return false;
    L19:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.AdEvent", th.getMessage());
        return false;
    }

    public static void vG(cR r6, final com.bytedance.sdk.openadsdk.Wyp.pvs.pvs r7, final String r8) {
        pvs(System.currentTimeMillis(), r6, r8, "web_behavior_stay", new AnonymousClass26(r7, r8));
    }

    public static void vG(final cR r7, String r8) {
        if (r7 != null) goto L5;
        return;
    L5:
        if (cR.vG(r7) == true) goto L7;
        return;
    L7:
        if (r7.TN() == null) goto L12;
        pvs(System.currentTimeMillis(), r7, r8, "endcard_show", new AnonymousClass23(r7));
        return;
    }

    public static void vG(cR r6, String r7, final int r8) {
        pvs(System.currentTimeMillis(), r6, r7, "check_meta_more", new AnonymousClass7(r8));
    }

    public static void vG(cR r6, final String r7, final String r8, final JSONObject r9) {
        if (r6 == null) goto L7;
        if (r9 == null) goto L8;
        pvs(System.currentTimeMillis(), r6, r7, r8, new AnonymousClass34(r9, r7, r8));
        return;
    L8:
        return;
    }

    public static void vG(cR r1, String r2, JSONObject r3) {
        Jd(r1, "activity_recreate", r2, r3);
    }
}
