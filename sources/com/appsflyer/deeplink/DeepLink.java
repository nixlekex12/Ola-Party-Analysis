package com.appsflyer.deeplink;

import androidx.annotation.Nullable;
import com.huawei.hms.adapter.internal.CommonCode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DeepLink {
    public final JSONObject AFInAppEventParameterName;

    private DeepLink(JSONObject r1) {
        this.AFInAppEventParameterName = r1;
    }

    public static DeepLink AFKeystoreWrapper(Map<String, String> r99) throws JSONException {
        Set<String> r0 = r99.keySet();
        r0.removeAll(Arrays.asList(new String[]{"install_time", "pid", "c", "af_prt", "af_mp", "clickid", "af_siteid", "af_sub_siteid", "af_click_lookback", "af_viewthrough_lookback", "af_keywords", "af_cost_model", "af_cost_currency", "af_cost_value", "af_r", "af_web_dp", "af_force_deeplink", "af_ref", "is_incentivized", "af_param_forwarding", "is_retargeting", "af_reengagement_window", "is_branded_link", "is_universal_link", "af_generated_clk", CommonCode.MapKey.TRANSACTION_ID, "af_fp_lookback_window", "af_vt_fp_lookback_window", "af_fp_priority", "af_generate_clk", "af_inactivity_window", "af_ol_red", "af_attr", "af_ol_lp", "af_blank_red", "af_source", "af_lp_src", "af_src_browser", "af_tranid", "af_wrt_clk", "af_ua", "af_ip", "af_lang", "advertising_id", "sha1_advertising_id", "md5_advertising_id", "android_id", "sha1_android_id", "md5_android_id", "imei", "sha1_imei", "md5_imei", "oaid", "sha1_oaid", "md5_oaid", "af_android_url", "sha1_el", "fire_advertising_id", "sha1_fire_advertising_id", "idfa", "md5_idfa", "af_ios_url", "af_ios_fallback", "sha1_idfa", "mac", "sha1_mac", "af_banner", "af_slk_web_endpoint", "af_chrome_lp", "af_android_custom_url", "af_ios_custom_url", "af_enc_data", "engmnt_source", "redirect_response_data", "shortlink", "advertiserId", "sha1_advertiserId", "advertiser_id", "sha1_advertiser_id", "muid", "idfv", "md5_idfv", "sha1_idfv", "af_installpostback", "http_referrer", "af_model", "af_os", "md5_advertiserId", "af_video_total_length", "af_video_played_length", "af_playable_played_length", "af_ad_time_viewed", "af_ad_displayed_percent", "af_audio_total_length", "af_audio_played_length", "af_status", "af_web_id", "af_deeplink"}));
        HashMap r1 = new HashMap();
        Iterator<String> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L7;
        String r3 = r2.next();
        r1.put(r3, r99.get(r3));
        goto L4
    L7:
        return values(new JSONObject(r1));
    }

    public static DeepLink values(JSONObject r4) throws JSONException {
        JSONObject r1 = r4.optJSONObject("custom_params");
        if (r1 == null) goto L9;
        r4.remove("custom_params");
        Iterator<String> r0 = r1.keys();
    L6:
        if (r0.hasNext() == false) goto L9;
        String r2 = r0.next();
        r4.put(r2, r1.opt(r2));
    L9:
        return new DeepLink(r4);
    }

    @Nullable
    public String getAfSub1() {
        Object r0 = this.AFInAppEventParameterName.opt("af_sub1");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    @Nullable
    public String getAfSub2() {
        Object r0 = this.AFInAppEventParameterName.opt("af_sub2");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    @Nullable
    public String getAfSub3() {
        Object r0 = this.AFInAppEventParameterName.opt("af_sub3");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    @Nullable
    public String getAfSub4() {
        Object r0 = this.AFInAppEventParameterName.opt("af_sub4");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    @Nullable
    public String getAfSub5() {
        Object r0 = this.AFInAppEventParameterName.opt("af_sub5");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    @Nullable
    public String getCampaign() {
        Object r0 = this.AFInAppEventParameterName.opt("campaign");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    @Nullable
    public String getCampaignId() {
        Object r0 = this.AFInAppEventParameterName.opt("campaign_id");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    public JSONObject getClickEvent() {
        return this.AFInAppEventParameterName;
    }

    @Nullable
    public String getClickHttpReferrer() {
        Object r0 = this.AFInAppEventParameterName.opt("click_http_referrer");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    @Nullable
    public String getDeepLinkValue() {
        Object r0 = this.AFInAppEventParameterName.opt("deep_link_value");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    @Nullable
    public String getMatchType() {
        Object r0 = this.AFInAppEventParameterName.opt("match_type");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    @Nullable
    public String getMediaSource() {
        Object r0 = this.AFInAppEventParameterName.opt("media_source");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (String) r0;
    }

    @Nullable
    public String getStringValue(String r3) {
        Object r4 = this.AFInAppEventParameterName.opt(r3);
        if (r4 != JSONObject.NULL) goto L5;
        r4 = null;
    L5:
        if (r4 != null) goto L8;
        return null;
    L8:
        return String.valueOf(r4);
    }

    @Nullable
    public Boolean isDeferred() {
        Object r0 = this.AFInAppEventParameterName.opt("is_deferred");
        if (r0 != JSONObject.NULL) goto L6;
        r0 = null;
    L6:
        return (Boolean) r0;
    }

    public String toString() {
        return this.AFInAppEventParameterName.toString();
    }
}
