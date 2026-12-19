package androidx.constraintlayout.solver;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {
    SolverVariable a;
    float b;
    boolean c;
    ArrayList<SolverVariable> d;
    public a e;
    boolean f;

    public interface a {
        SolverVariable a(int r1);

        float b(SolverVariable r1);

        float c(b r1, boolean r2);

        void clear();

        void d(SolverVariable r1, float r2);

        float e(SolverVariable r1, boolean r2);

        void f(float r1);

        void g();

        void h(SolverVariable r1, float r2, boolean r3);

        int i();

        float j(int r1);

        boolean k(SolverVariable r1);
    }

    public b() {
        this.d = new ArrayList();
        this.f = false;
    }

    public b(c r2) {
        this.d = new ArrayList();
        this.f = false;
        this.e = new androidx.constraintlayout.solver.a(this, r2);
    }

    private boolean u(SolverVariable r1, d r2) {
        if (r1.m <= 1) goto L7;
        return false;
    L7:
        return true;
    }

    private SolverVariable w(boolean[] r10, SolverVariable r11) {
        int r0 = this.e.i();
        SolverVariable r2 = null;
        int r3 = 0;
        float r4 = 0.0f;
    L3:
        if (r3 >= r0) goto L19;
        float r5 = this.e.j(r3);
        if (r5 >= 0.0f) goto L18;
        SolverVariable r6 = this.e.a(r3);
        if (r10 != null) goto L9;
    L10:
        if (r6 == r11) goto L18;
        SolverVariable.Type r7 = r6.j;
        if (r7 == SolverVariable.Type.SLACK) goto L16;
        if (r7 != SolverVariable.Type.ERROR) goto L18;
    L16:
        if (r5 >= r4) goto L18;
        r4 = r5;
        r2 = r6;
        goto L18
    L9:
        if (r10[r6.c] == false) goto L10;
    L18:
        r3 = r3 + 1;
        goto L3
    L19:
        return r2;
    }

    public void A(d r4, SolverVariable r5, boolean r6) {
        if (r5.g == true) goto L5;
        return;
    L5:
        this.b += r5.f * this.e.b(r5);
        this.e.e(r5, r6);
        if (r6 == false) goto L9;
        r5.c(this);
    L9:
        if (d.t == true) goto L11;
        return;
    L11:
        if (this.e.i() != 0) goto L15;
        this.f = true;
        r4.a = true;
        return;
    }

    public void B(d r4, b r5, boolean r6) {
        this.b += r5.b * this.e.c(r5, r6);
        if (r6 == false) goto L6;
        r5.a.c(this);
    L6:
        if (d.t == true) goto L8;
        return;
    L8:
        if (this.a != null) goto L10;
        return;
    L10:
        if (this.e.i() != 0) goto L15;
        this.f = true;
        r4.a = true;
        return;
    }

    public void C(d r4, SolverVariable r5, boolean r6) {
        if (r5.n == true) goto L5;
        return;
    L5:
        float r0 = this.e.b(r5);
        this.b += r5.p * r0;
        this.e.e(r5, r6);
        if (r6 == false) goto L8;
        r5.c(this);
    L8:
        this.e.h(r4.n.d[r5.o], r0, r6);
        if (d.t == true) goto L11;
        return;
    L11:
        if (this.e.i() != 0) goto L15;
        this.f = true;
        r4.a = true;
        return;
    }

    public void D(d r9) {
        if (r9.g.length != 0) goto L5;
        return;
    L5:
        boolean r1 = false;
    L7:
        if (r1 == true) goto L33;
        int r3 = this.e.i();
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L18;
        SolverVariable r5 = this.e.a(r4);
        if (r5.d == (-1)) goto L13;
    L16:
        this.d.add(r5);
    L17:
        r4 = r4 + 1;
        goto L9
    L13:
        if (r5.g == true) goto L16;
        if (r5.n == false) goto L17;
    L18:
        int r6 = this.d.size();
        if (r6 > 0) goto L20;
        r1 = true;
        goto L7
    L20:
        int r7 = 0;
    L21:
        if (r7 >= r6) goto L30;
        SolverVariable r8 = this.d.get(r7);
        if (r8.g == false) goto L26;
        A(r9, r8, true);
    L29:
        r7 = r7 + 1;
        goto L21
    L26:
        if (r8.n == false) goto L28;
        C(r9, r8, true);
        goto L29
    L28:
        B(r9, r9.g[r8.d], true);
        goto L29
    L30:
        this.d.clear();
        goto L7
    L33:
        if (d.t == true) goto L35;
        return;
    L35:
        if (this.a != null) goto L37;
        return;
    L37:
        if (this.e.i() != 0) goto L55;
        this.f = true;
        r9.a = true;
        return;
    }

    @Override // androidx.constraintlayout.solver.d.a
    public void a(d.a r6) {
        if ((r6 instanceof b) == false) goto L8;
        b r7 = (b) r6;
        this.a = null;
        this.e.clear();
        int r0 = 0;
    L6:
        if (r0 >= r7.e.i()) goto L10;
        SolverVariable r1 = r7.e.a(r0);
        float r2 = r7.e.j(r0);
        this.e.h(r1, r2, true);
        r0 = r0 + 1;
        goto L6
    L10:
        return;
    }

    @Override // androidx.constraintlayout.solver.d.a
    public SolverVariable b(d r1, boolean[] r2) {
        return w(r2, null);
    }

    @Override // androidx.constraintlayout.solver.d.a
    public void c(SolverVariable r4) {
        int r0 = r4.e;
        float r1 = 1.0f;
        if (r0 != 1) goto L6;
    L17:
        this.e.d(r4, r1);
        return;
    L6:
        if (r0 != 2) goto L9;
        r1 = 1000.0f;
        goto L17
    L9:
        if (r0 != 3) goto L12;
        r1 = 1000000.0f;
        goto L17
    L12:
        if (r0 != 4) goto L15;
        r1 = 1.0E9f;
        goto L17
    L15:
        if (r0 != 5) goto L17;
        r1 = 1.0E12f;
        goto L17
    }

    @Override // androidx.constraintlayout.solver.d.a
    public void clear() {
        this.e.clear();
        this.a = null;
        this.b = 0.0f;
    }

    public b d(d r4, int r5) {
        this.e.d(r4.o(r5, "ep"), 1.0f);
        this.e.d(r4.o(r5, "em"), -1.0f);
        return this;
    }

    b e(SolverVariable r2, int r3) {
        this.e.d(r2, r3);
        return this;
    }

    boolean f(d r3) {
        SolverVariable r4 = g(r3);
        if (r4 != null) goto L5;
        boolean r5 = true;
    L7:
        if (this.e.i() != 0) goto L9;
        this.f = true;
    L9:
        return r5;
    L5:
        x(r4);
        r5 = false;
        goto L7
    }

    SolverVariable g(d r15) {
        int r0 = this.e.i();
        SolverVariable r1 = null;
        SolverVariable r2 = null;
        int r4 = 0;
        boolean r5 = false;
        boolean r6 = false;
        float r7 = 0.0f;
        float r8 = 0.0f;
    L3:
        if (r4 >= r0) goto L28;
        float r9 = this.e.j(r4);
        SolverVariable r10 = this.e.a(r4);
        if (r10.j != SolverVariable.Type.UNRESTRICTED) goto L15;
        if (r1 != null) goto L9;
    L7:
        r5 = u(r10, r15);
        r7 = r9;
        r1 = r10;
    L27:
        r4 = r4 + 1;
        goto L3
    L9:
        if (r7 > r9) goto L7;
        if (r5 == true) goto L27;
        if (u(r10, r15) == false) goto L27;
        r7 = r9;
        r1 = r10;
        r5 = true;
        goto L27
    L15:
        if (r1 != null) goto L27;
        if (r9 >= 0.0f) goto L27;
        if (r2 != null) goto L21;
    L19:
        r6 = u(r10, r15);
        r8 = r9;
        r2 = r10;
        goto L27
    L21:
        if (r8 > r9) goto L19;
        if (r6 == true) goto L27;
        if (u(r10, r15) == false) goto L27;
        r8 = r9;
        r2 = r10;
        r6 = true;
        goto L27
    L28:
        if (r1 == null) goto L30;
        return r1;
    L30:
        return r2;
    }

    @Override // androidx.constraintlayout.solver.d.a
    public SolverVariable getKey() {
        return this.a;
    }

    b h(SolverVariable r6, SolverVariable r7, int r8, float r9, SolverVariable r10, SolverVariable r11, int r12) {
        if (r7 != r10) goto L7;
        this.e.d(r6, 1.0f);
        this.e.d(r11, 1.0f);
        this.e.d(r7, -2.0f);
        return this;
    L7:
        if (r9 != 0.5f) goto L14;
        this.e.d(r6, 1.0f);
        this.e.d(r7, -1.0f);
        this.e.d(r10, -1.0f);
        this.e.d(r11, 1.0f);
        if (r8 > 0) goto L11;
        if (r12 > 0) goto L11;
    L24:
        return this;
    L11:
        int r13 = (-r8) + r12;
    L12:
        float r14 = r13;
    L16:
        this.b = r14;
        goto L24
    L14:
        if (r9 > 0.0f) goto L18;
        this.e.d(r6, -1.0f);
        this.e.d(r7, 1.0f);
        r14 = r8;
        goto L16
    L18:
        if (r9 < 1.0f) goto L20;
        this.e.d(r11, -1.0f);
        this.e.d(r10, 1.0f);
        r13 = -r12;
        goto L12
    L20:
        float r3 = 1.0f - r9;
        this.e.d(r6, r3 * 1.0f);
        this.e.d(r7, r3 * (-1.0f));
        this.e.d(r10, (-1.0f) * r9);
        this.e.d(r11, 1.0f * r9);
        if (r8 > 0) goto L23;
        if (r12 <= 0) goto L24;
    L23:
        r14 = ((-r8) * r3) + (r12 * r9);
        goto L16
    }

    b i(SolverVariable r1, int r2) {
        this.a = r1;
        float r3 = r2;
        r1.f = r3;
        this.b = r3;
        this.f = true;
        return this;
    }

    @Override // androidx.constraintlayout.solver.d.a
    public boolean isEmpty() {
        if (this.a == null) goto L5;
    L9:
        return false;
    L5:
        if (this.b != 0.0f) goto L9;
        if (this.e.i() != 0) goto L9;
        return true;
    }

    b j(SolverVariable r3, SolverVariable r4, float r5) {
        this.e.d(r3, -1.0f);
        this.e.d(r4, r5);
        return this;
    }

    public b k(SolverVariable r3, SolverVariable r4, SolverVariable r5, SolverVariable r6, float r7) {
        this.e.d(r3, -1.0f);
        this.e.d(r4, 1.0f);
        this.e.d(r5, r7);
        this.e.d(r6, -r7);
        return this;
    }

    public b l(float r5, float r6, float r7, SolverVariable r8, SolverVariable r9, SolverVariable r10, SolverVariable r11) {
        this.b = 0.0f;
        if (r6 != 0.0f) goto L5;
    L14:
        this.e.d(r8, 1.0f);
        this.e.d(r9, -1.0f);
        this.e.d(r11, 1.0f);
        this.e.d(r10, -1.0f);
    L15:
        return this;
    L5:
        if (r5 == r7) goto L14;
        if (r5 != 0.0f) goto L11;
        this.e.d(r8, 1.0f);
        this.e.d(r9, -1.0f);
        goto L15
    L11:
        if (r7 != 0.0f) goto L13;
        this.e.d(r10, 1.0f);
        this.e.d(r11, -1.0f);
        goto L15
    L13:
        float r12 = (r5 / r6) / (r7 / r6);
        this.e.d(r8, 1.0f);
        this.e.d(r9, -1.0f);
        this.e.d(r11, r12);
        this.e.d(r10, -r12);
        goto L15
    }

    public b m(SolverVariable r2, int r3) {
        if (r3 >= 0) goto L4;
        this.b = r3 * (-1);
        a r4 = this.e;
        float r0 = 1.0f;
    L5:
        r4.d(r2, r0);
        return this;
    L4:
        this.b = r3;
        r4 = this.e;
        r0 = -1.0f;
        goto L5
    }

    public b n(SolverVariable r3, SolverVariable r4, int r5) {
        boolean r0 = false;
        if (r5 == 0) goto L8;
        if (r5 >= 0) goto L6;
        r5 = r5 * (-1);
        r0 = true;
    L6:
        this.b = r5;
    L8:
        if (r0 == true) goto L10;
        this.e.d(r3, -1.0f);
        this.e.d(r4, 1.0f);
    L11:
        return this;
    L10:
        this.e.d(r3, 1.0f);
        this.e.d(r4, -1.0f);
        goto L11
    }

    public b o(SolverVariable r3, SolverVariable r4, SolverVariable r5, int r6) {
        boolean r0 = false;
        if (r6 == 0) goto L8;
        if (r6 >= 0) goto L6;
        r6 = r6 * (-1);
        r0 = true;
    L6:
        this.b = r6;
    L8:
        if (r0 == true) goto L10;
        this.e.d(r3, -1.0f);
        this.e.d(r4, 1.0f);
        this.e.d(r5, 1.0f);
    L11:
        return this;
    L10:
        this.e.d(r3, 1.0f);
        this.e.d(r4, -1.0f);
        this.e.d(r5, -1.0f);
        goto L11
    }

    public b p(SolverVariable r3, SolverVariable r4, SolverVariable r5, int r6) {
        boolean r0 = false;
        if (r6 == 0) goto L8;
        if (r6 >= 0) goto L6;
        r6 = r6 * (-1);
        r0 = true;
    L6:
        this.b = r6;
    L8:
        if (r0 == true) goto L10;
        this.e.d(r3, -1.0f);
        this.e.d(r4, 1.0f);
        this.e.d(r5, -1.0f);
    L11:
        return this;
    L10:
        this.e.d(r3, 1.0f);
        this.e.d(r4, -1.0f);
        this.e.d(r5, 1.0f);
        goto L11
    }

    public b q(SolverVariable r3, SolverVariable r4, SolverVariable r5, SolverVariable r6, float r7) {
        this.e.d(r5, 0.5f);
        this.e.d(r6, 0.5f);
        this.e.d(r3, -0.5f);
        this.e.d(r4, -0.5f);
        this.b = -r7;
        return this;
    }

    void r() {
        float r0 = this.b;
        if (r0 >= 0.0f) goto L6;
        this.b = r0 * (-1.0f);
        this.e.g();
        return;
    }

    boolean s() {
        SolverVariable r0 = this.a;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.j != SolverVariable.Type.UNRESTRICTED) goto L7;
    L8:
        return true;
    L7:
        if (this.b < 0.0f) goto L9;
        goto L8
    }

    boolean t(SolverVariable r2) {
        return this.e.k(r2);
    }

    public String toString() {
        return z();
    }

    public SolverVariable v(SolverVariable r2) {
        return w(null, r2);
    }

    void x(SolverVariable r4) {
        SolverVariable r0 = this.a;
        if (r0 == null) goto L5;
        this.e.d(r0, -1.0f);
        this.a.d = -1;
        this.a = null;
    L5:
        float r1 = this.e.e(r4, true) * (-1.0f);
        this.a = r4;
        if (r1 != 1.0f) goto L8;
        return;
    L8:
        this.b /= r1;
        this.e.f(r1);
    }

    public void y() {
        this.a = null;
        this.e.clear();
        this.b = 0.0f;
        this.f = false;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    java.lang.String z() {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:341)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.b.z():java.lang.String");
    }
}
