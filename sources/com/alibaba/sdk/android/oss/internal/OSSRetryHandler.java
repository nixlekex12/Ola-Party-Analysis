package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.common.OSSLog;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class OSSRetryHandler {
    private int maxRetryCount;

    /* JADX INFO: renamed from: com.alibaba.sdk.android.oss.internal.OSSRetryHandler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$alibaba$sdk$android$oss$internal$OSSRetryType = null;

        static {
            int[] r0 = new int[OSSRetryType.values().length];
            $SwitchMap$com$alibaba$sdk$android$oss$internal$OSSRetryType = r0;
            r0[OSSRetryType.OSSRetryTypeShouldRetry.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
            return;
        }
    }

    public OSSRetryHandler(int r2) {
        this.maxRetryCount = 2;
        setMaxRetryCount(r2);
    }

    public void setMaxRetryCount(int r1) {
        this.maxRetryCount = r1;
    }

    public OSSRetryType shouldRetry(Exception r2, int r3) {
        if (r3 < this.maxRetryCount) goto L7;
        return OSSRetryType.OSSRetryTypeShouldNotRetry;
    L7:
        if ((r2 instanceof ClientException) == false) goto L25;
        if (((ClientException) r2).isCanceledException().booleanValue() == true) goto L11;
        Exception r4 = (Exception) r2.getCause();
        if ((r4 instanceof InterruptedIOException) == false) goto L19;
        if ((r4 instanceof SocketTimeoutException) == true) goto L19;
        OSSLog.logError("[shouldRetry] - is interrupted!");
        return OSSRetryType.OSSRetryTypeShouldNotRetry;
    L19:
        if ((r4 instanceof IllegalArgumentException) == true) goto L21;
        OSSLog.logDebug("shouldRetry - " + r2.toString());
        return OSSRetryType.OSSRetryTypeShouldRetry;
    L21:
        return OSSRetryType.OSSRetryTypeShouldNotRetry;
    L11:
        return OSSRetryType.OSSRetryTypeShouldNotRetry;
    L25:
        if ((r2 instanceof ServiceException) == false) goto L39;
        ServiceException r5 = (ServiceException) r2;
        if (r5.getErrorCode() == null) goto L33;
        if (r5.getErrorCode().equalsIgnoreCase("RequestTimeTooSkewed") == false) goto L33;
        return OSSRetryType.OSSRetryTypeShouldFixedTimeSkewedAndRetry;
    L33:
        if (r5.getStatusCode() < 500) goto L37;
        return OSSRetryType.OSSRetryTypeShouldRetry;
    L37:
        return OSSRetryType.OSSRetryTypeShouldNotRetry;
    L39:
        return OSSRetryType.OSSRetryTypeShouldNotRetry;
    }

    public long timeInterval(int r3, OSSRetryType r4) {
        if (AnonymousClass1.$SwitchMap$com$alibaba$sdk$android$oss$internal$OSSRetryType[r4.ordinal()] == 1) goto L7;
        return 0;
    L7:
        return ((long) Math.pow(2.0d, r3)) * 200;
    }
}
