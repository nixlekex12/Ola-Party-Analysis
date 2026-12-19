package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class s5 extends xe {

    @NotNull
    public final i8 e;

    @NotNull
    public final ye f;

    @Nullable
    public final l5 g;
    public final String h;

    @NotNull
    public final WeakReference<Context> i;

    @NotNull
    public final m8 j;

    public s5(@NotNull Context r2, @NotNull i8 r3, @NotNull ye r4, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mAdContainer");
        Intrinsics.checkNotNullParameter(r4, "mViewableAd");
        super(r3);
        this.e = r3;
        this.f = r4;
        this.g = r5;
        this.h = s5.class.getSimpleName();
        this.i = new WeakReference(r2);
        this.j = new m8((byte) 1, r5);
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View a(@Nullable View r5, @NotNull ViewGroup r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r6, "parent");
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        String r1 = this.h;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("inflate view - deferred - ", Boolean.valueOf(r7)));
    L6:
        View r2 = this.f.b();
        Context r3 = this.e.w.get();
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
        Context r2 = this.e.w.get();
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
        r0.c(r1, Intrinsics.o("onAdEvent - ", Byte.valueOf(r5)));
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
        r1.c(r3, Intrinsics.o("onActivityStateChanged - ", Byte.valueOf(r8)));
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
    public void a(@Nullable Map<View, ? extends FriendlyObstructionPurpose> r9) {
        l5 r0 = this.g;
        if (r0 == null) goto L33;
        String r2 = this.h;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        StringBuilder r3 = new StringBuilder();
        r3.append("start tracking impression with ");
        if (r9 != null) goto L8;
        Integer r4 = null;
    L9:
        r3.append(r4);
        r3.append(" friendlyViews");
        r0.c(r2, r3.toString());
        goto L33
    L8:
        r4 = Integer.valueOf(r9.size());
    L33:
        Context r5 = this.i.get();     // Catch: Throwable -> L21 Exception -> L23
        View r6 = this.f.b();     // Catch: Throwable -> L21 Exception -> L23
        if (r5 == null) goto L20;
        if (r6 == null) goto L20;
        if (this.e.s == true) goto L20;
        l5 r1 = this.g;     // Catch: Throwable -> L21 Exception -> L23
        if (r1 == null) goto L19;
        String r7 = this.h;     // Catch: Throwable -> L21 Exception -> L23
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");     // Catch: Throwable -> L21 Exception -> L23
        r1.c(r7, "start tracking");     // Catch: Throwable -> L21 Exception -> L23
    L19:
        this.j.a(r5, r6, this.e, this.d.getViewability());     // Catch: Throwable -> L21 Exception -> L23
        m8 r8 = this.j;     // Catch: Throwable -> L21 Exception -> L23
        i8 r10 = this.e;     // Catch: Throwable -> L21 Exception -> L23
        r8.a(r5, r6, r10, r10.j(), this.d.getViewability());     // Catch: Throwable -> L21 Exception -> L23
    L20:
        this.f.a(r9);
        return;
    L23:
        e = move-exception;
        l5 r11 = this.g;     // Catch: Throwable -> L21
        if (r11 == null) goto L28;
        String r12 = this.h;     // Catch: Throwable -> L21
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");     // Catch: Throwable -> L21
        r11.b(r12, Intrinsics.o("Exception in startTrackingForImpression with message : ", e.getMessage()));     // Catch: Throwable -> L21
    L28:
        w5.a.a(new g2(e));     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        this.f.a(r9);
        throw th;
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
        r0.c(r2, "stopTrackingForImpression");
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
