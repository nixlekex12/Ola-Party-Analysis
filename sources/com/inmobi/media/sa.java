package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class sa extends xe {

    @NotNull
    public final ye e;

    @Nullable
    public k0 f;

    @NotNull
    public final VastProperties g;

    @Nullable
    public final l5 h;
    public final String i;
    public final float j;

    @NotNull
    public final WeakReference<Context> k;

    @Nullable
    public WeakReference<View> l;

    public sa(@NotNull Context r2, @NotNull ye r3, @NotNull s9 r4, @Nullable k0 r5, @NotNull VastProperties r6, @Nullable l5 r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mViewableAd");
        Intrinsics.checkNotNullParameter(r4, "adContainer");
        Intrinsics.checkNotNullParameter(r6, "mVastProperties");
        super(r4);
        this.e = r3;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = sa.class.getSimpleName();
        this.j = 1.0f;
        this.k = new WeakReference(r2);
    }

    public final float a(t9 r5) {
        if (r5 != null) goto L5;
        return 0.0f;
    L5:
        Object r1 = r5.t.get("currentMediaVolume");
        Integer r3 = null;
        if ((r1 instanceof Integer) == false) goto L8;
        Integer r2 = (Integer) r1;
    L9:
        Object r6 = r5.t.get("lastMediaVolume");
        if ((r6 instanceof Integer) == false) goto L12;
        r3 = (Integer) r6;
    L12:
        if (r2 == null) goto L21;
        if (r3 != null) goto L16;
        return 0.0f;
    L16:
        if (r2.intValue() > 0) goto L18;
        return 0.0f;
    L18:
        if (r3.intValue() == 0) goto L20;
        return 0.0f;
    L20:
        return this.j;
    L21:
        return 0.0f;
    L8:
        r2 = null;
        goto L9
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View a(@Nullable View r2, @NotNull ViewGroup r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        return this.e.a(r2, r3, r4);
    }

    @Override // com.inmobi.media.ye
    public void a() {
        super.a();
        l5 r0 = this.h;
        if (r0 == null) goto L24;
        String r2 = this.i;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "destroy");
    L24:
        this.k.clear();     // Catch: Throwable -> L12 Exception -> L14
        WeakReference<View> r1 = this.l;     // Catch: Throwable -> L12 Exception -> L14
        if (r1 == null) goto L10;
        r1.clear();     // Catch: Throwable -> L12 Exception -> L14
    L10:
        this.f = null;     // Catch: Throwable -> L12 Exception -> L14
    L20:
        this.e.a();
        return;
    L12:
        th = move-exception;
        this.e.a();
        throw th;
    L14:
        e = move-exception;
        l5 r3 = this.h;     // Catch: Throwable -> L12
        if (r3 == null) goto L19;
        String r4 = this.i;     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");     // Catch: Throwable -> L12
        r3.b(r4, Intrinsics.o("Exception in destroy with message : ", e.getMessage()));     // Catch: Throwable -> L12
    L19:
        w5.a.a(new g2(e));     // Catch: Throwable -> L12
        goto L20
    }

    @Override // com.inmobi.media.ye
    @SuppressLint({"SwitchIntDef"})
    public void a(byte r7) {
        l5 r1 = this.h;     // Catch: Throwable -> L39 Exception -> L41
        if (r1 == null) goto L7;
        String r2 = this.i;     // Catch: Throwable -> L39 Exception -> L41
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Throwable -> L39 Exception -> L41
        r1.c(r2, Intrinsics.o("onAdView - event - ", Byte.valueOf(r7)));     // Catch: Throwable -> L39 Exception -> L41
    L7:
        int r3 = 0;
        float r4 = this.j;     // Catch: Throwable -> L39 Exception -> L41
        if (r7 != 13) goto L11;
        r4 = 0.0f;
    L34:
        k0 r5 = this.f;     // Catch: Throwable -> L39 Exception -> L41
        if (r5 == null) goto L47;
        r5.a(r7, r3, r4, this.g);     // Catch: Throwable -> L39 Exception -> L41
    L47:
        this.e.a(r7);
        return;
    L11:
        if (r7 == 14) goto L34;
        if (r7 != 6) goto L27;
        i r6 = this.a;     // Catch: Throwable -> L39 Exception -> L41
        if ((r6 instanceof s9) == false) goto L34;
        View r8 = r6.getVideoContainerView();     // Catch: Throwable -> L39 Exception -> L41
        t9 r9 = null;
        if ((r8 instanceof w9) == false) goto L20;
        w9 r10 = (w9) r8;     // Catch: Throwable -> L39 Exception -> L41
    L21:
        if (r10 == null) goto L34;
        r3 = r10.getVideoView().getDuration();     // Catch: Throwable -> L39 Exception -> L41
        Object r11 = r10.getVideoView().getTag();     // Catch: Throwable -> L39 Exception -> L41
        if ((r11 instanceof t9) == false) goto L25;
        r9 = (t9) r11;     // Catch: Throwable -> L39 Exception -> L41
    L25:
        r4 = a(r9);     // Catch: Throwable -> L39 Exception -> L41
        goto L34
    L20:
        r10 = null;
        goto L21
    L27:
        if (r7 != 5) goto L34;
        i r12 = this.a;     // Catch: Throwable -> L39 Exception -> L41
        if ((r12 instanceof s9) == false) goto L34;
        if (((s9) r12).n() == false) goto L34;
        this.e.a(r7);
        return;
    L41:
        e = move-exception;
        l5 r13 = this.h;     // Catch: Throwable -> L39
        if (r13 == null) goto L46;
        String r14 = this.i;     // Catch: Throwable -> L39
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");     // Catch: Throwable -> L39
        r13.b(r14, Intrinsics.o("Exception in onAdEvent with message : ", e.getMessage()));     // Catch: Throwable -> L39
    L46:
        w5.a.a(new g2(e));     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        this.e.a(r7);
        throw th;
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull Context r5, byte r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        l5 r0 = this.h;
        if (r0 == null) goto L6;
        String r1 = this.i;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("onActivityStateChanged - state - ", Byte.valueOf(r6)));
    L6:
        this.e.a(r5, r6);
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
    public void a(@Nullable Map<View, ? extends FriendlyObstructionPurpose> r8) {
        l5 r1 = this.h;     // Catch: Throwable -> L43 Exception -> L45
        if (r1 == null) goto L8;
        String r2 = this.i;     // Catch: Throwable -> L43 Exception -> L45
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Throwable -> L43 Exception -> L45
        r1.a(r2, "startTrackingForImpression");     // Catch: Throwable -> L43 Exception -> L45
    L8:
        if (this.d.getViewability().getOmidConfig().isOmidEnabled() == false) goto L42;
        ta.c.getClass();     // Catch: Throwable -> L43 Exception -> L45
        if (Omid.isActive() == false) goto L42;
        l5 r3 = this.h;     // Catch: Throwable -> L43 Exception -> L45
        if (r3 == null) goto L15;
        String r4 = this.i;     // Catch: Throwable -> L43 Exception -> L45
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");     // Catch: Throwable -> L43 Exception -> L45
        r3.c(r4, "OMID enabled and OM SDK initialised");     // Catch: Throwable -> L43 Exception -> L45
    L15:
        i r5 = this.a;     // Catch: Throwable -> L43 Exception -> L45
        if ((r5 instanceof s9) == false) goto L42;
        View r6 = r5.getVideoContainerView();     // Catch: Throwable -> L43 Exception -> L45
        Map<View, FriendlyObstructionPurpose> r7 = null;
        if ((r6 instanceof w9) == false) goto L20;
        w9 r9 = (w9) r6;     // Catch: Throwable -> L43 Exception -> L45
    L22:
        if ((r9 instanceof View) == false) goto L42;
        u9 r10 = r9.getVideoView().getMediaController();     // Catch: Throwable -> L43 Exception -> L45
        this.l = new WeakReference(r9);     // Catch: Throwable -> L43 Exception -> L45
        l5 r11 = this.h;     // Catch: Throwable -> L43 Exception -> L45
        if (r11 == null) goto L27;
        String r12 = this.i;     // Catch: Throwable -> L43 Exception -> L45
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");     // Catch: Throwable -> L43 Exception -> L45
        r11.c(r12, "creating new OM SDK ad session");     // Catch: Throwable -> L43 Exception -> L45
    L27:
        k0 r13 = this.f;     // Catch: Throwable -> L43 Exception -> L45
        if (r13 == null) goto L34;
        if (r10 == null) goto L33;
        r7 = r10.getFriendlyViews();     // Catch: Throwable -> L43 Exception -> L45
    L33:
        r13.a(r9, r7, this.e.b());     // Catch: Throwable -> L43 Exception -> L45
    L34:
        l5 r14 = this.h;     // Catch: Throwable -> L43 Exception -> L45
        if (r14 == null) goto L42;
        String r15 = this.i;     // Catch: Throwable -> L43 Exception -> L45
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");     // Catch: Throwable -> L43 Exception -> L45
        k0 r16 = this.f;     // Catch: Throwable -> L43 Exception -> L45
        if (r16 == null) goto L40;
        int r17 = r16.hashCode();     // Catch: Throwable -> L43 Exception -> L45
    L41:
        r14.c(r15, Intrinsics.o("Registered ad view with OMID Video AdSession ", Integer.valueOf(r17)));     // Catch: Throwable -> L43 Exception -> L45
    L40:
        r17 = 0;
        goto L41
    L20:
        r9 = null;
    L42:
        this.e.a(r8);
        return;
    L45:
        e = move-exception;
        l5 r18 = this.h;     // Catch: Throwable -> L43
        if (r18 == null) goto L50;
        String r19 = this.i;     // Catch: Throwable -> L43
        Intrinsics.checkNotNullExpressionValue(r19, "TAG");     // Catch: Throwable -> L43
        r18.b(r19, Intrinsics.o("Exception in startTrackingForImpression with message : ", e.getMessage()));     // Catch: Throwable -> L43
    L50:
        w5.a.a(new g2(e));     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        this.e.a(r8);
        throw th;
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View b() {
        return this.e.b();
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public ye.a c() {
        return this.e.c();
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View d() {
        return this.e.d();
    }

    @Override // com.inmobi.media.ye
    public void e() {
        i r1 = this.a;     // Catch: Throwable -> L20 Exception -> L22
        if ((r1 instanceof s9) == true) goto L6;
    L19:
        this.e.e();
        return;
    L6:
        if (((s9) r1).n() == true) goto L19;
        k0 r2 = this.f;     // Catch: Throwable -> L20 Exception -> L22
        if (r2 == null) goto L11;
        r2.a();     // Catch: Throwable -> L20 Exception -> L22
    L11:
        l5 r3 = this.h;     // Catch: Throwable -> L20 Exception -> L22
        if (r3 == null) goto L19;
        String r4 = this.i;     // Catch: Throwable -> L20 Exception -> L22
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");     // Catch: Throwable -> L20 Exception -> L22
        k0 r5 = this.f;     // Catch: Throwable -> L20 Exception -> L22
        if (r5 == null) goto L17;
        int r6 = r5.hashCode();     // Catch: Throwable -> L20 Exception -> L22
    L18:
        r3.c(r4, Intrinsics.o("Unregistered VideoView to OMID AdSession : ", Integer.valueOf(r6)));     // Catch: Throwable -> L20 Exception -> L22
    L17:
        r6 = 0;
    L22:
        e = move-exception;
        l5 r7 = this.h;     // Catch: Throwable -> L20
        if (r7 == null) goto L27;
        String r8 = this.i;     // Catch: Throwable -> L20
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");     // Catch: Throwable -> L20
        r7.b(r8, Intrinsics.o("Exception in stopTrackingForImpression with message : ", e.getMessage()));     // Catch: Throwable -> L20
    L27:
        w5.a.a(new g2(e));     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        this.e.e();
        throw th;
    }
}
