package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final enum ProtoSyntax extends Enum<ProtoSyntax> {
    private static final /* synthetic */ ProtoSyntax[] $VALUES = null;
    public static final ProtoSyntax PROTO2 = null;
    public static final ProtoSyntax PROTO3 = null;

    private static /* synthetic */ ProtoSyntax[] $values() {
        return new ProtoSyntax[]{PROTO2, PROTO3};
    }

    static {
        PROTO2 = new ProtoSyntax("PROTO2", 0);
        PROTO3 = new ProtoSyntax("PROTO3", 1);
        $VALUES = $values();
    }

    private ProtoSyntax(String r1, int r2) {
        super(r1, r2);
    }

    public static ProtoSyntax valueOf(String r1) {
        return (ProtoSyntax) Enum.valueOf(ProtoSyntax.class, r1);
    }

    public static ProtoSyntax[] values() {
        return (ProtoSyntax[]) $VALUES.clone();
    }
}
