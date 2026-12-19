package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.impl.a1;
import com.applovin.impl.v2;
import com.applovin.impl.yp;
import com.applovin.impl.z4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class j extends FrameLayout implements SubtitleView.a {
    private final com.applovin.exoplayer2.ui.a a;
    private final WebView b;
    private List c;
    private v2 d;
    private float f;
    private int g;
    private float h;

    class a extends WebView {
        final /* synthetic */ j a;

        a(j r1, Context r2, AttributeSet r3) {
            this.a = r1;
            super(r2, r3);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent r1) {
            super.onTouchEvent(r1);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Layout.Alignment.values().length];
            a = r0;
            r0[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public j(Context r2) {
        this(r2, null);
    }

    public j(Context r4, AttributeSet r5) {
        super(r4, r5);
        this.c = Collections.emptyList();
        this.d = v2.g;
        this.f = 0.0533f;
        this.g = 0;
        this.h = 0.08f;
        com.applovin.exoplayer2.ui.a r1 = new com.applovin.exoplayer2.ui.a(r4, r5);
        this.a = r1;
        a r2 = new a(this, r4, r5);
        this.b = r2;
        r2.setBackgroundColor(0);
        addView(r1);
        addView(r2);
    }

    private static int a(int r1) {
        if (r1 != 1) goto L5;
        return -50;
    L5:
        if (r1 == 2) goto L8;
        return 0;
    L8:
        return -100;
    }

    private String a(int r4, float r5) {
        float r6 = h.a(r4, r5, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (r6 != (-3.4028235E38f)) goto L7;
        return "unset";
    L7:
        return yp.a("%.2fpx", new Object[]{Float.valueOf(r6 / getContext().getResources().getDisplayMetrics().density)});
    }

    private static String a(Layout.Alignment r2) {
        if (r2 != null) goto L5;
        return "center";
    L5:
        int r3 = b.a[r2.ordinal()];
        if (r3 != 1) goto L8;
        return "start";
    L8:
        if (r3 == 2) goto L10;
        return "center";
    L10:
        return "end";
    }

    private static String a(v2 r4) {
        int r0 = r4.d;
        if (r0 == 1) goto L19;
        if (r0 == 2) goto L17;
        if (r0 == 3) goto L15;
        if (r0 == 4) goto L13;
        return "unset";
    L13:
        return yp.a("-0.05em -0.05em 0.15em %s", new Object[]{c.a(r4.e)});
    L15:
        return yp.a("0.06em 0.08em 0.15em %s", new Object[]{c.a(r4.e)});
    L17:
        return yp.a("0.1em 0.12em 0.15em %s", new Object[]{c.a(r4.e)});
    L19:
        return yp.a("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", new Object[]{c.a(r4.e)});
    }

    private static String a(z4 r4) {
        float r0 = r4.r;
        if (r0 == 0.0f) goto L12;
        int r5 = r4.q;
        if (r5 == 2) goto L9;
        if (r5 == 1) goto L9;
        String r6 = "skewX";
    L11:
        return yp.a("%s(%.2fdeg)", new Object[]{r6, Float.valueOf(r0)});
    L9:
        r6 = "skewY";
        goto L11
    L12:
        return "";
    }

    private static String b(int r1) {
        if (r1 != 1) goto L5;
        return "vertical-rl";
    L5:
        if (r1 == 2) goto L8;
        return "horizontal-tb";
    L8:
        return "vertical-lr";
    }

    private void b() {
        j r0 = this;
        StringBuilder r1 = new StringBuilder();
        float r4 = 1.2f;
        char r9 = 0;
        int r2 = 1;
        r1.append(yp.a("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", new Object[]{c.a(r0.d.a), r0.a(r0.g, r0.f), Float.valueOf(1.2f), a(r0.d)}));
        HashMap r6 = new HashMap();
        r6.put(c.a("default_bg"), yp.a("background-color:%s;", new Object[]{c.a(r0.d.b)}));
        int r10 = 0;
    L4:
        if (r10 >= r0.c.size()) goto L65;
        z4 r11 = (z4) r0.c.get(r10);
        float r12 = r11.i;
        if (r12 == (-3.4028235E38f)) goto L8;
        float r13 = r12 * 100.0f;
    L9:
        int r15 = a(r11.j);
        float r7 = r11.f;
        if (r7 != (-3.4028235E38f)) goto L12;
        Object[] r8 = new Object[r2];
        r8[r9] = Float.valueOf((1.0f - r0.h) * 100.0f);
        String r3 = yp.a("%.2f%%", r8);
        int r14 = -100;
    L22:
        boolean r16 = false;
    L23:
        float r5 = r11.k;
        if (r5 == (-3.4028235E38f)) goto L26;
        Object[] r17 = new Object[r2];
        r17[r9] = Float.valueOf(r5 * 100.0f);
        String r18 = yp.a("%.2f%%", r17);
    L27:
        String r19 = a(r11.b);
        String r110 = b(r11.q);
        String r20 = r0.a(r11.o, r11.p);
        if (r11.m == false) goto L30;
        int r21 = r11.n;
    L31:
        String r22 = c.a(r21);
        int r23 = r14;
        int r24 = r11.q;
        String r25 = "right";
        String r26 = "top";
        String r27 = "left";
        if (r24 != 1) goto L34;
        if (r16 == false) goto L42;
    L41:
        r25 = "left";
    L42:
        r27 = "top";
        int r111 = 2;
        r26 = r25;
    L43:
        if (r24 != r111) goto L45;
    L48:
        String r28 = "height";
        int r112 = r23;
        r23 = r15;
    L49:
        f.b r29 = f.a(r11.a, getContext().getResources().getDisplayMetrics().density);
        Iterator r113 = r6.keySet().iterator();
    L51:
        if (r113.hasNext() == false) goto L60;
        Iterator r210 = r113;
        String r114 = (String) r113.next();
        f.b r211 = r29;
        String r30 = (String) r6.put(r114, (String) r6.get(r114));
        if (r30 != null) goto L55;
    L58:
        boolean r31 = true;
    L59:
        a1.b(r31);
        r113 = r210;
        r29 = r211;
        goto L51
    L55:
        if (r30.equals(r6.get(r114)) == true) goto L58;
        r31 = false;
        goto L59
    L60:
        f.b r212 = r29;
        HashMap r213 = r6;
        r1.append(yp.a("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", new Object[]{Integer.valueOf(r10), r27, Float.valueOf(r13), r26, r3, r28, r18, r19, r110, r20, r22, Integer.valueOf(r112), Integer.valueOf(r23), a(r11)}));
        r1.append(yp.a("<span class='%s'>", new Object[]{"default_bg"}));
        Layout.Alignment r32 = r11.c;
        if (r32 == null) goto L63;
        r1.append(yp.a("<span style='display:inline-block; text-align:%s;'>", new Object[]{a(r32)}));
        r1.append(r212.a);
        r1.append("</span>");
    L64:
        r1.append("</span>");
        r1.append("</div>");
        r10 = r10 + 1;
        r0 = this;
        r6 = r213;
        r2 = 1;
        r4 = 1.2f;
        r9 = 0;
        goto L4
    L63:
        r1.append(r212.a);
        goto L64
    L45:
        if (r24 == 1) goto L48;
        r28 = "width";
        r112 = r15;
        goto L49
    L34:
        if (r24 == 2) goto L38;
        if (r16 == false) goto L37;
        r26 = "bottom";
    L37:
        r111 = 2;
        goto L43
    L38:
        if (r16 == false) goto L41;
    L30:
        r21 = r0.d.c;
        goto L31
    L26:
        r18 = "fit-content";
        goto L27
    L12:
        if (r11.g == r2) goto L18;
        Float r33 = Float.valueOf(r7 * 100.0f);
        Object[] r34 = new Object[r2];
        r34[r9] = r33;
        r3 = yp.a("%.2f%%", r34);
        if (r11.q != r2) goto L16;
        r14 = -a(r11.h);
        goto L22
    L16:
        r14 = a(r11.h);
        goto L22
    L18:
        if (r7 < 0.0f) goto L20;
        Float r35 = Float.valueOf(r7 * r4);
        Object[] r36 = new Object[r2];
        r36[r9] = r35;
        r3 = yp.a("%.2fem", r36);
        r14 = 0;
        goto L22
    L20:
        Float r37 = Float.valueOf(((-r7) - 1.0f) * r4);
        Object[] r38 = new Object[r2];
        r38[r9] = r37;
        r3 = yp.a("%.2fem", r38);
        r14 = 0;
        r16 = true;
        goto L23
    L8:
        r13 = 50.0f;
        goto L9
    L65:
        Map r214 = r6;
        r1.append("</div></body></html>");
        StringBuilder r39 = new StringBuilder();
        r39.append("<html><head><style>");
        Iterator r40 = r214.keySet().iterator();
    L67:
        if (r40.hasNext() == false) goto L69;
        String r41 = (String) r40.next();
        r39.append(r41);
        r39.append("{");
        r39.append((String) r214.get(r41));
        r39.append("}");
        goto L67
    L69:
        r39.append("</style></head>");
        r1.insert(0, r39.toString());
        this.b.loadData(Base64.encodeToString(r1.toString().getBytes(Charsets.UTF_8), 1), "text/html", "base64");
    }

    public void a() {
        this.b.destroy();
    }

    @Override // com.applovin.exoplayer2.ui.SubtitleView.a
    public void a(List r7, v2 r8, float r9, int r10, float r11) {
        this.d = r8;
        this.f = r9;
        this.g = r10;
        this.h = r11;
        ArrayList r1 = new ArrayList();
        ArrayList r0 = new ArrayList();
        int r2 = 0;
    L4:
        if (r2 >= r7.size()) goto L11;
        z4 r3 = (z4) r7.get(r2);
        if (r3.d == null) goto L8;
        r1.add(r3);
    L9:
        r2 = r2 + 1;
        goto L4
    L8:
        r0.add(r3);
        goto L9
    L11:
        if (this.c.isEmpty() == true) goto L13;
    L14:
        this.c = r0;
        b();
    L15:
        this.a.a(r1, r8, r9, r10, r11);
        invalidate();
        return;
    L13:
        if (r0.isEmpty() == true) goto L15;
        goto L14
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (r1 == true) goto L5;
        return;
    L5:
        if (this.c.isEmpty() == true) goto L9;
        b();
        return;
    }
}
