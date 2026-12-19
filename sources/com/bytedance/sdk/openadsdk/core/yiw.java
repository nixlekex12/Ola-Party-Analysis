package com.bytedance.sdk.openadsdk.core;

/* JADX INFO: loaded from: classes2.dex */
public class yiw {
    public static String pvs(int r1) {
        if (r1 == (-16)) goto L173;
        if (r1 == (-15)) goto L171;
        if (r1 != 117) goto L9;
        return "dynamic1 render time_out";
    L9:
        if (r1 != 118) goto L11;
        return "dynamic1 render error";
    L11:
        if (r1 != 127) goto L13;
        return "dynamic2 render time_out";
    L13:
        if (r1 != 128) goto L15;
        return "dynamic2 render error";
    L15:
        if (r1 != 137) goto L17;
        return "ugen render time_out";
    L17:
        if (r1 != 138) goto L19;
        return "ugen render error";
    L19:
        if (r1 == 201) goto L157;
        if (r1 == 202) goto L155;
        if (r1 != 10002) goto L25;
        return "load time out";
    L25:
        if (r1 == 10003) goto L150;
        switch(r1) {
            case -100: goto L149;
            case 113: goto L146;
            case 123: goto L144;
            case 133: goto L142;
            case 20001: goto L141;
            case 40000: goto L139;
            case 40001: goto L137;
            case 40002: goto L135;
            case 40003: goto L133;
            case 40004: goto L131;
            case 40005: goto L129;
            case 40006: goto L127;
            case 40007: goto L125;
            case 40008: goto L123;
            case 40009: goto L121;
            case 40010: goto L119;
            case 40011: goto L117;
            case 40012: goto L115;
            case 40013: goto L113;
            case 40014: goto L111;
            case 40015: goto L109;
            case 40016: goto L107;
            case 40017: goto L115;
            case 40018: goto L105;
            case 40019: goto L103;
            case 40020: goto L101;
            case 40021: goto L99;
            case 40022: goto L97;
            case 40023: goto L95;
            case 40024: goto L93;
            case 40026: goto L91;
            case 40028: goto L89;
            case 40034: goto L87;
            case 40042: goto L85;
            case 40052: goto L83;
            case 50001: goto L81;
            case 60007: goto L79;
            default: goto L27;
        };
    L27:
        switch(r1) {
            case -12: goto L77;
            case -11: goto L75;
            case -10: goto L73;
            case -9: goto L71;
            case -8: goto L69;
            case -7: goto L67;
            case -6: goto L65;
            case -5: goto L63;
            case -4: goto L61;
            case -3: goto L59;
            case -2: goto L57;
            case -1: goto L55;
            default: goto L28;
        };
    L28:
        switch(r1) {
            case 101: goto L53;
            case 102: goto L51;
            case 103: goto L49;
            case 104: goto L47;
            case 105: goto L45;
            case 106: goto L43;
            case 107: goto L41;
            case 108: goto L39;
            case 109: goto L37;
            default: goto L29;
        };
    L29:
        switch(r1) {
            case 60001: goto L35;
            case 60002: goto L33;
            default: goto L31;
        };
    L31:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_unknow");
    L33:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_code_click_event_error");
    L35:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_ror_code_show_event_error");
    L37:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_template_load_fail");
    L39:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_reder_ad_load_timeout");
    L41:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_render_fail_timeout");
    L43:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_render_fail_unknown");
    L45:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_render_fail_template_parse_error");
    L47:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_render_fail_meta_invalid");
    L49:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_render_diff_template_invalid");
    L51:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_render_main_template_invalid");
    L53:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_render_render_parse_error");
    L55:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_parse_fail");
    L57:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_net_error");
    L59:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_no_ad_parse");
    L61:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_ad_data_error");
    L63:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_banner_ad_load_image_error");
    L65:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_insert_ad_load_image_error");
    L67:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_splash_ad_load_image_error");
    L69:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_frequent_call_erroe");
    L71:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_request_body_error");
    L73:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_splash_cache_parse_error");
    L75:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_splash_cache_expired_error");
    L77:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_splash_not_have_cache_error");
    L142:
        return "ugen parse error";
    L144:
        return "dynamic2 parse error";
    L146:
        return "dynamic1 parse error";
    L79:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_verify_reward");
    L81:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_sys_error");
    L83:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_empty_content");
    L85:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_interstitial_version");
    L87:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_bidding_type");
    L89:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_update_version");
    L91:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_device_ip");
    L93:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_union_sdk_too_old");
    L95:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_union_os_error");
    L97:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_origin_ad_error");
    L99:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_apk_sign_check_error");
    L101:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_new_register_limit");
    L103:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_adtype_differ");
    L105:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_package_name");
    L107:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_slot_id_app_id_differ");
    L109:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_request_invalid");
    L111:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_redirect");
    L113:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_splash_ad_type");
    L115:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_access_method_pass");
    L117:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_ad_type");
    L119:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_media_type");
    L121:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_media_id");
    L123:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_image_size");
    L125:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_code_adcount_error");
    L127:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_adslot_id_error");
    L129:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_adslot_size_empty");
    L131:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_adslot_empty");
    L133:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_wap_empty");
    L135:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_app_empty");
    L137:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_request_pb_error");
    L139:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_content_type");
    L141:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_no_ad");
    L149:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_init_setting_config_not_complete");
    L150:
        return "resource error";
    L155:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_load_creative_icon_error");
    L157:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_load_creative_icon_response_error");
    L171:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_lack_android_manifest_configuration");
    L173:
        return com.bytedance.sdk.component.utils.uc.pvs(mnm.pvs(), "tt_error_ad_able_false_msg");
    L174:
        return "";
    }
}
