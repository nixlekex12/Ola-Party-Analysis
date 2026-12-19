package com.tradplus.ads.common.serialization.asm;

/* JADX INFO: loaded from: classes4.dex */
public class MethodWriter implements MethodVisitor {
    private int access;
    private ByteVector code;
    final ClassWriter cw;
    private final int desc;
    int exceptionCount;
    int[] exceptions;
    private int maxLocals;
    private int maxStack;
    private final int name;
    MethodWriter next;

    public MethodWriter(ClassWriter r1, int r2, String r3, String r4, String r5, String[] r6) {
        this.code = new ByteVector();
        if (r1.firstMethod != null) goto L5;
        r1.firstMethod = this;
    L6:
        r1.lastMethod = this;
        this.cw = r1;
        this.access = r2;
        this.name = r1.newUTF8(r3);
        this.desc = r1.newUTF8(r4);
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.length <= 0) goto L16;
        int r7 = r6.length;
        this.exceptionCount = r7;
        this.exceptions = new int[r7];
        int r8 = 0;
    L12:
        if (r8 >= this.exceptionCount) goto L17;
        this.exceptions[r8] = r1.newClassItem(r6[r8]).index;
        r8 = r8 + 1;
        goto L12
    L17:
        return;
    L16:
        return;
    L5:
        r1.lastMethod.next = this;
        goto L6
    }

    final int getSize() {
        if (this.code.length <= 0) goto L5;
        this.cw.newUTF8("Code");
        int r0 = ((this.code.length + 18) + 0) + 8;
    L7:
        if (this.exceptionCount <= 0) goto L10;
        this.cw.newUTF8("Exceptions");
        return r0 + ((this.exceptionCount * 2) + 8);
    L10:
        return r0;
    L5:
        r0 = 8;
        goto L7
    }

    final void put(ByteVector r5) {
        r5.putShort(this.access & (-393217)).putShort(this.name).putShort(this.desc);
        int r1 = 0;
        if (this.code.length <= 0) goto L5;
        int r0 = 1;
    L7:
        if (this.exceptionCount <= 0) goto L9;
        r0 = r0 + 1;
    L9:
        r5.putShort(r0);
        int r2 = this.code.length;
        if (r2 <= 0) goto L13;
        ByteVector r3 = r5.putShort(this.cw.newUTF8("Code"));
        r3.putInt((r2 + 12) + 0);
        r5.putShort(this.maxStack).putShort(this.maxLocals);
        ByteVector r4 = r5.putInt(this.code.length);
        ByteVector r6 = this.code;
        r4.putByteArray(r6.data, 0, r6.length);
        r5.putShort(0);
        r5.putShort(0);
    L13:
        if (this.exceptionCount <= 0) goto L18;
        r5.putShort(this.cw.newUTF8("Exceptions")).putInt((this.exceptionCount * 2) + 2);
        r5.putShort(this.exceptionCount);
    L16:
        if (r1 >= this.exceptionCount) goto L20;
        r5.putShort(this.exceptions[r1]);
        r1 = r1 + 1;
        goto L16
    L20:
        return;
    L18:
        return;
    L5:
        r0 = 0;
        goto L7
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitEnd() {
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitFieldInsn(int r2, String r3, String r4, String r5) {
        Item r6 = this.cw.newFieldItem(r3, r4, r5);
        this.code.put12(r2, r6.index);
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitIincInsn(int r3, int r4) {
        this.code.putByte(132).put11(r3, r4);
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitInsn(int r2) {
        this.code.putByte(r2);
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitIntInsn(int r2, int r3) {
        this.code.put11(r2, r3);
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitJumpInsn(int r5, Label r6) {
        if ((r6.status & 2) != 0) goto L5;
    L9:
        this.code.putByte(r5);
        ByteVector r0 = this.code;
        boolean r2 = true;
        int r1 = r0.length - 1;
        if (r5 == 200) goto L13;
        r2 = false;
    L13:
        r6.put(this, r0, r1, r2);
        return;
    L5:
        if ((r6.position - this.code.length) >= (-32768)) goto L9;
        throw new UnsupportedOperationException();
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitLabel(Label r3) {
        ByteVector r0 = this.code;
        r3.resolve(this, r0.length, r0.data);
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitLdcInsn(Object r3) {
        Item r4 = this.cw.newConstItem(r3);
        int r0 = r4.index;
        int r5 = r4.type;
        if (r5 != 5) goto L5;
    L11:
        ByteVector r6 = this.code;
        int r1 = 20;
    L12:
        r6.put12(r1, r0);
        return;
    L5:
        if (r5 == 6) goto L11;
        if (r0 < 256) goto L10;
        r6 = this.code;
        r1 = 19;
        goto L12
    L10:
        this.code.put11(18, r0);
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitMaxs(int r1, int r2) {
        this.maxStack = r1;
        this.maxLocals = r2;
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitMethodInsn(int r5, String r6, String r7, String r8) {
        if (r5 != 185) goto L5;
        boolean r2 = true;
    L6:
        Item r9 = this.cw.newMethodItem(r6, r7, r8, r2);
        int r10 = r9.intVal;
        if (r2 == false) goto L11;
        if (r10 != 0) goto L10;
        r10 = Type.getArgumentsAndReturnSizes(r8);
        r9.intVal = r10;
    L10:
        this.code.put12(185, r9.index).put11(r10 >> 2, 0);
        return;
    L11:
        this.code.put12(r5, r9.index);
        return;
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitTypeInsn(int r2, String r3) {
        Item r4 = this.cw.newClassItem(r3);
        this.code.put12(r2, r4.index);
    }

    @Override // com.tradplus.ads.common.serialization.asm.MethodVisitor
    public void visitVarInsn(int r3, int r4) {
        if (r4 >= 4) goto L12;
        if (r3 == 169) goto L12;
        if (r3 >= 54) goto L9;
        int r5 = ((r3 - 21) << 2) + 26;
    L10:
        this.code.putByte(r5 + r4);
        return;
    L9:
        r5 = ((r3 - 54) << 2) + 59;
    L12:
        if (r4 < 256) goto L14;
        this.code.putByte(196).put12(r3, r4);
        return;
    L14:
        this.code.put11(r3, r4);
    }
}
