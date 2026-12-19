package com.applovin.impl.sdk.ad;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.applovin.impl.h0;
import com.applovin.impl.h8;
import com.applovin.impl.oj;
import com.applovin.impl.ql;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppLovinAdImpl extends AppLovinAdBase implements AppLovinAd, h8 {
    private final Bundle a;
    private h0 b;
    private boolean c;
    private c d;

    protected AppLovinAdImpl(JSONObject r1, JSONObject r2, com.applovin.impl.sdk.k r3) {
        super(r1, r2, r3);
        this.a = new Bundle();
    }

    private long a() {
        return getLongFromAdObject("ad_expiration_ms", ((Long) this.sdk.a(oj.p1)).longValue());
    }

    private static /* synthetic */ String a(String r2, String r3, ql r4) {
        return JsonUtils.getString(r4.a("ad_values", new JSONObject()), r2, r3);
    }

    public static /* synthetic */ String b(String r0, String r1, ql r2) {
        return a(r0, r1, r2);
    }

    public boolean canExpire() {
        if (getSize() == AppLovinAdSize.INTERSTITIAL) goto L5;
    L7:
        return false;
    L5:
        if (a() <= 0) goto L7;
        return true;
    }

    public boolean equals(Object r7) {
        if ((r7 instanceof c) == false) goto L8;
        AppLovinAd r0 = ((c) r7).b();
        if (r0 == null) goto L8;
        r7 = r0;
    L8:
        if (this != r7) goto L11;
        return true;
    L11:
        if (r7 != null) goto L13;
    L20:
        return false;
    L13:
        if (getClass() != r7.getClass()) goto L20;
        if (getAdIdNumber() == ((AppLovinAdImpl) r7).getAdIdNumber()) goto L21;
        return false;
    L21:
        return true;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.sdk.AppLovinAd
    public long getAdIdNumber() {
        return getLongFromAdObject("ad_id", -1);
    }

    @Override // com.applovin.sdk.AppLovinAd
    public String getAdValue(String r2) {
        return getAdValue(r2, null);
    }

    @Override // com.applovin.sdk.AppLovinAd
    public String getAdValue(final String r3, final String r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L7;
        return (String) r0.a(new d(r3, r4));
    L7:
        return JsonUtils.getString(getJsonObjectFromAdObject("ad_values", new JSONObject()), r3, r4);
    }

    public h0 getAdZone() {
        h0 r0 = this.b;
        if (r0 != null) goto L5;
    L16:
        String r1 = getStringFromFullResponse("zone_id", null);
        h0 r2 = h0.a(getSize(), getType(), r1, getBooleanFromFullResponse("is_bidding", false), getBooleanFromFullResponse("is_direct_sold", false));
        this.b = r2;
        return r2;
    L5:
        if (r0.f() == null) goto L11;
        if (this.b.g() == null) goto L11;
        return this.b;
    L11:
        if (getSize() != null) goto L16;
        if (getType() != null) goto L16;
        return this.b;
    }

    public c getDummyAd() {
        return this.d;
    }

    public Bundle getMAXAdValues() {
        return this.a;
    }

    public abstract JSONObject getOriginalFullResponse();

    public String getRawFullResponse() {
        ql r0 = this.synchronizedFullResponse;
        if (r0 != null) goto L5;
        Object r1 = this.fullResponseLock;
        monitor-enter(r1);
        String r2 = this.fullResponse.toString();     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.toString();
    }

    @Override // com.applovin.sdk.AppLovinAd
    public AppLovinAdSize getSize() {
        return AppLovinAdSize.fromString(getStringFromFullResponse("ad_size", null));
    }

    @Override // com.applovin.impl.h8
    public long getTimeToLiveMillis() {
        if (canExpire() == true) goto L6;
        return Long.MAX_VALUE;
    L6:
        long r0 = System.currentTimeMillis() - getCreatedAtMillis();
        return a() - r0;
    }

    @Override // com.applovin.sdk.AppLovinAd
    public AppLovinAdType getType() {
        return AppLovinAdType.fromString(getStringFromFullResponse("ad_type", null));
    }

    @Override // com.applovin.sdk.AppLovinAd
    public String getZoneId() {
        if (getAdZone().i() == false) goto L6;
        return null;
    L6:
        return getStringFromFullResponse("zone_id", null);
    }

    public boolean hasShown() {
        return getBooleanFromAdObject("shown", Boolean.FALSE);
    }

    public boolean hasVideoUrl() {
        this.sdk.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.sdk.L().b("AppLovinAd", "Attempting to invoke hasVideoUrl() from base ad class");
        return false;
    L7:
        return false;
    }

    public int hashCode() {
        return (int) getAdIdNumber();
    }

    public boolean isExpired() {
        return this.c;
    }

    @Override // com.applovin.sdk.AppLovinAd
    public boolean isVideoAd() {
        if (this.adObject.has("is_video_ad") == false) goto L7;
        return getBooleanFromAdObject("is_video_ad", Boolean.FALSE);
    L7:
        return hasVideoUrl();
    }

    public void setDummyAd(c r1) {
        this.d = r1;
    }

    @Override // com.applovin.impl.h8
    public void setExpired() {
        this.c = true;
    }

    public void setHasShown(boolean r4) {
        ql r0 = this.synchronizedAdObject;     // Catch: Throwable -> L14
        if (r0 == null) goto L5;
        r0.a("shown", Boolean.valueOf(r4));     // Catch: Throwable -> L14
        return;
    L5:
        Object r1 = this.adObjectLock;     // Catch: Throwable -> L14
        monitor-enter(r1);     // Catch: Throwable -> L14
        this.adObject.put("shown", r4);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        goto L19
    L18:
        return;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L14
    }

    public void setMaxAdValue(String r2, Object r3) {
        BundleUtils.put(r2, r3, this.a);
    }

    public boolean shouldCancelHtmlCachingIfShown() {
        return getBooleanFromAdObject("chcis", Boolean.FALSE);
    }

    @NonNull
    public String toString() {
        return "AppLovinAd{adIdNumber=" + getAdIdNumber() + ", zoneId=\"" + getZoneId() + "\"}";
    }
}
