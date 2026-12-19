package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class c extends WidgetRun {
    ArrayList<WidgetRun> k;
    private int l;

    public c(ConstraintWidget r1, int r2) {
        super(r1);
        this.k = new ArrayList();
        this.f = r2;
        q();
    }

    private void q() {
        ConstraintWidget r0 = this.b;
    L3:
        ConstraintWidget r1 = r0.M(this.f);
        ConstraintWidget r2 = r0;
        r0 = r1;
        if (r0 != null) goto L3;
        this.b = r2;
        this.k.add(r2.O(this.f));
        ConstraintWidget r3 = r2.K(this.f);
    L7:
        if (r3 == null) goto L9;
        this.k.add(r3.O(this.f));
        r3 = r3.K(this.f);
        goto L7
    L9:
        Iterator<WidgetRun> r4 = this.k.iterator();
    L11:
        if (r4.hasNext() == false) goto L18;
        WidgetRun r5 = r4.next();
        int r6 = this.f;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L11;
        r5.b.d = this;
        goto L11
    L14:
        r5.b.c = this;
        goto L11
    L18:
        if (this.f == 0) goto L20;
    L22:
        boolean r7 = false;
    L23:
        if (r7 == false) goto L28;
        if (this.k.size() <= 1) goto L28;
        ArrayList<WidgetRun> r8 = this.k;
        this.b = r8.get(r8.size() - 1).b;
    L28:
        if (this.f != 0) goto L30;
        int r9 = this.b.A();
    L31:
        this.l = r9;
        return;
    L30:
        r9 = this.b.Q();
        goto L31
    L20:
        if (((androidx.constraintlayout.solver.widgets.d) this.b.L()).D1() == false) goto L22;
        r7 = true;
        goto L23
    }

    private ConstraintWidget r() {
        int r0 = 0;
    L4:
        if (r0 >= this.k.size()) goto L10;
        WidgetRun r1 = this.k.get(r0);
        if (r1.b.T() != 8) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        return r1.b;
    L10:
        return null;
    }

    private ConstraintWidget s() {
        int r0 = this.k.size() - 1;
    L3:
        if (r0 < 0) goto L9;
        WidgetRun r1 = this.k.get(r0);
        if (r1.b.T() != 8) goto L7;
        r0 = r0 - 1;
        goto L3
    L7:
        return r1.b;
    L9:
        return null;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public void a(d r26) {
        if (this.h.j == true) goto L5;
        return;
    L5:
        if (this.i.j == false) goto L339;
        ConstraintWidget r1 = this.b.L();
        if (r1 != null) goto L10;
    L12:
        boolean r2 = false;
    L13:
        int r3 = this.i.g - this.h.g;
        int r4 = this.k.size();
        int r5 = 0;
    L14:
        int r6 = -1;
        int r7 = 8;
        if (r5 >= r4) goto L19;
        if (this.k.get(r5).b.T() != 8) goto L20;
        r5 = r5 + 1;
    L20:
        int r8 = r4 - 1;
        int r9 = r8;
    L21:
        if (r9 < 0) goto L26;
        if (this.k.get(r9).b.T() != 8) goto L25;
        r9 = r9 - 1;
        goto L21
    L25:
        r6 = r9;
    L26:
        int r10 = 0;
    L28:
        if (r10 >= 2) goto L77;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        int r16 = 0;
        float r17 = 0.0f;
    L30:
        if (r13 >= r4) goto L72;
        WidgetRun r11 = this.k.get(r13);
        if (r11.b.T() == r7) goto L71;
        r16 = r16 + 1;
        if (r13 <= 0) goto L38;
        if (r13 < r5) goto L38;
        r14 = r14 + r11.h.f;
    L38:
        f r12 = r11.e;
        int r18 = r12.g;
        if (r11.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L41;
        boolean r19 = true;
    L42:
        if (r19 == false) goto L54;
        int r110 = this.f;
        if (r110 != 0) goto L49;
        if (r11.b.e.e.j == true) goto L49;
        return;
    L49:
        if (r110 == 1) goto L51;
    L53:
        int r111 = r18;
    L62:
        int r20 = r111;
    L63:
        if (r19 == true) goto L67;
        r15 = r15 + 1;
        float r21 = r11.b.F0[this.f];
        if (r21 < 0.0f) goto L68;
        r17 = r17 + r21;
    L68:
        if (r13 >= r8) goto L71;
        if (r13 >= r6) goto L71;
        r14 = r14 + (-r11.i.f);
        goto L71
    L67:
        r14 = r14 + r20;
        goto L68
    L51:
        if (r11.b.f.e.j == true) goto L53;
        return;
    L54:
        r111 = r18;
        if (r11.a != 1) goto L59;
        if (r10 != 0) goto L59;
        r20 = r12.m;
        r15 = r15 + 1;
    L61:
        r19 = true;
    L59:
        if (r12.j == false) goto L62;
        r20 = r111;
        goto L61
    L41:
        r19 = false;
    L71:
        r13 = r13 + 1;
        r7 = 8;
        goto L30
    L72:
        if (r14 < r3) goto L76;
        if (r15 == 0) goto L76;
        r10 = r10 + 1;
        r7 = 8;
    L76:
        int r22 = r16;
    L78:
        int r23 = this.h.g;
        if (r2 == false) goto L82;
        r23 = this.i.g;
    L82:
        if (r14 <= r3) goto L87;
        int r112 = (int) (((r14 - r3) / 2.0f) + 0.5f);
        if (r2 == false) goto L86;
        r23 = r23 + r112;
        goto L87
    L86:
        r23 = r23 - r112;
    L87:
        if (r15 <= 0) goto L146;
        float r113 = r3 - r14;
        int r114 = (int) ((r113 / r15) + 0.5f);
        int r115 = 0;
        int r116 = 0;
    L89:
        if (r115 >= r4) goto L124;
        WidgetRun r24 = this.k.get(r115);
        int r117 = r114;
        int r25 = r14;
        if (r24.b.T() != 8) goto L94;
    L122:
        boolean r27 = r2;
        int r28 = r22;
        r23 = r23;
        float r29 = r113;
    L123:
        r115 = r115 + 1;
        r114 = r117;
        r14 = r25;
        r23 = r23;
        r113 = r29;
        r2 = r27;
        r22 = r28;
        goto L89
    L94:
        if (r24.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L122;
        f r118 = r24.e;
        if (r118.j == true) goto L122;
        if (r17 <= 0.0f) goto L100;
        int r30 = (int) (((r24.b.F0[this.f] * r113) / r17) + 0.5f);
    L102:
        if (this.f != 0) goto L112;
        ConstraintWidget r119 = r24.b;
        r29 = r113;
        int r120 = r119.t;
        int r121 = r119.s;
        r27 = r2;
        r28 = r22;
        if (r24.a != 1) goto L106;
        int r31 = Math.min(r30, r118.m);
    L107:
        int r32 = Math.max(r121, r31);
        if (r120 <= 0) goto L110;
        r32 = Math.min(r120, r32);
    L110:
        if (r32 != r30) goto L120;
    L121:
        r24.e.d(r30);
    L120:
        r116 = r116 + 1;
        r30 = r32;
        goto L121
    L106:
        r31 = r30;
        goto L107
    L112:
        r27 = r2;
        r28 = r22;
        r29 = r113;
        ConstraintWidget r33 = r24.b;
        int r34 = r33.w;
        int r35 = r33.v;
        if (r24.a != 1) goto L115;
        int r122 = Math.min(r30, r118.m);
    L116:
        r32 = Math.max(r35, r122);
        if (r34 <= 0) goto L119;
        r32 = Math.min(r34, r32);
    L119:
        if (r32 == r30) goto L121;
    L115:
        r122 = r30;
        goto L116
    L100:
        r30 = r117;
        goto L102
    L124:
        boolean r210 = r2;
        int r211 = r22;
        int r212 = r23;
        int r213 = r14;
        if (r116 <= 0) goto L140;
        r15 = r15 - r116;
        int r36 = 0;
        int r37 = 0;
    L127:
        if (r36 >= r4) goto L139;
        WidgetRun r38 = this.k.get(r36);
        if (r38.b.T() == 8) goto L138;
        if (r36 <= 0) goto L134;
        if (r36 < r5) goto L134;
        r37 = r37 + r38.h.f;
    L134:
        r37 = r37 + r38.e.g;
        if (r36 >= r8) goto L138;
        if (r36 >= r6) goto L138;
        r37 = r37 + (-r38.i.f);
    L138:
        r36 = r36 + 1;
        goto L127
    L139:
        r14 = r37;
    L141:
        int r39 = 2;
        if (this.l != 2) goto L147;
        if (r116 != 0) goto L147;
        this.l = 0;
    L147:
        if (r14 <= r3) goto L149;
        this.l = r39;
    L149:
        if (r211 <= 0) goto L153;
        if (r15 != 0) goto L153;
        if (r5 != r6) goto L153;
        this.l = r39;
    L153:
        int r40 = this.l;
        int r41 = r211;
        if (r40 != 1) goto L202;
        if (r41 <= 1) goto L157;
        int r42 = (r3 - r14) / (r41 - 1);
    L160:
        if (r15 <= 0) goto L162;
        r42 = 0;
    L162:
        int r43 = r212;
        int r44 = 0;
    L163:
        if (r44 >= r4) goto L340;
        if (r210 == false) goto L166;
        int r45 = r4 - (r44 + 1);
    L167:
        WidgetRun r46 = this.k.get(r45);
        if (r46.b.T() != 8) goto L170;
        r46.h.d(r43);
        r46.i.d(r43);
    L201:
        r44 = r44 + 1;
        goto L163
    L170:
        if (r44 <= 0) goto L174;
        if (r210 == false) goto L173;
        r43 = r43 - r42;
        goto L174
    L173:
        r43 = r43 + r42;
    L174:
        if (r44 <= 0) goto L180;
        if (r44 < r5) goto L180;
        int r47 = r46.h.f;
        if (r210 == false) goto L179;
        r43 = r43 - r47;
        goto L180
    L179:
        r43 = r43 + r47;
    L180:
        if (r210 == false) goto L182;
        DependencyNode r48 = r46.i;
    L183:
        r48.d(r43);
        f r49 = r46.e;
        int r123 = r49.g;
        if (r46.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L186;
    L188:
        if (r210 == false) goto L190;
        r43 = r43 - r123;
    L191:
        if (r210 == false) goto L193;
        DependencyNode r50 = r46.h;
    L194:
        r50.d(r43);
        r46.g = true;
        if (r44 >= r8) goto L201;
        if (r44 >= r6) goto L201;
        int r51 = -r46.i.f;
        if (r210 == false) goto L200;
        r43 = r43 - r51;
        goto L201
    L200:
        r43 = r43 + r51;
        goto L201
    L193:
        r50 = r46.i;
        goto L194
    L190:
        r43 = r43 + r123;
        goto L191
    L186:
        if (r46.a != 1) goto L188;
        r123 = r49.m;
        goto L188
    L182:
        r48 = r46.h;
        goto L183
    L166:
        r45 = r44;
        goto L167
    L340:
        return;
    L157:
        if (r41 != 1) goto L159;
        r42 = (r3 - r14) / 2;
        goto L160
    L159:
        r42 = 0;
        goto L160
    L202:
        if (r40 != 0) goto L246;
        int r52 = (r3 - r14) / (r41 + 1);
        if (r15 <= 0) goto L206;
        r52 = 0;
    L206:
        int r53 = r212;
        int r54 = 0;
    L207:
        if (r54 >= r4) goto L341;
        if (r210 == false) goto L210;
        int r55 = r4 - (r54 + 1);
    L211:
        WidgetRun r56 = this.k.get(r55);
        if (r56.b.T() != 8) goto L214;
        r56.h.d(r53);
        r56.i.d(r53);
    L244:
        r54 = r54 + 1;
        goto L207
    L214:
        if (r210 == false) goto L216;
        int r57 = r53 - r52;
    L217:
        if (r54 <= 0) goto L223;
        if (r54 < r5) goto L223;
        int r58 = r56.h.f;
        if (r210 == false) goto L222;
        r57 = r57 - r58;
        goto L223
    L222:
        r57 = r57 + r58;
    L223:
        if (r210 == false) goto L225;
        DependencyNode r59 = r56.i;
    L226:
        r59.d(r57);
        f r60 = r56.e;
        int r124 = r60.g;
        if (r56.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L229;
    L231:
        if (r210 == false) goto L233;
        r53 = r57 - r124;
    L234:
        if (r210 == false) goto L236;
        DependencyNode r61 = r56.h;
    L237:
        r61.d(r53);
        if (r54 >= r8) goto L244;
        if (r54 >= r6) goto L244;
        int r62 = -r56.i.f;
        if (r210 == false) goto L243;
        r53 = r53 - r62;
        goto L244
    L243:
        r53 = r53 + r62;
        goto L244
    L236:
        r61 = r56.i;
        goto L237
    L233:
        r53 = r57 + r124;
        goto L234
    L229:
        if (r56.a != 1) goto L231;
        r124 = Math.min(r124, r60.m);
        goto L231
    L225:
        r59 = r56.h;
        goto L226
    L216:
        r57 = r53 + r52;
        goto L217
    L210:
        r55 = r54;
        goto L211
    L341:
        return;
    L246:
        if (r40 == 2) goto L248;
        return;
    L248:
        if (this.f != 0) goto L250;
        float r63 = this.b.z();
    L251:
        if (r210 == false) goto L253;
        r63 = 1.0f - r63;
    L253:
        int r64 = (int) (((r3 - r14) * r63) + 0.5f);
        if (r64 < 0) goto L256;
        if (r15 > 0) goto L256;
    L257:
        if (r210 == false) goto L259;
        int r65 = r212 - r64;
    L260:
        int r66 = 0;
    L261:
        if (r66 >= r4) goto L342;
        if (r210 == false) goto L264;
        int r67 = r4 - (r66 + 1);
    L265:
        WidgetRun r68 = this.k.get(r67);
        if (r68.b.T() != 8) goto L268;
        r68.h.d(r65);
        r68.i.d(r65);
    L296:
        r66 = r66 + 1;
        goto L261
    L268:
        if (r66 <= 0) goto L274;
        if (r66 < r5) goto L274;
        int r69 = r68.h.f;
        if (r210 == false) goto L273;
        r65 = r65 - r69;
        goto L274
    L273:
        r65 = r65 + r69;
    L274:
        if (r210 == false) goto L276;
        DependencyNode r70 = r68.i;
    L277:
        r70.d(r65);
        f r71 = r68.e;
        int r125 = r71.g;
        if (r68.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L283;
        if (r68.a != 1) goto L283;
        r125 = r71.m;
    L283:
        if (r210 == false) goto L285;
        r65 = r65 - r125;
    L286:
        if (r210 == false) goto L288;
        DependencyNode r72 = r68.h;
    L289:
        r72.d(r65);
        if (r66 >= r8) goto L296;
        if (r66 >= r6) goto L296;
        int r73 = -r68.i.f;
        if (r210 == false) goto L295;
        r65 = r65 - r73;
        goto L296
    L295:
        r65 = r65 + r73;
        goto L296
    L288:
        r72 = r68.i;
        goto L289
    L285:
        r65 = r65 + r125;
        goto L286
    L276:
        r70 = r68.h;
        goto L277
    L264:
        r67 = r66;
        goto L265
    L342:
        return;
    L259:
        r65 = r212 + r64;
    L256:
        r64 = 0;
        goto L257
    L250:
        r63 = this.b.P();
        goto L251
    L140:
        r14 = r213;
        goto L141
    L146:
        r210 = r2;
        r211 = r22;
        r212 = r23;
        r39 = 2;
        goto L147
    L77:
        r22 = 0;
        r14 = 0;
        r15 = 0;
        r17 = 0.0f;
        goto L78
    L19:
        r5 = -1;
        goto L20
    L10:
        if ((r1 instanceof androidx.constraintlayout.solver.widgets.d) == false) goto L12;
        r2 = ((androidx.constraintlayout.solver.widgets.d) r1).D1();
        goto L13
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    void d() {
        Iterator<WidgetRun> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().d();
        goto L4
    L6:
        int r1 = this.k.size();
        if (r1 >= 1) goto L9;
        return;
    L9:
        ConstraintWidget r2 = this.k.get(0).b;
        ConstraintWidget r3 = this.k.get(r1 - 1).b;
        if (this.f != 0) goto L21;
        ConstraintAnchor r4 = r2.f808J;
        ConstraintAnchor r5 = r3.L;
        DependencyNode r6 = i(r4, 0);
        int r7 = r4.f();
        ConstraintWidget r8 = r();
        if (r8 == null) goto L14;
        r7 = r8.f808J.f();
    L14:
        if (r6 == null) goto L16;
        b(this.h, r6, r7);
    L16:
        DependencyNode r9 = i(r5, 0);
        int r10 = r5.f();
        ConstraintWidget r11 = s();
        if (r11 == null) goto L19;
        r10 = r11.L.f();
    L19:
        if (r9 != null) goto L30;
    L31:
        this.h.a = this;
        this.i.a = this;
        return;
    L30:
        b(this.i, r9, -r10);
        goto L31
    L21:
        ConstraintAnchor r12 = r2.K;
        ConstraintAnchor r13 = r3.M;
        DependencyNode r14 = i(r12, 1);
        int r15 = r12.f();
        ConstraintWidget r16 = r();
        if (r16 == null) goto L24;
        r15 = r16.K.f();
    L24:
        if (r14 == null) goto L26;
        b(this.h, r14, r15);
    L26:
        r9 = i(r13, 1);
        r10 = r13.f();
        ConstraintWidget r17 = s();
        if (r17 == null) goto L29;
        r10 = r17.M.f();
    L29:
        if (r9 == null) goto L31;
        goto L30
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public void e() {
        int r0 = 0;
    L4:
        if (r0 >= this.k.size()) goto L6;
        this.k.get(r0).e();
        r0 = r0 + 1;
        goto L4
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    void f() {
        this.c = null;
        Iterator<WidgetRun> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().f();
        goto L4
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public long j() {
        int r0 = this.k.size();
        long r1 = 0;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L5;
        WidgetRun r4 = this.k.get(r3);
        r1 = ((r1 + ((long) r4.h.f)) + r4.j()) + ((long) r4.i.f);
        r3 = r3 + 1;
        goto L3
    L5:
        return r1;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    boolean m() {
        int r0 = this.k.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (this.k.get(r2).m() == false) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("ChainRun ");
        if (this.f != 0) goto L5;
        String r1 = "horizontal : ";
    L6:
        r0.append(r1);
        String r2 = r0.toString();
        Iterator<WidgetRun> r3 = this.k.iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        String r4 = r2 + "<";
        r2 = (r4 + r3.next()) + "> ";
        goto L8
    L10:
        return r2;
    L5:
        r1 = "vertical : ";
        goto L6
    }
}
