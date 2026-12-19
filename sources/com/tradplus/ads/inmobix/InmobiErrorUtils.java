package com.tradplus.ads.inmobix;

import android.util.Log;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.tradplus.ads.base.common.TPError;

/* JADX INFO: loaded from: classes4.dex */
public class InmobiErrorUtils {

    /* JADX INFO: renamed from: com.tradplus.ads.inmobix.InmobiErrorUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode = null;

        static {
            int[] r0 = new int[InMobiAdRequestStatus.StatusCode.values().length];
            $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode = r0;
            r0[InMobiAdRequestStatus.StatusCode.NO_FILL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public InmobiErrorUtils() {
    }

    public static TPError getTPError(InMobiAdRequestStatus r5) {
        TPError r0 = new TPError();
        String r1 = "Unspecified error.";
        if (r5 == null) goto L18;
        InMobiAdRequestStatus.StatusCode r2 = r5.getStatusCode();
        int r3 = AnonymousClass1.$SwitchMap$com$inmobi$ads$InMobiAdRequestStatus$StatusCode[r2.ordinal()];
        if (r3 != 1) goto L7;
        r1 = "Third-party network failed to provide an ad.";
    L17:
        r0.setTpErrorCode(r1);
        r0.setErrorCode(r2 + "");
        r0.setErrorMessage(r5.getMessage());
        Log.i("InMobi", "errorCode: " + r2 + ", msg:" + r5.getMessage());
    L19:
        return r0;
    L7:
        if (r3 != 2) goto L9;
        r1 = "Network is unavailable.";
        goto L17
    L9:
        if (r3 != 3) goto L11;
        r1 = "Ad was re-loaded too frequently";
        goto L17
    L11:
        if (r3 != 4) goto L17;
        r1 = "Third-party network failed to respond in a timely manner.";
        goto L17
    L18:
        r0.setTpErrorCode("Unspecified error.");
        goto L19
    }
}
