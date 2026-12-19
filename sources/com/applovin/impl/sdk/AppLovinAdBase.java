package com.applovin.impl.sdk;

import android.graphics.Color;
import androidx.annotation.Nullable;
import com.applovin.impl.hg;
import com.applovin.impl.ig;
import com.applovin.impl.oj;
import com.applovin.impl.ql;
import com.applovin.impl.sdk.array.ArrayDirectDownloadAd;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppLovinAdBase implements hg, ArrayDirectDownloadAd {

    @Nullable
    protected final JSONObject adObject;
    protected final Object adObjectLock;
    private final long createdAtMillis;

    @Nullable
    protected final JSONObject fullResponse;
    protected final Object fullResponseLock;
    protected final k sdk;

    @Nullable
    protected final ql synchronizedAdObject;

    @Nullable
    protected final ql synchronizedFullResponse;

    protected AppLovinAdBase(JSONObject r2, JSONObject r3, k r4) {
        this.adObjectLock = new Object();
        this.fullResponseLock = new Object();
        if (r2 == null) goto L17;
        if (r3 == null) goto L15;
        if (r4 == null) goto L13;
        this.sdk = r4;
        if (((Boolean) r4.a(oj.q6)).booleanValue() == false) goto L9;
        this.synchronizedAdObject = new ql(r2);
        this.synchronizedFullResponse = new ql(r3);
        this.adObject = null;
        this.fullResponse = null;
    L10:
        this.createdAtMillis = System.currentTimeMillis();
        return;
    L9:
        this.adObject = r2;
        this.fullResponse = r3;
        this.synchronizedAdObject = null;
        this.synchronizedFullResponse = null;
        goto L10
    L13:
        throw new IllegalArgumentException("No sdk specified");
    L15:
        throw new IllegalArgumentException("No response specified");
    L17:
        throw new IllegalArgumentException("No ad object specified");
    }

    protected boolean containsKeyForAdObject(String r3) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        boolean r4 = this.adObject.has(r3);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r4;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3);
    }

    public String getAdDomain() {
        return getStringFromFullResponse("adomain", "");
    }

    @Override // com.applovin.impl.hg
    public abstract /* synthetic */ ig getAdEventTracker();

    public abstract long getAdIdNumber();

    protected boolean getBooleanFromAdObject(String r3, Boolean r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        boolean r5 = JsonUtils.getBoolean(this.adObject, r3, r4).booleanValue();     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4).booleanValue();
    }

    protected boolean getBooleanFromFullResponse(String r3, boolean r4) {
        ql r0 = this.synchronizedFullResponse;
        if (r0 != null) goto L5;
        Object r1 = this.fullResponseLock;
        monitor-enter(r1);
        boolean r5 = JsonUtils.getBoolean(this.fullResponse, r3, Boolean.valueOf(r4)).booleanValue();     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, Boolean.valueOf(r4)).booleanValue();
    }

    public String getClCode() {
        String r2 = getStringFromAdObject("clcode", "");
        if (StringUtils.isValidString(r2) == false) goto L6;
        return r2;
    L6:
        return getStringFromFullResponse("clcode", "");
    }

    protected int getColorFromAdObject(String r2, int r3) {
        String r4 = getStringFromAdObject(r2, null);
        if (StringUtils.isValidString(r4) == true) goto L5;
        return r3;
    L5:
        return Color.parseColor(r4);
    }

    public long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    public String getDspId() {
        return getStringFromFullResponse("dsp_id", "");
    }

    public String getDspName() {
        return getStringFromFullResponse("dsp_name", "");
    }

    public long getFetchLatencyMillis() {
        return getLongFromFullResponse("ad_fetch_latency_millis", -1);
    }

    public long getFetchResponseSize() {
        return getLongFromFullResponse("ad_fetch_response_size", -1);
    }

    protected float getFloatFromAdObject(String r3, float r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        float r5 = JsonUtils.getFloat(this.adObject, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected int getIntFromAdObject(String r3, int r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        int r5 = JsonUtils.getInt(this.adObject, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected List<Integer> getIntegerListFromAdObject(String r3, List<Integer> r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List<Integer> r5 = JsonUtils.getIntegerList(this.adObject, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected JSONArray getJsonArrayFromAdObject(String r3, JSONArray r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JSONArray r5 = JsonUtils.getJSONArray(this.adObject, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected JSONObject getJsonObjectFromAdObject(String r3, JSONObject r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JSONObject r5 = JsonUtils.getJSONObject(this.adObject, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected long getLongFromAdObject(String r3, long r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        long r5 = JsonUtils.getLong(this.adObject, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected long getLongFromFullResponse(String r3, long r4) {
        ql r0 = this.synchronizedFullResponse;
        if (r0 != null) goto L5;
        Object r1 = this.fullResponseLock;
        monitor-enter(r1);
        long r5 = JsonUtils.getLong(this.fullResponse, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    @Override // com.applovin.impl.hg
    @Nullable
    public abstract /* synthetic */ String getOpenMeasurementContentUrl();

    @Override // com.applovin.impl.hg
    public abstract /* synthetic */ String getOpenMeasurementCustomReferenceData();

    @Override // com.applovin.impl.hg
    public abstract /* synthetic */ List getOpenMeasurementVerificationScriptResources();

    public k getSdk() {
        return this.sdk;
    }

    protected String getStringFromAdObject(String r3, String r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        String r5 = JsonUtils.getString(this.adObject, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected String getStringFromFullResponse(String r3, String r4) {
        ql r0 = this.synchronizedFullResponse;
        if (r0 != null) goto L5;
        Object r1 = this.fullResponseLock;
        monitor-enter(r1);
        String r5 = JsonUtils.getString(this.fullResponse, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected List<String> getStringListFromAdObject(String r3, List<String> r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List<String> r5 = JsonUtils.getStringList(this.adObject, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.b(r3, r4);
    }

    @Override // com.applovin.impl.hg
    public abstract /* synthetic */ boolean isOpenMeasurementEnabled();
}
