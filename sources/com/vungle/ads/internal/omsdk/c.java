package com.vungle.ads.internal.omsdk;

import android.webkit.WebView;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.tradplus.ads.vungle.BuildConfig;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c implements e {

    @NotNull
    public static final a Companion = null;
    private static final long DESTROY_DELAY_MS = 0;

    @Nullable
    private AdSession adSession;
    private final boolean enabled;
    private boolean started;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getDESTROY_DELAY_MS$annotations() {
        }

        public final long getDESTROY_DELAY_MS() {
            return c.access$getDESTROY_DELAY_MS$cp();
        }
    }

    @Metadata
    public static final class b {
        public b() {
        }

        @NotNull
        public final c make(boolean r3) {
            return new c(r3, null);
        }
    }

    static {
        Companion = new a(null);
        DESTROY_DELAY_MS = TimeUnit.SECONDS.toMillis(1);
    }

    private c(boolean r1) {
        this.enabled = r1;
    }

    public /* synthetic */ c(boolean r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ long access$getDESTROY_DELAY_MS$cp() {
        return DESTROY_DELAY_MS;
    }

    @Override // com.vungle.ads.internal.omsdk.e
    public void onPageFinished(@NotNull WebView r5) {
        Intrinsics.checkNotNullParameter(r5, "webView");
        if (this.started == true) goto L5;
        return;
    L5:
        if (this.adSession != null) goto L14;
        CreativeType r0 = CreativeType.DEFINED_BY_JAVASCRIPT;
        ImpressionType r1 = ImpressionType.DEFINED_BY_JAVASCRIPT;
        Owner r2 = Owner.JAVASCRIPT;
        AdSession r3 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(r0, r1, r2, r2, false), AdSessionContext.createHtmlAdSessionContext(Partner.createPartner("Vungle", BuildConfig.NETWORK_VERSION), r5, null, null));
        this.adSession = r3;
        if (r3 == null) goto L9;
        r3.registerAdView(r5);
    L9:
        AdSession r6 = this.adSession;
        if (r6 == null) goto L15;
        r6.start();
        return;
    L15:
        return;
    }

    public final void start() {
        if (this.enabled == true) goto L5;
        return;
    L5:
        if (Omid.isActive() == false) goto L9;
        this.started = true;
        return;
    }

    public final long stop() {
        if (this.started == false) goto L9;
        AdSession r0 = this.adSession;
        if (r0 == null) goto L9;
        if (r0 == null) goto L8;
        r0.finish();
    L8:
        long r1 = DESTROY_DELAY_MS;
    L10:
        this.started = false;
        this.adSession = null;
        return r1;
    L9:
        r1 = 0;
        goto L10
    }
}
