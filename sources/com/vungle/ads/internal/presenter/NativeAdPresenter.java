package com.vungle.ads.internal.presenter;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.PrivacyUrlError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.NativeOMTracker;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.util.p;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class NativeAdPresenter {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private Long adStartTime;
    private boolean adViewed;

    @Nullable
    private final com.vungle.ads.internal.model.a advertisement;

    @Nullable
    private com.vungle.ads.internal.presenter.a bus;

    @NotNull
    private final Context context;

    @Nullable
    private Dialog currentDialog;

    @NotNull
    private final n delegate;

    @NotNull
    private Executor executor;

    @NotNull
    private final kotlin.j executors$delegate;

    @Nullable
    private NativeOMTracker omTracker;

    @NotNull
    private final kotlin.j pathProvider$delegate;

    @NotNull
    private final com.vungle.ads.internal.platform.d platform;

    @NotNull
    private final kotlin.j signalManager$delegate;

    @NotNull
    private final kotlin.j vungleApiClient$delegate;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements com.vungle.ads.internal.ui.a {
        final /* synthetic */ com.vungle.ads.internal.network.g $tpatSender;
        final /* synthetic */ NativeAdPresenter this$0;

        b(NativeAdPresenter r1, com.vungle.ads.internal.network.g r2) {
            this.this$0 = r1;
            this.$tpatSender = r2;
        }

        @Override // com.vungle.ads.internal.ui.a
        public void onDeeplinkClick(boolean r8) {
            com.vungle.ads.internal.model.a r1 = NativeAdPresenter.access$getAdvertisement$p(this.this$0);
            if (r1 == null) goto L5;
            List r9 = com.vungle.ads.internal.model.a.getTpatUrls$default(r1, "deeplink.click", String.valueOf(r8), null, 4, null);
        L6:
            if (r9 == null) goto L11;
            com.vungle.ads.internal.network.g r0 = this.$tpatSender;
            NativeAdPresenter r2 = this.this$0;
            Iterator r10 = r9.iterator();
        L9:
            if (r10.hasNext() == false) goto L13;
            r0.sendTpat((String) r10.next(), NativeAdPresenter.access$getExecutor$p(r2));
            goto L9
        L13:
            return;
        L11:
            return;
        L5:
            r9 = null;
            goto L6
        }
    }

    static {
        Companion = new a(null);
    }

    public NativeAdPresenter(@NotNull final Context r2, @NotNull n r3, @Nullable com.vungle.ads.internal.model.a r4, @NotNull Executor r5, @NotNull com.vungle.ads.internal.platform.d r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "delegate");
        Intrinsics.checkNotNullParameter(r5, "executor");
        Intrinsics.checkNotNullParameter(r6, "platform");
        this.context = r2;
        this.delegate = r3;
        this.advertisement = r4;
        this.executor = r5;
        this.platform = r6;
        ServiceLocator.Companion r7 = ServiceLocator.Companion;
        LazyThreadSafetyMode r8 = LazyThreadSafetyMode.SYNCHRONIZED;
        this.vungleApiClient$delegate = kotlin.k.a(r8, new NativeAdPresenter$special$$inlined$inject$1(r2));
        this.executors$delegate = kotlin.k.a(r8, new NativeAdPresenter$special$$inlined$inject$2(r2));
        this.pathProvider$delegate = kotlin.k.a(r8, new NativeAdPresenter$special$$inlined$inject$3(r2));
        this.signalManager$delegate = kotlin.k.a(r8, new NativeAdPresenter$special$$inlined$inject$4(r2));
    }

    public static /* synthetic */ void a(NativeAdPresenter r0, DialogInterface r1, int r2) {
        m135showGdpr$lambda8(r0, r1, r2);
    }

    public static final /* synthetic */ com.vungle.ads.internal.model.a access$getAdvertisement$p(NativeAdPresenter r0) {
        return r0.advertisement;
    }

    public static final /* synthetic */ Executor access$getExecutor$p(NativeAdPresenter r0) {
        return r0.executor;
    }

    public static /* synthetic */ void b(NativeAdPresenter r0, DialogInterface r1) {
        m136showGdpr$lambda9(r0, r1);
    }

    private final com.vungle.ads.internal.executor.a getExecutors() {
        return (com.vungle.ads.internal.executor.a) this.executors$delegate.getValue();
    }

    private final p getPathProvider() {
        return (p) this.pathProvider$delegate.getValue();
    }

    private final SignalManager getSignalManager() {
        return (SignalManager) this.signalManager$delegate.getValue();
    }

    private final VungleApiClient getVungleApiClient() {
        return (VungleApiClient) this.vungleApiClient$delegate.getValue();
    }

    private final boolean needShowGdpr() {
        if (ConfigManager.INSTANCE.getGDPRIsCountryDataProtected() == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c("unknown", com.vungle.ads.internal.privacy.a.INSTANCE.getConsentStatus()) == false) goto L7;
        return true;
    }

    private final void onDownload(String r18) {
        com.vungle.ads.internal.model.a r2 = this.advertisement;
        if (r2 == null) goto L5;
        List r3 = com.vungle.ads.internal.model.a.getTpatUrls$default(r2, "clickUrl", null, null, 6, null);
    L6:
        VungleApiClient r10 = getVungleApiClient();
        String r11 = this.delegate.getPlacementRefId();
        com.vungle.ads.internal.model.a r4 = this.advertisement;
        if (r4 == null) goto L9;
        String r12 = r4.getCreativeId();
    L10:
        com.vungle.ads.internal.model.a r5 = this.advertisement;
        if (r5 == null) goto L13;
        String r13 = r5.eventId();
    L14:
        com.vungle.ads.internal.network.g r6 = new com.vungle.ads.internal.network.g(r10, r11, r12, r13, getExecutors().getIoExecutor(), getPathProvider(), getSignalManager());
        if (r3 != null) goto L17;
    L20:
        boolean r7 = true;
    L21:
        if (r7 == false) goto L27;
        AnalyticsClient r9 = AnalyticsClient.INSTANCE;
        String r14 = this.delegate.getPlacementRefId();
        com.vungle.ads.internal.model.a r8 = this.advertisement;
        if (r8 == null) goto L25;
        String r15 = r8.getCreativeId();
    L26:
        AnalyticsClient.logError$vungle_ads_release$default(r9, 129, "Empty tpat key: clickUrl", r14, r15, null, 16, null);
    L31:
        if (r18 == null) goto L33;
        r6.sendTpat(r18, this.executor);
    L33:
        com.vungle.ads.internal.model.a r16 = this.advertisement;
        if (r16 == null) goto L38;
        com.vungle.ads.internal.model.a.c r17 = r16.adUnit();
        if (r17 == null) goto L38;
        String r19 = r17.getDeeplinkUrl();
    L39:
        com.vungle.ads.internal.util.e.launch(r19, r18, this.context, new com.vungle.ads.internal.ui.b(this.bus, null), new b(this, r6));
        com.vungle.ads.internal.presenter.a r1 = this.bus;
        if (r1 == null) goto L44;
        r1.onNext("open", "adClick", this.delegate.getPlacementRefId());
        return;
    L44:
        return;
    L38:
        r19 = null;
        goto L39
    L25:
        r15 = null;
        goto L26
    L27:
        Iterator r20 = r3.iterator();
    L29:
        if (r20.hasNext() == false) goto L31;
        r6.sendTpat((String) r20.next(), this.executor);
        goto L29
    L17:
        if (r3.isEmpty() == true) goto L20;
        r7 = false;
        goto L21
    L13:
        r13 = null;
        goto L14
    L9:
        r12 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private final void onPrivacy(String r6) {
        if (r6 == null) goto L18;
        String r1 = null;
        if (com.vungle.ads.internal.util.i.INSTANCE.isValidUrl(r6) == true) goto L15;
        VungleError r7 = new PrivacyUrlError(r6).setPlacementId$vungle_ads_release(this.delegate.getPlacementRefId());
        com.vungle.ads.internal.model.a r0 = this.advertisement;
        if (r0 == null) goto L8;
        String r2 = r0.getCreativeId();
    L9:
        VungleError r8 = r7.setCreativeId$vungle_ads_release(r2);
        com.vungle.ads.internal.model.a r3 = this.advertisement;
        if (r3 == null) goto L12;
        r1 = r3.eventId();
    L12:
        r8.setEventId$vungle_ads_release(r1).logErrorNoReturnValue$vungle_ads_release();
        return;
    L8:
        r2 = null;
        goto L9
    L15:
        if (com.vungle.ads.internal.util.e.launch(null, r6, this.context, new com.vungle.ads.internal.ui.b(this.bus, this.delegate.getPlacementRefId()), null) == true) goto L19;
        new PrivacyUrlError(r6).logErrorNoReturnValue$vungle_ads_release();
        return;
    L19:
        return;
    }

    public static /* synthetic */ void processCommand$default(NativeAdPresenter r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.processCommand(r1, r2);
    }

    private final void showGdpr() {
        com.vungle.ads.internal.privacy.a.INSTANCE.updateGdprConsent("opted_out_by_timeout", "vungle_modal", null);
        if ((this.context instanceof Activity) == true) goto L6;
        com.vungle.ads.internal.util.o.Companion.w("NativeAdPresenter", "We can not show GDPR dialog with application context.");
        return;
    L6:
        DialogInterface.OnClickListener r0 = new l(this);
        ConfigManager r1 = ConfigManager.INSTANCE;
        String r2 = r1.getGDPRConsentTitle();
        String r3 = r1.getGDPRConsentMessage();
        String r4 = r1.getGDPRButtonAccept();
        String r5 = r1.getGDPRButtonDeny();
        Context r7 = this.context;
        AlertDialog.Builder r6 = new AlertDialog.Builder(new ContextThemeWrapper(r7, ((Activity) r7).getApplicationInfo().theme));
        boolean r8 = true;
        if (r2 != null) goto L9;
    L12:
        boolean r9 = true;
    L13:
        if (r9 == true) goto L15;
        r6.setTitle(r2);
    L15:
        if (r3 != null) goto L17;
    L20:
        if (r8 == true) goto L22;
        r6.setMessage(r3);
    L22:
        r6.setPositiveButton(r4, r0);
        r6.setNegativeButton(r5, r0);
        r6.setCancelable(false);
        AlertDialog r10 = r6.create();
        r10.setOnDismissListener(new m(this));
        this.currentDialog = r10;
        r10.show();
        return;
    L17:
        if (r3.length() == 0) goto L20;
        r8 = false;
        goto L20
    L9:
        if (r2.length() == 0) goto L12;
        r9 = false;
        goto L13
    }

    /* JADX INFO: renamed from: showGdpr$lambda-8, reason: not valid java name */
    private static final void m135showGdpr$lambda8(NativeAdPresenter r2, DialogInterface r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4 != (-2)) goto L5;
        PrivacyConsent r5 = PrivacyConsent.OPT_OUT;
    L9:
        String r6 = r5.getValue();
    L10:
        com.vungle.ads.internal.privacy.a.INSTANCE.updateGdprConsent(r6, "vungle_modal", null);
        r2.start();
        return;
    L5:
        if (r4 == (-1)) goto L7;
        r6 = "opted_out_by_timeout";
        goto L10
    L7:
        r5 = PrivacyConsent.OPT_IN;
        goto L9
    }

    /* JADX INFO: renamed from: showGdpr$lambda-9, reason: not valid java name */
    private static final void m136showGdpr$lambda9(NativeAdPresenter r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.currentDialog = null;
    }

    private final void start() {
        if (needShowGdpr() == false) goto L6;
        showGdpr();
        return;
    }

    public final void detach() {
        NativeOMTracker r0 = this.omTracker;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        Dialog r1 = this.currentDialog;
        if (r1 != null) goto L8;
    L10:
        Long r2 = this.adStartTime;
        if (r2 == null) goto L29;
        long r4 = System.currentTimeMillis() - r2.longValue();
        VungleApiClient r7 = getVungleApiClient();
        com.vungle.ads.internal.model.a r3 = this.advertisement;
        if (r3 == null) goto L15;
        String r8 = r3.placementId();
    L16:
        com.vungle.ads.internal.model.a r5 = this.advertisement;
        if (r5 == null) goto L19;
        String r9 = r5.getCreativeId();
    L20:
        com.vungle.ads.internal.model.a r6 = this.advertisement;
        if (r6 == null) goto L23;
        String r10 = r6.eventId();
    L24:
        com.vungle.ads.internal.network.g r11 = new com.vungle.ads.internal.network.g(r7, r8, r9, r10, getExecutors().getIoExecutor(), getPathProvider(), getSignalManager());
        com.vungle.ads.internal.model.a r12 = this.advertisement;
        if (r12 == null) goto L29;
        List<String> r13 = r12.getTpatUrls("ad.close", String.valueOf(r4), String.valueOf(this.platform.getVolumeLevel()));
        if (r13 == null) goto L29;
        r11.sendTpats(r13, this.executor);
        goto L29
    L23:
        r10 = null;
        goto L24
    L19:
        r9 = null;
        goto L20
    L15:
        r8 = null;
    L29:
        com.vungle.ads.internal.presenter.a r14 = this.bus;
        if (r14 == null) goto L33;
        r14.onNext("end", null, this.delegate.getPlacementRefId());
        return;
    L33:
        return;
    L8:
        if (r1.isShowing() == false) goto L10;
        r1.dismiss();
        goto L10
    }

    public final void initOMTracker(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "omSdkData");
        com.vungle.ads.internal.model.a r0 = this.advertisement;
        boolean r1 = false;
        if (r0 == null) goto L5;
        boolean r2 = r0.omEnabled();
    L7:
        if (r4.length() <= 0) goto L9;
        r1 = true;
    L9:
        if (r1 == true) goto L11;
        return;
    L11:
        if (ConfigManager.INSTANCE.omEnabled() == false) goto L16;
        if (r2 == false) goto L17;
        this.omTracker = new NativeOMTracker(r4);
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r2 = false;
        goto L7
    }

    public final void onImpression() {
        NativeOMTracker r0 = this.omTracker;
        if (r0 == null) goto L6;
        r0.impressionOccurred();
        return;
    }

    public final void prepare() {
        start();
        com.vungle.ads.internal.presenter.a r0 = this.bus;
        if (r0 == null) goto L5;
        r0.onNext("start", null, this.delegate.getPlacementRefId());
    L5:
        this.adStartTime = Long.valueOf(System.currentTimeMillis());
    }

    public final void processCommand(@NotNull String r20, @Nullable String r21) {
        Intrinsics.checkNotNullParameter(r20, "action");
        boolean r8 = true;
        String r9 = null;
        switch(r20.hashCode()) {
            case -511324706: goto L83;
            case 3566511: goto L36;
            case 1118284383: goto L11;
            case 1427818632: goto L6;
            default: goto L87;
        };
    L87:
        com.vungle.ads.internal.util.o.Companion.w("NativeAdPresenter", "Unknown native ad action: " + r20);
        return;
    L6:
        if (r20.equals("download") == false) goto L87;
        onDownload(r21);
        return;
    L11:
        if (r20.equals("videoViewed") == false) goto L87;
        com.vungle.ads.internal.presenter.a r1 = this.bus;
        if (r1 != null) goto L16;
        return;
    L16:
        if (this.adViewed == true) goto L92;
        this.adViewed = true;
        if (r1 == null) goto L21;
        r1.onNext("adViewed", null, this.delegate.getPlacementRefId());
    L21:
        VungleApiClient r11 = getVungleApiClient();
        String r12 = this.delegate.getPlacementRefId();
        com.vungle.ads.internal.model.a r2 = this.advertisement;
        if (r2 == null) goto L24;
        String r13 = r2.getCreativeId();
    L25:
        com.vungle.ads.internal.model.a r3 = this.advertisement;
        if (r3 == null) goto L28;
        r9 = r3.eventId();
    L28:
        com.vungle.ads.internal.network.g r4 = new com.vungle.ads.internal.network.g(r11, r12, r13, r9, getExecutors().getIoExecutor(), getPathProvider(), getSignalManager());
        List<String> r5 = this.delegate.getImpressionUrls();
        if (r5 == null) goto L91;
        Iterator<T> r6 = r5.iterator();
    L32:
        if (r6.hasNext() == false) goto L93;
        r4.sendTpat((String) r6.next(), this.executor);
        goto L32
    L93:
        return;
    L91:
        return;
    L24:
        r13 = null;
        goto L25
    L92:
        return;
    L36:
        if (r20.equals("tpat") == false) goto L87;
        if (r21 != null) goto L41;
    L44:
        boolean r7 = true;
    L45:
        if (r7 == false) goto L52;
        AnalyticsClient r14 = AnalyticsClient.INSTANCE;
        String r15 = this.delegate.getPlacementRefId();
        com.vungle.ads.internal.model.a r10 = this.advertisement;
        if (r10 == null) goto L49;
        r9 = r10.getCreativeId();
    L49:
        AnalyticsClient.logError$vungle_ads_release$default(r14, 129, "Empty tpat key", r15, r9, null, 16, null);
        return;
    L52:
        if (Intrinsics.c(r21, "checkpoint.0") == false) goto L56;
        com.vungle.ads.internal.model.a r16 = this.advertisement;
        if (r16 == null) goto L59;
        List<String> r17 = r16.getTpatUrls(r21, this.platform.getCarrierName(), String.valueOf(this.platform.getVolumeLevel()));
    L60:
        if (r17 != null) goto L62;
    L65:
        if (r8 == false) goto L70;
        AnalyticsClient r18 = AnalyticsClient.INSTANCE;
        String r19 = "Empty urls for tpat: " + r21;
        String r110 = this.delegate.getPlacementRefId();
        com.vungle.ads.internal.model.a r22 = this.advertisement;
        if (r22 == null) goto L69;
        r9 = r22.getCreativeId();
    L69:
        AnalyticsClient.logError$vungle_ads_release$default(r18, TJ.FLAG_FORCESSE3, r19, r110, r9, null, 16, null);
        return;
    L70:
        VungleApiClient r23 = getVungleApiClient();
        String r24 = this.delegate.getPlacementRefId();
        com.vungle.ads.internal.model.a r25 = this.advertisement;
        if (r25 == null) goto L73;
        String r26 = r25.getCreativeId();
    L74:
        com.vungle.ads.internal.model.a r27 = this.advertisement;
        if (r27 == null) goto L77;
        r9 = r27.eventId();
    L77:
        com.vungle.ads.internal.network.g r111 = new com.vungle.ads.internal.network.g(r23, r24, r26, r9, getExecutors().getIoExecutor(), getPathProvider(), getSignalManager());
        Iterator<T> r28 = r17.iterator();
    L79:
        if (r28.hasNext() == false) goto L94;
        r111.sendTpat((String) r28.next(), this.executor);
        goto L79
    L94:
        return;
    L73:
        r26 = null;
        goto L74
    L62:
        if (r17.isEmpty() == true) goto L65;
        r8 = false;
    L59:
        r17 = null;
        goto L60
    L56:
        com.vungle.ads.internal.model.a r29 = this.advertisement;
        if (r29 == null) goto L59;
        r17 = com.vungle.ads.internal.model.a.getTpatUrls$default(r29, r21, null, null, 6, null);
        goto L60
    L41:
        if (r21.length() == 0) goto L44;
        r7 = false;
        goto L45
    L83:
        if (r20.equals("openPrivacy") == false) goto L87;
        onPrivacy(r21);
    }

    public final void setEventListener(@Nullable com.vungle.ads.internal.presenter.a r1) {
        this.bus = r1;
    }

    public final void startTracking(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "rootView");
        NativeOMTracker r0 = this.omTracker;
        if (r0 == null) goto L6;
        r0.start(r2);
        return;
    }
}
