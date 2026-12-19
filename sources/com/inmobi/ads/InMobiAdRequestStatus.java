package com.inmobi.ads;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiAdRequestStatus {

    @NotNull
    public static final a Companion = null;

    @NotNull
    public final StatusCode a;

    @Nullable
    public String b;

    @Metadata
    public static final enum StatusCode extends Enum<StatusCode> {
        private static final /* synthetic */ StatusCode[] $VALUES = null;
        public static final StatusCode AD_ACTIVE = null;
        public static final StatusCode AD_NO_LONGER_AVAILABLE = null;
        public static final StatusCode CALLED_FROM_WRONG_THREAD = null;
        public static final StatusCode CONFIGURATION_ERROR = null;
        public static final StatusCode DEVICE_AUDIO_LEVEL_LOW = null;
        public static final StatusCode EARLY_REFRESH_REQUEST = null;
        public static final StatusCode FEATURE_DISABLED = null;
        public static final StatusCode GDPR_COMPLIANCE_ENFORCED = null;
        public static final StatusCode GET_SIGNALS_CALLED_WHILE_LOADING = null;
        public static final StatusCode INTERNAL_ERROR = null;
        public static final StatusCode INVALID_RESPONSE_IN_LOAD = null;
        public static final StatusCode LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING = null;
        public static final StatusCode LOW_MEMORY = null;
        public static final StatusCode MISSING_REQUIRED_DEPENDENCIES = null;
        public static final StatusCode MONETIZATION_DISABLED = null;
        public static final StatusCode NETWORK_UNREACHABLE = null;
        public static final StatusCode NO_ERROR = null;
        public static final StatusCode NO_FILL = null;
        public static final StatusCode REPETITIVE_LOAD = null;
        public static final StatusCode REQUEST_INVALID = null;
        public static final StatusCode REQUEST_PENDING = null;
        public static final StatusCode REQUEST_TIMED_OUT = null;
        public static final StatusCode SERVER_ERROR = null;

        private static final /* synthetic */ StatusCode[] $values() {
            return new StatusCode[]{NO_ERROR, NETWORK_UNREACHABLE, NO_FILL, REQUEST_INVALID, REQUEST_PENDING, REQUEST_TIMED_OUT, INTERNAL_ERROR, SERVER_ERROR, AD_ACTIVE, EARLY_REFRESH_REQUEST, AD_NO_LONGER_AVAILABLE, MISSING_REQUIRED_DEPENDENCIES, REPETITIVE_LOAD, GDPR_COMPLIANCE_ENFORCED, GET_SIGNALS_CALLED_WHILE_LOADING, LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING, INVALID_RESPONSE_IN_LOAD, MONETIZATION_DISABLED, CALLED_FROM_WRONG_THREAD, CONFIGURATION_ERROR, LOW_MEMORY, FEATURE_DISABLED, DEVICE_AUDIO_LEVEL_LOW};
        }

        static {
            NO_ERROR = new StatusCode("NO_ERROR", 0);
            NETWORK_UNREACHABLE = new StatusCode("NETWORK_UNREACHABLE", 1);
            NO_FILL = new StatusCode("NO_FILL", 2);
            REQUEST_INVALID = new StatusCode("REQUEST_INVALID", 3);
            REQUEST_PENDING = new StatusCode("REQUEST_PENDING", 4);
            REQUEST_TIMED_OUT = new StatusCode("REQUEST_TIMED_OUT", 5);
            INTERNAL_ERROR = new StatusCode("INTERNAL_ERROR", 6);
            SERVER_ERROR = new StatusCode("SERVER_ERROR", 7);
            AD_ACTIVE = new StatusCode("AD_ACTIVE", 8);
            EARLY_REFRESH_REQUEST = new StatusCode("EARLY_REFRESH_REQUEST", 9);
            AD_NO_LONGER_AVAILABLE = new StatusCode("AD_NO_LONGER_AVAILABLE", 10);
            MISSING_REQUIRED_DEPENDENCIES = new StatusCode("MISSING_REQUIRED_DEPENDENCIES", 11);
            REPETITIVE_LOAD = new StatusCode("REPETITIVE_LOAD", 12);
            GDPR_COMPLIANCE_ENFORCED = new StatusCode("GDPR_COMPLIANCE_ENFORCED", 13);
            GET_SIGNALS_CALLED_WHILE_LOADING = new StatusCode("GET_SIGNALS_CALLED_WHILE_LOADING", 14);
            LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING = new StatusCode("LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING", 15);
            INVALID_RESPONSE_IN_LOAD = new StatusCode("INVALID_RESPONSE_IN_LOAD", 16);
            MONETIZATION_DISABLED = new StatusCode("MONETIZATION_DISABLED", 17);
            CALLED_FROM_WRONG_THREAD = new StatusCode("CALLED_FROM_WRONG_THREAD", 18);
            CONFIGURATION_ERROR = new StatusCode("CONFIGURATION_ERROR", 19);
            LOW_MEMORY = new StatusCode("LOW_MEMORY", 20);
            FEATURE_DISABLED = new StatusCode("FEATURE_DISABLED", 21);
            DEVICE_AUDIO_LEVEL_LOW = new StatusCode("DEVICE_AUDIO_LEVEL_LOW", 22);
            $VALUES = $values();
        }

        private StatusCode(String r1, int r2) {
            super(r1, r2);
        }

        public static StatusCode valueOf(String r1) {
            return (StatusCode) Enum.valueOf(StatusCode.class, r1);
        }

        public static StatusCode[] values() {
            return (StatusCode[]) $VALUES.clone();
        }
    }

    public static final class a {
        public a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[StatusCode.values().length];
            r0[StatusCode.INTERNAL_ERROR.ordinal()] = 1;
            r0[StatusCode.NETWORK_UNREACHABLE.ordinal()] = 2;
            r0[StatusCode.REQUEST_INVALID.ordinal()] = 3;
            r0[StatusCode.REQUEST_PENDING.ordinal()] = 4;
            r0[StatusCode.REQUEST_TIMED_OUT.ordinal()] = 5;
            r0[StatusCode.SERVER_ERROR.ordinal()] = 6;
            r0[StatusCode.NO_FILL.ordinal()] = 7;
            r0[StatusCode.AD_ACTIVE.ordinal()] = 8;
            r0[StatusCode.EARLY_REFRESH_REQUEST.ordinal()] = 9;
            r0[StatusCode.AD_NO_LONGER_AVAILABLE.ordinal()] = 10;
            r0[StatusCode.MISSING_REQUIRED_DEPENDENCIES.ordinal()] = 11;
            r0[StatusCode.REPETITIVE_LOAD.ordinal()] = 12;
            r0[StatusCode.GDPR_COMPLIANCE_ENFORCED.ordinal()] = 13;
            r0[StatusCode.GET_SIGNALS_CALLED_WHILE_LOADING.ordinal()] = 14;
            r0[StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING.ordinal()] = 15;
            r0[StatusCode.INVALID_RESPONSE_IN_LOAD.ordinal()] = 16;
            r0[StatusCode.MONETIZATION_DISABLED.ordinal()] = 17;
            r0[StatusCode.CALLED_FROM_WRONG_THREAD.ordinal()] = 18;
            r0[StatusCode.CONFIGURATION_ERROR.ordinal()] = 19;
            r0[StatusCode.LOW_MEMORY.ordinal()] = 20;
            r0[StatusCode.FEATURE_DISABLED.ordinal()] = 21;
            r0[StatusCode.DEVICE_AUDIO_LEVEL_LOW.ordinal()] = 22;
            a = r0;
        }
    }

    static {
        Companion = new a();
    }

    public InMobiAdRequestStatus(@NotNull StatusCode r2) {
        Intrinsics.checkNotNullParameter(r2, HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
        this.a = r2;
        a();
    }

    public final void a() {
        StatusCode r0 = this.a;
        switch(b.a[r0.ordinal()]) {
            case 1: goto L26;
            case 2: goto L25;
            case 3: goto L24;
            case 4: goto L23;
            case 5: goto L22;
            case 6: goto L21;
            case 7: goto L20;
            case 8: goto L19;
            case 9: goto L18;
            case 10: goto L17;
            case 11: goto L16;
            case 12: goto L15;
            case 13: goto L14;
            case 14: goto L13;
            case 15: goto L12;
            case 16: goto L11;
            case 17: goto L10;
            case 18: goto L9;
            case 19: goto L8;
            case 20: goto L7;
            case 21: goto L6;
            case 22: goto L5;
            default: goto L4;
        };
    L4:
        Intrinsics.checkNotNullExpressionValue("InMobiAdRequestStatus", "TAG");
        Objects.toString(this.a);
        return;
    L5:
        String r1 = "The Ad Request could not be processed as the device volume level is below threshold.";
    L27:
        this.b = r1;
        return;
    L6:
        r1 = "The Ad Request could not be submitted as the Feature is disabled";
        goto L27
    L7:
        r1 = "The app is running low on memory, hence resulting in failure";
        goto L27
    L8:
        r1 = "InMobi Ad Object is not configured properly Please check if setBannerSize(int widthInDp, int heightInDp) or setLayoutParams(<Layout_Params>) have been configured correctly";
        goto L27
    L9:
        r1 = "An API call is made from non-ui thread.";
        goto L27
    L10:
        r1 = "The Ad Request is terminated because monetization is disabled.";
        goto L27
    L11:
        r1 = "Null or empty response as parameter is not allowed in load(response).";
        goto L27
    L12:
        r1 = "An ad load is already in progress, load(response) call in this state is not allowed.";
        goto L27
    L13:
        r1 = "An ad load is already in progress, getSignals() call in this state is not allowed.";
        goto L27
    L14:
        r1 = "Network Request dropped as current request is not GDPR compliant.";
        goto L27
    L15:
        r1 = "The SDK rejected the ad load request. Multiple load() call on the same object is not allowed if the previous ad request was successful.";
        goto L27
    L16:
        r1 = "The SDK rejected the ad request as one or more required dependencies could not be found. Please ensure you have included the required dependencies.";
        goto L27
    L17:
        r1 = "An ad is no longer available. Please call load() to fetch a fresh ad.";
        goto L27
    L18:
        r1 = "The Ad Request cannot be done so frequently. Please wait for some time before loading another ad.";
        goto L27
    L19:
        r1 = "The Ad Request could not be submitted as the user is viewing another Ad.";
        goto L27
    L20:
        r1 = "Ad request successful but no ad served.";
        goto L27
    L21:
        r1 = "The Ad Server encountered an error when processing the ad request. This may be a transient issue. Please try again in a few minutes";
        goto L27
    L22:
        r1 = "The Ad Request timed out waiting for a response from the network. This can be caused due to a bad network connection. Please try again after a few minutes.";
        goto L27
    L23:
        r1 = "The SDK is pending response to a previous ad request. Please wait for the previous ad request to complete before requesting for another ad.";
        goto L27
    L24:
        r1 = "An invalid ad request was sent and was rejected by the Ad Network. Please validate the ad request and try again";
        goto L27
    L25:
        r1 = "The Internet is unreachable. Please check your Internet connection.";
        goto L27
    L26:
        r1 = "The InMobi SDK encountered an internal error.";
        goto L27
    }

    @Nullable
    public final String getMessage() {
        return this.b;
    }

    @NotNull
    public final StatusCode getStatusCode() {
        return this.a;
    }

    @NotNull
    public final InMobiAdRequestStatus setCustomMessage(@Nullable String r1) {
        if (r1 == null) goto L4;
        this.b = r1;
    L4:
        return this;
    }
}
