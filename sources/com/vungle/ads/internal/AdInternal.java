package com.vungle.ads.internal;

import android.content.Context;
import android.content.Intent;
import com.applovin.mediation.MaxErrorCodes;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdExpiredOnPlayError;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ConcurrentPlaybackUnsupported;
import com.vungle.ads.InternalError;
import com.vungle.ads.InvalidAdStateError;
import com.vungle.ads.InvalidWaterfallPlacementError;
import com.vungle.ads.PlacementAdTypeMismatchError;
import com.vungle.ads.PlacementNotFoundError;
import com.vungle.ads.SdkNotInitialized;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.a1;
import com.vungle.ads.b1;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.load.AdRequest;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.load.RealtimeAdLoader;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.task.CleanupJob;
import com.vungle.ads.internal.task.JobInfo;
import com.vungle.ads.internal.ui.AdActivity;
import com.vungle.ads.internal.util.ActivityManager;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlinx.serialization.json.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class AdInternal implements com.vungle.ads.internal.load.a {

    @NotNull
    public static final a Companion = null;
    private static final boolean THROW_ON_ILLEGAL_TRANSITION = false;

    @NotNull
    private static final kotlinx.serialization.json.a json = null;

    @Nullable
    private com.vungle.ads.internal.load.a adLoaderCallback;

    @NotNull
    private AdState adState;

    @Nullable
    private com.vungle.ads.internal.model.a advertisement;

    @Nullable
    private BaseAdLoader baseAdLoader;

    @Nullable
    private BidPayload bidPayload;

    @NotNull
    private final Context context;

    @Nullable
    private com.vungle.ads.internal.model.i placement;

    @Nullable
    private WeakReference<Context> playContext;

    @Nullable
    private a1 requestMetric;

    @NotNull
    private final kotlin.j signalManager$delegate;

    @NotNull
    private final kotlin.j vungleApiClient$delegate;

    @Metadata
    public static final enum AdState extends Enum<AdState> {
        private static final /* synthetic */ AdState[] $VALUES = null;
        public static final AdState ERROR = null;
        public static final AdState FINISHED = null;
        public static final AdState LOADING = null;
        public static final AdState NEW = null;
        public static final AdState PLAYING = null;
        public static final AdState READY = null;

        @Metadata
        static final class ERROR extends AdState {
            ERROR(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(@NotNull AdState r2) {
                Intrinsics.checkNotNullParameter(r2, "adState");
                if (r2 != AdState.FINISHED) goto L5;
                return true;
            L5:
                return false;
            }
        }

        @Metadata
        static final class FINISHED extends AdState {
            FINISHED(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(@NotNull AdState r2) {
                Intrinsics.checkNotNullParameter(r2, "adState");
                return false;
            }
        }

        @Metadata
        static final class LOADING extends AdState {
            LOADING(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(@NotNull AdState r2) {
                Intrinsics.checkNotNullParameter(r2, "adState");
                if (r2 != AdState.READY) goto L5;
            L8:
                return true;
            L5:
                if (r2 == AdState.ERROR) goto L8;
                return false;
            }
        }

        @Metadata
        static final class NEW extends AdState {
            NEW(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(@NotNull AdState r2) {
                Intrinsics.checkNotNullParameter(r2, "adState");
                if (r2 != AdState.LOADING) goto L5;
            L10:
                return true;
            L5:
                if (r2 == AdState.READY) goto L10;
                if (r2 == AdState.ERROR) goto L10;
                return false;
            }
        }

        @Metadata
        static final class PLAYING extends AdState {
            PLAYING(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(@NotNull AdState r2) {
                Intrinsics.checkNotNullParameter(r2, "adState");
                if (r2 != AdState.FINISHED) goto L5;
            L8:
                return true;
            L5:
                if (r2 == AdState.ERROR) goto L8;
                return false;
            }
        }

        @Metadata
        static final class READY extends AdState {
            READY(String r2, int r3) {
                super(r2, r3, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(@NotNull AdState r2) {
                Intrinsics.checkNotNullParameter(r2, "adState");
                if (r2 != AdState.PLAYING) goto L5;
            L10:
                return true;
            L5:
                if (r2 == AdState.FINISHED) goto L10;
                if (r2 == AdState.ERROR) goto L10;
                return false;
            }
        }

        private static final /* synthetic */ AdState[] $values() {
            return new AdState[]{NEW, LOADING, READY, PLAYING, FINISHED, ERROR};
        }

        static {
            NEW = new NEW("NEW", 0);
            LOADING = new LOADING("LOADING", 1);
            READY = new READY("READY", 2);
            PLAYING = new PLAYING("PLAYING", 3);
            FINISHED = new FINISHED("FINISHED", 4);
            ERROR = new ERROR("ERROR", 5);
            $VALUES = $values();
        }

        private AdState(String r1, int r2) {
            super(r1, r2);
        }

        public /* synthetic */ AdState(String r1, int r2, DefaultConstructorMarker r3) {
            this(r1, r2);
        }

        public static AdState valueOf(String r1) {
            return (AdState) Enum.valueOf(AdState.class, r1);
        }

        public static AdState[] values() {
            return (AdState[]) $VALUES.clone();
        }

        public abstract boolean canTransitionTo(@NotNull AdState r1);

        public final boolean isTerminalState() {
            return r.p(new AdState[]{FINISHED, ERROR}).contains(this);
        }

        @NotNull
        public final AdState transitionTo(@NotNull AdState r5) {
            Intrinsics.checkNotNullParameter(r5, "adState");
            if (this != r5) goto L5;
        L11:
            return r5;
        L5:
            if (canTransitionTo(r5) == true) goto L11;
            String r0 = "Cannot transition from " + name() + " to " + r5.name();
            if (AdInternal.access$getTHROW_ON_ILLEGAL_TRANSITION$cp() == true) goto L10;
            o.Companion.e("AdInternal", "Illegal state transition", new IllegalStateException(r0));
            goto L11
        L10:
            throw new IllegalStateException(r0);
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private static /* synthetic */ void getJson$annotations() {
        }
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[AdState.values().length];
            r0[AdState.NEW.ordinal()] = 1;
            r0[AdState.LOADING.ordinal()] = 2;
            r0[AdState.READY.ordinal()] = 3;
            r0[AdState.PLAYING.ordinal()] = 4;
            r0[AdState.FINISHED.ordinal()] = 5;
            r0[AdState.ERROR.ordinal()] = 6;
            $EnumSwitchMapping$0 = r0;
        }
    }

    @Metadata
    public static final class c extends com.vungle.ads.internal.presenter.c {
        final /* synthetic */ AdInternal this$0;

        c(com.vungle.ads.internal.presenter.b r1, AdInternal r2) {
            this.this$0 = r2;
            super(r1);
        }

        @Override // com.vungle.ads.internal.presenter.c, com.vungle.ads.internal.presenter.b
        public void onAdEnd(@Nullable String r3) {
            this.this$0.setAdState(AdState.FINISHED);
            super.onAdEnd(r3);
        }

        @Override // com.vungle.ads.internal.presenter.c, com.vungle.ads.internal.presenter.b
        public void onAdStart(@Nullable String r3) {
            this.this$0.setAdState(AdState.PLAYING);
            super.onAdStart(r3);
        }

        @Override // com.vungle.ads.internal.presenter.c, com.vungle.ads.internal.presenter.b
        public void onFailure(@NotNull VungleError r3) {
            Intrinsics.checkNotNullParameter(r3, "error");
            this.this$0.setAdState(AdState.ERROR);
            super.onFailure(r3);
        }
    }

    @Metadata
    public static final class d extends com.vungle.ads.internal.presenter.a {
        d(com.vungle.ads.internal.presenter.b r1, com.vungle.ads.internal.model.i r2) {
            super(r1, r2);
        }
    }

    static {
        Companion = new a(null);
        json = m.b(null, AdInternal$Companion$json$1.INSTANCE, 1, null);
    }

    public AdInternal(@NotNull final Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.context = r3;
        this.adState = AdState.NEW;
        ServiceLocator.Companion r0 = ServiceLocator.Companion;
        LazyThreadSafetyMode r1 = LazyThreadSafetyMode.SYNCHRONIZED;
        this.vungleApiClient$delegate = k.a(r1, new AdInternal$special$$inlined$inject$1(r3));
        this.signalManager$delegate = k.a(r1, new AdInternal$special$$inlined$inject$2(r3));
    }

    /* JADX INFO: renamed from: _set_adState_$lambda-1$lambda-0, reason: not valid java name */
    private static final com.vungle.ads.internal.task.c m66_set_adState_$lambda1$lambda0(kotlin.j<? extends com.vungle.ads.internal.task.c> r0) {
        return r0.getValue();
    }

    public static final /* synthetic */ boolean access$getTHROW_ON_ILLEGAL_TRANSITION$cp() {
        return THROW_ON_ILLEGAL_TRANSITION;
    }

    public static /* synthetic */ VungleError canPlayAd$default(AdInternal r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L7;
        r1 = false;
    L7:
        return r0.canPlayAd(r1);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: canPlayAd");
    }

    private final SignalManager getSignalManager() {
        return (SignalManager) this.signalManager$delegate.getValue();
    }

    private final VungleApiClient getVungleApiClient() {
        return (VungleApiClient) this.vungleApiClient$delegate.getValue();
    }

    /* JADX INFO: renamed from: loadAd$lambda-2, reason: not valid java name */
    private static final com.vungle.ads.internal.omsdk.b m67loadAd$lambda2(kotlin.j<com.vungle.ads.internal.omsdk.b> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: loadAd$lambda-3, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.d m68loadAd$lambda3(kotlin.j<com.vungle.ads.internal.executor.d> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: loadAd$lambda-4, reason: not valid java name */
    private static final p m69loadAd$lambda4(kotlin.j<p> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: loadAd$lambda-5, reason: not valid java name */
    private static final Downloader m70loadAd$lambda5(kotlin.j<? extends Downloader> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: onSuccess$lambda-9$lambda-6, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.d m71onSuccess$lambda9$lambda6(kotlin.j<com.vungle.ads.internal.executor.d> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: onSuccess$lambda-9$lambda-7, reason: not valid java name */
    private static final p m72onSuccess$lambda9$lambda7(kotlin.j<p> r0) {
        return r0.getValue();
    }

    public void adLoadedAndUpdateConfigure$vungle_ads_release(@NotNull com.vungle.ads.internal.model.a r2) {
        Intrinsics.checkNotNullParameter(r2, "advertisement");
    }

    @Nullable
    public final VungleError canPlayAd(boolean r13) {
        com.vungle.ads.internal.model.a r0 = this.advertisement;
        String r1 = null;
        if (r0 != null) goto L5;
        VungleError r2 = new AdNotLoadedCantPlay();
    L21:
        if (r13 == false) goto L34;
        com.vungle.ads.internal.model.i r14 = this.placement;
        if (r14 == null) goto L25;
        String r15 = r14.getReferenceId();
    L26:
        VungleError r16 = r2.setPlacementId$vungle_ads_release(r15);
        com.vungle.ads.internal.model.a r3 = this.advertisement;
        if (r3 == null) goto L29;
        String r4 = r3.getCreativeId();
    L30:
        VungleError r17 = r16.setCreativeId$vungle_ads_release(r4);
        com.vungle.ads.internal.model.a r5 = this.advertisement;
        if (r5 == null) goto L33;
        r1 = r5.eventId();
    L33:
        r17.setEventId$vungle_ads_release(r1).logErrorNoReturnValue$vungle_ads_release();
        goto L34
    L29:
        r4 = null;
        goto L30
    L25:
        r15 = null;
    L34:
        return r2;
    L5:
        boolean r6 = true;
        if (r0 != null) goto L8;
    L10:
        r6 = false;
    L11:
        if (r6 == false) goto L15;
        if (r13 == false) goto L14;
        r2 = new AdExpiredOnPlayError();
        goto L21
    L14:
        r2 = new AdExpiredError();
        goto L21
    L15:
        AdState r7 = this.adState;
        if (r7 != AdState.PLAYING) goto L19;
        r2 = new ConcurrentPlaybackUnsupported();
        goto L21
    L19:
        if (r7 == AdState.READY) goto L35;
        r2 = new InvalidAdStateError(0, null, null, null, null, null, 63, null);
        goto L21
    L35:
        return null;
    L8:
        if (r0.hasExpired() != true) goto L10;
        goto L10
    }

    public final void cancelDownload$vungle_ads_release() {
        BaseAdLoader r0 = this.baseAdLoader;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Nullable
    public abstract b1 getAdSizeForAdRequest();

    @NotNull
    public final AdState getAdState() {
        return this.adState;
    }

    @Nullable
    public final com.vungle.ads.internal.model.a getAdvertisement() {
        return this.advertisement;
    }

    @Nullable
    public final BidPayload getBidPayload() {
        return this.bidPayload;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final com.vungle.ads.internal.model.i getPlacement() {
        return this.placement;
    }

    public final boolean isErrorTerminal$vungle_ads_release(int r3) {
        if (this.adState == AdState.READY) goto L5;
    L7:
        return false;
    L5:
        if (r3 != 304) goto L7;
        return true;
    }

    public abstract boolean isValidAdSize(@Nullable b1 r1);

    public abstract boolean isValidAdTypeForPlacement(@NotNull com.vungle.ads.internal.model.i r1);

    public final void loadAd(@NotNull String r20, @Nullable String r21, @NotNull com.vungle.ads.internal.load.a r22) {
        Intrinsics.checkNotNullParameter(r20, "placementId");
        Intrinsics.checkNotNullParameter(r22, "adLoaderCallback");
        this.adLoaderCallback = r22;
        if (VungleAds.Companion.isInitialized() == true) goto L7;
        VungleError r0 = new SdkNotInitialized();
    L5:
        r22.onFailure(r0);
        return;
    L7:
        com.vungle.ads.internal.model.i r3 = ConfigManager.INSTANCE.getPlacement(r20);
        if (r3 != null) goto L11;
        VungleError r1 = new PlacementNotFoundError(r20);
    L10:
        r0 = r1.logError$vungle_ads_release();
        goto L5
    L11:
        this.placement = r3;
        if (isValidAdTypeForPlacement(r3) == true) goto L14;
        r1 = new PlacementAdTypeMismatchError(r3.getReferenceId());
        goto L10
    L14:
        b1 r4 = getAdSizeForAdRequest();
        String r7 = null;
        if (isValidAdSize(r4) == true) goto L17;
        r0 = new InternalError(10028, null, 2, null);
        goto L5
    L17:
        boolean r8 = false;
        if (r3.getHeaderBidding() == false) goto L27;
        if (r21 != null) goto L21;
    L24:
        boolean r5 = true;
    L25:
        if (r5 == false) goto L27;
    L35:
        r1 = new InvalidWaterfallPlacementError(r20);
        goto L10
    L21:
        if (r21.length() == 0) goto L24;
        r5 = false;
    L27:
        if (r3.getHeaderBidding() == true) goto L36;
        if (r21 != null) goto L30;
    L33:
        boolean r6 = true;
    L34:
        if (r6 == true) goto L36;
    L30:
        if (r21.length() == 0) goto L33;
        r6 = false;
    L36:
        AdState r9 = this.adState;
        if (r9 != AdState.NEW) goto L39;
        a1 r11 = new a1(Sdk$SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS);
        this.requestMetric = r11;
        r11.markStart();
        if (r21 != null) goto L61;
    L64:
        boolean r10 = true;
    L65:
        if (r10 == false) goto L87;
    L78:
        setAdState(AdState.LOADING);
        ServiceLocator.Companion r2 = ServiceLocator.Companion;
        final Context r12 = this.context;
        LazyThreadSafetyMode r13 = LazyThreadSafetyMode.SYNCHRONIZED;
        kotlin.j r14 = k.a(r13, new AdInternal$loadAd$$inlined$inject$1(r12));
        final Context r15 = this.context;
        kotlin.j r16 = k.a(r13, new AdInternal$loadAd$$inlined$inject$2(r15));
        final Context r17 = this.context;
        kotlin.j r18 = k.a(r13, new AdInternal$loadAd$$inlined$inject$3(r17));
        final Context r19 = this.context;
        kotlin.j r23 = k.a(r13, new AdInternal$loadAd$$inlined$inject$4(r19));
        if (r21 != null) goto L81;
    L82:
        r8 = true;
    L83:
        if (r8 == false) goto L85;
        com.vungle.ads.internal.load.g r24 = new com.vungle.ads.internal.load.g(this.context, getVungleApiClient(), m68loadAd$lambda3(r16), m67loadAd$lambda2(r14), m70loadAd$lambda5(r23), m69loadAd$lambda4(r18), new AdRequest(r3, null, r4));
        this.baseAdLoader = r24;
        r24.loadAd(this);
        return;
    L85:
        RealtimeAdLoader r25 = new RealtimeAdLoader(this.context, getVungleApiClient(), m68loadAd$lambda3(r16), m67loadAd$lambda2(r14), m70loadAd$lambda5(r23), m69loadAd$lambda4(r18), new AdRequest(r3, this.bidPayload, r4));
        this.baseAdLoader = r25;
        r25.loadAd(this);
        return;
    L81:
        if (r21.length() != 0) goto L83;
    L87:
        kotlinx.serialization.json.a r26 = json;     // Catch: Throwable -> L68 IllegalArgumentException -> L73
        kotlinx.serialization.c<Object> r110 = kotlinx.serialization.h.b(r26.a(), z.m(BidPayload.class));     // Catch: Throwable -> L68 IllegalArgumentException -> L73
        Intrinsics.f(r110, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Throwable -> L68 IllegalArgumentException -> L73
        this.bidPayload = (BidPayload) r26.d(r110, r21);     // Catch: Throwable -> L68 IllegalArgumentException -> L73
    L73:
        e = move-exception;
        AnalyticsClient r27 = AnalyticsClient.INSTANCE;
        String r28 = "Unable to decode payload into BidPayload object. Error: " + e.getLocalizedMessage();
        com.vungle.ads.internal.model.a r29 = this.advertisement;
        if (r29 == null) goto L77;
        r7 = r29.eventId();
    L77:
        AnalyticsClient.logError$vungle_ads_release$default(r27, 213, r28, r20, null, r7, 8, null);
        r0 = new AdMarkupInvalidError();
    L68:
        th = move-exception;
        AnalyticsClient r30 = AnalyticsClient.INSTANCE;
        String r31 = "Unable to decode payload into BidPayload object. Error: " + th.getLocalizedMessage();
        com.vungle.ads.internal.model.a r32 = this.advertisement;
        if (r32 == null) goto L72;
        r7 = r32.eventId();
    L72:
        AnalyticsClient.logError$vungle_ads_release$default(r30, 209, r31, r20, null, r7, 8, null);
        r0 = new AdMarkupInvalidError();
        goto L5
    L61:
        if (r21.length() == 0) goto L64;
        r10 = false;
        goto L65
    L39:
        switch(b.$EnumSwitchMapping$0[r9.ordinal()]) {
            case 1: goto L57;
            case 2: goto L46;
            case 3: goto L45;
            case 4: goto L44;
            case 5: goto L43;
            case 6: goto L42;
            default: goto L41;
        };
    L42:
        int r33 = 206;
    L47:
        Sdk$SDKError.Reason r34 = VungleError.Companion.codeToLoggableReason(r33);
        String r35 = this.adState + " state is incorrect for load";
        com.vungle.ads.internal.model.a r36 = this.advertisement;
        if (r36 == null) goto L50;
        String r37 = r36.getCreativeId();
    L51:
        com.vungle.ads.internal.model.a r38 = this.advertisement;
        if (r38 == null) goto L54;
        String r39 = r38.eventId();
    L55:
        r0 = new InvalidAdStateError(10042, r34, r35, r20, r37, r39).logError$vungle_ads_release();
        goto L5
    L54:
        r39 = null;
        goto L55
    L50:
        r37 = null;
        goto L51
    L43:
        r33 = 202;
        goto L47
    L44:
        r33 = 205;
        goto L47
    L45:
        r33 = MaxErrorCodes.NO_FILL;
        goto L47
    L46:
        r33 = 203;
        goto L47
    L41:
        throw new NoWhenBranchMatchedException();
    L57:
        throw new NotImplementedError(null, 1, null);
    }

    @Override // com.vungle.ads.internal.load.a
    public void onFailure(@NotNull VungleError r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        setAdState(AdState.ERROR);
        com.vungle.ads.internal.load.a r0 = this.adLoaderCallback;
        if (r0 == null) goto L6;
        r0.onFailure(r2);
        return;
    }

    @Override // com.vungle.ads.internal.load.a
    public void onSuccess(@NotNull com.vungle.ads.internal.model.a r13) {
        Intrinsics.checkNotNullParameter(r13, "advertisement");
        this.advertisement = r13;
        setAdState(AdState.READY);
        adLoadedAndUpdateConfigure$vungle_ads_release(r13);
        com.vungle.ads.internal.load.a r0 = this.adLoaderCallback;
        if (r0 == null) goto L5;
        r0.onSuccess(r13);
    L5:
        a1 r1 = this.requestMetric;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r13.adLoadOptimizationEnabled() == true) goto L10;
        r1.setMetricType(Sdk$SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_DURATION_MS);
    L10:
        r1.markEnd();
        AnalyticsClient r2 = AnalyticsClient.INSTANCE;
        com.vungle.ads.internal.model.i r3 = this.placement;
        if (r3 == null) goto L13;
        String r4 = r3.getReferenceId();
    L14:
        AnalyticsClient.logMetric$vungle_ads_release$default(r2, r1, r4, r13.getCreativeId(), r13.eventId(), null, 16, null);
        long r5 = r1.calculateIntervalDuration();
        ServiceLocator.Companion r6 = ServiceLocator.Companion;
        final Context r7 = this.context;
        LazyThreadSafetyMode r8 = LazyThreadSafetyMode.SYNCHRONIZED;
        kotlin.j r9 = k.a(r8, new AdInternal$onSuccess$lambda9$$inlined$inject$1(r7));
        final Context r10 = this.context;
        kotlin.j r11 = k.a(r8, new AdInternal$onSuccess$lambda9$$inlined$inject$2(r10));
        List r12 = com.vungle.ads.internal.model.a.getTpatUrls$default(r13, "ad.loadDuration", String.valueOf(r5), null, 4, null);
        if (r12 == null) goto L19;
        new com.vungle.ads.internal.network.g(getVungleApiClient(), r13.placementId(), r13.getCreativeId(), r13.eventId(), m71onSuccess$lambda9$lambda6(r9).getIoExecutor(), m72onSuccess$lambda9$lambda7(r11), getSignalManager()).sendTpats(r12, m71onSuccess$lambda9$lambda6(r9).getJobExecutor());
        return;
    L19:
        return;
    L13:
        r4 = null;
        goto L14
    }

    public final void play(@Nullable Context r3, @NotNull com.vungle.ads.internal.presenter.b r4) {
        Intrinsics.checkNotNullParameter(r4, "adPlayCallback");
        if (r3 == null) goto L5;
        WeakReference<Context> r0 = new WeakReference(r3);
    L6:
        this.playContext = r0;
        VungleError r5 = canPlayAd(true);
        if (r5 == null) goto L12;
        r4.onFailure(r5);
        if (isErrorTerminal$vungle_ads_release(r5.getCode()) == false) goto L20;
        setAdState(AdState.ERROR);
        return;
    L20:
        return;
    L12:
        com.vungle.ads.internal.model.i r6 = this.placement;
        if (r6 != null) goto L15;
        return;
    L15:
        com.vungle.ads.internal.model.a r1 = this.advertisement;
        if (r1 != null) goto L18;
        return;
    L18:
        c r2 = new c(r4, this);
        cancelDownload$vungle_ads_release();
        renderAd$vungle_ads_release(r2, r6, r1);
        return;
    L5:
        r0 = null;
        goto L6
    }

    public void renderAd$vungle_ads_release(@Nullable com.vungle.ads.internal.presenter.b r3, @NotNull com.vungle.ads.internal.model.i r4, @NotNull com.vungle.ads.internal.model.a r5) {
        Intrinsics.checkNotNullParameter(r4, "placement");
        Intrinsics.checkNotNullParameter(r5, "advertisement");
        AdActivity.a r0 = AdActivity.Companion;
        r0.setEventListener$vungle_ads_release(new d(r3, r4));
        r0.setAdvertisement$vungle_ads_release(r5);
        r0.setBidPayload$vungle_ads_release(this.bidPayload);
        WeakReference<Context> r6 = this.playContext;
        if (r6 == null) goto L6;
        Context r7 = r6.get();
        if (r7 == null) goto L6;
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "playContext?.get() ?: context");
        Intent r8 = r0.createIntent(r7, r4.getReferenceId(), r5.eventId());
        ActivityManager.Companion.startWhenForeground(r7, null, r8, null);
        return;
    L6:
        r7 = this.context;
        goto L7
    }

    public final void setAdState(@NotNull AdState r5) {
        Intrinsics.checkNotNullParameter(r5, "value");
        if (r5.isTerminalState() == false) goto L9;
        com.vungle.ads.internal.model.a r0 = this.advertisement;
        if (r0 == null) goto L9;
        String r1 = r0.eventId();
        if (r1 == null) goto L9;
        ServiceLocator.Companion r2 = ServiceLocator.Companion;
        final Context r3 = this.context;
        kotlin.j r4 = k.a(LazyThreadSafetyMode.SYNCHRONIZED, new AdInternal$_set_adState_$lambda1$$inlined$inject$1(r3));
        JobInfo r6 = CleanupJob.Companion.makeJobInfo(r1);
        m66_set_adState_$lambda1$lambda0(r4).execute(r6);
    L9:
        this.adState = this.adState.transitionTo(r5);
    }

    public final void setAdvertisement(@Nullable com.vungle.ads.internal.model.a r1) {
        this.advertisement = r1;
    }

    public final void setBidPayload(@Nullable BidPayload r1) {
        this.bidPayload = r1;
    }

    public final void setPlacement(@Nullable com.vungle.ads.internal.model.i r1) {
        this.placement = r1;
    }
}
