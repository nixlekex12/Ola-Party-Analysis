package com.yy.appbase.unifyconfig.config;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.unifyconfig.BssCode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class x8 extends a {
    public x8() {
    }

    public static /* synthetic */ void a() {
        b();
    }

    private static /* synthetic */ void b() {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.U));
    }

    private void c(String r24) {
        if (com.yy.base.utils.p1.E(r24) == false) goto L6;
        com.yy.base.logger.m.l("PerformanceConfigData", "config empty!", new Object[0]);
        return;
    L6:
        this.mConfigContent = r24;
        if (com.yy.base.g.f == false) goto L9;
        com.yy.base.logger.m.l("PerformanceConfigData", "config:%s", new Object[]{r24});
    L62:
        JSONObject r2 = com.yy.base.utils.json.a.f(r24);     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "autorecycle");     // Catch: JSONException -> L55
        parseIntValueToKeysAndValues(r2, "loglevel");     // Catch: JSONException -> L55
        parseIntValueToKeysAndValues(r2, "lowloglevel");     // Catch: JSONException -> L55
        parseIntValueToKeysAndValues(r2, "lowphoneact");     // Catch: JSONException -> L55
        parseIntValueToKeysAndValues(r2, "bigimagerecyclesize");     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "bigimagerecycle");     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "exitkill");     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "xiaoxiaolerecord");     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "collectdownload");     // Catch: JSONException -> L55
        parseIntValueToKeysAndValues(r2, "gamecachemaxsize");     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "wsclientgzip");     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "storeasize");     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "msgcollect");     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "msglistcollect");     // Catch: JSONException -> L55
        parseIntValueToKeysAndValues(r2, "msglisttime");     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "globalperfcollect");     // Catch: JSONException -> L55
        parseBoolValueToKeysAndValues(r2, "usewebp");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "pkmatchretry");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "pkmatchtime");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "globalpcreporttime");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "globalpcsavetime");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "globalpcjudgewin");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "globalnetimage");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "globalnetimagenew");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "globalnetws");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "globalnethttp");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "gameuseclientws");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "facebooklogintype");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "normalmetric");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "normalmetricpercent");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "perfmetric");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "perfmetricpercent");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "nethttpmetric");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "nethttpmetricpercent");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "netwsmetric");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "netwsmetricpercent");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "useoldfeedback");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "chat_session_unread_opt");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "facebookloginprotect");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "googleloginprotect");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "shortcuts");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "instagrams");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "gameprotect");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "application_crash_swit");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "patch_host");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "imageusehttp");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "usehttpprotect");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "lrrretryswitch");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "lrrretrytimes");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "lrrfirstct");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "lrrsecondct");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "lrrfthreect");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "second_friend_list_switch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "crashfd");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "crashsvg");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "logintipstype");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "useoldLangselect");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "hiidoinitapp");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "loginuseip");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "checkwhenneterror");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "shownetunavailabletips");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "googleloginnetretry");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "yyvoice_room_adjust_value");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "room_screen_send_frequency");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "hywebpre");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "hago_photo_switch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "network_diagnosis");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "httpipretry");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "netdiag_errortimes");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "enable_audio_high_quality");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "enable_media_mode");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "enable_prefetch_stream");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_isSupportLinkMic");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_isSupportLinkMicHago");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "key_linkmic_delaytimer");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "voice_commute_mode");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "mute_invalid_audio");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "delete_expired_msg");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_virtualscene_preload_v1");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "ktv_singers_only_show_all");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "samecity_list_city_from_geocoder");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "ktv_composer_and_writer_show");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "session_page_delay");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "gameproxycollect");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "dnscollect");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "accountlogin");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "md5string");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "test_net_switch");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "test_net_url");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "test_net_quic_url");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "test_net_tlsv1_3_url");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "test_net_body_length");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "test_net_host");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "test_net_method");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "test_net_uri_list");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "test_net_quic_percent");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "test_net_host_map");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "test_net_need_stat");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "cdn_switch");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "cdn_host_list_percent");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "hywebpre");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "hywebinterept");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "hywebpendantinterept");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "webpreloadNum");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "storage_warning_value");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "cunreadrefresh");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "googlelogintype");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "imagegetusewangsu");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "openserverproxy");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "normalhttpproxyback");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "serverpingtimegap");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "proxyjudgetype");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "usesystemping");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "cdndownloadusehttp");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "webviewhardware");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "collecttemporarydata");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "imageloaderusenewpool");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "gamehttpusenewpool");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "useconnectpollpercent");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "crashprotectswitch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "yytaskcrashreport2");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "yytaskexetimeout");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "yytaskwaittimeout");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "crashprotecttimes");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "slientdownloadlimit");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "KLCWSSO");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "KSAHF");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "KLCWSSO");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "open_memory_log");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "crash_log_size");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "radio_live_code_rate");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "radio_anchor_use_high_quality");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "radioWatchCheck");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "groupmetrics");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "webviewreusev2");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "webviewreusetime");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "webviewprecreate");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "webviewstartloadopt");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "webprerender");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "ktvmetrics");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "svgaautopause");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "ingrayver");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_proce_hot_switch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_loginfnap");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "httperrorpercent");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "delay_register_non_core_controllers");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_error_request_report");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "keybbson");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "enable_window_swipe");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "x2c_switch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_user_enter_action_switch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "starupidlequeue");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "anruploadlogs");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "countryusehago");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "keyGameThreadInspector");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "keyAsyncDestroySlObject");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "keyAsyncWriteV8Bytecode");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "keyDbInSubThread");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "webincremental");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_removetoken_by_host");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "wsTokenProtectNew");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "keyUseExecutorNew2");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_sp_load_use_executor");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "keynetopenthreadopt");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "keysharepref_monitor");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "threadPriorityAdjust");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "pageview_recovery_opt3");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "homepagepreload_opt");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "keyvoiceandtextchannelExist");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "videoshowreactiontime");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "adjustensureradippresenter");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "wsrequestresend");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "andPermissionFix");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_is_udbtwo_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "imageemptyurl2");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "imageuseourexcutornew");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "imagedecodefix");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "enableclearpresenter");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "yytaskexecutefix");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "windowattacheventadjust");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "channellogswitch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "miniviewshowtimeadjust");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "heart_monitor_times_in_three_min");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "heart_monitor_stat_retry");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "heart_monitor_open_retry");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_hiido_group_report");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "float_notify_toast_priority_switch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_log_upload");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "udb_hosts");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "key_memory_size_calculate");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "notify_size");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "game_home_crash");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_auto_recycle_svga");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "page_speed_monitor_three_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "server_not_found_enable_2");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "basic_perf_sample_three_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "basic_perf_fps_sample_three_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "page_response_op_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "business_risk_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "business_super_risk_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "use_our_executor_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "use_bg_timer_handler_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "use_new_thread_priority_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "hook_thread_pool_two_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "hook_handler_thread_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "abtest_op_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "hook_one_thread_two_enable");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "page_response_thread_op_three_enable");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "key_download_limited_speed");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "key_download_normal_speed");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "split_rpc_set");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "crash_sdk_anr_check_interval");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "relation_change_notify_asyn");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "HIIDO_REPORT_AFTER_INIT_ENABLE");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "svga_loader_lru_use_v2");     // Catch: JSONException -> L53
        parseStringValueToKeysAndValues(r2, "svga_loader_config");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "cancel_webview_on_ssl_error");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "force_redirect_https");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "game_server_keep_alive_count");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "game_server_keep_alive_count_middle");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "game_server_keep_alive_count_low");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "unity_game_service_use_bind_switch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "unity_fps_statistic_switch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "crash_sdk_log_append_mlog");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "game_report_log_when_startrt_error");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "game_process_auto_restart");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "game_process_watch_dog_switch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_rpc_backoff_switch");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "key_rpc_backoff_time");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "disable_pre_init_ad_sdk_google");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "disable_pre_init_ad_sdk_pangle");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_system_exit");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_adjust_kvo_thread_priority");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_close_anr_sample");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_set_fb_executor");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "remove_texture_when_pause");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "phone_type_opt");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_high_frequency_request ");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "network_core_thread_count");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "unity_use_global_game_view");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "game_disable_preload_so");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "key_use_android_gif_drawable_lib");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "yyrt_is_wait_in_work");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "network_core_thread_count");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "coroutine_hook_switch");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "webview_renderprocess_gone_catch");     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "webview_renderprocess_gone_retry_count");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "force_scene_opt_on_mem_warn");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "use_new_trim_mem");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "init_hg_router_async");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "sync_init_crash_protecter");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "catch_risk_crash");     // Catch: JSONException -> L53
        parseBoolValueToKeysAndValues(r2, "finished_error_activity");     // Catch: JSONException -> L53
        int r13 = getIntValue("loglevel", -1);     // Catch: JSONException -> L53
        int r3 = getIntValue("lowloglevel", -1);     // Catch: JSONException -> L53
        if (r13 == (-1)) goto L15;
        com.yy.base.utils.d1.w("loglevel", r13);     // Catch: JSONException -> L53
    L15:
        if (r3 == (-1)) goto L18;
        com.yy.base.utils.d1.w("lowloglevel", r3);     // Catch: JSONException -> L53
    L18:
        if (containsKey("recycleimageOn") == false) goto L21;
        com.yy.base.utils.d1.u("recycleimageOn", getBoolValue("recycleimageOn", false));     // Catch: JSONException -> L53
    L21:
        if (containsKey("bigimagerecycle") == false) goto L24;
        com.yy.base.utils.d1.u("bigimagerecycle", getBoolValue("bigimagerecycle", false));     // Catch: JSONException -> L53
    L24:
        if (containsKey("autorecycle") == false) goto L27;
        com.yy.base.utils.d1.u("localresrecycle", getBoolValue("autorecycle", true));     // Catch: JSONException -> L53
    L27:
        if (containsKey("exitkill") == false) goto L30;
        com.yy.base.utils.d1.u("exitkillprocess", getBoolValue("exitkill", true));     // Catch: JSONException -> L53
    L30:
        if (containsKey("collectdownload") == false) goto L33;
        com.yy.base.utils.d1.u("collectdownload", getBoolValue("collectdownload", true));     // Catch: JSONException -> L53
    L33:
        if (containsKey("gamecachemaxsize") == false) goto L39;
        int r7 = getIntValue("gamecachemaxsize", 100);     // Catch: JSONException -> L53
        if (r7 >= 50) goto L37;
        r7 = 50;
    L37:
        com.yy.base.utils.d1.w("gamecachemaxsize", r7);     // Catch: JSONException -> L53
    L39:
        if (containsKey("wsclientgzip") == false) goto L41;
        com.yy.base.utils.d1.u("wsclientgzip", getBoolValue("wsclientgzip", true));     // Catch: JSONException -> L53
    L41:
        d("keyUseExecutorNew2", "keyUseExecutorNew2", false);     // Catch: JSONException -> L53
        d("key_sp_load_use_executor", "key_sp_load_use_executor", false);     // Catch: JSONException -> L53
        d("keynetopenthreadopt", "keynetopenthreadopt", true);     // Catch: JSONException -> L53
        d("threadPriorityAdjust", "threadPriorityAdjust", true);     // Catch: JSONException -> L53
        e("pageview_recovery_opt3", "pageview_recovery_opt3", 1);     // Catch: JSONException -> L53
        e("homepagepreload_opt", "homepagepreload_opt", -1);     // Catch: JSONException -> L53
        e("crash_sdk_anr_check_interval", "crash_sdk_anr_check_interval", -1);     // Catch: JSONException -> L53
        d("keysharepref_monitor", "keysharepref_monitor", true);     // Catch: JSONException -> L53
        d("globalperfcollect", "globalperfcollect", false);     // Catch: JSONException -> L53
        d("msgcollect", "msgcollect", false);     // Catch: JSONException -> L53
        d("msglistcollect", "msglistcollect", false);     // Catch: JSONException -> L53
        e("msglisttime", "msglisttime", 300);     // Catch: JSONException -> L53
        d("usewebp", "usewebp", true);     // Catch: JSONException -> L53
        d("storeasize", "checksasize", true);     // Catch: JSONException -> L53
        d("countryusehago", "countryusehago", true);     // Catch: JSONException -> L53
        e("pkmatchtime", "pkmatchgametime", 8);     // Catch: JSONException -> L53
        d("pkmatchretry", "pkmatchgameretry", true);     // Catch: JSONException -> L53
        d("globalpcjudgewin", "globalpcjudgewin", true);     // Catch: JSONException -> L53
        e("globalpcsavetime", "globalpcsavetime", JosStatusCodes.RTN_CODE_COMMON_ERROR);     // Catch: JSONException -> L53
        e("globalpcreporttime", "globalpcreporttime", 300000);     // Catch: JSONException -> L53
        d("globalnetimage", "globalnetimage", false);     // Catch: JSONException -> L53
        d("keyGameThreadInspector", "keyGameThreadInspector", false);     // Catch: JSONException -> L53
        d("keyAsyncDestroySlObject", "keyAsyncDestroySlObject", true);     // Catch: JSONException -> L53
        d("keyAsyncWriteV8Bytecode", "keyAsyncWriteV8Bytecode", true);     // Catch: JSONException -> L53
        d("keyDbInSubThread", "keyDbInSubThread", true);     // Catch: JSONException -> L53
        d("globalnetimagenew", "globalnetimagenew", false);     // Catch: JSONException -> L53
        d("globalnethttp", "globalnethttp", false);     // Catch: JSONException -> L53
        d("globalnetws", "globalnetws", false);     // Catch: JSONException -> L53
        d("gameuseclientws", "gameuseclientws", true);     // Catch: JSONException -> L53
        e("facebooklogintype", "facebooklogintype", 1);     // Catch: JSONException -> L53
        d("normalmetric", "normalmetricswitch", true);     // Catch: JSONException -> L53
        e("normalmetricpercent", "normalmetricpercent", 100);     // Catch: JSONException -> L53
        d("nethttpmetric", "httpmetricswitch", true);     // Catch: JSONException -> L53
        e("nethttpmetricpercent", "httpmetricpercent", 100);     // Catch: JSONException -> L53
        d("netwsmetric", "wsmetricswitch", true);     // Catch: JSONException -> L53
        e("netwsmetricpercent", "wsmetricpercent", 100);     // Catch: JSONException -> L53
        d("perfmetric", "perfmetricswitch", true);     // Catch: JSONException -> L53
        e("perfmetricpercent", "perfmetricpercent", 100);     // Catch: JSONException -> L53
        d("useoldfeedback", "useoldfeedback", false);     // Catch: JSONException -> L53
        d("chat_session_unread_opt", "chat_session_unread_opt", true);     // Catch: JSONException -> L53
        d("googleloginnetretry", "gloginnetretry", false);     // Catch: JSONException -> L53
        d("googleloginprotect", "googleloginprotect", false);     // Catch: JSONException -> L53
        d("facebookloginprotect", "facebookloginprotect", false);     // Catch: JSONException -> L53
        d("instagrams", "instagram", true);     // Catch: JSONException -> L53
        d("shortcuts", "shortcutswitch", true);     // Catch: JSONException -> L53
        d("gameprotect", "gameprotect", true);     // Catch: JSONException -> L53
        d("application_crash_swit", "application_crash_swit", false);     // Catch: JSONException -> L53
        f("patch_host", "patch_host");     // Catch: JSONException -> L53
        d("imageusehttp", "imageusehttp", false);     // Catch: JSONException -> L53
        d("usehttpprotect", "usehttpprotect", true);     // Catch: JSONException -> L53
        e("second_friend_list_switch", "second_friend_list_switch", 0);     // Catch: JSONException -> L53
        d("crashfd", "crashcfd", false);     // Catch: JSONException -> L53
        d("crashsvg", "crashsvg", true);     // Catch: JSONException -> L53
        e("logintipstype", "logintipstype", 1);     // Catch: JSONException -> L53
        d("useoldLangselect", "useoldgamelangselect", false);     // Catch: JSONException -> L53
        d("hiidoinitapp", "hiidoinitapp", false);     // Catch: JSONException -> L53
        d("loginuseip", "loginuseip", true);     // Catch: JSONException -> L53
        d("checkwhenneterror", "checkwhenneterror", true);     // Catch: JSONException -> L53
        d("shownetunavailabletips", "shownetunavailabletips", true);     // Catch: JSONException -> L53
        e("yyvoice_room_adjust_value", "yyvoice_room_value", 10);     // Catch: JSONException -> L53
        d("hywebpre", "hywebpre", false);     // Catch: JSONException -> L53
        d("hywebinterept", "hywebinterept", true);     // Catch: JSONException -> L53
        d("hywebpendantinterept", "hywebpendantinterept", true);     // Catch: JSONException -> L53
        e("room_screen_send_frequency", "room_screen_send_frequency", 3000);     // Catch: JSONException -> L53
        e("hago_photo_switch", "hago_photo_switch", 0);     // Catch: JSONException -> L53
        d("network_diagnosis", "network_diagnosis", false);     // Catch: JSONException -> L53
        d("httpipretry", "httpipretry", false);     // Catch: JSONException -> L53
        e("netdiag_errortimes", "netdiag_errortimes", 5);     // Catch: JSONException -> L53
        d("session_page_delay", "session_page_delay", false);     // Catch: JSONException -> L53
        d("gameproxycollect", "gameproxycollect", false);     // Catch: JSONException -> L53
        d("dnscollect", "dnscollect", false);     // Catch: JSONException -> L53
        d("md5string", "md5string", true);     // Catch: JSONException -> L53
        parseIntValueToKeysAndValues(r2, "test_net_dns_switch");     // Catch: JSONException -> L53
        f("test_net_url", "test_net_url");     // Catch: JSONException -> L53
        e("test_net_body_length", "test_net_body_length", 0);     // Catch: JSONException -> L53
        f("test_net_host", "test_net_host");     // Catch: JSONException -> L53
        e("test_net_method", "test_net_method", 0);     // Catch: JSONException -> L53
        f("test_net_uri_list", "test_net_uri_list");     // Catch: JSONException -> L53
        e("test_net_quic_percent", "test_net_quic_percent", 50);     // Catch: JSONException -> L53
        f("test_net_host_map", "test_net_host_map");     // Catch: JSONException -> L53
        e("test_net_need_stat", "test_net_need_stat", 1);     // Catch: JSONException -> L53
        d("cdn_switch", "cdn_switch", false);     // Catch: JSONException -> L53
        f("cdn_host_list_percent", "cdn_host_list_percent");     // Catch: JSONException -> L53
        d("accountlogin", "accountlogin", true);     // Catch: JSONException -> L53
        e("webpreloadNum", "webpreloadNum", 3);     // Catch: JSONException -> L53
        e("storage_warning_value", "storage_warning_value", 30);     // Catch: JSONException -> L53
        d("imagegetusewangsu", "imagegetusewangsu", false);     // Catch: JSONException -> L53
        e("googlelogintype", "googlelogintype", 7);     // Catch: JSONException -> L53
        d("openserverproxy", "openserverproxy", true);     // Catch: JSONException -> L53
        d("normalhttpproxyback", "normalhttpproxyback", true);     // Catch: JSONException -> L53
        e("serverpingtimegap", "serverpingtimegap", 30);     // Catch: JSONException -> L53
        e("proxyjudgetype", "proxyjudgetype", 1);     // Catch: JSONException -> L53
        d("usesystemping", "usesystemping", false);     // Catch: JSONException -> L53
        d("cdndownloadusehttp", "cdndownloadusehttp", true);     // Catch: JSONException -> L53
        d("webviewhardware", "webviewhardware", true);     // Catch: JSONException -> L53
        d("collecttemporarydata", "collecttemporarydata", false);     // Catch: JSONException -> L53
        d("imageloaderusenewpool", "imageloaderusenewpool", true);     // Catch: JSONException -> L53
        d("gamehttpusenewpool", "gamehttpusenewpool", true);     // Catch: JSONException -> L53
        e("useconnectpollpercent", "useconnectpollpercent", 100);     // Catch: JSONException -> L53
        d("crashprotectswitch", "crashprotectswitch", false);     // Catch: JSONException -> L53
        d("yytaskcrashreport2", "yytaskcrashreport2", true);     // Catch: JSONException -> L53
        e("yytaskexetimeout", "yytaskexetimeout", JosStatusCodes.RTN_CODE_COMMON_ERROR);     // Catch: JSONException -> L53
        e("yytaskwaittimeout", "yytaskwaittimeout", AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: JSONException -> L53
        e("crashprotecttimes", "crashprotecttimes", 2);     // Catch: JSONException -> L53
        e("slientdownloadlimit", "slientdownloadlimit", 100);     // Catch: JSONException -> L53
        d("KLCWSSO", "KLCWSSO", true);     // Catch: JSONException -> L53
        d("KSAHF", "KSAHF", true);     // Catch: JSONException -> L53
        d("KLCWSSO", "KLCWSSO", true);     // Catch: JSONException -> L53
        d("open_memory_log", "open_memory_log", false);     // Catch: JSONException -> L53
        e("crash_log_size", "crash_log_size", 512);     // Catch: JSONException -> L53
        d("webviewreusev2", "webviewreusev2", true);     // Catch: JSONException -> L53
        e("webviewreusetime", "webviewreusetime", 15);     // Catch: JSONException -> L53
        d("webviewprecreate", "webviewprecreate", false);     // Catch: JSONException -> L53
        d("webviewstartloadopt", "webviewstartloadopt", true);     // Catch: JSONException -> L53
        d("cunreadrefresh", "cunreadrefresh", true);     // Catch: JSONException -> L53
        d("webprerender", "webprerender", true);     // Catch: JSONException -> L53
        d("groupmetrics", "groupmetrics", false);     // Catch: JSONException -> L53
        d("ktvmetrics", "ktvmetrics", false);     // Catch: JSONException -> L53
        d("keybbson", "keybbson", false);     // Catch: JSONException -> L53
        e("svgaautopause", "svgaautopause", 1);     // Catch: JSONException -> L53
        f("ingrayver", "ingrayver");     // Catch: JSONException -> L53
        d("anruploadlogs", "anruploadlogs", true);     // Catch: JSONException -> L53
        d("key_proce_hot_switch", "key_proce_hot_switch", false);     // Catch: JSONException -> L53
        d("key_loginfnap", "key_loginfnap", false);     // Catch: JSONException -> L53
        e("httperrorpercent", "httperrorpercent", 0);     // Catch: JSONException -> L53
        d("delay_register_non_core_controllers", "delay_register_non_core_controllers", false);     // Catch: JSONException -> L53
        d("key_error_request_report", "key_error_request_report", false);     // Catch: JSONException -> L53
        d("enable_window_swipe", "enable_window_swipe", false);     // Catch: JSONException -> L53
        e("radio_live_code_rate", "radio_live_code_rate", 2);     // Catch: JSONException -> L53
        e("radioWatchCheck", "radioWatchCheck", HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: JSONException -> L53
        d("radio_anchor_use_high_quality", "radio_anchor_use_high_quality", true);     // Catch: JSONException -> L53
        d("x2c_switch", "x2c_switch", true);     // Catch: JSONException -> L53
        d("key_user_enter_action_switch", "key_user_enter_action_switch", true);     // Catch: JSONException -> L53
        d("starupidlequeue", "starupidlequeue", true);     // Catch: JSONException -> L53
        if (com.yy.base.env.l.E() == false) goto L44;
        boolean r8 = true;
    L45:
        d("webincremental", "webincremental", r8);     // Catch: JSONException -> L53
        d("key_removetoken_by_host", "key_removetoken_by_host", false);     // Catch: JSONException -> L53
        d("wsTokenProtectNew", "wsTokenProtectNew", true);     // Catch: JSONException -> L53
        d("keyvoiceandtextchannelExist", "keyvoiceandtextchannelExist", true);     // Catch: JSONException -> L53
        d("adjustensureradippresenter", "adjustensureradippresenter", false);     // Catch: JSONException -> L53
        d("wsrequestresend", "wsrequestresend", false);     // Catch: JSONException -> L53
        d("andPermissionFix", "andPermissionFix", true);     // Catch: JSONException -> L53
        d("imageemptyurl2", "imageemptyurl2", false);     // Catch: JSONException -> L53
        d("imageuseourexcutornew", "imageuseourexcutornew", false);     // Catch: JSONException -> L53
        d("imagedecodefix", "imagedecodefix", true);     // Catch: JSONException -> L53
        d("windowattacheventadjust", "windowattacheventadjust", true);     // Catch: JSONException -> L53
        d("miniviewshowtimeadjust", "miniviewshowtimeadjust", true);     // Catch: JSONException -> L53
        d("key_is_udbtwo_enable", "key_is_udbtwo_enable", false);     // Catch: JSONException -> L53
        f("udb_hosts", "key_udb_hosts");     // Catch: JSONException -> L53
        d("key_hiido_group_report", "key_hiido_group_report", false);     // Catch: JSONException -> L53
        d("key_memory_size_calculate", "key_memory_size_calculate", true);     // Catch: JSONException -> L53
        d("key_isSupportLinkMicHago", "key_isSupportLinkMicHago", false);     // Catch: JSONException -> L53
        d("key_isSupportLinkMic", "key_isSupportLinkMic", false);     // Catch: JSONException -> L53
        d("key_log_upload", "key_log_upload", false);     // Catch: JSONException -> L53
        e("key_linkmic_delaytimer", "key_linkmic_delaytimer", 0);     // Catch: JSONException -> L53
        d("delete_expired_msg", "delete_expired_msg", true);     // Catch: JSONException -> L53
        d("key_virtualscene_preload_v1", "key_virtualscene_preload_v1", false);     // Catch: JSONException -> L53
        d("enableclearpresenter", "enableclearpresenter", true);     // Catch: JSONException -> L53
        d("notify_size", "notify_size", true);     // Catch: JSONException -> L53
        e("game_home_crash", "game_home_crash", 1);     // Catch: JSONException -> L53
        d("key_auto_recycle_svga", "key_auto_recycle_svga", true);     // Catch: JSONException -> L53
        d("yytaskexecutefix", "yytaskexecutefix", false);     // Catch: JSONException -> L53
        d("channellogswitch", "channellogswitch", false);     // Catch: JSONException -> L53
        d("float_notify_toast_priority_switch", "float_notify_toast_priority_switch", false);     // Catch: JSONException -> L53
        e("heart_monitor_times_in_three_min", "heart_monitor_times_in_three_min", 25);     // Catch: JSONException -> L53
        d("heart_monitor_stat_retry", "heart_monitor_stat_retry", true);     // Catch: JSONException -> L53
        d("heart_monitor_open_retry", "heart_monitor_open_retry", true);     // Catch: JSONException -> L53
        d("page_speed_monitor_three_enable", "page_speed_monitor_three_enable", false);     // Catch: JSONException -> L53
        d("server_not_found_enable_2", "server_not_found_enable_2", false);     // Catch: JSONException -> L53
        d("basic_perf_sample_three_enable", "basic_perf_sample_three_enable", false);     // Catch: JSONException -> L53
        d("basic_perf_fps_sample_three_enable", "basic_perf_fps_sample_three_enable", false);     // Catch: JSONException -> L53
        d("page_response_op_enable", "page_response_op_enable", false);     // Catch: JSONException -> L53
        d("business_risk_enable", "business_risk_enable", false);     // Catch: JSONException -> L53
        d("business_super_risk_enable", "business_super_risk_enable", false);     // Catch: JSONException -> L53
        d("use_our_executor_enable", "use_our_executor_enable", false);     // Catch: JSONException -> L53
        d("use_bg_timer_handler_enable", "use_bg_timer_handler_enable", false);     // Catch: JSONException -> L53
        d("use_new_thread_priority_enable", "use_new_thread_priority_enable", false);     // Catch: JSONException -> L53
        d("hook_thread_pool_two_enable", "hook_thread_pool_two_enable", false);     // Catch: JSONException -> L53
        d("hook_one_thread_two_enable", "hook_one_thread_two_enable", false);     // Catch: JSONException -> L53
        d("hook_handler_thread_enable", "hook_handler_thread_enable", false);     // Catch: JSONException -> L53
        d("abtest_op_enable", "abtest_op_enable", false);     // Catch: JSONException -> L53
        d("page_response_thread_op_three_enable", "page_response_thread_op_three_enable", false);     // Catch: JSONException -> L53
        d("disable_imgloader_resume_func", "disable_imgloader_resume_func", true);     // Catch: JSONException -> L53
        e("key_download_limited_speed", "key_download_limited_speed", -1);     // Catch: JSONException -> L53
        e("key_download_normal_speed", "key_download_normal_speed", -1);     // Catch: JSONException -> L53
        d("split_rpc_set", "split_rpc_set", com.yy.base.env.l.E());     // Catch: JSONException -> L53
        d("relation_change_notify_asyn", "relation_change_notify_asyn", true);     // Catch: JSONException -> L53
        d("HIIDO_REPORT_AFTER_INIT_ENABLE", "HIIDO_REPORT_AFTER_INIT_ENABLE", true);     // Catch: JSONException -> L53
        e("cancel_webview_on_ssl_error", "cancel_webview_on_ssl_error", 0);     // Catch: JSONException -> L53
        e("force_redirect_https", "force_redirect_https", 1);     // Catch: JSONException -> L53
        e("game_server_keep_alive_count", "game_server_keep_alive_count", 2);     // Catch: JSONException -> L53
        e("game_server_keep_alive_count_middle", "game_server_keep_alive_count_middle", 1);     // Catch: JSONException -> L53
        e("game_server_keep_alive_count_low", "game_server_keep_alive_count_low", 1);     // Catch: JSONException -> L53
        d("key_high_frequency_request ", "key_high_frequency_request ", true);     // Catch: JSONException -> L53
        if (r13 != (-1)) goto L50;
        if (r3 != (-1)) goto L50;
        if (containsKey("facebooklogintype") == true) goto L50;
    L51:
        f("svga_loader_config", "svga_loader_config");     // Catch: JSONException -> L53
        d("svga_loader_lru_use_v2", "svga_loader_lru_use_v2", true);     // Catch: JSONException -> L53
        d("unity_game_service_use_bind_switch", "unity_game_service_use_bind_switch", true);     // Catch: JSONException -> L53
        d("unity_fps_statistic_switch", "unity_fps_statistic_switch", true);     // Catch: JSONException -> L53
        d("crash_sdk_log_append_mlog", "crash_sdk_log_append_mlog", false);     // Catch: JSONException -> L53
        d("game_report_log_when_startrt_error", "game_report_log_when_startrt_error", false);     // Catch: JSONException -> L53
        d("game_process_auto_restart", "game_process_auto_restart", false);     // Catch: JSONException -> L53
        d("game_process_watch_dog_switch", "game_process_watch_dog_switch", false);     // Catch: JSONException -> L53
        d("key_rpc_backoff_switch", "key_rpc_backoff_switch", true);     // Catch: JSONException -> L53
        e("key_rpc_backoff_time", "key_rpc_backoff_time", 0);     // Catch: JSONException -> L53
        d("unity_use_global_game_view", "unity_use_global_game_view", false);     // Catch: JSONException -> L53
        d("game_disable_preload_so", "game_disable_preload_so", false);     // Catch: JSONException -> L53
        d("yyrt_is_wait_in_work", "yyrt_is_wait_in_work", true);     // Catch: JSONException -> L53
        d("key_use_android_gif_drawable_lib", "key_use_android_gif_drawable_lib", true);     // Catch: JSONException -> L53
        d("disable_pre_init_ad_sdk_google", "disable_pre_init_ad_sdk_google", true);     // Catch: JSONException -> L53
        d("disable_pre_init_ad_sdk_pangle", "disable_pre_init_ad_sdk_pangle", true);     // Catch: JSONException -> L53
        e("network_core_thread_count", "network_core_thread_count", com.yy.base.utils.u.f() * 2);     // Catch: JSONException -> L53
        d("key_system_exit", "key_system_exit", false);     // Catch: JSONException -> L53
        d("key_adjust_kvo_thread_priority", "key_adjust_kvo_thread_priority", true);     // Catch: JSONException -> L53
        d("key_close_anr_sample", "key_close_anr_sample", false);     // Catch: JSONException -> L53
        d("key_set_fb_executor", "key_set_fb_executor", true);     // Catch: JSONException -> L53
        d("remove_texture_when_pause", "remove_texture_when_pause", false);     // Catch: JSONException -> L53
        d("phone_type_opt", "phone_type_opt", false);     // Catch: JSONException -> L53
        d("coroutine_hook_switch", "coroutine_hook_switch", true);     // Catch: JSONException -> L53
        d("webview_renderprocess_gone_catch", "webview_renderprocess_gone_catch", true);     // Catch: JSONException -> L53
        e("webview_renderprocess_gone_retry_count", "webview_renderprocess_gone_retry_count", 3);     // Catch: JSONException -> L53
        d("force_scene_opt_on_mem_warn", "force_scene_opt_on_mem_warn", true);     // Catch: JSONException -> L53
        d("use_new_trim_mem", "use_new_trim_mem", true);     // Catch: JSONException -> L53
        d("init_hg_router_async", "init_hg_router_async", false);     // Catch: JSONException -> L53
        d("sync_init_crash_protecter", "sync_init_crash_protecter", true);     // Catch: JSONException -> L53
        d("catch_risk_crash", "catch_risk_crash", true);     // Catch: JSONException -> L53
        d("finished_error_activity", "finished_error_activity", true);     // Catch: JSONException -> L53
        com.yy.base.utils.c1.e();     // Catch: JSONException -> L53
        com.yy.base.taskexecutor.u.W(new w8());     // Catch: JSONException -> L53
        return;
    L50:
        com.yy.appbase.util.i.a("PerfConfig");     // Catch: JSONException -> L53
        goto L51
    L44:
        r8 = false;
    L53:
        e = move-exception;
        JSONException r4 = e;
        Object r5 = "PerformanceConfigData";
    L57:
        com.yy.base.logger.m.e(r5, r4);
        if (com.yy.base.utils.g.e() == true) goto L61;
        return;
    L61:
        throw new RuntimeException(r4);
    L55:
        e = move-exception;
        r4 = e;
        r5 = "PerformanceConfigData";
        goto L57
    L9:
        com.yy.base.logger.m.l("PerformanceConfigData", "config size:%d", new Object[]{Integer.valueOf(r24.length())});
        goto L62
    }

    private void d(String r2, String r3, boolean r4) {
        if (containsKey(r2) == false) goto L11;
        com.yy.base.utils.d1.u(r3, getBoolValue(r2, r4));     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.e("PerformanceConfigData", e);
        return;
    }

    private void e(String r2, String r3, int r4) {
        if (containsKey(r2) == false) goto L11;
        com.yy.base.utils.d1.w(r3, getIntValue(r2, r4));     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.e("PerformanceConfigData", e);
        return;
    }

    private void f(String r2, String r3) {
        if (containsKey(r2) == false) goto L11;
        com.yy.base.utils.d1.y(r3, getStringValue(r2));     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.e("PerformanceConfigData", e);
        return;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.PERFORMANCE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r1) {
        c(r1);
    }
}
