package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD {

    private static class pvs {
        public int icD;
        public String pvs;

        public pvs(String r1, int r2) {
            this.pvs = r1;
            this.icD = r2;
        }
    }

    private static AdSlot Jd(JSONObject r18) {
        if (r18 != null) goto L6;
        return null;
    L6:
        String r1 = r18.optString("mCodeId", "");
        int r3 = r18.optInt("mImgAcceptedWidth", 0);
        int r5 = r18.optInt("mImgAcceptedHeight", 0);
        float r6 = (float) r18.optDouble("mExpressViewAcceptedWidth", 0.0d);
        float r7 = (float) r18.optDouble("mExpressViewAcceptedHeight", 0.0d);
        int r8 = r18.optInt("mAdCount", 6);
        boolean r9 = r18.optBoolean("mSupportDeepLink", true);
        String r10 = r18.optString("mRewardName", "");
        int r11 = r18.optInt("mRewardAmount", 0);
        String r12 = r18.optString("mMediaExtra", "");
        String r13 = r18.optString("mUserID", "");
        r18.optInt("mOrientation", 2);
        int r14 = r18.optInt("mNativeAdType", 0);
        boolean r15 = r18.optBoolean("mIsAutoPlay", false);
        boolean r16 = r18.optBoolean("mIsExpressAd", false);
        String r2 = r18.optString("mBidAdm", "");
        int r0 = r18.optInt("mDurationSlotType", 0);
        return new AdSlot.Builder().setCodeId(r1).setImageAcceptedSize(r3, r5).setExpressViewAcceptedSize(r6, r7).setAdCount(r8).setSupportDeepLink(r9).setRewardName(r10).setRewardAmount(r11).setMediaExtra(r12).setUserID(r13).setNativeAdType(r14).setIsAutoPlay(r15).isExpressAd(r16).withBid(r2).setDurationSlotType(r0).build();
    }

    private static boolean Jd(com.bytedance.sdk.openadsdk.core.model.cR r1) {
        if (r1.SJ() == false) goto L5;
        return false;
    L5:
        if (r1.Mnp() == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.kj Mxy(JSONObject r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        com.bytedance.sdk.openadsdk.core.model.kj r0 = new com.bytedance.sdk.openadsdk.core.model.kj();
        r0.pvs(r3.optInt("if_send_click", 0));
        return r0;
    }

    private static FilterWord NB(JSONObject r5) {
        if (r5 != null) goto L20;
        return null;
    L20:
        FilterWord r1 = new FilterWord();     // Catch: Throwable -> L19
        r1.setId(r5.optString("id"));     // Catch: Throwable -> L19
        r1.setName(r5.optString("name"));     // Catch: Throwable -> L19
        r1.setIsSelected(r5.optBoolean("is_selected"));     // Catch: Throwable -> L19
        JSONArray r6 = r5.optJSONArray("options");     // Catch: Throwable -> L19
        if (r6 != null) goto L8;
    L18:
        return r1;
    L8:
        if (r6.length() <= 0) goto L18;
        int r2 = 0;
    L11:
        if (r2 >= r6.length()) goto L18;
        FilterWord r3 = NB(r6.optJSONObject(r2));     // Catch: Throwable -> L19
        if (r3 == null) goto L17;
        if (r3.isValid() == false) goto L17;
        r1.addOption(r3);     // Catch: Throwable -> L19
    L17:
        r2 = r2 + 1;
    L19:
        return null;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.qh Wyp(JSONObject r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        com.bytedance.sdk.openadsdk.core.model.qh r0 = new com.bytedance.sdk.openadsdk.core.model.qh();
        r0.pvs(r2.optString("deeplink_url"));
        r0.icD(r2.optString("fallback_url"));
        r0.pvs(r2.optInt("fallback_type"));
        return r0;
    }

    private static int icD(com.bytedance.sdk.openadsdk.core.model.cR r10) {
        String r0 = jlb.vG(r10.LDD());
        if (r10.xyK() != 0) goto L5;
        int r1 = pvs(r10.Zm());
        com.bytedance.sdk.openadsdk.icD.vG.vG(r10, r0, r1);
    L6:
        int r3 = r10.jhZ();
        if (r3 == 2) goto L30;
        if (r3 == 3) goto L30;
        if (r3 != 4) goto L13;
        com.bytedance.sdk.openadsdk.core.model.vG r4 = r10.Ca();
        if (r4 != null) goto L19;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r10, r0, 407);
        r1 = 407;
    L34:
        if (r1 == 417) goto L41;
        if (r1 == 407) goto L41;
        if (r1 == 406) goto L41;
        if (r1 == 200) goto L40;
        com.bytedance.sdk.openadsdk.icD.vG.icD(r10, r0, r1);
    L40:
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L41:
        return r1;
    L19:
        if (TextUtils.isEmpty(r4.vG()) == false) goto L24;
        if (TextUtils.isEmpty(r4.pvs()) == false) goto L24;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r10, r0, 417);
        r1 = 417;
    L24:
        if (TextUtils.isEmpty(r4.vG()) == false) goto L27;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r10, r0, 416);
        r1 = 416;
        goto L34
    L27:
        if (TextUtils.isEmpty(r4.pvs()) == false) goto L34;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r10, r0, 408);
        r1 = 408;
        goto L34
    L13:
        if (r3 != 8) goto L34;
    L30:
        if (Jd(r10) == false) goto L34;
        if (TextUtils.isEmpty(r10.CjQ()) == false) goto L34;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r10, r0, 406);
        r1 = 406;
        goto L34
    L5:
        r1 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        goto L6
    }

    private static com.bytedance.sdk.openadsdk.core.ugen.NB.pvs icD(JSONObject r2) {
        com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r0 = new com.bytedance.sdk.openadsdk.core.ugen.NB.pvs();
        r0.pvs(r2.optString("id"));
        r0.icD(r2.optString("md5"));
        r0.vG(r2.optString(RemoteMessageConst.Notification.URL));
        return r0;
    }

    private static int pvs(com.bykv.vk.openvk.component.video.api.vG.icD r1, boolean r2) {
        if (r1 != null) goto L6;
        return 413;
    L6:
        if (TextUtils.isEmpty(r1.qh()) == false) goto L9;
        return 414;
    L9:
        if (r2 == false) goto L11;
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L11:
        if (TextUtils.isEmpty(r1.Wyp()) == false) goto L16;
        return 415;
    L16:
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    }

    private static int pvs(com.bytedance.sdk.openadsdk.core.model.cR r5) {
        if (r5 != null) goto L6;
        com.bytedance.sdk.openadsdk.icD.vG.vG(null, "", 401);
        return 401;
    L6:
        String r2 = jlb.vG(r5.LDD());
        if (TextUtils.isEmpty(r5.neB()) == false) goto L9;
    L57:
        com.bytedance.sdk.openadsdk.icD.vG.vG(r5, r2, 402);
        return 402;
    L9:
        if (r5.neB().length() <= 1) goto L57;
        if (r5.Mnp() == false) goto L28;
        if (r5.LDD() >= 0) goto L20;
        if (r5.jlb() == null) goto L18;
        r5.jlb().getDurationSlotType();
        goto L20
    L18:
        r5.VLm();
    L20:
        if (r5.OBt() == false) goto L23;
        r2 = "fullscreen_interstitial_ad";
    L23:
        if (TextUtils.isEmpty(r5.Tdd()) == false) goto L26;
        com.bytedance.sdk.openadsdk.icD.vG.icD(r5, r2, "load_html_fail", null);
        return 401;
    L26:
        com.bytedance.sdk.openadsdk.icD.vG.icD(r5, r2, "load_html_success", null);
    L28:
        if (r5.xyK() != 0) goto L53;
        int r0 = r5.Ye();
        if (r0 != 2) goto L32;
    L48:
        int r1 = pvs(r5.BSi());
        if (r1 == 200) goto L53;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r5, r2, r1);
        return r1;
    L32:
        if (r0 == 3) goto L48;
        if (r0 == 4) goto L48;
        if (r0 != 5) goto L38;
    L44:
        int r3 = pvs(r5.od(), r5.SJ());
        if (r3 == 200) goto L53;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r5, r2, r3);
        return r3;
    L38:
        if (r0 == 15) goto L44;
        if (r0 == 16) goto L48;
        if (r0 == 50) goto L44;
    L53:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().ABo() == false) goto L56;
        return vG(r5);
    L56:
        return icD(r5);
    }

    private static int pvs(com.bytedance.sdk.openadsdk.core.model.qh r3) {
        if (r3 != null) goto L6;
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L6:
        if (TextUtils.isEmpty(r3.pvs()) == false) goto L10;
        return 403;
    L10:
        if (TextUtils.isEmpty(r3.icD()) == false) goto L14;
        return 404;
    L14:
        if (r3.vG() != 1) goto L16;
    L19:
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L16:
        if (r3.vG() == 2) goto L19;
        return 405;
    }

    private static int pvs(com.bytedance.sdk.openadsdk.core.model.vG r1) {
        if (r1 != null) goto L6;
        return 407;
    L6:
        if (TextUtils.isEmpty(r1.pvs()) == false) goto L10;
        return 408;
    L10:
        if (TextUtils.isEmpty(r1.vG()) == false) goto L13;
        return 416;
    L13:
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    }

    private static int pvs(List<com.bytedance.sdk.openadsdk.core.model.bNS> r1) {
        if (r1 != null) goto L6;
        return 409;
    L6:
        if (r1.size() > 0) goto L9;
        return 410;
    L9:
        Iterator<com.bytedance.sdk.openadsdk.core.model.bNS> r2 = r1.iterator();
    L11:
        if (r2.hasNext() == false) goto L20;
        com.bytedance.sdk.openadsdk.core.model.bNS r0 = r2.next();
        if (r0 == null) goto L14;
        if (TextUtils.isEmpty(r0.pvs()) == false) goto L11;
        return 412;
    L14:
        return 411;
    L20:
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.yiw.pvs, com.bytedance.sdk.openadsdk.core.yiw.pvs.icD.pvs> pvs(String r3, int r4, int r5) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return null;
    L6:
        int r1 = 0;
        if (r5 != 1) goto L9;
    L13:
        int r6 = 0;
    L14:
        com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs.NB r7 = new com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs.NB(mnm.pvs(), r1, r6);
        return new Pair(r7.pvs(r3, new ArrayList()), r7.sUS);
    L9:
        if (r5 == 5) goto L13;
        r1 = Pj.vG(mnm.pvs());
        r6 = Pj.Jd(mnm.pvs());
        if (r4 != 2) goto L14;
        r1 = r6;
        r6 = r1;
        goto L14
    }

    @Nullable
    public static Pair<com.bytedance.sdk.openadsdk.core.model.pvs, ArrayList<Integer>> pvs(JSONObject r16, AdSlot r17, com.bytedance.sdk.openadsdk.core.model.uc r18, com.bytedance.sdk.openadsdk.core.model.icD r19) {
        if (r16 != null) goto L53;
        return null;
    L53:
        com.bytedance.sdk.openadsdk.core.model.pvs r3 = new com.bytedance.sdk.openadsdk.core.model.pvs();     // Catch: Throwable -> L50
        r3.pvs(r16.optString("request_id"));     // Catch: Throwable -> L50
        r3.pvs(r16.optInt("ret"));     // Catch: Throwable -> L50
        int r5 = 0;
        r3.icD(r16.optInt("multi_ad_style", 0));     // Catch: Throwable -> L50
        r3.icD(r16.optString(CrashHianalyticsData.MESSAGE));     // Catch: Throwable -> L50
        String r4 = r16.optString("gdid_encrypted");     // Catch: Throwable -> L50
        if (r16.has("choose_ui_data") == false) goto L8;
        r3.pvs(r16.optJSONObject("choose_ui_data"));     // Catch: Throwable -> L50
        r3.pvs(true);     // Catch: Throwable -> L50
    L8:
        String r1 = r16.optString("auction_price");     // Catch: Throwable -> L50
        if (r3.icD() == 0) goto L11;
        return null;
    L11:
        JSONArray r0 = r16.optJSONArray("creatives");     // Catch: Throwable -> L50
        ArrayList r6 = new ArrayList();     // Catch: Throwable -> L50
        if (r0 == null) goto L48;
        int r8 = r0.length();     // Catch: Throwable -> L50
        if (r3.qh() == false) goto L16;
        ArrayList r9 = new ArrayList();     // Catch: Throwable -> L50
    L17:
        int r10 = 0;
    L19:
        if (r10 >= r0.length()) goto L42;
        com.bytedance.sdk.openadsdk.core.model.cR r11 = pvs(r0.optJSONObject(r10), r17, r18);     // Catch: Throwable -> L50
        if (r11 != null) goto L23;
    L28:
        int r14 = pvs(r11);     // Catch: Throwable -> L50
        if (r14 == 200) goto L37;
        if (r11 == null) goto L32;
        com.bytedance.sdk.openadsdk.icD.vG.icD(r11, jlb.vG(r11.LDD()), r14);     // Catch: Throwable -> L50
    L33:
        r6.add(Integer.valueOf(r14));     // Catch: Throwable -> L50
        if (r9 == null) goto L41;
        if (r11 == null) goto L41;
        r9.add(new pvs(r11.cQ(), r14));     // Catch: Throwable -> L50
    L41:
        r10 = r10 + 1;     // Catch: Throwable -> L50
        goto L19
    L32:
        com.bytedance.sdk.openadsdk.icD.vG.icD(null, "", r14);     // Catch: Throwable -> L50
        goto L33
    L37:
        r11.Mxy(r1);     // Catch: Throwable -> L50
        if (TextUtils.isEmpty(r4) == true) goto L40;
        r11.dX(r4);     // Catch: Throwable -> L50
    L40:
        r3.pvs(r11);     // Catch: Throwable -> L50
        goto L41
    L23:
        if (r3.qh() == false) goto L28;
        if (r11.mnm() != 30) goto L27;
        r11.Mxy(true);     // Catch: Throwable -> L50
        goto L28
    L27:
        r3.icD(0);     // Catch: Throwable -> L50
        r9 = null;
        goto L28
    L42:
        if (r9 != null) goto L44;
    L46:
        r5 = r8;
        goto L48
    L44:
        if (r9.isEmpty() == true) goto L46;
        pvs(r9);     // Catch: Throwable -> L50
        goto L46
    L16:
        r9 = null;
    L48:
        pvs(r5, r3, r6, r19);     // Catch: Throwable -> L50
        return new Pair(r3, r6);
    L50:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.AdInfoFactory", th.getMessage());
        return null;
    }

    @Nullable
    private static com.bykv.vk.openvk.component.video.api.vG.icD pvs(JSONObject r8, com.bytedance.sdk.openadsdk.core.model.cR r9, boolean r10) {
        if (r8 != null) goto L5;
        return null;
    L5:
        com.bykv.vk.openvk.component.video.api.vG.icD r0 = new com.bykv.vk.openvk.component.video.api.vG.icD();
        r0.icD(r8.optInt("cover_height"));
        r0.vG(r8.optInt("cover_width"));
        r0.pvs(r8.optString(CommonCode.MapKey.HAS_RESOLUTION));
        r0.pvs(r8.optLong("size"));
        double r1 = r8.optDouble("video_duration", 0.0d);
        r0.pvs(r1);
        int r4 = 1;
        int r3 = r8.optInt("replay_time", 1);
        if (r1 <= 15.0d) goto L8;
    L13:
        r0.Wyp(r4);
        r0.icD(r8.optString("cover_url"));
        r0.vG(r8.optString("video_url"));
        r0.Jd(r8.optString("endcard"));
        r0.NB(r8.optString("playable_download_url"));
        r0.sUS(r8.optString("file_hash"));
        r0.so(r8.optInt("if_playable_loading_show", 0));
        r0.Mxy(r8.optInt("remove_loading_page_type", 0));
        r0.pvs(r8.optInt("fallback_endcard_judge", 0));
        r0.NB(r8.optInt("video_preload_size", 307200));
        r0.sUS(r8.optInt("reward_video_cached_type", 0));
        r0.yiw(r8.optInt("execute_cached_type", 0));
        if (r10 == false) goto L16;
        int r11 = r8.optInt("endcard_render", 0);
    L17:
        r0.Jd(r11);
        return r0;
    L16:
        r11 = r8.optInt("endcard_render", -1);
        goto L17
    L8:
        if (r9.OT() == 1) goto L13;
        if (com.bytedance.sdk.openadsdk.core.model.cR.NB(r9) == false) goto L13;
        r4 = r3;
        goto L13
    }

    @Nullable
    public static com.bytedance.sdk.openadsdk.core.model.cR pvs(JSONObject r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return pvs(r1, null, null);
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.cR pvs(JSONObject r13, AdSlot r14, com.bytedance.sdk.openadsdk.core.model.uc r15) {
        if (r13 != null) goto L5;
        return null;
    L5:
        com.bytedance.sdk.openadsdk.core.model.cR r7 = com.bytedance.sdk.openadsdk.core.model.cR.vG();
        r7.zM(r13.optInt("interaction_type"));
        r7.cR(r13.optInt("is_arbitrage_sample", 0));
        r7.uc(r13.optInt("is_arbitrage", 0));
        r7.rCZ(r13.optInt("arbitrage_strategy", 0));
        r7.Ju(r13.optString("target_url"));
        r7.cR(r13.optString("ad_id"));
        r7.zM(r13.optString("app_log_url"));
        r7.qh(r13.optString("source"));
        r7.kj(r13.optString("app_name"));
        r7.dyT(r13.optInt("dislike_control", 0));
        r7.Ju(r13.optInt("play_bar_show_time", -200));
        r7.rCZ(r13.optString("gecko_id"));
        if (r13.has("set_click_type") == false) goto L8;
        JSONObject r1 = r13.optJSONObject("set_click_type");
        r7.icD(r1.optDouble("cta", 2.0d));
        r7.pvs(r1.optDouble("other", 1.0d));
    L8:
        r7.Jd(r13.optJSONObject("extension"));
        JSONObject r2 = r13.optJSONObject(RemoteMessageConst.Notification.ICON);
        r7.Jd(r13.optBoolean("screenshot", false));
        r7.qh(r13.optInt("play_bar_style", 0));
        r7.OT(r13.optString("market_url", ""));
        r7.Mxy(r13.optInt("video_adaptation", 0));
        r7.sUS(r13.optInt("feed_video_opentype", 0));
        r7.icD(r13.optJSONObject("session_params"));
        r7.Mxy(r13.optString("auction_price", ""));
        r7.gA(r13.optInt("mrc_report", 0));
        if (r13.optBoolean("isMrcReportFinish", false) == false) goto L11;
        r7.RGX();
    L11:
        JSONObject r3 = r13.optJSONObject("render");
        if (r3 == null) goto L14;
        r7.yiw(r3.optInt("render_sequence", 0));
        r7.so(r3.optInt("backup_render_control", 1));
        r7.jlb(r3.optInt("reserve_time", 100));
        r7.dx(r3.optInt("render_thread", 0));
    L14:
        if (r15 == null) goto L16;
        int r16 = r15.so;
    L17:
        r7.Jd(r13.optInt("render_control", r16));
        if (r2 == null) goto L20;
        com.bytedance.sdk.openadsdk.core.model.bNS r4 = new com.bytedance.sdk.openadsdk.core.model.bNS();
        r4.pvs(r2.optString(RemoteMessageConst.Notification.URL));
        r4.icD(r2.optInt("height"));
        r4.pvs(r2.optInt("width"));
        r7.pvs(r4);
    L20:
        JSONObject r5 = r13.optJSONObject("reward_data");
        if (r5 == null) goto L23;
        r7.vG(r5.optInt("reward_amount", 0));
        r7.yiw(r5.optString("reward_name", ""));
    L23:
        JSONObject r6 = r13.optJSONObject("cover_image");
        if (r6 == null) goto L26;
        com.bytedance.sdk.openadsdk.core.model.bNS r8 = new com.bytedance.sdk.openadsdk.core.model.bNS();
        r8.pvs(r6.optString(RemoteMessageConst.Notification.URL));
        r8.icD(r6.optInt("height"));
        r8.pvs(r6.optInt("width"));
        r7.icD(r8);
    L26:
        JSONArray r9 = r13.optJSONArray("image");
        if (r9 == null) goto L32;
        int r10 = 0;
    L30:
        if (r10 >= r9.length()) goto L32;
        com.bytedance.sdk.openadsdk.core.model.bNS r11 = new com.bytedance.sdk.openadsdk.core.model.bNS();
        JSONObject r12 = r9.optJSONObject(r10);
        r11.pvs(r12.optString(RemoteMessageConst.Notification.URL));
        r11.icD(r12.optInt("height"));
        r11.pvs(r12.optInt("width"));
        r11.pvs(r12.optBoolean("image_preview"));
        r11.icD(r12.optString("image_key"));
        r7.vG(r11);
        r10 = r10 + 1;
    L32:
        JSONArray r17 = r13.optJSONArray("show_url");
        if (r17 == null) goto L38;
        int r18 = 0;
    L36:
        if (r18 >= r17.length()) goto L38;
        r7.OyE().add(r17.optString(r18));
        r18 = r18 + 1;
    L38:
        JSONArray r19 = r13.optJSONArray("click_url");
        if (r19 == null) goto L44;
        int r20 = 0;
    L42:
        if (r20 >= r19.length()) goto L44;
        r7.joF().add(r19.optString(r20));
        r20 = r20 + 1;
    L44:
        JSONArray r110 = r13.optJSONArray("play_start");
        if (r110 == null) goto L50;
        int r21 = 0;
    L48:
        if (r21 >= r110.length()) goto L50;
        r7.thO().add(r110.optString(r21));
        r21 = r21 + 1;
    L50:
        JSONObject r111 = r13.optJSONObject("click_area");
        if (r111 == null) goto L53;
        com.bytedance.sdk.openadsdk.core.model.Mxy r22 = new com.bytedance.sdk.openadsdk.core.model.Mxy();
        r22.pvs = r111.optBoolean("click_upper_content_area", true);
        r22.icD = r111.optBoolean("click_upper_non_content_area", true);
        r22.vG = r111.optBoolean("click_lower_content_area", true);
        r22.Jd = r111.optBoolean("click_lower_non_content_area", true);
        r22.NB = r111.optBoolean("click_button_area", true);
        r22.sUS = r111.optBoolean("click_video_area", true);
        r7.pvs(r22);
    L53:
        JSONObject r112 = r13.optJSONObject("adslot");
        if (r112 == null) goto L56;
        r7.pvs(Jd(r112));
    L57:
        if (r14 == null) goto L63;
        Map<String, Object> r113 = r14.getRequestExtraMap();
        if (r113 != null) goto L61;
    L65:
        r7.kj(r13.optInt("intercept_flag", 0));
        r7.IP(r13.optString("phone_num"));
        r7.bNS(r13.optString("title"));
        r7.mnm(r13.optString("description"));
        r7.vA(r13.optString("button_text"));
        r7.Wyp(r13.optInt("ad_logo", 1));
        r7.uc(r13.optString("ext"));
        r7.mnm(r13.optInt("cover_click_area", 0));
        r7.OT(r13.optInt("image_mode"));
        r7.ZhG(r13.optInt("orientation", 1));
        r7.pvs((float) r13.optDouble("aspect_ratio", 100.0d));
        r7.mnm(r13.optInt("cover_click_area", 0));
        JSONObject r114 = r13.optJSONObject("app");
        JSONObject r115 = r13.optJSONObject("deep_link");
        r7.pvs(sUS(r114));
        JSONObject r116 = r13.optJSONObject("interaction_method_params");
        r7.pvs(so(r13.optJSONObject("arbitrage_interceptor_params")));
        r7.pvs(yiw(r116));
        r7.pvs(Wyp(r115));
        r7.pvs(new com.bytedance.sdk.openadsdk.core.model.rCZ(r13));
        JSONArray r117 = r13.optJSONArray("filter_words");
        if (r117 == null) goto L76;
        int r118 = 0;
    L69:
        if (r118 >= r117.length()) goto L76;
        FilterWord r23 = NB(r117.optJSONObject(r118));
        if (r23 == null) goto L75;
        if (r23.isValid() == false) goto L75;
        r7.pvs(r23);
    L75:
        r118 = r118 + 1;
    L76:
        r7.ny(r13.optInt("count_down"));
        r7.icD(r13.optLong("expiration_time"));
        r7.gSd(r13.optInt("video_encode_type", 0));
        r7.sP(0);
        JSONObject r119 = r13.optJSONObject("video");
        if (r119 == null) goto L79;
        com.bykv.vk.openvk.component.video.api.vG.icD r120 = pvs(r119, r7, true);
        r7.icD(r120);
        r7.SE(r119.optInt("multi_played_percent", 50));
    L80:
        JSONObject r121 = r13.optJSONObject("h265_video");
        if (r121 == null) goto L83;
        com.bykv.vk.openvk.component.video.api.vG.icD r122 = pvs(r121, r7, false);
        r7.vG(r122);
    L85:
        if (Build.VERSION.SDK_INT >= 26) goto L87;
    L103:
        r7.pvs(r120);
        r7.gSd(0);
    L104:
        JSONObject r123 = r13.optJSONObject("download_conf");
        if (r123 == null) goto L107;
        r7.pvs(Mxy(r123));
    L107:
        r7.pvs(qh(r13.optJSONObject("media_ext")));
        JSONObject r124 = r13.optJSONObject("tpl_info");
        if (r124 == null) goto L121;
        com.bytedance.sdk.openadsdk.core.model.cR.pvs r125 = new com.bytedance.sdk.openadsdk.core.model.cR.pvs();
        r125.icD(r124.optString("id"));
        r125.vG(r124.optString("md5"));
        r125.Jd(r124.optString(RemoteMessageConst.Notification.URL));
        r125.NB(r124.optString(RemoteMessageConst.DATA));
        r125.sUS(r124.optString("diff_data"));
        String r24 = r124.optString("dynamic_creative");
        r125.yiw(r24);
        r125.pvs(r124.optString("version"));
        r125.so(r124.optString("media_view"));
        ArrayList r25 = new ArrayList();     // Catch: JSONException -> L118
        JSONArray r26 = new JSONObject(r24).optJSONArray("tag_ids");     // Catch: JSONException -> L118
        if (r26 == null) goto L116;
        int r27 = 0;
    L114:
        if (r27 >= r26.length()) goto L116;
        r25.add(Integer.valueOf(r26.optInt(r27)));     // Catch: JSONException -> L118
        r27 = r27 + 1;     // Catch: JSONException -> L118
    L116:
        r125.pvs(r25);     // Catch: JSONException -> L118
    L120:
        r125.Mxy(r124.optString("engine_version"));
        r125.Wyp(r124.optString("ugen_url"));
        r125.qh(r124.optString("ugen_md5"));
        r125.kj(r124.optString("ugen_data"));
        r7.pvs(r125);
    L118:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.AdInfoFactory", e.getMessage());
    L121:
        r7.Wyp(r13.optString("creative_extra"));
        r7.NB(r13.optInt("if_block_lp", 0));
        r7.IP(r13.optInt("cache_sort", 1));
        r7.bNS(r13.optInt("if_sp_cache", 0));
        JSONObject r126 = r13.optJSONObject("splash_control");
        if (r126 == null) goto L124;
        r7.pvs(vG(r126));
    L124:
        r7.dX(r13.optInt("is_package_open", 1));
        r7.so(r13.optString("ad_info", null));
        int r127 = 2;
        r7.vA(r13.optInt("ua_policy", 2));
        r7.CvL(r13.optInt("playable_duration_time", 20));
        r7.Gp(r13.optInt("playable_endcard_close_time", -1));
        r7.ae(r13.optInt("endcard_close_time", -1));
        r7.pvs(r13.optInt("interaction_method"));
        r7.ny(r13.optString("dsp_html"));
        r7.yWX(r13.optInt("image_stay", 0));
        JSONObject r128 = r13.optJSONObject("loading_page");
        if (r128 == null) goto L136;
        r7.Pj(r128.optInt("loading_landingpage_type", 0));
        JSONArray r129 = r128.optJSONArray("landingpage_text");
        if (r129 == null) goto L136;
        ArrayList r28 = new ArrayList();
        int r29 = 0;
    L130:
        if (r29 >= r129.length()) goto L135;
        String r30 = r129.optString(r29);
        if (TextUtils.isEmpty(r30) == true) goto L134;
        r28.add(r30);
    L134:
        r29 = r29 + 1;
        goto L130
    L135:
        r7.pvs((String[]) r28.toArray(new String[r28.size()]));
    L136:
        int r130 = r13.optInt("dsp_material_type", 0);
        if (r130 < 0) goto L139;
        if (r130 > 3) goto L139;
    L140:
        if (r130 == 0) goto L142;
    L147:
        r127 = r130;
    L148:
        r7.od(r127);
        if (r127 == 1) goto L151;
        if (r127 == 3) goto L151;
    L174:
        r7.ZhG(r13.optString("deep_link_appname", ""));
        r7.qD(r13.optInt("landing_page_download_clicktype", 1));
        JSONObject r131 = r13.optJSONObject("dsp_style");
        if (r131 == null) goto L177;
        r7.pvs(new com.bytedance.sdk.openadsdk.core.model.Ju(r131));
    L177:
        JSONObject r132 = r13.optJSONObject("dsp_adchoices");
        if (r132 == null) goto L180;
        r7.NB(r132.optString("adchoices_icon", ""));
        r7.sUS(r132.optString("adchoices_url", ""));
    L180:
        String r133 = r13.optString("gdid_encrypted");
        if (TextUtils.isEmpty(r133) == true) goto L183;
        r7.dX(r133);
    L183:
        int r134 = r13.optInt("jump_probability", 0);
        if (r134 < 0) goto L186;
        if (r134 > 100) goto L186;
    L187:
        r7.OhP(r134);
        r7.Es();
        JSONObject r135 = r13.optJSONObject("ugen");
        if (r135 == null) goto L194;
        JSONObject r136 = r135.optJSONObject("endcard");
        if (r136 == null) goto L194;
        r7.pvs(icD(r136));
        JSONObject r137 = r136.optJSONObject("overlay");
        if (r137 == null) goto L194;
        r7.icD(icD(r137));
    L194:
        r7.jhZ(r13.optInt("preload_h5_type", 0));
        r7.so(r13.optBoolean("hasReportShow", false));
        r7.Gp(r13.optString("endcard_creative", ""));
        return r7;
    L186:
        r134 = 0;
    L151:
        int r138 = r7.LDD();
        if (r138 < 0) goto L154;
    L157:
        String r139 = jlb.vG(r138);
        if (r13.has("vast_json") == false) goto L160;
        com.bytedance.sdk.openadsdk.core.yiw.pvs r140 = com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs(r13.optJSONObject("vast_json"));
    L169:
        if (r140 == null) goto L171;
        r140.sUS(r139);
    L171:
        if (r140 != null) goto L173;
        return null;
    L173:
        pvs(r140, r7);
        goto L174
    L160:
        String r31 = r13.optString("dsp_vast");
        if (TextUtils.isEmpty(r31) == false) goto L164;
        pvs(r7, r139);
        return null;
    L164:
        long r32 = System.currentTimeMillis();
        Pair<com.bytedance.sdk.openadsdk.core.yiw.pvs, com.bytedance.sdk.openadsdk.core.yiw.pvs.icD.pvs> r141 = pvs(r31, r7.rcB(), r138);
        if (r141 == null) goto L167;
        com.bytedance.sdk.openadsdk.core.yiw.pvs r33 = (com.bytedance.sdk.openadsdk.core.yiw.pvs) r141.first;
        com.bytedance.sdk.openadsdk.core.yiw.pvs.icD.pvs r34 = (com.bytedance.sdk.openadsdk.core.yiw.pvs.icD.pvs) r141.second;
        r140 = r33;
    L168:
        pvs(r7, r139, r140, r32, r34);
        goto L169
    L167:
        r140 = null;
        r34 = null;
        goto L168
    L154:
        if (r7.jlb() == null) goto L156;
        r138 = r7.jlb().getDurationSlotType();
        goto L157
    L156:
        r138 = r7.VLm();
        goto L157
    L142:
        if (r13.optBoolean("is_vast", false) == false) goto L145;
        r130 = 1;
    L145:
        if (r13.optBoolean("is_html", false) == false) goto L147;
    L139:
        r130 = 0;
        goto L140
    L87:
        if (r7.wr() == 0) goto L103;
        if (r122 == null) goto L100;
        if (r120 == null) goto L100;
        if (TextUtils.isEmpty(r122.kj()) == false) goto L95;
        r122.Jd(r120.kj());
    L95:
        if (TextUtils.isEmpty(r122.Ju()) == false) goto L98;
        r122.NB(r120.Ju());
    L98:
        if (r122.Jd() != (-1)) goto L100;
        r122.Jd(r120.Jd());
    L100:
        if (r122 == null) goto L102;
        r7.pvs(r122);
        goto L104
    L102:
        r7.pvs(r120);
        goto L104
    L83:
        r122 = null;
        goto L85
    L79:
        r120 = null;
        goto L80
    L61:
        if (r113.containsKey("admob_watermark") == false) goto L65;
        String r142 = String.valueOf(r113.get("admob_watermark"));
    L64:
        r7.CvL(r142);
        goto L65
    L63:
        r142 = r13.optString("identificationOverlayContent");
        goto L64
    L56:
        r7.pvs(r14);
        goto L57
    L16:
        r16 = 1;
        goto L17
    }

    private static void pvs(int r8, final com.bytedance.sdk.openadsdk.core.model.pvs r9, final ArrayList<Integer> r10, final com.bytedance.sdk.openadsdk.core.model.icD r11) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r8 >= 2) goto L6;
        return;
    L6:
        if (r9.yiw() == true) goto L9;
        return;
    L9:
        if (r9.vG() == null) goto L11;
        int r0 = r9.vG().size();
    L12:
        final int r4 = r8 - r0;
        if (r9.so() != null) goto L15;
        final boolean r5 = true;
    L16:
        if (r4 > 0) goto L18;
        if (r5 == true) goto L18;
        return;
    L18:
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs();
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("choose_ad_parsing_error", false, new AnonymousClass1(r9, r4, r5, r10, r11));
        return;
    L15:
        r5 = false;
        goto L16
    L11:
        r0 = 0;
        goto L12
    }

    private static void pvs(com.bytedance.sdk.openadsdk.core.model.cR r3, String r4) {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L4
        r0.put("reason_code", -1);     // Catch: Exception -> L4
        r0.put("error_code", -1);     // Catch: Exception -> L4
        com.bytedance.sdk.openadsdk.icD.vG.icD(r3, r4, "load_vast_fail", r0);     // Catch: Exception -> L4
        return;
    }

    private static void pvs(final com.bytedance.sdk.openadsdk.core.model.cR r9, final String r10, final com.bytedance.sdk.openadsdk.core.yiw.pvs r11, final long r12, final com.bytedance.sdk.openadsdk.core.yiw.pvs.icD.pvs r14) {
        final String r1 = "vast_parser";
        com.bytedance.sdk.openadsdk.icD.vG.pvs(new AnonymousClass2(r1, r11, r12, r14, r9, r10));
    }

    private static void pvs(com.bytedance.sdk.openadsdk.core.yiw.pvs r4, com.bytedance.sdk.openadsdk.core.model.cR r5) {
        r4.pvs(r5);
        if (pvs(r5.jhZ()) == true) goto L5;
        r5.zM(2);
    L5:
        r5.Jd(1);
        r5.pvs(r4);
        if (TextUtils.isEmpty(r4.Jd()) == true) goto L9;
        r5.bNS(r4.Jd());
    L9:
        if (TextUtils.isEmpty(r4.NB()) == true) goto L11;
        r5.mnm(r4.NB());
    L11:
        r5.Ju(r4.sUS());
        r5.pvs(null);
        com.bykv.vk.openvk.component.video.api.vG.icD r1 = r5.od();
        if (r1 != null) goto L14;
        r1 = new com.bykv.vk.openvk.component.video.api.vG.icD();
    L14:
        r1.vG(r4.yiw());
        r1.pvs(r4.so());
        r1.sUS(null);
        r1.icD(null);
        r1.Jd(null);
        r5.pvs(r1);
        if (r4.icD() == null) goto L21;
        if (TextUtils.isEmpty(r4.icD().NB()) == true) goto L21;
        com.bytedance.sdk.openadsdk.core.model.bNS r0 = new com.bytedance.sdk.openadsdk.core.model.bNS();
        r0.pvs(r4.icD().NB());
        r0.pvs(r4.icD().icD());
        r0.icD(r4.icD().vG());
        r5.pvs(r0);
        return;
    L21:
        if (r5.ea() != null) goto L24;
        com.bytedance.sdk.openadsdk.core.model.bNS r6 = new com.bytedance.sdk.openadsdk.core.model.bNS();
        r6.pvs("https://sf16-fe-tos-sg.i18n-pglstatp.com/obj/ad-pattern-sg/static/images/2023620white.jpeg");
        r6.pvs(98);
        r6.icD(98);
        r5.pvs(r6);
        return;
    }

    private static void pvs(final ArrayList<pvs> r2) {
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("multiple_ads_parsing_error", false, new AnonymousClass3(r2));
    }

    private static boolean pvs(int r1) {
        if (r1 != 2) goto L5;
        return true;
    L5:
        if (r1 != 3) goto L7;
        return true;
    L7:
        if (r1 == 8) goto L14;
        return false;
    L14:
        return true;
    }

    private static Map<String, Object> qh(JSONObject r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r4.keys();
    L7:
        if (r1.hasNext() == false) goto L11;
        String r2 = r1.next();
        if (TextUtils.isEmpty(r2) == true) goto L7;
        r0.put(r2, r4.opt(r2));
        goto L7
    L11:
        return r0;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.vG sUS(JSONObject r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        com.bytedance.sdk.openadsdk.core.model.vG r0 = new com.bytedance.sdk.openadsdk.core.model.vG();
        r0.icD(r4.optString("app_name"));
        r0.vG(r4.optString("package_name"));
        r0.pvs(r4.optString("download_url"));
        r0.pvs(r4.optDouble("score", -1.0d));
        r0.pvs(r4.optInt("comment_num", -1));
        r0.icD(r4.optInt("app_size", 0));
        r0.Jd(r4.optString("app_category"));
        return r0;
    }

    private static com.bytedance.sdk.openadsdk.core.model.NB so(JSONObject r6) {
        com.bytedance.sdk.openadsdk.core.model.NB r0 = new com.bytedance.sdk.openadsdk.core.model.NB();
        int r1 = 0;
        if (r6 != null) goto L6;
        r0.pvs(0);
        r0.icD(0);
        r0.icD(new ArrayList());
        r0.vG(0);
        r0.pvs(new ArrayList());
        return r0;
    L6:
        r0.pvs(r6.optInt("interceptor_x", 0));
        r0.icD(r6.optInt("interceptor_y", 0));
        JSONArray r2 = r6.optJSONArray("interceptor_page");
        ArrayList r3 = new ArrayList();
        if (r2 == null) goto L12;
        int r4 = 0;
    L10:
        if (r4 >= r2.length()) goto L12;
        r3.add(Integer.valueOf(r2.optInt(r4)));
        r4 = r4 + 1;
    L12:
        r0.icD(r3);
        r0.vG(r6.optInt("interceptor_interval_time", 0));
        JSONArray r7 = r6.optJSONArray("url_regular");
        ArrayList r5 = new ArrayList();
        if (r7 != null) goto L15;
    L17:
        r0.pvs(r5);
        return r0;
    L15:
        if (r1 >= r7.length()) goto L17;
        r5.add(r7.optString(r1));
        r1 = r1 + 1;
        goto L15
    }

    private static int vG(com.bytedance.sdk.openadsdk.core.model.cR r5) {
        String r0 = jlb.vG(r5.LDD());
        if (r5.xyK() != 0) goto L8;
        int r1 = pvs(r5.Zm());
        if (r1 == 200) goto L9;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r5, r0, r1);
        return r1;
    L9:
        int r3 = r5.jhZ();
        if (r3 == 2) goto L23;
        if (r3 == 3) goto L23;
        if (r3 != 4) goto L16;
        int r2 = pvs(r5.Ca());
        if (r2 == 200) goto L28;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r5, r0, r2);
        return r2;
    L28:
        return r2;
    L16:
        if (r3 == 8) goto L23;
        return r1;
    L23:
        if (Jd(r5) == true) goto L25;
        return r1;
    L25:
        if (TextUtils.isEmpty(r5.CjQ()) == false) goto L30;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r5, r0, 406);
        return 406;
    L30:
        return r1;
    L8:
        r1 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        goto L9
    }

    private static com.bytedance.sdk.openadsdk.core.model.Jd vG(JSONObject r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        int r0 = r7.optInt("splash_clickarea", 2);
        int r1 = r7.optInt("splash_layout_id", 1);
        long r3 = 0;
        long r5 = r7.optLong("load_wait_time", 0);
        if (r5 < 0) goto L9;
        r3 = r5;
    L9:
        com.bytedance.sdk.openadsdk.core.model.Jd r8 = new com.bytedance.sdk.openadsdk.core.model.Jd();
        r8.pvs(r0);
        r8.icD(r1);
        r8.pvs(r3);
        return r8;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.vA yiw(JSONObject r8) {
        com.bytedance.sdk.openadsdk.core.model.vA r0 = new com.bytedance.sdk.openadsdk.core.model.vA();
        if (r8 != null) goto L6;
        r0.pvs(10);
        r0.icD(20);
        r0.vG(10);
        r0.Jd(20);
        r0.pvs("");
        return r0;
    L6:
        r0.pvs(r8.optLong("onlylp_loading_maxtime", 10));
        r0.icD(r8.optLong("straight_lp_showtime", 20));
        r0.vG(r8.optLong("onlyagg_loading_maxtime", 10));
        r0.Jd(r8.optLong("straight_agg_showtime", 20));
        r0.pvs(r8.optString("loading_text", ""));
        return r0;
    }
}
