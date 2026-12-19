package androidx.constraintlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.h;
import com.google.android.gms.location.LocationRequest;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final int[] e = null;
    private static SparseIntArray f;
    private boolean a;
    private HashMap<String, ConstraintAttribute> b;
    private boolean c;
    private HashMap<Integer, a> d;

    public static class a {
        int a;
        public final d b;
        public final c c;
        public final C0033b d;
        public final e e;
        public HashMap<String, ConstraintAttribute> f;

        public a() {
            this.b = new d();
            this.c = new c();
            this.d = new C0033b();
            this.e = new e();
            this.f = new HashMap();
        }

        static /* synthetic */ void a(a r0, int r1, ConstraintLayout.LayoutParams r2) {
            r0.f(r1, r2);
        }

        static /* synthetic */ void b(a r0, ConstraintHelper r1, int r2, Constraints.LayoutParams r3) {
            r0.h(r1, r2, r3);
        }

        static /* synthetic */ void c(a r0, int r1, Constraints.LayoutParams r2) {
            r0.g(r1, r2);
        }

        private void f(int r2, ConstraintLayout.LayoutParams r3) {
            this.a = r2;
            C0033b r4 = this.d;
            r4.h = r3.d;
            r4.i = r3.e;
            r4.j = r3.f;
            r4.k = r3.g;
            r4.l = r3.h;
            r4.m = r3.i;
            r4.n = r3.j;
            r4.o = r3.k;
            r4.p = r3.l;
            r4.q = r3.p;
            r4.r = r3.q;
            r4.s = r3.r;
            r4.t = r3.s;
            r4.u = r3.z;
            r4.v = r3.A;
            r4.w = r3.B;
            r4.x = r3.m;
            r4.y = r3.n;
            r4.z = r3.o;
            r4.A = r3.Q;
            r4.B = r3.R;
            r4.C = r3.S;
            r4.g = r3.c;
            r4.e = r3.a;
            r4.f = r3.b;
            r4.c = ((ViewGroup.MarginLayoutParams) r3).width;
            r4.d = ((ViewGroup.MarginLayoutParams) r3).height;
            r4.D = ((ViewGroup.MarginLayoutParams) r3).leftMargin;
            r4.E = ((ViewGroup.MarginLayoutParams) r3).rightMargin;
            r4.F = ((ViewGroup.MarginLayoutParams) r3).topMargin;
            r4.G = ((ViewGroup.MarginLayoutParams) r3).bottomMargin;
            r4.P = r3.F;
            r4.Q = r3.E;
            r4.S = r3.H;
            r4.R = r3.G;
            r4.h0 = r3.T;
            r4.i0 = r3.U;
            r4.T = r3.I;
            r4.U = r3.f809J;
            r4.V = r3.M;
            r4.W = r3.N;
            r4.X = r3.K;
            r4.Y = r3.L;
            r4.Z = r3.O;
            r4.a0 = r3.P;
            r4.g0 = r3.V;
            r4.K = r3.u;
            r4.M = r3.w;
            r4.f810J = r3.t;
            r4.L = r3.v;
            r4.O = r3.x;
            r4.N = r3.y;
            r4.H = r3.getMarginEnd();
            C0033b r5 = this.d;
            r5.I = r3.getMarginStart();
        }

        private void g(int r2, Constraints.LayoutParams r3) {
            f(r2, r3);
            d r4 = this.b;
            r4.d = r3.p0;
            e r5 = this.e;
            r5.b = r3.s0;
            r5.c = r3.t0;
            r5.d = r3.u0;
            r5.e = r3.v0;
            r5.f = r3.w0;
            r5.g = r3.x0;
            r5.h = r3.y0;
            r5.i = r3.z0;
            r5.j = r3.A0;
            r5.k = r3.B0;
            r5.m = r3.r0;
            r5.l = r3.q0;
        }

        private void h(ConstraintHelper r1, int r2, Constraints.LayoutParams r3) {
            g(r2, r3);
            if ((r1 instanceof Barrier) == false) goto L6;
            C0033b r4 = this.d;
            r4.d0 = 1;
            Barrier r5 = (Barrier) r1;
            r4.b0 = r5.getType();
            C0033b r6 = this.d;
            r6.e0 = r5.getReferencedIds();
            C0033b r7 = this.d;
            r7.c0 = r5.getMargin();
            return;
        }

        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return e();
        }

        public void d(ConstraintLayout.LayoutParams r3) {
            C0033b r0 = this.d;
            r3.d = r0.h;
            r3.e = r0.i;
            r3.f = r0.j;
            r3.g = r0.k;
            r3.h = r0.l;
            r3.i = r0.m;
            r3.j = r0.n;
            r3.k = r0.o;
            r3.l = r0.p;
            r3.p = r0.q;
            r3.q = r0.r;
            r3.r = r0.s;
            r3.s = r0.t;
            ((ViewGroup.MarginLayoutParams) r3).leftMargin = r0.D;
            ((ViewGroup.MarginLayoutParams) r3).rightMargin = r0.E;
            ((ViewGroup.MarginLayoutParams) r3).topMargin = r0.F;
            ((ViewGroup.MarginLayoutParams) r3).bottomMargin = r0.G;
            r3.x = r0.O;
            r3.y = r0.N;
            r3.u = r0.K;
            r3.w = r0.M;
            r3.z = r0.u;
            r3.A = r0.v;
            r3.m = r0.x;
            r3.n = r0.y;
            r3.o = r0.z;
            r3.B = r0.w;
            r3.Q = r0.A;
            r3.R = r0.B;
            r3.F = r0.P;
            r3.E = r0.Q;
            r3.H = r0.S;
            r3.G = r0.R;
            r3.T = r0.h0;
            r3.U = r0.i0;
            r3.I = r0.T;
            r3.f809J = r0.U;
            r3.M = r0.V;
            r3.N = r0.W;
            r3.K = r0.X;
            r3.L = r0.Y;
            r3.O = r0.Z;
            r3.P = r0.a0;
            r3.S = r0.C;
            r3.c = r0.g;
            r3.a = r0.e;
            r3.b = r0.f;
            ((ViewGroup.MarginLayoutParams) r3).width = r0.c;
            ((ViewGroup.MarginLayoutParams) r3).height = r0.d;
            String r1 = r0.g0;
            if (r1 == null) goto L5;
            r3.V = r1;
        L5:
            r3.setMarginStart(r0.I);
            r3.setMarginEnd(this.d.H);
            r3.c();
        }

        public a e() {
            a r0 = new a();
            r0.d.a(this.d);
            r0.c.a(this.c);
            r0.b.a(this.b);
            r0.e.a(this.e);
            r0.a = this.a;
            return r0;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    public static class C0033b {
        private static SparseIntArray k0;
        public int A;
        public int B;
        public int C;
        public int D;
        public int E;
        public int F;
        public int G;
        public int H;
        public int I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f810J;
        public int K;
        public int L;
        public int M;
        public int N;
        public int O;
        public float P;
        public float Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public int V;
        public int W;
        public int X;
        public int Y;
        public float Z;
        public boolean a;
        public float a0;
        public boolean b;
        public int b0;
        public int c;
        public int c0;
        public int d;
        public int d0;
        public int e;
        public int[] e0;
        public int f;
        public String f0;
        public float g;
        public String g0;
        public int h;
        public boolean h0;
        public int i;
        public boolean i0;
        public int j;
        public boolean j0;
        public int k;
        public int l;
        public int m;
        public int n;
        public int o;
        public int p;
        public int q;
        public int r;
        public int s;
        public int t;
        public float u;
        public float v;
        public String w;
        public int x;
        public int y;
        public float z;

        static {
            SparseIntArray r0 = new SparseIntArray();
            k0 = r0;
            r0.append(39, 24);
            k0.append(40, 25);
            k0.append(42, 28);
            k0.append(43, 29);
            k0.append(48, 35);
            k0.append(47, 34);
            k0.append(21, 4);
            k0.append(20, 3);
            k0.append(18, 1);
            k0.append(56, 6);
            k0.append(57, 7);
            k0.append(28, 17);
            k0.append(29, 18);
            k0.append(30, 19);
            k0.append(0, 26);
            k0.append(44, 31);
            k0.append(45, 32);
            k0.append(27, 10);
            k0.append(26, 9);
            k0.append(60, 13);
            k0.append(63, 16);
            k0.append(61, 14);
            k0.append(58, 11);
            k0.append(62, 15);
            k0.append(59, 12);
            k0.append(51, 38);
            k0.append(37, 37);
            k0.append(36, 39);
            k0.append(50, 40);
            k0.append(35, 20);
            k0.append(49, 36);
            k0.append(25, 5);
            k0.append(38, 76);
            k0.append(46, 76);
            k0.append(41, 76);
            k0.append(19, 76);
            k0.append(17, 76);
            k0.append(3, 23);
            k0.append(5, 27);
            k0.append(7, 30);
            k0.append(8, 8);
            k0.append(4, 33);
            k0.append(6, 2);
            k0.append(1, 22);
            k0.append(2, 21);
            k0.append(22, 61);
            k0.append(24, 62);
            k0.append(23, 63);
            k0.append(55, 69);
            k0.append(34, 70);
            k0.append(12, 71);
            k0.append(10, 72);
            k0.append(11, 73);
            k0.append(13, 74);
            k0.append(9, 75);
        }

        public C0033b() {
            this.e = -1;
            this.f = -1;
            this.g = -1.0f;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = 0.5f;
            this.v = 0.5f;
            this.x = -1;
            this.A = -1;
            this.B = -1;
            this.C = -1;
            this.D = -1;
            this.E = -1;
            this.F = -1;
            this.G = -1;
            this.H = -1;
            this.I = -1;
            this.f810J = -1;
            this.K = -1;
            this.L = -1;
            this.M = -1;
            this.N = -1;
            this.O = -1;
            this.P = -1.0f;
            this.Q = -1.0f;
            this.V = -1;
            this.W = -1;
            this.X = -1;
            this.Y = -1;
            this.Z = 1.0f;
            this.a0 = 1.0f;
            this.b0 = -1;
            this.d0 = -1;
            this.j0 = true;
        }

        public void a(C0033b r3) {
            this.a = r3.a;
            this.c = r3.c;
            this.b = r3.b;
            this.d = r3.d;
            this.e = r3.e;
            this.f = r3.f;
            this.g = r3.g;
            this.h = r3.h;
            this.i = r3.i;
            this.j = r3.j;
            this.k = r3.k;
            this.l = r3.l;
            this.m = r3.m;
            this.n = r3.n;
            this.o = r3.o;
            this.p = r3.p;
            this.q = r3.q;
            this.r = r3.r;
            this.s = r3.s;
            this.t = r3.t;
            this.u = r3.u;
            this.v = r3.v;
            this.w = r3.w;
            this.x = r3.x;
            this.y = r3.y;
            this.z = r3.z;
            this.A = r3.A;
            this.B = r3.B;
            this.C = r3.C;
            this.D = r3.D;
            this.E = r3.E;
            this.F = r3.F;
            this.G = r3.G;
            this.H = r3.H;
            this.I = r3.I;
            this.f810J = r3.f810J;
            this.K = r3.K;
            this.L = r3.L;
            this.M = r3.M;
            this.N = r3.N;
            this.O = r3.O;
            this.P = r3.P;
            this.Q = r3.Q;
            this.R = r3.R;
            this.S = r3.S;
            this.T = r3.T;
            this.U = r3.U;
            this.V = r3.V;
            this.W = r3.W;
            this.X = r3.X;
            this.Y = r3.Y;
            this.Z = r3.Z;
            this.a0 = r3.a0;
            this.b0 = r3.b0;
            this.c0 = r3.c0;
            this.d0 = r3.d0;
            this.g0 = r3.g0;
            int[] r0 = r3.e0;
            if (r0 == null) goto L5;
            this.e0 = Arrays.copyOf(r0, r0.length);
        L6:
            this.f0 = r3.f0;
            this.h0 = r3.h0;
            this.i0 = r3.i0;
            this.j0 = r3.j0;
            return;
        L5:
            this.e0 = null;
            goto L6
        }

        void b(Context r7, AttributeSet r8) {
            TypedArray r9 = r7.obtainStyledAttributes(r8, new int[]{R.attr.orientation, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.layout_marginStart, R.attr.layout_marginEnd, com.live.party.R.attr.barrierAllowsGoneWidgets, com.live.party.R.attr.barrierDirection, com.live.party.R.attr.barrierMargin, com.live.party.R.attr.chainUseRtl, com.live.party.R.attr.constraint_referenced_ids, com.live.party.R.attr.constraint_referenced_tags, com.live.party.R.attr.layout_constrainedHeight, com.live.party.R.attr.layout_constrainedWidth, com.live.party.R.attr.layout_constraintBaseline_creator, com.live.party.R.attr.layout_constraintBaseline_toBaselineOf, com.live.party.R.attr.layout_constraintBottom_creator, com.live.party.R.attr.layout_constraintBottom_toBottomOf, com.live.party.R.attr.layout_constraintBottom_toTopOf, com.live.party.R.attr.layout_constraintCircle, com.live.party.R.attr.layout_constraintCircleAngle, com.live.party.R.attr.layout_constraintCircleRadius, com.live.party.R.attr.layout_constraintDimensionRatio, com.live.party.R.attr.layout_constraintEnd_toEndOf, com.live.party.R.attr.layout_constraintEnd_toStartOf, com.live.party.R.attr.layout_constraintGuide_begin, com.live.party.R.attr.layout_constraintGuide_end, com.live.party.R.attr.layout_constraintGuide_percent, com.live.party.R.attr.layout_constraintHeight_default, com.live.party.R.attr.layout_constraintHeight_max, com.live.party.R.attr.layout_constraintHeight_min, com.live.party.R.attr.layout_constraintHeight_percent, com.live.party.R.attr.layout_constraintHorizontal_bias, com.live.party.R.attr.layout_constraintHorizontal_chainStyle, com.live.party.R.attr.layout_constraintHorizontal_weight, com.live.party.R.attr.layout_constraintLeft_creator, com.live.party.R.attr.layout_constraintLeft_toLeftOf, com.live.party.R.attr.layout_constraintLeft_toRightOf, com.live.party.R.attr.layout_constraintRight_creator, com.live.party.R.attr.layout_constraintRight_toLeftOf, com.live.party.R.attr.layout_constraintRight_toRightOf, com.live.party.R.attr.layout_constraintStart_toEndOf, com.live.party.R.attr.layout_constraintStart_toStartOf, com.live.party.R.attr.layout_constraintTop_creator, com.live.party.R.attr.layout_constraintTop_toBottomOf, com.live.party.R.attr.layout_constraintTop_toTopOf, com.live.party.R.attr.layout_constraintVertical_bias, com.live.party.R.attr.layout_constraintVertical_chainStyle, com.live.party.R.attr.layout_constraintVertical_weight, com.live.party.R.attr.layout_constraintWidth_default, com.live.party.R.attr.layout_constraintWidth_max, com.live.party.R.attr.layout_constraintWidth_min, com.live.party.R.attr.layout_constraintWidth_percent, com.live.party.R.attr.layout_editor_absoluteX, com.live.party.R.attr.layout_editor_absoluteY, com.live.party.R.attr.layout_goneMarginBottom, com.live.party.R.attr.layout_goneMarginEnd, com.live.party.R.attr.layout_goneMarginLeft, com.live.party.R.attr.layout_goneMarginRight, com.live.party.R.attr.layout_goneMarginStart, com.live.party.R.attr.layout_goneMarginTop, com.live.party.R.attr.maxHeight, com.live.party.R.attr.maxWidth, com.live.party.R.attr.minHeight, com.live.party.R.attr.minWidth});
            this.b = true;
            int r10 = r9.getIndexCount();
            int r0 = 0;
        L3:
            if (r0 >= r10) goto L76;
            int r1 = r9.getIndex(r0);
            int r2 = k0.get(r1);
            if (r2 != 80) goto L7;
            this.h0 = r9.getBoolean(r1, this.h0);
        L75:
            r0 = r0 + 1;
            goto L3
        L7:
            if (r2 == 81) goto L73;
            switch(r2) {
                case 1: goto L72;
                case 2: goto L71;
                case 3: goto L70;
                case 4: goto L69;
                case 5: goto L68;
                case 6: goto L67;
                case 7: goto L66;
                case 8: goto L65;
                case 9: goto L64;
                case 10: goto L63;
                case 11: goto L62;
                case 12: goto L61;
                case 13: goto L60;
                case 14: goto L59;
                case 15: goto L58;
                case 16: goto L57;
                case 17: goto L56;
                case 18: goto L55;
                case 19: goto L54;
                case 20: goto L53;
                case 21: goto L52;
                case 22: goto L51;
                case 23: goto L50;
                case 24: goto L49;
                case 25: goto L48;
                case 26: goto L47;
                case 27: goto L46;
                case 28: goto L45;
                case 29: goto L44;
                case 30: goto L43;
                case 31: goto L42;
                case 32: goto L41;
                case 33: goto L40;
                case 34: goto L39;
                case 35: goto L38;
                case 36: goto L37;
                case 37: goto L36;
                case 38: goto L35;
                case 39: goto L34;
                case 40: goto L33;
                default: goto L9;
            };
        L9:
            switch(r2) {
                case 54: goto L32;
                case 55: goto L31;
                case 56: goto L30;
                case 57: goto L29;
                case 58: goto L28;
                case 59: goto L27;
                default: goto L10;
            };
        L10:
            switch(r2) {
                case 61: goto L26;
                case 62: goto L25;
                case 63: goto L24;
                default: goto L12;
            };
        L24:
            this.z = r9.getFloat(r1, this.z);
            goto L75
        L25:
            this.y = r9.getDimensionPixelSize(r1, this.y);
            goto L75
        L26:
            this.x = b.a(r9, r1, this.x);
            goto L75
        L12:
            switch(r2) {
                case 69: goto L23;
                case 70: goto L22;
                case 71: goto L21;
                case 72: goto L20;
                case 73: goto L19;
                case 74: goto L18;
                case 75: goto L17;
                case 76: goto L16;
                case 77: goto L15;
                default: goto L13;
            };
        L13:
            StringBuilder r3 = new StringBuilder();
            String r4 = "Unknown attribute 0x";
        L14:
            r3.append(r4);
            r3.append(Integer.toHexString(r1));
            r3.append("   ");
            r3.append(k0.get(r1));
            Log.w("ConstraintSet", r3.toString());
            goto L75
        L15:
            this.g0 = r9.getString(r1);
            goto L75
        L16:
            r3 = new StringBuilder();
            r4 = "unused attribute 0x";
            goto L14
        L17:
            this.j0 = r9.getBoolean(r1, this.j0);
            goto L75
        L18:
            this.f0 = r9.getString(r1);
            goto L75
        L19:
            this.c0 = r9.getDimensionPixelSize(r1, this.c0);
            goto L75
        L20:
            this.b0 = r9.getInt(r1, this.b0);
            goto L75
        L21:
            Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
            goto L75
        L22:
            this.a0 = r9.getFloat(r1, 1.0f);
            goto L75
        L23:
            this.Z = r9.getFloat(r1, 1.0f);
            goto L75
        L27:
            this.Y = r9.getDimensionPixelSize(r1, this.Y);
            goto L75
        L28:
            this.X = r9.getDimensionPixelSize(r1, this.X);
            goto L75
        L29:
            this.W = r9.getDimensionPixelSize(r1, this.W);
            goto L75
        L30:
            this.V = r9.getDimensionPixelSize(r1, this.V);
            goto L75
        L31:
            this.U = r9.getInt(r1, this.U);
            goto L75
        L32:
            this.T = r9.getInt(r1, this.T);
            goto L75
        L33:
            this.S = r9.getInt(r1, this.S);
            goto L75
        L34:
            this.R = r9.getInt(r1, this.R);
            goto L75
        L35:
            this.P = r9.getFloat(r1, this.P);
            goto L75
        L36:
            this.Q = r9.getFloat(r1, this.Q);
            goto L75
        L37:
            this.v = r9.getFloat(r1, this.v);
            goto L75
        L38:
            this.l = b.a(r9, r1, this.l);
            goto L75
        L39:
            this.m = b.a(r9, r1, this.m);
            goto L75
        L40:
            this.F = r9.getDimensionPixelSize(r1, this.F);
            goto L75
        L41:
            this.r = b.a(r9, r1, this.r);
            goto L75
        L42:
            this.q = b.a(r9, r1, this.q);
            goto L75
        L43:
            this.I = r9.getDimensionPixelSize(r1, this.I);
            goto L75
        L44:
            this.k = b.a(r9, r1, this.k);
            goto L75
        L45:
            this.j = b.a(r9, r1, this.j);
            goto L75
        L46:
            this.E = r9.getDimensionPixelSize(r1, this.E);
            goto L75
        L47:
            this.C = r9.getInt(r1, this.C);
            goto L75
        L48:
            this.i = b.a(r9, r1, this.i);
            goto L75
        L49:
            this.h = b.a(r9, r1, this.h);
            goto L75
        L50:
            this.D = r9.getDimensionPixelSize(r1, this.D);
            goto L75
        L51:
            this.c = r9.getLayoutDimension(r1, this.c);
            goto L75
        L52:
            this.d = r9.getLayoutDimension(r1, this.d);
            goto L75
        L53:
            this.u = r9.getFloat(r1, this.u);
            goto L75
        L54:
            this.g = r9.getFloat(r1, this.g);
            goto L75
        L55:
            this.f = r9.getDimensionPixelOffset(r1, this.f);
            goto L75
        L56:
            this.e = r9.getDimensionPixelOffset(r1, this.e);
            goto L75
        L57:
            this.K = r9.getDimensionPixelSize(r1, this.K);
            goto L75
        L58:
            this.O = r9.getDimensionPixelSize(r1, this.O);
            goto L75
        L59:
            this.L = r9.getDimensionPixelSize(r1, this.L);
            goto L75
        L60:
            this.f810J = r9.getDimensionPixelSize(r1, this.f810J);
            goto L75
        L61:
            this.N = r9.getDimensionPixelSize(r1, this.N);
            goto L75
        L62:
            this.M = r9.getDimensionPixelSize(r1, this.M);
            goto L75
        L63:
            this.s = b.a(r9, r1, this.s);
            goto L75
        L64:
            this.t = b.a(r9, r1, this.t);
            goto L75
        L65:
            this.H = r9.getDimensionPixelSize(r1, this.H);
            goto L75
        L66:
            this.B = r9.getDimensionPixelOffset(r1, this.B);
            goto L75
        L67:
            this.A = r9.getDimensionPixelOffset(r1, this.A);
            goto L75
        L68:
            this.w = r9.getString(r1);
            goto L75
        L69:
            this.n = b.a(r9, r1, this.n);
            goto L75
        L70:
            this.o = b.a(r9, r1, this.o);
            goto L75
        L71:
            this.G = r9.getDimensionPixelSize(r1, this.G);
            goto L75
        L72:
            this.p = b.a(r9, r1, this.p);
            goto L75
        L73:
            this.i0 = r9.getBoolean(r1, this.i0);
            goto L75
        L76:
            r9.recycle();
        }
    }

    public static class c {
        private static SparseIntArray h;
        public boolean a;
        public int b;
        public String c;
        public int d;
        public int e;
        public float f;
        public float g;

        static {
            SparseIntArray r0 = new SparseIntArray();
            h = r0;
            r0.append(2, 1);
            h.append(4, 2);
            h.append(5, 3);
            h.append(1, 4);
            h.append(0, 5);
            h.append(3, 6);
        }

        public c() {
            this.b = -1;
            this.d = -1;
            this.f = Float.NaN;
            this.g = Float.NaN;
        }

        public void a(c r2) {
            this.a = r2.a;
            this.b = r2.b;
            this.c = r2.c;
            this.d = r2.d;
            this.e = r2.e;
            this.g = r2.g;
            this.f = r2.f;
        }

        void b(Context r6, AttributeSet r7) {
            TypedArray r8 = r6.obtainStyledAttributes(r7, new int[]{com.live.party.R.attr.animate_relativeTo, com.live.party.R.attr.drawPath, com.live.party.R.attr.motionPathRotate, com.live.party.R.attr.motionStagger, com.live.party.R.attr.pathMotionArc, com.live.party.R.attr.transitionEasing});
            this.a = true;
            int r9 = r8.getIndexCount();
            int r1 = 0;
        L3:
            if (r1 >= r9) goto L18;
            int r2 = r8.getIndex(r1);
            switch(h.get(r2)) {
                case 1: goto L16;
                case 2: goto L15;
                case 3: goto L11;
                case 4: goto L9;
                case 5: goto L8;
                case 6: goto L7;
                default: goto L17;
            };
        L7:
            this.f = r8.getFloat(r2, this.f);
            goto L17
        L8:
            this.b = b.a(r8, r2, this.b);
            goto L17
        L9:
            this.e = r8.getInt(r2, 0);
            goto L17
        L15:
            this.d = r8.getInt(r2, this.d);
            goto L17
        L16:
            this.g = r8.getFloat(r2, this.g);
            goto L17
        L11:
            if (r8.peekValue(r2).type != 3) goto L13;
            String r3 = r8.getString(r2);
        L14:
            this.c = r3;
            goto L17
        L13:
            r3 = androidx.constraintlayout.motion.utils.c.c[r8.getInteger(r2, 0)];
        L17:
            r1 = r1 + 1;
            goto L3
        L18:
            r8.recycle();
        }
    }

    public static class d {
        public boolean a;
        public int b;
        public int c;
        public float d;
        public float e;

        public d() {
            this.d = 1.0f;
            this.e = Float.NaN;
        }

        public void a(d r2) {
            this.a = r2.a;
            this.b = r2.b;
            this.d = r2.d;
            this.e = r2.e;
            this.c = r2.c;
        }

        void b(Context r5, AttributeSet r6) {
            TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.visibility, R.attr.alpha, com.live.party.R.attr.layout_constraintTag, com.live.party.R.attr.motionProgress, com.live.party.R.attr.visibilityMode});
            this.a = true;
            int r0 = r7.getIndexCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L16;
            int r2 = r7.getIndex(r1);
            if (r2 != 1) goto L7;
            this.d = r7.getFloat(r2, this.d);
        L15:
            r1 = r1 + 1;
            goto L3
        L7:
            if (r2 != 0) goto L10;
            this.b = r7.getInt(r2, this.b);
            this.b = b.b()[this.b];
            goto L15
        L10:
            if (r2 != 4) goto L13;
            this.c = r7.getInt(r2, this.c);
            goto L15
        L13:
            if (r2 != 3) goto L15;
            this.e = r7.getFloat(r2, this.e);
            goto L15
        L16:
            r7.recycle();
        }
    }

    public static class e {
        private static SparseIntArray n;
        public boolean a;
        public float b;
        public float c;
        public float d;
        public float e;
        public float f;
        public float g;
        public float h;
        public float i;
        public float j;
        public float k;
        public boolean l;
        public float m;

        static {
            SparseIntArray r0 = new SparseIntArray();
            n = r0;
            r0.append(6, 1);
            n.append(7, 2);
            n.append(8, 3);
            n.append(4, 4);
            n.append(5, 5);
            n.append(0, 6);
            n.append(1, 7);
            n.append(2, 8);
            n.append(3, 9);
            n.append(9, 10);
            n.append(10, 11);
        }

        public e() {
            this.e = 1.0f;
            this.f = 1.0f;
            this.g = Float.NaN;
            this.h = Float.NaN;
        }

        public void a(e r2) {
            this.a = r2.a;
            this.b = r2.b;
            this.c = r2.c;
            this.d = r2.d;
            this.e = r2.e;
            this.f = r2.f;
            this.g = r2.g;
            this.h = r2.h;
            this.i = r2.i;
            this.j = r2.j;
            this.k = r2.k;
            this.l = r2.l;
            this.m = r2.m;
        }

        void b(Context r5, AttributeSet r6) {
            TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.translationZ, R.attr.elevation});
            this.a = true;
            int r0 = r7.getIndexCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L19;
            int r2 = r7.getIndex(r1);
            switch(n.get(r2)) {
                case 1: goto L17;
                case 2: goto L16;
                case 3: goto L15;
                case 4: goto L14;
                case 5: goto L13;
                case 6: goto L12;
                case 7: goto L11;
                case 8: goto L10;
                case 9: goto L9;
                case 10: goto L8;
                case 11: goto L7;
                default: goto L18;
            };
        L7:
            this.l = true;
            this.m = r7.getDimension(r2, this.m);
            goto L18
        L8:
            this.k = r7.getDimension(r2, this.k);
            goto L18
        L9:
            this.j = r7.getDimension(r2, this.j);
            goto L18
        L10:
            this.i = r7.getDimension(r2, this.i);
            goto L18
        L11:
            this.h = r7.getDimension(r2, this.h);
            goto L18
        L12:
            this.g = r7.getDimension(r2, this.g);
            goto L18
        L13:
            this.f = r7.getFloat(r2, this.f);
            goto L18
        L14:
            this.e = r7.getFloat(r2, this.e);
            goto L18
        L15:
            this.d = r7.getFloat(r2, this.d);
            goto L18
        L16:
            this.c = r7.getFloat(r2, this.c);
            goto L18
        L17:
            this.b = r7.getFloat(r2, this.b);
        L18:
            r1 = r1 + 1;
            goto L3
        L19:
            r7.recycle();
        }
    }

    static {
        e = new int[]{0, 4, 8};
        SparseIntArray r1 = new SparseIntArray();
        f = r1;
        r1.append(77, 25);
        f.append(78, 26);
        f.append(80, 29);
        f.append(81, 30);
        f.append(87, 36);
        f.append(86, 35);
        f.append(59, 4);
        f.append(58, 3);
        f.append(56, 1);
        f.append(95, 6);
        f.append(96, 7);
        f.append(66, 17);
        f.append(67, 18);
        f.append(68, 19);
        f.append(0, 27);
        f.append(82, 32);
        f.append(83, 33);
        f.append(65, 10);
        f.append(64, 9);
        f.append(99, 13);
        f.append(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 16);
        f.append(100, 14);
        f.append(97, 11);
        f.append(101, 15);
        f.append(98, 12);
        f.append(90, 40);
        f.append(75, 39);
        f.append(74, 41);
        f.append(89, 42);
        f.append(73, 20);
        f.append(88, 37);
        f.append(63, 5);
        f.append(76, 82);
        f.append(85, 82);
        f.append(79, 82);
        f.append(57, 82);
        f.append(55, 82);
        f.append(5, 24);
        f.append(7, 28);
        f.append(23, 31);
        f.append(24, 8);
        f.append(6, 34);
        f.append(8, 2);
        f.append(3, 23);
        f.append(4, 21);
        f.append(2, 22);
        f.append(13, 43);
        f.append(26, 44);
        f.append(21, 45);
        f.append(22, 46);
        f.append(20, 60);
        f.append(18, 47);
        f.append(19, 48);
        f.append(14, 49);
        f.append(15, 50);
        f.append(16, 51);
        f.append(17, 52);
        f.append(25, 53);
        f.append(91, 54);
        f.append(69, 55);
        f.append(92, 56);
        f.append(70, 57);
        f.append(93, 58);
        f.append(71, 59);
        f.append(60, 61);
        f.append(62, 62);
        f.append(61, 63);
        f.append(27, 64);
        f.append(107, 65);
        f.append(34, 66);
        f.append(108, 67);
        f.append(LocationRequest.PRIORITY_LOW_POWER, 79);
        f.append(1, 38);
        f.append(103, 68);
        f.append(94, 69);
        f.append(72, 70);
        f.append(31, 71);
        f.append(29, 72);
        f.append(30, 73);
        f.append(32, 74);
        f.append(28, 75);
        f.append(LocationRequest.PRIORITY_NO_POWER, 76);
        f.append(84, 77);
        f.append(109, 78);
        f.append(54, 80);
        f.append(53, 81);
    }

    public b() {
        this.b = new HashMap();
        this.c = true;
        this.d = new HashMap();
    }

    private static int E(TypedArray r1, int r2, int r3) {
        int r4 = r1.getResourceId(r2, r3);
        if (r4 == (-1)) goto L5;
        return r4;
    L5:
        return r1.getInt(r2, -1);
    }

    private void F(Context r9, a r10, TypedArray r11) {
        int r12 = r11.getIndexCount();
        int r1 = 0;
    L3:
        if (r1 >= r12) goto L102;
        int r2 = r11.getIndex(r1);
        if (r2 == 1) goto L12;
        if (23 == r2) goto L12;
        if (24 == r2) goto L12;
        r10.c.a = true;
        r10.d.b = true;
        r10.b.a = true;
        r10.e.a = true;
    L12:
        switch(f.get(r2)) {
            case 1: goto L100;
            case 2: goto L99;
            case 3: goto L98;
            case 4: goto L97;
            case 5: goto L96;
            case 6: goto L95;
            case 7: goto L94;
            case 8: goto L93;
            case 9: goto L92;
            case 10: goto L91;
            case 11: goto L90;
            case 12: goto L89;
            case 13: goto L88;
            case 14: goto L87;
            case 15: goto L86;
            case 16: goto L85;
            case 17: goto L84;
            case 18: goto L83;
            case 19: goto L82;
            case 20: goto L81;
            case 21: goto L80;
            case 22: goto L79;
            case 23: goto L78;
            case 24: goto L77;
            case 25: goto L76;
            case 26: goto L75;
            case 27: goto L74;
            case 28: goto L73;
            case 29: goto L72;
            case 30: goto L71;
            case 31: goto L70;
            case 32: goto L69;
            case 33: goto L68;
            case 34: goto L67;
            case 35: goto L66;
            case 36: goto L65;
            case 37: goto L64;
            case 38: goto L63;
            case 39: goto L62;
            case 40: goto L61;
            case 41: goto L60;
            case 42: goto L59;
            case 43: goto L58;
            case 44: goto L57;
            case 45: goto L56;
            case 46: goto L55;
            case 47: goto L54;
            case 48: goto L53;
            case 49: goto L52;
            case 50: goto L51;
            case 51: goto L50;
            case 52: goto L49;
            case 53: goto L48;
            case 54: goto L47;
            case 55: goto L46;
            case 56: goto L45;
            case 57: goto L44;
            case 58: goto L43;
            case 59: goto L42;
            case 60: goto L41;
            case 61: goto L40;
            case 62: goto L39;
            case 63: goto L38;
            case 64: goto L37;
            case 65: goto L33;
            case 66: goto L31;
            case 67: goto L30;
            case 68: goto L29;
            case 69: goto L28;
            case 70: goto L27;
            case 71: goto L26;
            case 72: goto L25;
            case 73: goto L24;
            case 74: goto L23;
            case 75: goto L22;
            case 76: goto L21;
            case 77: goto L20;
            case 78: goto L19;
            case 79: goto L18;
            case 80: goto L17;
            case 81: goto L16;
            case 82: goto L14;
            default: goto L13;
        };
    L13:
        StringBuilder r3 = new StringBuilder();
        String r4 = "Unknown attribute 0x";
    L15:
        r3.append(r4);
        r3.append(Integer.toHexString(r2));
        r3.append("   ");
        r3.append(f.get(r2));
        Log.w("ConstraintSet", r3.toString());
    L101:
        r1 = r1 + 1;
        goto L3
    L14:
        r3 = new StringBuilder();
        r4 = "unused attribute 0x";
        goto L15
    L16:
        C0033b r5 = r10.d;
        r5.i0 = r11.getBoolean(r2, r5.i0);
        goto L101
    L17:
        C0033b r6 = r10.d;
        r6.h0 = r11.getBoolean(r2, r6.h0);
        goto L101
    L18:
        c r7 = r10.c;
        r7.f = r11.getFloat(r2, r7.f);
        goto L101
    L19:
        d r8 = r10.b;
        r8.c = r11.getInt(r2, r8.c);
        goto L101
    L20:
        C0033b r13 = r10.d;
        r13.g0 = r11.getString(r2);
        goto L101
    L21:
        c r14 = r10.c;
        r14.d = r11.getInt(r2, r14.d);
        goto L101
    L22:
        C0033b r15 = r10.d;
        r15.j0 = r11.getBoolean(r2, r15.j0);
        goto L101
    L23:
        C0033b r16 = r10.d;
        r16.f0 = r11.getString(r2);
        goto L101
    L24:
        C0033b r17 = r10.d;
        r17.c0 = r11.getDimensionPixelSize(r2, r17.c0);
        goto L101
    L25:
        C0033b r18 = r10.d;
        r18.b0 = r11.getInt(r2, r18.b0);
        goto L101
    L26:
        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
        goto L101
    L27:
        C0033b r19 = r10.d;
        r19.a0 = r11.getFloat(r2, 1.0f);
        goto L101
    L28:
        C0033b r20 = r10.d;
        r20.Z = r11.getFloat(r2, 1.0f);
        goto L101
    L29:
        d r21 = r10.b;
        r21.e = r11.getFloat(r2, r21.e);
        goto L101
    L30:
        c r22 = r10.c;
        r22.g = r11.getFloat(r2, r22.g);
        goto L101
    L31:
        c r23 = r10.c;
        r23.e = r11.getInt(r2, 0);
        goto L101
    L37:
        c r24 = r10.c;
        r24.b = E(r11, r2, r24.b);
        goto L101
    L38:
        C0033b r25 = r10.d;
        r25.z = r11.getFloat(r2, r25.z);
        goto L101
    L39:
        C0033b r26 = r10.d;
        r26.y = r11.getDimensionPixelSize(r2, r26.y);
        goto L101
    L40:
        C0033b r27 = r10.d;
        r27.x = E(r11, r2, r27.x);
        goto L101
    L41:
        e r28 = r10.e;
        r28.b = r11.getFloat(r2, r28.b);
        goto L101
    L42:
        C0033b r29 = r10.d;
        r29.Y = r11.getDimensionPixelSize(r2, r29.Y);
        goto L101
    L43:
        C0033b r30 = r10.d;
        r30.X = r11.getDimensionPixelSize(r2, r30.X);
        goto L101
    L44:
        C0033b r31 = r10.d;
        r31.W = r11.getDimensionPixelSize(r2, r31.W);
        goto L101
    L45:
        C0033b r32 = r10.d;
        r32.V = r11.getDimensionPixelSize(r2, r32.V);
        goto L101
    L46:
        C0033b r33 = r10.d;
        r33.U = r11.getInt(r2, r33.U);
        goto L101
    L47:
        C0033b r34 = r10.d;
        r34.T = r11.getInt(r2, r34.T);
        goto L101
    L48:
        e r35 = r10.e;
        r35.k = r11.getDimension(r2, r35.k);
        goto L101
    L49:
        e r36 = r10.e;
        r36.j = r11.getDimension(r2, r36.j);
        goto L101
    L50:
        e r37 = r10.e;
        r37.i = r11.getDimension(r2, r37.i);
        goto L101
    L51:
        e r38 = r10.e;
        r38.h = r11.getDimension(r2, r38.h);
        goto L101
    L52:
        e r39 = r10.e;
        r39.g = r11.getDimension(r2, r39.g);
        goto L101
    L53:
        e r40 = r10.e;
        r40.f = r11.getFloat(r2, r40.f);
        goto L101
    L54:
        e r41 = r10.e;
        r41.e = r11.getFloat(r2, r41.e);
        goto L101
    L55:
        e r42 = r10.e;
        r42.d = r11.getFloat(r2, r42.d);
        goto L101
    L56:
        e r43 = r10.e;
        r43.c = r11.getFloat(r2, r43.c);
        goto L101
    L57:
        e r44 = r10.e;
        r44.l = true;
        r44.m = r11.getDimension(r2, r44.m);
        goto L101
    L58:
        d r45 = r10.b;
        r45.d = r11.getFloat(r2, r45.d);
        goto L101
    L59:
        C0033b r46 = r10.d;
        r46.S = r11.getInt(r2, r46.S);
        goto L101
    L60:
        C0033b r47 = r10.d;
        r47.R = r11.getInt(r2, r47.R);
        goto L101
    L61:
        C0033b r48 = r10.d;
        r48.P = r11.getFloat(r2, r48.P);
        goto L101
    L62:
        C0033b r49 = r10.d;
        r49.Q = r11.getFloat(r2, r49.Q);
        goto L101
    L63:
        r10.a = r11.getResourceId(r2, r10.a);
        goto L101
    L64:
        C0033b r50 = r10.d;
        r50.v = r11.getFloat(r2, r50.v);
        goto L101
    L65:
        C0033b r51 = r10.d;
        r51.l = E(r11, r2, r51.l);
        goto L101
    L66:
        C0033b r52 = r10.d;
        r52.m = E(r11, r2, r52.m);
        goto L101
    L67:
        C0033b r53 = r10.d;
        r53.F = r11.getDimensionPixelSize(r2, r53.F);
        goto L101
    L68:
        C0033b r54 = r10.d;
        r54.r = E(r11, r2, r54.r);
        goto L101
    L69:
        C0033b r55 = r10.d;
        r55.q = E(r11, r2, r55.q);
        goto L101
    L70:
        C0033b r56 = r10.d;
        r56.I = r11.getDimensionPixelSize(r2, r56.I);
        goto L101
    L71:
        C0033b r57 = r10.d;
        r57.k = E(r11, r2, r57.k);
        goto L101
    L72:
        C0033b r58 = r10.d;
        r58.j = E(r11, r2, r58.j);
        goto L101
    L73:
        C0033b r59 = r10.d;
        r59.E = r11.getDimensionPixelSize(r2, r59.E);
        goto L101
    L74:
        C0033b r60 = r10.d;
        r60.C = r11.getInt(r2, r60.C);
        goto L101
    L75:
        C0033b r61 = r10.d;
        r61.i = E(r11, r2, r61.i);
        goto L101
    L76:
        C0033b r62 = r10.d;
        r62.h = E(r11, r2, r62.h);
        goto L101
    L77:
        C0033b r63 = r10.d;
        r63.D = r11.getDimensionPixelSize(r2, r63.D);
        goto L101
    L78:
        C0033b r64 = r10.d;
        r64.c = r11.getLayoutDimension(r2, r64.c);
        goto L101
    L79:
        d r65 = r10.b;
        r65.b = r11.getInt(r2, r65.b);
        d r66 = r10.b;
        r66.b = e[r66.b];
        goto L101
    L80:
        C0033b r67 = r10.d;
        r67.d = r11.getLayoutDimension(r2, r67.d);
        goto L101
    L81:
        C0033b r68 = r10.d;
        r68.u = r11.getFloat(r2, r68.u);
        goto L101
    L82:
        C0033b r69 = r10.d;
        r69.g = r11.getFloat(r2, r69.g);
        goto L101
    L83:
        C0033b r70 = r10.d;
        r70.f = r11.getDimensionPixelOffset(r2, r70.f);
        goto L101
    L84:
        C0033b r71 = r10.d;
        r71.e = r11.getDimensionPixelOffset(r2, r71.e);
        goto L101
    L85:
        C0033b r72 = r10.d;
        r72.K = r11.getDimensionPixelSize(r2, r72.K);
        goto L101
    L86:
        C0033b r73 = r10.d;
        r73.O = r11.getDimensionPixelSize(r2, r73.O);
        goto L101
    L87:
        C0033b r74 = r10.d;
        r74.L = r11.getDimensionPixelSize(r2, r74.L);
        goto L101
    L88:
        C0033b r75 = r10.d;
        r75.f810J = r11.getDimensionPixelSize(r2, r75.f810J);
        goto L101
    L89:
        C0033b r76 = r10.d;
        r76.N = r11.getDimensionPixelSize(r2, r76.N);
        goto L101
    L90:
        C0033b r77 = r10.d;
        r77.M = r11.getDimensionPixelSize(r2, r77.M);
        goto L101
    L91:
        C0033b r78 = r10.d;
        r78.s = E(r11, r2, r78.s);
        goto L101
    L92:
        C0033b r79 = r10.d;
        r79.t = E(r11, r2, r79.t);
        goto L101
    L93:
        C0033b r80 = r10.d;
        r80.H = r11.getDimensionPixelSize(r2, r80.H);
        goto L101
    L94:
        C0033b r81 = r10.d;
        r81.B = r11.getDimensionPixelOffset(r2, r81.B);
        goto L101
    L95:
        C0033b r82 = r10.d;
        r82.A = r11.getDimensionPixelOffset(r2, r82.A);
        goto L101
    L96:
        C0033b r83 = r10.d;
        r83.w = r11.getString(r2);
        goto L101
    L97:
        C0033b r84 = r10.d;
        r84.n = E(r11, r2, r84.n);
        goto L101
    L98:
        C0033b r85 = r10.d;
        r85.o = E(r11, r2, r85.o);
        goto L101
    L99:
        C0033b r86 = r10.d;
        r86.G = r11.getDimensionPixelSize(r2, r86.G);
        goto L101
    L100:
        C0033b r87 = r10.d;
        r87.p = E(r11, r2, r87.p);
        goto L101
    L33:
        if (r11.peekValue(r2).type != 3) goto L35;
        c r88 = r10.c;
        String r89 = r11.getString(r2);
    L36:
        r88.c = r89;
        goto L101
    L35:
        r88 = r10.c;
        r89 = androidx.constraintlayout.motion.utils.c.c[r11.getInteger(r2, 0)];
        goto L36
    }

    private String M(int r1) {
        switch(r1) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return "undefined";
    L5:
        return "end";
    L7:
        return "start";
    L9:
        return "baseline";
    L11:
        return "bottom";
    L13:
        return "top";
    L15:
        return "right";
    L17:
        return "left";
    }

    static /* synthetic */ int a(TypedArray r0, int r1, int r2) {
        return E(r0, r1, r2);
    }

    static /* synthetic */ int[] b() {
        return e;
    }

    private int[] s(View r10, String r11) {
        String[] r12 = r11.split(",");
        Context r0 = r10.getContext();
        int[] r1 = new int[r12.length];
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= r12.length) goto L23;
        String r5 = r12[r3].trim();
        int r6 = R$id.class.getField(r5).getInt(null);     // Catch: Exception -> L8
    L9:
        if (r6 != 0) goto L11;
        r6 = r0.getResources().getIdentifier(r5, "id", r0.getPackageName());
    L11:
        if (r6 != 0) goto L21;
        if (r10.isInEditMode() == false) goto L21;
        if ((r10.getParent() instanceof ConstraintLayout) == false) goto L21;
        Object r7 = ((ConstraintLayout) r10.getParent()).getDesignInformation(0, r5);
        if (r7 == null) goto L21;
        if ((r7 instanceof Integer) == false) goto L21;
        r6 = ((Integer) r7).intValue();
    L21:
        r1[r4] = r6;
        r3 = r3 + 1;
        r4 = r4 + 1;
    L8:
        r6 = 0;
        goto L9
    L23:
        if (r4 != r12.length) goto L25;
        return r1;
    L25:
        return Arrays.copyOf(r1, r4);
    }

    private a t(Context r3, AttributeSet r4) {
        a r0 = new a();
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.orientation, R.attr.id, R.attr.visibility, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.alpha, R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.layout_marginStart, R.attr.layout_marginEnd, R.attr.translationZ, R.attr.elevation, com.live.party.R.attr.animate_relativeTo, com.live.party.R.attr.barrierAllowsGoneWidgets, com.live.party.R.attr.barrierDirection, com.live.party.R.attr.barrierMargin, com.live.party.R.attr.chainUseRtl, com.live.party.R.attr.constraint_referenced_ids, com.live.party.R.attr.constraint_referenced_tags, com.live.party.R.attr.drawPath, com.live.party.R.attr.flow_firstHorizontalBias, com.live.party.R.attr.flow_firstHorizontalStyle, com.live.party.R.attr.flow_firstVerticalBias, com.live.party.R.attr.flow_firstVerticalStyle, com.live.party.R.attr.flow_horizontalAlign, com.live.party.R.attr.flow_horizontalBias, com.live.party.R.attr.flow_horizontalGap, com.live.party.R.attr.flow_horizontalStyle, com.live.party.R.attr.flow_lastHorizontalBias, com.live.party.R.attr.flow_lastHorizontalStyle, com.live.party.R.attr.flow_lastVerticalBias, com.live.party.R.attr.flow_lastVerticalStyle, com.live.party.R.attr.flow_maxElementsWrap, com.live.party.R.attr.flow_verticalAlign, com.live.party.R.attr.flow_verticalBias, com.live.party.R.attr.flow_verticalGap, com.live.party.R.attr.flow_verticalStyle, com.live.party.R.attr.flow_wrapMode, com.live.party.R.attr.layout_constrainedHeight, com.live.party.R.attr.layout_constrainedWidth, com.live.party.R.attr.layout_constraintBaseline_creator, com.live.party.R.attr.layout_constraintBaseline_toBaselineOf, com.live.party.R.attr.layout_constraintBottom_creator, com.live.party.R.attr.layout_constraintBottom_toBottomOf, com.live.party.R.attr.layout_constraintBottom_toTopOf, com.live.party.R.attr.layout_constraintCircle, com.live.party.R.attr.layout_constraintCircleAngle, com.live.party.R.attr.layout_constraintCircleRadius, com.live.party.R.attr.layout_constraintDimensionRatio, com.live.party.R.attr.layout_constraintEnd_toEndOf, com.live.party.R.attr.layout_constraintEnd_toStartOf, com.live.party.R.attr.layout_constraintGuide_begin, com.live.party.R.attr.layout_constraintGuide_end, com.live.party.R.attr.layout_constraintGuide_percent, com.live.party.R.attr.layout_constraintHeight_default, com.live.party.R.attr.layout_constraintHeight_max, com.live.party.R.attr.layout_constraintHeight_min, com.live.party.R.attr.layout_constraintHeight_percent, com.live.party.R.attr.layout_constraintHorizontal_bias, com.live.party.R.attr.layout_constraintHorizontal_chainStyle, com.live.party.R.attr.layout_constraintHorizontal_weight, com.live.party.R.attr.layout_constraintLeft_creator, com.live.party.R.attr.layout_constraintLeft_toLeftOf, com.live.party.R.attr.layout_constraintLeft_toRightOf, com.live.party.R.attr.layout_constraintRight_creator, com.live.party.R.attr.layout_constraintRight_toLeftOf, com.live.party.R.attr.layout_constraintRight_toRightOf, com.live.party.R.attr.layout_constraintStart_toEndOf, com.live.party.R.attr.layout_constraintStart_toStartOf, com.live.party.R.attr.layout_constraintTag, com.live.party.R.attr.layout_constraintTop_creator, com.live.party.R.attr.layout_constraintTop_toBottomOf, com.live.party.R.attr.layout_constraintTop_toTopOf, com.live.party.R.attr.layout_constraintVertical_bias, com.live.party.R.attr.layout_constraintVertical_chainStyle, com.live.party.R.attr.layout_constraintVertical_weight, com.live.party.R.attr.layout_constraintWidth_default, com.live.party.R.attr.layout_constraintWidth_max, com.live.party.R.attr.layout_constraintWidth_min, com.live.party.R.attr.layout_constraintWidth_percent, com.live.party.R.attr.layout_editor_absoluteX, com.live.party.R.attr.layout_editor_absoluteY, com.live.party.R.attr.layout_goneMarginBottom, com.live.party.R.attr.layout_goneMarginEnd, com.live.party.R.attr.layout_goneMarginLeft, com.live.party.R.attr.layout_goneMarginRight, com.live.party.R.attr.layout_goneMarginStart, com.live.party.R.attr.layout_goneMarginTop, com.live.party.R.attr.motionProgress, com.live.party.R.attr.motionStagger, com.live.party.R.attr.pathMotionArc, com.live.party.R.attr.pivotAnchor, com.live.party.R.attr.transitionEasing, com.live.party.R.attr.transitionPathRotate, com.live.party.R.attr.visibilityMode});
        F(r3, r0, r5);
        r5.recycle();
        return r0;
    }

    private a u(int r4) {
        if (this.d.containsKey(Integer.valueOf(r4)) == true) goto L6;
        this.d.put(Integer.valueOf(r4), new a());
    L6:
        return this.d.get(Integer.valueOf(r4));
    }

    public int A(int r1) {
        return u(r1).b.c;
    }

    public int B(int r1) {
        return u(r1).d.c;
    }

    public void C(Context r5, int r6) {
        XmlResourceParser r7 = r5.getResources().getXml(r6);
        int r0 = r7.getEventType();     // Catch: IOException -> L17 XmlPullParserException -> L20
    L5:
        if (r0 == 1) goto L29;
        if (r0 != 0) goto L8;
        r7.getName();     // Catch: IOException -> L17 XmlPullParserException -> L20
    L15:
        r0 = r7.next();     // Catch: IOException -> L17 XmlPullParserException -> L20
        goto L28
    L8:
        if (r0 != 2) goto L15;
        String r1 = r7.getName();     // Catch: IOException -> L17 XmlPullParserException -> L20
        a r2 = t(r5, Xml.asAttributeSet(r7));     // Catch: IOException -> L17 XmlPullParserException -> L20
        if (r1.equalsIgnoreCase("Guideline") == false) goto L13;
        r2.d.a = true;     // Catch: IOException -> L17 XmlPullParserException -> L20
    L13:
        this.d.put(Integer.valueOf(r2.a), r2);     // Catch: IOException -> L17 XmlPullParserException -> L20
        goto L15
    L29:
        return;
    L17:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public void D(Context r10, XmlPullParser r11) {
        int r0 = r11.getEventType();     // Catch: IOException -> L75 XmlPullParserException -> L78
        a r2 = null;
    L5:
        if (r0 == 1) goto L99;
        if (r0 == 0) goto L72;
        byte r5 = 3;
        if (r0 == 2) goto L17;
        if (r0 != 3) goto L73;
        String r1 = r11.getName();     // Catch: IOException -> L75 XmlPullParserException -> L78
        if ("ConstraintSet".equals(r1) == true) goto L13;
        if (r1.equalsIgnoreCase("Constraint") == false) goto L73;
        this.d.put(Integer.valueOf(r2.a), r2);     // Catch: IOException -> L75 XmlPullParserException -> L78
        r2 = null;
        goto L73
    L13:
        return;
    L73:
        r0 = r11.next();     // Catch: IOException -> L75 XmlPullParserException -> L78
        goto L5
    L17:
        String r3 = r11.getName();     // Catch: IOException -> L75 XmlPullParserException -> L78
        switch(r3.hashCode()) {
            case -2025855158: goto L42;
            case -1984451626: goto L39;
            case -1269513683: goto L36;
            case -1238332596: goto L33;
            case -71750448: goto L30;
            case 1331510167: goto L27;
            case 1791837707: goto L24;
            case 1803088381: goto L21;
            default: goto L44;
        };     // Catch: IOException -> L75 XmlPullParserException -> L78
    L44:
        r5 = -1;
    L46:
        switch(r5) {
            case 0: goto L70;
            case 1: goto L69;
            case 2: goto L68;
            case 3: goto L64;
            case 4: goto L60;
            case 5: goto L56;
            case 6: goto L52;
            case 7: goto L48;
            default: goto L73;
        };
    L48:
        if (r2 == null) goto L51;
        ConstraintAttribute.g(r10, r11, r2.f);     // Catch: IOException -> L75 XmlPullParserException -> L78
        goto L73
    L51:
        throw new RuntimeException("XML parser error must be within a Constraint " + r11.getLineNumber());     // Catch: IOException -> L75 XmlPullParserException -> L78
    L52:
        if (r2 == null) goto L55;
        r2.c.b(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L75 XmlPullParserException -> L78
        goto L73
    L55:
        throw new RuntimeException("XML parser error must be within a Constraint " + r11.getLineNumber());     // Catch: IOException -> L75 XmlPullParserException -> L78
    L56:
        if (r2 == null) goto L59;
        r2.d.b(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L75 XmlPullParserException -> L78
        goto L73
    L59:
        throw new RuntimeException("XML parser error must be within a Constraint " + r11.getLineNumber());     // Catch: IOException -> L75 XmlPullParserException -> L78
    L60:
        if (r2 == null) goto L63;
        r2.e.b(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L75 XmlPullParserException -> L78
        goto L73
    L63:
        throw new RuntimeException("XML parser error must be within a Constraint " + r11.getLineNumber());     // Catch: IOException -> L75 XmlPullParserException -> L78
    L64:
        if (r2 == null) goto L67;
        r2.b.b(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L75 XmlPullParserException -> L78
        goto L73
    L67:
        throw new RuntimeException("XML parser error must be within a Constraint " + r11.getLineNumber());     // Catch: IOException -> L75 XmlPullParserException -> L78
    L68:
        a r4 = t(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L75 XmlPullParserException -> L78
        r4.d.d0 = 1;     // Catch: IOException -> L75 XmlPullParserException -> L78
    L71:
        r2 = r4;
        goto L73
    L69:
        r4 = t(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L75 XmlPullParserException -> L78
        C0033b r6 = r4.d;     // Catch: IOException -> L75 XmlPullParserException -> L78
        r6.a = true;     // Catch: IOException -> L75 XmlPullParserException -> L78
        r6.b = true;     // Catch: IOException -> L75 XmlPullParserException -> L78
        goto L71
    L70:
        r4 = t(r10, Xml.asAttributeSet(r11));     // Catch: IOException -> L75 XmlPullParserException -> L78
        goto L71
    L21:
        if (r3.equals("Constraint") == false) goto L44;
        r5 = 0;
        goto L46
    L24:
        if (r3.equals("CustomAttribute") == false) goto L44;
        r5 = 7;
        goto L46
    L27:
        if (r3.equals("Barrier") == false) goto L44;
        r5 = 2;
        goto L46
    L30:
        if (r3.equals("Guideline") == false) goto L44;
        r5 = 1;
        goto L46
    L33:
        if (r3.equals("Transform") == false) goto L44;
        r5 = 4;
        goto L46
    L36:
        if (r3.equals("PropertySet") == false) goto L44;
    L39:
        if (r3.equals("Motion") == false) goto L44;
        r5 = 6;
        goto L46
    L42:
        if (r3.equals("Layout") == false) goto L44;
        r5 = 5;
        goto L46
    L72:
        r11.getName();     // Catch: IOException -> L75 XmlPullParserException -> L78
        goto L73
    L99:
        return;
    L75:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public void G(ConstraintLayout r12) {
        int r0 = r12.getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L36;
        View r2 = r12.getChildAt(r1);
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2.getLayoutParams();
        int r4 = r2.getId();
        if (this.c == false) goto L12;
        if (r4 != (-1)) goto L12;
        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
    L12:
        if (this.d.containsKey(Integer.valueOf(r4)) == true) goto L14;
        this.d.put(Integer.valueOf(r4), new a());
    L14:
        a r5 = this.d.get(Integer.valueOf(r4));
        if (r5.d.b == true) goto L22;
        a.a(r5, r4, r3);
        if ((r2 instanceof ConstraintHelper) == false) goto L21;
        r5.d.e0 = ((ConstraintHelper) r2).getReferencedIds();
        if ((r2 instanceof Barrier) == false) goto L21;
        Barrier r6 = (Barrier) r2;
        r5.d.j0 = r6.x();
        r5.d.b0 = r6.getType();
        r5.d.c0 = r6.getMargin();
    L21:
        r5.d.b = true;
    L22:
        d r7 = r5.b;
        if (r7.a == true) goto L25;
        r7.b = r2.getVisibility();
        r5.b.d = r2.getAlpha();
        r5.b.a = true;
    L25:
        e r8 = r5.e;
        if (r8.a == true) goto L35;
        r8.a = true;
        r8.b = r2.getRotation();
        r5.e.c = r2.getRotationX();
        r5.e.d = r2.getRotationY();
        r5.e.e = r2.getScaleX();
        r5.e.f = r2.getScaleY();
        float r9 = r2.getPivotX();
        float r10 = r2.getPivotY();
        if (r9 == 0.0d) goto L30;
    L31:
        e r11 = r5.e;
        r11.g = r9;
        r11.h = r10;
    L32:
        r5.e.i = r2.getTranslationX();
        r5.e.j = r2.getTranslationY();
        r5.e.k = r2.getTranslationZ();
        e r13 = r5.e;
        if (r13.l == false) goto L35;
        r13.m = r2.getElevation();
        goto L35
    L30:
        if (r10 == 0.0d) goto L32;
    L35:
        r1 = r1 + 1;
        goto L3
    }

    public void H(b r8) {
        Iterator<Integer> r0 = r8.d.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L26;
        Integer r1 = r0.next();
        int r2 = r1.intValue();
        a r3 = r8.d.get(r1);
        if (this.d.containsKey(Integer.valueOf(r2)) == true) goto L8;
        this.d.put(Integer.valueOf(r2), new a());
    L8:
        a r4 = this.d.get(Integer.valueOf(r2));
        C0033b r5 = r4.d;
        if (r5.b == true) goto L11;
        r5.a(r3.d);
    L11:
        d r6 = r4.b;
        if (r6.a == true) goto L14;
        r6.a(r3.b);
    L14:
        e r7 = r4.e;
        if (r7.a == true) goto L17;
        r7.a(r3.e);
    L17:
        c r9 = r4.c;
        if (r9.a == true) goto L20;
        r9.a(r3.c);
    L20:
        Iterator<String> r10 = r3.f.keySet().iterator();
    L22:
        if (r10.hasNext() == false) goto L4;
        String r11 = r10.next();
        if (r4.f.containsKey(r11) == true) goto L22;
        r4.f.put(r11, r3.f.get(r11));
        goto L22
    }

    public void I(int r1, String r2) {
        u(r1).d.w = r2;
    }

    public void J(boolean r1) {
        this.c = r1;
    }

    public void K(boolean r1) {
        this.a = r1;
    }

    public void L(int r1, int r2) {
        u(r1).b.b = r2;
    }

    public void c(ConstraintLayout r7) {
        int r0 = r7.getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L18;
        View r2 = r7.getChildAt(r1);
        int r3 = r2.getId();
        if (this.d.containsKey(Integer.valueOf(r3)) == false) goto L17;
        if (this.c == false) goto L15;
        if (r3 != (-1)) goto L15;
        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
    L15:
        if (this.d.containsKey(Integer.valueOf(r3)) == false) goto L17;
        ConstraintAttribute.h(r2, this.d.get(Integer.valueOf(r3)).f);
    L17:
        r1 = r1 + 1;
        goto L3
    }

    public void d(ConstraintLayout r2) {
        f(r2, true);
        r2.setConstraintSet(null);
        r2.requestLayout();
    }

    public void e(ConstraintHelper r4, ConstraintWidget r5, ConstraintLayout.LayoutParams r6, SparseArray<ConstraintWidget> r7) {
        int r0 = r4.getId();
        if (this.d.containsKey(Integer.valueOf(r0)) == false) goto L8;
        a r1 = this.d.get(Integer.valueOf(r0));
        if ((r5 instanceof h) == false) goto L9;
        r4.p(r1, (h) r5, r6, r7);
        return;
    L9:
        return;
    }

    void f(ConstraintLayout r10, boolean r11) {
        int r0 = r10.getChildCount();
        HashSet r1 = new HashSet(this.d.keySet());
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L47;
        View r5 = r10.getChildAt(r2);
        int r6 = r5.getId();
        if (this.d.containsKey(Integer.valueOf(r6)) == true) goto L9;
        Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.c(r5));
    L46:
        r2 = r2 + 1;
        goto L4
    L9:
        if (this.c == false) goto L14;
        if (r6 != (-1)) goto L14;
        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
    L14:
        if (r6 == (-1)) goto L46;
        if (this.d.containsKey(Integer.valueOf(r6)) == false) goto L46;
        r1.remove(Integer.valueOf(r6));
        a r7 = this.d.get(Integer.valueOf(r6));
        if ((r5 instanceof Barrier) == false) goto L21;
        r7.d.d0 = 1;
    L21:
        int r8 = r7.d.d0;
        if (r8 == (-1)) goto L31;
        if (r8 != 1) goto L31;
        Barrier r3 = (Barrier) r5;
        r3.setId(r6);
        r3.setType(r7.d.b0);
        r3.setMargin(r7.d.c0);
        r3.setAllowsGoneWidget(r7.d.j0);
        C0033b r4 = r7.d;
        int[] r9 = r4.e0;
        if (r9 == null) goto L28;
        r3.setReferencedIds(r9);
        goto L31
    L28:
        String r12 = r4.f0;
        if (r12 == null) goto L31;
        r4.e0 = s(r3, r12);
        r3.setReferencedIds(r7.d.e0);
    L31:
        ConstraintLayout.LayoutParams r13 = (ConstraintLayout.LayoutParams) r5.getLayoutParams();
        r13.c();
        r7.d(r13);
        if (r11 == false) goto L34;
        ConstraintAttribute.h(r5, r7.f);
    L34:
        r5.setLayoutParams(r13);
        d r14 = r7.b;
        if (r14.c != 0) goto L37;
        r5.setVisibility(r14.b);
    L37:
        r5.setAlpha(r7.b.d);
        r5.setRotation(r7.e.b);
        r5.setRotationX(r7.e.c);
        r5.setRotationY(r7.e.d);
        r5.setScaleX(r7.e.e);
        r5.setScaleY(r7.e.f);
        if (Float.isNaN(r7.e.g) == true) goto L41;
        r5.setPivotX(r7.e.g);
    L41:
        if (Float.isNaN(r7.e.h) == true) goto L43;
        r5.setPivotY(r7.e.h);
    L43:
        r5.setTranslationX(r7.e.i);
        r5.setTranslationY(r7.e.j);
        r5.setTranslationZ(r7.e.k);
        e r15 = r7.e;
        if (r15.l == false) goto L46;
        r5.setElevation(r15.m);
        goto L46
    L47:
        Iterator r16 = r1.iterator();
    L49:
        if (r16.hasNext() == false) goto L64;
        Integer r17 = (Integer) r16.next();
        a r18 = this.d.get(r17);
        int r19 = r18.d.d0;
        if (r19 == (-1)) goto L62;
        if (r19 != 1) goto L62;
        Barrier r20 = new Barrier(r10.getContext());
        r20.setId(r17.intValue());
        C0033b r21 = r18.d;
        int[] r22 = r21.e0;
        if (r22 == null) goto L57;
        r20.setReferencedIds(r22);
    L60:
        r20.setType(r18.d.b0);
        r20.setMargin(r18.d.c0);
        ConstraintLayout.LayoutParams r23 = r10.generateDefaultLayoutParams();
        r20.w();
        r18.d(r23);
        r10.addView(r20, r23);
        goto L62
    L57:
        String r24 = r21.f0;
        if (r24 == null) goto L60;
        r21.e0 = s(r20, r24);
        r20.setReferencedIds(r18.d.e0);
    L62:
        if (r18.d.a == false) goto L49;
        View r25 = new Guideline(r10.getContext());
        r25.setId(r17.intValue());
        ConstraintLayout.LayoutParams r26 = r10.generateDefaultLayoutParams();
        r18.d(r26);
        r10.addView(r25, r26);
        goto L49
    }

    public void g(int r3, ConstraintLayout.LayoutParams r4) {
        if (this.d.containsKey(Integer.valueOf(r3)) == false) goto L6;
        this.d.get(Integer.valueOf(r3)).d(r4);
        return;
    }

    public void h(int r9, int r10, int r11, int r12, int r13, int r14, int r15, float r16) {
        if (r12 < 0) goto L29;
        if (r15 < 0) goto L27;
        if (r16 <= 0.0f) goto L25;
        if (r16 > 1.0f) goto L25;
        if (r11 != 1) goto L12;
    L21:
        b r0 = this;
        int r1 = r9;
        r0.o(r1, 1, r10, r11, r12);
        int r2 = 2;
    L22:
        r0.o(r1, r2, r13, r14, r15);
        this.d.get(Integer.valueOf(r9)).d.u = r16;
        return;
    L12:
        if (r11 == 2) goto L21;
        if (r11 != 6) goto L17;
    L20:
        r0 = this;
        r1 = r9;
        r0.o(r1, 6, r10, r11, r12);
        r2 = 7;
        goto L22
    L17:
        if (r11 == 7) goto L20;
        o(r9, 3, r10, r11, r12);
        o(r9, 4, r13, r14, r15);
        this.d.get(Integer.valueOf(r9)).d.v = r16;
        return;
    L25:
        throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
    L27:
        throw new IllegalArgumentException("margin must be > 0");
    L29:
        throw new IllegalArgumentException("margin must be > 0");
    }

    public void i(int r10, int r11) {
        if (r11 != 0) goto L4;
        int r2 = 0;
        int r3 = 1;
        int r4 = 0;
        int r5 = 0;
        int r6 = 2;
        int r7 = 0;
        float r8 = 0.5f;
    L5:
        h(r10, r2, r3, r4, r5, r6, r7, r8);
        return;
    L4:
        r3 = 2;
        r4 = 0;
        r6 = 1;
        r7 = 0;
        r8 = 0.5f;
        r2 = r11;
        r5 = r11;
        goto L5
    }

    public void j(int r3, int r4) {
        if (this.d.containsKey(Integer.valueOf(r3)) == false) goto L16;
        a r5 = this.d.get(Integer.valueOf(r3));
        switch(r4) {
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L9;
            case 7: goto L8;
            default: goto L7;
        };
    L8:
        C0033b r6 = r5.d;
        r6.s = -1;
        r6.t = -1;
        r6.H = -1;
        r6.N = -1;
        return;
    L9:
        C0033b r7 = r5.d;
        r7.q = -1;
        r7.r = -1;
        r7.I = -1;
        r7.O = -1;
        return;
    L10:
        r5.d.p = -1;
        return;
    L11:
        C0033b r8 = r5.d;
        r8.n = -1;
        r8.o = -1;
        r8.G = -1;
        r8.M = -1;
        return;
    L12:
        C0033b r9 = r5.d;
        r9.m = -1;
        r9.l = -1;
        r9.F = -1;
        r9.K = -1;
        return;
    L13:
        C0033b r10 = r5.d;
        r10.k = -1;
        r10.j = -1;
        r10.E = -1;
        r10.L = -1;
        return;
    L14:
        C0033b r11 = r5.d;
        r11.i = -1;
        r11.h = -1;
        r11.D = -1;
        r11.f810J = -1;
        return;
    L7:
        throw new IllegalArgumentException("unknown constraint");
    }

    public void k(Context r2, int r3) {
        l((ConstraintLayout) LayoutInflater.from(r2).inflate(r3, null));
    }

    public void l(ConstraintLayout r12) {
        int r0 = r12.getChildCount();
        this.d.clear();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L26;
        View r2 = r12.getChildAt(r1);
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2.getLayoutParams();
        int r4 = r2.getId();
        if (this.c == false) goto L12;
        if (r4 != (-1)) goto L12;
        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
    L12:
        if (this.d.containsKey(Integer.valueOf(r4)) == true) goto L14;
        this.d.put(Integer.valueOf(r4), new a());
    L14:
        a r5 = this.d.get(Integer.valueOf(r4));
        r5.f = ConstraintAttribute.b(this.b, r2);
        a.a(r5, r4, r3);
        r5.b.b = r2.getVisibility();
        r5.b.d = r2.getAlpha();
        r5.e.b = r2.getRotation();
        r5.e.c = r2.getRotationX();
        r5.e.d = r2.getRotationY();
        r5.e.e = r2.getScaleX();
        r5.e.f = r2.getScaleY();
        float r6 = r2.getPivotX();
        float r7 = r2.getPivotY();
        if (r6 == 0.0d) goto L17;
    L18:
        e r8 = r5.e;
        r8.g = r6;
        r8.h = r7;
    L19:
        r5.e.i = r2.getTranslationX();
        r5.e.j = r2.getTranslationY();
        r5.e.k = r2.getTranslationZ();
        e r9 = r5.e;
        if (r9.l == false) goto L23;
        r9.m = r2.getElevation();
    L23:
        if ((r2 instanceof Barrier) == false) goto L25;
        Barrier r10 = (Barrier) r2;
        r5.d.j0 = r10.x();
        r5.d.e0 = r10.getReferencedIds();
        r5.d.b0 = r10.getType();
        r5.d.c0 = r10.getMargin();
    L25:
        r1 = r1 + 1;
        goto L3
    L17:
        if (r7 == 0.0d) goto L19;
    }

    public void m(Constraints r9) {
        int r0 = r9.getChildCount();
        this.d.clear();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L18;
        View r2 = r9.getChildAt(r1);
        Constraints.LayoutParams r3 = (Constraints.LayoutParams) r2.getLayoutParams();
        int r4 = r2.getId();
        if (this.c == false) goto L12;
        if (r4 != (-1)) goto L12;
        throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
    L12:
        if (this.d.containsKey(Integer.valueOf(r4)) == true) goto L14;
        this.d.put(Integer.valueOf(r4), new a());
    L14:
        a r5 = this.d.get(Integer.valueOf(r4));
        if ((r2 instanceof ConstraintHelper) == false) goto L17;
        a.b(r5, (ConstraintHelper) r2, r4, r3);
    L17:
        a.c(r5, r4, r3);
        r1 = r1 + 1;
        goto L3
    }

    public void n(int r10, int r11, int r12, int r13) {
        if (this.d.containsKey(Integer.valueOf(r10)) == true) goto L5;
        this.d.put(Integer.valueOf(r10), new a());
    L5:
        a r14 = this.d.get(Integer.valueOf(r10));
        switch(r11) {
            case 1: goto L45;
            case 2: goto L39;
            case 3: goto L32;
            case 4: goto L26;
            case 5: goto L22;
            case 6: goto L15;
            case 7: goto L9;
            default: goto L8;
        };
    L9:
        if (r13 != 7) goto L11;
        C0033b r15 = r14.d;
        r15.t = r12;
        r15.s = -1;
        return;
    L11:
        if (r13 != 6) goto L14;
        C0033b r16 = r14.d;
        r16.s = r12;
        r16.t = -1;
        return;
    L14:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    L15:
        if (r13 != 6) goto L17;
        C0033b r17 = r14.d;
        r17.r = r12;
        r17.q = -1;
        return;
    L17:
        if (r13 != 7) goto L20;
        C0033b r18 = r14.d;
        r18.q = r12;
        r18.r = -1;
        return;
    L20:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    L26:
        if (r13 != 4) goto L28;
        C0033b r19 = r14.d;
        r19.o = r12;
        r19.n = -1;
    L34:
        r19.p = -1;
        return;
    L28:
        if (r13 != 3) goto L31;
        r19 = r14.d;
        r19.n = r12;
        r19.o = -1;
        goto L34
    L31:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    L32:
        if (r13 != 3) goto L35;
        r19 = r14.d;
        r19.l = r12;
        r19.m = -1;
        goto L34
    L35:
        if (r13 != 4) goto L38;
        r19 = r14.d;
        r19.m = r12;
        r19.l = -1;
        goto L34
    L38:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    L39:
        if (r13 != 1) goto L41;
        C0033b r110 = r14.d;
        r110.j = r12;
        r110.k = -1;
        return;
    L41:
        if (r13 != 2) goto L44;
        C0033b r111 = r14.d;
        r111.k = r12;
        r111.j = -1;
        return;
    L44:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    L45:
        if (r13 != 1) goto L47;
        C0033b r112 = r14.d;
        r112.h = r12;
        r112.i = -1;
        return;
    L47:
        if (r13 != 2) goto L51;
        C0033b r113 = r14.d;
        r113.i = r12;
        r113.h = -1;
        return;
    L51:
        throw new IllegalArgumentException("left to " + M(r13) + " undefined");
    L8:
        throw new IllegalArgumentException(M(r11) + " to " + M(r13) + " unknown");
    L22:
        if (r13 != 5) goto L25;
        C0033b r114 = r14.d;
        r114.p = r12;
        r114.o = -1;
        r114.n = -1;
        r114.l = -1;
        r114.m = -1;
        return;
    L25:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    }

    public void o(int r10, int r11, int r12, int r13, int r14) {
        if (this.d.containsKey(Integer.valueOf(r10)) == true) goto L5;
        this.d.put(Integer.valueOf(r10), new a());
    L5:
        a r15 = this.d.get(Integer.valueOf(r10));
        switch(r11) {
            case 1: goto L51;
            case 2: goto L44;
            case 3: goto L36;
            case 4: goto L28;
            case 5: goto L24;
            case 6: goto L16;
            case 7: goto L9;
            default: goto L8;
        };
    L9:
        if (r13 != 7) goto L11;
        C0033b r16 = r15.d;
        r16.t = r12;
        r16.s = -1;
    L13:
        r15.d.H = r14;
        return;
    L11:
        if (r13 != 6) goto L15;
        C0033b r17 = r15.d;
        r17.s = r12;
        r17.t = -1;
        goto L13
    L15:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    L16:
        if (r13 != 6) goto L18;
        C0033b r18 = r15.d;
        r18.r = r12;
        r18.q = -1;
    L20:
        r15.d.I = r14;
        return;
    L18:
        if (r13 != 7) goto L22;
        C0033b r19 = r15.d;
        r19.q = r12;
        r19.r = -1;
        goto L20
    L22:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    L28:
        if (r13 != 4) goto L31;
        C0033b r110 = r15.d;
        r110.o = r12;
        r110.n = -1;
    L30:
        r110.p = -1;
        r15.d.G = r14;
        return;
    L31:
        if (r13 != 3) goto L35;
        r110 = r15.d;
        r110.n = r12;
        r110.o = -1;
        goto L30
    L35:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    L36:
        if (r13 != 3) goto L39;
        C0033b r111 = r15.d;
        r111.l = r12;
        r111.m = -1;
    L38:
        r111.p = -1;
        r15.d.F = r14;
        return;
    L39:
        if (r13 != 4) goto L43;
        r111 = r15.d;
        r111.m = r12;
        r111.l = -1;
        goto L38
    L43:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    L44:
        if (r13 != 1) goto L46;
        C0033b r112 = r15.d;
        r112.j = r12;
        r112.k = -1;
    L48:
        r15.d.E = r14;
        return;
    L46:
        if (r13 != 2) goto L50;
        C0033b r113 = r15.d;
        r113.k = r12;
        r113.j = -1;
        goto L48
    L50:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    L51:
        if (r13 != 1) goto L53;
        C0033b r114 = r15.d;
        r114.h = r12;
        r114.i = -1;
    L55:
        r15.d.D = r14;
        return;
    L53:
        if (r13 != 2) goto L58;
        C0033b r115 = r15.d;
        r115.i = r12;
        r115.h = -1;
        goto L55
    L58:
        throw new IllegalArgumentException("Left to " + M(r13) + " undefined");
    L8:
        throw new IllegalArgumentException(M(r11) + " to " + M(r13) + " unknown");
    L24:
        if (r13 != 5) goto L27;
        C0033b r116 = r15.d;
        r116.p = r12;
        r116.o = -1;
        r116.n = -1;
        r116.l = -1;
        r116.m = -1;
        return;
    L27:
        throw new IllegalArgumentException("right to " + M(r13) + " undefined");
    }

    public void p(int r1, int r2, int r3, float r4) {
        C0033b r5 = u(r1).d;
        r5.x = r2;
        r5.y = r3;
        r5.z = r4;
    }

    public void q(int r1, int r2) {
        u(r1).d.d = r2;
    }

    public void r(int r1, int r2) {
        u(r1).d.c = r2;
    }

    public a v(int r3) {
        if (this.d.containsKey(Integer.valueOf(r3)) == true) goto L5;
        return null;
    L5:
        return this.d.get(Integer.valueOf(r3));
    }

    public int w(int r1) {
        return u(r1).d.d;
    }

    public int[] x() {
        int r1 = 0;
        Integer[] r0 = (Integer[]) this.d.keySet().toArray(new Integer[0]);
        int r2 = r0.length;
        int[] r3 = new int[r2];
    L3:
        if (r1 >= r2) goto L5;
        r3[r1] = r0[r1].intValue();
        r1 = r1 + 1;
        goto L3
    L5:
        return r3;
    }

    public a y(int r1) {
        return u(r1);
    }

    public int z(int r1) {
        return u(r1).b.b;
    }
}
