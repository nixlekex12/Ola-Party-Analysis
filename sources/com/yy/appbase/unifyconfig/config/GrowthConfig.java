package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.facebook.ads.AdError;
import com.google.gson.annotations.SerializedName;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class GrowthConfig extends com.yy.appbase.unifyconfig.config.a {

    @SerializedName("web_intercept_data")
    public a a;

    @SerializedName("image_loader_config")
    public ImageLoaderConfig b;

    @SerializedName("image_resize_config")
    public ImageResizeConfig c;

    @Keep
    public static class ImageLoaderConfig {

        @SerializedName("heif")
        public a heif;

        @SerializedName("minSdkVersion")
        public int minSdkVersion;

        public static class a {

            @SerializedName("enable")
            public boolean a;

            @SerializedName("url_black_list")
            public List<String> b;

            @SerializedName("support_host")
            public List<String> c;

            @SerializedName("device_black_list")
            public List<String> d;

            @SerializedName("uid_black_list")
            public List<Long> e;
        }

        public ImageLoaderConfig() {
            this.minSdkVersion = 24;
        }
    }

    @Keep
    public static class ImageResizeConfig {

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("resize_level")
        public List<Integer> levelList;

        public ImageResizeConfig() {
            this.enable = true;
        }
    }

    public static class a {

        @SerializedName("switch_5_16_0")
        public boolean a;

        @SerializedName("enable_cache")
        public boolean b;

        @SerializedName("black_list")
        public List<String> c;

        @SerializedName("white_list")
        public List<String> d;

        @SerializedName("not_support_res_type")
        public List<String> e;
    }

    public GrowthConfig() {
    }

    private void b(JSONObject r1, String r2, String r3, boolean r4) {
        parseBoolValueToKeysAndValues(r1, r2);
        h(r2, r3, r4);
    }

    private void c(JSONObject r1, String r2, String r3, int r4) {
        parseIntValueToKeysAndValues(r1, r2);
        i(r2, r3, r4);
    }

    private void d(JSONObject r1, String r2, String r3, int r4) {
        parseLongValueToKeysAndValues(r1, r2);
        j(r2, r3, r4);
    }

    private void e(JSONObject r1, String r2, String r3) {
        parseStringValueToKeysAndValues(r1, r2);
        k(r2, r3);
    }

    private void f(String r4) {
        GrowthConfig r5 = (GrowthConfig) com.yy.base.utils.json.a.j(r4, GrowthConfig.class);     // Catch: Exception -> L8
        if (r5 == null) goto L13;
        this.a = r5.a;     // Catch: Exception -> L8
        ImageLoaderConfig r0 = r5.b;     // Catch: Exception -> L8
        this.b = r0;     // Catch: Exception -> L8
        this.c = r5.c;     // Catch: Exception -> L8
        if (r0 == null) goto L14;
        com.yy.base.utils.d1.w("image_heif_min_sdk_ver", r0.minSdkVersion);     // Catch: Exception -> L8
        return;
    L14:
        return;
    L13:
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("GrowthConfig", "parseOther error", e, new Object[0]);
    }

    private void g(JSONObject r8) {
        c(r8, "proc_alƒive_delay_time", "proc_alƒive_delay_time", 2);
        c(r8, "net_stat_sampling", "net_stat_sampling", 1000);
        c(r8, "image_stat_sampling", "image_stat_sampling", 100);
        b(r8, "net_quic_enable", "net_quic_enable", true);
        b(r8, "image_quality_switch", "image_quality_switch", false);
        c(r8, "cdn_switch_err_times", "cdn_switch_err_times", 5);
        b(r8, "heic_local_conver_switch", "heic_local_conver_switch", true);
        c(r8, "luban_compress_ignoreby_size", "luban_compress_ignoreby_size", 100);
        c(r8, "compress_quality", "compress_quality", 60);
        c(r8, "ws_ping_interval", "ws_ping_interval", 20);
        c(r8, "ws_pong_lost_times", "ws_pong_lost_times", 2);
        b(r8, "key_https_trust_switch", "key_https_trust_switch", true);
        c(r8, "image_max_http_err_times", "image_max_http_err_times", 3);
        b(r8, "dl_multi_thread_switch", "dl_multi_thread_switch", true);
        c(r8, "dl_thread_num_default", "dl_thread_num_default", 3);
        c(r8, "dl_thread_num_2g", "dl_thread_num_2g", 1);
        c(r8, "dl_thread_num_3g", "dl_thread_num_3g", 2);
        c(r8, "dl_thread_num_4g", "dl_thread_num_4g", 3);
        c(r8, "dl_thread_num_wifi", "dl_thread_num_wifi", 3);
        c(r8, "dl_buf_size", "dl_buf_size", 65536);
        c(r8, "dl_sync_buf_size", "dl_sync_buf_size", 131072);
        b(r8, "video_preload_only_wifi_switch", "video_preload_only_wifi_switch", false);
        b(r8, "video_dash_play_enable", "video_dash_play_enable", false);
        b(r8, "video_player_enable_cronet", "video_player_enable_cronet", false);
        b(r8, "key_push_sdk_ext_report_switch", "key_push_sdk_ext_report_switch", false);
        b(r8, "key_low_phone_video_h264_switch", "key_low_phone_video_h264_switch", false);
        e(r8, "key_video_rate_map", "key_video_rate_map");
        c(r8, "key_video_dl_increment_time", "key_video_dl_increment_time", AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        b(r8, "key_video_pre_upload", "key_video_pre_upload", true);
        b(r8, "enable_upgrade", "enable_upgrade", true);
        b(r8, "key_fb_login_webview", "key_fb_login_webview", false);
        b(r8, "flag_xm_net_receiver", "flag_xm_net_receiver", true);
        b(r8, "key_memory_monitor_switch", "key_memory_monitor_switch", false);
        b(r8, "key_heif_scale_switch", "key_heif_scale_switch", true);
        c(r8, "key_memory_monitor_frequency", "key_memory_monitor_frequency", 180);
        c(r8, "key_memory_monitor_threshold", "key_memory_monitor_threshold", 85);
        c(r8, "grace_error_retry_times", "grace_error_retry_times", 1);
        b(r8, "grace_enable_retry", "grace_enable_retry", true);
        b(r8, "grace_enable_tls_1_3", "grace_enable_tls_1_3", false);
        b(r8, "grace_cronet_timeout_enable", "grace_cronet_timeout_enable", false);
        c(r8, "grace_thread_pool_max_thread_low", "grace_thread_pool_max_thread_low", 32);
        c(r8, "grace_thread_pool_max_thread", "grace_thread_pool_max_thread", 64);
        c(r8, "grace_thread_pool_core_size", "grace_thread_pool_core_size", com.yy.base.utils.u.f() * 2);
        b(r8, "key_enable_report_hiido_white", "key_enable_report_hiido_white", true);
        b(r8, "ws_http_merge", "ws_http_merge", true);
        b(r8, "game_predownload_switch", "game_predownload_switch", false);
        b(r8, "key_matrix_enable", "key_matrix_enable", true);
        b(r8, "key_trace_enable", "key_trace_enable", true);
        b(r8, "key_fps_enable", "key_fps_enable", false);
        c(r8, "key_method_threshold", "key_method_threshold", AdError.SERVER_ERROR_CODE);
        c(r8, "key_block_report_file_size", "key_block_report_file_size", 5120);
        b(r8, "key_gp_service_dialog_show_enable", "key_gp_service_dialog_show_enable", true);
        b(r8, "asset_index_enable_switch", "asset_index_enable_switch", false);
        b(r8, "asset_index_list_cache_switch", "asset_index_list_cache_switch", false);
        b(r8, "key_okhttp_thread_pool_replace", "key_okhttp_thread_pool_replace", false);
        b(r8, "reliable_broadcast", "reliable_broadcast", false);
        b(r8, "web_cdn_intercept_switch", "web_cdn_intercept_switch", false);
        b(r8, "key_glide_executor", "key_glide_executor", false);
        b(r8, "key_pre_connect_enable", "key_pre_connect_enable", true);
        b(r8, "key_dp_cache_switch", "key_dp_cache_switch", true);
        d(r8, "key_dp_cache_expire", "key_dp_cache_expire", 86400);
        b(r8, "key_dp_web_preload_switch", "key_dp_web_preload_switch", false);
        d(r8, "key_push_awake_remain_duration", "key_push_awake_remain_duration", 30000);
        b(r8, "key_dp_google_play_use", "key_dp_google_play_use", false);
        b(r8, "KEY_VIDEO_REQUEST_VERSION", "KEY_VIDEO_REQUEST_VERSION", false);
        e(r8, "push_active_user_shield_id", "push_active_user_shield_id");
        e(r8, "push_noclick_user_shield_id", "push_noclick_user_shield_id");
        e(r8, "grace_cronet_timeout", "grace_cronet_timeout");
        b(r8, "force_use_format", "force_use_format", false);
        b(r8, "KEY_VIDEO_REQUEST_VERSION", "KEY_VIDEO_REQUEST_VERSION", true);
        b(r8, "google_s2s_use_proto", "google_s2s_use_proto", true);
        c(r8, "live_custom_transport", "live_custom_transport", 1);
        b(r8, "gcs_upload_use_grace", "gcs_upload_use_grace", true);
        b(r8, "IS_USE_STS_V2", "IS_USE_STS_V2", true);
        b(r8, "image_url_decode_switch", "image_url_decode_switch", false);
        b(r8, "handle_heif_decode_exc", "handle_heif_decode_exc", false);
        b(r8, "image_loader_use_drawable", "image_loader_use_drawable", false);
        c(r8, "image_loader_network_retry_times", "image_loader_network_retry_times", 1);
        c(r8, "image_loader_retry_times", "image_loader_retry_times", 1);
        b(r8, "append_hago_host_to_backup_517", "append_hago_host_to_backup_517", false);
        c(r8, "register_host_main_percent", "register_host_main_percent", 100);
        c(r8, "register_host_backup_percent", "register_host_backup_percent", 80);
    }

    private void h(String r2, String r3, boolean r4) {
        if (containsKey(r2) == false) goto L6;
        com.yy.base.utils.d1.u(r3, getBoolValue(r2, r4));
        return;
    }

    private void i(String r2, String r3, int r4) {
        if (containsKey(r2) == false) goto L6;
        com.yy.base.utils.d1.w(r3, getIntValue(r2, r4));
        return;
    }

    private void j(String r3, String r4, int r5) {
        if (containsKey(r3) == false) goto L6;
        com.yy.base.utils.d1.x(r4, getLongValue(r3, r5));
        return;
    }

    private void k(String r2, String r3) {
        if (containsKey(r2) == false) goto L6;
        com.yy.base.utils.d1.y(r3, getStringValue(r2));
        return;
    }

    public a a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.GROWTH;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
    L7:
        th = move-exception;
        com.yy.base.logger.m.c("GrowthConfig", "parseConfig error", th, new Object[0]);
        return;
    L3:
        if (com.yy.base.utils.p1.E(r4) == false) goto L5;
        return;
    L5:
        g(com.yy.base.utils.json.a.f(r4));     // Catch: Throwable -> L7
        f(r4);     // Catch: Throwable -> L7
    }
}
