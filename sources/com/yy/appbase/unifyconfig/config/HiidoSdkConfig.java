package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class HiidoSdkConfig extends a {

    @Nullable
    private HiidoSdkConfigData configData;

    public HiidoSdkConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HIIDO_SDK;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "config: " + r5, new Object[0]);
        if (r5 == null) goto L28;
        this.configData = (HiidoSdkConfigData) com.yy.base.utils.json.a.j(r5, HiidoSdkConfigData.class);     // Catch: Exception -> L24
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "parse HiidoSdkConfigData success: " + this.configData, new Object[0]);     // Catch: Exception -> L24
        HiidoSdkConfigData r6 = this.configData;     // Catch: Exception -> L24
        if (r6 == null) goto L29;
        com.yy.base.utils.d1.u("key_hiido_sdk_request_trust_all_certs", r6.getRequestTrustAllCerts());     // Catch: Exception -> L24
        boolean r1 = true;
        if (r6.getReportHost().length() != 0) goto L10;
        boolean r0 = true;
    L12:
        if (r0 == false) goto L14;
        com.yy.base.utils.d1.t("hiido_report_host");     // Catch: Exception -> L24
    L16:
        if (r6.getBackupReportHost().length() == 0) goto L20;
        r1 = false;
    L20:
        if (r1 == false) goto L22;
        com.yy.base.utils.d1.t("hiido_backup_report_host");     // Catch: Exception -> L24
        return;
    L22:
        com.yy.base.utils.d1.y("hiido_backup_report_host", r6.getBackupReportHost());     // Catch: Exception -> L24
        return;
    L14:
        com.yy.base.utils.d1.y("hiido_report_host", r6.getReportHost());     // Catch: Exception -> L24
        goto L16
    L10:
        r0 = false;
        goto L12
    L29:
        return;
    L24:
        e = move-exception;
        com.yy.base.logger.m.c(com.yy.appbase.extensions.b.a(this), "parse CrashSdkConfig failed!", e, new Object[0]);
        return;
    }
}
