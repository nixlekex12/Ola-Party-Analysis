package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class a1 implements k0 {
    private final m0 defaultInstance;
    private final int flags;
    private final String info;
    private final Object[] objects;

    a1(m0 r4, String r5, Object[] r6) {
        this.defaultInstance = r4;
        this.info = r5;
        this.objects = r6;
        int r7 = r5.charAt(0);
        if (r7 >= 55296) goto L5;
    L4:
        this.flags = r7;
        return;
    L5:
        int r8 = r7 & 8191;
        int r0 = 13;
        int r1 = 1;
    L6:
        int r2 = r1 + 1;
        char r3 = r5.charAt(r1);
        if (r3 < 55296) goto L9;
        r8 = r8 | ((r3 & 8191) << r0);
        r0 = r0 + 13;
        r1 = r2;
        goto L6
    L9:
        r7 = r8 | (r3 << r0);
        goto L4
    }

    @Override // com.google.protobuf.k0
    public m0 getDefaultInstance() {
        return this.defaultInstance;
    }

    Object[] getObjects() {
        return this.objects;
    }

    String getStringInfo() {
        return this.info;
    }

    @Override // com.google.protobuf.k0
    public ProtoSyntax getSyntax() {
        if ((this.flags & 1) != 1) goto L6;
        return ProtoSyntax.PROTO2;
    L6:
        return ProtoSyntax.PROTO3;
    }

    @Override // com.google.protobuf.k0
    public boolean isMessageSetWireFormat() {
        if ((this.flags & 2) != 2) goto L5;
        return true;
    L5:
        return false;
    }
}
