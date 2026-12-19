package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class y4 {

    @NotNull
    public static final b5.a k = null;
    public final byte a;

    @Nullable
    public final String b;
    public final int c;
    public final int d;
    public final int e;

    @Nullable
    public final l5 f;

    @Nullable
    public f5 g;

    @Nullable
    public ef h;

    @NotNull
    public final Map<View, df> i;

    @NotNull
    public final b j;

    public static final class a implements b5.a {
        public long a;

        public a() {
        }

        @Override // com.inmobi.media.b5.a
        public boolean a(@NotNull View r17) {
            Intrinsics.checkNotNullParameter(r17, "view");
            if ((r17 instanceof ub) == true) goto L5;
            return false;
        L5:
            Rect r1 = new Rect();
            if (r17.getGlobalVisibleRect(r1) == true) goto L8;
            return false;
        L8:
            ub r0 = (ub) r17;
            int[] r4 = new int[2];
            r0.getLocationInWindow(r4);
            int[] r5 = r0.getViewableFrameArray();
            int r6 = r4[0];
            if (r5 != null) goto L11;
            int r7 = 0;
        L12:
            int r8 = r6 + r7;
            int r9 = r4[1];
            if (r5 != null) goto L15;
            int r10 = 0;
        L16:
            int r11 = r9 + r10;
            if (r5 != null) goto L19;
            int r12 = 0;
        L20:
            int r13 = r12 + r8;
            if (r5 != null) goto L23;
            int r14 = 0;
        L25:
            if (r1.intersect(new Rect(r8, r11, r13, r14 + r11)) == false) goto L59;
            Bitmap r2 = Bitmap.createBitmap(r0.getWidth(), r0.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas r15 = new Canvas(r2);
            r15.drawBitmap(r2, 0.0f, 0.0f, new Paint());
            r0.draw(r15);
            Bitmap r3 = Bitmap.createScaledBitmap(r2, w3.b(r0.getWidth()), w3.b(r0.getHeight()), true);
            int[] r16 = r0.getViewableFrameArray();
            int r18 = r3.getWidth();
            if (r16 != null) goto L29;
            int r19 = 0;
        L30:
            int r20 = Math.min(r18, r19);
            int r21 = r3.getHeight();
            if (r16 != null) goto L33;
            int r22 = 0;
        L34:
            int r23 = Math.min(r21, r22);
            if (r16 != null) goto L37;
            int r24 = 0;
        L38:
            int r25 = Math.min(r24, r3.getWidth() - r20);
            if (r16 != null) goto L41;
            int r26 = 0;
        L42:
            int r27 = Math.min(r26, r3.getHeight() - r23);
            if (r25 <= 0) goto L47;
            if (r27 <= 0) goto L47;
            Bitmap r28 = Bitmap.createBitmap(r3, r20, r23, r25, r27);
        L48:
            Bitmap r29 = r28;
            if (r29 == null) goto L59;
            int r30 = r29.getWidth() * r29.getHeight();
            int[] r31 = new int[r30];
            r29.getPixels(r31, 0, r29.getWidth(), 0, 0, r29.getWidth(), r29.getHeight());
            int r32 = 0;
            int r33 = 0;
        L52:
            if (r32 >= r30) goto L59;
            int r34 = r31[r32];
            r32 = r32 + 1;
            if (r34 <= (-16777216)) goto L52;
            if (r34 >= 0) goto L52;
            r33 = r33 + 1;
            if (r33 < r0.getMinimumPixelsPainted()) goto L52;
            return true;
        L47:
            r28 = null;
            goto L48
        L41:
            r26 = r16[3];
            goto L42
        L37:
            r24 = r16[2];
            goto L38
        L33:
            r22 = r16[1];
            goto L34
        L29:
            r19 = r16[0];
        L59:
            return false;
        L23:
            r14 = r5[3];
            goto L25
        L19:
            r12 = r5[2];
            goto L20
        L15:
            r10 = r5[1];
            goto L16
        L11:
            r7 = r5[0];
            goto L12
        }

        @Override // com.inmobi.media.ef.a
        public boolean a(@NotNull View r13, @NotNull View r14, int r15) {
            Intrinsics.checkNotNullParameter(r13, "rootView");
            Intrinsics.checkNotNullParameter(r14, "adView");
            ViewParent r0 = r13.getParent();
            if ((r0 instanceof ViewGroup) == false) goto L5;
            ViewGroup r1 = (ViewGroup) r0;
        L7:
            if (r1 != null) goto L9;
        L12:
            boolean r3 = true;
        L13:
            if (r1 == null) goto L83;
            int r16 = r1.indexOfChild(r13) + 1;
            int r4 = r1.getChildCount();
            if (r16 >= r4) goto L83;
        L16:
            int r5 = r16 + 1;
            View r17 = r1.getChildAt(r16);
            Intrinsics.checkNotNullExpressionValue(r17, "parent.getChildAt(i)");
            if (r17.getVisibility() == 0) goto L19;
        L80:
            if (r5 >= r4) goto L83;
            r16 = r5;
            goto L16
        L19:
            if ((r14 instanceof ub) == true) goto L22;
        L76:
            boolean r18 = true;
        L78:
            if (r18 == false) goto L80;
            return false;
        L22:
            if ((r17 instanceof z7) == true) goto L77;
            Map<View, FriendlyObstructionPurpose> r6 = ((ub) r14).getFriendlyViews();
            if (r6 != null) goto L27;
            boolean r7 = false;
        L28:
            if (r7 == true) goto L77;
            Rect r8 = new Rect();
            r14.getGlobalVisibleRect(r8);
            Rect r9 = new Rect();
            r17.getGlobalVisibleRect(r9);
            Rect r10 = new Rect();
            boolean r11 = r10.setIntersect(r8, r9);
            Intrinsics.checkNotNullParameter(r8, "<this>");
            int r12 = (r8.right - r8.left) * (r8.bottom - r8.top);
            Intrinsics.checkNotNullParameter(r10, "<this>");
            int r19 = r12 - ((r10.right - r10.left) * (r10.bottom - r10.top));
            float r20 = ((ub) r14).getConfiguredArea() * (r15 / 100);
            if (r11 == false) goto L77;
            if (r19 >= r20) goto L77;
            if (r17.getAlpha() > 0.3f) goto L38;
        L73:
            boolean r110 = true;
        L75:
            if (r110 == true) goto L77;
        L38:
            if ((r17 instanceof ImageView) == false) goto L43;
            if (((ImageView) r17).getDrawable() == null) goto L43;
        L74:
            r110 = false;
        L43:
            if ((r17.getBackground() instanceof ColorDrawable) == false) goto L52;
            Drawable r21 = r17.getBackground();
            if (r21 == null) goto L50;
            if (((ColorDrawable) r21).getColor() == 0) goto L53;
        L54:
            boolean r22 = false;
        L56:
            if (Build.VERSION.SDK_INT >= 23) goto L58;
        L70:
            boolean r111 = true;
        L71:
            if (r22 == false) goto L74;
            if (r111 == false) goto L74;
        L58:
            if ((rm.a(r17) instanceof ColorDrawable) == false) goto L67;
            Drawable r112 = rm.a(r17);
            if (r112 == null) goto L65;
            if (((ColorDrawable) r112).getColor() == 0) goto L70;
        L69:
            r111 = false;
            goto L71
        L65:
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
        L67:
            if (rm.a(r17) != null) goto L69;
        L53:
            r22 = true;
            goto L56
        L50:
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
        L52:
            if (r17.getBackground() != null) goto L54;
        L27:
            r7 = r6.containsKey(r17);
        L77:
            r18 = false;
        L83:
            return r3;
        L9:
            if (a(r1, r14, r15) == true) goto L12;
            r3 = false;
            goto L13
        L5:
            r1 = null;
            goto L7
        }

        @Override // com.inmobi.media.ef.a
        public boolean a(@Nullable View r8, @Nullable View r9, int r10, @Nullable Object r11) {
            if (r9 != null) goto L5;
            return false;
        L5:
            if (r9.getVisibility() != 0) goto L39;
            ub r0 = null;
            if (r8 != null) goto L9;
            ViewParent r12 = null;
        L10:
            if (r12 != null) goto L12;
            return false;
        L12:
            if (r9.isShown() == true) goto L15;
            return false;
        L15:
            if ((r9 instanceof ub) == false) goto L17;
            r0 = (ub) r9;
        L17:
            if (r0 != null) goto L20;
            return false;
        L20:
            if (r0.getPlacementType() != 1) goto L22;
        L26:
            Rect r13 = new Rect();
            if (r0.getGlobalVisibleRect(r13) == true) goto L29;
            return false;
        L29:
            this.a = ((long) r13.height()) * ((long) r13.width());
            if (r0.getPlacementType() != 1) goto L33;
            r0.setConfiguredArea(r0.getWidth() * r0.getHeight());
        L33:
            if (r0.getArea() > 0) goto L35;
            return false;
        L35:
            if ((((long) 100) * this.a) < (((long) r10) * r0.getConfiguredArea())) goto L42;
            return true;
        L42:
            return false;
        L22:
            if (r0.getHeight() > 0) goto L24;
        L25:
            return false;
        L24:
            if (r0.getWidth() > 0) goto L26;
        L9:
            r12 = r8.getParent();
            goto L10
        L39:
            return false;
        }
    }

    public static final class b implements f5.b {
        public final /* synthetic */ y4 a;

        public b(y4 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.f5.b
        public void a(@Nullable View r3, @Nullable Object r4) {
            if ((r3 instanceof ub) == false) goto L10;
            l5 r5 = this.a.f;
            if (r5 == null) goto L8;
            r5.c("HtmlAdTracker", "fireImpression");
        L8:
            ((ub) r3).m();
            return;
        }
    }

    static {
        k = new a();
    }

    public y4(byte r1, @Nullable String r2, int r3, int r4, int r5, @Nullable l5 r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.i = new LinkedHashMap();
        this.j = new b(this);
    }

    public final void a() {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        r0.a("HtmlAdTracker", "onActivityDestroyed");
    L6:
        f5 r1 = this.g;
        if (r1 == null) goto L10;
        r1.a();
    L10:
        this.g = null;
        ef r2 = this.h;
        if (r2 == null) goto L14;
        r2.b();
    L14:
        this.h = null;
    }

    public final void a(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        l5 r0 = this.f;
        if (r0 == null) goto L7;
        r0.a("HtmlAdTracker", "stopTrackingForImpression");
    L7:
        if (Intrinsics.c(this.b, "video") == false) goto L9;
        return;
    L9:
        if (Intrinsics.c(this.b, "audio") == true) goto L28;
        f5 r1 = this.g;
        if (r1 == null) goto L29;
        r1.a(r4);
        if ((!r1.a.isEmpty()) == true) goto L27;
        l5 r5 = this.f;
        if (r5 == null) goto L20;
        r5.c("HtmlAdTracker", "Impression tracker is free, removing it");
    L20:
        f5 r6 = this.g;
        if (r6 == null) goto L24;
        r6.a();
    L24:
        this.g = null;
        return;
    L27:
        return;
    L29:
        return;
    }

    public final void b() {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        r0.a("HtmlAdTracker", "onActivityStarted");
    L6:
        f5 r1 = this.g;
        if (r1 == null) goto L10;
        r1.c();
    L10:
        ef r2 = this.h;
        if (r2 == null) goto L15;
        r2.f();
        return;
    }

    public final void b(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        r0.a("HtmlAdTracker", "stopTrackingForVisibility");
    L6:
        ef r1 = this.h;
        if (r1 == null) goto L20;
        r1.a(r4);
        if ((!r1.a.isEmpty()) == true) goto L20;
        l5 r2 = this.f;
        if (r2 == null) goto L15;
        r2.c("HtmlAdTracker", "Visibility tracker is free, removing it");
    L15:
        ef r3 = this.h;
        if (r3 == null) goto L19;
        r3.b();
    L19:
        this.h = null;
    L20:
        this.i.remove(r4);
    }

    public final void c() {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        r0.a("HtmlAdTracker", "onActivityStopped");
    L6:
        f5 r1 = this.g;
        if (r1 == null) goto L10;
        r1.b();
    L10:
        ef r2 = this.h;
        if (r2 == null) goto L15;
        r2.e();
        return;
    }
}
