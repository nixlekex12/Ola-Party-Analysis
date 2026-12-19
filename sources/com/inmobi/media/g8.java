package com.inmobi.media;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class g8 {

    @NotNull
    public final ub a;

    @Nullable
    public final l5 b;

    @Nullable
    public ViewGroup c;
    public int d;

    public g8(@NotNull ub r2, @Nullable l5 r3) {
        Intrinsics.checkNotNullParameter(r2, "mRenderView");
        this.a = r2;
        this.b = r3;
    }

    public static final void a(g8 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.a();
    }

    public final void a() {
        l5 r0 = this.b;
        if (r0 == null) goto L6;
        r0.a("MraidResizeProcession", "doResize()");
    L6:
        ViewGroup r3 = null;
        if (this.c != null) goto L16;
        ViewParent r1 = this.a.getParent();
        if ((r1 instanceof ViewGroup) == false) goto L11;
        ViewGroup r2 = (ViewGroup) r1;
    L12:
        this.c = r2;
        if (r2 == null) goto L16;
        this.d = r2.indexOfChild(this.a);
        goto L16
    L11:
        r2 = null;
    L16:
        fc r4 = this.a.getResizeProperties();
        l5 r5 = this.b;
        if (r5 == null) goto L20;
        r5.a("MraidResizeProcession", "replaceRenderViewWithPlaceholder()");
    L20:
        ViewGroup r6 = this.c;
        if (r6 == null) goto L24;
        FrameLayout r7 = new FrameLayout(this.a.getContainerContext());
        ViewGroup.LayoutParams r8 = new ViewGroup.LayoutParams(this.a.getWidth(), this.a.getHeight());
        r7.setId(65535);
        r6.addView(r7, this.d, r8);
        r6.removeView(this.a);
    L24:
        if (r4 == null) goto L68;
        l5 r9 = this.b;
        if (r9 == null) goto L29;
        r9.a("MraidResizeProcession", "setupLayoutForResizedAd()");
    L29:
        w3 r10 = w3.a;
        float r11 = r10.d().c;
        int r12 = (int) ((r4.g() * r11) + 0.5f);
        int r13 = (int) ((r4.d() * r11) + 0.5f);
        ViewGroup r14 = this.c;
        if (r14 != null) goto L32;
        View r15 = null;
    L33:
        if (r15 == null) goto L63;
        FrameLayout r16 = (FrameLayout) r15.findViewById(R.id.content);
        FrameLayout r17 = new FrameLayout(this.a.getContainerContext());
        ViewGroup.LayoutParams r18 = new FrameLayout.LayoutParams(-1, -1);
        RelativeLayout r19 = new RelativeLayout(this.a.getContainerContext());
        FrameLayout.LayoutParams r110 = new FrameLayout.LayoutParams(r12, r13);
        RelativeLayout.LayoutParams r111 = new RelativeLayout.LayoutParams(r12, r13);
        r17.setId(65534);
        ViewParent r20 = this.a.getParent();
        if ((r20 instanceof ViewGroup) == false) goto L37;
        r3 = (ViewGroup) r20;
    L37:
        if (r3 == null) goto L40;
        r3.removeAllViews();
    L40:
        r19.addView(this.a, r111);
        a(r19, r4.c());
        r17.addView(r19, r110);
        r16.addView(r17, r18);
        ViewGroup r21 = this.c;
        if (r21 == null) goto L62;
        Intrinsics.checkNotNullExpressionValue(r16, "root");
        l5 r22 = this.b;
        if (r22 == null) goto L47;
        r22.a("MraidResizeProcession", "doResize()");
    L47:
        float r23 = r10.d().c;
        int r24 = (int) ((r4.g() * r23) + 0.5f);
        int r25 = (int) ((r4.d() * r23) + 0.5f);
        int r26 = (int) ((r4.e() * r23) + 0.5f);
        int r27 = (int) ((r4.f() * r23) + 0.5f);
        int[] r28 = new int[2];
        int[] r112 = {r12, r11};
        r21.getLocationOnScreen(r112);
        r16.getLocationOnScreen(r28);
        int r113 = r112[1] - r28[1];
        int r114 = r112[0] - r28[0];
        r112[0] = r114 + r26;
        r112[1] = r113 + r27;
        if (r4.b() == false) goto L50;
    L61:
        FrameLayout.LayoutParams r29 = new FrameLayout.LayoutParams(r24, r25);
        r29.leftMargin = r112[0];
        r29.topMargin = r112[1];
        r29.gravity = 8388611;
        r17.setLayoutParams(r29);
        goto L62
    L50:
        if (r24 <= (r16.getWidth() - r112[0])) goto L53;
        r112[0] = r16.getWidth() - r24;
    L53:
        if (r25 <= (r16.getHeight() - r112[1])) goto L56;
        r112[1] = r16.getHeight() - r25;
    L56:
        if (r112[0] >= 0) goto L59;
        r112[0] = 0;
    L59:
        if (r112[1] >= 0) goto L61;
        r112[1] = 0;
    L62:
        r17.setBackgroundColor(0);
        return;
    L63:
        l5 r30 = this.b;
        if (r30 == null) goto L70;
        r30.b("MraidResizeProcessor", "Couldn't process resize request as root view was found null.");
        return;
    L70:
        return;
    L32:
        r15 = r14.getRootView();
        goto L33
    }

    public final void a(ViewGroup r14, String r15) {
        l5 r0 = this.b;
        if (r0 == null) goto L6;
        r0.a("MraidResizeProcession", "buildAndAddCloseRegion()");
    L6:
        float r1 = w3.a.d().c;
        boolean r5 = true;
        View r2 = new m3(this.a.getContainerContext(), (byte) 1, this.b);
        r2.setId(65531);
        r2.setOnClickListener(new rg(this));
        l5 r3 = this.b;
        if (r3 == null) goto L10;
        r3.a("MraidResizeProcession", "buildCloseRegionLayoutParam()");
    L10:
        l5 r4 = this.b;
        if (r4 == null) goto L14;
        r4.a("MraidResizeProcession", "validateCustomClose()");
    L14:
        if (r15 == null) goto L20;
        if (r15.length() == 0) goto L20;
        r5 = false;
    L20:
        if (r5 == false) goto L23;
    L21:
        r15 = "top-right";
    L24:
        int r6 = (int) (50 * r1);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(r6, r6);
        switch(r15.hashCode()) {
            case -1364013995: goto L48;
            case -1314880604: goto L44;
            case -655373719: goto L40;
            case 1163912186: goto L36;
            case 1288627767: goto L32;
            case 1755462605: goto L28;
            default: goto L51;
        };
    L51:
        r14.addView(r2, r7);
        return;
    L28:
        if (r15.equals("top-center") == false) goto L51;
        r7.addRule(13);
        r7.addRule(10);
        goto L51
    L32:
        if (r15.equals("bottom-center") == false) goto L51;
        r7.addRule(12);
        r7.addRule(4);
    L50:
        r7.addRule(13);
        goto L51
    L36:
        if (r15.equals("bottom-right") == false) goto L51;
        r7.addRule(11);
    L42:
        r7.addRule(12);
        r7.addRule(4);
        goto L51
    L40:
        if (r15.equals("bottom-left") == true) goto L42;
    L44:
        if (r15.equals("top-right") == false) goto L51;
        r7.addRule(11);
        goto L51
    L48:
        if (r15.equals("center") == true) goto L50;
    L23:
        if (kotlin.collections.r.p(new String[]{"top-left", "top-right", "bottom-left", "bottom-right", "top-center", "bottom-center", "centre"}).contains(r15) == false) goto L21;
        goto L21
    }
}
