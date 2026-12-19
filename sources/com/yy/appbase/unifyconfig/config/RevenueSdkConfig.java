package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class RevenueSdkConfig extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private RevenueSdkConfigData configData;

    public static final class a extends com.google.gson.reflect.a<Map<String, ? extends Float>> {
        a() {
        }
    }

    public RevenueSdkConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.REVENUE_SDK;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "config: " + r5, new Object[0]);
        if (r5 == null) goto L13;
        this.configData = (RevenueSdkConfigData) com.yy.base.utils.json.a.j(r5, RevenueSdkConfigData.class);     // Catch: Exception -> L8
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "parse RevenueSdkConfig success: " + this.configData, new Object[0]);     // Catch: Exception -> L8
        RevenueSdkConfigData r6 = this.configData;     // Catch: Exception -> L8
        if (r6 == null) goto L14;
        com.yy.base.utils.d1.u("key_payment_failure_retries", r6.getPaymentFailureRetries());     // Catch: Exception -> L8
        com.yy.base.utils.d1.y("key_revenue_sdk_report_sampling_rate", com.yy.base.utils.json.a.p(r6.getReportSamplingRate(), new a().getType()));     // Catch: Exception -> L8
        com.yy.base.utils.d1.u("key_revenue_sdk_visible_hot_props_only", r6.getVisibleHotPropsOnly());     // Catch: Exception -> L8
        com.yy.base.utils.d1.u("key_revenue_sdk_order_report_filter", r6.getOrderReportFilter());     // Catch: Exception -> L8
        com.yy.base.utils.d1.u("key_revenue_sdk_gift_cache", r6.getSdkGiftCache());     // Catch: Exception -> L8
        com.yy.base.utils.d1.u("key_revenue_sdk_setProfileId", r6.getSetProfileId());     // Catch: Exception -> L8
        return;
    L14:
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c(com.yy.appbase.extensions.b.a(this), "parse RevenueSdkConfig failed!", e, new Object[0]);
        return;
    }
}
