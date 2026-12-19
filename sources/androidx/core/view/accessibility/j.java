package androidx.core.view.accessibility;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RestrictTo;
import androidx.core.os.BuildCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class j {
    private static int d;
    private final AccessibilityNodeInfo a;

    @RestrictTo
    public int b;
    private int c;

    public static class a {
        public static final a A = null;
        public static final a B = null;
        public static final a C = null;
        public static final a D = null;
        public static final a E = null;
        public static final a F = null;

        @NonNull
        public static final a G = null;

        @NonNull
        public static final a H = null;

        @NonNull
        public static final a I = null;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        @NonNull
        public static final a f812J = null;
        public static final a K = null;
        public static final a L = null;
        public static final a M = null;
        public static final a N = null;
        public static final a O = null;

        @NonNull
        public static final a P = null;

        @NonNull
        public static final a Q = null;

        @NonNull
        public static final a R = null;

        @NonNull
        public static final a S = null;

        @NonNull
        public static final a T = null;

        @NonNull
        public static final a U = null;
        public static final a e = null;
        public static final a f = null;
        public static final a g = null;
        public static final a h = null;
        public static final a i = null;
        public static final a j = null;
        public static final a k = null;
        public static final a l = null;
        public static final a m = null;
        public static final a n = null;
        public static final a o = null;
        public static final a p = null;
        public static final a q = null;
        public static final a r = null;
        public static final a s = null;
        public static final a t = null;
        public static final a u = null;
        public static final a v = null;
        public static final a w = null;
        public static final a x = null;
        public static final a y = null;
        public static final a z = null;
        final Object a;
        private final int b;
        private final Class<? extends m.a> c;

        @RestrictTo
        protected final m d;

        static {
            AccessibilityNodeInfo.AccessibilityAction r4 = null;
            e = new a(1, null);
            f = new a(2, null);
            g = new a(4, null);
            h = new a(8, null);
            i = new a(16, null);
            j = new a(32, null);
            k = new a(64, null);
            l = new a(TJ.FLAG_FORCESSE3, null);
            m = new a(256, null, m.b.class);
            n = new a(512, null, m.b.class);
            o = new a(Segment.SHARE_MINIMUM, null, m.c.class);
            p = new a(2048, null, m.c.class);
            q = new a(4096, null);
            r = new a(Segment.SIZE, null);
            s = new a(16384, null);
            t = new a(32768, null);
            u = new a(65536, null);
            v = new a(131072, null, m.g.class);
            w = new a(262144, null);
            x = new a(524288, null);
            y = new a(1048576, null);
            z = new a(2097152, null, m.h.class);
            int r1 = Build.VERSION.SDK_INT;
            if (r1 < 23) goto L5;
            AccessibilityNodeInfo.AccessibilityAction r6 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN;
        L6:
            A = new a(r6, R.id.accessibilityActionShowOnScreen, null, null, null);
            if (r1 < 23) goto L9;
            AccessibilityNodeInfo.AccessibilityAction r12 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION;
        L10:
            B = new a(r12, R.id.accessibilityActionScrollToPosition, null, null, m.e.class);
            if (r1 < 23) goto L13;
            AccessibilityNodeInfo.AccessibilityAction r7 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP;
        L14:
            C = new a(r7, R.id.accessibilityActionScrollUp, null, null, null);
            if (r1 < 23) goto L17;
            AccessibilityNodeInfo.AccessibilityAction r13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT;
        L18:
            D = new a(r13, R.id.accessibilityActionScrollLeft, null, null, null);
            if (r1 < 23) goto L21;
            AccessibilityNodeInfo.AccessibilityAction r8 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN;
        L22:
            E = new a(r8, R.id.accessibilityActionScrollDown, null, null, null);
            if (r1 < 23) goto L25;
            AccessibilityNodeInfo.AccessibilityAction r14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT;
        L26:
            F = new a(r14, R.id.accessibilityActionScrollRight, null, null, null);
            if (r1 < 29) goto L29;
            AccessibilityNodeInfo.AccessibilityAction r9 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
        L30:
            G = new a(r9, R.id.accessibilityActionPageUp, null, null, null);
            if (r1 < 29) goto L33;
            AccessibilityNodeInfo.AccessibilityAction r15 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
        L34:
            H = new a(r15, R.id.accessibilityActionPageDown, null, null, null);
            if (r1 < 29) goto L37;
            AccessibilityNodeInfo.AccessibilityAction r10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
        L38:
            I = new a(r10, R.id.accessibilityActionPageLeft, null, null, null);
            if (r1 < 29) goto L41;
            AccessibilityNodeInfo.AccessibilityAction r16 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
        L42:
            f812J = new a(r16, R.id.accessibilityActionPageRight, null, null, null);
            if (r1 < 23) goto L45;
            AccessibilityNodeInfo.AccessibilityAction r11 = AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK;
        L46:
            K = new a(r11, R.id.accessibilityActionContextClick, null, null, null);
            if (r1 < 24) goto L49;
            AccessibilityNodeInfo.AccessibilityAction r17 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
        L50:
            L = new a(r17, R.id.accessibilityActionSetProgress, null, null, m.f.class);
            if (r1 < 26) goto L53;
            AccessibilityNodeInfo.AccessibilityAction r18 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
        L54:
            M = new a(r18, R.id.accessibilityActionMoveWindow, null, null, m.d.class);
            if (r1 < 28) goto L57;
            AccessibilityNodeInfo.AccessibilityAction r19 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
        L58:
            N = new a(r19, R.id.accessibilityActionShowTooltip, null, null, null);
            if (r1 < 28) goto L61;
            AccessibilityNodeInfo.AccessibilityAction r20 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
        L62:
            O = new a(r20, R.id.accessibilityActionHideTooltip, null, null, null);
            if (r1 < 30) goto L65;
            AccessibilityNodeInfo.AccessibilityAction r110 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
        L66:
            P = new a(r110, R.id.accessibilityActionPressAndHold, null, null, null);
            if (r1 < 30) goto L69;
            AccessibilityNodeInfo.AccessibilityAction r21 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
        L70:
            Q = new a(r21, R.id.accessibilityActionImeEnter, null, null, null);
            if (r1 < 32) goto L73;
            AccessibilityNodeInfo.AccessibilityAction r111 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
        L74:
            R = new a(r111, R.id.accessibilityActionDragStart, null, null, null);
            if (r1 < 32) goto L77;
            AccessibilityNodeInfo.AccessibilityAction r22 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
        L78:
            S = new a(r22, R.id.accessibilityActionDragDrop, null, null, null);
            if (r1 < 32) goto L81;
            AccessibilityNodeInfo.AccessibilityAction r112 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
        L82:
            T = new a(r112, R.id.accessibilityActionDragCancel, null, null, null);
            if (r1 < 33) goto L85;
            r4 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
        L85:
            U = new a(r4, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            return;
        L81:
            r112 = null;
            goto L82
        L77:
            r22 = null;
            goto L78
        L73:
            r111 = null;
            goto L74
        L69:
            r21 = null;
            goto L70
        L65:
            r110 = null;
            goto L66
        L61:
            r20 = null;
            goto L62
        L57:
            r19 = null;
            goto L58
        L53:
            r18 = null;
            goto L54
        L49:
            r17 = null;
            goto L50
        L45:
            r11 = null;
            goto L46
        L41:
            r16 = null;
            goto L42
        L37:
            r10 = null;
            goto L38
        L33:
            r15 = null;
            goto L34
        L29:
            r9 = null;
            goto L30
        L25:
            r14 = null;
            goto L26
        L21:
            r8 = null;
            goto L22
        L17:
            r13 = null;
            goto L18
        L13:
            r7 = null;
            goto L14
        L9:
            r12 = null;
            goto L10
        L5:
            r6 = null;
            goto L6
        }

        public a(int r7, CharSequence r8) {
            this(null, r7, r8, null, null);
        }

        @RestrictTo
        public a(int r7, CharSequence r8, m r9) {
            this(null, r7, r8, r9, null);
        }

        private a(int r7, CharSequence r8, Class<? extends m.a> r9) {
            this(null, r7, r8, null, r9);
        }

        a(Object r7) {
            this(r7, 0, null, null, null);
        }

        a(Object r1, int r2, CharSequence r3, m r4, Class<? extends m.a> r5) {
            this.b = r2;
            this.d = r4;
            if (r1 != null) goto L5;
            r1 = new AccessibilityNodeInfo.AccessibilityAction(r2, r3);
        L5:
            this.a = r1;
            this.c = r5;
        }

        @RestrictTo
        public a a(CharSequence r8, m r9) {
            return new a(null, this.b, r8, r9, this.c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getLabel();
        }

        @RestrictTo
        public boolean d(View r5, Bundle r6) {
            if (this.d == null) goto L19;
            m.a r0 = null;
            Class<? extends m.a> r2 = this.c;
            if (r2 == null) goto L18;
            m.a r1 = r2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L11
            r1.a(r6);     // Catch: Exception -> L9
            r0 = r1;
        L9:
            e = e;
            r0 = r1;
        L12:
            Class<? extends m.a> r3 = this.c;
            if (r3 != null) goto L15;
            String r4 = "null";
        L16:
            Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + r4, e);
            goto L18
        L15:
            r4 = r3.getName();
        L11:
            e = e;
        L18:
            return this.d.perform(r5, r0);
        L19:
            return false;
        }

        public boolean equals(@Nullable Object r3) {
            if (r3 != null) goto L6;
            return false;
        L6:
            if ((r3 instanceof a) == true) goto L8;
            return false;
        L8:
            Object r1 = this.a;
            Object r4 = ((a) r3).a;
            if (r1 != null) goto L13;
            if (r4 == null) goto L15;
            return false;
        L15:
            return true;
        L13:
            if (r1.equals(r4) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            Object r0 = this.a;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.hashCode();
        }
    }

    public static class b {
        final Object a;

        b(Object r1) {
            this.a = r1;
        }

        public static b a(int r1, int r2, boolean r3) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(r1, r2, r3));
        }

        public static b b(int r1, int r2, boolean r3, int r4) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(r1, r2, r3, r4));
        }
    }

    public static class c {
        final Object a;

        c(Object r1) {
            this.a = r1;
        }

        public static c a(int r1, int r2, int r3, int r4, boolean r5, boolean r6) {
            return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(r1, r2, r3, r4, r5, r6));
        }
    }

    public static class d {
        final Object a;

        d(Object r1) {
            this.a = r1;
        }

        public static d a(int r1, float r2, float r3, float r4) {
            return new d(AccessibilityNodeInfo.RangeInfo.obtain(r1, r2, r3, r4));
        }
    }

    static {
    }

    private j(AccessibilityNodeInfo r2) {
        this.b = -1;
        this.c = -1;
        this.a = r2;
    }

    private boolean A() {
        return !h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int B(ClickableSpan r3, SparseArray<WeakReference<ClickableSpan>> r4) {
        if (r4 == null) goto L11;
        int r0 = 0;
    L5:
        if (r0 >= r4.size()) goto L11;
        if (r3.equals(r4.valueAt(r0).get()) == true) goto L9;
        r0 = r0 + 1;
        goto L5
    L9:
        return r4.keyAt(r0);
    L11:
        int r5 = d;
        d = r5 + 1;
        return r5;
    }

    public static j J0(@NonNull AccessibilityNodeInfo r1) {
        return new j(r1);
    }

    public static j P() {
        return J0(AccessibilityNodeInfo.obtain());
    }

    public static j Q(View r0) {
        return J0(AccessibilityNodeInfo.obtain(r0));
    }

    public static j R(j r0) {
        return J0(AccessibilityNodeInfo.obtain(r0.a));
    }

    private void V(View r5) {
        SparseArray<WeakReference<ClickableSpan>> r6 = w(r5);
        if (r6 == null) goto L14;
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r2 >= r6.size()) goto L12;
        if (r6.valueAt(r2).get() != null) goto L10;
        r0.add(Integer.valueOf(r2));
    L10:
        r2 = r2 + 1;
    L12:
        if (r1 >= r0.size()) goto L19;
        r6.remove(((Integer) r0.get(r1)).intValue());
        r1 = r1 + 1;
        goto L12
    L19:
        return;
    }

    private void X(int r6, boolean r7) {
        Bundle r0 = s();
        if (r0 == null) goto L10;
        int r3 = r0.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~r6);
        if (r7 == true) goto L8;
        r6 = 0;
    L8:
        r0.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", r6 | r3);
        return;
    }

    private void e(ClickableSpan r3, Spanned r4, int r5) {
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(r4.getSpanStart(r3)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(r4.getSpanEnd(r3)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(r4.getSpanFlags(r3)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(r5));
    }

    private void g() {
        this.a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List<Integer> h(String r3) {
        ArrayList<Integer> r0 = this.a.getExtras().getIntegerArrayList(r3);
        if (r0 != null) goto L6;
        ArrayList<Integer> r1 = new ArrayList();
        this.a.getExtras().putIntegerArrayList(r3, r1);
        return r1;
    L6:
        return r0;
    }

    private static String j(int r1) {
        if (r1 != 1) goto L5;
        return "ACTION_FOCUS";
    L5:
        if (r1 == 2) goto L90;
        switch(r1) {
            case 4: goto L88;
            case 8: goto L86;
            case 16: goto L84;
            case 32: goto L82;
            case 64: goto L80;
            case 128: goto L78;
            case 256: goto L76;
            case 512: goto L74;
            case 1024: goto L72;
            case 2048: goto L70;
            case 4096: goto L68;
            case 8192: goto L66;
            case 16384: goto L64;
            case 32768: goto L62;
            case 65536: goto L60;
            case 131072: goto L58;
            case 262144: goto L56;
            case 524288: goto L54;
            case 2097152: goto L52;
            case 16908354: goto L50;
            default: goto L7;
        };
    L7:
        switch(r1) {
            case 16908342: goto L48;
            case 16908343: goto L46;
            case 16908344: goto L44;
            case 16908345: goto L42;
            case 16908346: goto L40;
            case 16908347: goto L38;
            case 16908348: goto L36;
            case 16908349: goto L34;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 16908356: goto L32;
            case 16908357: goto L30;
            case 16908358: goto L28;
            case 16908359: goto L26;
            case 16908360: goto L24;
            case 16908361: goto L22;
            case 16908362: goto L20;
            default: goto L9;
        };
    L9:
        switch(r1) {
            case 16908372: goto L18;
            case 16908373: goto L16;
            case 16908374: goto L14;
            case 16908375: goto L12;
            default: goto L10;
        };
    L10:
        return "ACTION_UNKNOWN";
    L12:
        return "ACTION_DRAG_CANCEL";
    L14:
        return "ACTION_DRAG_DROP";
    L16:
        return "ACTION_DRAG_START";
    L18:
        return "ACTION_IME_ENTER";
    L20:
        return "ACTION_PRESS_AND_HOLD";
    L22:
        return "ACTION_PAGE_RIGHT";
    L24:
        return "ACTION_PAGE_LEFT";
    L26:
        return "ACTION_PAGE_DOWN";
    L28:
        return "ACTION_PAGE_UP";
    L30:
        return "ACTION_HIDE_TOOLTIP";
    L32:
        return "ACTION_SHOW_TOOLTIP";
    L34:
        return "ACTION_SET_PROGRESS";
    L36:
        return "ACTION_CONTEXT_CLICK";
    L38:
        return "ACTION_SCROLL_RIGHT";
    L40:
        return "ACTION_SCROLL_DOWN";
    L42:
        return "ACTION_SCROLL_LEFT";
    L44:
        return "ACTION_SCROLL_UP";
    L46:
        return "ACTION_SCROLL_TO_POSITION";
    L48:
        return "ACTION_SHOW_ON_SCREEN";
    L50:
        return "ACTION_MOVE_WINDOW";
    L52:
        return "ACTION_SET_TEXT";
    L54:
        return "ACTION_COLLAPSE";
    L56:
        return "ACTION_EXPAND";
    L58:
        return "ACTION_SET_SELECTION";
    L60:
        return "ACTION_CUT";
    L62:
        return "ACTION_PASTE";
    L64:
        return "ACTION_COPY";
    L66:
        return "ACTION_SCROLL_BACKWARD";
    L68:
        return "ACTION_SCROLL_FORWARD";
    L70:
        return "ACTION_PREVIOUS_HTML_ELEMENT";
    L72:
        return "ACTION_NEXT_HTML_ELEMENT";
    L74:
        return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
    L76:
        return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
    L78:
        return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
    L80:
        return "ACTION_ACCESSIBILITY_FOCUS";
    L82:
        return "ACTION_LONG_CLICK";
    L84:
        return "ACTION_CLICK";
    L86:
        return "ACTION_CLEAR_SELECTION";
    L88:
        return "ACTION_SELECT";
    L90:
        return "ACTION_CLEAR_FOCUS";
    }

    private boolean l(int r4) {
        Bundle r0 = s();
        if (r0 != null) goto L6;
        return false;
    L6:
        if ((r0.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & r4) != r4) goto L9;
        return true;
    L9:
        return false;
    }

    @RestrictTo
    public static ClickableSpan[] q(CharSequence r3) {
        if ((r3 instanceof Spanned) == true) goto L5;
        return null;
    L5:
        return (ClickableSpan[]) ((Spanned) r3).getSpans(0, r3.length(), ClickableSpan.class);
    }

    private SparseArray<WeakReference<ClickableSpan>> u(View r3) {
        SparseArray<WeakReference<ClickableSpan>> r0 = w(r3);
        if (r0 != null) goto L6;
        SparseArray<WeakReference<ClickableSpan>> r1 = new SparseArray();
        r3.setTag(com.live.party.R.id.tag_accessibility_clickable_spans, r1);
        return r1;
    L6:
        return r0;
    }

    private SparseArray<WeakReference<ClickableSpan>> w(View r2) {
        return (SparseArray) r2.getTag(com.live.party.R.id.tag_accessibility_clickable_spans);
    }

    public void A0(boolean r2) {
        this.a.setSelected(r2);
    }

    public void B0(boolean r3) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        h.a(this.a, r3);
        return;
    L5:
        X(4, r3);
    }

    public boolean C() {
        return this.a.isAccessibilityFocused();
    }

    public void C0(View r2) {
        this.c = -1;
        this.a.setSource(r2);
    }

    public boolean D() {
        return this.a.isCheckable();
    }

    public void D0(View r2, int r3) {
        this.c = r3;
        this.a.setSource(r2, r3);
    }

    public boolean E() {
        return this.a.isChecked();
    }

    public void E0(@Nullable CharSequence r3) {
        if (BuildCompat.b() == false) goto L5;
        g.a(this.a, r3);
        return;
    L5:
        this.a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", r3);
    }

    public boolean F() {
        return this.a.isClickable();
    }

    public void F0(CharSequence r2) {
        this.a.setText(r2);
    }

    public boolean G() {
        return this.a.isEnabled();
    }

    public void G0(View r3) {
        if (Build.VERSION.SDK_INT < 22) goto L6;
        e.a(this.a, r3);
        return;
    }

    public boolean H() {
        return this.a.isFocusable();
    }

    public void H0(boolean r2) {
        this.a.setVisibleToUser(r2);
    }

    public boolean I() {
        return this.a.isFocused();
    }

    public AccessibilityNodeInfo I0() {
        return this.a;
    }

    public boolean J() {
        return this.a.isLongClickable();
    }

    public boolean K() {
        return this.a.isPassword();
    }

    public boolean L() {
        return this.a.isScrollable();
    }

    public boolean M() {
        return this.a.isSelected();
    }

    public boolean N() {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return androidx.core.view.accessibility.c.a(this.a);
    L7:
        return l(4);
    }

    public boolean O() {
        return this.a.isVisibleToUser();
    }

    public boolean S(int r2, Bundle r3) {
        return this.a.performAction(r2, r3);
    }

    public void T() {
        this.a.recycle();
    }

    public boolean U(a r2) {
        return this.a.removeAction((AccessibilityNodeInfo.AccessibilityAction) r2.a);
    }

    public void W(boolean r2) {
        this.a.setAccessibilityFocused(r2);
    }

    @Deprecated
    public void Y(Rect r2) {
        this.a.setBoundsInParent(r2);
    }

    public void Z(Rect r2) {
        this.a.setBoundsInScreen(r2);
    }

    public void a(int r2) {
        this.a.addAction(r2);
    }

    public void a0(boolean r2) {
        this.a.setCanOpenPopup(r2);
    }

    public void b(a r2) {
        this.a.addAction((AccessibilityNodeInfo.AccessibilityAction) r2.a);
    }

    public void b0(boolean r2) {
        this.a.setCheckable(r2);
    }

    public void c(View r2) {
        this.a.addChild(r2);
    }

    public void c0(boolean r2) {
        this.a.setChecked(r2);
    }

    public void d(View r2, int r3) {
        this.a.addChild(r2, r3);
    }

    public void d0(CharSequence r2) {
        this.a.setClassName(r2);
    }

    public void e0(boolean r2) {
        this.a.setClickable(r2);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if ((r5 instanceof j) == true) goto L11;
        return false;
    L11:
        j r6 = (j) r5;
        AccessibilityNodeInfo r2 = this.a;
        if (r2 != null) goto L17;
        if (r6.a == null) goto L20;
        return false;
    L20:
        if (this.c == r6.c) goto L23;
        return false;
    L23:
        if (this.b == r6.b) goto L25;
        return false;
    L25:
        return true;
    L17:
        if (r2.equals(r6.a) == true) goto L20;
        return false;
    }

    @RestrictTo
    public void f(CharSequence r6, View r7) {
        if (Build.VERSION.SDK_INT >= 26) goto L12;
        g();
        V(r7);
        ClickableSpan[] r0 = q(r6);
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.length <= 0) goto L15;
        s().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", com.live.party.R.id.accessibility_action_clickable_span);
        SparseArray<WeakReference<ClickableSpan>> r8 = u(r7);
        int r1 = 0;
    L10:
        if (r1 >= r0.length) goto L16;
        int r2 = B(r0[r1], r8);
        r8.put(r2, new WeakReference(r0[r1]));
        e(r0[r1], (Spanned) r6, r2);
        r1 = r1 + 1;
        goto L10
    L16:
        return;
    L15:
        return;
    }

    public void f0(Object r2) {
        AccessibilityNodeInfo r0 = this.a;
        if (r2 != null) goto L5;
        AccessibilityNodeInfo.CollectionInfo r3 = null;
    L6:
        r0.setCollectionInfo(r3);
        return;
    L5:
        r3 = (AccessibilityNodeInfo.CollectionInfo) ((b) r2).a;
        goto L6
    }

    public void g0(Object r2) {
        AccessibilityNodeInfo r0 = this.a;
        if (r2 != null) goto L5;
        AccessibilityNodeInfo.CollectionItemInfo r3 = null;
    L6:
        r0.setCollectionItemInfo(r3);
        return;
    L5:
        r3 = (AccessibilityNodeInfo.CollectionItemInfo) ((c) r2).a;
        goto L6
    }

    public void h0(CharSequence r2) {
        this.a.setContentDescription(r2);
    }

    public int hashCode() {
        AccessibilityNodeInfo r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    public List<a> i() {
        List<AccessibilityNodeInfo.AccessibilityAction> r0 = this.a.getActionList();
        if (r0 == null) goto L9;
        ArrayList r1 = new ArrayList();
        int r2 = r0.size();
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L7;
        r1.add(new a(r0.get(r3)));
        r3 = r3 + 1;
        goto L5
    L7:
        return r1;
    L9:
        return Collections.emptyList();
    }

    public void i0(boolean r2) {
        this.a.setDismissable(r2);
    }

    public void j0(boolean r2) {
        this.a.setEnabled(r2);
    }

    @Deprecated
    public int k() {
        return this.a.getActions();
    }

    public void k0(CharSequence r2) {
        this.a.setError(r2);
    }

    public void l0(boolean r2) {
        this.a.setFocusable(r2);
    }

    @Deprecated
    public void m(Rect r2) {
        this.a.getBoundsInParent(r2);
    }

    public void m0(boolean r2) {
        this.a.setFocused(r2);
    }

    public void n(Rect r2) {
        this.a.getBoundsInScreen(r2);
    }

    public void n0(boolean r3) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        i.a(this.a, r3);
        return;
    L5:
        X(2, r3);
    }

    public int o() {
        return this.a.getChildCount();
    }

    public void o0(@Nullable CharSequence r3) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        androidx.core.view.accessibility.b.a(this.a, r3);
        return;
    L5:
        this.a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", r3);
    }

    public CharSequence p() {
        return this.a.getClassName();
    }

    public void p0(boolean r2) {
        this.a.setLongClickable(r2);
    }

    public void q0(int r2) {
        this.a.setMaxTextLength(r2);
    }

    public CharSequence r() {
        return this.a.getContentDescription();
    }

    public void r0(int r2) {
        this.a.setMovementGranularities(r2);
    }

    public Bundle s() {
        return this.a.getExtras();
    }

    public void s0(CharSequence r2) {
        this.a.setPackageName(r2);
    }

    public int t() {
        return this.a.getMovementGranularities();
    }

    public void t0(@Nullable CharSequence r3) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        f.a(this.a, r3);
        return;
    L5:
        this.a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", r3);
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(super.toString());
        Rect r1 = new Rect();
        m(r1);
        r0.append("; boundsInParent: " + r1);
        n(r1);
        r0.append("; boundsInScreen: " + r1);
        r0.append("; packageName: ");
        r0.append(v());
        r0.append("; className: ");
        r0.append(p());
        r0.append("; text: ");
        r0.append(x());
        r0.append("; contentDescription: ");
        r0.append(r());
        r0.append("; viewId: ");
        r0.append(z());
        r0.append("; uniqueId: ");
        r0.append(y());
        r0.append("; checkable: ");
        r0.append(D());
        r0.append("; checked: ");
        r0.append(E());
        r0.append("; focusable: ");
        r0.append(H());
        r0.append("; focused: ");
        r0.append(I());
        r0.append("; selected: ");
        r0.append(M());
        r0.append("; clickable: ");
        r0.append(F());
        r0.append("; longClickable: ");
        r0.append(J());
        r0.append("; enabled: ");
        r0.append(G());
        r0.append("; password: ");
        r0.append(K());
        r0.append("; scrollable: " + L());
        r0.append("; [");
        List<a> r2 = i();
        int r3 = 0;
    L4:
        if (r3 >= r2.size()) goto L14;
        a r4 = r2.get(r3);
        String r5 = j(r4.b());
        if (r5.equals("ACTION_UNKNOWN") == true) goto L8;
    L10:
        r0.append(r5);
        if (r3 == (r2.size() - 1)) goto L13;
        r0.append(", ");
    L13:
        r3 = r3 + 1;
        goto L4
    L8:
        if (r4.c() == null) goto L10;
        r5 = r4.c().toString();
        goto L10
    L14:
        r0.append("]");
        return r0.toString();
    }

    public void u0(View r2) {
        this.b = -1;
        this.a.setParent(r2);
    }

    public CharSequence v() {
        return this.a.getPackageName();
    }

    public void v0(View r2, int r3) {
        this.b = r3;
        this.a.setParent(r2, r3);
    }

    public void w0(d r2) {
        this.a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) r2.a);
    }

    public CharSequence x() {
        if (A() == false) goto L10;
        List<Integer> r0 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> r1 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> r2 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> r3 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        int r7 = 0;
        SpannableString r4 = new SpannableString(TextUtils.substring(this.a.getText(), 0, this.a.getText().length()));
    L6:
        if (r7 >= r0.size()) goto L8;
        r4.setSpan(new androidx.core.view.accessibility.a(r3.get(r7).intValue(), this, s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), r0.get(r7).intValue(), r1.get(r7).intValue(), r2.get(r7).intValue());
        r7 = r7 + 1;
        goto L6
    L8:
        return r4;
    L10:
        return this.a.getText();
    }

    public void x0(@Nullable CharSequence r3) {
        this.a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", r3);
    }

    @Nullable
    @OptIn
    public String y() {
        if (BuildCompat.d() == false) goto L7;
        return this.a.getUniqueId();
    L7:
        return this.a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void y0(boolean r3) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        androidx.core.view.accessibility.d.a(this.a, r3);
        return;
    L5:
        X(1, r3);
    }

    public String z() {
        return this.a.getViewIdResourceName();
    }

    public void z0(boolean r2) {
        this.a.setScrollable(r2);
    }
}
