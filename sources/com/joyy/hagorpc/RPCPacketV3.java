package com.joyy.hagorpc;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RPCPacketV3 {

    @JvmField
    public final long a;

    @JvmField
    public final int b;

    @JvmField
    public final int c;

    @JvmField
    public final long d;

    @JvmField
    @NotNull
    public final byte[] e;

    @Metadata
    public static final enum EMsgType extends Enum<EMsgType> {
        private static final /* synthetic */ EMsgType[] $VALUES = null;
        public static final EMsgType MSG_DOWNSTREAM_RELIABLE = null;
        public static final EMsgType MSG_NONE = null;
        public static final EMsgType UNRECOGNIZED = null;
        private final int value;

        private static final /* synthetic */ EMsgType[] $values() {
            return new EMsgType[]{MSG_NONE, MSG_DOWNSTREAM_RELIABLE, UNRECOGNIZED};
        }

        static {
            MSG_NONE = new EMsgType("MSG_NONE", 0, 0);
            MSG_DOWNSTREAM_RELIABLE = new EMsgType("MSG_DOWNSTREAM_RELIABLE", 1, 1);
            UNRECOGNIZED = new EMsgType("UNRECOGNIZED", 2, -1);
            $VALUES = $values();
        }

        private EMsgType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static EMsgType valueOf(String r1) {
            return (EMsgType) Enum.valueOf(EMsgType.class, r1);
        }

        public static EMsgType[] values() {
            return (EMsgType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata
    public static final enum EMsgUnpackType extends Enum<EMsgUnpackType> {
        private static final /* synthetic */ EMsgUnpackType[] $VALUES = null;
        public static final EMsgUnpackType MSG_UNPACK_INNERV2 = null;
        public static final EMsgUnpackType MSG_UNPACK_NONE = null;
        public static final EMsgUnpackType UNRECOGNIZED = null;
        private final int value;

        private static final /* synthetic */ EMsgUnpackType[] $values() {
            return new EMsgUnpackType[]{MSG_UNPACK_NONE, MSG_UNPACK_INNERV2, UNRECOGNIZED};
        }

        static {
            MSG_UNPACK_NONE = new EMsgUnpackType("MSG_UNPACK_NONE", 0, 0);
            MSG_UNPACK_INNERV2 = new EMsgUnpackType("MSG_UNPACK_INNERV2", 1, 1);
            UNRECOGNIZED = new EMsgUnpackType("UNRECOGNIZED", 2, -1);
            $VALUES = $values();
        }

        private EMsgUnpackType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static EMsgUnpackType valueOf(String r1) {
            return (EMsgUnpackType) Enum.valueOf(EMsgUnpackType.class, r1);
        }

        public static EMsgUnpackType[] values() {
            return (EMsgUnpackType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    public RPCPacketV3() {
        this(0, 0, 0, 0, null, 31, null);
    }

    public RPCPacketV3(long r2, int r4, int r5, long r6, @NotNull byte[] r8) {
        Intrinsics.checkNotNullParameter(r8, "payload");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r8;
    }

    public /* synthetic */ RPCPacketV3(long r6, int r8, int r9, long r10, byte[] r12, int r13, DefaultConstructorMarker r14) {
        long r0 = 0;
        if ((r13 & 1) == 0) goto L5;
        long r2 = 0;
    L7:
        if ((r13 & 2) == 0) goto L9;
        int r15 = 0;
    L11:
        if ((r13 & 4) == 0) goto L13;
        int r4 = 0;
    L15:
        if ((r13 & 8) != 0) goto L19;
        r0 = r10;
    L19:
        if ((r13 & 16) == 0) goto L21;
        r12 = new byte[0];
    L21:
        this(r2, r15, r4, r0, r12);
        return;
    L13:
        r4 = r9;
        goto L15
    L9:
        r15 = r8;
        goto L11
    L5:
        r2 = r6;
        goto L7
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L26:
        return false;
    L8:
        if (Intrinsics.c(kotlin.jvm.internal.z.b(RPCPacketV3.class), kotlin.jvm.internal.z.b(r8.getClass())) == false) goto L26;
        RPCPacketV3 r9 = (RPCPacketV3) r8;
        if (this.a == r9.a) goto L14;
        return false;
    L14:
        if (this.b == r9.b) goto L17;
        return false;
    L17:
        if (this.c == r9.c) goto L20;
        return false;
    L20:
        if (this.d == r9.d) goto L23;
        return false;
    L23:
        if (com.hago.kmmbase.m.a(this.e, r9.e) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public int hashCode() {
        return (((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + com.hago.kmmbase.m.b(this.e);
    }

    @NotNull
    public String toString() {
        return "RPCPacketV3(seqId=" + this.a + ", msgType=" + this.b + ", version=" + this.c + ", magic=" + this.d + ')';
    }
}
