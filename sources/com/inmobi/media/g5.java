package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.WindowInsetsCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class g5 implements ya {

    @NotNull
    public final WeakReference<Activity> a;

    @Nullable
    public i b;

    @Nullable
    public t c;

    @Nullable
    public RelativeLayout d;

    @Nullable
    public y3 e;

    @NotNull
    public va f;
    public float g;

    @Nullable
    public l5 h;

    @NotNull
    public final b i;

    @NotNull
    public final a j;

    public static final class a implements a4 {
        public final /* synthetic */ g5 a;

        public a(g5 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.a4
        public void a() {
            g5.a(this.a);
        }

        @Override // com.inmobi.media.a4
        public void a(@NotNull String r20, @NotNull z3 r21, float r22, boolean r23, long r24, @NotNull c7 r26) {
            Intrinsics.checkNotNullParameter(r20, "expandInput");
            Intrinsics.checkNotNullParameter(r21, RemoteMessageConst.INPUT_TYPE);
            Intrinsics.checkNotNullParameter(r26, "landingPageTelemetryMetaData");
            g5 r7 = this.a;
            Activity r8 = r7.a.get();
            if (r8 != null) goto L6;
            return;
        L6:
            if (r7.e != null) goto L12;
            y3 r9 = new y3(r8);
            l5 r10 = r7.h;
            if (r10 == null) goto L11;
            r9.setLogger(r10);
        L11:
            r9.setId(65518);
            r9.setEmbeddedBrowserUpdateListener(r7.i);
            Unit r11 = Unit.a;
            r7.e = r9;
        L12:
            i r12 = r7.b;
            if ((r12 instanceof ub) == false) goto L18;
            y3 r13 = r7.e;
            if (r13 == null) goto L18;
            r13.setUserLeftApplicationListener(((ub) r12).getListener());
        L18:
            y3 r14 = r7.e;
            if (r14 == null) goto L80;
            i r15 = r7.b;
            if (r15 == null) goto L26;
            String r16 = r15.getAdType();
            if (r16 == null) goto L26;
        L27:
            String r17 = r16;
            i r18 = r7.b;
            if (r18 == null) goto L32;
            String r19 = r18.getImpressionId();
            if (r19 == null) goto L32;
        L33:
            i r110 = r7.b;
            if (r110 == null) goto L38;
            String r111 = r110.getCreativeId();
            if (r111 == null) goto L38;
            String r112 = r111;
        L40:
            Intrinsics.checkNotNullParameter(r20, "expandInput");
            Intrinsics.checkNotNullParameter(r21, RemoteMessageConst.INPUT_TYPE);
            Intrinsics.checkNotNullParameter(r17, "placementType");
            Intrinsics.checkNotNullParameter(r19, "impressionId");
            Intrinsics.checkNotNullParameter(r112, "creativeId");
            Intrinsics.checkNotNullParameter(r26, "landingPageTelemetryMetaData");
            if (r14.b != null) goto L43;
            Context r113 = r14.getContext();
            Intrinsics.checkNotNullExpressionValue(r113, "context");
            String r114 = r19;
            d4 r3 = new d4(r113, r24, r17, r114, r112, r14.f);
            r14.b = r3;
            r3.setId(65517);
        L43:
            d4 r4 = r14.b;
            if (r4 == null) goto L48;
            r4.setLandingPageTelemetryMetaData(r26);
        L48:
            if (r14.a != r20.hashCode()) goto L51;
        L70:
            r14.a = r20.hashCode();
            View r0 = r14.findViewById(Utf8.REPLACEMENT_CODE_POINT);
            if (r23 == false) goto L78;
            if (r0 == null) goto L74;
            boolean r1 = true;
        L75:
            if (r1 == true) goto L80;
            float r2 = w3.a.d().c;
            LinearLayout r5 = new LinearLayout(r14.getContext());
            r5.setOrientation(0);
            r5.setId(Utf8.REPLACEMENT_CODE_POINT);
            r5.setWeightSum(100.0f);
            r5.setBackgroundResource(R.drawable.bottom_bar);
            r5.setBackgroundColor(-7829368);
            RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, (int) (48 * r2));
            r6.addRule(12);
            r14.addView(r5, r6);
            LinearLayout.LayoutParams r25 = new LinearLayout.LayoutParams(-1, -1);
            r25.weight = 25.0f;
            r14.b(r5, r25);
            r14.d(r5, r25);
            r14.a(r5, r25);
            r14.c(r5, r25);
            goto L80
        L74:
            r1 = false;
            goto L75
        L78:
            if (r0 == null) goto L80;
            r14.removeView(r0);
            goto L80
        L51:
            if (r21 != z3.a) goto L56;
            d4 r27 = r14.b;
            if (r27 == null) goto L60;
            r27.loadUrl(r20);
        L60:
            RelativeLayout.LayoutParams r28 = new RelativeLayout.LayoutParams(-1, -1);
            r28.addRule(10);
            r28.addRule(2, Utf8.REPLACEMENT_CODE_POINT);
            d4 r29 = r14.b;
            if (r29 == null) goto L65;
            r29.setLayoutParams(r28);
        L65:
            if (r14.findViewById(65517) == null) goto L67;
            boolean r30 = true;
        L68:
            if (r30 == true) goto L70;
            r14.addView(r14.b, r28);
            goto L70
        L67:
            r30 = false;
            goto L68
        L56:
            d4 r31 = r14.b;
            if (r31 == null) goto L60;
            r31.loadData(r20, "text/html", "UTF-8");
        L38:
            r112 = "";
        L32:
            r19 = "";
        L26:
            r16 = "banner";
        L80:
            float r32 = 1 - r22;
            r7.g = r32;
            t r33 = r7.c;
            if (r33 == null) goto L84;
            r33.c = r32;
            r33.e();
        L84:
            r7.d();
        }
    }

    public static final class b implements b4 {
        public final /* synthetic */ g5 a;

        public b(g5 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.b4
        public void a() {
            g5.a(this.a);
        }
    }

    public g5(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        this.a = new WeakReference(r2);
        this.f = wa.a(w3.a.h());
        this.g = 1.0f;
        this.i = new b(this);
        this.j = new a(this);
    }

    public static final void a(g5 r4) {
        y3 r0 = r4.e;
        if (r0 == null) goto L6;
        r0.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
    L6:
        y3 r1 = r4.e;
        if (r1 == null) goto L16;
        ViewParent r2 = r1.getParent();
        if ((r2 instanceof ViewGroup) == false) goto L12;
        ViewGroup r3 = (ViewGroup) r2;
    L13:
        if (r3 == null) goto L16;
        r3.removeView(r1);
        goto L16
    L12:
        r3 = null;
    L16:
        y3 r5 = r4.e;
        if (r5 == null) goto L20;
        r5.a();
    L20:
        r4.e = null;
        r4.g = 1.0f;
        t r6 = r4.c;
        if (r6 == null) goto L25;
        r6.c = 1.0f;
        r6.e();
        return;
    }

    public final void a() {
        Activity r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        FrameLayout r1 = (FrameLayout) r0.findViewById(R.id.content);
        if (r1 != null) goto L8;
        RelativeLayout r3 = null;
    L9:
        if (r3 == null) goto L11;
        return;
    L11:
        RelativeLayout r4 = new RelativeLayout(r0);
        r4.setId(65519);
        r4.setBackgroundColor(0);
        r1.removeAllViews();
        r1.addView(r4, new RelativeLayout.LayoutParams(-1, -1));
        return;
    L8:
        r3 = (RelativeLayout) r1.findViewById(65519);
        goto L9
    }

    public final void a(int r3, int r4) {
        Activity r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        wa.b(this.f);
        if (wa.b(this.f) == false) goto L8;
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(r3, r4);
        int r5 = 11;
    L9:
        r1.addRule(r5);
        RelativeLayout r6 = (RelativeLayout) ((FrameLayout) r0.findViewById(R.id.content)).findViewById(65519);
        Intrinsics.checkNotNullExpressionValue(r6, "parentLayout");
        if (((RelativeLayout) r6.findViewById(65518)) == null) goto L12;
        boolean r7 = true;
    L13:
        if (r7 == false) goto L18;
        y3 r8 = this.e;
        if (r8 == null) goto L24;
        r8.setLayoutParams(r1);
        return;
    L24:
        return;
    L18:
        y3 r9 = this.e;
        if (r9 == null) goto L25;
        r6.addView(r9, r1);
        return;
    L25:
        return;
    L12:
        r7 = false;
        goto L13
    L8:
        r1 = new RelativeLayout.LayoutParams(r3, r4);
        r5 = 12;
        goto L9
    }

    public final void a(@NotNull Intent r8, @NotNull SparseArray<i> r9) {
        Intrinsics.checkNotNullParameter(r8, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Intrinsics.checkNotNullParameter(r9, "adContainers");
        if (r8.hasExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX") == false) goto L129;
        int r0 = r8.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", -1);
        i r10 = r9.get(r0);
        if (r10 != null) goto L7;
        Intrinsics.o("Failed to find ad container with key: ", Integer.valueOf(r0));
        goto L129
    L7:
        boolean r1 = false;
        int r2 = r8.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 0);
        if (r2 != 0) goto L14;
        i.a r11 = r10.getFullScreenEventsListener();
        if (r11 == null) goto L129;
    L12:
        r11.a();
        goto L129
    L14:
        if (r8.getBooleanExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", false) == false) goto L71;
        if ((this.a.get() instanceof InMobiAdActivity) == false) goto L71;
        Activity r12 = this.a.get();
        if (r12 == null) goto L69;
        if (((InMobiAdActivity) r12).g == true) goto L71;
        Activity r13 = this.a.get();
        if (r13 == null) goto L67;
        ((InMobiAdActivity) r13).g = true;
        if (b(r10) == false) goto L59;
        l5 r14 = this.h;
        if (r14 == null) goto L29;
        r14.c("InMobiActivityViewHandler", "showInImmersiveMode");
    L29:
        Activity r15 = this.a.get();
        if ((r15 instanceof InMobiAdActivity) == false) goto L32;
        InMobiAdActivity r16 = (InMobiAdActivity) r15;
    L33:
        if (r16 == null) goto L71;
        Window r17 = r16.getWindow();
        if (r17 == null) goto L71;
        u3 r4 = u3.a;
        if (r4.D() == false) goto L42;
        WindowManager.LayoutParams r5 = r17.getAttributes();
        r5.layoutInDisplayCutoutMode = 3;
        r17.setAttributes(r5);
        androidx.core.view.i3.b(r17, false);
    L42:
        if (r4.B() == false) goto L45;
        WindowManager.LayoutParams r6 = r17.getAttributes();
        r6.layoutInDisplayCutoutMode = 1;
        r17.setAttributes(r6);
        androidx.core.view.i3.b(r17, false);
    L45:
        if (r4.D() == false) goto L57;
        androidx.core.view.e4 r18 = androidx.core.view.i3.a(r17, r17.getDecorView());
        if (r18 == null) goto L50;
        r18.b(2);
    L50:
        if (r18 == null) goto L53;
        r18.a(WindowInsetsCompat.Type.c());
    L53:
        if (r18 == null) goto L71;
        r18.a(WindowInsetsCompat.Type.a());
        goto L71
    L57:
        if (r4.x() == false) goto L71;
        r17.getDecorView().setSystemUiVisibility(5638);
        goto L71
    L32:
        r16 = null;
        goto L33
    L59:
        Activity r19 = this.a.get();
        if (r19 == null) goto L71;
        Intrinsics.checkNotNullParameter(r19, "<this>");
        r19.requestWindowFeature(1);     // Catch: Exception -> L65
        r19.getWindow().setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);     // Catch: Exception -> L65
        goto L71
    L67:
        throw new NullPointerException("null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
    L69:
        throw new NullPointerException("null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
    L71:
        if (200 != r2) goto L75;
        if (Intrinsics.c("html", r10.getMarkupType()) == true) goto L75;
    L82:
        r1 = true;
    L83:
        if (r1 == false) goto L133;
        r11 = r10.getFullScreenEventsListener();
        if (r11 != null) goto L12;
    L133:
        this.b = r10;     // Catch: Exception -> L123
        r10.setFullScreenActivityContext(this.a.get());     // Catch: Exception -> L123
        a();     // Catch: Exception -> L123
        Activity r20 = this.a.get();     // Catch: Exception -> L123
        if (r20 == null) goto L91;
        RelativeLayout r3 = new RelativeLayout(r20);     // Catch: Exception -> L123
        r3.setId(65534);     // Catch: Exception -> L123
        Unit r21 = Unit.a;     // Catch: Exception -> L123
        this.d = r3;     // Catch: Exception -> L123
    L91:
        a(r10);     // Catch: Exception -> L123
        t r22 = this.c;     // Catch: Exception -> L123
        if (r22 == null) goto L95;
        r22.f();     // Catch: Exception -> L123
    L95:
        Activity r23 = this.a.get();     // Catch: Exception -> L123
        if (r23 == null) goto L114;
        FrameLayout r24 = (FrameLayout) r23.findViewById(R.id.content);     // Catch: Exception -> L123
        if (r24 != null) goto L101;
        RelativeLayout r25 = null;
    L102:
        RelativeLayout r7 = this.d;     // Catch: Exception -> L123
        if (r7 == null) goto L114;
        if (r25 == null) goto L114;
        RelativeLayout r26 = (RelativeLayout) r25.findViewById(65534);     // Catch: Exception -> L123
        if (r26 == null) goto L109;
        r25.removeView(r26);     // Catch: Exception -> L123
    L109:
        r25.addView(r7);     // Catch: Exception -> L123
        t r27 = this.c;     // Catch: Exception -> L123
        if (r27 == null) goto L114;
        r27.e();     // Catch: Exception -> L123
        goto L114
    L101:
        r25 = (RelativeLayout) r24.findViewById(65519);     // Catch: Exception -> L123
    L114:
        if ((r10 instanceof ub) == false) goto L117;
        ((ub) r10).setEmbeddedBrowserJSCallbacks(this.j);     // Catch: Exception -> L123
    L117:
        if ((r10 instanceof ub) == false) goto L135;
        y3 r28 = this.e;     // Catch: Exception -> L123
        if (r28 == null) goto L136;
        r28.setUserLeftApplicationListener(((ub) r10).getListener());     // Catch: Exception -> L123
        return;
    L136:
        return;
    L135:
        return;
    L123:
        e = move-exception;
        r10.setFullScreenActivityContext(null);
        i.a r29 = r10.getFullScreenEventsListener();
        if (r29 == null) goto L128;
        r29.a();
    L128:
        b();
        w5.a.a(new g2(e));
        return;
    L75:
        if (202 != r2) goto L79;
        if (Intrinsics.c("htmlUrl", r10.getMarkupType()) == false) goto L82;
    L79:
        if (201 != r2) goto L83;
        if (Intrinsics.c("inmobiJson", r10.getMarkupType()) == true) goto L83;
    L129:
        b();
    }

    public final void a(i r5) throws IllegalArgumentException {
        if (this.a.get() != null) goto L5;
        return;
    L5:
        RelativeLayout r0 = this.d;
        if (r0 != null) goto L8;
        return;
    L8:
        String r1 = r5.getMarkupType();
        int r2 = r1.hashCode();
        if (r2 == (-1084172778)) goto L21;
        if (r2 == 3213227) goto L18;
        if (r2 != 1236050372) goto L40;
        if (r1.equals("htmlUrl") == false) goto L40;
    L19:
        t r3 = new a5(this.a, r5, r0, this.h);
    L23:
        this.c = r3;
        r3.a(this.f);
        r3.c = this.g;
        r3.d = b(r5);
        if ((r3 instanceof a5) == true) goto L26;
        return;
    L26:
        if (b(r5) == false) goto L42;
        a5 r4 = (a5) r3;
        pc r6 = new pc(r4.e, (ub) r4.f);
        if (w3.j == false) goto L37;
        Activity r7 = r6.a.get();
        if (r7 == null) goto L37;
        Window r8 = r7.getWindow();
        if (r8 == null) goto L37;
        View r9 = r8.getDecorView();
        Intrinsics.checkNotNullExpressionValue(r9, "window.decorView");
        r6.a(r9);
    L37:
        Unit r10 = Unit.a;
        r4.j = r6;
        return;
    L42:
        return;
    L40:
        throw new IllegalArgumentException("InMobiActivityViewHandler: Unknown Markup type");
    L18:
        if (r1.equals("html") == false) goto L40;
    L21:
        if (r1.equals("inmobiJson") == false) goto L40;
        r3 = new r6(this.a, r5, r0);
        goto L23
    }

    @Override // com.inmobi.media.ya
    public void a(@NotNull va r4) {
        Intrinsics.checkNotNullParameter(r4, "orientation");
        if (this.a.get() != null) goto L5;
        return;
    L5:
        t r0 = this.c;
        if (r0 == null) goto L9;
        r0.a(r4);
    L9:
        va r1 = this.f;
        if (r1 != r4) goto L12;
    L20:
        Intrinsics.o("New Orientation is: ", r4);
        this.f = r4;
        return;
    L12:
        if (wa.b(r1) == wa.b(r4)) goto L20;
        Intrinsics.o("New Orientation is: ", r4);
        this.f = r4;
        t r5 = this.c;
        if (r5 == null) goto L18;
        r5.e();
    L18:
        d();
    }

    public final void b() {
        Activity r0 = this.a.get();
        if ((r0 instanceof InMobiAdActivity) == true) goto L5;
        return;
    L5:
        ((InMobiAdActivity) r0).finish();
    }

    public final boolean b(i r2) {
        if ((r2 instanceof ub) == true) goto L7;
        return false;
    L7:
        return ((ub) r2).E0;
    }

    public final void c() {
        t r0 = this.c;
        if (r0 == null) goto L6;
        r0.b();
    L6:
        RelativeLayout r1 = this.d;
        if (r1 == null) goto L10;
        r1.removeAllViews();
    L10:
        y3 r2 = this.e;
        if (r2 == null) goto L14;
        r2.a();
    L14:
        this.a.clear();
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    public final void d() {
        if (this.e != null) goto L5;
        return;
    L5:
        i r0 = this.b;
        if (r0 != null) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == false) goto L14;
        x3 r2 = w3.a.i();
    L15:
        float r3 = r2.a;
        float r4 = r2.c;
        float r5 = r3 * r4;
        float r6 = r2.b * r4;
        if (wa.b(this.f) == false) goto L18;
        a(kotlin.math.a.b(r5 * (1 - this.g)), -1);
        return;
    L18:
        a(-1, kotlin.math.a.b(r6 * (1 - this.g)));
        return;
    L14:
        r2 = w3.a.d();
        goto L15
    L9:
        if (b(r0) != true) goto L11;
        r1 = true;
        goto L12
    }
}
