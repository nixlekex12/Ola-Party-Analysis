package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class q2 {

    @NotNull
    public final ub a;
    public final boolean b;
    public final boolean c;

    @Nullable
    public final l5 d;

    public q2(@NotNull ub r2, boolean r3, boolean r4, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public static final void a(q2 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.a();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        Intrinsics.o("Encountered unexpected error in processing close request: ", e.getMessage());
        p7.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
    }

    public static final void a(q2 r10, ViewGroup r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Pair<View.OnClickListener, RelativeLayout.LayoutParams> r0 = r10.b();
        View.OnClickListener r1 = r0.component1();
        RelativeLayout.LayoutParams r2 = r0.component2();
        Object r6 = null;
        if (r10.b == false) goto L20;
        if (r11 != null) goto L6;
        View r3 = null;
    L7:
        if (r3 == null) goto L13;
        l5 r4 = r10.d;
        if (r4 == null) goto L36;
        String r5 = "Close button already present, not adding again";
    L12:
        r4.a("CloseButtonHandler", r5);
    L36:
        if (r10.c == false) goto L53;
        if (r11 == null) goto L40;
        r6 = r11.findViewById(65531);
    L40:
        if (r6 == null) goto L46;
        l5 r12 = r10.d;
        if (r12 == null) goto L72;
        String r13 = "Close region already present, not adding again";
    L45:
        r12.a("CloseButtonHandler", r13);
        return;
    L72:
        return;
    L46:
        Context r7 = r10.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "renderView.context");
        m3 r8 = new m3(r7, (byte) 1, r10.d);
        r8.setId(65531);
        r8.setOnClickListener(r1);
        r10.a.getViewableAd().a(r8, FriendlyObstructionPurpose.CLOSE_AD);
        if (r11 == null) goto L51;
        r11.addView(r8, r2);
    L51:
        if (r10.a.E0 == false) goto L69;
        r10.d();
        return;
    L69:
        return;
    L53:
        View r14 = r10.a.getRootView().findViewById(65531);
        if (r14 == null) goto L63;
        r10.a.getViewableAd().a(r14);
        ViewParent r9 = r14.getParent();
        if ((r9 instanceof ViewGroup) == false) goto L59;
        ViewGroup r15 = (ViewGroup) r9;
    L60:
        if (r15 == null) goto L63;
        r15.removeView(r14);
        r6 = Unit.a;
        goto L63
    L59:
        r15 = null;
    L63:
        if (r6 != null) goto L71;
        r12 = r10.d;
        if (r12 == null) goto L73;
        r13 = "Close region not present, not removing";
        goto L45
    L73:
        return;
    L71:
        return;
    L13:
        Context r16 = r10.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "renderView.context");
        m3 r17 = new m3(r16, (byte) 0, r10.d);
        r17.setId(65532);
        r17.setOnClickListener(r1);
        r10.a.getViewableAd().a(r17, FriendlyObstructionPurpose.CLOSE_AD);
        if (r11 == null) goto L18;
        r11.addView(r17, r2);
    L18:
        if (r10.a.E0 == false) goto L36;
        r10.c();
        goto L36
    L6:
        r3 = r11.findViewById(65532);
        goto L7
    L20:
        View r18 = r10.a.getRootView().findViewById(65532);
        if (r18 == null) goto L28;
        r10.a.getViewableAd().a(r18);
        ViewParent r19 = r18.getParent();
        if ((r19 instanceof ViewGroup) == false) goto L26;
        ViewGroup r20 = (ViewGroup) r19;
    L27:
        if (r20 == null) goto L28;
        r20.removeView(r18);
        Unit r21 = Unit.a;
    L30:
        if (r21 != null) goto L36;
        r4 = r10.d;
        if (r4 == null) goto L36;
        r5 = "Close button not present, not removing";
        goto L12
    L26:
        r20 = null;
    L28:
        r21 = null;
        goto L30
    }

    public final void a() {
        final ViewGroup r0 = (ViewGroup) this.a.getRootView().findViewById(65534);
        if (r0 == null) goto L10;
        Handler r1 = r0.getHandler();
        if (r1 == null) goto L11;
        r1.post(new gj(this, r0));
        return;
    L11:
        return;
    }

    public final Pair<View.OnClickListener, RelativeLayout.LayoutParams> b() {
        float r0 = w3.a.d().c;
        View.OnClickListener r1 = new hj(this);
        int r2 = (int) (50 * r0);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r2, r2);
        r3.addRule(11);
        return kotlin.o.a(r1, r3);
    }

    public final void c() {
        View r0 = this.a.getRootView().findViewById(65532);
        RelativeLayout.LayoutParams r1 = null;
        if (r0 != null) goto L5;
        ViewGroup.LayoutParams r2 = null;
    L7:
        if ((r2 instanceof RelativeLayout.LayoutParams) == false) goto L9;
        r1 = (RelativeLayout.LayoutParams) r2;
    L9:
        if (r1 != null) goto L11;
        return;
    L11:
        JSONObject r3 = this.a.getCloseAssetArea();
        r1.setMargins(0, r3.optInt("top"), r3.optInt("right"), 0);
        r0.setLayoutParams(r1);
        return;
    L5:
        r2 = r0.getLayoutParams();
        goto L7
    }

    public final void d() {
        View r0 = this.a.getRootView().findViewById(65531);
        RelativeLayout.LayoutParams r1 = null;
        if (r0 != null) goto L5;
        ViewGroup.LayoutParams r2 = null;
    L7:
        if ((r2 instanceof RelativeLayout.LayoutParams) == false) goto L9;
        r1 = (RelativeLayout.LayoutParams) r2;
    L9:
        if (r1 != null) goto L11;
        return;
    L11:
        JSONObject r3 = this.a.getCloseAssetArea();
        r1.setMargins(0, r3.optInt("top"), r3.optInt("right"), 0);
        r0.setLayoutParams(r1);
        return;
    L5:
        r2 = r0.getLayoutParams();
        goto L7
    }
}
