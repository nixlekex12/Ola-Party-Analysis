package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.text.Layout;
import android.transition.AutoTransition;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3447Lo {
    public static byte[] A00;
    public static String[] A01;
    public static final int A02 = 0;
    public static final int A03 = 0;
    public static final ConcurrentHashMap<Integer, Integer> A04 = null;
    public static final AtomicInteger A05 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A03(TextView r4) {
        if (r4 != null) goto L5;
    L6:
        return 0;
    L5:
        if (r4.getLayout() == null) goto L6;
        Layout r1 = r4.getLayout();
        int r0 = r1.getLineCount();
        if (r0 <= 0) goto L11;
        double r2 = r1.getEllipsisCount(r0 - 1);
        return (int) Math.ceil(r2 / (((double) r4.getText().length()) - r2));
    L11:
        return 0;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Drawable A09(int r2, int r3, int r4, int r5) {
        if (Build.VERSION.SDK_INT < 21) goto L7;
        return new RippleDrawable(ColorStateList.valueOf(r3), A06(r2, r5), A07(r4, r5));
    L7:
        return A0A(r2, r3, r5);
    }

    public static String A0D(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 87);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0E() {
        A00 = new byte[]{-24, -26, -15, -15, -22, -9, -39, -2, -11, -22, 21, 30, 27, 21, 29, 17, 37, 33, 39, 36, 21, 23, 58, 61, 64, 72, 57, 70, 57, 56, 51, 55, 64, 61, 55, Utf8.REPLACEMENT_BYTE, 51, 56, 57, 64, 53, 77, 51, 65, 71, 46, 51, 57, 42, 55, 56, 57, 46, 57, 46, 38, 49, 33, 43, 23, 27, 42, 29, 25, 44, 33, 46, 29, 23, 25, 43, 23, 27, 44, 25, 23, 46, -22, -11, -24, -6, -28, -11, -25, -24, -25, -30, -7, -20, -25, -24, -14, -8, -26, -13, -8, -78, -8, -22, -9, -18, -21, -78, -14, -22, -23, -18, -6, -14, -52, -59, -64, -56, -52, -68, -96, -69, -33, -35, -49, -36, -51, -42, -45, -51, -43};
    }

    static {
        A01 = new String[]{"T9yeGAB86XK0vsZmNpfh4sIozppRZOgX", "Zi2TG3AXo50avc5D0Zq9wx", "JqBKj5K49VPZ3Gy9qBscEl", "4Ni4MdhmG8L", "r65r3", "RNCTQQIFlAbprT7c08Eivsd0jPtRWtbK", "BqjiC5lxzxq0feSMCCnGMnwMzT1DFPOJ", "3asmvLId1fZdr9gBLrqbDNcfpMudytXC"};
        A0E();
        A03 = AbstractC29962p.A01(-1, 0);
        A02 = AbstractC29962p.A01(-16777216, 115);
        A05 = new AtomicInteger(1);
        A04 = new ConcurrentHashMap();
    }

    public static int A00() {
    L2:
        AtomicInteger r3 = A05;
        int newValue = r3.get();
        int result = newValue + 1;
        if (result <= 16777215) goto L6;
        result = 1;
    L6:
        if (r3.compareAndSet(newValue, result) == false) goto L2;
        return newValue;
    }

    public static int A01(int r2) {
        return (int) TypedValue.applyDimension(2, r2, LD.A03);
    }

    public static int A02(int r2) {
        if (A0b(r2) == false) goto L7;
        return AbstractC29962p.A02(r2, -1, 0.4f);
    L7:
        return AbstractC29962p.A02(r2, -16777216, 0.2f);
    }

    public static int A04(TextView r3, int r4) {
        int lineHeightTitle = A03(r3);
        int lines = 0;
        int extraLinesRequired = r3.getLineHeight();
    L3:
        if (r4 <= extraLinesRequired) goto L6;
        if (lines >= lineHeightTitle) goto L6;
        lines = lines + 1;
        r4 = r4 - extraLinesRequired;
    L6:
        return lines;
    }

    public static Drawable A05(int r1, int r2) {
        return A08(r1, A02(r1), r2);
    }

    public static Drawable A06(int r2, int r3) {
        GradientDrawable r1 = new GradientDrawable();
        r1.setColor(r2);
        r1.setCornerRadius(r3);
        return r1;
    }

    public static Drawable A07(int r3, int r4) {
        float[] r2 = new float[8];
        Arrays.fill(r2, r4);
        ShapeDrawable r1 = new ShapeDrawable(new RoundRectShape(r2, null, null));
        r1.getPaint().setColor(r3);
        return r1;
    }

    public static Drawable A08(int r0, int r1, int r2) {
        return A09(r0, r1, r0, r2);
    }

    public static StateListDrawable A0A(int r3, int r4, int r5) {
        return A0B(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{r4, r3}, r5);
    }

    public static StateListDrawable A0B(int[][] r4, int[] r5, int r6) {
        StateListDrawable r3 = new StateListDrawable();
        int r2 = 0;
    L4:
        if (r2 >= r4.length) goto L6;
        GradientDrawable r1 = new GradientDrawable();
        r1.setColor(r5[r2]);
        r1.setCornerRadius(r6);
        r3.addState(r4[r2], r1);
        r2 = r2 + 1;
        goto L4
    L6:
        return r3;
    }

    public static TextView A0C(ViewGroup r3) {
        int r2 = 0;
    L3:
        int i = r3.getChildCount();
        if (r2 >= i) goto L13;
        View v = r3.getChildAt(r2);
        if ((v instanceof TextView) == true) goto L8;
        if ((v instanceof ViewGroup) == false) goto L12;
        A0C((ViewGroup) v);
    L12:
        r2 = r2 + 1;
        goto L3
    L8:
        return (TextView) v;
    L13:
        return null;
    }

    public static void A0F(int r13, View r14) {
        ScaleAnimation r2 = new ScaleAnimation(1.0f, 0.8f, 1.0f, 0.8f, 1, 0.5f, 1, 0.5f);
        r2.setDuration(r13 / 3);
        r2.setInterpolator(new AccelerateInterpolator());
        ScaleAnimation r4 = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        r4.setDuration((r13 / 3) * 2);
        r4.setInterpolator(new BounceInterpolator());
        r2.setAnimationListener(new C3669Uc(r14, r4));
        r14.startAnimation(r2);
    }

    public static void A0G(int r2, View r3) {
        Integer viewId = A04.get(Integer.valueOf(r2));
        if (viewId == null) goto L6;
        r3.setId(viewId.intValue());
        return;
    L6:
        A0K(r3);
    }

    public static void A0H(View r1) {
        A0N(r1, 8);
    }

    public static void A0I(View r1) {
        ViewParent r2 = r1.getParent();
        if (r2 != null) goto L5;
        return;
    L5:
        if ((r2 instanceof ViewGroup) == false) goto L9;
        A0T((ViewGroup) r2);
        return;
    }

    public static void A0J(View r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        ViewGroup parent = (ViewGroup) r1.getParent();
        if (parent == null) goto L8;
        parent.removeView(r1);
        return;
    }

    public static void A0K(View r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 17) goto L8;
        r2.setId(View.generateViewId());
        return;
    L8:
        r2.setId(A00());
    }

    public static void A0L(View r1) {
        A0N(r1, 0);
    }

    public static void A0M(View r2, int r3) {
        if (Build.VERSION.SDK_INT < 16) goto L6;
        r2.setBackground(new ColorDrawable(r3));
        return;
    L6:
        r2.setBackgroundDrawable(new ColorDrawable(r3));
    }

    public static void A0N(View r0, int r1) {
        if (r0 == null) goto L5;
        r0.setVisibility(r1);
        return;
    }

    public static void A0O(View r1, int r2, int r3) {
        A0S(r1, A08(r2, A02(r2), r3));
    }

    public static void A0P(View r3, int r4, int r5, int r6) {
        GradientDrawable r1 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{A03, A02});
        r1.setCornerRadius(r4);
        r1.setStroke(r5, r6);
        A0S(r3, r1);
    }

    public static void A0Q(View r1, int r2, int r3, int r4) {
        A0S(r1, A09(r2, A02(r2), r3, r4));
    }

    public static void A0R(View r3, Context r4) {
        GradientDrawable r1 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{A03, A02});
        r1.setCornerRadius(0.0f);
        A0S(r3, r1);
    }

    public static void A0S(View r2, Drawable r3) {
        if (Build.VERSION.SDK_INT < 16) goto L6;
        r2.setBackground(r3);
        return;
    L6:
        r2.setBackgroundDrawable(r3);
    }

    public static void A0T(ViewGroup r2) {
        if (Build.VERSION.SDK_INT <= 19) goto L6;
        A0U(r2, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        return;
    }

    public static void A0U(ViewGroup r2, int r3) {
        if (Build.VERSION.SDK_INT <= 19) goto L6;
        A0W(r2, new AutoTransition(), r3);
        return;
    }

    public static void A0V(ViewGroup r2, Transition r3) {
        if (Build.VERSION.SDK_INT <= 19) goto L6;
        A0W(r2, r3, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        return;
    }

    public static void A0W(ViewGroup r2, Transition r3, int r4) {
        r3.setDuration(r4);
        r3.setInterpolator(new AccelerateDecelerateInterpolator());
        TransitionManager.beginDelayedTransition(r2, r3);
    }

    public static void A0X(TextView r4, boolean r5, int r6) {
        if (r5 == true) goto L5;
        Typeface typeface = Typeface.SANS_SERIF;
        Typeface typeface2 = Typeface.create(typeface, 0);
    L7:
        r4.setTypeface(typeface2);
        r4.setTextSize(2, r6);
        return;
    L5:
        if (Build.VERSION.SDK_INT < 21) goto L9;
        typeface2 = Typeface.create(A0D(92, 17, 46), 0);
        goto L7
    L9:
        typeface2 = Typeface.create(Typeface.SANS_SERIF, 1);
        goto L7
    }

    public static void A0Y(Toast r1, String r2, int r3, int r4, int r5) {
        if (r1 != null) goto L4;
        return;
    L4:
        r1.setGravity(r3, r4, r5);
        TextView r6 = A0C((ViewGroup) r1.getView());
        if (r6 == null) goto L8;
        r6.setText(r2);
        r6.setGravity(17);
        return;
    }

    public static void A0Z(Map<String, String> r5, AbstractC3883b5 r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        String r3 = r6.A0P();
        switch(r3.hashCode()) {
            case -1364000502: goto L20;
            case 604727084: goto L11;
            default: goto L6;
        };
    L6:
        byte r4 = -1;
    L7:
        String[] r2 = A01;
        String r1 = r2[0];
        String r7 = r2[5];
        if (r1.charAt(21) != r7.charAt(21)) goto L10;
        String[] r8 = A01;
        r8[0] = "n4EWq8cbMgSrFIIPy3PtZs3ykG3gLNVv";
        r8[5] = "w61oSRwyzhyXZmY3tLRPvspfZwiCeo8H";
        String r0 = A0D(0, 10, 46);
        switch(r4) {
            case 0: goto L27;
            case 1: goto L26;
            default: goto L24;
        };
    L24:
        String r9 = r6.A0K();
        r5.put(A0D(109, 8, 0), r9);
        String r10 = String.valueOf(r6.A0l());
        r5.put(A0D(57, 21, 97), r10);
        String r11 = String.valueOf(r6.A0H());
        r5.put(A0D(22, 23, 125), r11);
        return;
    L26:
        r5.put(r0, AdPlacementType.REWARDED_VIDEO.name());
        goto L24
    L27:
        r5.put(r0, AdPlacementType.INTERSTITIAL.name());
        goto L24
    L10:
        throw new RuntimeException();
    L11:
        String[] r12 = A01;
        String r13 = r12[6];
        String r14 = r12[7];
        if (r13.charAt(11) == r14.charAt(11)) goto L16;
        A01[4] = "QpMMj";
        if (r3.equals(A0D(45, 12, 110)) == false) goto L6;
    L15:
        r4 = 0;
        goto L7
    L16:
        String[] r15 = A01;
        r15[0] = "RlCCOSKS3krO76Z8d8aans18JsIjD59L";
        r15[5] = "r3TWBb0uAOb49M7fooTivsHeogrthYcU";
        if (r3.equals(A0D(45, 8, 48)) == false) goto L6;
    L20:
        if (r3.equals(A0D(78, 14, 44)) == false) goto L6;
        r4 = 1;
        goto L7
    }

    public static void A0a(View... r3) {
        int r2 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r2) goto L5;
        A0J(r3[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public static boolean A0b(int r4) {
        if (AbstractC29962p.A00(r4) >= 0.5d) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A0c(EnumC29360g r5, Map<String, String> extraData) {
        String r4 = extraData.get(A0D(10, 12, 91));
        if (r4 == null) goto L15;
        String clickSource = A0D(117, 9, 19);
        if (clickSource.equals(r4) == true) goto L15;
        boolean r1 = true;
    L8:
        if (r5 == EnumC29360g.A07) goto L14;
        boolean r0 = true;
    L10:
        if (r1 == false) goto L13;
        if (r0 == false) goto L13;
        return true;
    L13:
        return false;
    L14:
        r0 = false;
    L15:
        r1 = false;
        goto L8
    }

    public static boolean A0d(C3780Yn r1, EnumC29360g r2) {
        if (r2 == EnumC29360g.A07) goto L5;
    L8:
        return false;
    L5:
        if (C3369Ih.A2N(r1) == false) goto L8;
        return true;
    }

    public static boolean A0e(C3780Yn r5, EnumC29360g r6, Map<String, String> extraData) {
        String r1 = extraData.get(A0D(57, 21, 97));
        if (r1 == null) goto L16;
        String creativeAsCtaExtras = Boolean.TRUE.toString();
        if (r1.equals(creativeAsCtaExtras) == false) goto L16;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L15;
        boolean hasCreativeAsCtaFlag = A0d(r5, r6);
        String[] r2 = A01;
        String r3 = r2[6];
        String r4 = r2[7];
        if (r3.charAt(11) == r4.charAt(11)) goto L18;
        String[] r7 = A01;
        r7[1] = "u8VsnBmPWVphPllKxtlQdK";
        r7[2] = "HE77zV2Ng27gpeh0j3drVs";
        if (hasCreativeAsCtaFlag == false) goto L13;
        return true;
    L13:
        if (A0c(r6, extraData) == false) goto L15;
        return true;
    L18:
        throw new RuntimeException();
    L15:
        return false;
    L16:
        r0 = false;
        goto L7
    }
}
