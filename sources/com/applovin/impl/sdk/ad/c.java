package com.applovin.impl.sdk.ad;

import android.os.Bundle;
import com.applovin.impl.h0;
import com.applovin.impl.ig;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AppLovinAdImpl {
    private AppLovinAd f;
    private final h0 g;

    public c(h0 r3, com.applovin.impl.sdk.k r4) {
        super(new JSONObject(), new JSONObject(), r4);
        this.g = r3;
    }

    private AppLovinAd c() {
        return (AppLovinAd) this.sdk.g().f(this.g);
    }

    private String d() {
        h0 r0 = getAdZone();
        if (r0 != null) goto L5;
    L7:
        return null;
    L5:
        if (r0.i() == true) goto L7;
        return r0.e();
    }

    public void a(AppLovinAd r1) {
        this.f = r1;
    }

    public AppLovinAd b() {
        AppLovinAd r0 = this.f;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return c();
    }

    public AppLovinAd e() {
        return this.f;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (c.class != r3.getClass()) goto L17;
        AppLovinAd r0 = b();
        if (r0 == null) goto L14;
        return r0.equals(r3);
    L14:
        return super.equals(r3);
    L17:
        return false;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public ig getAdEventTracker() {
        return null;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.sdk.AppLovinAd
    public long getAdIdNumber() {
        AppLovinAd r0 = b();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getAdIdNumber();
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public h0 getAdZone() {
        AppLovinAdImpl r0 = (AppLovinAdImpl) b();
        if (r0 == null) goto L6;
        return r0.getAdZone();
    L6:
        return this.g;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        AppLovinAd r0 = b();
        if ((r0 instanceof AppLovinAdImpl) == true) goto L7;
        return 0;
    L7:
        return ((AppLovinAdImpl) r0).getCreatedAtMillis();
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public Bundle getDirectDownloadParameters() {
        return new Bundle();
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public String getDirectDownloadToken() {
        return null;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public String getOpenMeasurementContentUrl() {
        return null;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public String getOpenMeasurementCustomReferenceData() {
        return null;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public List getOpenMeasurementVerificationScriptResources() {
        return null;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        AppLovinAd r0 = b();
        if ((r0 instanceof AppLovinAdImpl) == true) goto L7;
        return null;
    L7:
        return ((AppLovinAdImpl) r0).getOriginalFullResponse();
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public AppLovinAdSize getSize() {
        return getAdZone().f();
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public AppLovinAdType getType() {
        return getAdZone().g();
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public String getZoneId() {
        if (this.g.i() == false) goto L6;
        return null;
    L6:
        return this.g.e();
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public int hashCode() {
        AppLovinAd r0 = b();
        if (r0 == null) goto L7;
        return r0.hashCode();
    L7:
        return super.hashCode();
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public boolean isDirectDownloadEnabled() {
        return false;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean isExpired() {
        AppLovinAdImpl r0 = (AppLovinAdImpl) b();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isExpired() == false) goto L7;
        return true;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public boolean isOpenMeasurementEnabled() {
        return false;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public boolean isVideoAd() {
        AppLovinAd r0 = b();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isVideoAd() == false) goto L7;
        return true;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public String toString() {
        return "AppLovinAd{ #" + getAdIdNumber() + ", adType=" + getType() + ", adSize=" + getSize() + ", zoneId='" + d() + "'}";
    }
}
