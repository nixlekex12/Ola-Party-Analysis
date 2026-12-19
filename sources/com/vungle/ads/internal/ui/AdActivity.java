package com.vungle.ads.internal.ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.e4;
import androidx.core.view.i3;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.vungle.ads.AdCantPlayWithoutWebView;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.ConcurrentPlaybackUnsupported;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.model.i;
import com.vungle.ads.internal.model.l;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.presenter.o;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.ui.view.MRAIDAdWidget;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class AdActivity extends Activity {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private static com.vungle.ads.internal.model.a advertisement;

    @Nullable
    private static BidPayload bidPayload;

    @Nullable
    private static com.vungle.ads.internal.presenter.a eventListener;

    @Nullable
    private static o presenterDelegate;

    @Nullable
    private MRAIDAdWidget mraidAdWidget;

    @Nullable
    private MRAIDPresenter mraidPresenter;

    @NotNull
    private String placementRefId;

    @Nullable
    private l unclosedAd;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String access$getEventId(a r0, Intent r1) {
            return r0.getEventId(r1);
        }

        public static final /* synthetic */ String access$getPlacement(a r0, Intent r1) {
            return r0.getPlacement(r1);
        }

        private final String getEventId(Intent r3) {
            Bundle r4 = r3.getExtras();     // Catch: Exception -> L8
            if (r4 == null) goto L11;
            return r4.getString("request_eventId");
        L11:
            return null;
        L12:
            return null;
        }

        private final String getPlacement(Intent r3) {
            Bundle r4 = r3.getExtras();     // Catch: Exception -> L8
            if (r4 == null) goto L11;
            return r4.getString("request");
        L11:
            return null;
        L12:
            return null;
        }

        @VisibleForTesting
        public static /* synthetic */ void getREQUEST_KEY_EVENT_ID_EXTRA$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getREQUEST_KEY_EXTRA$vungle_ads_release$annotations() {
        }

        @NotNull
        public final Intent createIntent(@Nullable Context r3, @NotNull String r4, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r4, "placement");
            Intent r0 = new Intent(r3, VungleActivity.class);
            if ((r3 instanceof Activity) == true) goto L5;
            r0.addFlags(268435456);
        L5:
            Bundle r6 = new Bundle();
            r6.putString("request", r4);
            r6.putString("request_eventId", r5);
            r0.putExtras(r6);
            return r0;
        }

        @Nullable
        public final com.vungle.ads.internal.model.a getAdvertisement$vungle_ads_release() {
            return AdActivity.access$getAdvertisement$cp();
        }

        @Nullable
        public final BidPayload getBidPayload$vungle_ads_release() {
            return AdActivity.access$getBidPayload$cp();
        }

        @VisibleForTesting
        @Nullable
        public final com.vungle.ads.internal.presenter.a getEventListener$vungle_ads_release() {
            return AdActivity.access$getEventListener$cp();
        }

        @Nullable
        public final o getPresenterDelegate$vungle_ads_release() {
            return AdActivity.access$getPresenterDelegate$cp();
        }

        public final void setAdvertisement$vungle_ads_release(@Nullable com.vungle.ads.internal.model.a r1) {
            AdActivity.access$setAdvertisement$cp(r1);
        }

        public final void setBidPayload$vungle_ads_release(@Nullable BidPayload r1) {
            AdActivity.access$setBidPayload$cp(r1);
        }

        public final void setEventListener$vungle_ads_release(@Nullable com.vungle.ads.internal.presenter.a r1) {
            AdActivity.access$setEventListener$cp(r1);
        }

        public final void setPresenterDelegate$vungle_ads_release(@Nullable o r1) {
            AdActivity.access$setPresenterDelegate$cp(r1);
        }
    }

    @Metadata
    public static final class b implements MRAIDAdWidget.a {
        final /* synthetic */ j<SignalManager> $signalManager$delegate;
        final /* synthetic */ AdActivity this$0;

        b(AdActivity r1, j<SignalManager> r2) {
            this.this$0 = r1;
            this.$signalManager$delegate = r2;
        }

        @Override // com.vungle.ads.internal.ui.view.MRAIDAdWidget.a
        public void close() {
            l r0 = AdActivity.access$getUnclosedAd$p(this.this$0);
            if (r0 == null) goto L5;
            AdActivity.m145access$onCreate$lambda2(this.$signalManager$delegate).removeUnclosedAd(r0);
        L5:
            this.this$0.finish();
        }
    }

    @Metadata
    public static final class c implements MRAIDAdWidget.d {
        final /* synthetic */ AdActivity this$0;

        c(AdActivity r1) {
            this.this$0 = r1;
        }

        @Override // com.vungle.ads.internal.ui.view.MRAIDAdWidget.d
        public boolean onTouch(@Nullable MotionEvent r2) {
            MRAIDPresenter r0 = this.this$0.getMraidPresenter$vungle_ads_release();
            if (r0 == null) goto L7;
            r0.onViewTouched(r2);
            return false;
        L7:
            return false;
        }
    }

    @Metadata
    public static final class d implements MRAIDAdWidget.e {
        final /* synthetic */ AdActivity this$0;

        d(AdActivity r1) {
            this.this$0 = r1;
        }

        @Override // com.vungle.ads.internal.ui.view.MRAIDAdWidget.e
        public void setOrientation(int r2) {
            this.this$0.setRequestedOrientation(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public AdActivity() {
        this.placementRefId = "";
    }

    public static final /* synthetic */ com.vungle.ads.internal.model.a access$getAdvertisement$cp() {
        return advertisement;
    }

    public static final /* synthetic */ BidPayload access$getBidPayload$cp() {
        return bidPayload;
    }

    public static final /* synthetic */ com.vungle.ads.internal.presenter.a access$getEventListener$cp() {
        return eventListener;
    }

    public static final /* synthetic */ o access$getPresenterDelegate$cp() {
        return presenterDelegate;
    }

    public static final /* synthetic */ l access$getUnclosedAd$p(AdActivity r0) {
        return r0.unclosedAd;
    }

    /* JADX INFO: renamed from: access$onCreate$lambda-2, reason: not valid java name */
    public static final /* synthetic */ SignalManager m145access$onCreate$lambda2(j r0) {
        return m146onCreate$lambda2(r0);
    }

    public static final /* synthetic */ void access$setAdvertisement$cp(com.vungle.ads.internal.model.a r0) {
        advertisement = r0;
    }

    public static final /* synthetic */ void access$setBidPayload$cp(BidPayload r0) {
        bidPayload = r0;
    }

    public static final /* synthetic */ void access$setEventListener$cp(com.vungle.ads.internal.presenter.a r0) {
        eventListener = r0;
    }

    public static final /* synthetic */ void access$setPresenterDelegate$cp(o r0) {
        presenterDelegate = r0;
    }

    @VisibleForTesting
    public static /* synthetic */ void getMraidAdWidget$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getMraidPresenter$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPlacementRefId$vungle_ads_release$annotations() {
    }

    private final void hideSystemUi() {
        e4 r0 = i3.a(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(r0, "getInsetsController(window, window.decorView)");
        r0.b(2);
        r0.a(WindowInsetsCompat.Type.c());
    }

    private final void onConcurrentPlaybackError(String r4) {
        ConcurrentPlaybackUnsupported r0 = new ConcurrentPlaybackUnsupported();
        com.vungle.ads.internal.presenter.a r1 = eventListener;
        if (r1 == null) goto L5;
        r1.onError(r0, r4);
    L5:
        r0.setPlacementId(this.placementRefId);
        com.vungle.ads.internal.model.a r5 = advertisement;
        String r2 = null;
        if (r5 == null) goto L8;
        String r6 = r5.getCreativeId();
    L9:
        r0.setCreativeId(r6);
        com.vungle.ads.internal.model.a r7 = advertisement;
        if (r7 == null) goto L12;
        r2 = r7.eventId();
    L12:
        r0.setEventId(r2);
        r0.logErrorNoReturnValue$vungle_ads_release();
        com.vungle.ads.internal.util.o.Companion.e("AdActivity", "onConcurrentPlaybackError: " + r0.getLocalizedMessage());
        return;
    L8:
        r6 = null;
        goto L9
    }

    /* JADX INFO: renamed from: onCreate$lambda-2, reason: not valid java name */
    private static final SignalManager m146onCreate$lambda2(j<SignalManager> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: onCreate$lambda-6, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.a m147onCreate$lambda6(j<? extends com.vungle.ads.internal.executor.a> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: onCreate$lambda-7, reason: not valid java name */
    private static final com.vungle.ads.internal.omsdk.c.b m148onCreate$lambda7(j<com.vungle.ads.internal.omsdk.c.b> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: onCreate$lambda-8, reason: not valid java name */
    private static final com.vungle.ads.internal.platform.d m149onCreate$lambda8(j<? extends com.vungle.ads.internal.platform.d> r0) {
        return r0.getValue();
    }

    @VisibleForTesting
    public boolean canRotate$vungle_ads_release() {
        return false;
    }

    @Nullable
    public final MRAIDAdWidget getMraidAdWidget$vungle_ads_release() {
        return this.mraidAdWidget;
    }

    @Nullable
    public final MRAIDPresenter getMraidPresenter$vungle_ads_release() {
        return this.mraidPresenter;
    }

    @NotNull
    public final String getPlacementRefId$vungle_ads_release() {
        return this.placementRefId;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        MRAIDPresenter r0 = this.mraidPresenter;
        if (r0 == null) goto L6;
        r0.handleExit();
        return;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r3) {
        Intrinsics.checkNotNullParameter(r3, "newConfig");
        super.onConfigurationChanged(r3);
        int r4 = r3.orientation;
        if (r4 != 2) goto L7;
        com.vungle.ads.internal.util.o.a r5 = com.vungle.ads.internal.util.o.Companion;
        String r1 = "landscape";
    L5:
        r5.d("AdActivity", r1);
    L9:
        MRAIDPresenter r6 = this.mraidPresenter;
        if (r6 == null) goto L13;
        r6.onViewConfigurationChanged();
        return;
    L13:
        return;
    L7:
        if (r4 != 1) goto L9;
        r5 = com.vungle.ads.internal.util.o.Companion;
        r1 = "portrait";
        goto L5
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r18) {
        super.onCreate(r18);
        requestWindowFeature(1);
        getWindow().setFlags(16777216, 16777216);
        a r2 = Companion;
        Intent r3 = getIntent();
        Intrinsics.checkNotNullExpressionValue(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        String r4 = String.valueOf(a.access$getPlacement(r2, r3));
        this.placementRefId = r4;
        com.vungle.ads.internal.model.a r14 = advertisement;
        ConfigManager r13 = ConfigManager.INSTANCE;
        i r5 = r13.getPlacement(r4);
        if (r5 == null) goto L39;
        if (r14 == null) goto L39;
        getWindow().getDecorView().setBackgroundColor(-16777216);
        String r6 = 0;
        l r7 = null;
        MRAIDAdWidget r15 = new MRAIDAdWidget(this);     // Catch: InstantiationException -> L27
        ServiceLocator.Companion r8 = ServiceLocator.Companion;
        LazyThreadSafetyMode r12 = LazyThreadSafetyMode.SYNCHRONIZED;
        j r9 = k.a(r12, new AdActivity$onCreate$$inlined$inject$1(this));
        Intent r10 = getIntent();
        Intrinsics.checkNotNullExpressionValue(r10, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        String r11 = a.access$getEventId(r2, r10);
        if (r11 == null) goto L11;
        r7 = new l(r11, r6, 2, r6);
    L11:
        this.unclosedAd = r7;
        if (r7 == null) goto L14;
        m146onCreate$lambda2(r9).recordUnclosedAd(r7);
    L14:
        r15.setCloseDelegate(new b(this, r9));
        r15.setOnViewTouchListener(new c(this));
        r15.setOrientationDelegate(new d(this));
        j r16 = k.a(r12, new AdActivity$onCreate$$inlined$inject$2(this));
        e r17 = new e(r14, r5, m147onCreate$lambda6(r16).getOffloadExecutor(), m146onCreate$lambda2(r9), null, 16, null);
        com.vungle.ads.internal.omsdk.c.b r19 = m148onCreate$lambda7(k.a(r12, new AdActivity$onCreate$$inlined$inject$3(this)));
        if (r13.omEnabled() == true) goto L17;
    L19:
        boolean r20 = false;
    L20:
        com.vungle.ads.internal.omsdk.c r110 = r19.make(r20);
        VungleThreadPoolExecutor r111 = m147onCreate$lambda6(r16).getJobExecutor();
        j r1 = k.a(r12, new AdActivity$onCreate$$inlined$inject$4(this));
        r17.setWebViewObserver(r110);
        MRAIDPresenter r21 = new MRAIDPresenter(r15, r14, r5, r17, r111, r110, bidPayload, m149onCreate$lambda8(r1));
        r21.setEventListener(eventListener);
        r21.setPresenterDelegate$vungle_ads_release(presenterDelegate);
        r21.prepare();
        setContentView(r15, r15.getLayoutParams());
        AdConfig r22 = r14.getAdConfig();
        if (r22 == null) goto L25;
        String r23 = r22.getWatermark$vungle_ads_release();
        if (r23 == null) goto L25;
        f r24 = new f(this, r23);
        ((FrameLayout) getWindow().getDecorView().findViewById(R.id.content)).addView(r24);
        r24.bringToFront();
    L25:
        this.mraidAdWidget = r15;
        this.mraidPresenter = r21;
        return;
    L17:
        if (r14.omEnabled() == false) goto L19;
        r20 = true;
    L27:
        com.vungle.ads.internal.presenter.a r25 = eventListener;
        if (r25 == null) goto L37;
        AdCantPlayWithoutWebView r26 = new AdCantPlayWithoutWebView();
        r26.setPlacementId$vungle_ads_release(this.placementRefId);
        com.vungle.ads.internal.model.a r27 = advertisement;
        if (r27 == null) goto L32;
        String r28 = r27.eventId();
    L33:
        r26.setEventId$vungle_ads_release(r28);
        com.vungle.ads.internal.model.a r29 = advertisement;
        if (r29 == null) goto L36;
        r6 = r29.getCreativeId();
    L36:
        r26.setCreativeId$vungle_ads_release(r6);
        r25.onError(r26.logError$vungle_ads_release(), this.placementRefId);
        goto L37
    L32:
        r28 = null;
    L37:
        finish();
        return;
    L39:
        com.vungle.ads.internal.presenter.a r30 = eventListener;
        if (r30 == null) goto L42;
        r30.onError(new AdNotLoadedCantPlay(), this.placementRefId);
    L42:
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        MRAIDPresenter r0 = this.mraidPresenter;
        if (r0 == null) goto L5;
        r0.detach((isChangingConfigurations() ? 1 : 0) | 2);
    L5:
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onNewIntent(@NotNull Intent r6) {
        Intrinsics.checkNotNullParameter(r6, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        super.onNewIntent(r6);
        a r0 = Companion;
        Intent r1 = getIntent();
        Intrinsics.checkNotNullExpressionValue(r1, "getIntent()");
        String r2 = a.access$getPlacement(r0, r1);
        String r3 = a.access$getPlacement(r0, r6);
        Intent r4 = getIntent();
        Intrinsics.checkNotNullExpressionValue(r4, "getIntent()");
        String r5 = a.access$getEventId(r0, r4);
        String r7 = a.access$getEventId(r0, r6);
        if (r2 == null) goto L7;
        if (r3 == null) goto L7;
        if (Intrinsics.c(r2, r3) == true) goto L7;
    L11:
        com.vungle.ads.internal.util.o.Companion.d("AdActivity", "Tried to play another placement " + r3 + " while playing " + r2);
        onConcurrentPlaybackError(r3);
        return;
    L7:
        if (r5 == null) goto L13;
        if (r7 != null) goto L10;
        return;
    L10:
        if (Intrinsics.c(r5, r7) == false) goto L11;
        return;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        MRAIDPresenter r0 = this.mraidPresenter;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        hideSystemUi();
        MRAIDPresenter r0 = this.mraidPresenter;
        if (r0 == null) goto L6;
        r0.start();
        return;
    }

    public final void setMraidAdWidget$vungle_ads_release(@Nullable MRAIDAdWidget r1) {
        this.mraidAdWidget = r1;
    }

    public final void setMraidPresenter$vungle_ads_release(@Nullable MRAIDPresenter r1) {
        this.mraidPresenter = r1;
    }

    public final void setPlacementRefId$vungle_ads_release(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.placementRefId = r2;
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int r2) {
        if (canRotate$vungle_ads_release() == false) goto L6;
        super.setRequestedOrientation(r2);
        return;
    }
}
