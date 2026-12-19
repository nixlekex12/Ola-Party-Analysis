package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.deeplink.DeepLinkResult;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1lSDK extends AFd1wSDK<DeepLinkResult> {
    private DeepLinkResult AFLogger;
    private final AFb1rSDK afInfoLog;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1lSDK$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] AFKeystoreWrapper = null;

        static {
            int[] r0 = new int[DeepLinkResult.Status.values().length];
            AFKeystoreWrapper = r0;
            r0[DeepLinkResult.Status.FOUND.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            AFKeystoreWrapper[DeepLinkResult.Status.NOT_FOUND.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            AFKeystoreWrapper[DeepLinkResult.Status.ERROR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public AFd1lSDK(@NonNull AFb1rSDK r5) {
        super(AFd1tSDK.AFLogger, new AFd1tSDK[]{AFd1tSDK.valueOf}, "DdlSdk");
        this.afInfoLog = r5;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final boolean AFInAppEventParameterName() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final long AFInAppEventType() {
        return 90000;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    @NonNull
    public final AFc1bSDK valueOf() throws Exception {
        DeepLinkResult r0 = this.afInfoLog.afDebugLog();
        this.AFLogger = r0;
        if (AnonymousClass2.AFKeystoreWrapper[r0.getStatus().ordinal()] == 1) goto L11;
        if (this.AFLogger.getError() != DeepLinkResult.Error.TIMEOUT) goto L9;
        return AFc1bSDK.AFKeystoreWrapper;
    L9:
        return AFc1bSDK.values;
    L11:
        return AFc1bSDK.AFInAppEventType;
    }
}
