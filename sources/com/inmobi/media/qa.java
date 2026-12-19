package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class qa extends xe {

    @NotNull
    public static final a h = null;

    @NotNull
    public final ye e;

    @Nullable
    public k0 f;

    @Nullable
    public final l5 g;

    public static final class a {
        public a() {
        }

        @JvmStatic
        @Nullable
        public final AdSessionContext a(@Nullable ub r3, @Nullable String r4, @Nullable String r5) {
            if (r3 == null) goto L4;
            ua r0 = ta.c;
            r0.getClass();
            Intrinsics.checkNotNullParameter(r3, "webView");
            AdSessionContext r6 = AdSessionContext.createHtmlAdSessionContext(r0.e, r3, r4, r5);
            Intrinsics.checkNotNullExpressionValue(r6, "createHtmlAdSessionConte…omReferenceData\n        )");
            return r6;
        L4:
            return null;
        }

        @Nullable
        public final k0 a(@NotNull String r3, @Nullable ub r4, boolean r5, @Nullable String r6, byte r7, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r3, "creativeType");
            AdSessionContext r9 = a(r4, r6, r8);
            if (r7 != 1) goto L6;
            ImpressionType r10 = ImpressionType.DEFINED_BY_JAVASCRIPT;
        L24:
            int r11 = r3.hashCode();
            if (r11 != (-284840886)) goto L27;
            r3.equals("unknown");
        L46:
            a r12 = qa.h;
            Intrinsics.checkNotNullExpressionValue("qa", "TAG");
            return null;
        L27:
            if (r11 == 93166550) goto L42;
            if (r11 == 112202875) goto L38;
            if (r11 != 1425678798) goto L46;
            if (r3.equals("nonvideo") == false) goto L46;
            return new na("html_display_ad", r10, r9, false);
        L38:
            if (r3.equals("video") == false) goto L46;
            return new na("html_video_ad", r10, r9, r5);
        L42:
            if (r3.equals("audio") == false) goto L46;
            return new na("html_audio_ad", r10, r9, r5);
        L6:
            if (r7 != 2) goto L9;
            r10 = ImpressionType.UNSPECIFIED;
            goto L24
        L9:
            if (r7 != 3) goto L12;
            r10 = ImpressionType.LOADED;
            goto L24
        L12:
            if (r7 != 4) goto L15;
            r10 = ImpressionType.BEGIN_TO_RENDER;
            goto L24
        L15:
            if (r7 != 5) goto L18;
            r10 = ImpressionType.ONE_PIXEL;
            goto L24
        L18:
            if (r7 != 6) goto L21;
            r10 = ImpressionType.VIEWABLE;
            goto L24
        L21:
            if (r7 != 7) goto L23;
            r10 = ImpressionType.AUDIBLE;
            goto L24
        L23:
            r10 = ImpressionType.OTHER;
            goto L24
        }
    }

    static {
        h = new a();
    }

    public qa(@NotNull i r2, @NotNull ye r3, @Nullable k0 r4, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r2, "adContainer");
        Intrinsics.checkNotNullParameter(r3, "mViewableAd");
        super(r2);
        this.e = r3;
        this.f = r4;
        this.g = r5;
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View a(@Nullable View r2, @NotNull ViewGroup r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        return this.e.a(r2, r3, r4);
    }

    @Override // com.inmobi.media.ye
    public void a() {
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("qa", "TAG");
        r0.a("qa", "destroy");
    L6:
        super.a();
        this.f = null;     // Catch: Throwable -> L9 Exception -> L11
    L8:
        this.e.a();
        return;
    L11:
        e = move-exception;
        l5 r3 = this.g;     // Catch: Throwable -> L9
        if (r3 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue("qa", "TAG");     // Catch: Throwable -> L9
        r3.a("qa", "Exception in destroy with message", e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.e.a();
        throw th;
    }

    @Override // com.inmobi.media.ye
    public void a(byte r2) {
        this.e.a(r2);
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull Context r2, byte r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.e.a(r2, r3);
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "childView");
        k0 r0 = this.f;
        if (r0 == null) goto L7;
        r0.a(r2);
        return;
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull View r2, @NotNull FriendlyObstructionPurpose r3) {
        Intrinsics.checkNotNullParameter(r2, "childView");
        Intrinsics.checkNotNullParameter(r3, "obstructionCode");
        k0 r0 = this.f;
        if (r0 == null) goto L7;
        r0.a(r2, r3);
        return;
    }

    @Override // com.inmobi.media.ye
    public void a(@Nullable Map<View, ? extends FriendlyObstructionPurpose> r7) {
        l5 r0 = this.g;
        if (r0 == null) goto L41;
        Intrinsics.checkNotNullExpressionValue("qa", "TAG");
        r0.c("qa", "startTrackingForImpression");
    L41:
    L30:
        th = move-exception;
        this.e.a(r7);
        throw th;
    L32:
        e = move-exception;
        l5 r3 = this.g;     // Catch: Throwable -> L30
        if (r3 == null) goto L37;
        Intrinsics.checkNotNullExpressionValue("qa", "TAG");     // Catch: Throwable -> L30
        r3.b("qa", Intrinsics.o("Exception in startTrackingForImpression with message : ", e.getMessage()));     // Catch: Throwable -> L30
    L37:
        this.e.a(r7);
        return;
    L7:
        if (this.d.getViewability().getOmidConfig().isOmidEnabled() == false) goto L37;
        ta.c.getClass();     // Catch: Throwable -> L30 Exception -> L32
        if (Omid.isActive() == false) goto L37;
        i r1 = this.a;     // Catch: Throwable -> L30 Exception -> L32
        if ((r1 instanceof i8) == false) goto L15;
        i8 r2 = (i8) r1;     // Catch: Throwable -> L30 Exception -> L32
        View r4 = r2.G;     // Catch: Throwable -> L30 Exception -> L32
        if (r4 != null) goto L19;
        r4 = r2.H;     // Catch: Throwable -> L30 Exception -> L32
    L19:
        if (r4 == null) goto L37;
        l5 r5 = this.g;     // Catch: Throwable -> L30 Exception -> L32
        if (r5 == null) goto L25;
        Intrinsics.checkNotNullExpressionValue("qa", "TAG");     // Catch: Throwable -> L30 Exception -> L32
        r5.c("qa", "creating OMSDK session");     // Catch: Throwable -> L30 Exception -> L32
    L25:
        k0 r6 = this.f;     // Catch: Throwable -> L30 Exception -> L32
        if (r6 == null) goto L37;
        r6.a(r4, r7, null);     // Catch: Throwable -> L30 Exception -> L32
    L15:
        View r8 = this.e.b();     // Catch: Throwable -> L30 Exception -> L32
        if ((r8 instanceof WebView) == false) goto L18;
        r4 = (WebView) r8;     // Catch: Throwable -> L30 Exception -> L32
        goto L19
    L18:
        r4 = null;
        goto L19
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View b() {
        return this.e.b();
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View d() {
        l5 r0 = this.g;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("qa", "TAG");
        r0.a("qa", "inflateView called");
    L7:
        return this.e.d();
    }

    @Override // com.inmobi.media.ye
    public void e() {
        l5 r2 = this.g;     // Catch: Throwable -> L12 Exception -> L14
        if (r2 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("qa", "TAG");     // Catch: Throwable -> L12 Exception -> L14
        r2.c("qa", "stopTrackingForImpression");     // Catch: Throwable -> L12 Exception -> L14
    L7:
        k0 r3 = this.f;     // Catch: Throwable -> L12 Exception -> L14
        if (r3 == null) goto L19;
        r3.a();     // Catch: Throwable -> L12 Exception -> L14
    L19:
        this.e.e();
        return;
    L14:
        e = move-exception;
        l5 r4 = this.g;     // Catch: Throwable -> L12
        if (r4 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue("qa", "TAG");     // Catch: Throwable -> L12
        r4.b("qa", Intrinsics.o("Exception in stopTrackingForImpression with message : ", e.getMessage()));     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        this.e.e();
        throw th;
    }
}
