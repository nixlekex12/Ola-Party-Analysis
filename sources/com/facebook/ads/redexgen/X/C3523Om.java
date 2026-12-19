package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3523Om extends RelativeLayout {
    public final View A00;
    public final O4 A01;

    public C3523Om(C3780Yn r2, View r3) {
        super(r2);
        this.A00 = r3;
        O4 r0 = new O4(r2);
        this.A01 = r0;
        AbstractC3447Lo.A0K(r0);
    }

    public final void A00(int r4) {
        this.A00.setLayoutParams(new RelativeLayout.LayoutParams(-1, r4));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void A01(O9 r11, boolean r12) {
        this.A01.addView(this.A00, new RelativeLayout.LayoutParams(-1, -2));
        LinearLayout r5 = new LinearLayout(getContext());
        r5.setOrientation(1);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -2);
        r4.addRule(8, this.A00.getId());
        if (r11 != null) goto L5;
    L7:
        this.A01.addView(r5, r4);
        addView(this.A01, new RelativeLayout.LayoutParams(-1, -2));
        return;
    L5:
        if (r12 == false) goto L9;
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams(-1, -2);
        r11.setAlignment(3);
        r9.setMargins(OL.A07 / 2, OL.A07 / 2, OL.A07 / 2, OL.A07 / 2);
        r5.addView(r11, r9);
        GradientDrawable r1 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-1778384896, 0});
        r1.setCornerRadius(0.0f);
        r1.setGradientType(0);
        AbstractC3447Lo.A0S(r5, r1);
        goto L7
    L9:
        RelativeLayout.LayoutParams insideLayoutParams = new RelativeLayout.LayoutParams(-1, -2);
        insideLayoutParams.addRule(3, this.A01.getId());
        insideLayoutParams.setMargins(0, OL.A07, 0, 0);
        r11.setAlignment(17);
        addView(r11, insideLayoutParams);
        goto L7
    }
}
