package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.OT;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Ju extends bNS {
    static final ArrayList<String> Jd = null;
    private Set<String> NB;
    public boolean vG;

    static {
        Jd = new ArrayList(Arrays.asList(new String[]{"ja", "en", "ko", "zh", "th", "vi", "id", "ru", "ar", "fr", "de", "it", "es", "hi", "pt", "zh-Hant", "ms", "pl", "tr"}));
    }

    public Ju(bNS.pvs r2) {
        super("tt_sdk_settings.prop", r2);
        this.NB = Collections.synchronizedSet(new HashSet());
    }

    public static Set<String> pvs(Set<String> r3) {
        if (r3 == null) goto L4;
        HashSet r0 = new HashSet();     // Catch: Throwable -> L13
        Iterator<String> r4 = r3.iterator();     // Catch: Throwable -> L13
    L7:
        if (r4.hasNext() == false) goto L12;
        String r1 = r4.next();     // Catch: Throwable -> L13
        if (TextUtils.isEmpty(r1) == true) goto L7;
        r0.add(r1);     // Catch: Throwable -> L13
        goto L7
    L12:
        return r0;
    L4:
        return new HashSet();
    L14:
        return new HashSet();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.NB
    public void pvs(JSONObject r11) {
        NB.pvs r0 = pvs();
        JSONObject r1 = mnm.Lxj().NB();
        JSONObject r3 = r11.optJSONObject("digest");
        if (r3 == null) goto L8;
        if (r1 == null) goto L8;
        if (r3.toString().equals(r1.toString()) == false) goto L8;
        boolean r2 = true;
    L9:
        this.vG = r2;
        if (r3 == null) goto L12;
        r0.pvs("digest", r3.toString());
    L13:
        r0.pvs("data_time", r11.optLong("data_time"));
        if (r11.has("req_inter_min") == false) goto L22;
        long r4 = (r11.optLong("req_inter_min", 10) * 60) * 1000;
        if (r4 >= 0) goto L18;
    L19:
        r4 = 600000;
    L20:
        r0.pvs("req_inter_min", r4);
        goto L22
    L18:
        if (r4 <= 86400000) goto L20;
    L22:
        if (r11.has("lp_new_style") == false) goto L25;
        r0.pvs("landingpage_new_style", r11.optInt("lp_new_style", Integer.MAX_VALUE));
    L25:
        if (r11.has("blank_detect_rate") == false) goto L32;
        int r5 = r11.optInt("blank_detect_rate", 30);
        if (r5 >= 0) goto L29;
    L30:
        r5 = 30;
    L31:
        r0.pvs("blank_detect_rate", r5);
        goto L32
    L29:
        if (r5 <= 100) goto L31;
    L32:
        JSONObject r6 = r11.optJSONObject("feq_policy");
        if (r6 == null) goto L41;
        if (r6.has("duration") == false) goto L38;
        r0.pvs("duration", r6.optLong("duration") * 1000);
    L38:
        if (r6.has("max") == false) goto L41;
        r0.pvs("max", r6.optInt("max"));
    L41:
        if (r11.has("vbtt") == false) goto L43;
        r0.pvs("vbtt", r11.optInt("vbtt", 5));
    L43:
        JSONObject r7 = r11.optJSONObject("abtest");
        if (r7 != null) goto L46;
        mnm.Lxj().yiw();
    L52:
        JSONObject r8 = r11.optJSONObject("log_rate_conf");
        if (r8 == null) goto L58;
        if (r8.has("global_rate") == false) goto L58;
        r0.pvs("global_rate", (float) r8.optDouble("global_rate", 1.0d));
    L58:
        if (r11.has("pyload_h5") == false) goto L61;
        r0.pvs("pyload_h5", r11.optString("pyload_h5"));
    L61:
        if (r11.has("pure_pyload_h5") == false) goto L64;
        r0.pvs("playableLoadH5Url", r11.optString("pure_pyload_h5"));
    L64:
        if (r11.has("ads_url") == false) goto L67;
        r0.pvs("ads_url", r11.optString("ads_url"));
    L67:
        if (r11.has("app_log_url") == false) goto L70;
        r0.pvs("app_log_url", r11.optString("app_log_url"));
    L70:
        if (r11.has("coppa") == false) goto L73;
        int r9 = r11.optInt("coppa", -99);
        com.bytedance.sdk.openadsdk.core.so.icD().Jd(r9);
        r0.pvs("coppa", r9);
    L73:
        if (r11.has("privacy_url") == false) goto L76;
        r0.pvs("policy_url", r11.optString("privacy_url"));
    L76:
        if (r11.has("consent_url") == false) goto L79;
        r0.pvs("consent_url", r11.optString("consent_url"));
    L79:
        if (r11.has("ivrv_downward") == false) goto L82;
        r0.pvs("ivrv_downward", r11.optInt("ivrv_downward", 0));
    L82:
        if (r11.has("dc") == false) goto L84;
        r0.pvs("dc", r11.optString("dc"));
    L84:
        mnm.Lxj().pvs(r11, r0);
        mnm.Lxj().icD(r11, r0);
        if (r11.has("if_both_open") == false) goto L88;
        r0.pvs("if_both_open", r11.optInt("if_both_open", 0));
    L88:
        if (r11.has("support_tnc") == false) goto L91;
        r0.pvs("support_tnc", r11.optInt("support_tnc", 1));
    L91:
        if (r11.has("insert_js_config") == false) goto L94;
        r0.pvs("insert_js_config", r11.optString("insert_js_config", ""));
    L94:
        if (r11.has("max_tpl_cnts") == false) goto L96;
        r0.pvs("max_tpl_cnts", r11.optInt("max_tpl_cnts", 100));
    L96:
        JSONObject r10 = r11.optJSONObject("app_common_config");
        if (r10 == null) goto L141;
        if (r10.has("force_language") == false) goto L106;
        String r12 = r10.optString("force_language");
        if (TextUtils.isEmpty(r12) == true) goto L106;
        if (Jd.contains(r12) == false) goto L106;
        r0.pvs("force_language", r12);
    L106:
        if (r10.has("fetch_tpl_timeout_ctrl") == false) goto L109;
        r0.pvs("fetch_tpl_timeout_ctrl", r10.optInt("fetch_tpl_timeout_ctrl", 3000));
    L109:
        if (r10.has("fetch_tpl_second") == false) goto L112;
        r0.pvs("fetch_tpl_second", r10.optInt("fetch_tpl_second", 0));
    L112:
        if (r10.has("disable_rotate_banner_on_dislike") == false) goto L115;
        r0.pvs("disable_rotate_banner_on_dislike", r10.optInt("disable_rotate_banner_on_dislike", Integer.MAX_VALUE));
    L115:
        if (r10.has("support_gzip") == false) goto L118;
        r0.pvs("support_gzip", r10.optBoolean("support_gzip", false));
    L118:
        if (r10.has("aes_key") == false) goto L121;
        r0.pvs("aes_key", r10.optString("aes_key"));
    L121:
        if (r10.has("support_rtl") == false) goto L124;
        r0.pvs("support_rtl", r10.optBoolean("support_rtl", false));
    L124:
        if (r10.has("ad_revenue_enable") == false) goto L127;
        r0.pvs("ad_revenue_enable", r10.optBoolean("ad_revenue_enable", false));
    L127:
        if (r10.has("gecko_hosts") == false) goto L141;
        this.NB.clear();     // Catch: Throwable -> L138
        JSONArray r13 = r10.optJSONArray("gecko_hosts");     // Catch: Throwable -> L138
        if (r13 != null) goto L131;
    L136:
        this.NB = pvs(this.NB);     // Catch: Throwable -> L138
        r0.pvs("gecko_hosts", r13.toString());     // Catch: Throwable -> L138
        goto L141
    L131:
        if (r13.length() == 0) goto L136;
        int r14 = 0;
    L134:
        if (r14 >= r13.length()) goto L136;
        this.NB.add(r13.getString(r14));     // Catch: Throwable -> L138
        r14 = r14 + 1;     // Catch: Throwable -> L138
    L138:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD("GeckoLog: settings json error ".concat(String.valueOf(th)));
    L141:
        if (r11.has("read_video_from_cache") == false) goto L143;
        r0.pvs("read_video_from_cache", r11.optInt("read_video_from_cache", 1));
    L143:
        vG.pvs(r11.optJSONArray("ad_slot_conf_list"));
        JSONObject r15 = r11.optJSONObject("privacy");
        if (r15 == null) goto L167;
        if (r15.has("ad_enable") == false) goto L149;
        r0.pvs("privacy_ad_enable", r15.optInt("ad_enable", Integer.MAX_VALUE));
    L149:
        if (r15.has("personalized_ad") == false) goto L152;
        r0.pvs("privacy_personalized_ad", r15.optInt("personalized_ad", Integer.MAX_VALUE));
    L152:
        if (r15.has("sladar_enable") == false) goto L155;
        r0.pvs("privacy_sladar_enable", r15.optInt("sladar_enable", Integer.MAX_VALUE));
    L155:
        if (r15.has("app_log_enable") == false) goto L158;
        r0.pvs("privacy_app_log_enable", r15.optInt("app_log_enable", Integer.MAX_VALUE));
    L158:
        if (r15.has("debug_unlock") == false) goto L161;
        r0.pvs("privacy_debug_unlock", r15.optInt("debug_unlock", Integer.MAX_VALUE));
    L161:
        if (r15.has("fields_allowed") == false) goto L167;
        String r16 = r15.optString("fields_allowed", "");
        if (TextUtils.isEmpty(r16) == true) goto L165;
        r0.pvs("privacy_fields_allowed", r16);
        goto L167
    L165:
        r0.pvs("privacy_fields_allowed");
    L167:
        if (r11.has("video_cache_config") == false) goto L170;
        r0.pvs("video_cache_config", r11.optString("video_cache_config"));
    L170:
        if (r11.has("loaded_recall_time") == false) goto L177;
        int r17 = r11.optInt("loaded_recall_time", 0);
        if (r17 == 0) goto L175;
        if (r17 == 1) goto L175;
        r17 = 0;
    L175:
        r0.pvs("loadedCallbackOpportunity", r17);
    L177:
        if (r11.has("load_strategy") == false) goto L184;
        int r18 = r11.optInt("load_strategy", 0);
        if (r18 == 0) goto L182;
        if (r18 == 1) goto L182;
        r18 = 0;
    L182:
        r0.pvs("load_callback_strategy", r18);
    L184:
        if (r11.has("splash_video_load_strategy") == false) goto L192;
        int r19 = r11.optInt("splash_video_load_strategy", 0);
        if (r19 >= 0) goto L188;
    L189:
        r19 = 0;
    L190:
        r0.pvs("splash_video_load_strategy", r19);
        goto L192
    L188:
        if (r19 <= 3) goto L190;
    L192:
        if (r11.has("support_mem_dynamic") == false) goto L199;
        int r20 = r11.optInt("support_mem_dynamic", 0);
        if (r20 == 0) goto L197;
        if (r20 == 1) goto L197;
        r20 = 0;
    L197:
        r0.pvs("support_mem_dynamic", r20);
    L199:
        if (r11.has("allow_blind_mode_request_ad") == false) goto L201;
        r0.pvs("allow_blind_mode_request_ad", r11.optBoolean("allow_blind_mode_request_ad", false));
    L201:
        JSONObject r21 = r11.optJSONObject("bus_con");
        if (r21 == null) goto L252;
        if (r21.has("bus_con_send_log_type") == false) goto L207;
        r0.pvs("bus_con_send_log_type", r21.optInt("bus_con_send_log_type", 1));
    L207:
        if (r21.has("bus_con_sec_type") == false) goto L210;
        r0.pvs("bus_con_sec_type", r21.optInt("bus_con_sec_type", Integer.MAX_VALUE));
    L210:
        if (r21.has("bus_con_dislike_report_raw") == false) goto L213;
        r0.pvs("bus_con_dislike_report_raw", r21.optBoolean("bus_con_dislike_report_raw", false));
    L213:
        if (r21.has("bus_con_adshow_check_enable") == false) goto L216;
        r0.pvs("bus_con_adshow_check_enable", r21.optBoolean("bus_con_adshow_check_enable", true));
    L216:
        if (r21.has("bus_con_tnc_interval") == false) goto L219;
        r0.pvs("bus_con_tnc_interval", r21.optLong("bus_con_tnc_interval", 600000));
    L219:
        if (r21.has("bus_con_token_thread_count") == false) goto L222;
        r0.pvs("bus_con_token_thread_count", r21.optInt("bus_con_token_thread_count", 4));
    L222:
        if (r21.has("bus_con_video_keep_screen_on") == false) goto L225;
        r0.pvs("bus_con_video_keep_screen_on", r21.optInt("bus_con_video_keep_screen_on", 1));
    L225:
        if (r21.has("bus_con_auto_click_delay") == false) goto L228;
        r0.pvs("bus_con_auto_click_delay", r21.optInt("bus_con_auto_click_delay", 3000));
    L228:
        if (r21.has("bus_con_express_host") == false) goto L231;
        r0.pvs("bus_con_express_host", r21.optString("bus_con_express_host", "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/"));
    L231:
        if (r21.has("bus_con_rewardedfull_link") == false) goto L234;
        r0.pvs("bus_con_rewardedfull_link", r21.optInt("bus_con_rewardedfull_link", 0));
    L234:
        if (r21.has("bus_con_check_clz") == false) goto L237;
        r0.pvs("bus_con_check_clz", r21.optString("bus_con_check_clz", ""));
    L237:
        if (r21.has("bus_con_url_check") == false) goto L240;
        r0.pvs("bus_con_url_check", r21.optInt("bus_con_url_check", 1));
    L240:
        if (r21.has("bus_con_behavior_count") == false) goto L243;
        r0.pvs("bus_con_behavior_count", r21.optInt("bus_con_behavior_count", 300));
    L243:
        if (r21.has("bus_con_collect_arbitrage") == false) goto L246;
        r0.pvs("bus_con_collect_arbitrage", r21.optBoolean("bus_con_collect_arbitrage", false));
    L246:
        if (r21.has("bus_con_arbitrage_loading_timeout") == false) goto L249;
        r0.pvs("bus_con_arbitrage_loading_timeout", r21.optInt("bus_con_arbitrage_loading_timeout", HwBuildEx.VersionCodes.CUR_DEVELOPMENT));
    L249:
        if (r21.has("bus_con_arbitrage_loading_alpha") == false) goto L252;
        r0.pvs("bus_con_arbitrage_loading_alpha", (float) r21.optDouble("bus_con_arbitrage_loading_alpha", 1.0d));
    L252:
        if (r11.has("perf_con") == true) goto L346;
    L336:
        JSONObject r22 = new JSONObject();
        r22.put("app_common_config", r10);     // Catch: JSONException -> L339
        r22.put("perf_con", r11.optJSONObject("perf_con"));     // Catch: JSONException -> L339
        r22.put("bus_con", r11.optJSONObject("bus_con"));     // Catch: JSONException -> L339
    L341:
        r0.pvs("core_settings", r22.toString());
        if (r11.has("dual_event_url") == false) goto L344;
        r0.pvs("dual_event_url", r11.optString("dual_event_url"));
    L344:
        r0.pvs();
        mnm.Lxj().gA();
        Jd();
        return;
    L339:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SettingsDefaultRepository", new Object[]{"coreSettingJson", e.getMessage()});
        goto L341
    L346:
        JSONObject r23 = r11.optJSONObject("perf_con");     // Catch: Throwable -> L334
        if (r23 == null) goto L336;
        if (r23.has("perf_con_stats_rate") == false) goto L261;
        String r24 = r23.optString("perf_con_stats_rate");     // Catch: Throwable -> L334
        if (TextUtils.isEmpty(r24) == true) goto L261;
        r0.pvs("perf_con_stats_rate", r24);     // Catch: Throwable -> L334
    L261:
        if (r23.has("perf_con_applog_send") == false) goto L266;
        String r25 = r23.optString("perf_con_applog_send");     // Catch: Throwable -> L334
        if (TextUtils.isEmpty(r25) == true) goto L266;
        r0.pvs("perf_con_applog_send", r25);     // Catch: Throwable -> L334
    L266:
        if (r23.has("perf_con_apm_native") == false) goto L269;
        r0.pvs("perf_con_apm_native", r23.optInt("perf_con_apm_native"));     // Catch: Throwable -> L334
    L269:
        if (r23.has("perf_con_webview_preload_cache") == false) goto L272;
        r0.pvs("perf_con_webview_preload_cache", r23.optInt("perf_con_webview_preload_cache"));     // Catch: Throwable -> L334
    L272:
        if (r23.has("perf_con_webview_preload_cache_v3") == false) goto L275;
        r0.pvs("perf_con_webview_preload_cache_v3", r23.optInt("perf_con_webview_preload_cache_v3"));     // Catch: Throwable -> L334
    L275:
        if (r23.has("perf_con_webview_cache_count") == false) goto L278;
        r0.pvs("perf_con_webview_cache_count", r23.optInt("perf_con_webview_cache_count", 0));     // Catch: Throwable -> L334
    L278:
        if (r23.has("perf_con_webview_cache_count_v3") == false) goto L281;
        r0.pvs("perf_con_webview_cache_count_v3", r23.optInt("perf_con_webview_cache_count_v3", 0));     // Catch: Throwable -> L334
    L281:
        if (r23.has("perf_con_thread_stack_size") == false) goto L287;
        int r26 = r23.optInt("perf_con_thread_stack_size");     // Catch: Throwable -> L334
        if (r26 < (-524288)) goto L287;
        if (r26 > 0) goto L287;
        r0.pvs("perf_con_thread_stack_size", r26);     // Catch: Throwable -> L334
    L287:
        if (r23.has("perf_con_use_new_thread_pool") == false) goto L290;
        r0.pvs("perf_con_use_new_thread_pool", r23.optInt("perf_con_use_new_thread_pool", 0));     // Catch: Throwable -> L334
    L290:
        if (r23.has("perf_con_thread_pool_config") == false) goto L295;
        String r27 = r23.optString("perf_con_thread_pool_config");     // Catch: Throwable -> L334
        if (TextUtils.isEmpty(r27) == true) goto L295;
        r0.pvs("perf_con_thread_pool_config", r27);     // Catch: Throwable -> L334
    L295:
        if (r23.has("perf_con_is_new_net_thread") == false) goto L298;
        r0.pvs("perf_con_is_new_net_thread", r23.optInt("perf_con_is_new_net_thread", 0));     // Catch: Throwable -> L334
    L298:
        if (r23.has("perf_con_use_prop") == false) goto L301;
        OT.pvs(r23.optInt("perf_con_use_prop", 1));     // Catch: Throwable -> L334
    L301:
        if (r23.has("perf_con_adlog_expire_time") == false) goto L304;
        r0.pvs("perf_con_adlog_expire_time", r23.optLong("perf_con_adlog_expire_time"));     // Catch: Throwable -> L334
    L304:
        if (r23.has("perf_con_adlog_turn_off_retry_ad") == false) goto L307;
        r0.pvs("perf_con_adlog_turn_off_retry_ad", r23.optLong("perf_con_adlog_turn_off_retry_ad"));     // Catch: Throwable -> L334
    L307:
        if (r23.has("perf_con_adlog_turn_off_retry_stats") == false) goto L310;
        r0.pvs("perf_con_adlog_turn_off_retry_stats", r23.optLong("perf_con_adlog_turn_off_retry_stats"));     // Catch: Throwable -> L334
    L310:
        if (r23.has("perf_con_applog_rate") == false) goto L313;
        r0.pvs("perf_con_applog_rate", r23.optString("perf_con_applog_rate"));     // Catch: Throwable -> L334
    L313:
        if (r23.has("perf_con_track_url_strategy") == false) goto L316;
        r0.pvs("perf_con_track_url_strategy", r23.optString("perf_con_track_url_strategy"));     // Catch: Throwable -> L334
    L316:
        if (r23.has("perf_con_drawable_code") == false) goto L319;
        r0.pvs("perf_con_drawable_code", r23.optInt("perf_con_drawable_code", 0));     // Catch: Throwable -> L334
    L319:
        if (r23.has("perf_con_close_button_delay_check_time") == false) goto L322;
        r0.pvs("perf_con_close_button_delay_check_time", r23.optInt("perf_con_close_button_delay_check_time", -1));     // Catch: Throwable -> L334
    L322:
        if (r23.has("perf_con_drop2rt_skip_label_list") == false) goto L325;
        r0.pvs("perf_con_drop2rt_skip_label_list", r23.optString("perf_con_drop2rt_skip_label_list"));     // Catch: Throwable -> L334
    L325:
        if (r23.has("perf_con_crypt_V4_get_ad") == false) goto L328;
        r0.pvs("perf_con_crypt_V4_get_ad", r23.optBoolean("perf_con_crypt_V4_get_ad", false));     // Catch: Throwable -> L334
    L328:
        if (r23.has("perf_con_crypt_V4_applog") == false) goto L331;
        r0.pvs("perf_con_crypt_V4_applog", r23.optBoolean("perf_con_crypt_V4_applog", false));     // Catch: Throwable -> L334
    L331:
        if (r23.has("perf_con_crypt_V4") == false) goto L336;
        r0.pvs("perf_con_crypt_V4", r23.optBoolean("perf_con_crypt_V4", false));     // Catch: Throwable -> L334
    L334:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("SettingsDefaultRepository", th.getMessage());
        goto L336
    L46:
        if (r7.has("version") == false) goto L49;
        r0.pvs("ab_test_version", r7.optString("version"));
    L49:
        if (r7.has(RemoteMessageConst.MessageBody.PARAM) == false) goto L52;
        r0.pvs("ab_test_param", r7.optString(RemoteMessageConst.MessageBody.PARAM));
        goto L52
    L12:
        r0.pvs("digest");
    L8:
        r2 = false;
        goto L9
    }
}
