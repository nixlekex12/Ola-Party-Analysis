package com.google.protobuf.nano;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class e implements Cloneable {
    private c<?, ?> cachedExtension;
    private List<j> unknownFieldData;
    private Object value;

    e() {
        this.unknownFieldData = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T> e(c<?, T> r1, T r2) {
        this.cachedExtension = r1;
        this.value = r2;
    }

    private byte[] toByteArray() throws IOException {
        byte[] r0 = new byte[computeSerializedSize()];
        writeTo(CodedOutputByteBufferNano.newInstance(r0));
        return r0;
    }

    void addUnknownField(j r2) {
        this.unknownFieldData.add(r2);
    }

    public final e clone() {
        e r0 = new e();
        r0.cachedExtension = this.cachedExtension;     // Catch: CloneNotSupportedException -> L46
        List<j> r1 = this.unknownFieldData;     // Catch: CloneNotSupportedException -> L46
        if (r1 != null) goto L6;
        r0.unknownFieldData = null;     // Catch: CloneNotSupportedException -> L46
    L7:
        Object r2 = this.value;     // Catch: CloneNotSupportedException -> L46
        if (r2 != null) goto L11;
    L45:
        return r0;
    L11:
        if ((r2 instanceof h) == false) goto L15;
        Object r3 = ((h) r2).clone();     // Catch: CloneNotSupportedException -> L46
    L13:
        r0.value = r3;     // Catch: CloneNotSupportedException -> L46
        goto L45
    L15:
        if ((r2 instanceof byte[]) == false) goto L17;
        r3 = ((byte[]) r2).clone();     // Catch: CloneNotSupportedException -> L46
        goto L13
    L17:
        int r4 = 0;
        if ((r2 instanceof byte[][]) == false) goto L24;
        byte[][] r5 = (byte[][]) r2;     // Catch: CloneNotSupportedException -> L46
        byte[][] r6 = new byte[r5.length][];     // Catch: CloneNotSupportedException -> L46
        r0.value = r6;     // Catch: CloneNotSupportedException -> L46
    L21:
        if (r4 >= r5.length) goto L45;
        r6[r4] = (byte[]) r5[r4].clone();     // Catch: CloneNotSupportedException -> L46
        r4 = r4 + 1;     // Catch: CloneNotSupportedException -> L46
        goto L21
    L24:
        if ((r2 instanceof boolean[]) == false) goto L27;
        r3 = ((boolean[]) r2).clone();     // Catch: CloneNotSupportedException -> L46
        goto L13
    L27:
        if ((r2 instanceof int[]) == false) goto L30;
        r3 = ((int[]) r2).clone();     // Catch: CloneNotSupportedException -> L46
        goto L13
    L30:
        if ((r2 instanceof long[]) == false) goto L33;
        r3 = ((long[]) r2).clone();     // Catch: CloneNotSupportedException -> L46
        goto L13
    L33:
        if ((r2 instanceof float[]) == false) goto L36;
        r3 = ((float[]) r2).clone();     // Catch: CloneNotSupportedException -> L46
        goto L13
    L36:
        if ((r2 instanceof double[]) == false) goto L39;
        r3 = ((double[]) r2).clone();     // Catch: CloneNotSupportedException -> L46
        goto L13
    L39:
        if ((r2 instanceof h[]) == false) goto L45;
        h[] r7 = (h[]) r2;     // Catch: CloneNotSupportedException -> L46
        h[] r8 = new h[r7.length];     // Catch: CloneNotSupportedException -> L46
        r0.value = r8;     // Catch: CloneNotSupportedException -> L46
    L42:
        if (r4 >= r7.length) goto L45;
        r8[r4] = r7[r4].clone();     // Catch: CloneNotSupportedException -> L46
        r4 = r4 + 1;
        goto L42
    L6:
        r0.unknownFieldData.addAll(r1);     // Catch: CloneNotSupportedException -> L46
    L46:
        e = move-exception;
        throw new AssertionError(e);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m25clone() throws CloneNotSupportedException {
        return clone();
    }

    int computeSerializedSize() {
        Object r0 = this.value;
        if (r0 != null) goto L12;
        Iterator<j> r1 = this.unknownFieldData.iterator();
        int r2 = 0;
    L7:
        if (r1.hasNext() == false) goto L10;
        r2 = r2 + r1.next().computeSerializedSize();
        goto L7
    L10:
        return r2;
    L12:
        return this.cachedExtension.computeSerializedSize(r0);
    }

    public boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof e) == true) goto L8;
        return false;
    L8:
        e r5 = (e) r4;
        if (this.value != null) goto L11;
    L45:
        List<j> r0 = this.unknownFieldData;
        if (r0 == null) goto L56;
        List<j> r1 = r5.unknownFieldData;
        if (r1 == null) goto L56;
        return r0.equals(r1);
    L56:
        return Arrays.equals(toByteArray(), r5.toByteArray());
    L53:
        e = move-exception;
        throw new IllegalStateException(e);
    L11:
        if (r5.value == null) goto L45;
        c<?, ?> r2 = this.cachedExtension;
        if (r2 == r5.cachedExtension) goto L16;
        return false;
    L16:
        if (r2.clazz.isArray() == false) goto L18;
        Object r3 = this.value;
        if ((r3 instanceof byte[]) == false) goto L24;
        return Arrays.equals((byte[]) r3, (byte[]) r5.value);
    L24:
        if ((r3 instanceof int[]) == false) goto L28;
        return Arrays.equals((int[]) r3, (int[]) r5.value);
    L28:
        if ((r3 instanceof long[]) == false) goto L32;
        return Arrays.equals((long[]) r3, (long[]) r5.value);
    L32:
        if ((r3 instanceof float[]) == false) goto L36;
        return Arrays.equals((float[]) r3, (float[]) r5.value);
    L36:
        if ((r3 instanceof double[]) == false) goto L40;
        return Arrays.equals((double[]) r3, (double[]) r5.value);
    L40:
        if ((r3 instanceof boolean[]) == false) goto L44;
        return Arrays.equals((boolean[]) r3, (boolean[]) r5.value);
    L44:
        return Arrays.deepEquals((Object[]) r3, (Object[]) r5.value);
    L18:
        return this.value.equals(r5.value);
    }

    j getUnknownField(int r3) {
        List<j> r0 = this.unknownFieldData;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r3 < r0.size()) goto L8;
        return null;
    L8:
        return this.unknownFieldData.get(r3);
    }

    int getUnknownFieldSize() {
        List<j> r0 = this.unknownFieldData;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T> T getValue(c<?, T> r2) {
        if (this.value != null) goto L5;
        this.cachedExtension = r2;
        this.value = r2.getValueFrom(this.unknownFieldData);
        this.unknownFieldData = null;
    L11:
        return (T) this.value;
    L5:
        if (this.cachedExtension == r2) goto L11;
        throw new IllegalStateException("Tried to getExtension with a differernt Extension.");
    }

    public int hashCode() {
        return 527 + Arrays.hashCode(toByteArray());
    L6:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T> void setValue(c<?, T> r1, T r2) {
        this.cachedExtension = r1;
        this.value = r2;
        this.unknownFieldData = null;
    }

    void writeTo(CodedOutputByteBufferNano r3) throws IOException {
        Object r0 = this.value;
        if (r0 == null) goto L5;
        this.cachedExtension.writeTo(r0, r3);
        return;
    L5:
        Iterator<j> r1 = this.unknownFieldData.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        r1.next().writeTo(r3);
        goto L7
    }
}
