package com.appsflyer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.internal.AFb1bSDK;
import com.appsflyer.internal.AFb1dSDK;
import com.appsflyer.internal.AFb1wSDK;
import com.appsflyer.internal.AFd1xSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PurchaseHandler {

    @NonNull
    public final AFb1bSDK AFInAppEventType;

    @NonNull
    private final AFb1dSDK AFKeystoreWrapper;

    @NonNull
    public final AFd1xSDK values;

    public interface PurchaseValidationCallback {
        void onFailure(@NonNull Throwable r1);

        void onResponse(@NonNull ResponseNetwork<String> r1);
    }

    public PurchaseHandler(@NonNull AFb1bSDK r2) {
        this.AFInAppEventType = r2;
        this.AFKeystoreWrapper = r2.AFInAppEventParameterName();
        this.values = r2.afWarnLog();
    }

    public final boolean AFInAppEventType(Map<String, Object> r2, @Nullable PurchaseValidationCallback r3, String... r4) {
        boolean r5 = AFb1wSDK.values(r2, r4, this.AFKeystoreWrapper);
        if (r5 == true) goto L6;
        if (r3 == null) goto L6;
        r3.onFailure(new IllegalArgumentException("Invalid Request Data"));
    L6:
        return r5;
    }
}
