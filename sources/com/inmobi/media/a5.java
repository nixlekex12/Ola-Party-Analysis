package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.RelativeLayout;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a5 extends t {

    @NotNull
    public final WeakReference<Activity> e;

    @NotNull
    public final i f;

    @NotNull
    public final RelativeLayout g;

    @Nullable
    public final l5 h;
    public boolean i;

    @Nullable
    public pc j;

    public a5(@NotNull WeakReference<Activity> r2, @NotNull i r3, @NotNull RelativeLayout r4, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r2, "activityRef");
        Intrinsics.checkNotNullParameter(r3, "adContainer");
        Intrinsics.checkNotNullParameter(r4, "adBackgroundView");
        super(r4);
        this.e = r2;
        this.f = r3;
        this.g = r4;
        this.h = r5;
    }

    @Override // com.inmobi.media.t
    public void a() {
        i r0 = this.f;
        if ((r0 instanceof ub) == false) goto L5;
        ub r1 = (ub) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        l5 r2 = r1.j;
        if (r2 == null) goto L12;
        String r3 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.c(r3, Intrinsics.o("fireBackButtonPressedEvent ", r1));
    L12:
        String r4 = r1.H;
        if (r4 == null) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == false) goto L19;
        r1.a(r4, "broadcastEvent('backButtonPressed')");
    L19:
        if (r1.G == false) goto L26;
        return;
    L26:
        r1.a();     // Catch: Exception -> L23
        return;
    L23:
        e = move-exception;
        Intrinsics.o("Encountered unexpected error in processing close request: ", e.getMessage());
        p7.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        return;
    L15:
        r5 = false;
        goto L16
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.inmobi.media.t
    public void a(@NotNull va r6) {
        Intrinsics.checkNotNullParameter(r6, "orientation");
        super.a(r6);
        ub r0 = (ub) this.f;
        int r7 = wa.a(r6);
        l5 r1 = r0.j;
        if (r1 == null) goto L6;
        String r2 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.c(r2, "fireOrientationChange " + r0 + ' ' + r7);
    L6:
        r0.b("window.imraid.broadcastEvent('orientationChange','" + r7 + "');");
    }

    @Override // com.inmobi.media.t
    public void b() {
        Activity r0 = this.e.get();
        if ((r0 instanceof InMobiAdActivity) == true) goto L5;
        boolean r1 = false;
    L7:
        if (r1 == true) goto L39;
        ub r2 = (ub) this.f;
        r2.setFullScreenActivityContext(null);
        r2.a();     // Catch: Exception -> L18
    L20:
        InMobiAdActivity.j.a(this.f);
    L21:
        pc r3 = this.j;
        if (r3 == null) goto L35;
        Activity r4 = r3.a.get();
        if (r4 == null) goto L34;
        Window r5 = r4.getWindow();
        if (r5 == null) goto L34;
        View r6 = r5.getDecorView();
        if (r6 == null) goto L34;
        r6.setOnApplyWindowInsetsListener(null);
    L34:
        r3.a.clear();
    L35:
        this.f.b();
        return;
    L18:
        e = move-exception;
        Intrinsics.o("Encountered unexpected error in processing close request: ", e.getMessage());
        p7.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        goto L20
    L39:
        i.a r7 = this.f.getFullScreenEventsListener();     // Catch: Exception -> L13
        if (r7 == null) goto L21;
        r7.b(null);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        Intrinsics.o("Encountered unexpected error in onAdScreenDismissed handler: ", e.getMessage());
        p7.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
        goto L21
    L5:
        r1 = ((InMobiAdActivity) r0).e;
        goto L7
    }

    @Override // com.inmobi.media.t
    public void c() {
        if (this.i == false) goto L12;
        return;
    L12:
        this.i = true;     // Catch: Exception -> L11
        i.a r0 = this.f.getFullScreenEventsListener();     // Catch: Exception -> L11
        if (r0 == null) goto L14;
        r0.a(null);     // Catch: Exception -> L11
        return;
    L14:
        return;
    }

    @Override // com.inmobi.media.t
    public void d() {
    }

    @Override // com.inmobi.media.t
    public void f() {
        this.g.setBackgroundColor(0);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        r0.addRule(10);
        ye r1 = this.f.getViewableAd();
        ViewGroup r2 = null;
        if (r1 != null) goto L5;
        View r3 = null;
    L6:
        if (r3 == null) goto L15;
        ViewParent r4 = r3.getParent();
        if ((r4 instanceof ViewGroup) == false) goto L10;
        r2 = (ViewGroup) r4;
    L10:
        if (r2 == null) goto L13;
        r2.removeView(r3);
    L13:
        this.g.addView(r3, r0);
        return;
    L15:
        return;
    L5:
        r3 = r1.d();
        goto L6
    }

    @Override // com.inmobi.media.t
    public void g() {
        if (1 != this.f.getPlacementType()) goto L17;
        HashMap r0 = new HashMap();     // Catch: Exception -> L9
        ye r1 = this.f.getViewableAd();     // Catch: Exception -> L9
        if (r1 == null) goto L18;
        r1.a(r0);     // Catch: Exception -> L9
        return;
    L18:
        return;
    L9:
        e = move-exception;
        Intrinsics.o("SDK encountered unexpected error in enabling impression tracking on this ad: ", e.getMessage());
        i.a r2 = this.f.getFullScreenEventsListener();
        if (r2 == null) goto L20;
        r2.a();
        return;
    L20:
        return;
    }
}
