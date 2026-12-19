package com.tradplus.ads.common.serialization.asm;

/* JADX INFO: loaded from: classes4.dex */
public final class FieldWriter {
    private final int access;
    private final int desc;
    private final int name;
    FieldWriter next;

    public FieldWriter(ClassWriter r2, int r3, String r4, String r5) {
        if (r2.firstField != null) goto L5;
        r2.firstField = this;
    L6:
        r2.lastField = this;
        this.access = r3;
        this.name = r2.newUTF8(r4);
        this.desc = r2.newUTF8(r5);
        return;
    L5:
        r2.lastField.next = this;
        goto L6
    }

    int getSize() {
        return 8;
    }

    void put(ByteVector r3) {
        r3.putShort(this.access & (-393217)).putShort(this.name).putShort(this.desc);
        r3.putShort(0);
    }

    public void visitEnd() {
    }
}
