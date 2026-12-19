package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f4 implements AppLovinCommunicatorSubscriber, AppLovinCommunicatorPublisher {
    private final com.applovin.impl.sdk.k a;
    private final l4 b;
    private List c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[g4.a.values().length];
            a = r0;
            r0[g4.a.c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[g4.a.b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static class b {
        private boolean a;
        private d4 b;

        public b() {
        }

        public b(d4 r1) {
            this.b = r1;
        }

        static /* synthetic */ d4 a(b r0) {
            return r0.b;
        }

        public d4 a() {
            return this.b;
        }

        public void a(d4 r1) {
            this.b = r1;
        }

        public void a(boolean r1) {
            this.a = r1;
        }

        protected boolean a(Object r1) {
            return r1 instanceof b;
        }

        public boolean b() {
            return this.a;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (r6.a(this) == true) goto L12;
            return false;
        L12:
            if (b() == r6.b()) goto L14;
            return false;
        L14:
            d4 r1 = a();
            d4 r7 = r6.a();
            if (r1 != null) goto L19;
            if (r7 != null) goto L20;
        L21:
            return true;
        L20:
            return false;
        L19:
            if (r1.equals(r7) == true) goto L21;
            goto L20
        }

        public int hashCode() {
            if (b() == false) goto L5;
            int r0 = 79;
        L6:
            d4 r1 = a();
            int r2 = (r0 + 59) * 59;
            if (r1 != null) goto L9;
            int r3 = 43;
        L11:
            return r2 + r3;
        L9:
            r3 = r1.hashCode();
            goto L11
        L5:
            r0 = 97;
            goto L6
        }

        public String toString() {
            return "ConsentFlowManager.FlowCompletionStatus(cmpPromptShown=" + b() + ", error=" + a() + ")";
        }
    }

    public interface c {
        void a(b r1);
    }

    public f4(com.applovin.impl.sdk.k r2) {
        this.a = r2;
        this.b = new l4(r2);
    }

    public static g4 a(Context r7) {
        if (r7 != null) goto L5;
        com.applovin.impl.sdk.t.h("AppLovinSdk", "Failed to get default terms flow settings.");
        return new g4(false, AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN, g4.a.b, null, null);
    L5:
        String r8 = zp.a(r7.getResources().getIdentifier("applovin_settings", "raw", r7.getPackageName()), r7, null);
        if (StringUtils.isValidString(r8) == false) goto L8;
        JSONObject r9 = JsonUtils.jsonObjectFromJsonString(r8, new JSONObject());
    L9:
        g4.a r0 = c(r9);
        int r1 = a.a[r0.ordinal()];
        if (r1 == 1) goto L18;
        if (r1 != 2) goto L16;
        return a(JsonUtils.getJSONObject(r9, "terms_flow_settings", new JSONObject()));
    L16:
        throw new IllegalStateException("Unknown consent flow type: " + r0);
    L18:
        return b(JsonUtils.getJSONObject(r9, "consent_flow_settings", new JSONObject()));
    L8:
        r9 = new JSONObject();
        goto L9
    }

    public static g4 a(JSONObject r9) {
        Boolean r0 = JsonUtils.getBoolean(r9, "terms_flow_enabled", Boolean.FALSE);
        Uri r2 = null;
        String r1 = JsonUtils.getString(r9, "terms_flow_terms_of_service", null);
        if (StringUtils.isValidString(r1) == false) goto L5;
        Uri r8 = Uri.parse(r1);
    L6:
        String r10 = JsonUtils.getString(r9, "terms_flow_privacy_policy", null);
        if (StringUtils.isValidString(r10) == false) goto L10;
        r2 = Uri.parse(r10);
    L10:
        return new g4(r0.booleanValue(), AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN, g4.a.b, r2, r8);
    L5:
        r8 = null;
        goto L6
    }

    private static AppLovinSdkConfiguration.ConsentFlowUserGeography a(String r1) {
        if ("gdpr".equalsIgnoreCase(r1) == false) goto L7;
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
    L7:
        if ("other".equalsIgnoreCase(r1) == false) goto L11;
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER;
    L11:
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN;
    }

    private /* synthetic */ void a(Activity r4) {
        final Uri r0 = b();
        new AlertDialog.Builder(r4).setTitle("Missing Privacy Policy URL").setMessage("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL").setNeutralButton("Go To Documentation", new ww(this, r0)).setNegativeButton("DISMISS", new xw(r0)).create().show();
    }

    private /* synthetic */ void a(Activity r4, final c r5) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.a.L().a("ConsentFlowManager", "Starting consent flow with states: " + this.c);
    L6:
        if (this.a.w0() == true) goto L8;
        this.a.b(qj.o, Boolean.TRUE);
    L8:
        this.b.a(this.c, r4, new yw(this, r5));
    }

    private void a(final Activity r2, Runnable r3) {
        if (d().getPrivacyPolicyUri() == null) goto L6;
        r3.run();
        return;
    L6:
        AppLovinSdkUtils.runOnUiThread(new ax(this, r2));
    }

    private /* synthetic */ void a(Uri r2, DialogInterface r3, int r4) {
        up.a(r2, com.applovin.impl.sdk.k.k(), this.a);
        throw new IllegalStateException("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to " + r2.toString());
    }

    private /* synthetic */ void a(b r3) {
        AppLovinCommunicatorMessage r4 = new AppLovinCommunicatorMessage(new Bundle(), "sdk_consent_flow_finished", this);
        AppLovinCommunicator.getInstance(com.applovin.impl.sdk.k.k()).getMessagingService().publish(r4);
    }

    private /* synthetic */ void a(c r5, b r6) {
        if (b.a(r6) != null) goto L7;
        this.a.b(qj.o, Boolean.FALSE);
    L5:
        this.c = null;
    L9:
        r5.a(r6);
        return;
    L7:
        if (b.a(r6).a() == d4.e) goto L9;
        goto L9
    }

    public static /* synthetic */ void a(f4 r0, Activity r1, c r2) {
        r0.a(r1, r2);
    }

    private Uri b() {
        if (this.a.E0() == false) goto L5;
        oj r0 = oj.v6;
    L7:
        return Uri.parse((String) this.a.a(r0));
    L5:
        r0 = oj.u6;
        goto L7
    }

    public static g4 b(JSONObject r10) {
        Boolean r0 = JsonUtils.getBoolean(r10, "consent_flow_enabled", Boolean.FALSE);
        String r1 = JsonUtils.getString(r10, "consent_flow_debug_user_geography", "");
        Uri r3 = null;
        String r2 = JsonUtils.getString(r10, "consent_flow_terms_of_service", null);
        if (StringUtils.isValidString(r2) == false) goto L5;
        Uri r9 = Uri.parse(r2);
    L6:
        String r11 = JsonUtils.getString(r10, "consent_flow_privacy_policy", null);
        if (StringUtils.isValidString(r11) == false) goto L10;
        r3 = Uri.parse(r11);
    L10:
        return new g4(r0.booleanValue(), a(r1), g4.a.c, r3, r9);
    L5:
        r9 = null;
        goto L6
    }

    private static /* synthetic */ void b(Uri r1, DialogInterface r2, int r3) {
        throw new IllegalStateException("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to " + r1.toString());
    }

    public static /* synthetic */ void b(f4 r0, Uri r1, DialogInterface r2, int r3) {
        r0.a(r1, r2, r3);
    }

    private static g4.a c(JSONObject r1) {
        if (r1.has("consent_flow_settings") == false) goto L6;
        return g4.a.c;
    L6:
        return g4.a.b;
    }

    public static /* synthetic */ void c(f4 r0, b r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void d(f4 r0, Activity r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void e(Uri r0, DialogInterface r1, int r2) {
        b(r0, r1, r2);
    }

    public static /* synthetic */ void f(f4 r0, c r1, b r2) {
        r0.a(r1, r2);
    }

    public void a() {
        if (k() == false) goto L16;
        if (d().a() != g4.a.c) goto L10;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.a.L().a("AppLovinSdk", "Generating Unified Consent Flow...");
    L9:
        List r0 = e4.c(this.a);
    L14:
        this.c = r0;
        goto L16
    L10:
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.a.L().a("AppLovinSdk", "Generating Terms Flow...");
    L13:
        r0 = e4.a(this.a);
    L16:
        if (zp.i(com.applovin.impl.sdk.k.k()) == false) goto L19;
        AppLovinCommunicator.getInstance(com.applovin.impl.sdk.k.k()).subscribe(this, "start_sdk_consent_flow");
        return;
    }

    public void b(final Activity r3, final c r4) {
        if (k() == true) goto L6;
        r4.a(new b(new d4(d4.d, "Failed to start consent flow. Please make sure that the consent flow is enabled.")));
        return;
    L6:
        List r0 = this.c;
        if (r0 != null) goto L9;
    L13:
        this.a.b(qj.o, Boolean.FALSE);
        r4.a(new b(new d4(d4.c, "User may not be eligible for flow.")));
        return;
    L9:
        if (r0.size() == 0) goto L13;
        a(r3, new vw(this, r3, r4));
    }

    public JSONObject c() {
        g4 r0 = d();
        Uri r1 = r0.getPrivacyPolicyUri();
        Uri r2 = r0.getTermsOfServiceUri();
        JSONObject r3 = new JSONObject();
        JsonUtils.putString(r3, "enabled", String.valueOf(k()));
        String r4 = "";
        if (r1 == null) goto L5;
        String r5 = r1.toString();
    L6:
        JsonUtils.putString(r3, "privacy_policy_url", r5);
        if (r2 == null) goto L9;
        r4 = r2.toString();
    L9:
        JsonUtils.putString(r3, "terms_of_service_url", r4);
        return r3;
    L5:
        r5 = "";
        goto L6
    }

    public g4 d() {
        return (g4) this.a.u();
    }

    public g4.a e() {
        return d().a();
    }

    public AppLovinSdkConfiguration.ConsentFlowUserGeography f() {
        return d().getDebugUserGeography();
    }

    public String g() {
        d();
        Object r0 = h();
        Object r1 = i();
        StringBuilder r2 = new StringBuilder();
        r2.append("\nConsent Flow Enabled - ");
        r2.append(k());
        r2.append("\nPrivacy Policy - ");
        if (r0 != null) goto L6;
        r0 = "undefined";
    L6:
        r2.append(r0);
        r2.append("\nTerms of Service - ");
        if (r1 != null) goto L10;
        r1 = "undefined";
    L10:
        r2.append(r1);
        return r2.toString();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "consent_flow_manager";
    }

    public Uri h() {
        return d().getPrivacyPolicyUri();
    }

    public Uri i() {
        return d().getTermsOfServiceUri();
    }

    public boolean j() {
        com.applovin.impl.sdk.k r0 = com.applovin.impl.sdk.k.A0;
        if (r0.D0() == false) goto L11;
        f4 r1 = r0.t();
        List r2 = r1.c;
        if (r1.b.b() == true) goto L9;
        if (r2 != null) goto L8;
        return false;
    L8:
        if (r2.size() > 0) goto L9;
        return false;
    L9:
        return true;
    L11:
        return false;
    }

    public boolean k() {
        Map<String, String> r0 = this.a.g0().getExtraParameters();
        if (r0.containsKey("consent_flow_enabled") == false) goto L7;
        return Boolean.parseBoolean(r0.get("consent_flow_enabled"));
    L7:
        return d().isEnabled();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r3) {
        if (i() != null) goto L5;
    L7:
        List r4 = m4.a(this.a);
    L8:
        this.c = r4;
        if (this.c.size() != 0) goto L12;
        zp.a("No Consent Flow Available", null, this.a.p0());
        return;
    L12:
        b(this.a.p0(), new zw(this));
        return;
    L5:
        if (r3.getMessageData().getBoolean("include_tos") == false) goto L7;
        r4 = m4.b(this.a);
        goto L8
    }
}
