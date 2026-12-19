package com.appsflyer.internal;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFd1jSDK<Result> extends AFd1wSDK<AFc1fSDK<Result>> {

    @Nullable
    public AFc1fSDK<Result> AFLogger;

    @Nullable
    private String AFLogger$LogLevel;
    public final AFe1pSDK afDebugLog;
    protected final AFb1ySDK afErrorLog;
    private AFa1bSDK afInfoLog;
    protected final AFc1nSDK afRDLog;

    public AFd1jSDK(@NonNull AFd1tSDK r9, @NonNull AFd1tSDK[] r10, @NonNull AFb1bSDK r11, @Nullable String r12) {
        this(r9, r10, r11.valueOf(), r11.onInstallConversionDataLoadedNative(), r11.getLevel(), r11.onInstallConversionFailureNative(), r12);
    }

    public AFd1jSDK(@NonNull AFd1tSDK r9, @NonNull AFd1tSDK[] r10, @NonNull AFb1bSDK r11, @Nullable String r12, @Nullable String r13) {
        this(r9, r10, r11.valueOf(), r11.onInstallConversionDataLoadedNative(), r11.getLevel(), r11.onInstallConversionFailureNative(), r12);
        this.AFLogger$LogLevel = r13;
    }

    private AFd1jSDK(@NonNull AFd1tSDK r1, @NonNull AFd1tSDK[] r2, @NonNull AFc1nSDK r3, @NonNull AFe1pSDK r4, @NonNull AFb1ySDK r5, @NonNull AFa1bSDK r6, @Nullable String r7) {
        super(r1, r2, r7);
        this.afRDLog = r3;
        this.afDebugLog = r4;
        this.afErrorLog = r5;
        this.afInfoLog = r6;
    }

    @WorkerThread
    private void AFInAppEventType(AFb1zSDK r6) {
        String r0 = this.AFLogger$LogLevel;
        AFa1tSDK r1 = new AFa1tSDK(r6.AFInAppEventParameterName, r6.valueOf(), "6.11.2", this.valueOf);
        this.AFLogger$LogLevel = this.afInfoLog.AFInAppEventParameterName(r1);
        if (r0 == null) goto L6;
        this.afInfoLog.valueOf(r0);
        return;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public boolean AFInAppEventParameterName() {
        if ((AFLogger() instanceof AFd1rSDK) == false) goto L6;
        return false;
    L6:
        if (this.AFKeystoreWrapper != AFc1bSDK.AFKeystoreWrapper) goto L8;
        return true;
    L8:
        Throwable r0 = AFLogger();
        if ((r0 instanceof IOException) == true) goto L11;
    L13:
        return false;
    L11:
        if ((r0 instanceof ParsingException) == true) goto L13;
        return true;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public long AFInAppEventType() {
        return 60000;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    @CallSuper
    public final void AFInAppEventType(Throwable r5) {
        AFLogger.afErrorLog("Error while sending request to server: ".concat(String.valueOf(r5)), r5, true, !(r5 instanceof HttpException));
        AppsFlyerRequestListener r0 = afErrorLog();
        if (r0 == null) goto L10;
        String r6 = r5.getMessage();
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        r0.onError(40, r6);
        return;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    @CallSuper
    public void AFKeystoreWrapper() {
        if (this.AFKeystoreWrapper != AFc1bSDK.AFInAppEventType) goto L9;
        String r0 = this.AFLogger$LogLevel;
        if (r0 == null) goto L14;
        this.afInfoLog.valueOf(r0);
        return;
    L14:
        return;
    L9:
        if (AFInAppEventParameterName() == true) goto L15;
        String r1 = this.AFLogger$LogLevel;
        if (r1 == null) goto L16;
        this.afInfoLog.valueOf(r1);
        return;
    L16:
        return;
    }

    protected boolean AFVersionDeclaration() {
        return true;
    }

    protected abstract boolean afDebugLog();

    @Nullable
    protected abstract AppsFlyerRequestListener afErrorLog();

    @Override // com.appsflyer.internal.AFd1wSDK
    @NonNull
    @CallSuper
    public AFc1bSDK valueOf() throws Exception {
        if (AFVersionDeclaration() == true) goto L5;
    L11:
        String r0 = this.afDebugLog.AFInAppEventParameterName;
        if (r0 != null) goto L14;
    L31:
        AppsFlyerRequestListener r1 = afErrorLog();
        if (r1 == null) goto L35;
        r1.onError(41, "No dev key");
    L35:
        throw new AFd1qSDK();
    L14:
        if (r0.trim().isEmpty() == true) goto L31;
        AFc1rSDK<Result> r2 = valueOf(r0);
        if (afDebugLog() == false) goto L19;
        AFInAppEventType(r2.valueOf);
    L19:
        AFc1fSDK<Result> r3 = r2.values();
        this.AFLogger = r3;
        String r4 = r3.getBody().toString();
        this.afErrorLog.AFInAppEventType(r2.valueOf.AFInAppEventParameterName, r3.getStatusCode(), r4);
        AppsFlyerRequestListener r5 = afErrorLog();
        if (r5 == null) goto L26;
        if (r3.isSuccessful() == false) goto L24;
        r5.onSuccess();
        goto L26
    L24:
        StringBuilder r6 = new StringBuilder("Status code failure ");
        r6.append(r3.getStatusCode());
        r5.onError(50, r6.toString());
    L26:
        if (r3.isSuccessful() == false) goto L30;
        return AFc1bSDK.AFInAppEventType;
    L30:
        return AFc1bSDK.values;
    L5:
        if (this.afDebugLog.valueOf() == false) goto L11;
        AppsFlyerRequestListener r7 = afErrorLog();
        if (r7 == null) goto L10;
        r7.onError(11, "Skipping event because 'isStopped' is true");
    L10:
        throw new AFd1rSDK();
    }

    @WorkerThread
    protected abstract AFc1rSDK<Result> valueOf(@NonNull String r1);

    @Override // com.appsflyer.internal.AFd1wSDK
    public final void values() {
        super.values();
        if (afDebugLog() == false) goto L10;
        String r0 = this.afDebugLog.AFInAppEventParameterName;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.trim().isEmpty() == true) goto L12;
        AFInAppEventType(valueOf(r0).valueOf);
        return;
    L12:
        return;
    }
}
