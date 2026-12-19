package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class r5 extends ye {

    @NotNull
    public final ye e;

    @NotNull
    public final y4 f;

    @Nullable
    public final l5 g;
    public final String h;

    public r5(@NotNull i r2, @NotNull ye r3, @NotNull y4 r4, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "mViewableAd");
        Intrinsics.checkNotNullParameter(r4, "htmlAdTracker");
        super(r2);
        this.e = r3;
        this.f = r4;
        this.g = r5;
        this.h = r5.class.getSimpleName();
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View a(@Nullable View r3, @NotNull ViewGroup r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r0 = this.e.b();
        if (r0 == null) goto L7;
        this.f.a(r0);
        this.f.b(r0);
    L7:
        return this.e.a(r3, r4, r5);
    }

    @Override // com.inmobi.media.ye
    public void a() {
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        String r1 = this.h;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "destroy");
    L6:
        View r2 = this.e.b();
        if (r2 == null) goto L9;
        this.f.a(r2);
        this.f.b(r2);
    L9:
        super.a();
        this.e.a();
    }

    @Override // com.inmobi.media.ye
    public void a(byte r1) {
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull Context r6, byte r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        l5 r0 = this.g;
        if (r0 == null) goto L29;
        String r2 = this.h;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("onActivityStateChanged - state - ", Byte.valueOf(r7)));
    L29:
        if (r7 != 0) goto L13;
        this.f.b();     // Catch: Throwable -> L8 Exception -> L10
    L30:
    L19:
        this.e.a(r6, r7);
        return;
    L13:
        if (r7 != 1) goto L16;
        this.f.c();     // Catch: Throwable -> L8 Exception -> L10
        goto L30
    L16:
        if (r7 != 2) goto L18;
        this.f.a();     // Catch: Throwable -> L8 Exception -> L10
        goto L30
    L18:
        Intrinsics.checkNotNullExpressionValue(this.h, "TAG");     // Catch: Throwable -> L8 Exception -> L10
    L8:
        th = move-exception;
        this.e.a(r6, r7);
        throw th;
    L10:
        e = move-exception;
        l5 r3 = this.g;     // Catch: Throwable -> L8
        if (r3 == null) goto L24;
        String r4 = this.h;     // Catch: Throwable -> L8
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");     // Catch: Throwable -> L8
        r3.b(r4, Intrinsics.o("Exception in onActivityStateChanged with message : ", e.getMessage()));     // Catch: Throwable -> L8
    L24:
        w5.a.a(new g2(e));     // Catch: Throwable -> L8
        goto L19
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "childView");
        this.e.a(r2);
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull View r2, @NotNull FriendlyObstructionPurpose r3) {
        Intrinsics.checkNotNullParameter(r2, "childView");
        Intrinsics.checkNotNullParameter(r3, "obstructionCode");
        this.e.a(r2, r3);
    }

    @Override // com.inmobi.media.ye
    public void a(@Nullable Map<View, ? extends FriendlyObstructionPurpose> r12) {
        l5 r0 = this.g;
        if (r0 == null) goto L10;
        String r2 = this.h;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        StringBuilder r3 = new StringBuilder();
        r3.append("startTrackingForImpression with ");
        if (r12 != null) goto L8;
        Integer r4 = null;
    L9:
        r3.append(r4);
        r3.append(" friendly views");
        r0.c(r2, r3.toString());
        goto L10
    L8:
        r4 = Integer.valueOf(r12.size());
    L10:
        View r1 = this.e.b();
        if (r1 == null) goto L53;
        l5 r5 = this.g;
        if (r5 == null) goto L16;
        String r6 = this.h;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r5.c(r6, "start tracking");
    L16:
        AdConfig.ViewabilityConfig r7 = this.d.getViewability();
        ub r8 = (ub) this.a;
        r8.setFriendlyViews(r12);
        y4 r9 = this.f;
        r9.getClass();
        Intrinsics.checkNotNullParameter(r1, "view");
        Intrinsics.checkNotNullParameter(r1, "token");
        Intrinsics.checkNotNullParameter(r7, "viewabilityConfig");
        l5 r10 = r9.f;
        if (r10 == null) goto L21;
        r10.a("HtmlAdTracker", "startTrackingForImpression");
    L21:
        if (r9.a != 0) goto L28;
        l5 r11 = r9.f;
        if (r11 == null) goto L44;
        String r13 = "impression type is loaded. return";
    L26:
        r11.b("HtmlAdTracker", r13);
    L44:
        y4 r14 = this.f;
        df r15 = r8.getVISIBILITY_CHANGE_LISTENER();
        r14.getClass();
        Intrinsics.checkNotNullParameter(r1, "view");
        Intrinsics.checkNotNullParameter(r1, "token");
        Intrinsics.checkNotNullParameter(r15, "listener");
        Intrinsics.checkNotNullParameter(r7, "config");
        l5 r16 = r14.f;
        if (r16 == null) goto L48;
        r16.a("HtmlAdTracker", "startTrackingForVisibility");
    L48:
        ef r17 = r14.h;
        if (r17 != null) goto L51;
        r17 = new b5(y4.k, r7, (byte) 1, r14.f);
        r17.j = new z4(r14);
        r14.h = r17;
    L51:
        r14.i.put(r1, r15);
        r17.a(r1, r1, r14.e);
        this.e.a(r12);
        return;
    L28:
        if (Intrinsics.c(r9.b, "video") == false) goto L30;
    L40:
        r11 = r9.f;
        if (r11 == null) goto L44;
        r13 = "creative type is video and audio. return";
        goto L26
    L30:
        if (Intrinsics.c(r9.b, "audio") == true) goto L40;
        byte r18 = r9.a;
        f5 r19 = r9.g;
        if (r19 != null) goto L35;
        f5 r20 = new f5(r7, new b5(y4.k, r7, r18, r9.f), r9.j);
        r9.g = r20;
        r19 = r20;
    L35:
        l5 r21 = r9.f;
        if (r21 == null) goto L39;
        r21.a("HtmlAdTracker", "impression tracker add view");
    L39:
        r19.a(r1, r1, r9.d, r9.c);
        goto L44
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
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        String r1 = this.h;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "stopTrackingForImpression");
    L6:
        View r2 = this.e.b();
        if (r2 == null) goto L10;
        this.f.a(r2);
        this.e.e();
        return;
    }
}
