package com.applovin.impl.sdk.array;

import androidx.annotation.Nullable;
import com.applovin.array.apphub.aidl.IAppHubService;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;

/* JADX INFO: loaded from: classes.dex */
public class ArrayDataCollector {
    private final t logger;
    private final k sdk;

    public ArrayDataCollector(k r1) {
        this.sdk = r1;
        this.logger = r1.L();
    }

    public long collectAppHubVersionCode(IAppHubService r4) {
        return r4.getAppHubVersionCode();
    L4:
        th = move-exception;
        if (t.a() == false) goto L12;
        this.logger.a("ArrayService", "Failed to collect version code", th);
        return -1;
    L12:
        return -1;
    }

    @Nullable
    public Boolean collectDirectDownloadEnabled(IAppHubService r4) {
        return Boolean.valueOf(r4.getEnabledFeatures().getBoolean("DIRECT_DOWNLOAD"));
    L4:
        th = move-exception;
        if (t.a() == false) goto L12;
        this.logger.a("ArrayService", "Failed to collect enabled features", th);
        return null;
    L12:
        return null;
    }

    @Nullable
    public String collectRandomUserToken(IAppHubService r4) {
        return r4.getRandomUserToken();
    L4:
        th = move-exception;
        if (t.a() == false) goto L12;
        this.logger.a("ArrayService", "Failed to collect random user token", th);
        return null;
    L12:
        return null;
    }
}
