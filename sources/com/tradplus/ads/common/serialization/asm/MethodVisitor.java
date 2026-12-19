package com.tradplus.ads.common.serialization.asm;

/* JADX INFO: loaded from: classes4.dex */
public interface MethodVisitor {
    void visitEnd();

    void visitFieldInsn(int r1, String r2, String r3, String r4);

    void visitIincInsn(int r1, int r2);

    void visitInsn(int r1);

    void visitIntInsn(int r1, int r2);

    void visitJumpInsn(int r1, Label r2);

    void visitLabel(Label r1);

    void visitLdcInsn(Object r1);

    void visitMaxs(int r1, int r2);

    void visitMethodInsn(int r1, String r2, String r3, String r4);

    void visitTypeInsn(int r1, String r2);

    void visitVarInsn(int r1, int r2);
}
