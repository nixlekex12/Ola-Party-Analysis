package com.appsflyer;

import androidx.annotation.WorkerThread;
import com.appsflyer.internal.AFc1oSDK;
import com.appsflyer.internal.AFc1uSDK;
import com.appsflyer.internal.AFc1vSDK;
import com.facebook.ads.AdError;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@WorkerThread
@Deprecated
public final class CreateOneLinkHttpTask implements AFc1uSDK {

    @NotNull
    private final AFc1vSDK valueOf;

    @Deprecated
    public interface ResponseListener {
        @WorkerThread
        void onResponse(String r1);

        @WorkerThread
        void onResponseError(String r1);
    }

    public CreateOneLinkHttpTask() {
    }

    public CreateOneLinkHttpTask(AFc1vSDK r2) {
        Intrinsics.checkNotNullParameter(r2, "");
        this.valueOf = r2;
    }

    @Override // com.appsflyer.internal.AFc1uSDK
    public final void AFInAppEventParameterName(byte[] r2, Map<String, String> r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r2, "");
        if (new AFc1oSDK(r2, r3, AdError.SERVER_ERROR_CODE).values() == false) goto L6;
        this.valueOf.values();
        return;
    }
}
