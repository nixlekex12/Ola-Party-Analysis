package com.appsflyer.share;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.internal.AFa1dSDK;
import com.appsflyer.internal.AFb1bSDK;
import com.appsflyer.internal.AFb1zSDK;
import com.appsflyer.internal.AFd1sSDK;
import com.appsflyer.internal.AFd1xSDK;
import com.appsflyer.internal.AFg1xSDK;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class LinkGenerator {
    private final String AFInAppEventParameterName;
    String AFInAppEventType;
    private String AFKeystoreWrapper;
    private String AFLogger;
    private String AFLogger$LogLevel;
    private final Map<String, String> AFVersionDeclaration;
    private String afDebugLog;
    private String afErrorLog;
    private String afInfoLog;
    private String afRDLog;
    private String getLevel;
    String valueOf;
    private String values;

    public interface ResponseListener {
        @WorkerThread
        void onResponse(String r1);

        @WorkerThread
        void onResponseError(String r1);
    }

    public LinkGenerator(String r2) {
        this.AFVersionDeclaration = new HashMap();
        this.AFInAppEventParameterName = r2;
    }

    private Map<String, String> AFInAppEventType() {
        HashMap r0 = new HashMap();
        r0.put("pid", this.AFInAppEventParameterName);
        String r1 = this.afRDLog;
        if (r1 == null) goto L5;
        r0.put("af_referrer_uid", r1);
    L5:
        String r2 = this.AFKeystoreWrapper;
        if (r2 == null) goto L8;
        r0.put("af_channel", r2);
    L8:
        String r3 = this.AFLogger;
        if (r3 == null) goto L11;
        r0.put("af_referrer_customer_id", r3);
    L11:
        String r4 = this.values;
        if (r4 == null) goto L14;
        r0.put("c", r4);
    L14:
        String r5 = this.afDebugLog;
        if (r5 == null) goto L17;
        r0.put("af_referrer_name", r5);
    L17:
        String r6 = this.afErrorLog;
        if (r6 == null) goto L21;
        r0.put("af_referrer_image_url", r6);
    L21:
        if (this.AFLogger$LogLevel == null) goto L29;
        StringBuilder r7 = new StringBuilder();
        r7.append(this.AFLogger$LogLevel);
        String r8 = this.afInfoLog;
        if (r8 == null) goto L28;
        String r9 = "";
        this.afInfoLog = r8.replaceFirst("^[/]", "");
        if (this.AFLogger$LogLevel.endsWith("/") == true) goto L27;
        r9 = "/";
    L27:
        r7.append(r9);
        r7.append(this.afInfoLog);
    L28:
        r0.put("af_dp", r7.toString());
    L29:
        Iterator<Map.Entry<String, String>> r10 = this.AFVersionDeclaration.entrySet().iterator();
    L31:
        if (r10.hasNext() == false) goto L34;
        Map.Entry<String, String> r11 = r10.next();
        r0.put(r11.getKey(), r11.getValue());
        goto L31
    L34:
        return AFb1zSDK.values(r0);
    }

    public LinkGenerator addParameter(String r2, String r3) {
        this.AFVersionDeclaration.put(r2, r3);
        return this;
    }

    public LinkGenerator addParameters(Map<String, String> r2) {
        if (r2 == null) goto L4;
        this.AFVersionDeclaration.putAll(r2);
    L4:
        return this;
    }

    public String generateLink() {
        StringBuilder r0 = new StringBuilder();
        String r1 = this.valueOf;
        if (r1 != null) goto L5;
    L7:
        String r2 = String.format(AFg1xSDK.AFInAppEventType, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()});
    L8:
        r0.append(r2);
        if (this.AFInAppEventType == null) goto L11;
        r0.append('/');
        r0.append(this.AFInAppEventType);
    L11:
        Map<String, String> r3 = AFInAppEventType();
        StringBuilder r4 = new StringBuilder();
        Iterator<Map.Entry<String, String>> r5 = r3.entrySet().iterator();
    L13:
        if (r5.hasNext() == false) goto L19;
        Map.Entry<String, String> r6 = r5.next();
        if (r4.length() != 0) goto L17;
        char r7 = '?';
    L18:
        r4.append(r7);
        r4.append(r6.getKey());
        r4.append('=');
        r4.append(r6.getValue());
        goto L13
    L17:
        r7 = '&';
        goto L18
    L19:
        r0.append(r4.toString());
        return r0.toString();
    L5:
        if (r1.startsWith("http") == false) goto L7;
        r2 = this.valueOf;
        goto L8
    }

    @Deprecated
    public void generateLink(Context r2, final CreateOneLinkHttpTask.ResponseListener r3) {
        generateLink(r2, new AnonymousClass2(this, r3));
    }

    public void generateLink(Context r10, ResponseListener r11) {
        String r5 = AppsFlyerProperties.getInstance().getString("oneLinkSlug");
        String r7 = this.getLevel;
        Map<String, String> r6 = AFInAppEventType();
        if (AppsFlyerProperties.getInstance().getBoolean("waitForCustomerId", false) == false) goto L6;
        AFLogger.afInfoLog("CustomerUserId not set, generate User Invite Link is disabled", true);
        return;
    L6:
        AFa1dSDK.AFInAppEventType().AFInAppEventType(r10);
        AFb1bSDK r12 = AFa1dSDK.AFInAppEventType().AFInAppEventParameterName();
        AFd1sSDK r0 = new AFd1sSDK(r12, UUID.randomUUID(), r5, r6, r7, r11);
        AFd1xSDK r13 = r12.afWarnLog();
        r13.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r13, r0));
    }

    public String getBrandDomain() {
        return this.getLevel;
    }

    public String getCampaign() {
        return this.values;
    }

    public String getChannel() {
        return this.AFKeystoreWrapper;
    }

    public String getMediaSource() {
        return this.AFInAppEventParameterName;
    }

    public Map<String, String> getUserParams() {
        return new HashMap(this.AFVersionDeclaration);
    }

    public LinkGenerator setBaseDeeplink(String r1) {
        this.AFLogger$LogLevel = r1;
        return this;
    }

    public LinkGenerator setBaseURL(String r6, String r7, String r8) {
        if (r6 != null) goto L5;
    L12:
        String r9 = String.format("https://%s/%s", new Object[]{String.format("%sapp.%s", new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}), r8});
    L13:
        this.valueOf = r9;
        return this;
    L5:
        if (r6.length() <= 0) goto L12;
        if (r7 != null) goto L9;
    L10:
        r7 = "go.onelink.me";
    L11:
        r9 = String.format("https://%s/%s", new Object[]{r7, r6});
        goto L13
    L9:
        if (r7.length() >= 5) goto L11;
        goto L10
    }

    public LinkGenerator setBrandDomain(String r1) {
        this.getLevel = r1;
        return this;
    }

    public LinkGenerator setCampaign(String r1) {
        this.values = r1;
        return this;
    }

    public LinkGenerator setChannel(String r1) {
        this.AFKeystoreWrapper = r1;
        return this;
    }

    public LinkGenerator setDeeplinkPath(String r1) {
        this.afInfoLog = r1;
        return this;
    }

    public LinkGenerator setReferrerCustomerId(String r1) {
        this.AFLogger = r1;
        return this;
    }

    public LinkGenerator setReferrerImageURL(String r1) {
        this.afErrorLog = r1;
        return this;
    }

    public LinkGenerator setReferrerName(String r1) {
        this.afDebugLog = r1;
        return this;
    }

    public LinkGenerator setReferrerUID(String r1) {
        this.afRDLog = r1;
        return this;
    }
}
