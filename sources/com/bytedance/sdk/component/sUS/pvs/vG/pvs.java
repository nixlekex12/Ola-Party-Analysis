package com.bytedance.sdk.component.sUS.pvs.vG;

import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.NB;
import com.bytedance.sdk.component.sUS.pvs.icD.Jd;
import com.bytedance.sdk.component.sUS.pvs.so;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private static final LinkedList<String> Jd = null;
    private static int Mxy;
    private static final Map<String, Integer> NB = null;
    private static final LinkedList<String> icD = null;
    private static final LinkedList<String> pvs = null;
    private static HashMap<String, Integer> sUS;
    private static int so;
    private static final LinkedList<String> vG = null;
    private static String yiw;

    static {
        pvs = new LinkedList();
        icD = new LinkedList();
        vG = new LinkedList();
        Jd = new LinkedList();
        NB = new HashMap();
        sUS = null;
        yiw = "upload_init";
        so = 0;
        Mxy = 0;
    }

    public static synchronized int Jd(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3) {
        monitor-enter(pvs.class);
        if (r3 != null) goto L25;
    L21:
        monitor-exit(pvs.class);
        return 0;
    L25:
    L18:
        th = move-exception;
        throw th;
    L7:
        if (r3.yiw() == null) goto L21;
        if (icD() == true) goto L23;
        monitor-exit(pvs.class);
        return 0;
    L23:
        int r4 = new JSONObject(r3.yiw().optString("ad_extra_data")).optInt("sdk_event_self_count");     // Catch: Exception -> L16 Throwable -> L18
        monitor-exit(pvs.class);
        return r4;
    L17:
        return 0;
    }

    private static synchronized void Jd(String r7) {
        monitor-enter(pvs.class);
        LinkedList<String> r1 = Jd;     // Catch: Throwable -> L12
        if (r1.size() < 10) goto L9;
        r1.removeFirst();     // Catch: Throwable -> L12
        r1.add(r7);     // Catch: Throwable -> L12
        monitor-exit(pvs.class);
        return;
    L9:
        r1.add(r7);     // Catch: Throwable -> L12
        monitor-exit(pvs.class);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public static boolean Jd() {
        NB r0 = so.yiw().mnm();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.sUS() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    public static long Mxy(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3) {
        if (r3 != null) goto L5;
    L14:
        return 0;
    L5:
        if (r3.yiw() == null) goto L14;
        if (icD() == true) goto L15;
        return 0;
    L15:
        return new JSONObject(r3.yiw().optString("ad_extra_data")).optLong("sdk_event_valid_index");
    L12:
        e = move-exception;
        e.getMessage();
        goto L14
    }

    public static String NB(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2) {
        if (r2 != null) goto L5;
    L14:
        return null;
    L5:
        if (r2.yiw() == null) goto L14;
        if (vG() == false) goto L10;
        return null;
    L10:
        String r3 = r2.yiw().optString("log_extra");
        if (TextUtils.isEmpty(r3) == true) goto L14;
        return new JSONObject(r3).optString("req_id");
    }

    public static boolean NB() {
        if (icD() == false) goto L5;
        return true;
    L5:
        if (Jd() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static void Wyp(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r6) {
    L25:
        e = move-exception;
        e.getMessage();
        return;
    L3:
        if (icD() == true) goto L5;
        return;
    L5:
        NB r0 = so.yiw().mnm();     // Catch: Exception -> L25
        if (TextUtils.isEmpty(r6.vG()) == true) goto L8;
        icD.pvs(Jd.Jd.thO(), 1);     // Catch: Exception -> L25
    L8:
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.icD() == true) goto L12;
        return;
    L12:
        if (r6.Jd() != 1) goto L16;
        icD(r6);     // Catch: Exception -> L25
        vG(r6);     // Catch: Exception -> L25
        r6.vG();     // Catch: Exception -> L25
        qh(r6);     // Catch: Exception -> L25
        return;
    L16:
        if (r6.Jd() == 0) goto L18;
        return;
    L18:
        if (r6.icD() == 3) goto L20;
        int r4 = (Mxy(r6) > 0 ? 1 : (Mxy(r6) == 0 ? 0 : -1));
        pvs(r6);     // Catch: Exception -> L25
        int r5 = (so(r6) > 0 ? 1 : (so(r6) == 0 ? 0 : -1));
        r6.vG();     // Catch: Exception -> L25
        qh(r6);     // Catch: Exception -> L25
        return;
    L20:
        if (r6.yiw() == null) goto L29;
        r6.yiw().optString("event");     // Catch: Exception -> L25
        int r7 = (so(r6) > 0 ? 1 : (so(r6) == 0 ? 0 : -1));
        int r8 = (Mxy(r6) > 0 ? 1 : (Mxy(r6) == 0 ? 0 : -1));
        r6.vG();     // Catch: Exception -> L25
        qh(r6);     // Catch: Exception -> L25
        return;
    }

    public static String icD(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2) {
        if (r2 != null) goto L5;
    L12:
        return null;
    L5:
        if (r2.yiw() == null) goto L12;
        if (vG() == false) goto L11;
        return null;
    L11:
        return r2.yiw().optString("type");
    }

    private static synchronized String icD(String r7) {
        monitor-enter(pvs.class);
        LinkedList<String> r1 = icD;     // Catch: Throwable -> L14
        if (r1.size() < 10) goto L7;
        r1.removeFirst();     // Catch: Throwable -> L14
    L7:
        r1.add(r7);     // Catch: Throwable -> L14
        StringBuilder r8 = new StringBuilder();     // Catch: Throwable -> L14
        Iterator<String> r2 = r1.iterator();     // Catch: Throwable -> L14
    L9:
        if (r2.hasNext() == false) goto L11;
        r8.append(r2.next());     // Catch: Throwable -> L14
        r8.append(",");     // Catch: Throwable -> L14
        goto L9
    L11:
        String r9 = r8.toString();     // Catch: Throwable -> L14
        monitor-exit(pvs.class);
        return r9;
    L14:
        th = move-exception;
        throw th;
    }

    public static boolean icD() {
        NB r0 = so.yiw().mnm();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.sUS() != 0) goto L10;
        return true;
    L10:
        return false;
    }

    public static String pvs(int r0) {
        switch(r0) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return "default";
    L5:
        return "net error";
    L7:
        return "empty message";
    L9:
        return "server busy";
    L11:
        return "new event";
    L13:
        return "flush memory";
    L15:
        return "flush memory db";
    L17:
        return "flush once";
    }

    public static String pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2) {
        if (r2 != null) goto L5;
    L16:
        return null;
    L5:
        if (r2.yiw() == null) goto L16;
        if (vG() == false) goto L10;
        return null;
    L10:
        byte r0 = r2.icD();
        JSONObject r3 = r2.yiw();
        if (r0 != 3) goto L15;
        String r1 = "event";
    L14:
        return r3.optString(r1);
    L15:
        r1 = "label";
        goto L14
    }

    public static void pvs() {
        if (sUS == null) goto L5;
        return;
    L5:
        int r3 = 0;
        String[] r1 = {"first_view", "open_splash", "ad_landing_webview_init", "show_failed_topview", "adstyle_template_show", "splash_init_monitor_first", "download_video_succeed", "shake_skip", "receive", "video_over_auto", "render_time", "splash_ad", "preload_start", "mute", "covered", "download_image_failed", "splash_init_monitor_all", "preload_success_time", "download_video_start_sdk", "download_video_count", "not_showing_reason", "download_image_succeed", "load_video_success", "launch_covered", "download_video_prepare", "download_video_start", "boarding", "ad_wap_stat", "splash_pick", "preload_fail", "should_show", "adstyle_template_fill", "unmute", "preload_success", "show_failed", "stop_showing_monitor", "download_video_no_download", "track_url", "download_creative_duration", "adstyle_template_render", "download_video_count_splash_sdk", "landing_preload_finish", "adstyle_template_load", "load_ad_duration", "client_false_show", "client_false", "download_video_failed", "data_invalid", "topview_boarding", "topview_start_download", "topview_show_confirmed", "splash_start_download", "topview_show_rejected", "splash_no_download", "redownload_video_count", "topview_other_show", "topview_no_download", "ad_selected", "invalid_model", "topview_deliver", "ad_no_selected", "topview_ad_download_retry_label", "request", "response", "parse_finished", "front_performance", "ad_resp", "ad_resp_nodata", "preload_finish", "transit_show", "splash_switch", "block_splash_F2", "render_picture_time", "network_type", "play_start_error", "load_video_error", "render_picture_timeout", "py_loading_success", "download_status", "first_screen_load_finish", "landing_preload_failed", "data_received", "preload_result", "show_result", "reponse", "valid_time", "brand_satefy_context", "topview_ad_link_fail_label", "end_feed_request", "start_feed_request", "set_feed_data", "delayinstall_conflict_with_back_dialog", "clean_fetch_apk_head_failed", "cleanspace_download_after_quite_clean", "fps_too_low", "open_policy", "landing_perf_stats", "preload_topview", "show_effect_start", "dislike_monitor", "hour_show", "hour_skip", "triggered", "click_sound_switch", "enter_loft", "download_resume", "install_view_result", "contiguous_ad_event", "contiguous_ad_remove_event", "report_monitor", "open_landing_blank", "dynamic_ad", "report_load_failed", "ad_download_failed", "download_video_start_first_sdk", "splash_receive", "video_play", "clean_fetch_apk_head_switch_close", "label_external_permission", "pause_reserve_wifi_switch_status", "landing_download_dialog_show", "download_connect", "download_uncompleted", "pause_reserve_wifi_dialog_show", "download_io", "pause_reserve_wifi_confirm", "skvc_load_time", "segment_io", "click_no", "pause_reserve_wifi_cancel_on_wifi", "udp_stop", "mma_url", "error_save_sp", "download_notification_try_show", "ttd_pref_monitor", "item_above_the_fold_stay_time", "ttdownloader_unity", "bdad_query_log", "bdad_load_finish", "bdad_load", "bdad_load_fail", "undefined", "valid_stock", "show_filter", "splash_pk_result", "endcard_page_info", "page_on_create", "statistics_feed_docker", "show_search_card_word", "ad_new_video_render_start_label", "ad_new_video_play_start_label", "ad_new_video_ad_patch_data_set_null_label", "ad_new_video_ad_patch_play_label", "ad_new_video_ad_patch_render_label", "debug_touch_start", "try_second_request", "egg_unzip_success", "tap_2", "anti_0_result", "anti_2_result", "egg_unzip_no_start", "preload_no_start", "bind_impression_212202", "guide_auth_dialog_cancel", "show_im_entry", "sub_reco_impression_v2", "sync_request_log_mask", "no_send_sync_request", "load_timeout", "send_sync_request", "sync_request_not_show", "show_subv_tt_video_food", "track", "custom_event", "rd_landing_page_stat", "update_local_data", "showlimit", "upload_result", "debug_othershow", "debug_otherclick", "ad_show_time", "push_launch", "union_send_duplicate", "mnpl_js_finish_load", "mnpl_resource_finish_load", "mnpl_material_render_timeout", "mnpl_render_timing", "mnpl_vedio_interactive_timegap", "click_non_rectify_area", "start_impression", "end_impression", "picture_render_time", "splash_stop_show", "skip_post", "skan_show_start", "skan_show_end", "load_video_start", "rifle_ad_monitor", "download_video_redownload", "splash_video_quality", "splash_video_end", "splash_video_pause", "splash_video_failed", "adtrace_start_clear", "adtrace_clear_past_data", "adtrace_end_clear", "adtrace_write_success", "adtrace_write_failed", "adtrace_read_result", "adtrace_read_success", "adtrace_read_failed", "pick_model", "cache_model", "adtrace_reparse_file", "deeplink_failed_all", "ad_live_degenerate", "ad_live_miss", "live_play_fail", "sko_show_success", "sko_show_fail", "commerce_apps_open", "commerce_apps_jump", "pic_card_show", "live_ad_card_render_finish", "adtrace_select", "received_card_status", "live_ad_page_load_success", "mp_download_result", "download_video_cancel", "jump_count", "adtrace_try_show", "show_cart_entrance", "live_ad_page_load_fail", "click_interacted", "pop_up", "pop_up_cancel", "stream_loadtime", "mnpl_guide_comp_render", "thirdquartile", "customer_feed_pause", "customer_play_start", "customer_feed_break", "click_area_log", "customer_feed_continue", "customer_feed_play", "mnpl_resource_start_preload", "mnpl_resource_finish_preload", "customer_feed_over", "get_preload_ad", "web_inspect_status", "web_report_status", "preload_begin", "preload_end", "open_begin", "open_end", "pangle_live_sdk_monitor", "success", "rifle_load_state", "rifle_uri_load_state", "component_init", "component_release", "ad_lynx_download_sendAdLog", "dynamic2_render", "lynx_card_show", "pop_up_download", "live_shelf_commodity_show", "unity_fe_click", "enter_ads_explain", "adx_ads_switch", "personal_ads_switch", "qc_product_picture_cancel", "qc_product_picture_save", "qc_product_picture_press", "qc_product_detail_show", "qc_price_instruction_click", "qc_edit_sku_num_click", "service_description_page_duration", "enter_business_qualification_page ", "service_description_page_show", "order_words_fe", "qc_payment_mode_show", "qc_click_ali_pay", "qc_district_addr_click", "qc_auto_information_add", "qc_dial_consult_cancel_btn_click", "qc_dial_consult_show", "qc_maomadeng_click", "qc_maomadeng_show", "slide_product_big_picture", "qc_service_description_close", "appstore_manager_request", "preload_video_result", "preload_video_start", "adtrace_bind", "topview_ad_link_match_event", "skip_leisure_interact_render", "click_start_download", "ad_lynx_landing_page_exception", "lynx_page_res_download_monitor_event", "live_fail", "live_over", "render_live_picture_success", "render_live_picture_fail", "live_play_success", "live_play_close", "item_play_pver", "ad_gap_info", "item_play_over", "has_period_first_chance", "enter_live_auto", "mnpl_material_video_scene_show", "ad_rerank", "in_web_click", "post_request_failed", "destroy", "bidding_load", "bidding_receive", "in_web_scroll", "tobsdk_livesdk_live_show", "xigua_ad_rerank", "applink_unity", "top_ad_show", "top_button_show", "skip_button_show", "skip_click", "shake_show", "skip_result", "show_personal_compliance_button_click", "personal_compliance_click", "ad_click_result", "ad_preload_video", "popup_show", "topview_feed_down", "qr_scan", "qr_show", "topview_popup_show", "topview_feed_over", "topview_feed_show", "feed_down", "engine_ad_send", "permission_click", "policy_click", "download_start_click", "mini_playable_style_report", "load_detect", "aweme_show_info", "click_convert_anchor_detail_page", "click_anchor_gift_button", "show_anchor_gift_page", "click_anchor_gift_card", "show_anchor_gift_card", "anchor_convert_button", "show_anchor_page", "search_result_click", "sdk_session_launch", "not_use_app_link_sdk", "click_ios_check", "auto_open", "bind_click_area", "page_load", "show_finish", "next_fresh", "play_ready", "splash_pk_time", "unshow", "feed_show_failed", "othershow_cancel", "lu_cache", "realtime_splash_result", "channel_override_result", "internal_jump_live_status", "mnpl_video_play_backward", "splash_enter_foreground", "splash_enter_background", "button_light", "long_press", "webview_material_missing_key_error", "live_life_project_click_card", "mnpl_click_event", "show_anchor_convert_button", "bdar_log_info", "bdar_ad_request", "bdar_lynx_template_load_time", "bdar_lynx_fallback", "bdar_fetch_template_data", "bdar_lynx_render_time", "bdar_video_play_effective", "bdar_video_first_frame", "bdar_lynx_jsb_error", "invalidate_back_url_monitor_event", "lynx_page_plugin_exception_event", "live_custom_interaction", "pinch", "if_splash_card", "splash_card_show", "card_show_fail", "splash_card_click", "splash_card_close", "wind_icon_click", "excluded", "show_error", "toutiao_ad_receive", "show_ad", "toutiao_ad_excluded", "close_card", "lynx_status", "qpon_join", "apk_download_user", "comment_key_word_show", "v3_show_ad", "show_wish_button", "enterSection", "single_comment_show", "enter_product_detail", "xigua_ad_request", "qpon_apply", "splash_total_duration", "splash_render_duration", "download_template_duration", "homepage_hot", "homepage_follow", "homepage_fresh", "video_play_success", "general_search", "video_render_cost", "single_ad_render_cost", "unexpected_accurate_pause", "mnpl_interact_skip", "web_report_request_url", "web_report_init_status", "first_request", "video_ended", "mnpl_script_error", "open_wechat_failed_shake", "open_wechat_shacke", "open_wechat_success_shake", "options_popup", "close_pers_ads_type", "check_closed_type", "ad_guide_panel", "learn_ads", "learn_adx_ads", "learn_pers_ads", "resume_closed_type", "twist", "open_wechat_shake"};
        sUS = new HashMap(446);
    L6:
        if (r3 >= 446) goto L8;
        sUS.put(r1[r3], 1);
        r3 = r3 + 1;
        goto L6
    }

    public static void pvs(int r2, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r3, long r4) {
        if (so.yiw().mnm().yiw() == false) goto L14;
        long r0 = System.currentTimeMillis() - r4;
        if (r2 != 200) goto L9;
        com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs r5 = Jd.Jd;
        r5.HWd().getAndAdd(r0);
        r5.Ca().incrementAndGet();
        r5.Cwg().getAndAdd(r3.size());
        r5.OhP().getAndAdd(r3.size());
        return;
    L9:
        if (r2 != (-1)) goto L11;
        AtomicLong r6 = Jd.Jd.neB();
    L12:
        r6.getAndAdd(r3.size());
        com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs r7 = Jd.Jd;
        r7.Ye().getAndAdd(r0);
        r7.Zm().incrementAndGet();
        return;
    L11:
        r6 = Jd.Jd.sq();
        goto L12
    }

    private static void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r4, String r5, NB r6) {
        String r0 = pvs(r4);
        if (pvs(r0) == true) goto L10;
        String r1 = NB(r4);
        if (r4.Jd() == 0) goto L7;
        return;
    L7:
        if (r6.pvs() == false) goto L12;
        Jd(r0 + "_" + Mxy(r4) + "_" + r1 + "_" + r5);
        return;
    L12:
        return;
    }

    public static void pvs(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r6, int r7) {
        if (so.yiw().mnm().yiw() == false) goto L24;
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r8 = r6.iterator();     // Catch: Exception -> L16
    L6:
        if (r8.hasNext() == false) goto L14;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r0 = r8.next();     // Catch: Exception -> L16
        if (r0 != null) goto L10;
    L12:
        if (r0 == null) goto L6;
        sUS(r0);     // Catch: Exception -> L16
        goto L6
    L10:
        if (r0.Mxy() == 0) goto L12;
        long r1 = System.currentTimeMillis() - r0.Mxy();     // Catch: Exception -> L16
        com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs r3 = Jd.Jd;     // Catch: Exception -> L16
        r3.ea().incrementAndGet();     // Catch: Exception -> L16
        r3.OyE().getAndAdd(r1);     // Catch: Exception -> L16
        r0.vG(System.currentTimeMillis());     // Catch: Exception -> L16
        goto L12
    L14:
        Jd.Jd.CjQ().getAndAdd(r6.size());     // Catch: Exception -> L16
        return;
    L24:
        return;
    }

    public static void pvs(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r5, int r6, String r7) {
        NB r8 = so.yiw().mnm();
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.icD() == false) goto L35;
        if (r5 != null) goto L8;
        return;
    L8:
        if (vG() == true) goto L38;
        boolean r9 = false;
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r0 = r5.iterator();
    L12:
        if (r0.hasNext() == false) goto L24;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2 = r0.next();
        if (r2.Jd() == 0) goto L15;
        if (r2.Jd() != 1) goto L12;
        icD(r2);
        vG(r2);
        goto L12
    L15:
        JSONObject r10 = r2.yiw();
        pvs(r2);
        if (r2.icD() != 3) goto L19;
        if (r10 == null) goto L20;
        r10.optString("event");
    L20:
        r9 = true;
        goto L12
    L19:
        so(r2);
        Mxy(r2);
        Jd(r2);
        goto L20
    L24:
        pvs(r6);
        r5.size();
        if (r9 == true) goto L37;
    L37:
        return;
    L38:
        return;
    }

    public static void pvs(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r2, String r3) {
        NB r0 = so.yiw().mnm();     // Catch: Exception -> L16
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.yiw() == false) goto L15;
        if (r2 == null) goto L26;
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r4 = r2.iterator();     // Catch: Exception -> L16
    L10:
        if (r4.hasNext() == false) goto L27;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r1 = r4.next();     // Catch: Exception -> L16
        if (r1 == null) goto L10;
        pvs(r1, r3, r0);     // Catch: Exception -> L16
        goto L10
    L27:
        return;
    L26:
        return;
    L15:
        return;
    L16:
        e = move-exception;
        e.getMessage();
    }

    public static void pvs(JSONObject r1, com.bytedance.sdk.component.sUS.pvs.Jd.pvs.pvs r2) {
        NB r0 = so.yiw().mnm();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.icD() == true) goto L7;
        return;
    L7:
        if (NB() == false) goto L12;
        r1.optString("label");
        r2.NB();
        return;
    }

    public static void pvs(boolean r1, int r2, com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3) {
        NB r4 = so.yiw().mnm();
        if (vG() == false) goto L5;
        return;
    L5:
        if (r4 != null) goto L7;
        return;
    L7:
        if (r4.icD() == false) goto L11;
        pvs(r2);
        TextUtils.isEmpty(icD(r3));
        TextUtils.isEmpty(pvs(r3));
        return;
    }

    public static boolean pvs(String r1) {
        HashMap<String, Integer> r0 = sUS;
        if (r0 == null) goto L7;
        if (r1 != null) goto L6;
        return false;
    L6:
        return r0.containsKey(r1);
    L7:
        return false;
    }

    private static String qh(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3) {
        if (r3 != null) goto L5;
    L19:
        return null;
    L5:
        if (r3.yiw() == null) goto L19;
        if (icD() == true) goto L10;
        return null;
    L10:
        JSONObject r1 = r3.yiw();
        if (r3.Jd() != 1) goto L13;
        String r4 = "event_extra";
    L20:
        return new JSONObject(r1.optString(r4)).optString("sdk_session_id");
    L17:
        e = move-exception;
        e.getMessage();
        goto L19
    L13:
        r4 = "ad_extra_data";
        goto L20
    }

    private static synchronized String sUS() {
        monitor-enter(pvs.class);
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L11
        Iterator<String> r2 = Jd.iterator();     // Catch: Throwable -> L11
    L6:
        if (r2.hasNext() == false) goto L8;
        r1.append(r2.next());     // Catch: Throwable -> L11
        r1.append(",");     // Catch: Throwable -> L11
        goto L6
    L8:
        String r3 = r1.toString();     // Catch: Throwable -> L11
        monitor-exit(pvs.class);
        return r3;
    L11:
        th = move-exception;
        throw th;
    }

    public static void sUS(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r10) {
    L21:
        e = move-exception;
        e.getMessage();
        return;
    L4:
        if (r10.Jd() == 0) goto L6;
        return;
    L6:
        if (so.yiw().mnm() != null) goto L8;
        return;
    L8:
        if (so.yiw().mnm().pvs() == false) goto L27;
        JSONObject r1 = r10.yiw();     // Catch: Exception -> L21
        String r2 = pvs(r10);     // Catch: Exception -> L21
        if (pvs(r2) == true) goto L28;
        NB(r10);     // Catch: Exception -> L21
        String r3 = r1.optString("ad_extra_data");     // Catch: Exception -> L21
        if (TextUtils.isEmpty(r3) == true) goto L19;
        JSONObject r4 = new JSONObject(r3);     // Catch: Exception -> L21
        if (TextUtils.isEmpty(r4.optString("will_send_labels")) == false) goto L17;
        r4.put("will_send_labels", vG(r2 + "_" + Mxy(r10)));     // Catch: Exception -> L21
        r4.put("send_success_valid_labels", sUS());     // Catch: Exception -> L21
    L17:
        r1.put("ad_extra_data", r4.toString());     // Catch: Exception -> L21
        return;
    L19:
        JSONObject r5 = new JSONObject();     // Catch: Exception -> L21
        r5.put("will_send_labels", vG(r2 + "_" + Mxy(r10)));     // Catch: Exception -> L21
        r5.put("send_success_valid_labels", sUS());     // Catch: Exception -> L21
        r1.put("ad_extra_data", r5.toString());     // Catch: Exception -> L21
        return;
    L28:
        return;
    }

    public static long so(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3) {
        if (r3 != null) goto L5;
    L14:
        return 0;
    L5:
        if (r3.yiw() == null) goto L14;
        if (icD() == true) goto L15;
        return 0;
    L15:
        return new JSONObject(r3.yiw().optString("ad_extra_data")).optLong("sdk_event_index");
    L12:
        e = move-exception;
        e.getMessage();
        goto L14
    }

    public static int vG(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2) {
        if (r2 != null) goto L5;
    L13:
        return -1;
    L5:
        if (r2.yiw() == null) goto L13;
        if (icD() == true) goto L15;
        return -1;
    L15:
        return new JSONObject(r2.yiw().optString("event_extra")).optInt("stats_index");
    }

    private static synchronized String vG(String r7) {
        monitor-enter(pvs.class);
        LinkedList<String> r1 = vG;     // Catch: Throwable -> L14
        if (r1.size() < 10) goto L7;
        r1.removeFirst();     // Catch: Throwable -> L14
    L7:
        r1.add(r7);     // Catch: Throwable -> L14
        StringBuilder r8 = new StringBuilder();     // Catch: Throwable -> L14
        Iterator<String> r2 = r1.iterator();     // Catch: Throwable -> L14
    L9:
        if (r2.hasNext() == false) goto L11;
        r8.append(r2.next());     // Catch: Throwable -> L14
        r8.append(",");     // Catch: Throwable -> L14
        goto L9
    L11:
        String r9 = r8.toString();     // Catch: Throwable -> L14
        monitor-exit(pvs.class);
        return r9;
    L14:
        th = move-exception;
        throw th;
    }

    public static boolean vG() {
        NB r0 = so.yiw().mnm();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.sUS() != 2) goto L10;
        return true;
    L10:
        return false;
    }

    public static void yiw(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r9) {
        if (so.yiw().mnm().yiw() == false) goto L25;
        Jd.Jd.pvs(System.currentTimeMillis() - r9.so());     // Catch: Exception -> L23
        r9.icD(System.currentTimeMillis());     // Catch: Exception -> L23
        if (r9.Jd() == 0) goto L8;
        return;
    L8:
        if (so.yiw().mnm() != null) goto L10;
        return;
    L10:
        if (so.yiw().mnm().pvs() == false) goto L28;
        String r1 = pvs(r9);     // Catch: Exception -> L23
        if (pvs(r1) == true) goto L29;
        JSONObject r2 = r9.yiw();     // Catch: Exception -> L23
        String r3 = r9.yiw().optString("ad_extra_data");     // Catch: Exception -> L23
        if (TextUtils.isEmpty(r3) == true) goto L21;
        JSONObject r4 = new JSONObject(r3);     // Catch: Exception -> L23
        if (TextUtils.isEmpty(r4.optString("save_success_labels")) == false) goto L19;
        r4.put("save_success_labels", icD(r1 + "_" + Mxy(r9)));     // Catch: Exception -> L23
    L19:
        r2.put("ad_extra_data", r4.toString());     // Catch: Exception -> L23
        return;
    L21:
        JSONObject r5 = new JSONObject();     // Catch: Exception -> L23
        r5.put("save_success_labels", icD(r1 + "_" + Mxy(r9)));     // Catch: Exception -> L23
        r2.put("ad_extra_data", r5.toString());     // Catch: Exception -> L23
        return;
    L29:
        return;
    L28:
        return;
    L25:
        return;
    }
}
