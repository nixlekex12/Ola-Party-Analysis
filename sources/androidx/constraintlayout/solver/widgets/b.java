package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [androidx.constraintlayout.solver.d] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [androidx.constraintlayout.solver.SolverVariable] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    static void a(d r37, androidx.constraintlayout.solver.d r38, int r39, int r40, c r41) {
        ConstraintWidget r10 = r41.a;
        ConstraintWidget r11 = r41.c;
        ConstraintWidget r12 = r41.b;
        ConstraintWidget r13 = r41.d;
        ConstraintWidget r2 = r41.e;
        float r3 = r41.k;
        if (r37.U[r39] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L5;
        boolean r4 = true;
    L7:
        if (r39 != 0) goto L17;
        int r7 = r2.B0;
        if (r7 != 0) goto L11;
        boolean r8 = true;
    L12:
        if (r7 != 1) goto L14;
        boolean r15 = true;
    L15:
        if (r7 == 2) goto L25;
    L26:
        boolean r5 = false;
    L27:
        boolean r16 = r15;
        boolean r9 = false;
        boolean r17 = r8;
        ?? r14 = r10;
    L28:
        Object r20 = null;
        if (r9 == true) goto L81;
        ConstraintAnchor r6 = r14.R[r40];
        if (r5 == false) goto L33;
        int r18 = 1;
    L34:
        int r22 = r6.f();
        ConstraintWidget.DimensionBehaviour r19 = r14.U[r39];
        float r24 = r3;
        ConstraintWidget.DimensionBehaviour r21 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r19 == r21) goto L37;
    L39:
        boolean r110 = false;
    L40:
        ConstraintAnchor r23 = r6.f;
        if (r23 == null) goto L44;
        if (r14 == r10) goto L44;
        r22 = r22 + r23.f();
    L44:
        int r25 = r22;
        if (r5 == false) goto L50;
        if (r14 == r10) goto L50;
        if (r14 == r12) goto L50;
        r18 = 8;
    L50:
        ConstraintAnchor r111 = r6.f;
        ConstraintWidget r26 = r2;
        if (r111 == null) goto L60;
        if (r14 != r12) goto L54;
        r38.h(r6.i, r111.i, r25, 6);
    L55:
        if (r110 == false) goto L58;
        if (r5 == true) goto L58;
        int r27 = 5;
    L59:
        r38.e(r6.i, r6.f.i, r25, r27);
    L61:
        if (r4 == true) goto L63;
    L69:
        ConstraintAnchor r28 = r14.R[r40 + 1].f;
        if (r28 == null) goto L77;
        ConstraintWidget r29 = r28.d;
        ConstraintAnchor r30 = r29.R[r40].f;
        if (r30 == null) goto L77;
        if (r30.d != r14) goto L77;
        r20 = r29;
    L77:
        if (r20 == null) goto L79;
        r14 = r20;
        r9 = r9;
    L80:
        r17 = r17;
        r3 = r24;
        r2 = r26;
        r10 = r10;
        r14 = r14;
        goto L28
    L79:
        r9 = true;
        goto L80
    L63:
        if (r14.T() != 8) goto L65;
    L67:
        int r31 = 0;
    L68:
        r38.h(r14.R[r40].i, r37.R[r40].i, r31, 8);
        goto L69
    L65:
        if (r14.U[r39] != r21) goto L67;
        ConstraintAnchor[] r32 = r14.R;
        r31 = 0;
        r38.h(r32[r40 + 1].i, r32[r40].i, 0, 5);
    L58:
        r27 = r18;
        goto L59
    L54:
        r38.h(r6.i, r111.i, r25, 8);
        goto L55
    L60:
        r10 = r10;
        goto L61
    L37:
        if (r14.r[r39] != 0) goto L39;
        r110 = true;
        goto L40
    L33:
        r18 = 4;
        goto L34
    L81:
        ConstraintWidget r210 = r2;
        float r211 = r3;
        ConstraintWidget r212 = r10;
        boolean r213 = r17;
        if (r13 == null) goto L103;
        int r33 = r40 + 1;
        if (r11.R[r33].f == null) goto L103;
        ConstraintAnchor r34 = r13.R[r33];
        if (r13.U[r39] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L88;
    L90:
        boolean r35 = false;
    L91:
        if (r35 == false) goto L97;
        if (r5 == true) goto L97;
        ConstraintAnchor r36 = r34.f;
        if (r36.d != r37) goto L97;
        r38.e(r34.i, r36.i, -r34.f(), 5);
    L101:
        r38.j(r34.i, r11.R[r33].f.i, -r34.f(), 6);
    L97:
        if (r5 == false) goto L101;
        ConstraintAnchor r42 = r34.f;
        if (r42.d != r37) goto L101;
        r38.e(r34.i, r42.i, -r34.f(), 4);
        goto L101
    L88:
        if (r13.r[r39] != 0) goto L90;
        r35 = true;
    L103:
        if (r4 == false) goto L105;
        int r43 = r40 + 1;
        SolverVariable r0 = r37.R[r43].i;
        ConstraintAnchor r44 = r11.R[r43];
        r38.h(r0, r44.i, r44.f(), 8);
    L105:
        ArrayList<ConstraintWidget> r1 = r41.h;
        if (r1 == null) goto L134;
        int r45 = r1.size();
        if (r45 <= 1) goto L134;
        if (r41.r == true) goto L112;
    L114:
        float r46 = r211;
    L115:
        float r47 = 0.0f;
        ConstraintWidget r48 = null;
        int r49 = 0;
        float r214 = 0.0f;
    L116:
        if (r49 >= r45) goto L134;
        ConstraintWidget r50 = r1.get(r49);
        float r112 = r50.F0[r39];
        if (r112 >= r47) goto L125;
        if (r41.t == false) goto L122;
        ConstraintAnchor[] r51 = r50.R;
        r38.e(r51[r40 + 1].i, r51[r40].i, 0, 4);
    L127:
        r1 = r1;
    L133:
        r49 = r49 + 1;
        r1 = r1;
        r47 = 0.0f;
        goto L116
    L122:
        r112 = 1.0f;
    L125:
        if (r112 != r47) goto L129;
        ConstraintAnchor[] r52 = r50.R;
        r38.e(r52[r40 + 1].i, r52[r40].i, 0, 8);
        goto L127
    L129:
        if (r48 == null) goto L132;
        ConstraintAnchor[] r53 = r48.R;
        SolverVariable r113 = r53[r40].i;
        int r114 = r40 + 1;
        SolverVariable r54 = r53[r114].i;
        ConstraintAnchor[] r55 = r50.R;
        SolverVariable r115 = r55[r40].i;
        SolverVariable r56 = r55[r114].i;
        androidx.constraintlayout.solver.b r57 = r38.r();
        r57.l(r214, r46, r112, r113, r54, r115, r56);
        r38.d(r57);
    L132:
        r48 = r50;
        r214 = r112;
        goto L133
    L112:
        if (r41.t == true) goto L114;
        r46 = r41.j;
    L134:
        if (r12 == null) goto L154;
        if (r12 == r13) goto L137;
        if (r5 == false) goto L154;
    L137:
        ConstraintAnchor r58 = r212.R[r40];
        int r59 = r40 + 1;
        ConstraintAnchor r60 = r11.R[r59];
        ConstraintAnchor r61 = r58.f;
        if (r61 == null) goto L140;
        SolverVariable r62 = r61.i;
    L141:
        ConstraintAnchor r63 = r60.f;
        if (r63 == null) goto L144;
        SolverVariable r64 = r63.i;
    L145:
        ConstraintAnchor r65 = r12.R[r40];
        ConstraintAnchor r66 = r13.R[r59];
        if (r62 == null) goto L284;
        if (r64 == null) goto L284;
        if (r39 != 0) goto L151;
        float r67 = r210.j0;
    L152:
        int r68 = r65.f();
        SolverVariable r69 = r62;
        r38.c(r65.i, r69, r68, r67, r64, r66.i, r66.f(), 7);
        goto L284
    L151:
        r67 = r210.k0;
    L284:
        if (r213 == true) goto L286;
        if (r16 == true) goto L286;
        return;
    L286:
        if (r12 == null) goto L324;
        if (r12 == r13) goto L325;
        ConstraintAnchor[] r70 = r12.R;
        ConstraintAnchor r71 = r70[r40];
        int r72 = r40 + 1;
        ConstraintAnchor r73 = r13.R[r72];
        ConstraintAnchor r74 = r71.f;
        if (r74 == null) goto L291;
        SolverVariable r75 = r74.i;
    L292:
        ConstraintAnchor r76 = r73.f;
        if (r76 == null) goto L295;
        ?? r77 = r76.i;
    L296:
        if (r11 == r13) goto L301;
        ConstraintAnchor r78 = r11.R[r72].f;
        if (r78 == null) goto L300;
        r20 = r78.i;
    L300:
        r77 = r20;
    L301:
        if (r12 != r13) goto L303;
        r73 = r70[r72];
    L303:
        if (r75 == null) goto L326;
        if (r77 == 0) goto L327;
        int r79 = r71.f();
        int r80 = r13.R[r72].f();
        r38.c(r71.i, r75, r79, 0.5f, r77, r73.i, r80, 5);
        return;
    L327:
        return;
    L326:
        return;
    L295:
        r77 = 0;
        goto L296
    L291:
        r75 = null;
        goto L292
    L325:
        return;
    L324:
        return;
    L144:
        r64 = null;
        goto L145
    L140:
        r62 = null;
    L154:
        if (r213 == false) goto L217;
        if (r12 == null) goto L217;
        int r81 = r41.j;
        if (r81 > 0) goto L159;
    L161:
        boolean r116 = false;
    L162:
        ConstraintWidget r117 = r12;
        ConstraintWidget r118 = r117;
    L163:
        if (r117 == null) goto L284;
        ConstraintWidget r82 = r117.H0[r39];
    L165:
        if (r82 == null) goto L170;
        if (r82.T() != 8) goto L170;
        r82 = r82.H0[r39];
    L170:
        if (r82 != null) goto L174;
        if (r117 == r13) goto L174;
    L214:
        if (r117.T() == 8) goto L216;
        r118 = r117;
    L216:
        r117 = r82;
    L174:
        ConstraintAnchor r83 = r117.R[r40];
        SolverVariable r84 = r83.i;
        ConstraintAnchor r85 = r83.f;
        if (r85 == null) goto L177;
        SolverVariable r86 = r85.i;
    L178:
        if (r118 == r117) goto L181;
        ConstraintAnchor r87 = r118.R[r40 + 1];
    L180:
        r86 = r87.i;
    L187:
        int r88 = r83.f();
        int r89 = r40 + 1;
        int r90 = r117.R[r89].f();
        if (r82 == null) goto L190;
        ConstraintAnchor r91 = r82.R[r40];
        SolverVariable r92 = r91.i;
        SolverVariable r93 = r117.R[r89].i;
        SolverVariable r94 = r92;
    L195:
        if (r91 == null) goto L197;
        r90 = r90 + r91.f();
    L197:
        if (r118 == null) goto L199;
        r88 = r88 + r118.R[r89].f();
    L199:
        if (r84 == null) goto L214;
        if (r86 == null) goto L214;
        if (r94 == null) goto L214;
        if (r93 == null) goto L214;
        if (r117 != r12) goto L205;
        r88 = r12.R[r40].f();
    L205:
        int r95 = r88;
        if (r117 != r13) goto L208;
        int r119 = r13.R[r89].f();
    L209:
        if (r116 == false) goto L211;
        int r215 = 8;
    L212:
        r38.c(r84, r86, r95, 0.5f, r94, r93, r119, r215);
        goto L214
    L211:
        r215 = 5;
        goto L212
    L208:
        r119 = r90;
        goto L209
    L190:
        r91 = r11.R[r89].f;
        if (r91 == null) goto L193;
        r94 = r91.i;
    L194:
        r93 = r117.R[r89].i;
        goto L195
    L193:
        r94 = null;
        goto L194
    L181:
        if (r117 != r12) goto L187;
        if (r118 != r117) goto L187;
        r87 = r212.R[r40].f;
        if (r87 != null) goto L180;
        r86 = null;
        goto L187
    L177:
        r86 = null;
        goto L178
    L159:
        if (r41.i != r81) goto L161;
        r116 = true;
    L217:
        int r96 = 8;
        if (r16 == false) goto L284;
        if (r12 == null) goto L284;
        int r97 = r41.j;
        if (r97 > 0) goto L223;
    L225:
        boolean r120 = false;
    L226:
        ConstraintWidget r121 = r12;
        ConstraintWidget r122 = r121;
    L227:
        if (r121 == null) goto L273;
        ConstraintWidget r98 = r121.H0[r39];
    L229:
        if (r98 == null) goto L233;
        if (r98.T() != r96) goto L233;
        r98 = r98.H0[r39];
    L233:
        if (r121 == r12) goto L267;
        if (r121 == r13) goto L267;
        if (r98 == null) goto L267;
        if (r98 != r13) goto L238;
        ConstraintWidget r99 = null;
    L239:
        ConstraintAnchor r100 = r121.R[r40];
        SolverVariable r101 = r100.i;
        ConstraintAnchor r102 = r100.f;
        if (r102 == null) goto L242;
        SolverVariable r103 = r102.i;
    L242:
        int r104 = r40 + 1;
        SolverVariable r105 = r122.R[r104].i;
        int r106 = r100.f();
        int r107 = r121.R[r104].f();
        if (r99 == null) goto L248;
        ConstraintAnchor r108 = r99.R[r40];
        SolverVariable r109 = r108.i;
        ConstraintAnchor r123 = r108.f;
        if (r123 != null) goto L253;
        SolverVariable r124 = null;
    L254:
        if (r108 == null) goto L256;
        r107 = r107 + r108.f();
    L256:
        int r125 = r107;
        int r126 = r122.R[r104].f() + r106;
        if (r120 == false) goto L259;
        int r127 = 8;
    L260:
        if (r101 == null) goto L265;
        if (r105 == null) goto L265;
        if (r109 == null) goto L265;
        if (r124 == null) goto L265;
        int r128 = 8;
        r38.c(r101, r105, r126, 0.5f, r109, r124, r125, r127);
    L266:
        r98 = r99;
    L269:
        if (r121.T() != r128) goto L272;
        r121 = r122;
    L272:
        r122 = r121;
        r96 = 8;
        r121 = r98;
    L265:
        r128 = 8;
        goto L266
    L259:
        r127 = 4;
    L253:
        r124 = r123.i;
        goto L254
    L248:
        r108 = r13.R[r40];
        if (r108 == null) goto L251;
        r109 = r108.i;
    L252:
        r123 = r121.R[r104];
        goto L253
    L251:
        r109 = null;
        goto L252
    L238:
        r99 = r98;
    L267:
        r122 = r122;
        r128 = 8;
        goto L269
    L273:
        ConstraintAnchor r129 = r12.R[r40];
        ConstraintAnchor r130 = r212.R[r40].f;
        int r131 = r40 + 1;
        ConstraintAnchor r132 = r13.R[r131];
        ConstraintAnchor r133 = r11.R[r131].f;
        if (r130 == null) goto L280;
        if (r12 == r13) goto L277;
        int r134 = 5;
        r38.e(r129.i, r130.i, r129.f(), 5);
    L281:
        if (r133 == null) goto L284;
        if (r12 == r13) goto L284;
        r38.e(r132.i, r133.i, -r132.f(), r134);
        goto L284
    L277:
        r134 = 5;
        if (r133 == null) goto L281;
        r38.c(r129.i, r130.i, r129.f(), 0.5f, r132.i, r133.i, r132.f(), 5);
        goto L281
    L280:
        r134 = 5;
        goto L281
    L223:
        if (r41.i != r97) goto L225;
        r120 = true;
    L25:
        r5 = true;
        goto L27
    L14:
        r15 = false;
        goto L15
    L11:
        r8 = false;
        goto L12
    L17:
        int r135 = r2.C0;
        if (r135 != 0) goto L20;
        r8 = true;
    L21:
        if (r135 != 1) goto L23;
        r15 = true;
    L24:
        if (r135 != 2) goto L26;
    L23:
        r15 = false;
        goto L24
    L20:
        r8 = false;
        goto L21
    L5:
        r4 = false;
        goto L7
    }

    public static void b(d r6, androidx.constraintlayout.solver.d r7, ArrayList<ConstraintWidget> r8, int r9) {
        int r0 = 0;
        if (r9 != 0) goto L5;
        int r1 = r6.X0;
        c[] r3 = r6.a1;
        int r2 = 0;
    L6:
        if (r0 >= r1) goto L13;
        c r4 = r3[r0];
        r4.a();
        if (r8 != null) goto L10;
    L11:
        a(r6, r7, r9, r2, r4);
    L12:
        r0 = r0 + 1;
        goto L6
    L10:
        if (r8.contains(r4.a) == false) goto L12;
    L13:
        return;
    L5:
        int r5 = r6.Y0;
        r3 = r6.Z0;
        r1 = r5;
        r2 = 2;
        goto L6
    }
}
