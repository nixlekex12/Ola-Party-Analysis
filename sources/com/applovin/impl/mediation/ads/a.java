package com.applovin.impl.mediation.ads;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.applovin.impl.be;
import com.applovin.impl.lc;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    protected final MaxAdFormat adFormat;
    protected MaxAdListener adListener;

    @Nullable
    protected MaxAdReviewListener adReviewListener;
    protected final String adUnitId;

    @Nullable
    protected MaxAdExpirationListener expirationListener;
    protected final Map<String, Object> extraParameters;
    protected final Map<String, Object> localExtraParameters;
    protected final t logger;

    @Nullable
    protected MaxAdRequestListener requestListener;

    @Nullable
    protected MaxAdRevenueListener revenueListener;
    protected final com.applovin.impl.sdk.k sdk;
    protected final String tag;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.a$a, reason: collision with other inner class name */
    public interface InterfaceC0128a extends MaxAdListener, MaxAdRevenueListener, MaxAdRequestListener {
    }

    protected a(String r2, MaxAdFormat r3, String r4, com.applovin.impl.sdk.k r5) {
        this.localExtraParameters = Collections.synchronizedMap(new HashMap());
        this.extraParameters = Collections.synchronizedMap(new HashMap());
        this.adUnitId = r2;
        this.adFormat = r3;
        this.sdk = r5;
        this.tag = r4;
        this.logger = r5.L();
    }

    public static void logApiCall(String r1, String r2) {
        com.applovin.impl.sdk.k r0 = com.applovin.impl.sdk.k.A0;
        if (r0 == null) goto L8;
        r0.L();
        if (t.a() == false) goto L9;
        com.applovin.impl.sdk.k.A0.L().a(r1, r2);
        return;
    L9:
        return;
    }

    void a(be r4) {
        lc r0 = new lc();
        r0.a().a("MAX Ad").a(r4).a();
        if (t.a() == false) goto L6;
        this.logger.a(this.tag, r0.toString());
        return;
    }

    protected void destroy() {
        this.localExtraParameters.clear();
        this.adListener = null;
        this.revenueListener = null;
        this.requestListener = null;
        this.expirationListener = null;
        this.adReviewListener = null;
    }

    public String getAdUnitId() {
        return this.adUnitId;
    }

    public void logApiCall(String r3) {
        if (t.a() == false) goto L6;
        this.logger.a(this.tag, r3);
        return;
    }

    public void setAdReviewListener(MaxAdReviewListener r5) {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Setting Ad Review creative id listener: " + r5);
    L5:
        this.adReviewListener = r5;
    }

    public void setExpirationListener(@Nullable MaxAdExpirationListener r5) {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Setting expiration listener: " + r5);
    L5:
        this.expirationListener = r5;
    }

    public void setExtraParameter(String r7, String r8) {
        if (r7 == null) goto L24;
        if (zp.c(this.sdk) == false) goto L13;
        if ("amazon_ad_response".equals(r7) == true) goto L11;
        if ("amazon_ad_error".equals(r7) == false) goto L13;
    L11:
        throw new IllegalArgumentException("`setExtraParameter()` is an incorrect method for passing `amazon_ad_response` or `amazon_ad_error`. Please use the following method: `setLocalExtraParameter()`. Also note that this exception occurs in development builds only.");
    L13:
        if (this.adFormat.isAdViewAd() == true) goto L15;
    L21:
        this.extraParameters.put(r7, r8);
        return;
    L15:
        if ("ad_refresh_seconds".equals(r7) == false) goto L21;
        if (StringUtils.isValidString(r8) == false) goto L21;
        int r0 = Integer.parseInt(r8);
        if (r0 <= TimeUnit.MINUTES.toSeconds(2)) goto L21;
        t.h(this.tag, "Attempting to set extra parameter \"ad_refresh_seconds\" to over 2 minutes (" + r0 + "s) - this will be ignored");
        goto L21
    L24:
        throw new IllegalArgumentException("No key specified");
    }

    public void setListener(MaxAdListener r5) {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Setting listener: " + r5);
    L5:
        this.adListener = r5;
    }

    public void setLocalExtraParameter(String r3, Object r4) {
        if (r3 == null) goto L17;
        if ((r4 instanceof Activity) == false) goto L10;
        if (t.a() == false) goto L18;
        this.logger.b(this.tag, "Ignoring setting local extra parameter to Activity instance - please pass a WeakReference of it instead!");
        return;
    L18:
        return;
    L10:
        if ("amazon_ad_response".equals(r3) == false) goto L12;
    L13:
        setExtraParameter("is_amazon_integration", Boolean.toString(true));
    L14:
        this.localExtraParameters.put(r3, r4);
        return;
    L12:
        if ("amazon_ad_error".equals(r3) == false) goto L14;
    L17:
        throw new IllegalArgumentException("No key specified");
    }

    public void setRequestListener(MaxAdRequestListener r5) {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Setting request listener: " + r5);
    L5:
        this.requestListener = r5;
    }

    public void setRevenueListener(MaxAdRevenueListener r5) {
        if (t.a() == false) goto L5;
        this.logger.a(this.tag, "Setting revenue listener: " + r5);
    L5:
        this.revenueListener = r5;
    }
}
