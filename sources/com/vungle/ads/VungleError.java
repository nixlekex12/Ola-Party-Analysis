package com.vungle.ads;

import com.facebook.ads.AdError;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.common.internal.RequestManager;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class VungleError extends Exception {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final Map<Integer, String> EXCEPTION_CODE_TO_MESSAGE_MAP = null;
    private final int code;

    @Nullable
    private String creativeId;

    @NotNull
    private final String errorMessage;

    @Nullable
    private String eventId;

    @Nullable
    private final Sdk$SDKError.Reason loggableReason;

    @Nullable
    private String placementId;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Sdk$SDKError.Reason codeToLoggableReason(int r2) {
            Sdk$SDKError.Reason r3 = Sdk$SDKError.Reason.forNumber(r2);
            Intrinsics.checkNotNullExpressionValue(r3, "forNumber(errorCode)");
            return r3;
        }

        @NotNull
        public final String getLocalizedMessage(int r5) {
            String r0 = (String) VungleError.access$getEXCEPTION_CODE_TO_MESSAGE_MAP$cp().get(Integer.valueOf(r5));
            if (r0 != null) goto L5;
            new UnknownExceptionCode("No adequate description for exceptionCode=" + r5).logErrorNoReturnValue$vungle_ads_release();
        L5:
            if (r0 == null) goto L7;
            return r0;
        L7:
            return "Unknown Exception Code: " + r5;
        }
    }

    static {
        Companion = new a(null);
        HashMap r0 = new HashMap();
        r0.put(Integer.valueOf(HwBuildEx.VersionCodes.CUR_DEVELOPMENT), "");
        r0.put(10003, "Configuration Error Occurred. Please check your appID and placementIDs, and try again when network connectivity is available.");
        r0.put(10001, "No advertisements are available for your current bid. Please try again later.");
        r0.put(0, "Unknown Error Occurred.");
        r0.put(304, "The advertisement in the cache has expired and can no longer be played. Please load another ad");
        r0.put(3, "There is already an ongoing operation for the action you requested. Please wait until the operation finished before starting another.");
        r0.put(6, "Vungle is not initialized/no longer initialized. Please call Vungle.init() to reinitialize.");
        r0.put(10010, "Unable to play advertisement");
        r0.put(Integer.valueOf(RequestManager.NOTIFY_CONNECT_SUCCESS), "Advertisement failed to download");
        r0.put(Integer.valueOf(RequestManager.NOTIFY_CONNECT_SUSPENDED), "Placement is not valid");
        r0.put(10014, "Remote Server responded with http Retry-After, SDK will retry this request.");
        r0.put(10015, "Vungle is already playing different ad.");
        r0.put(10019, "There is not enough file system size on a device to download assets for an ad.");
        r0.put(10020, "Network error. Try again later");
        r0.put(10024, "Assets download failed.");
        r0.put(10028, "Ad size is invalid");
        r0.put(10031, "Android web view has crashed");
        r0.put(10032, "Android web view render became unresponsive, please clean-up your Webview process if any");
        r0.put(10033, "Network error. Please check if network is available and permission for network access is granted.");
        r0.put(10034, "Network permissions not granted. Please check manifest for android.permission.INTERNET and android.permission.ACCESS_NETWORK_STATE");
        r0.put(10035, "The SDK minimum version should not be overridden. Will not work as expected.");
        r0.put(10038, "Ad rendering failed due to network connectivity issue");
        r0.put(Integer.valueOf(AdError.MEDIATION_ERROR_CODE), "Out of memory");
        r0.put(10040, "Invalid ad markup");
        r0.put(10041, "Creative error occurred");
        r0.put(10042, "Invalid ad state ");
        r0.put(10043, "Heartbeat not received within a valid time window");
        r0.put(2, "App id is invalid.");
        r0.put(207, "Ad type does not match with placement type.");
        r0.put(400, "Concurrent playback not supported");
        r0.put(10047, "Request timeout.");
        r0.put(137, "Pinging Tpat did not succeed during all allowed reries.");
        r0.put(130, "Failed to download mraid js.");
        r0.put(113, "Server returned an unexpected response object or failed to load the downloaded data.");
        r0.put(222, "Placement header bidding type does not match with loadAd call.");
        r0.put(136, "Failed to open privacy url");
        EXCEPTION_CODE_TO_MESSAGE_MAP = r0;
    }

    private VungleError(Integer r4, Sdk$SDKError.Reason r5, String r6, String r7, String r8, String r9) {
        int r0 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        if (r6 != null) goto L9;
        a r1 = Companion;
        if (r4 == null) goto L7;
        int r2 = r4.intValue();
    L8:
        String r3 = r1.getLocalizedMessage(r2);
    L10:
        super(r3);
        this.loggableReason = r5;
        this.placementId = r7;
        this.creativeId = r8;
        this.eventId = r9;
        if (r4 == null) goto L13;
        int r10 = r4.intValue();
    L14:
        this.code = r10;
        if (r6 != null) goto L20;
        a r11 = Companion;
        if (r4 == null) goto L19;
        r0 = r4.intValue();
    L19:
        r6 = r11.getLocalizedMessage(r0);
    L20:
        this.errorMessage = r6;
        return;
    L13:
        Intrinsics.e(r5);
        r10 = r5.getNumber();
        goto L14
    L7:
        r2 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        goto L8
    L9:
        r3 = r6;
        goto L10
    }

    public /* synthetic */ VungleError(Integer r8, Sdk$SDKError.Reason r9, String r10, String r11, String r12, String r13, int r14, DefaultConstructorMarker r15) {
        String r1 = null;
        if ((r14 & 1) == 0) goto L5;
        Integer r0 = null;
    L7:
        if ((r14 & 2) == 0) goto L9;
        Sdk$SDKError.Reason r2 = null;
    L11:
        if ((r14 & 4) == 0) goto L13;
        String r3 = null;
    L15:
        if ((r14 & 8) == 0) goto L17;
        String r4 = null;
    L19:
        if ((r14 & 16) == 0) goto L21;
        String r5 = null;
    L23:
        if ((r14 & 32) != 0) goto L26;
        r1 = r13;
    L26:
        this(r0, r2, r3, r4, r5, r1, null);
        return;
    L21:
        r5 = r12;
        goto L23
    L17:
        r4 = r11;
        goto L19
    L13:
        r3 = r10;
        goto L15
    L9:
        r2 = r9;
        goto L11
    L5:
        r0 = r8;
        goto L7
    }

    public /* synthetic */ VungleError(Integer r1, Sdk$SDKError.Reason r2, String r3, String r4, String r5, String r6, DefaultConstructorMarker r7) {
        this(r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ Map access$getEXCEPTION_CODE_TO_MESSAGE_MAP$cp() {
        return EXCEPTION_CODE_TO_MESSAGE_MAP;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
        return true;
    L5:
        Class<?> r1 = getClass();
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(r1, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.vungle.ads.VungleError");
        VungleError r6 = (VungleError) r5;
        if (this.code == r6.code) goto L16;
        return false;
    L16:
        if (this.loggableReason == r6.loggableReason) goto L19;
        return false;
    L19:
        if (Intrinsics.c(this.errorMessage, r6.errorMessage) == true) goto L22;
        return false;
    L22:
        if (Intrinsics.c(this.placementId, r6.placementId) == true) goto L25;
        return false;
    L25:
        if (Intrinsics.c(this.creativeId, r6.creativeId) == true) goto L28;
        return false;
    L28:
        if (Intrinsics.c(this.eventId, r6.eventId) == true) goto L30;
        return false;
    L30:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final String getCreativeId() {
        return this.creativeId;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @Override // java.lang.Throwable
    @Nullable
    public String getLocalizedMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final Sdk$SDKError.Reason getLoggableReason() {
        return this.loggableReason;
    }

    @Nullable
    public final String getPlacementId() {
        return this.placementId;
    }

    public int hashCode() {
        int r0 = this.code * 31;
        Sdk$SDKError.Reason r1 = this.loggableReason;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (((r0 + r3) * 31) + this.errorMessage.hashCode()) * 31;
        String r5 = this.placementId;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.creativeId;
        if (r8 == null) goto L13;
        int r9 = r8.hashCode();
    L14:
        int r10 = (r7 + r9) * 31;
        String r11 = this.eventId;
        if (r11 == null) goto L18;
        r2 = r11.hashCode();
    L18:
        return r10 + r2;
    L13:
        r9 = 0;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    @NotNull
    public final VungleError logError$vungle_ads_release() {
        logErrorNoReturnValue$vungle_ads_release();
        return this;
    }

    public final void logErrorNoReturnValue$vungle_ads_release() {
        Sdk$SDKError.Reason r1 = this.loggableReason;
        if (r1 == null) goto L6;
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(r1, this.errorMessage, this.placementId, this.creativeId, this.eventId);
        return;
    }

    public final void setCreativeId(@Nullable String r1) {
        this.creativeId = r1;
    }

    @NotNull
    public final VungleError setCreativeId$vungle_ads_release(@Nullable String r1) {
        this.creativeId = r1;
        return this;
    }

    public final void setEventId(@Nullable String r1) {
        this.eventId = r1;
    }

    @NotNull
    public final VungleError setEventId$vungle_ads_release(@Nullable String r1) {
        this.eventId = r1;
        return this;
    }

    public final void setPlacementId(@Nullable String r1) {
        this.placementId = r1;
    }

    @NotNull
    public final VungleError setPlacementId$vungle_ads_release(@Nullable String r1) {
        this.placementId = r1;
        return this;
    }
}
