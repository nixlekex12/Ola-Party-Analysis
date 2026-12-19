package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.appsflyer.share.LinkGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1sSDK extends AFd1jSDK<String> {
    private final Map<String, String> AFLogger$LogLevel;

    @Nullable
    private final LinkGenerator.ResponseListener AFVersionDeclaration;
    private final UUID afErrorLogForExcManagerOnly;
    private final AFb1dSDK afInfoLog;

    @Nullable
    private final String afWarnLog;
    private final String getLevel;

    public AFd1sSDK(@NonNull AFb1bSDK r5, @NonNull UUID r6, @NonNull String r7, @NonNull Map<String, String> r8, @Nullable String r9, @Nullable LinkGenerator.ResponseListener r10) {
        super(AFd1tSDK.AFKeystoreWrapper, new AFd1tSDK[]{AFd1tSDK.valueOf}, r5, r6.toString());
        this.afInfoLog = r5.AFInAppEventParameterName();
        this.afErrorLogForExcManagerOnly = r6;
        this.getLevel = r7;
        this.AFLogger$LogLevel = new HashMap(r8);
        this.AFVersionDeclaration = r10;
        this.afWarnLog = r9;
    }

    private String afErrorLogForExcManagerOnly() {
        String r0 = AppsFlyerProperties.getInstance().getString("onelinkDomain");
        String r1 = this.afInfoLog.AFKeystoreWrapper.valueOf.getPackageName();
        LinkGenerator r2 = new LinkGenerator("af_app_invites").setBaseURL(this.getLevel, r0, r1).addParameter("af_siteid", r1).addParameters(this.AFLogger$LogLevel);
        AFa1dSDK.AFInAppEventType();
        String r3 = AFa1dSDK.valueOf();
        if (r3 == null) goto L6;
        r2.setReferrerCustomerId(r3);
    L6:
        return r2.generateLink();
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final long AFInAppEventType() {
        return 3000;
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final void AFKeystoreWrapper() {
        super.AFKeystoreWrapper();
        LinkGenerator.ResponseListener r0 = this.AFVersionDeclaration;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.AFKeystoreWrapper != AFc1bSDK.AFInAppEventType) goto L10;
        ResponseNetwork r1 = this.AFLogger;
        if (r1 == null) goto L10;
        r0.onResponse((String) r1.getBody());
        return;
    L10:
        Throwable r2 = AFLogger();
        if ((r2 instanceof ParsingException) == true) goto L13;
        r0.onResponse(afErrorLogForExcManagerOnly());
        return;
    L13:
        if (((ParsingException) r2).getRawResponse().isSuccessful() == false) goto L16;
        r0.onResponseError("Can't parse one link data");
        return;
    L16:
        r0.onResponse(afErrorLogForExcManagerOnly());
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final boolean AFVersionDeclaration() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final boolean afDebugLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    @Nullable
    protected final AppsFlyerRequestListener afErrorLog() {
        return null;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final AFc1rSDK<String> valueOf(@NonNull String r7) {
        return this.afRDLog.valueOf(this.getLevel, this.AFLogger$LogLevel, this.afWarnLog, this.afErrorLogForExcManagerOnly, r7);
    }
}
