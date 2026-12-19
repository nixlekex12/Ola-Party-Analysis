package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1rSDK<ResponseBody> {
    private final AtomicBoolean AFInAppEventParameterName;
    private final AFc1dSDK<ResponseBody> AFInAppEventType;
    private final ExecutorService AFKeystoreWrapper;
    public final AFb1zSDK valueOf;
    private final AFc1lSDK values;

    public AFc1rSDK(AFb1zSDK r3, ExecutorService r4, AFc1lSDK r5, AFc1dSDK<ResponseBody> r6) {
        this.AFInAppEventParameterName = new AtomicBoolean(false);
        this.valueOf = r3;
        this.AFKeystoreWrapper = r4;
        this.values = r5;
        this.AFInAppEventType = r6;
    }

    public final AFc1fSDK<ResponseBody> values() throws IOException {
        if (this.AFInAppEventParameterName.getAndSet(true) == true) goto L11;
        AFc1fSDK<String> r0 = this.values.values(this.valueOf);
        return new AFc1fSDK(this.AFInAppEventType.valueOf(r0.getBody()), r0.values, r0.valueOf, r0.AFInAppEventParameterName, r0.AFKeystoreWrapper);
    L7:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("could not parse raw response - execute", e);
        throw new ParsingException(e.getMessage(), e, r0);
    L11:
        throw new IllegalStateException("Http call is already executed");
    }
}
