package com.google.protobuf.nano;

import com.google.protobuf.nano.b;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<M extends b<M>> extends h {
    protected d unknownFieldData;

    public b() {
    }

    @Override // com.google.protobuf.nano.h
    public M clone() throws CloneNotSupportedException {
        M r0 = (M) super.clone();
        f.cloneUnknownFieldData(this, r0);
        return r0;
    }

    @Override // com.google.protobuf.nano.h
    public /* bridge */ /* synthetic */ h clone() throws CloneNotSupportedException {
        return clone();
    }

    @Override // com.google.protobuf.nano.h
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object mo23clone() throws CloneNotSupportedException {
        return clone();
    }

    @Override // com.google.protobuf.nano.h
    protected int computeSerializedSize() {
        int r1 = 0;
        if (this.unknownFieldData == null) goto L11;
        int r0 = 0;
    L6:
        if (r1 >= this.unknownFieldData.size()) goto L9;
        r0 = r0 + this.unknownFieldData.dataAt(r1).computeSerializedSize();
        r1 = r1 + 1;
        goto L6
    L9:
        return r0;
    L11:
        return 0;
    }

    public final <T> T getExtension(c<M, T> r4) {
        d r0 = this.unknownFieldData;
        if (r0 != null) goto L5;
        return null;
    L5:
        e r1 = r0.get(k.getTagFieldNumber(r4.tag));
        if (r1 != null) goto L9;
        return null;
    L9:
        return (T) r1.getValue(r4);
    }

    public final boolean hasExtension(c<M, ?> r3) {
        d r0 = this.unknownFieldData;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.get(k.getTagFieldNumber(r3.tag)) == null) goto L9;
        return true;
    L9:
        return false;
    }

    public final <T> M setExtension(c<M, T> r4, T r5) {
        int r0 = k.getTagFieldNumber(r4.tag);
        e r1 = null;
        if (r5 != null) goto L9;
        d r6 = this.unknownFieldData;
        if (r6 == null) goto L16;
        r6.remove(r0);
        if (this.unknownFieldData.isEmpty() == false) goto L16;
        this.unknownFieldData = null;
    L16:
        return this;
    L9:
        d r2 = this.unknownFieldData;
        if (r2 != null) goto L12;
        this.unknownFieldData = new d();
    L13:
        if (r1 != null) goto L15;
        this.unknownFieldData.put(r0, new e(r4, r5));
        goto L16
    L15:
        r1.setValue(r4, r5);
        goto L16
    L12:
        r1 = r2.get(r0);
        goto L13
    }

    protected final boolean storeUnknownField(a r4, int r5) throws IOException {
        int r0 = r4.getPosition();
        if (r4.skipField(r5) == true) goto L6;
        return false;
    L6:
        int r1 = k.getTagFieldNumber(r5);
        j r2 = new j(r5, r4.getData(r0, r4.getPosition() - r0));
        e r6 = null;
        d r7 = this.unknownFieldData;
        if (r7 != null) goto L9;
        this.unknownFieldData = new d();
    L10:
        if (r6 != null) goto L12;
        r6 = new e();
        this.unknownFieldData.put(r1, r6);
    L12:
        r6.addUnknownField(r2);
        return true;
    L9:
        r6 = r7.get(r1);
        goto L10
    }

    @Override // com.google.protobuf.nano.h
    public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
        if (this.unknownFieldData != null) goto L5;
        return;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= this.unknownFieldData.size()) goto L9;
        this.unknownFieldData.dataAt(r0).writeTo(r3);
        r0 = r0 + 1;
        goto L7
    }
}
