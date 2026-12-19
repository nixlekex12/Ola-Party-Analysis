package com.applovin.impl.sdk;

import android.os.Bundle;
import android.view.View;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.ar;
import com.applovin.impl.be;
import com.applovin.impl.ce;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.de;
import com.applovin.impl.ee;
import com.applovin.impl.ie;
import com.applovin.impl.jo;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.t3;
import com.applovin.impl.ve;
import com.applovin.impl.zp;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdkUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h implements AppLovinCommunicatorSubscriber, AppLovinCommunicatorPublisher {
    private final k a;
    private final AppLovinCommunicator b;

    h(k r3) {
        this.a = r3;
        AppLovinCommunicator r0 = AppLovinCommunicator.getInstance(k.k());
        this.b = r0;
        if (((Boolean) r3.a(oj.E6)).booleanValue() == false) goto L6;
        r0.a(r3);
        r0.subscribe(this, jo.a);
        return;
    }

    private Bundle a(be r6) {
        Bundle r0 = new Bundle();
        r0.putString("id", r6.Q());
        r0.putString("network_name", r6.c());
        r0.putString("max_ad_unit_id", r6.getAdUnitId());
        r0.putString("third_party_ad_placement_id", r6.S());
        r0.putString("ad_format", r6.getFormat().getLabel());
        BundleUtils.putStringIfValid("creative_id", r6.getCreativeId(), r0);
        BundleUtils.putStringIfValid("adomain", r6.u(), r0);
        BundleUtils.putStringIfValid("dsp_name", r6.getDspName(), r0);
        if (r6.X() == false) goto L6;
        BundleUtils.putStringIfValid("hybrid_ad_format", r6.H().getLabel(), r0);
    L6:
        if (r6.Y() == false) goto L10;
        String r1 = r6.getNetworkName();
        String r2 = "custom_js_network_name";
    L8:
        r0.putString(r2, r1);
    L12:
        r0.putAll(JsonUtils.toBundle(r6.w()));
        String r3 = "N/A";
        if ((r6 instanceof ie) == false) goto L29;
        View r4 = null;
        if ((r6 instanceof ce) == false) goto L18;
        r4 = ((ce) r6).x();
    L25:
        if (r4 == null) goto L27;
        r3 = ar.a(r4);
    L27:
        r0.putString("ad_view", r3);
    L31:
        return r0;
    L18:
        if ((r6 instanceof ee) == false) goto L25;
        ee r7 = (ee) r6;
        if (r7.r0() == true) goto L25;
        if (r7.l0() == null) goto L24;
        r4 = r7.l0();
        goto L25
    L24:
        r4 = r7.m0();
        goto L25
    L29:
        if ((r6 instanceof de) == false) goto L31;
        Bundle r8 = ((de) r6).j0().getBundle("applovin_ad_view_info");
        r0.putString("ad_view", BundleUtils.getString("ad_view_address", "N/A", r8));
        r0.putString("video_view", BundleUtils.getString("video_view_address", "N/A", r8));
        goto L31
    L10:
        if ("CUSTOM_NETWORK_SDK".equalsIgnoreCase(r6.c()) == false) goto L12;
        r1 = r6.getNetworkName();
        r2 = "custom_sdk_network_name";
        goto L8
    }

    public void a() {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("privacy_setting_updated") == true) goto L8;
        return;
    L8:
        a(new Bundle(), "privacy_setting_updated");
    }

    public void a(Bundle r3, String r4) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber(r4) == true) goto L8;
        return;
    L8:
        AppLovinCommunicatorMessage r5 = CommunicatorMessageImpl.create(r3, r4, this);
        this.b.getMessagingService().publish(r5);
    }

    public void a(be r3, String r4) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("ad_callback_blocked_after_hidden") == true) goto L8;
        return;
    L8:
        Bundle r5 = a(r3);
        r5.putString("callback_name", r4);
        a(r5, "ad_callback_blocked_after_hidden");
    }

    public void a(MaxAdapter.InitializationStatus r4, String r5) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("adapter_initialization_status") == true) goto L8;
        return;
    L8:
        Bundle r0 = new Bundle();
        r0.putString("adapter_class", r5);
        r0.putInt("init_status", r4.getCode());
        a(r0, "adapter_initialization_status");
    }

    public void a(String r4, String r5) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("network_sdk_version_updated") == true) goto L8;
        return;
    L8:
        Bundle r0 = new Bundle();
        r0.putString("adapter_class", r5);
        r0.putString(HianalyticsBaseData.SDK_VERSION, r4);
        a(r0, "network_sdk_version_updated");
    }

    public void a(String r4, String r5, int r6, Object r7, String r8, boolean r9) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("receive_http_response") == true) goto L8;
        return;
    L8:
        Bundle r0 = new Bundle();
        r0.putString("id", r4);
        r0.putString(RemoteMessageConst.Notification.URL, r5);
        r0.putInt("code", r6);
        r0.putBundle("body", JsonUtils.toBundle(r7));
        r0.putBoolean("success", r9);
        BundleUtils.putString("error_message", r8, r0);
        a(r0, "receive_http_response");
    }

    public void a(String r4, String r5, String r6) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("responses") == true) goto L8;
        return;
    L8:
        String r7 = JsonUtils.maybeConvertToIndentedString(r6, 2);
        String r8 = JsonUtils.maybeConvertToIndentedString(r4, 2);
        Bundle r0 = new Bundle();
        r0.putString("request_url", r5);
        r0.putString("request_body", r7);
        r0.putString("response", r8);
        a(r0, "responses");
    }

    public void a(List r4) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("live_networks_updated") == true) goto L8;
        return;
    L8:
        if (r4 != null) goto L10;
    L14:
        a(Bundle.EMPTY, "live_networks_updated");
        return;
    L10:
        if (r4.isEmpty() == true) goto L14;
        Bundle r0 = new Bundle();
        r0.putStringArrayList("live_networks", new ArrayList(r4));
        a(r0, "live_networks_updated");
    }

    public void a(JSONObject r6, boolean r7) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("safedk_init") == true) goto L8;
        return;
    L8:
        Bundle r0 = new Bundle();
        r0.putString("sdk_key", this.a.d0());
        r0.putString("applovin_random_token", this.a.c0());
        r0.putString("compass_random_token", this.a.p());
        if (AppLovinSdkUtils.isTablet(k.k()) == false) goto L11;
        String r2 = "tablet";
    L12:
        r0.putString("device_type", r2);
        r0.putString("init_success", String.valueOf(r7));
        r0.putParcelableArrayList("installed_mediation_adapters", JsonUtils.toBundle(ve.a(this.a)));
        JSONObject r8 = JsonUtils.getJSONObject(r6, "communicator_settings", null);
        Bundle r9 = (Bundle) r0.clone();
        r9.putString("user_id", this.a.t0().c());
        JSONObject r10 = JsonUtils.getJSONObject(r8, "safedk_settings", new JSONObject());
        if (((Boolean) this.a.a(oj.F6)).booleanValue() == true) goto L15;
        JSONObject r3 = new JSONObject();
        JsonUtils.putBoolean(r3, "deactivated", true);
        JsonUtils.putJSONObject(r10, "safeDKDeactivation", r3);
    L15:
        r9.putBundle("settings", JsonUtils.toBundle(r10));
        this.a.L();
        if (t.a() == false) goto L18;
        this.a.L().a("CommunicatorService", "Sending \"safedk_init\" message: " + r0);
    L18:
        a(r9, "safedk_init");
        return;
    L11:
        r2 = "phone";
        goto L12
    }

    public boolean a(String r2) {
        return jo.a.contains(r2);
    }

    public void b(be r4) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("max_revenue_events") == true) goto L8;
        return;
    L8:
        Bundle r0 = a(r4);
        r0.putAll(JsonUtils.toBundle(r4.P()));
        r0.putString("country_code", this.a.q().getCountryCode());
        if (this.a.r0() == null) goto L11;
        BundleUtils.putStringIfValid("user_segment", this.a.r0().getName(), r0);
    L11:
        a(r0, "max_revenue_events");
    }

    public void b(be r4, String r5) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("max_ad_events") == true) goto L8;
        return;
    L8:
        Bundle r6 = a(r4);
        r6.putString("type", r5);
        this.a.L();
        if (t.a() == false) goto L11;
        this.a.L().a("CommunicatorService", "Sending \"max_ad_events\" message: " + r6);
    L11:
        a(r6, "max_ad_events");
    }

    public void b(String r4, String r5) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("user_info") == true) goto L8;
        return;
    L8:
        Bundle r0 = new Bundle(2);
        r0.putString("user_id", StringUtils.emptyIfNull(r4));
        r0.putString("applovin_random_token", r5);
        a(r0, "user_info");
    }

    public void b(List r4) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.b.hasSubscriber("test_mode_networks_updated") == true) goto L8;
        return;
    L8:
        if (r4 != null) goto L10;
    L14:
        a(Bundle.EMPTY, "test_mode_networks_updated");
        return;
    L10:
        if (r4.isEmpty() == true) goto L14;
        Bundle r0 = new Bundle();
        r0.putStringArrayList("test_mode_networks", new ArrayList(r4));
        a(r0, "test_mode_networks_updated");
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "applovin_sdk";
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r24) {
        if (((Boolean) this.a.a(oj.E6)).booleanValue() == true) goto L6;
        return;
    L6:
        if ("send_http_request".equalsIgnoreCase(r24.getTopic()) == false) goto L12;
        Bundle r1 = r24.getMessageData();
        Map<String, String> r6 = BundleUtils.toStringMap(r1.getBundle("query_params"));
        Map<String, Object> r5 = BundleUtils.toMap(r1.getBundle("post_body"));
        Map<String, String> r4 = BundleUtils.toStringMap(r1.getBundle("headers"));
        String r8 = r1.getString("id", "");
        if (r5.containsKey("sdk_key") == true) goto L10;
        r5.put("sdk_key", this.a.d0());
    L10:
        this.a.Z().e(new com.applovin.impl.sdk.network.d.b().d(r1.getString(RemoteMessageConst.Notification.URL)).a(r1.getString("backup_url")).b(r6).c(r5).a(r4).a(((Boolean) this.a.a(oj.j5)).booleanValue()).b(r8).a());
        return;
    L12:
        if ("send_http_request_v2".equalsIgnoreCase(r24.getTopic()) == false) goto L51;
        Bundle r2 = r24.getMessageData();
        String r9 = r2.getString("http_method", "POST");
        if (r2.containsKey("timeout_sec") == false) goto L16;
        long r10 = TimeUnit.SECONDS.toMillis(r2.getLong("timeout_sec"));
    L17:
        int r11 = r2.getInt("retry_count", ((Integer) this.a.a(oj.t3)).intValue());
        if (r2.containsKey("retry_delay_sec") == false) goto L20;
        long r12 = TimeUnit.SECONDS.toMillis(r2.getLong("retry_delay_sec"));
    L21:
        Map<String, String> r7 = BundleUtils.toStringMap(r2.getBundle("query_params"));
        long r16 = r12;
        if ("GET".equalsIgnoreCase(r9) == true) goto L24;
        Map<String, Object> r13 = BundleUtils.toMap(r2.getBundle("post_body"));
        if (r2.getBoolean("include_data_collector_info", true) == true) goto L34;
        r10 = r10;
        r11 = r11;
    L45:
        com.applovin.impl.sdk.network.a.C0141a r3 = com.applovin.impl.sdk.network.a.a(this.a).b(r2.getString(RemoteMessageConst.Notification.URL)).a(r2.getString("backup_url")).b(r7).c(r9).a(BundleUtils.toStringMap(r2.getBundle("headers")));
        if (r13 == null) goto L48;
        JSONObject r14 = new JSONObject(r13);
    L49:
        this.a.l0().a(new t3(r24.getPublisherId(), r3.a(r14).c((int) r10).a(r11).b((int) r16).a(new JSONObject()).a(r2.getBoolean("is_encoding_enabled", false)).a(), this.a), sm.b.f);
        return;
    L48:
        r14 = null;
        goto L49
    L34:
        if (this.a.y() == null) goto L36;
        Map r15 = this.a.y().b();
        Map r17 = this.a.y().d();
    L38:
        if (r17.containsKey("idfv") == false) goto L43;
        if (r17.containsKey("idfv_scope") == false) goto L43;
        String r18 = (String) r17.get("idfv");
        Integer r19 = (Integer) r17.get("idfv_scope");
        r19.intValue();
        r17.remove("idfv");
        r17.remove("idfv_scope");
        r15.put("idfv", r18);
        r15.put("idfv_scope", r19);
    L43:
        r15.put("server_installed_at", this.a.a(oj.t));
        r15.put("sdk_key", this.a.d0());
        r13.put("app", r15);
        r13.put("device", r17);
        goto L45
    L36:
        r15 = this.a.x().A();
        r17 = this.a.x().l();
        goto L38
    L24:
        if (r2.getBoolean("include_data_collector_info", true) == true) goto L26;
    L30:
        r10 = r10;
        r11 = r11;
        r13 = null;
        goto L45
    L26:
        if (this.a.y() == null) goto L28;
        Map r20 = this.a.y().a(null, false, false);
    L29:
        r7.putAll(BundleUtils.toStringMap(CollectionUtils.toBundle(r20)));
        goto L30
    L28:
        r20 = this.a.x().a(null, false, false);
        goto L29
    L20:
        r12 = ((Long) this.a.a(oj.u3)).longValue();
        goto L21
    L16:
        r10 = ((Long) this.a.a(oj.s3)).longValue();
        goto L17
    L51:
        if ("set_ad_request_query_params".equalsIgnoreCase(r24.getTopic()) == false) goto L54;
        this.a.i().addCustomQueryParams(zp.a(BundleUtils.toMap(r24.getMessageData())));
        return;
    L54:
        if ("set_ad_request_post_body".equalsIgnoreCase(r24.getTopic()) == false) goto L57;
        this.a.i().setCustomPostBody(BundleUtils.toJSONObject(r24.getMessageData()));
        return;
    L57:
        if ("set_mediate_request_post_body_data".equalsIgnoreCase(r24.getTopic()) == false) goto L64;
        this.a.S().setCustomPostBodyData(BundleUtils.toJSONObject(r24.getMessageData()));
        return;
    }
}
