package com.inmobi.media;

import android.app.Activity;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.RelativeLayout;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class r6 extends t {

    @NotNull
    public final WeakReference<Activity> e;

    @NotNull
    public final i f;

    @NotNull
    public final RelativeLayout g;
    public boolean h;
    public boolean i;

    @Nullable
    public v9 j;

    public r6(@NotNull WeakReference<Activity> r2, @NotNull i r3, @NotNull RelativeLayout r4) {
        Intrinsics.checkNotNullParameter(r2, "activityRef");
        Intrinsics.checkNotNullParameter(r3, "adContainer");
        Intrinsics.checkNotNullParameter(r4, "adBackgroundView");
        super(r4);
        this.e = r2;
        this.f = r3;
        this.g = r4;
    }

    public static final void a(r6 r2, t9 r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.f.getPlacementType() != 1) goto L11;
        Object r4 = r3.t.get("didCompleteQ4");
        if (r4 == null) goto L10;
        if (((Boolean) r4).booleanValue() == false) goto L11;
        return;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    L11:
        v9 r5 = r2.j;
        if (r5 == null) goto L17;
        r5.start();
        return;
    }

    @Override // com.inmobi.media.t
    public void a() {
        if (this.f.c() == false) goto L5;
        return;
    L5:
        i r0 = this.f;
        boolean r2 = false;
        u8 r3 = null;
        t9 r4 = null;
        if ((r0 instanceof s9) == false) goto L46;
        u8 r1 = ((s9) r0).b;
        if ((r1 instanceof u8) == true) goto L11;
        r1 = null;
    L11:
        if (r1 != null) goto L14;
    L16:
        if (r2 == false) goto L18;
        return;
    L18:
        Activity r5 = this.e.get();
        if ((r5 instanceof InMobiAdActivity) == false) goto L22;
        ((InMobiAdActivity) r5).e = true;
    L22:
        v9 r6 = this.j;
        if (r6 != null) goto L29;
        Activity r7 = this.e.get();
        if (r7 == null) goto L64;
        r7.finish();
        return;
    L64:
        return;
    L29:
        Object r8 = r6.getTag();
        if ((r8 instanceof t9) == false) goto L32;
        r4 = (t9) r8;
    L32:
        if (r4 != null) goto L34;
        return;
    L34:
        if (1 != r0.getPlacementType()) goto L63;
        r6.j();
    L63:
        Object r9 = r4.t.get("isFullScreen");     // Catch: Exception -> L43
        if (r9 == null) goto L42;
        if (((Boolean) r9).booleanValue() == false) goto L66;
        r4.t.put("seekPosition", Integer.valueOf(r6.getCurrentPosition()));     // Catch: Exception -> L43
        ((s9) r0).b(r4);     // Catch: Exception -> L43
        return;
    L66:
        return;
    L42:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");     // Catch: Exception -> L43
    L43:
        e = move-exception;
        Intrinsics.o("Encountered unexpected error in onVideoClosed handler: ", e.getMessage());
        p7.a((byte) 2, "InMobi", "SDK encountered unexpected error in closing video");
        w5.a.a(new g2(e));
        return;
    L14:
        if (r1.c != true) goto L16;
        r2 = true;
        goto L16
    L46:
        if ((r0 instanceof i8) == false) goto L58;
        u8 r10 = ((i8) r0).b;
        if ((r10 instanceof u8) == false) goto L50;
        r3 = r10;
    L50:
        if (r3 != null) goto L53;
    L55:
        if (r2 == false) goto L57;
        return;
    L57:
        r0.a();
        return;
    L53:
        if (r3.c != true) goto L55;
        r2 = true;
        goto L55
    L58:
        Activity r11 = this.e.get();
        if (r11 == null) goto L70;
        r11.finish();
        return;
    }

    public final void a(o8 r4) {
        i.a r0 = this.f.getFullScreenEventsListener();     // Catch: Exception -> L7
        if (r0 == null) goto L12;
        r0.b(r4);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        Intrinsics.o("Encountered unexpected error in onAdScreenDismissed handler: ", e.getMessage());
        p7.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
        w5.a.a(new g2(e));
    }

    @Override // com.inmobi.media.t
    public void b() {
        Activity r0 = this.e.get();
        if ((r0 instanceof InMobiAdActivity) == true) goto L5;
        boolean r1 = false;
    L6:
        t9 r2 = null;
        w9 r3 = null;
        r2 = null;
        if (r1 == false) goto L22;
        i r4 = this.f;
        if ((r4 instanceof s9) == false) goto L20;
        View r5 = r4.getVideoContainerView();
        if ((r5 instanceof w9) == false) goto L13;
        r3 = (w9) r5;
    L13:
        if (r3 == null) goto L42;
        Object r6 = r3.getVideoView().getTag();
        if (r6 == null) goto L18;
        a((t9) r6);
        goto L42
    L18:
        throw new NullPointerException("null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
    L42:
        this.f.b();
        return;
    L20:
        if ((r4 instanceof i8) == false) goto L42;
        a(null);
        goto L42
    L22:
        i r7 = this.f;
        if ((r7 instanceof s9) == false) goto L39;
        v9 r8 = this.j;
        if (r8 != null) goto L27;
        Object r9 = null;
    L29:
        if ((r9 instanceof t9) == false) goto L31;
        r2 = (t9) r9;
    L31:
        if (r2 != null) goto L33;
    L41:
        InMobiAdActivity.j.a(this.f);
        goto L42
    L33:
        if (1 != r7.getPlacementType()) goto L40;
        v9 r10 = this.j;
        if (r10 == null) goto L40;
        r10.j();
    L40:
        a(r2);
        goto L41
    L27:
        r9 = r8.getTag();
        goto L29
    L39:
        if ((r7 instanceof i8) == false) goto L41;
    L5:
        r1 = ((InMobiAdActivity) r0).e;
        goto L6
    }

    @Override // com.inmobi.media.t
    public void c() {
        i r0 = this.f;
        final t9 r3 = null;
        if ((r0 instanceof s9) == false) goto L25;
        v9 r1 = this.j;
        if (r1 != null) goto L7;
        Object r2 = null;
    L9:
        if ((r2 instanceof t9) == false) goto L11;
        r3 = (t9) r2;
    L11:
        if (r3 != null) goto L13;
    L38:
    L22:
        e = move-exception;
        w5 r4 = w5.a;
        g2 r5 = new g2(e);
    L35:
        r4.a(r5);
    L36:
        this.h = false;
        return;
    L16:
        if (this.i == true) goto L36;
        this.i = true;     // Catch: Exception -> L22
        i.a r6 = this.f.getFullScreenEventsListener();     // Catch: Exception -> L22
        if (r6 == null) goto L36;
        r6.a(r3);     // Catch: Exception -> L22
        goto L36
    L13:
        if (this.h == false) goto L38;
        new Handler(Looper.getMainLooper()).postDelayed(new vj(this, r3), 50);
        goto L38
    L7:
        r2 = r1.getTag();
        goto L9
    L25:
        if ((r0 instanceof i8) == false) goto L36;
    L33:
        e = move-exception;
        r4 = w5.a;
        r5 = new g2(e);
        goto L35
    L27:
        if (this.i == true) goto L36;
        this.i = true;     // Catch: Exception -> L33
        i.a r7 = r0.getFullScreenEventsListener();     // Catch: Exception -> L33
        if (r7 == null) goto L36;
        r7.a(null);     // Catch: Exception -> L33
        goto L36
    }

    @Override // com.inmobi.media.t
    public void d() {
        this.h = true;
        v9 r0 = this.j;
        if (r0 == null) goto L7;
        r0.pause();
        return;
    }

    @Override // com.inmobi.media.t
    public void f() {
        byte r0 = this.f.getPlacementType();
        this.g.setBackgroundColor(-16777216);
        Object r1 = this.f.getDataModel();
        h5 r3 = null;
        if ((r1 instanceof u8) == false) goto L5;
        u8 r2 = (u8) r1;
    L6:
        if (r2 == null) goto L13;
        r8 r4 = r2.f;
        if (r4 == null) goto L13;
        p8 r5 = r4.d;
        if (r5 == null) goto L13;
        Point r6 = r5.a;
    L15:
        ye r7 = this.f.getViewableAd();
        int r8 = 0;
        if (r2 != null) goto L19;
    L21:
        boolean r9 = false;
    L22:
        if (r9 == false) goto L26;
        if (r7 == null) goto L26;
        View r10 = r7.b();
    L27:
        if (r10 != null) goto L31;
        if (r7 != null) goto L30;
        r10 = null;
        goto L31
    L30:
        r10 = r7.a(null, this.g, false);
    L31:
        i r11 = this.f;
        if ((r11 instanceof s9) == false) goto L57;
        View r12 = r11.getVideoContainerView();
        if ((r12 instanceof w9) == false) goto L36;
        w9 r13 = (w9) r12;
    L37:
        if (r13 == null) goto L57;
        v9 r14 = r13.getVideoView();
        this.j = r14;
        if (r14 == null) goto L42;
        r14.requestFocus();
    L42:
        v9 r15 = this.j;
        if (r15 != null) goto L45;
        Object r16 = null;
    L46:
        if (r16 == null) goto L56;
        t9 r17 = (t9) r16;
        o8 r18 = r17.w;
        if (r18 == null) goto L51;
        r17.a((t9) r18);
    L51:
        if (r0 != 0) goto L53;
        HashMap<String, Object> r19 = r17.t;
        byte r20 = (byte) 0;
    L54:
        r19.put("placementType", r20);
        goto L57
    L53:
        r19 = r17.t;
        r20 = (byte) 1;
        goto L54
    L56:
        throw new NullPointerException("null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
    L45:
        r16 = r15.getTag();
        goto L46
    L36:
        r13 = null;
    L57:
        if (r10 == null) goto L59;
        Intrinsics.e(r6);
        this.g.addView(r10, new RelativeLayout.LayoutParams(r6.x, r6.y));
    L59:
        Activity r21 = this.e.get();
        if (r21 == null) goto L80;
        if (r2 == null) goto L81;
        byte r22 = r2.b;
        if (r22 != 1) goto L68;
        r8 = 1;
    L72:
        if ((r21 instanceof InMobiAdActivity) == false) goto L79;
        h5 r23 = ((InMobiAdActivity) r21).a;
        if (r23 != null) goto L76;
        Intrinsics.x("orientationHandler");
    L77:
        r3.a.setRequestedOrientation(r8);
        return;
    L76:
        r3 = r23;
        goto L77
    L79:
        return;
    L68:
        if (r22 == 2) goto L72;
        r8 = r21.getRequestedOrientation();
        goto L72
    L81:
        return;
    L80:
        return;
    L26:
        r10 = null;
        goto L27
    L19:
        if (r2.d != true) goto L21;
        r9 = true;
    L13:
        r6 = null;
        goto L15
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.inmobi.media.t
    public void g() {
        AdConfig r1 = this.f.getAdConfig();     // Catch: Exception -> L37
        ye r2 = this.f.getViewableAd();     // Catch: Exception -> L37
        if (r2 != null) goto L6;
        View r4 = null;
    L7:
        if (r4 == null) goto L47;
        i r5 = this.f;     // Catch: Exception -> L37
        if ((r5 instanceof s9) == false) goto L28;
        v9 r6 = this.j;     // Catch: Exception -> L37
        if (r6 != null) goto L13;
        Object r7 = null;
    L15:
        if ((r7 instanceof t9) == false) goto L17;
        t9 r8 = (t9) r7;     // Catch: Exception -> L37
    L18:
        if (r8 == null) goto L48;
        AdConfig.ViewabilityConfig r3 = r1.getViewability();     // Catch: Exception -> L37
        int r9 = r3.getVideoImpressionMinTimeViewed();     // Catch: Exception -> L37
        Map<String, Object> r10 = r8.F;     // Catch: Exception -> L37
        if (r10 != null) goto L22;
        Object r11 = null;
    L24:
        if ((r11 instanceof Integer) == false) goto L26;
        r9 = ((Number) r11).intValue();     // Catch: Exception -> L37
    L26:
        r3.setVideoImpressionMinTimeViewed(r9);     // Catch: Exception -> L37
        r2.a(null);     // Catch: Exception -> L37
        return;
    L22:
        r11 = r10.get(CrashHianalyticsData.TIME);     // Catch: Exception -> L37
        goto L24
    L48:
        return;
    L17:
        r8 = null;
        goto L18
    L13:
        r7 = r6.getTag();     // Catch: Exception -> L37
        goto L15
    L28:
        if ((r5 instanceof i8) == false) goto L50;
        r2.a(null);     // Catch: Exception -> L31
    L52:
        return;
    L31:
        e = move-exception;
        Intrinsics.o("SDK encountered unexpected error in enabling impression tracking on this ad: ", e.getMessage());     // Catch: Exception -> L37
        i.a r12 = this.f.getFullScreenEventsListener();     // Catch: Exception -> L37
        if (r12 == null) goto L51;
        r12.a();     // Catch: Exception -> L37
        return;
    L51:
        return;
    L50:
        return;
    L47:
        return;
    L6:
        r4 = r2.b();     // Catch: Exception -> L37
    L37:
        e = move-exception;
        Intrinsics.o("SDK encountered unexpected error in enabling impression tracking on this ad: ", e.getMessage());
        i.a r0 = this.f.getFullScreenEventsListener();
        if (r0 == null) goto L42;
        r0.a();
    L42:
        w5.a.a(new g2(e));
    }
}
