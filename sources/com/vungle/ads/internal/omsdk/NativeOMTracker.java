package com.vungle.ads.internal.omsdk;

import android.util.Base64;
import android.view.View;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.adsession.AdEvents;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.tradplus.ads.vungle.BuildConfig;
import com.vungle.ads.internal.util.o;
import java.net.URL;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.h;
import kotlinx.serialization.json.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class NativeOMTracker {

    @Nullable
    private AdEvents adEvents;

    @Nullable
    private AdSession adSession;

    @NotNull
    private final kotlinx.serialization.json.a json;

    public NativeOMTracker(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "omSdkData");
        kotlinx.serialization.json.a r0 = m.b(null, NativeOMTracker$json$1.INSTANCE, 1, null);
        this.json = r0;
        AdSessionConfiguration r2 = AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false);     // Catch: Exception -> L20
        Partner r3 = Partner.createPartner("Vungle", BuildConfig.NETWORK_VERSION);     // Catch: Exception -> L20
        byte[] r9 = Base64.decode(r8, 0);     // Catch: Exception -> L20
        if (r9 == null) goto L6;
        String r4 = new String(r9, kotlin.text.b.b);     // Catch: Exception -> L20
        kotlinx.serialization.c<Object> r10 = h.b(r0.a(), z.m(com.vungle.ads.internal.model.h.class));     // Catch: Exception -> L20
        Intrinsics.f(r10, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L20
        com.vungle.ads.internal.model.h r11 = (com.vungle.ads.internal.model.h) r0.d(r10, r4);     // Catch: Exception -> L20
    L7:
        if (r11 == null) goto L9;
        String r1 = r11.getVendorKey();     // Catch: Exception -> L20
    L11:
        if (r11 == null) goto L13;
        String r5 = r11.getVendorURL();     // Catch: Exception -> L20
    L14:
        URL r6 = new URL(r5);     // Catch: Exception -> L20
        if (r11 == null) goto L17;
        String r12 = r11.getParams();     // Catch: Exception -> L20
    L18:
        VerificationScriptResource r13 = VerificationScriptResource.createVerificationScriptResourceWithParameters(r1, r6, r12);     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r13, "verificationScriptResource");     // Catch: Exception -> L20
        this.adSession = AdSession.createAdSession(r2, AdSessionContext.createNativeAdSessionContext(r3, d.INSTANCE.getOM_JS$vungle_ads_release(), r.e(r13), null, null));     // Catch: Exception -> L20
        return;
    L17:
        r12 = null;
        goto L18
    L13:
        r5 = null;
        goto L14
    L9:
        r1 = null;
        goto L11
    L6:
        r11 = null;
    L20:
        e = move-exception;
        o.Companion.e("NativeOMTracker", "error occured when create omsdk adSession:", e);
    }

    public final void impressionOccurred() {
        AdEvents r0 = this.adEvents;
        if (r0 == null) goto L6;
        r0.impressionOccurred();
        return;
    }

    public final void start(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        if (Omid.isActive() == false) goto L10;
        AdSession r0 = this.adSession;
        if (r0 == null) goto L11;
        r0.registerAdView(r2);
        r0.start();
        AdEvents r3 = AdEvents.createAdEvents(r0);
        this.adEvents = r3;
        if (r3 == null) goto L12;
        r3.loaded();
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void stop() {
        AdSession r0 = this.adSession;
        if (r0 == null) goto L5;
        r0.finish();
    L5:
        this.adSession = null;
    }
}
