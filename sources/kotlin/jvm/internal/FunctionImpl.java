package kotlin.jvm.internal;

import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
@Deprecated
public abstract class FunctionImpl implements kotlin.g, Serializable, Function0, Function1, Function2, kotlin.jvm.functions.n, kotlin.jvm.functions.o, kotlin.jvm.functions.p, kotlin.jvm.functions.q, kotlin.jvm.functions.r, kotlin.jvm.functions.s, kotlin.jvm.functions.t, kotlin.jvm.functions.a, kotlin.jvm.functions.b, kotlin.jvm.functions.c, kotlin.jvm.functions.d, kotlin.jvm.functions.e, kotlin.jvm.functions.f, kotlin.jvm.functions.g, kotlin.jvm.functions.h, kotlin.jvm.functions.i, kotlin.jvm.functions.j, kotlin.jvm.functions.k, kotlin.jvm.functions.l, kotlin.jvm.functions.m {
    public FunctionImpl() {
    }

    private void checkArity(int r2) {
        if (getArity() == r2) goto L6;
        throwWrongArity(r2);
        return;
    }

    private void throwWrongArity(int r4) {
        throw new IllegalStateException("Wrong function arity, expected: " + r4 + ", actual: " + getArity());
    }

    public abstract int getArity();

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        checkArity(0);
        return invokeVararg(new Object[0]);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object r3) {
        checkArity(1);
        return invokeVararg(new Object[]{r3});
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object r3, Object r4) {
        checkArity(2);
        return invokeVararg(new Object[]{r3, r4});
    }

    @Override // kotlin.jvm.functions.n
    public Object invoke(Object r3, Object r4, Object r5) {
        checkArity(3);
        return invokeVararg(new Object[]{r3, r4, r5});
    }

    @Override // kotlin.jvm.functions.o
    public Object invoke(Object r3, Object r4, Object r5, Object r6) {
        checkArity(4);
        return invokeVararg(new Object[]{r3, r4, r5, r6});
    }

    @Override // kotlin.jvm.functions.p
    public Object invoke(Object r3, Object r4, Object r5, Object r6, Object r7) {
        checkArity(5);
        return invokeVararg(new Object[]{r3, r4, r5, r6, r7});
    }

    @Override // kotlin.jvm.functions.q
    public Object invoke(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8) {
        checkArity(6);
        return invokeVararg(new Object[]{r3, r4, r5, r6, r7, r8});
    }

    @Override // kotlin.jvm.functions.r
    public Object invoke(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9) {
        checkArity(7);
        return invokeVararg(new Object[]{r3, r4, r5, r6, r7, r8, r9});
    }

    public Object invoke(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10) {
        checkArity(8);
        return invokeVararg(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10});
    }

    public Object invoke(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11) {
        checkArity(9);
        return invokeVararg(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11});
    }

    public Object invoke(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12) {
        checkArity(10);
        return invokeVararg(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12});
    }

    public Object invoke(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13) {
        checkArity(11);
        return invokeVararg(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13});
    }

    public Object invoke(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14) {
        checkArity(12);
        return invokeVararg(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14});
    }

    public Object invoke(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15) {
        checkArity(13);
        return invokeVararg(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15});
    }

    public Object invoke(Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15, Object r16, Object r17) {
        checkArity(14);
        return invokeVararg(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17});
    }

    public Object invoke(Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15, Object r16, Object r17, Object r18) {
        checkArity(15);
        return invokeVararg(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18});
    }

    public Object invoke(Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15, Object r16, Object r17, Object r18, Object r19) {
        checkArity(16);
        return invokeVararg(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19});
    }

    public Object invoke(Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15, Object r16, Object r17, Object r18, Object r19, Object r20) {
        checkArity(17);
        return invokeVararg(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20});
    }

    public Object invoke(Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15, Object r16, Object r17, Object r18, Object r19, Object r20, Object r21) {
        checkArity(18);
        return invokeVararg(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21});
    }

    public Object invoke(Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15, Object r16, Object r17, Object r18, Object r19, Object r20, Object r21, Object r22) {
        checkArity(19);
        return invokeVararg(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22});
    }

    public Object invoke(Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15, Object r16, Object r17, Object r18, Object r19, Object r20, Object r21, Object r22, Object r23) {
        checkArity(20);
        return invokeVararg(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23});
    }

    public Object invoke(Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15, Object r16, Object r17, Object r18, Object r19, Object r20, Object r21, Object r22, Object r23, Object r24) {
        checkArity(21);
        return invokeVararg(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24});
    }

    public Object invoke(Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15, Object r16, Object r17, Object r18, Object r19, Object r20, Object r21, Object r22, Object r23, Object r24, Object r25) {
        checkArity(22);
        return invokeVararg(new Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25});
    }

    public Object invokeVararg(Object... r1) {
        throw new UnsupportedOperationException();
    }
}
