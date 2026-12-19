package com.applovin.sdk;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.f4;
import com.applovin.impl.g4;
import com.applovin.impl.sdk.AppLovinSdkSettingsBase;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.zp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinSdkSettings extends AppLovinSdkSettingsBase {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private String g;
    private String h;
    private List i;
    private List j;
    private final Map k;
    private k l;
    private final Map<String, Object> localSettings;
    private String m;
    private final Map<String, String> metaData;

    public AppLovinSdkSettings(Context r3) {
        this.f = true;
        this.localSettings = new HashMap();
        this.metaData = new HashMap();
        this.i = Collections.emptyList();
        this.j = Collections.emptyList();
        this.k = Collections.synchronizedMap(new HashMap());
        this.m = "";
        this.c = true;
        this.d = true;
        this.e = true;
        if (r3 != null) goto L5;
        t.h("AppLovinSdkSettings", "context cannot be null. Please provide a valid context.");
    L5:
        Context r4 = zp.d(r3);
        this.a = zp.k(r4);
        this.backingConsentFlowSettings = f4.a(r4);
        this.m = r4.getPackageName();
        a(r4);
    }

    private void a(Context r5) {
        int r0 = r5.getResources().getIdentifier("applovin_settings", "raw", r5.getPackageName());
        if (r0 != 0) goto L5;
        return;
    L5:
        String r6 = zp.a(r0, r5, null);
        if (StringUtils.isValidString(r6) == false) goto L8;
        JSONObject r7 = JsonUtils.jsonObjectFromJsonString(r6, new JSONObject());
    L9:
        Map<String, String> r8 = JsonUtils.tryToStringMap(r7);
        this.k.putAll(r8);
        return;
    L8:
        r7 = new JSONObject();
        goto L9
    }

    public void attachAppLovinSdk(k r5) {
        this.l = r5;
        if (StringUtils.isValidString(this.g) == false) goto L6;
        r5.n0().a(Arrays.asList(this.g.split(",")));
        this.g = null;
    L6:
        if (this.h == null) goto L12;
        r5.L();
        if (t.a() == false) goto L10;
        r5.L().a("AppLovinSdkSettings", "Setting user id: " + this.h);
    L10:
        r5.t0().a(this.h);
        this.h = null;
        return;
    }

    public Map<String, String> getExtraParameters() {
        Map r0 = this.k;
        monitor-enter(r0);
        Map<String, String> r1 = CollectionUtils.map(this.k);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public List<String> getInitializationAdUnitIds() {
        return this.j;
    }

    public AppLovinTermsAndPrivacyPolicyFlowSettings getTermsAndPrivacyPolicyFlowSettings() {
        ((g4) this.backingConsentFlowSettings).a(g4.a.c);
        return this.backingConsentFlowSettings;
    }

    @Deprecated
    public AppLovinTermsFlowSettings getTermsFlowSettings() {
        ((g4) this.backingConsentFlowSettings).a(g4.a.b);
        return this.backingConsentFlowSettings;
    }

    @Deprecated
    public List<String> getTestDeviceAdvertisingIds() {
        return this.i;
    }

    @Nullable
    public String getUserIdentifier() {
        k r0 = this.l;
        if (r0 != null) goto L7;
        return this.h;
    L7:
        return r0.t0().c();
    }

    public boolean isCreativeDebuggerEnabled() {
        return this.c;
    }

    @Deprecated
    public boolean isExceptionHandlerEnabled() {
        return this.d;
    }

    public boolean isLocationCollectionEnabled() {
        return this.e;
    }

    public boolean isMuted() {
        return this.b;
    }

    public boolean isVerboseLoggingEnabled() {
        return this.a;
    }

    public void setCreativeDebuggerEnabled(boolean r3) {
        t.e("AppLovinSdkSettings", "setCreativeDebuggerEnabled(creativeDebuggerEnabled=" + r3 + ")");
        if (this.c != r3) goto L5;
        return;
    L5:
        this.c = r3;
        k r0 = this.l;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r3 == false) goto L10;
        r0.v().l();
        return;
    L10:
        r0.v().k();
    }

    @Deprecated
    public void setExceptionHandlerEnabled(boolean r3) {
        t.e("AppLovinSdkSettings", "setExceptionHandlerEnabled(exceptionHandlerEnabled=" + r3 + ")");
        this.d = r3;
    }

    public void setExtraParameter(String r3, @Nullable String r4) {
        t.e("AppLovinSdkSettings", "setExtraParameter(key=" + r3 + ", value=" + r4 + ")");
        if (TextUtils.isEmpty(r3) == false) goto L7;
        t.h("AppLovinSdkSettings", "Failed to set extra parameter for null or empty key: " + r3);
        return;
    L7:
        if (r4 == null) goto L9;
        String r5 = r4.trim();
    L11:
        if ("test_mode_network".equalsIgnoreCase(r3) == false) goto L20;
        if (this.l != null) goto L15;
        this.g = r5;
    L30:
        this.k.put(r3, r5);
        return;
    L15:
        if (StringUtils.isValidString(r5) == false) goto L17;
        this.l.n0().a(Arrays.asList(r5.split(",")));
        goto L30
    L17:
        this.l.n0().a(null);
        goto L30
    L20:
        if ("fan".equals(r3) == true) goto L28;
        if ("esc".equals(r3) == true) goto L28;
        if ("disable_all_logs".equals(r3) == false) goto L30;
        t.a(Boolean.parseBoolean(r5));
    L28:
        if (this.m.startsWith("com.unity.") == true) goto L30;
        return;
    L9:
        r5 = null;
        goto L11
    }

    @Deprecated
    public void setInitializationAdUnitIds(List<String> r6) {
        t.e("AppLovinSdkSettings", "setInitializationAdUnitIds(initializationAdUnitIds=" + r6 + ")");
        if (r6 == null) goto L16;
        ArrayList r0 = new ArrayList(r6.size());
        Iterator<String> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L15;
        String r2 = r7.next();
        if (StringUtils.isValidString(r2) == false) goto L6;
        if (r2.length() <= 0) goto L6;
        if (r2.length() == 16) goto L13;
        t.h("AppLovinSdkSettings", "Unable to set initialization ad unit id (" + r2 + ") - please make sure it is in the format of XXXXXXXXXXXXXXXX");
        goto L6
    L13:
        r0.add(r2);
        goto L6
    L15:
        this.j = r0;
        return;
    L16:
        this.j = Collections.emptyList();
    }

    public void setLocationCollectionEnabled(boolean r3) {
        t.e("AppLovinSdkSettings", "setLocationCollectionEnabled(locationCollectionEnabled=" + r3 + ")");
        this.e = r3;
    }

    public void setMuted(boolean r3) {
        t.e("AppLovinSdkSettings", "setMuted(muted=" + r3 + ")");
        this.b = r3;
    }

    public void setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(boolean r3) {
        t.e("AppLovinSdkSettings", "setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(shouldFailAdDisplayIfDontKeepActivitiesIsEnabled=" + r3 + ")");
        this.f = r3;
    }

    @Deprecated
    public void setTestDeviceAdvertisingIds(List<String> r6) {
        t.e("AppLovinSdkSettings", "setTestDeviceAdvertisingIds(testDeviceAdvertisingIds=" + r6 + ")");
        if (r6 == null) goto L14;
        ArrayList r0 = new ArrayList(r6.size());
        Iterator<String> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L13;
        String r2 = r7.next();
        if (r2 == null) goto L12;
        if (r2.length() != 36) goto L12;
        r0.add(r2);
    L12:
        t.h("AppLovinSdkSettings", "Unable to set test device advertising id (" + r2 + ") - please make sure it is in the format of xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx");
        goto L6
    L13:
        this.i = r0;
        return;
    L14:
        this.i = Collections.emptyList();
    }

    public void setUserIdentifier(String r5) {
        t.e("AppLovinSdkSettings", "setUserIdentifier(userIdentifier=" + r5 + ")");
        if (StringUtils.isValidString(r5) == true) goto L5;
    L7:
        k r0 = this.l;
        if (r0 == null) goto L13;
        r0.L();
        if (t.a() == false) goto L12;
        this.l.L().a("AppLovinSdkSettings", "Setting user id: " + r5);
    L12:
        this.l.t0().a(r5);
        return;
    L13:
        this.h = r5;
        return;
    L5:
        if (r5.length() <= zp.b(8)) goto L7;
        t.h("AppLovinSdk", "Provided user id longer than supported (" + r5.length() + " bytes, " + zp.b(8) + " maximum)");
        goto L7
    }

    public void setVerboseLogging(boolean r3) {
        t.e("AppLovinSdkSettings", "setVerboseLogging(isVerboseLoggingEnabled=" + r3 + ")");
        if (zp.k() == false) goto L7;
        t.h("AppLovinSdkSettings", "Ignoring setting of verbose logging - it is configured from Android manifest already.");
        if (zp.k(null) == r3) goto L9;
        t.h("AppLovinSdkSettings", "Attempted to programmatically set verbose logging flag to value different from value configured in Android Manifest.");
        return;
    L9:
        return;
    L7:
        this.a = r3;
    }

    public boolean shouldFailAdDisplayIfDontKeepActivitiesIsEnabled() {
        return this.f;
    }

    @NonNull
    public String toString() {
        return "AppLovinSdkSettings{isVerboseLoggingEnabled=" + this.a + ", muted=" + this.b + ", testDeviceAdvertisingIds=" + this.i.toString() + ", initializationAdUnitIds=" + this.j.toString() + ", creativeDebuggerEnabled=" + this.c + ", exceptionHandlerEnabled=" + this.d + ", locationCollectionEnabled=" + this.e + '}';
    }
}
