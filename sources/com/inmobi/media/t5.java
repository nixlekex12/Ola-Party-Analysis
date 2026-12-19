package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class t5 extends xe {

    @NotNull
    public final s9 e;

    @NotNull
    public final ye f;

    @Nullable
    public final l5 g;
    public final String h;

    @NotNull
    public final WeakReference<Context> i;

    @NotNull
    public final m8 j;

    public t5(@NotNull s9 r2, @NotNull ye r3, @Nullable l5 r4) {
        Intrinsics.checkNotNullParameter(r2, "mAdContainer");
        Intrinsics.checkNotNullParameter(r3, "mViewableAd");
        super(r2);
        this.e = r2;
        this.f = r3;
        this.g = r4;
        this.h = t5.class.getSimpleName();
        this.i = new WeakReference(r2.k());
        this.j = new m8((byte) 0, r4);
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View a(@Nullable View r5, @NotNull ViewGroup r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r6, "parent");
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        String r1 = this.h;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "inflate view");
    L6:
        View r2 = this.f.b();
        Context r3 = this.i.get();
        if (r2 == null) goto L11;
        if (r3 == null) goto L11;
        this.j.a(r3, r2, this.e);
    L11:
        return this.f.a(r5, r6, r7);
    }

    @Override // com.inmobi.media.ye
    public void a() {
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        String r1 = this.h;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "destroy");
    L6:
        Context r2 = this.i.get();
        View r3 = this.f.b();
        if (r2 == null) goto L10;
        if (r3 == null) goto L10;
        this.j.a(r2, r3, this.e);
    L10:
        super.a();
        this.i.clear();
        this.f.a();
    }

    @Override // com.inmobi.media.ye
    public void a(byte r5) {
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        String r1 = this.h;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("Received event : ", Byte.valueOf(r5)));
    L6:
        this.f.a(r5);
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull Context r7, byte r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        l5 r1 = this.g;
        if (r1 == null) goto L39;
        String r3 = this.h;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.a(r3, Intrinsics.o("onActivityStateChanged state - ", Byte.valueOf(r8)));
    L39:
        if (r8 != 0) goto L16;
        m8 r2 = this.j;     // Catch: Throwable -> L11 Exception -> L13
        r2.getClass();     // Catch: Throwable -> L11 Exception -> L13
        Intrinsics.checkNotNullParameter(r7, "context");     // Catch: Throwable -> L11 Exception -> L13
        f5 r0 = r2.d.get(r7);     // Catch: Throwable -> L11 Exception -> L13
        if (r0 == null) goto L38;
        r0.c();     // Catch: Throwable -> L11 Exception -> L13
    L38:
    L28:
        this.f.a(r7, r8);
        return;
    L16:
        if (r8 != 1) goto L22;
        m8 r4 = this.j;     // Catch: Throwable -> L11 Exception -> L13
        r4.getClass();     // Catch: Throwable -> L11 Exception -> L13
        Intrinsics.checkNotNullParameter(r7, "context");     // Catch: Throwable -> L11 Exception -> L13
        f5 r5 = r4.d.get(r7);     // Catch: Throwable -> L11 Exception -> L13
        if (r5 == null) goto L38;
        r5.b();     // Catch: Throwable -> L11 Exception -> L13
        goto L38
    L22:
        if (r8 != 2) goto L24;
        this.j.a(r7);     // Catch: Throwable -> L11 Exception -> L13
        goto L38
    L24:
        l5 r6 = this.g;     // Catch: Throwable -> L11 Exception -> L13
        if (r6 == null) goto L38;
        String r9 = this.h;     // Catch: Throwable -> L11 Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");     // Catch: Throwable -> L11 Exception -> L13
        r6.b(r9, "UnHandled sate ( " + r8 + " ) received in onActivityStateChanged()");     // Catch: Throwable -> L11 Exception -> L13
    L13:
        e = move-exception;
        l5 r10 = this.g;     // Catch: Throwable -> L11
        if (r10 == null) goto L33;
        String r11 = this.h;     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");     // Catch: Throwable -> L11
        r10.b(r11, Intrinsics.o("Exception in onActivityStateChanged with message : ", e.getMessage()));     // Catch: Throwable -> L11
    L33:
        w5.a.a(new g2(e));     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        this.f.a(r7, r8);
        throw th;
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "childView");
        this.f.a(r2);
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull View r2, @NotNull FriendlyObstructionPurpose r3) {
        Intrinsics.checkNotNullParameter(r2, "childView");
        Intrinsics.checkNotNullParameter(r3, "obstructionCode");
        this.f.a(r2, r3);
    }

    @Override // com.inmobi.media.ye
    public void a(@Nullable Map<View, ? extends FriendlyObstructionPurpose> r11) {
        l5 r0 = this.g;
        t9 r1 = null;
        if (r0 == null) goto L48;
        String r3 = this.h;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        StringBuilder r4 = new StringBuilder();
        r4.append("start tracking impression with ");
        if (r11 != null) goto L8;
        Integer r5 = null;
    L9:
        r4.append(r5);
        r4.append(" friendlyViews");
        r0.c(r3, r4.toString());
        goto L48
    L8:
        r5 = Integer.valueOf(r11.size());
    L48:
        View r2 = this.a.getVideoContainerView();     // Catch: Throwable -> L36 Exception -> L38
        if ((r2 instanceof w9) == false) goto L13;
        w9 r6 = (w9) r2;     // Catch: Throwable -> L36 Exception -> L38
    L14:
        Context r7 = this.i.get();     // Catch: Throwable -> L36 Exception -> L38
        AdConfig.ViewabilityConfig r9 = this.d.getViewability();     // Catch: Throwable -> L36 Exception -> L38
        if (r7 == null) goto L44;
        if (r6 == null) goto L44;
        if (this.e.s == true) goto L44;
        v9 r8 = r6.getVideoView();     // Catch: Throwable -> L36 Exception -> L38
        l5 r10 = this.g;     // Catch: Throwable -> L36 Exception -> L38
        if (r10 == null) goto L23;
        String r12 = this.h;     // Catch: Throwable -> L36 Exception -> L38
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");     // Catch: Throwable -> L36 Exception -> L38
        r10.c(r12, "start tracking");     // Catch: Throwable -> L36 Exception -> L38
    L23:
        this.j.a(r7, r8, this.e, r9);     // Catch: Throwable -> L36 Exception -> L38
        View r13 = this.f.b();     // Catch: Throwable -> L36 Exception -> L38
        Object r14 = r8.getTag();     // Catch: Throwable -> L36 Exception -> L38
        if ((r14 instanceof t9) == false) goto L26;
        r1 = (t9) r14;     // Catch: Throwable -> L36 Exception -> L38
    L26:
        if (r1 == null) goto L44;
        if (r13 == null) goto L44;
        if (a(r1) == false) goto L44;
        l5 r15 = this.g;     // Catch: Throwable -> L36 Exception -> L38
        if (r15 == null) goto L34;
        String r16 = this.h;     // Catch: Throwable -> L36 Exception -> L38
        Intrinsics.checkNotNullExpressionValue(r16, "TAG");     // Catch: Throwable -> L36 Exception -> L38
        r15.c(r16, "start tracking inline ad");     // Catch: Throwable -> L36 Exception -> L38
    L34:
        m8 r17 = this.j;     // Catch: Throwable -> L36 Exception -> L38
        s9 r18 = this.e;     // Catch: Throwable -> L36 Exception -> L38
        r17.a(r7, r13, r18, r18.a0, r9);     // Catch: Throwable -> L36 Exception -> L38
    L44:
        this.f.a(r11);
        return;
    L13:
        r6 = null;
    L38:
        e = move-exception;
        l5 r19 = this.g;     // Catch: Throwable -> L36
        if (r19 == null) goto L43;
        String r20 = this.h;     // Catch: Throwable -> L36
        Intrinsics.checkNotNullExpressionValue(r20, "TAG");     // Catch: Throwable -> L36
        r19.b(r20, Intrinsics.o("Exception in startTrackingForImpression with message : ", e.getMessage()));     // Catch: Throwable -> L36
    L43:
        w5.a.a(new g2(e));     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        this.f.a(r11);
        throw th;
    }

    public final boolean a(t9 r3) {
        Object r4 = r3.t.get("isFullScreen");
        if ((r4 instanceof Boolean) == false) goto L5;
        Boolean r5 = (Boolean) r4;
    L7:
        if (r5 != null) goto L9;
        boolean r6 = false;
    L11:
        if (this.e.a != 0) goto L15;
        if (r6 == true) goto L16;
        return true;
    L16:
        return false;
    L15:
        return false;
    L9:
        r6 = r5.booleanValue();
        goto L11
    L5:
        r5 = null;
        goto L7
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View b() {
        return this.f.b();
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public ye.a c() {
        return this.f.c();
    }

    @Override // com.inmobi.media.ye
    public void e() {
        l5 r0 = this.g;
        if (r0 == null) goto L28;
        String r2 = this.h;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "stop tracking for impression");
    L28:
        Context r1 = this.i.get();     // Catch: Throwable -> L16 Exception -> L18
        if (r1 != null) goto L9;
    L15:
        this.f.e();
        return;
    L9:
        if (this.e.s == true) goto L15;
        l5 r3 = this.g;     // Catch: Throwable -> L16 Exception -> L18
        if (r3 == null) goto L14;
        String r4 = this.h;     // Catch: Throwable -> L16 Exception -> L18
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");     // Catch: Throwable -> L16 Exception -> L18
        r3.c(r4, "stop tracking");     // Catch: Throwable -> L16 Exception -> L18
    L14:
        this.j.a(r1, this.e);     // Catch: Throwable -> L16 Exception -> L18
    L18:
        e = move-exception;
        l5 r5 = this.g;     // Catch: Throwable -> L16
        if (r5 == null) goto L23;
        String r6 = this.h;     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Throwable -> L16
        r5.b(r6, Intrinsics.o("Exception in stopTrackingForImpression with message : ", e.getMessage()));     // Catch: Throwable -> L16
    L23:
        w5.a.a(new g2(e));     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        this.f.e();
        throw th;
    }
}
