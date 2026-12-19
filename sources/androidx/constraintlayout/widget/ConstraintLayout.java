package androidx.constraintlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.solver.e;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.f;
import androidx.constraintlayout.solver.widgets.i;
import androidx.constraintlayout.solver.widgets.j;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected androidx.constraintlayout.widget.a mConstraintLayoutSpec;
    private androidx.constraintlayout.widget.b mConstraintSet;
    private int mConstraintSetId;
    private c mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected androidx.constraintlayout.solver.widgets.d mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    b mMeasurer;
    private e mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<ConstraintWidget> mTempMapIdToWidget;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        float C;
        int D;
        public float E;
        public float F;
        public int G;
        public int H;
        public int I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f809J;
        public int K;
        public int L;
        public int M;
        public int N;
        public float O;
        public float P;
        public int Q;
        public int R;
        public int S;
        public boolean T;
        public boolean U;
        public String V;
        boolean W;
        boolean X;
        boolean Y;
        boolean Z;
        public int a;
        boolean a0;
        public int b;
        boolean b0;
        public float c;
        boolean c0;
        public int d;
        int d0;
        public int e;
        int e0;
        public int f;
        int f0;
        public int g;
        int g0;
        public int h;
        int h0;
        public int i;
        int i0;
        public int j;
        float j0;
        public int k;
        int k0;
        public int l;
        int l0;
        public int m;
        float m0;
        public int n;
        ConstraintWidget n0;
        public float o;
        public boolean o0;
        public int p;
        public int q;
        public int r;
        public int s;
        public int t;
        public int u;
        public int v;
        public int w;
        public int x;
        public int y;
        public float z;

        private static class a {
            public static final SparseIntArray a = null;

            static {
                SparseIntArray r0 = new SparseIntArray();
                a = r0;
                r0.append(64, 8);
                r0.append(65, 9);
                r0.append(67, 10);
                r0.append(68, 11);
                r0.append(74, 12);
                r0.append(73, 13);
                r0.append(46, 14);
                r0.append(45, 15);
                r0.append(43, 16);
                r0.append(47, 2);
                r0.append(49, 3);
                r0.append(48, 4);
                r0.append(82, 49);
                r0.append(83, 50);
                r0.append(53, 5);
                r0.append(54, 6);
                r0.append(55, 7);
                r0.append(0, 1);
                r0.append(69, 17);
                r0.append(70, 18);
                r0.append(52, 19);
                r0.append(51, 20);
                r0.append(86, 21);
                r0.append(89, 22);
                r0.append(87, 23);
                r0.append(84, 24);
                r0.append(88, 25);
                r0.append(85, 26);
                r0.append(60, 29);
                r0.append(75, 30);
                r0.append(50, 44);
                r0.append(62, 45);
                r0.append(77, 46);
                r0.append(61, 47);
                r0.append(76, 48);
                r0.append(41, 27);
                r0.append(40, 28);
                r0.append(78, 31);
                r0.append(56, 32);
                r0.append(80, 33);
                r0.append(79, 34);
                r0.append(81, 35);
                r0.append(58, 36);
                r0.append(57, 37);
                r0.append(59, 38);
                r0.append(63, 39);
                r0.append(72, 40);
                r0.append(66, 41);
                r0.append(44, 42);
                r0.append(42, 43);
                r0.append(71, 51);
            }
        }

        public LayoutParams(int r3, int r4) {
            super(r3, r4);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.W = true;
            this.X = true;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = 0.5f;
            this.n0 = new ConstraintWidget();
            this.o0 = false;
        }

        public LayoutParams(Context r11, AttributeSet r12) {
            super(r11, r12);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.W = true;
            this.X = true;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = 0.5f;
            this.n0 = new ConstraintWidget();
            this.o0 = false;
            TypedArray r13 = r11.obtainStyledAttributes(r12, new int[]{R.attr.orientation, R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom, R.attr.visibility, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.paddingStart, R.attr.paddingEnd, R.attr.elevation, com.live.party.R.attr.barrierAllowsGoneWidgets, com.live.party.R.attr.barrierDirection, com.live.party.R.attr.barrierMargin, com.live.party.R.attr.chainUseRtl, com.live.party.R.attr.constraintSet, com.live.party.R.attr.constraint_referenced_ids, com.live.party.R.attr.constraint_referenced_tags, com.live.party.R.attr.flow_firstHorizontalBias, com.live.party.R.attr.flow_firstHorizontalStyle, com.live.party.R.attr.flow_firstVerticalBias, com.live.party.R.attr.flow_firstVerticalStyle, com.live.party.R.attr.flow_horizontalAlign, com.live.party.R.attr.flow_horizontalBias, com.live.party.R.attr.flow_horizontalGap, com.live.party.R.attr.flow_horizontalStyle, com.live.party.R.attr.flow_lastHorizontalBias, com.live.party.R.attr.flow_lastHorizontalStyle, com.live.party.R.attr.flow_lastVerticalBias, com.live.party.R.attr.flow_lastVerticalStyle, com.live.party.R.attr.flow_maxElementsWrap, com.live.party.R.attr.flow_verticalAlign, com.live.party.R.attr.flow_verticalBias, com.live.party.R.attr.flow_verticalGap, com.live.party.R.attr.flow_verticalStyle, com.live.party.R.attr.flow_wrapMode, com.live.party.R.attr.layoutDescription, com.live.party.R.attr.layout_constrainedHeight, com.live.party.R.attr.layout_constrainedWidth, com.live.party.R.attr.layout_constraintBaseline_creator, com.live.party.R.attr.layout_constraintBaseline_toBaselineOf, com.live.party.R.attr.layout_constraintBottom_creator, com.live.party.R.attr.layout_constraintBottom_toBottomOf, com.live.party.R.attr.layout_constraintBottom_toTopOf, com.live.party.R.attr.layout_constraintCircle, com.live.party.R.attr.layout_constraintCircleAngle, com.live.party.R.attr.layout_constraintCircleRadius, com.live.party.R.attr.layout_constraintDimensionRatio, com.live.party.R.attr.layout_constraintEnd_toEndOf, com.live.party.R.attr.layout_constraintEnd_toStartOf, com.live.party.R.attr.layout_constraintGuide_begin, com.live.party.R.attr.layout_constraintGuide_end, com.live.party.R.attr.layout_constraintGuide_percent, com.live.party.R.attr.layout_constraintHeight_default, com.live.party.R.attr.layout_constraintHeight_max, com.live.party.R.attr.layout_constraintHeight_min, com.live.party.R.attr.layout_constraintHeight_percent, com.live.party.R.attr.layout_constraintHorizontal_bias, com.live.party.R.attr.layout_constraintHorizontal_chainStyle, com.live.party.R.attr.layout_constraintHorizontal_weight, com.live.party.R.attr.layout_constraintLeft_creator, com.live.party.R.attr.layout_constraintLeft_toLeftOf, com.live.party.R.attr.layout_constraintLeft_toRightOf, com.live.party.R.attr.layout_constraintRight_creator, com.live.party.R.attr.layout_constraintRight_toLeftOf, com.live.party.R.attr.layout_constraintRight_toRightOf, com.live.party.R.attr.layout_constraintStart_toEndOf, com.live.party.R.attr.layout_constraintStart_toStartOf, com.live.party.R.attr.layout_constraintTag, com.live.party.R.attr.layout_constraintTop_creator, com.live.party.R.attr.layout_constraintTop_toBottomOf, com.live.party.R.attr.layout_constraintTop_toTopOf, com.live.party.R.attr.layout_constraintVertical_bias, com.live.party.R.attr.layout_constraintVertical_chainStyle, com.live.party.R.attr.layout_constraintVertical_weight, com.live.party.R.attr.layout_constraintWidth_default, com.live.party.R.attr.layout_constraintWidth_max, com.live.party.R.attr.layout_constraintWidth_min, com.live.party.R.attr.layout_constraintWidth_percent, com.live.party.R.attr.layout_editor_absoluteX, com.live.party.R.attr.layout_editor_absoluteY, com.live.party.R.attr.layout_goneMarginBottom, com.live.party.R.attr.layout_goneMarginEnd, com.live.party.R.attr.layout_goneMarginLeft, com.live.party.R.attr.layout_goneMarginRight, com.live.party.R.attr.layout_goneMarginStart, com.live.party.R.attr.layout_goneMarginTop, com.live.party.R.attr.layout_optimizationLevel});
            int r14 = r13.getIndexCount();
            int r2 = 0;
        L3:
            if (r2 >= r14) goto L141;
            int r4 = r13.getIndex(r2);
            int r5 = a.a.get(r4);
            switch(r5) {
                case 1: goto L139;
                case 2: goto L136;
                case 3: goto L135;
                case 4: goto L132;
                case 5: goto L131;
                case 6: goto L130;
                case 7: goto L129;
                case 8: goto L126;
                case 9: goto L123;
                case 10: goto L120;
                case 11: goto L117;
                case 12: goto L114;
                case 13: goto L111;
                case 14: goto L108;
                case 15: goto L105;
                case 16: goto L102;
                case 17: goto L99;
                case 18: goto L96;
                case 19: goto L93;
                case 20: goto L90;
                case 21: goto L89;
                case 22: goto L88;
                case 23: goto L87;
                case 24: goto L86;
                case 25: goto L85;
                case 26: goto L84;
                case 27: goto L83;
                case 28: goto L82;
                case 29: goto L81;
                case 30: goto L80;
                case 31: goto L76;
                case 32: goto L73;
                case 33: goto L146;
                case 34: goto L152;
                case 35: goto L62;
                case 36: goto L144;
                case 37: goto L150;
                case 38: goto L51;
                default: goto L6;
            };
        L6:
            switch(r5) {
                case 44: goto L15;
                case 45: goto L14;
                case 46: goto L13;
                case 47: goto L12;
                case 48: goto L11;
                case 49: goto L10;
                case 50: goto L9;
                case 51: goto L8;
                default: goto L140;
            };
        L8:
            this.V = r13.getString(r4);
            goto L140
        L9:
            this.R = r13.getDimensionPixelOffset(r4, this.R);
            goto L140
        L10:
            this.Q = r13.getDimensionPixelOffset(r4, this.Q);
            goto L140
        L11:
            this.H = r13.getInt(r4, 0);
            goto L140
        L12:
            this.G = r13.getInt(r4, 0);
            goto L140
        L13:
            this.F = r13.getFloat(r4, this.F);
            goto L140
        L14:
            this.E = r13.getFloat(r4, this.E);
            goto L140
        L15:
            String r6 = r13.getString(r4);
            this.B = r6;
            this.C = Float.NaN;
            this.D = -1;
            if (r6 == null) goto L140;
            int r7 = r6.length();
            int r8 = this.B.indexOf(44);
            if (r8 > 0) goto L20;
        L28:
            int r9 = 0;
        L29:
            int r10 = this.B.indexOf(58);
            if (r10 >= 0) goto L32;
        L47:
            String r15 = this.B.substring(r9);
            if (r15.length() <= 0) goto L140;
            float r16 = Float.parseFloat(r15);     // Catch: NumberFormatException -> L143
        L44:
            this.C = r16;     // Catch: NumberFormatException -> L143
            goto L140
        L32:
            if (r10 >= (r7 - 1)) goto L47;
            String r17 = this.B.substring(r9, r10);
            String r18 = this.B.substring(r10 + 1);
            if (r17.length() <= 0) goto L140;
            if (r18.length() <= 0) goto L140;
            float r19 = Float.parseFloat(r17);     // Catch: NumberFormatException -> L143
            float r20 = Float.parseFloat(r18);     // Catch: NumberFormatException -> L143
            if (r19 <= 0.0f) goto L140;
            if (r20 <= 0.0f) goto L140;
            if (this.D != 1) goto L45;
            r16 = Math.abs(r20 / r19);     // Catch: NumberFormatException -> L143
            goto L44
        L45:
            r16 = Math.abs(r19 / r20);     // Catch: NumberFormatException -> L143
            goto L44
        L20:
            if (r8 >= (r7 - 1)) goto L28;
            String r21 = this.B.substring(0, r8);
            if (r21.equalsIgnoreCase("W") == false) goto L25;
            this.D = 0;
        L27:
            r9 = r8 + 1;
            goto L29
        L25:
            if (r21.equalsIgnoreCase("H") == false) goto L27;
            this.D = 1;
        L140:
            r2 = r2 + 1;
            goto L3
        L51:
            this.P = Math.max(0.0f, r13.getFloat(r4, this.P));
            this.f809J = 2;
            goto L140
        L62:
            this.O = Math.max(0.0f, r13.getFloat(r4, this.O));
            this.I = 2;
            goto L140
        L73:
            int r22 = r13.getInt(r4, 0);
            this.f809J = r22;
            if (r22 != 1) goto L140;
            String r23 = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
        L79:
            Log.e("ConstraintLayout", r23);
            goto L140
        L76:
            int r24 = r13.getInt(r4, 0);
            this.I = r24;
            if (r24 != 1) goto L140;
            r23 = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
            goto L79
        L80:
            this.A = r13.getFloat(r4, this.A);
            goto L140
        L81:
            this.z = r13.getFloat(r4, this.z);
            goto L140
        L82:
            this.U = r13.getBoolean(r4, this.U);
            goto L140
        L83:
            this.T = r13.getBoolean(r4, this.T);
            goto L140
        L84:
            this.y = r13.getDimensionPixelSize(r4, this.y);
            goto L140
        L85:
            this.x = r13.getDimensionPixelSize(r4, this.x);
            goto L140
        L86:
            this.w = r13.getDimensionPixelSize(r4, this.w);
            goto L140
        L87:
            this.v = r13.getDimensionPixelSize(r4, this.v);
            goto L140
        L88:
            this.u = r13.getDimensionPixelSize(r4, this.u);
            goto L140
        L89:
            this.t = r13.getDimensionPixelSize(r4, this.t);
            goto L140
        L90:
            int r25 = r13.getResourceId(r4, this.s);
            this.s = r25;
            if (r25 != (-1)) goto L140;
            this.s = r13.getInt(r4, -1);
            goto L140
        L93:
            int r26 = r13.getResourceId(r4, this.r);
            this.r = r26;
            if (r26 != (-1)) goto L140;
            this.r = r13.getInt(r4, -1);
            goto L140
        L96:
            int r27 = r13.getResourceId(r4, this.q);
            this.q = r27;
            if (r27 != (-1)) goto L140;
            this.q = r13.getInt(r4, -1);
            goto L140
        L99:
            int r28 = r13.getResourceId(r4, this.p);
            this.p = r28;
            if (r28 != (-1)) goto L140;
            this.p = r13.getInt(r4, -1);
            goto L140
        L102:
            int r29 = r13.getResourceId(r4, this.l);
            this.l = r29;
            if (r29 != (-1)) goto L140;
            this.l = r13.getInt(r4, -1);
            goto L140
        L105:
            int r30 = r13.getResourceId(r4, this.k);
            this.k = r30;
            if (r30 != (-1)) goto L140;
            this.k = r13.getInt(r4, -1);
            goto L140
        L108:
            int r31 = r13.getResourceId(r4, this.j);
            this.j = r31;
            if (r31 != (-1)) goto L140;
            this.j = r13.getInt(r4, -1);
            goto L140
        L111:
            int r32 = r13.getResourceId(r4, this.i);
            this.i = r32;
            if (r32 != (-1)) goto L140;
            this.i = r13.getInt(r4, -1);
            goto L140
        L114:
            int r33 = r13.getResourceId(r4, this.h);
            this.h = r33;
            if (r33 != (-1)) goto L140;
            this.h = r13.getInt(r4, -1);
            goto L140
        L117:
            int r34 = r13.getResourceId(r4, this.g);
            this.g = r34;
            if (r34 != (-1)) goto L140;
            this.g = r13.getInt(r4, -1);
            goto L140
        L120:
            int r35 = r13.getResourceId(r4, this.f);
            this.f = r35;
            if (r35 != (-1)) goto L140;
            this.f = r13.getInt(r4, -1);
            goto L140
        L123:
            int r36 = r13.getResourceId(r4, this.e);
            this.e = r36;
            if (r36 != (-1)) goto L140;
            this.e = r13.getInt(r4, -1);
            goto L140
        L126:
            int r37 = r13.getResourceId(r4, this.d);
            this.d = r37;
            if (r37 != (-1)) goto L140;
            this.d = r13.getInt(r4, -1);
            goto L140
        L129:
            this.c = r13.getFloat(r4, this.c);
            goto L140
        L130:
            this.b = r13.getDimensionPixelOffset(r4, this.b);
            goto L140
        L131:
            this.a = r13.getDimensionPixelOffset(r4, this.a);
            goto L140
        L132:
            float r38 = r13.getFloat(r4, this.o) % 360.0f;
            this.o = r38;
            if (r38 >= 0.0f) goto L140;
            this.o = (360.0f - r38) % 360.0f;
            goto L140
        L135:
            this.n = r13.getDimensionPixelSize(r4, this.n);
            goto L140
        L136:
            int r39 = r13.getResourceId(r4, this.m);
            this.m = r39;
            if (r39 != (-1)) goto L140;
            this.m = r13.getInt(r4, -1);
            goto L140
        L139:
            this.S = r13.getInt(r4, this.S);
            goto L140
        L144:
            this.L = r13.getDimensionPixelSize(r4, this.L);     // Catch: Exception -> L59
        L60:
            if (r13.getInt(r4, this.L) != (-2)) goto L140;
            this.L = -2;
            goto L140
        L146:
            this.K = r13.getDimensionPixelSize(r4, this.K);     // Catch: Exception -> L70
        L71:
            if (r13.getInt(r4, this.K) != (-2)) goto L140;
            this.K = -2;
            goto L140
        L150:
            this.N = r13.getDimensionPixelSize(r4, this.N);     // Catch: Exception -> L54
        L55:
            if (r13.getInt(r4, this.N) != (-2)) goto L140;
            this.N = -2;
            goto L140
        L152:
            this.M = r13.getDimensionPixelSize(r4, this.M);     // Catch: Exception -> L65
        L66:
            if (r13.getInt(r4, this.M) != (-2)) goto L140;
            this.M = -2;
            goto L140
        L141:
            r13.recycle();
            c();
        }

        public LayoutParams(ViewGroup.LayoutParams r4) {
            super(r4);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.W = true;
            this.X = true;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = 0.5f;
            this.n0 = new ConstraintWidget();
            this.o0 = false;
        }

        public LayoutParams(LayoutParams r5) {
            super(r5);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.W = true;
            this.X = true;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = 0.5f;
            this.n0 = new ConstraintWidget();
            this.o0 = false;
            this.a = r5.a;
            this.b = r5.b;
            this.c = r5.c;
            this.d = r5.d;
            this.e = r5.e;
            this.f = r5.f;
            this.g = r5.g;
            this.h = r5.h;
            this.i = r5.i;
            this.j = r5.j;
            this.k = r5.k;
            this.l = r5.l;
            this.m = r5.m;
            this.n = r5.n;
            this.o = r5.o;
            this.p = r5.p;
            this.q = r5.q;
            this.r = r5.r;
            this.s = r5.s;
            this.t = r5.t;
            this.u = r5.u;
            this.v = r5.v;
            this.w = r5.w;
            this.x = r5.x;
            this.y = r5.y;
            this.z = r5.z;
            this.A = r5.A;
            this.B = r5.B;
            this.C = r5.C;
            this.D = r5.D;
            this.E = r5.E;
            this.F = r5.F;
            this.G = r5.G;
            this.H = r5.H;
            this.T = r5.T;
            this.U = r5.U;
            this.I = r5.I;
            this.f809J = r5.f809J;
            this.K = r5.K;
            this.M = r5.M;
            this.L = r5.L;
            this.N = r5.N;
            this.O = r5.O;
            this.P = r5.P;
            this.Q = r5.Q;
            this.R = r5.R;
            this.S = r5.S;
            this.W = r5.W;
            this.X = r5.X;
            this.Y = r5.Y;
            this.Z = r5.Z;
            this.d0 = r5.d0;
            this.e0 = r5.e0;
            this.f0 = r5.f0;
            this.g0 = r5.g0;
            this.h0 = r5.h0;
            this.i0 = r5.i0;
            this.j0 = r5.j0;
            this.V = r5.V;
            this.n0 = r5.n0;
        }

        public String a() {
            return this.V;
        }

        public ConstraintWidget b() {
            return this.n0;
        }

        public void c() {
            this.Z = false;
            this.W = true;
            this.X = true;
            int r2 = ((ViewGroup.MarginLayoutParams) this).width;
            if (r2 == (-2)) goto L5;
        L9:
            int r4 = ((ViewGroup.MarginLayoutParams) this).height;
            if (r4 != (-2)) goto L17;
            if (this.U == false) goto L17;
            this.X = false;
            if (this.f809J != 0) goto L17;
            this.f809J = 1;
        L17:
            if (r2 == 0) goto L19;
            if (r2 == (-1)) goto L19;
        L24:
            if (r4 == 0) goto L26;
            if (r4 == (-1)) goto L26;
        L32:
            if (this.c == (-1.0f)) goto L34;
        L37:
            this.Z = true;
            this.W = true;
            this.X = true;
            if ((this.n0 instanceof f) == true) goto L40;
            this.n0 = new f();
        L40:
            ((f) this.n0).n1(this.S);
            return;
        L34:
            if (this.a != (-1)) goto L37;
            if (this.b != (-1)) goto L37;
            return;
        L26:
            this.X = false;
            if (r4 != 0) goto L32;
            if (this.f809J != 1) goto L32;
            ((ViewGroup.MarginLayoutParams) this).height = -2;
            this.U = true;
        L19:
            this.W = false;
            if (r2 != 0) goto L24;
            if (this.I != 1) goto L24;
            ((ViewGroup.MarginLayoutParams) this).width = -2;
            this.T = true;
            goto L24
        L5:
            if (this.T == false) goto L9;
            this.W = false;
            if (this.I != 0) goto L9;
            this.I = 1;
            goto L9
        }

        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int r10) {
            int r0 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int r1 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(r10);
            boolean r2 = false;
            if (1 != getLayoutDirection()) goto L5;
            boolean r11 = true;
        L6:
            this.f0 = -1;
            this.g0 = -1;
            this.d0 = -1;
            this.e0 = -1;
            this.h0 = this.t;
            this.i0 = this.v;
            float r5 = this.z;
            this.j0 = r5;
            int r6 = this.a;
            this.k0 = r6;
            int r7 = this.b;
            this.l0 = r7;
            float r8 = this.c;
            this.m0 = r8;
            if (r11 == false) goto L42;
            int r12 = this.p;
            if (r12 == (-1)) goto L12;
            this.f0 = r12;
        L11:
            r2 = true;
        L15:
            int r13 = this.r;
            if (r13 == (-1)) goto L18;
            this.e0 = r13;
            r2 = true;
        L18:
            int r14 = this.s;
            if (r14 == (-1)) goto L21;
            this.d0 = r14;
            r2 = true;
        L21:
            int r15 = this.x;
            if (r15 == (-1)) goto L24;
            this.i0 = r15;
        L24:
            int r16 = this.y;
            if (r16 == (-1)) goto L28;
            this.h0 = r16;
        L28:
            if (r2 == false) goto L31;
            this.j0 = 1.0f - r5;
        L31:
            if (this.Z == false) goto L61;
            if (this.S != 1) goto L61;
            if (r8 == (-1.0f)) goto L37;
            this.m0 = 1.0f - r8;
            this.k0 = -1;
            this.l0 = -1;
            goto L61
        L37:
            if (r6 == (-1)) goto L40;
            this.l0 = r6;
            this.k0 = -1;
        L39:
            this.m0 = -1.0f;
            goto L61
        L40:
            if (r7 == (-1)) goto L61;
            this.k0 = r7;
            this.l0 = -1;
        L61:
            if (this.r == (-1)) goto L63;
            return;
        L63:
            if (this.s == (-1)) goto L65;
            return;
        L65:
            if (this.q == (-1)) goto L67;
            return;
        L67:
            if (this.p != (-1)) goto L95;
            int r17 = this.f;
            if (r17 == (-1)) goto L74;
            this.f0 = r17;
            if (((ViewGroup.MarginLayoutParams) this).rightMargin > 0) goto L80;
            if (r1 <= 0) goto L80;
        L73:
            ((ViewGroup.MarginLayoutParams) this).rightMargin = r1;
        L80:
            int r18 = this.d;
            if (r18 == (-1)) goto L86;
            this.d0 = r18;
            if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0) goto L96;
            if (r0 <= 0) goto L97;
        L85:
            ((ViewGroup.MarginLayoutParams) this).leftMargin = r0;
            return;
        L97:
            return;
        L96:
            return;
        L86:
            int r19 = this.e;
            if (r19 == (-1)) goto L99;
            this.e0 = r19;
            if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0) goto L100;
            if (r0 > 0) goto L85;
            return;
        L100:
            return;
        L99:
            return;
        L74:
            int r110 = this.g;
            if (r110 == (-1)) goto L80;
            this.g0 = r110;
            if (((ViewGroup.MarginLayoutParams) this).rightMargin > 0) goto L80;
            if (r1 <= 0) goto L80;
        L95:
            return;
        L12:
            int r111 = this.q;
            if (r111 == (-1)) goto L15;
            this.g0 = r111;
            goto L11
        L42:
            int r112 = this.p;
            if (r112 == (-1)) goto L45;
            this.e0 = r112;
        L45:
            int r113 = this.q;
            if (r113 == (-1)) goto L48;
            this.d0 = r113;
        L48:
            int r114 = this.r;
            if (r114 == (-1)) goto L51;
            this.f0 = r114;
        L51:
            int r115 = this.s;
            if (r115 == (-1)) goto L54;
            this.g0 = r115;
        L54:
            int r116 = this.x;
            if (r116 == (-1)) goto L57;
            this.h0 = r116;
        L57:
            int r117 = this.y;
            if (r117 == (-1)) goto L61;
            this.i0 = r117;
            goto L61
        L5:
            r11 = false;
            goto L6
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ConstraintWidget.DimensionBehaviour.values().length];
            a = r0;
            r0[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    class b implements androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0031b {
        ConstraintLayout a;
        int b;
        int c;
        int d;
        int e;
        int f;
        int g;
        final /* synthetic */ ConstraintLayout h;

        public b(ConstraintLayout r1, ConstraintLayout r2) {
            this.h = r1;
            this.a = r2;
        }

        private boolean d(int r4, int r5, int r6) {
            if (r4 != r5) goto L5;
            return true;
        L5:
            int r1 = View.MeasureSpec.getMode(r4);
            View.MeasureSpec.getSize(r4);
            int r7 = View.MeasureSpec.getMode(r5);
            int r8 = View.MeasureSpec.getSize(r5);
            if (r7 == 1073741824) goto L8;
            return false;
        L8:
            if (r1 == Integer.MIN_VALUE) goto L10;
            if (r1 == 0) goto L10;
            return false;
        L10:
            if (r6 != r8) goto L15;
            return true;
        L15:
            return false;
        }

        @Override // androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0031b
        public final void a() {
            int r0 = this.a.getChildCount();
            int r1 = 0;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L8;
            View r3 = this.a.getChildAt(r2);
            if ((r3 instanceof Placeholder) == false) goto L7;
            ((Placeholder) r3).b(this.a);
        L7:
            r2 = r2 + 1;
            goto L3
        L8:
            int r4 = ConstraintLayout.access$100(this.a).size();
            if (r4 <= 0) goto L12;
        L10:
            if (r1 >= r4) goto L17;
            ((ConstraintHelper) ConstraintLayout.access$100(this.a).get(r1)).s(this.a);
            r1 = r1 + 1;
            goto L10
        L17:
            return;
        }

        @Override // androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0031b
        @SuppressLint({"WrongCall"})
        public final void b(ConstraintWidget r18, androidx.constraintlayout.solver.widgets.analyzer.b.a r19) {
            if (r18 != null) goto L6;
            return;
        L6:
            if (r18.T() != 8) goto L12;
            if (r18.d0() == true) goto L12;
            r19.e = 0;
            r19.f = 0;
            r19.g = 0;
            return;
        L12:
            if (r18.L() != null) goto L14;
            return;
        L14:
            ConstraintWidget.DimensionBehaviour r3 = r19.a;
            ConstraintWidget.DimensionBehaviour r4 = r19.b;
            int r6 = r19.c;
            int r7 = r19.d;
            int r8 = this.b + this.c;
            int r9 = this.d;
            View r10 = (View) r18.t();
            int[] r11 = a.a;
            int r12 = r11[r3.ordinal()];
            if (r12 == 1) goto L49;
            if (r12 == 2) goto L47;
            if (r12 == 3) goto L46;
            if (r12 == 4) goto L20;
            int r13 = 0;
        L50:
            int r14 = r11[r4.ordinal()];
            if (r14 == 1) goto L87;
            if (r14 != 2) goto L54;
            int r15 = this.g;
            int r16 = -2;
        L86:
            int r17 = ViewGroup.getChildMeasureSpec(r15, r8, r16);
        L88:
            androidx.constraintlayout.solver.widgets.d r20 = (androidx.constraintlayout.solver.widgets.d) r18.L();
            if (r20 != null) goto L91;
        L113:
            ConstraintWidget.DimensionBehaviour r21 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (r3 != r21) goto L116;
            boolean r22 = true;
        L117:
            if (r4 != r21) goto L119;
            boolean r23 = true;
        L120:
            ConstraintWidget.DimensionBehaviour r110 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (r4 != r110) goto L123;
        L126:
            boolean r5 = true;
        L127:
            if (r3 != r110) goto L129;
        L132:
            boolean r24 = true;
        L134:
            if (r22 == true) goto L136;
        L138:
            boolean r111 = false;
        L139:
            if (r23 == true) goto L141;
        L143:
            boolean r112 = false;
        L144:
            if (r10 != null) goto L146;
            return;
        L146:
            LayoutParams r113 = (LayoutParams) r10.getLayoutParams();
            int r114 = r19.j;
            if (r114 == androidx.constraintlayout.solver.widgets.analyzer.b.a.l) goto L159;
            if (r114 == androidx.constraintlayout.solver.widgets.analyzer.b.a.m) goto L159;
            if (r22 == false) goto L159;
            if (r18.p != 0) goto L159;
            if (r23 == false) goto L159;
            if (r18.q != 0) goto L159;
            int r0 = -1;
            int r25 = 0;
            int r115 = 0;
            int r116 = 0;
        L198:
            if (r115 == r0) goto L200;
            boolean r1 = true;
        L202:
            if (r116 == r19.c) goto L204;
        L207:
            boolean r26 = true;
        L208:
            r19.i = r26;
            if (r113.Y == false) goto L211;
            r1 = true;
        L211:
            if (r1 == true) goto L213;
        L217:
            r19.e = r116;
            r19.f = r25;
            r19.h = r1;
            r19.g = r115;
            return;
        L213:
            if (r115 == (-1)) goto L217;
            if (r18.q() == r115) goto L217;
            r19.i = true;
            goto L217
        L204:
            if (r25 != r19.d) goto L207;
            r26 = false;
            goto L208
        L200:
            r1 = false;
        L159:
            if ((r10 instanceof VirtualLayout) == true) goto L161;
        L163:
            r10.measure(r13, r17);
        L164:
            r18.J0(r13, r17);
            int r27 = r10.getMeasuredWidth();
            int r28 = r10.getMeasuredHeight();
            r115 = r10.getBaseline();
            int r117 = r18.s;
            if (r117 <= 0) goto L167;
            r116 = Math.max(r117, r27);
        L168:
            int r29 = r18.t;
            if (r29 <= 0) goto L171;
            r116 = Math.min(r29, r116);
        L171:
            int r30 = r18.v;
            if (r30 <= 0) goto L174;
            r25 = Math.max(r30, r28);
        L175:
            int r31 = r18.w;
            if (r31 <= 0) goto L179;
            r25 = Math.min(r31, r25);
        L179:
            if (i.b(ConstraintLayout.access$000(this.h), 1) == false) goto L181;
        L187:
            if (r27 != r116) goto L192;
            if (r28 != r25) goto L192;
        L190:
            r0 = -1;
        L192:
            if (r27 == r116) goto L194;
            int r32 = View.MeasureSpec.makeMeasureSpec(r116, 1073741824);
        L195:
            if (r28 == r25) goto L197;
            r17 = View.MeasureSpec.makeMeasureSpec(r25, 1073741824);
        L197:
            r10.measure(r32, r17);
            r18.J0(r32, r17);
            r116 = r10.getMeasuredWidth();
            r25 = r10.getMeasuredHeight();
            r115 = r10.getBaseline();
            goto L190
        L194:
            r32 = r13;
            goto L195
        L181:
            if (r111 == false) goto L184;
            if (r5 == false) goto L184;
            r116 = (int) ((r25 * r18.Y) + 0.5f);
        L184:
            if (r112 == false) goto L187;
            if (r24 == false) goto L187;
            r25 = (int) ((r116 / r18.Y) + 0.5f);
            goto L187
        L174:
            r25 = r28;
            goto L175
        L167:
            r116 = r27;
            goto L168
        L161:
            if ((r18 instanceof j) == false) goto L163;
            ((VirtualLayout) r10).x((j) r18, r13, r17);
            goto L164
        L141:
            if (r18.Y <= 0.0f) goto L143;
            r112 = true;
            goto L144
        L136:
            if (r18.Y <= 0.0f) goto L138;
            r111 = true;
            goto L139
        L129:
            if (r3 == ConstraintWidget.DimensionBehaviour.FIXED) goto L132;
            r24 = false;
            goto L134
        L123:
            if (r4 == ConstraintWidget.DimensionBehaviour.FIXED) goto L126;
            r5 = false;
            goto L127
        L119:
            r23 = false;
            goto L120
        L116:
            r22 = false;
            goto L117
        L91:
            if (i.b(ConstraintLayout.access$000(this.h), 256) == false) goto L113;
            if (r10.getMeasuredWidth() != r18.U()) goto L113;
            if (r10.getMeasuredWidth() >= r20.U()) goto L113;
            if (r10.getMeasuredHeight() != r18.y()) goto L113;
            if (r10.getMeasuredHeight() >= r20.y()) goto L113;
            if (r10.getBaseline() != r18.q()) goto L113;
            if (r18.g0() == true) goto L113;
            if (d(r18.D(), r13, r18.U()) == true) goto L107;
        L109:
            boolean r33 = false;
        L110:
            if (r33 == false) goto L113;
            r19.e = r18.U();
            r19.f = r18.y();
            r19.g = r18.q();
            return;
        L107:
            if (d(r18.E(), r17, r18.y()) == false) goto L109;
            r33 = true;
            goto L110
        L54:
            if (r14 != 3) goto L56;
            r15 = this.g;
            r8 = r8 + r18.S();
            r16 = -1;
            goto L86
        L56:
            if (r14 == 4) goto L58;
            r17 = 0;
            goto L88
        L58:
            r17 = ViewGroup.getChildMeasureSpec(this.g, r8, -2);
            if (r18.q != 1) goto L61;
            boolean r34 = true;
        L62:
            int r35 = r19.j;
            if (r35 == androidx.constraintlayout.solver.widgets.analyzer.b.a.l) goto L67;
            if (r35 != androidx.constraintlayout.solver.widgets.analyzer.b.a.m) goto L88;
        L67:
            if (r10.getMeasuredWidth() != r18.U()) goto L69;
            boolean r36 = true;
        L71:
            if (r19.j == androidx.constraintlayout.solver.widgets.analyzer.b.a.m) goto L81;
            if (r34 == false) goto L81;
            if (r34 == false) goto L76;
            if (r36 == true) goto L81;
        L76:
            if ((r10 instanceof Placeholder) == true) goto L81;
            if (r18.i0() == true) goto L81;
            boolean r37 = false;
        L82:
            if (r37 == false) goto L88;
            r7 = r18.y();
        L81:
            r37 = true;
            goto L82
        L69:
            r36 = false;
            goto L71
        L61:
            r34 = false;
        L87:
            r17 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
            goto L88
        L20:
            r13 = ViewGroup.getChildMeasureSpec(this.f, r9, -2);
            if (r18.p != 1) goto L23;
            boolean r38 = true;
        L24:
            int r118 = r19.j;
            if (r118 == androidx.constraintlayout.solver.widgets.analyzer.b.a.l) goto L29;
            if (r118 != androidx.constraintlayout.solver.widgets.analyzer.b.a.m) goto L50;
        L29:
            if (r10.getMeasuredHeight() != r18.y()) goto L31;
            boolean r119 = true;
        L33:
            if (r19.j == androidx.constraintlayout.solver.widgets.analyzer.b.a.m) goto L43;
            if (r38 == false) goto L43;
            if (r38 == false) goto L38;
            if (r119 == true) goto L43;
        L38:
            if ((r10 instanceof Placeholder) == true) goto L43;
            if (r18.h0() == true) goto L43;
            boolean r39 = false;
        L44:
            if (r39 == false) goto L50;
            r6 = r18.U();
        L43:
            r39 = true;
            goto L44
        L31:
            r119 = false;
            goto L33
        L23:
            r38 = false;
            goto L24
        L46:
            int r40 = this.f;
            r9 = r9 + r18.C();
            int r120 = -1;
        L48:
            r13 = ViewGroup.getChildMeasureSpec(r40, r9, r120);
            goto L50
        L47:
            r40 = this.f;
            r120 = -2;
        L49:
            r13 = View.MeasureSpec.makeMeasureSpec(r6, 1073741824);
            goto L50
        }

        public void c(int r1, int r2, int r3, int r4, int r5, int r6) {
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r1;
            this.g = r2;
        }
    }

    public ConstraintLayout(@NonNull Context r4) {
        super(r4);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new androidx.constraintlayout.solver.widgets.d();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new b(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(null, 0, 0);
    }

    public ConstraintLayout(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new androidx.constraintlayout.solver.widgets.d();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new b(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(r4, 0, 0);
    }

    public ConstraintLayout(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new androidx.constraintlayout.solver.widgets.d();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new b(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(r4, r5, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@NonNull Context r3, @Nullable AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.mChildrenByIds = new SparseArray();
        this.mConstraintHelpers = new ArrayList(4);
        this.mLayoutWidget = new androidx.constraintlayout.solver.widgets.d();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray();
        this.mMeasurer = new b(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(r4, r5, r6);
    }

    static /* synthetic */ int access$000(ConstraintLayout r0) {
        return r0.mOptimizationLevel;
    }

    static /* synthetic */ ArrayList access$100(ConstraintLayout r0) {
        return r0.mConstraintHelpers;
    }

    private int getPaddingWidth() {
        int r0 = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int r2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        if (r2 > 0) goto L5;
        return r0;
    L5:
        return r2;
    }

    private final ConstraintWidget getTargetWidget(int r2) {
        if (r2 == 0) goto L4;
        View r0 = this.mChildrenByIds.get(r2);
        if (r0 != null) goto L13;
        r0 = findViewById(r2);
        if (r0 == null) goto L13;
        if (r0 == this) goto L13;
        if (r0.getParent() != this) goto L13;
        onViewAdded(r0);
    L13:
        if (r0 == this) goto L15;
        if (r0 != null) goto L19;
        return null;
    L19:
        return ((LayoutParams) r0.getLayoutParams()).n0;
    L15:
        return this.mLayoutWidget;
    L4:
        return this.mLayoutWidget;
    }

    private void init(AttributeSet r6, int r7, int r8) {
        this.mLayoutWidget.p0(this);
        this.mLayoutWidget.J1(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (r6 == null) goto L37;
        TypedArray r9 = getContext().obtainStyledAttributes(r6, new int[]{R.attr.orientation, R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom, R.attr.visibility, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.paddingStart, R.attr.paddingEnd, R.attr.elevation, com.live.party.R.attr.barrierAllowsGoneWidgets, com.live.party.R.attr.barrierDirection, com.live.party.R.attr.barrierMargin, com.live.party.R.attr.chainUseRtl, com.live.party.R.attr.constraintSet, com.live.party.R.attr.constraint_referenced_ids, com.live.party.R.attr.constraint_referenced_tags, com.live.party.R.attr.flow_firstHorizontalBias, com.live.party.R.attr.flow_firstHorizontalStyle, com.live.party.R.attr.flow_firstVerticalBias, com.live.party.R.attr.flow_firstVerticalStyle, com.live.party.R.attr.flow_horizontalAlign, com.live.party.R.attr.flow_horizontalBias, com.live.party.R.attr.flow_horizontalGap, com.live.party.R.attr.flow_horizontalStyle, com.live.party.R.attr.flow_lastHorizontalBias, com.live.party.R.attr.flow_lastHorizontalStyle, com.live.party.R.attr.flow_lastVerticalBias, com.live.party.R.attr.flow_lastVerticalStyle, com.live.party.R.attr.flow_maxElementsWrap, com.live.party.R.attr.flow_verticalAlign, com.live.party.R.attr.flow_verticalBias, com.live.party.R.attr.flow_verticalGap, com.live.party.R.attr.flow_verticalStyle, com.live.party.R.attr.flow_wrapMode, com.live.party.R.attr.layoutDescription, com.live.party.R.attr.layout_constrainedHeight, com.live.party.R.attr.layout_constrainedWidth, com.live.party.R.attr.layout_constraintBaseline_creator, com.live.party.R.attr.layout_constraintBaseline_toBaselineOf, com.live.party.R.attr.layout_constraintBottom_creator, com.live.party.R.attr.layout_constraintBottom_toBottomOf, com.live.party.R.attr.layout_constraintBottom_toTopOf, com.live.party.R.attr.layout_constraintCircle, com.live.party.R.attr.layout_constraintCircleAngle, com.live.party.R.attr.layout_constraintCircleRadius, com.live.party.R.attr.layout_constraintDimensionRatio, com.live.party.R.attr.layout_constraintEnd_toEndOf, com.live.party.R.attr.layout_constraintEnd_toStartOf, com.live.party.R.attr.layout_constraintGuide_begin, com.live.party.R.attr.layout_constraintGuide_end, com.live.party.R.attr.layout_constraintGuide_percent, com.live.party.R.attr.layout_constraintHeight_default, com.live.party.R.attr.layout_constraintHeight_max, com.live.party.R.attr.layout_constraintHeight_min, com.live.party.R.attr.layout_constraintHeight_percent, com.live.party.R.attr.layout_constraintHorizontal_bias, com.live.party.R.attr.layout_constraintHorizontal_chainStyle, com.live.party.R.attr.layout_constraintHorizontal_weight, com.live.party.R.attr.layout_constraintLeft_creator, com.live.party.R.attr.layout_constraintLeft_toLeftOf, com.live.party.R.attr.layout_constraintLeft_toRightOf, com.live.party.R.attr.layout_constraintRight_creator, com.live.party.R.attr.layout_constraintRight_toLeftOf, com.live.party.R.attr.layout_constraintRight_toRightOf, com.live.party.R.attr.layout_constraintStart_toEndOf, com.live.party.R.attr.layout_constraintStart_toStartOf, com.live.party.R.attr.layout_constraintTag, com.live.party.R.attr.layout_constraintTop_creator, com.live.party.R.attr.layout_constraintTop_toBottomOf, com.live.party.R.attr.layout_constraintTop_toTopOf, com.live.party.R.attr.layout_constraintVertical_bias, com.live.party.R.attr.layout_constraintVertical_chainStyle, com.live.party.R.attr.layout_constraintVertical_weight, com.live.party.R.attr.layout_constraintWidth_default, com.live.party.R.attr.layout_constraintWidth_max, com.live.party.R.attr.layout_constraintWidth_min, com.live.party.R.attr.layout_constraintWidth_percent, com.live.party.R.attr.layout_editor_absoluteX, com.live.party.R.attr.layout_editor_absoluteY, com.live.party.R.attr.layout_goneMarginBottom, com.live.party.R.attr.layout_goneMarginEnd, com.live.party.R.attr.layout_goneMarginLeft, com.live.party.R.attr.layout_goneMarginRight, com.live.party.R.attr.layout_goneMarginStart, com.live.party.R.attr.layout_goneMarginTop, com.live.party.R.attr.layout_optimizationLevel}, r7, r8);
        int r10 = r9.getIndexCount();
        int r1 = 0;
    L5:
        if (r1 >= r10) goto L36;
        int r2 = r9.getIndex(r1);
        if (r2 != 9) goto L10;
        this.mMinWidth = r9.getDimensionPixelOffset(r2, this.mMinWidth);
    L35:
        r1 = r1 + 1;
        goto L5
    L10:
        if (r2 != 10) goto L13;
        this.mMinHeight = r9.getDimensionPixelOffset(r2, this.mMinHeight);
        goto L35
    L13:
        if (r2 != 7) goto L16;
        this.mMaxWidth = r9.getDimensionPixelOffset(r2, this.mMaxWidth);
        goto L35
    L16:
        if (r2 != 8) goto L19;
        this.mMaxHeight = r9.getDimensionPixelOffset(r2, this.mMaxHeight);
        goto L35
    L19:
        if (r2 != 90) goto L22;
        this.mOptimizationLevel = r9.getInt(r2, this.mOptimizationLevel);
        goto L35
    L22:
        if (r2 != 39) goto L29;
        int r3 = r9.getResourceId(r2, 0);
        if (r3 == 0) goto L35;
        parseLayoutDescription(r3);     // Catch: Resources.NotFoundException -> L27
    L27:
        this.mConstraintLayoutSpec = null;
        goto L35
    L29:
        if (r2 != 18) goto L35;
        int r4 = r9.getResourceId(r2, 0);
        androidx.constraintlayout.widget.b r5 = new androidx.constraintlayout.widget.b();     // Catch: Resources.NotFoundException -> L33
        this.mConstraintSet = r5;     // Catch: Resources.NotFoundException -> L33
        r5.C(getContext(), r4);     // Catch: Resources.NotFoundException -> L33
    L34:
        this.mConstraintSetId = r4;
    L33:
        this.mConstraintSet = null;
        goto L34
    L36:
        r9.recycle();
    L37:
        this.mLayoutWidget.K1(this.mOptimizationLevel);
    }

    private void markHierarchyDirty() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    private void setChildrenConstraints() {
        boolean r6 = isInEditMode();
        int r7 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L10;
        ConstraintWidget r2 = getViewWidget(getChildAt(r1));
        if (r2 == null) goto L8;
        r2.k0();
    L8:
        r1 = r1 + 1;
        goto L3
    L10:
        if (r6 == false) goto L20;
        int r3 = 0;
    L12:
        if (r3 >= r7) goto L20;
        View r4 = getChildAt(r3);
        String r5 = getResources().getResourceName(r4.getId());     // Catch: Resources.NotFoundException -> L54
        setDesignInformation(0, r5, Integer.valueOf(r4.getId()));     // Catch: Resources.NotFoundException -> L54
        int r8 = r5.indexOf(47);     // Catch: Resources.NotFoundException -> L54
        if (r8 == (-1)) goto L17;
        r5 = r5.substring(r8 + 1);     // Catch: Resources.NotFoundException -> L54
    L17:
        getTargetWidget(r4.getId()).q0(r5);     // Catch: Resources.NotFoundException -> L54
    L18:
        r3 = r3 + 1;
    L20:
        if (this.mConstraintSetId == (-1)) goto L29;
        int r9 = 0;
    L22:
        if (r9 >= r7) goto L29;
        View r10 = getChildAt(r9);
        if (r10.getId() != this.mConstraintSetId) goto L28;
        if ((r10 instanceof Constraints) == false) goto L28;
        this.mConstraintSet = ((Constraints) r10).getConstraintSet();
    L28:
        r9 = r9 + 1;
    L29:
        androidx.constraintlayout.widget.b r11 = this.mConstraintSet;
        if (r11 == null) goto L32;
        r11.f(this, true);
    L32:
        this.mLayoutWidget.h1();
        int r12 = this.mConstraintHelpers.size();
        if (r12 <= 0) goto L37;
        int r13 = 0;
    L35:
        if (r13 >= r12) goto L37;
        this.mConstraintHelpers.get(r13).v(this);
        r13 = r13 + 1;
    L37:
        int r14 = 0;
    L38:
        if (r14 >= r7) goto L43;
        View r15 = getChildAt(r14);
        if ((r15 instanceof Placeholder) == false) goto L42;
        ((Placeholder) r15).c(this);
    L42:
        r14 = r14 + 1;
        goto L38
    L43:
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        int r16 = 0;
    L44:
        if (r16 >= r7) goto L46;
        View r17 = getChildAt(r16);
        ConstraintWidget r18 = getViewWidget(r17);
        this.mTempMapIdToWidget.put(r17.getId(), r18);
        r16 = r16 + 1;
        goto L44
    L46:
        int r19 = 0;
    L47:
        if (r19 >= r7) goto L53;
        View r20 = getChildAt(r19);
        ConstraintWidget r21 = getViewWidget(r20);
        if (r21 == null) goto L52;
        LayoutParams r22 = (LayoutParams) r20.getLayoutParams();
        this.mLayoutWidget.a(r21);
        applyConstraintsFromLayoutParams(r6, r20, r21, r22, this.mTempMapIdToWidget);
    L52:
        r19 = r19 + 1;
        goto L47
    }

    private boolean updateHierarchy() {
        int r0 = getChildCount();
        boolean r1 = false;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (getChildAt(r2).isLayoutRequested() == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        r1 = true;
    L8:
        if (r1 == false) goto L10;
        setChildrenConstraints();
    L10:
        return r1;
    }

    @Override // android.view.ViewGroup
    public void addView(View r1, int r2, ViewGroup.LayoutParams r3) {
        super.addView(r1, r2, r3);
    }

    protected void applyConstraintsFromLayoutParams(boolean r19, View r20, ConstraintWidget r21, LayoutParams r22, SparseArray<ConstraintWidget> r23) {
        r22.c();
        r22.o0 = false;
        r21.X0(r20.getVisibility());
        if (r22.b0 == false) goto L5;
        r21.H0(true);
        r21.X0(8);
    L5:
        r21.p0(r20);
        if ((r20 instanceof ConstraintHelper) == false) goto L9;
        ((ConstraintHelper) r20).q(r21, this.mLayoutWidget.D1());
    L9:
        if (r22.Z == false) goto L17;
        f r1 = (f) r21;
        int r2 = r22.k0;
        int r3 = r22.l0;
        float r4 = r22.m0;
        if (r4 == (-1.0f)) goto L13;
        r1.m1(r4);
        return;
    L13:
        if (r2 == (-1)) goto L15;
        r1.k1(r2);
        return;
    L15:
        if (r3 == (-1)) goto L114;
        r1.l1(r3);
        return;
    L114:
        return;
    L17:
        int r5 = r22.d0;
        int r6 = r22.e0;
        int r13 = r22.f0;
        int r14 = r22.g0;
        int r7 = r22.h0;
        int r15 = r22.i0;
        float r8 = r22.j0;
        int r9 = r22.m;
        if (r9 == (-1)) goto L22;
        ConstraintWidget r10 = r23.get(r9);
        if (r10 == null) goto L78;
        r21.l(r10, r22.o, r22.n);
    L78:
        if (r19 == false) goto L85;
        int r11 = r22.Q;
        if (r11 == (-1)) goto L82;
    L83:
        r21.P0(r11, r22.R);
        goto L85
    L82:
        if (r22.R != (-1)) goto L83;
    L85:
        if (r22.W == false) goto L87;
        r21.D0(ConstraintWidget.DimensionBehaviour.FIXED);
        r21.Y0(((ViewGroup.MarginLayoutParams) r22).width);
        if (((ViewGroup.MarginLayoutParams) r22).width != (-2)) goto L98;
        r21.D0(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
    L98:
        if (r22.X == false) goto L100;
        r21.U0(ConstraintWidget.DimensionBehaviour.FIXED);
        r21.z0(((ViewGroup.MarginLayoutParams) r22).height);
        if (((ViewGroup.MarginLayoutParams) r22).height != (-2)) goto L110;
        r21.U0(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
    L110:
        r21.r0(r22.B);
        r21.F0(r22.E);
        r21.W0(r22.F);
        r21.B0(r22.G);
        r21.S0(r22.H);
        r21.E0(r22.I, r22.K, r22.M, r22.O);
        r21.V0(r22.f809J, r22.L, r22.N, r22.P);
        return;
    L100:
        if (((ViewGroup.MarginLayoutParams) r22).height == (-1)) goto L102;
        r21.U0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
        r21.z0(0);
        goto L110
    L102:
        if (r22.U == false) goto L104;
        ConstraintWidget.DimensionBehaviour r12 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
    L105:
        r21.U0(r12);
        ConstraintAnchor r16 = r21.p(ConstraintAnchor.Type.TOP);
        r16.g = ((ViewGroup.MarginLayoutParams) r22).topMargin;
        ConstraintAnchor r17 = r21.p(ConstraintAnchor.Type.BOTTOM);
        r17.g = ((ViewGroup.MarginLayoutParams) r22).bottomMargin;
        goto L110
    L104:
        r12 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
        goto L105
    L87:
        if (((ViewGroup.MarginLayoutParams) r22).width == (-1)) goto L89;
        r21.D0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
        r21.Y0(0);
        goto L98
    L89:
        if (r22.T == false) goto L91;
        ConstraintWidget.DimensionBehaviour r18 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
    L92:
        r21.D0(r18);
        ConstraintAnchor r24 = r21.p(ConstraintAnchor.Type.LEFT);
        r24.g = ((ViewGroup.MarginLayoutParams) r22).leftMargin;
        ConstraintAnchor r25 = r21.p(ConstraintAnchor.Type.RIGHT);
        r25.g = ((ViewGroup.MarginLayoutParams) r22).rightMargin;
        goto L98
    L91:
        r18 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
        goto L92
    L22:
        if (r5 == (-1)) goto L27;
        ConstraintWidget r26 = r23.get(r5);
        if (r26 == null) goto L26;
        ConstraintAnchor.Type r27 = ConstraintAnchor.Type.LEFT;
        ConstraintAnchor.Type r28 = r27;
        float r110 = r8;
        int r29 = ((ViewGroup.MarginLayoutParams) r22).leftMargin;
    L32:
        r21.a0(r28, r26, r27, r29, r7);
    L33:
        if (r13 == (-1)) goto L37;
        ConstraintWidget r30 = r23.get(r13);
        if (r30 == null) goto L42;
        ConstraintAnchor.Type r31 = ConstraintAnchor.Type.RIGHT;
        ConstraintAnchor.Type r32 = ConstraintAnchor.Type.LEFT;
        int r33 = ((ViewGroup.MarginLayoutParams) r22).rightMargin;
    L41:
        r21.a0(r31, r30, r32, r33, r15);
    L42:
        int r34 = r22.h;
        if (r34 == (-1)) goto L47;
        ConstraintWidget r35 = r23.get(r34);
        if (r35 == null) goto L53;
        ConstraintAnchor.Type r36 = ConstraintAnchor.Type.TOP;
        int r37 = ((ViewGroup.MarginLayoutParams) r22).topMargin;
        int r38 = r22.u;
        ConstraintAnchor.Type r39 = r36;
    L52:
        r21.a0(r39, r35, r36, r37, r38);
    L53:
        int r40 = r22.j;
        if (r40 == (-1)) goto L58;
        ConstraintWidget r41 = r23.get(r40);
        if (r41 == null) goto L64;
        ConstraintAnchor.Type r42 = ConstraintAnchor.Type.BOTTOM;
        ConstraintAnchor.Type r43 = ConstraintAnchor.Type.TOP;
        int r44 = ((ViewGroup.MarginLayoutParams) r22).bottomMargin;
        int r45 = r22.w;
    L63:
        r21.a0(r42, r41, r43, r44, r45);
    L64:
        int r46 = r22.l;
        if (r46 == (-1)) goto L72;
        View r47 = this.mChildrenByIds.get(r46);
        ConstraintWidget r48 = r23.get(r22.l);
        if (r48 == null) goto L72;
        if (r47 == null) goto L72;
        if ((r47.getLayoutParams() instanceof LayoutParams) == false) goto L72;
        LayoutParams r49 = (LayoutParams) r47.getLayoutParams();
        r22.Y = true;
        r49.Y = true;
        ConstraintAnchor.Type r50 = ConstraintAnchor.Type.BASELINE;
        r21.p(r50).b(r48.p(r50), 0, -1, true);
        r21.y0(true);
        r49.n0.y0(true);
        r21.p(ConstraintAnchor.Type.TOP).q();
        r21.p(ConstraintAnchor.Type.BOTTOM).q();
    L72:
        float r51 = r110;
        if (r51 < 0.0f) goto L75;
        r21.A0(r51);
    L75:
        float r52 = r22.A;
        if (r52 < 0.0f) goto L78;
        r21.R0(r52);
        goto L78
    L58:
        int r53 = r22.k;
        if (r53 == (-1)) goto L64;
        r41 = r23.get(r53);
        if (r41 == null) goto L64;
        r43 = ConstraintAnchor.Type.BOTTOM;
        r44 = ((ViewGroup.MarginLayoutParams) r22).bottomMargin;
        r45 = r22.w;
        r42 = r43;
        goto L63
    L47:
        int r54 = r22.i;
        if (r54 == (-1)) goto L53;
        r35 = r23.get(r54);
        if (r35 == null) goto L53;
        r39 = ConstraintAnchor.Type.TOP;
        r36 = ConstraintAnchor.Type.BOTTOM;
        r37 = ((ViewGroup.MarginLayoutParams) r22).topMargin;
        r38 = r22.u;
        goto L52
    L37:
        if (r14 == (-1)) goto L42;
        r30 = r23.get(r14);
        if (r30 == null) goto L42;
        r32 = ConstraintAnchor.Type.RIGHT;
        r33 = ((ViewGroup.MarginLayoutParams) r22).rightMargin;
        r31 = r32;
        goto L41
    L26:
        r110 = r8;
        goto L33
    L27:
        r110 = r8;
        if (r6 == (-1)) goto L33;
        r26 = r23.get(r6);
        if (r26 == null) goto L33;
        r28 = ConstraintAnchor.Type.LEFT;
        r27 = ConstraintAnchor.Type.RIGHT;
        r29 = ((ViewGroup.MarginLayoutParams) r22).leftMargin;
        goto L32
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r21) {
        ArrayList<ConstraintHelper> r1 = this.mConstraintHelpers;
        if (r1 == null) goto L9;
        int r2 = r1.size();
        if (r2 <= 0) goto L9;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        this.mConstraintHelpers.get(r3).t(this);
        r3 = r3 + 1;
    L9:
        super.dispatchDraw(r21);
        if (isInEditMode() == false) goto L24;
        int r4 = getChildCount();
        float r5 = getWidth();
        float r6 = getHeight();
        int r7 = 0;
    L12:
        if (r7 >= r4) goto L32;
        View r8 = getChildAt(r7);
        if (r8.getVisibility() == 8) goto L23;
        Object r9 = r8.getTag();
        if (r9 == null) goto L23;
        if ((r9 instanceof String) == false) goto L23;
        String[] r10 = ((String) r9).split(",");
        if (r10.length != 4) goto L23;
        int r11 = Integer.parseInt(r10[0]);
        int r12 = Integer.parseInt(r10[1]);
        int r13 = Integer.parseInt(r10[2]);
        int r14 = (int) ((r11 / 1080.0f) * r5);
        int r15 = (int) ((r12 / 1920.0f) * r6);
        int r16 = (int) ((Integer.parseInt(r10[3]) / 1920.0f) * r6);
        Paint r17 = new Paint();
        r17.setColor(-65536);
        float r18 = r14;
        float r19 = r15;
        float r20 = r14 + ((int) ((r13 / 1080.0f) * r5));
        r21.drawLine(r18, r19, r20, r19, r17);
        float r22 = r15 + r16;
        r21.drawLine(r20, r19, r20, r22, r17);
        r21.drawLine(r20, r22, r18, r22, r17);
        r21.drawLine(r18, r22, r18, r19, r17);
        r17.setColor(-16711936);
        r21.drawLine(r18, r19, r20, r22, r17);
        r21.drawLine(r18, r22, r20, r19, r17);
    L23:
        r7 = r7 + 1;
        goto L12
    L32:
        return;
    }

    public void fillMetrics(e r2) {
        this.mLayoutWidget.v1(r2);
    }

    @Override // android.view.View
    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return generateLayoutParams(r1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return new LayoutParams(r2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    public Object getDesignInformation(int r1, Object r2) {
        if (r1 == 0) goto L4;
        return null;
    L4:
        if ((r2 instanceof String) == false) goto L13;
        String r3 = (String) r2;
        HashMap<String, Integer> r4 = this.mDesignIds;
        if (r4 != null) goto L8;
        return null;
    L8:
        if (r4.containsKey(r3) == true) goto L10;
        return null;
    L10:
        return this.mDesignIds.get(r3);
    L13:
        return null;
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.x1();
    }

    public View getViewById(int r2) {
        return this.mChildrenByIds.get(r2);
    }

    public final ConstraintWidget getViewWidget(View r1) {
        if (r1 == this) goto L4;
        if (r1 != null) goto L8;
        return null;
    L8:
        return ((LayoutParams) r1.getLayoutParams()).n0;
    L4:
        return this.mLayoutWidget;
    }

    protected boolean isRtl() {
        if ((getContext().getApplicationInfo().flags & 4194304) == 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        return false;
    L8:
        if (1 != getLayoutDirection()) goto L12;
        return true;
    L12:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    public void loadLayoutDescription(int r4) {
        if (r4 != 0) goto L9;
    L6:
        this.mConstraintLayoutSpec = null;
        return;
    L9:
        this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.a(getContext(), this, r4);     // Catch: Resources.NotFoundException -> L8
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        int r11 = getChildCount();
        boolean r12 = isInEditMode();
        int r13 = 0;
        int r14 = 0;
    L3:
        if (r14 >= r11) goto L23;
        View r15 = getChildAt(r14);
        LayoutParams r0 = (LayoutParams) r15.getLayoutParams();
        ConstraintWidget r1 = r0.n0;
        if (r15.getVisibility() != 8) goto L15;
        if (r0.Z == true) goto L15;
        if (r0.a0 == true) goto L15;
        if (r0.c0 == true) goto L15;
        if (r12 == true) goto L15;
    L22:
        r14 = r14 + 1;
    L15:
        if (r0.b0 == true) goto L22;
        int r2 = r1.V();
        int r3 = r1.W();
        int r4 = r1.U() + r2;
        int r5 = r1.y() + r3;
        r15.layout(r2, r3, r4, r5);
        if ((r15 instanceof Placeholder) == false) goto L22;
        View r16 = ((Placeholder) r15).getContent();
        if (r16 == null) goto L22;
        r16.setVisibility(0);
        r16.layout(r2, r3, r4, r5);
        goto L22
    L23:
        int r17 = this.mConstraintHelpers.size();
        if (r17 <= 0) goto L27;
    L25:
        if (r13 >= r17) goto L35;
        this.mConstraintHelpers.get(r13).r(this);
        r13 = r13 + 1;
        goto L25
    L35:
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r9, int r10) {
        if (this.mDirtyHierarchy == true) goto L11;
        int r0 = getChildCount();
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L11;
        if (getChildAt(r2).isLayoutRequested() == true) goto L8;
        r2 = r2 + 1;
        goto L5
    L8:
        this.mDirtyHierarchy = true;
    L11:
        if (this.mDirtyHierarchy == true) goto L28;
        int r1 = this.mOnMeasureWidthMeasureSpec;
        if (r1 == r9) goto L15;
    L18:
        if (r1 != r9) goto L28;
        if (View.MeasureSpec.getMode(r9) != 1073741824) goto L28;
        if (View.MeasureSpec.getMode(r10) != Integer.MIN_VALUE) goto L28;
        if (View.MeasureSpec.getMode(this.mOnMeasureHeightMeasureSpec) != Integer.MIN_VALUE) goto L28;
        if (View.MeasureSpec.getSize(r10) < this.mLayoutWidget.y()) goto L28;
        this.mOnMeasureWidthMeasureSpec = r9;
        this.mOnMeasureHeightMeasureSpec = r10;
    L16:
        resolveMeasuredDimension(r9, r10, this.mLayoutWidget.U(), this.mLayoutWidget.y(), this.mLayoutWidget.E1(), this.mLayoutWidget.C1());
        return;
    L15:
        if (this.mOnMeasureHeightMeasureSpec != r10) goto L18;
    L28:
        this.mOnMeasureWidthMeasureSpec = r9;
        this.mOnMeasureHeightMeasureSpec = r10;
        this.mLayoutWidget.L1(isRtl());
        if (this.mDirtyHierarchy == false) goto L33;
        this.mDirtyHierarchy = false;
        if (updateHierarchy() == false) goto L33;
        this.mLayoutWidget.N1();
    L33:
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, r9, r10);
        goto L16
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View r4) {
        super.onViewAdded(r4);
        ConstraintWidget r0 = getViewWidget(r4);
        if ((r4 instanceof Guideline) == false) goto L8;
        if ((r0 instanceof f) == true) goto L8;
        LayoutParams r1 = (LayoutParams) r4.getLayoutParams();
        f r2 = new f();
        r1.n0 = r2;
        r1.Z = true;
        r2.n1(r1.S);
    L8:
        if ((r4 instanceof ConstraintHelper) == false) goto L12;
        ConstraintHelper r3 = (ConstraintHelper) r4;
        r3.w();
        ((LayoutParams) r4.getLayoutParams()).a0 = true;
        if (this.mConstraintHelpers.contains(r3) == true) goto L12;
        this.mConstraintHelpers.add(r3);
    L12:
        this.mChildrenByIds.put(r4.getId(), r4);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View r3) {
        super.onViewRemoved(r3);
        this.mChildrenByIds.remove(r3.getId());
        ConstraintWidget r0 = getViewWidget(r3);
        this.mLayoutWidget.g1(r0);
        this.mConstraintHelpers.remove(r3);
        this.mDirtyHierarchy = true;
    }

    protected void parseLayoutDescription(int r3) {
        this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.a(getContext(), this, r3);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View r1) {
        super.removeView(r1);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    protected void resolveMeasuredDimension(int r3, int r4, int r5, int r6, boolean r7, boolean r8) {
        b r0 = this.mMeasurer;
        int r1 = r0.e;
        int r9 = View.resolveSizeAndState(r5 + r0.d, r3, 0);
        int r10 = View.resolveSizeAndState(r6 + r1, r4, 0) & 16777215;
        int r11 = this.mMaxWidth;
        int r12 = Math.min(r11, r9 & 16777215);
        int r13 = Math.min(this.mMaxHeight, r10);
        if (r7 == false) goto L5;
        r12 = r12 | 16777216;
    L5:
        if (r8 == false) goto L7;
        r13 = r13 | 16777216;
    L7:
        setMeasuredDimension(r12, r13);
        this.mLastMeasureWidth = r12;
        this.mLastMeasureHeight = r13;
    }

    protected void resolveSystem(androidx.constraintlayout.solver.widgets.d r21, int r22, int r23, int r24) {
        int r9 = View.MeasureSpec.getMode(r23);
        int r0 = View.MeasureSpec.getSize(r23);
        int r11 = View.MeasureSpec.getMode(r24);
        int r1 = View.MeasureSpec.getSize(r24);
        int r19 = Math.max(0, getPaddingTop());
        int r16 = Math.max(0, getPaddingBottom());
        int r2 = r19 + r16;
        int r4 = getPaddingWidth();
        this.mMeasurer.c(r23, r24, r19, r16, r4, r2);
        int r5 = Math.max(0, getPaddingStart());
        int r7 = Math.max(0, getPaddingEnd());
        if (r5 > 0) goto L8;
        if (r7 > 0) goto L8;
        int r15 = Math.max(0, getPaddingLeft());
    L11:
        int r10 = r0 - r4;
        int r12 = r1 - r2;
        setSelfDimensionBehaviour(r21, r9, r10, r11, r12);
        r21.F1(r22, r9, r10, r11, r12, this.mLastMeasureWidth, this.mLastMeasureHeight, r15, r19);
        return;
    L8:
        if (isRtl() == false) goto L10;
        r15 = r7;
        goto L11
    L10:
        r15 = r5;
        goto L11
    }

    public void setConstraintSet(androidx.constraintlayout.widget.b r1) {
        this.mConstraintSet = r1;
    }

    public void setDesignInformation(int r2, Object r3, Object r4) {
        if (r2 == 0) goto L4;
        return;
    L4:
        if ((r3 instanceof String) == true) goto L6;
        return;
    L6:
        if ((r4 instanceof Integer) == true) goto L8;
        return;
    L8:
        if (this.mDesignIds != null) goto L10;
        this.mDesignIds = new HashMap();
    L10:
        String r5 = (String) r3;
        int r6 = r5.indexOf("/");
        if (r6 == (-1)) goto L13;
        r5 = r5.substring(r6 + 1);
    L13:
        int r7 = ((Integer) r4).intValue();
        this.mDesignIds.put(r5, Integer.valueOf(r7));
    }

    @Override // android.view.View
    public void setId(int r3) {
        this.mChildrenByIds.remove(getId());
        super.setId(r3);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int r2) {
        if (r2 != this.mMaxHeight) goto L5;
        return;
    L5:
        this.mMaxHeight = r2;
        requestLayout();
    }

    public void setMaxWidth(int r2) {
        if (r2 != this.mMaxWidth) goto L5;
        return;
    L5:
        this.mMaxWidth = r2;
        requestLayout();
    }

    public void setMinHeight(int r2) {
        if (r2 != this.mMinHeight) goto L5;
        return;
    L5:
        this.mMinHeight = r2;
        requestLayout();
    }

    public void setMinWidth(int r2) {
        if (r2 != this.mMinWidth) goto L5;
        return;
    L5:
        this.mMinWidth = r2;
        requestLayout();
    }

    public void setOnConstraintsChanged(c r2) {
        androidx.constraintlayout.widget.a r0 = this.mConstraintLayoutSpec;
        if (r0 == null) goto L6;
        r0.c(r2);
        return;
    }

    public void setOptimizationLevel(int r2) {
        this.mOptimizationLevel = r2;
        this.mLayoutWidget.K1(r2);
    }

    protected void setSelfDimensionBehaviour(androidx.constraintlayout.solver.widgets.d r8, int r9, int r10, int r11, int r12) {
        b r0 = this.mMeasurer;
        int r1 = r0.e;
        int r2 = r0.d;
        ConstraintWidget.DimensionBehaviour r3 = ConstraintWidget.DimensionBehaviour.FIXED;
        int r4 = getChildCount();
        if (r9 == Integer.MIN_VALUE) goto L12;
        if (r9 == 0) goto L9;
        if (r9 == 1073741824) goto L8;
        ConstraintWidget.DimensionBehaviour r13 = r3;
    L7:
        r10 = 0;
    L15:
        if (r11 == Integer.MIN_VALUE) goto L23;
        if (r11 == 0) goto L20;
        if (r11 == 1073741824) goto L19;
    L18:
        r12 = 0;
    L27:
        if (r10 == r8.U()) goto L29;
    L30:
        r8.B1();
    L31:
        r8.Z0(0);
        r8.a1(0);
        r8.L0(this.mMaxWidth - r2);
        r8.K0(this.mMaxHeight - r1);
        r8.O0(0);
        r8.N0(0);
        r8.D0(r13);
        r8.Y0(r10);
        r8.U0(r3);
        r8.z0(r12);
        r8.O0(this.mMinWidth - r2);
        r8.N0(this.mMinHeight - r1);
        return;
    L29:
        if (r12 == r8.y()) goto L31;
    L19:
        r12 = Math.min(this.mMaxHeight - r1, r12);
        goto L27
    L20:
        r3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r4 != 0) goto L18;
    L25:
        r12 = Math.max(0, this.mMinHeight);
        goto L27
    L23:
        r3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r4 != 0) goto L27;
    L8:
        r10 = Math.min(this.mMaxWidth - r2, r10);
        r13 = r3;
        goto L15
    L9:
        r13 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r4 != 0) goto L7;
    L14:
        r10 = Math.max(0, this.mMinWidth);
        goto L15
    L12:
        r13 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r4 != 0) goto L15;
        goto L14
    }

    public void setState(int r2, int r3, int r4) {
        androidx.constraintlayout.widget.a r0 = this.mConstraintLayoutSpec;
        if (r0 == null) goto L6;
        r0.d(r2, r3, r4);
        return;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
