package com.inmobi.media;

import android.content.Context;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.Partner;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import com.inmobi.commons.core.configs.AdConfig;
import com.tradplus.ads.inmobix.BuildConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ua extends ta {

    @NotNull
    public final String d;
    public Partner e;

    public ua() {
        this.d = "a";
        this.e = Partner.createPartner("Inmobi", a());
    }

    @NotNull
    public AdSessionContext a(@NotNull List<VerificationScriptResource> r4, @Nullable String r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "verificationScriptResources");
        Context r0 = vc.d();
        if (r0 == null) goto L7;
        String r1 = new gb(r0, "omid_js_store").a("omid_js_string");
        if (r1 == null) goto L7;
    L8:
        if (r1 != null) goto L10;
        r1 = this.a;
    L10:
        AdSessionContext r7 = AdSessionContext.createNativeAdSessionContext(this.e, r1, r4, r5, r6);
        Intrinsics.checkNotNullExpressionValue(r7, "createNativeAdSessionCon…omReferenceData\n        )");
        return r7;
    L7:
        r1 = null;
        goto L8
    }

    public final String a() {
        return Intrinsics.o(this.d, kotlin.text.h.J(BuildConfig.NETWORK_VERSION, ".", "", false, 4, null));
    }

    public final void a(AdConfig r9) {
        if (r9 != null) goto L15;
    L6:
        AdConfig.OmidConfig r10 = null;
    L8:
        if (r10 != null) goto L10;
        r10 = new AdConfig.OmidConfig();     // Catch: Exception -> L12
    L10:
        this.e = Partner.createPartner(r10.getPartnerKey(), Intrinsics.o(this.d, kotlin.text.h.J(BuildConfig.NETWORK_VERSION, ".", "", false, 4, null)));     // Catch: Exception -> L12
        pa.a.a(r10);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        w5.a.a(new g2(e));
        return;
    L15:
        AdConfig.ViewabilityConfig r11 = r9.getViewability();     // Catch: Exception -> L12
        if (r11 == null) goto L6;
        r10 = r11.getOmidConfig();     // Catch: Exception -> L12
        goto L8
    }
}
