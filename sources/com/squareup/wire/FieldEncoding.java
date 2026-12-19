package com.squareup.wire;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum FieldEncoding extends Enum<FieldEncoding> {
    private static final /* synthetic */ FieldEncoding[] $VALUES = null;
    public static final Companion Companion = null;
    public static final FieldEncoding FIXED32 = null;
    public static final FieldEncoding FIXED64 = null;
    public static final FieldEncoding LENGTH_DELIMITED = null;
    public static final FieldEncoding VARINT = null;
    private final int value;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FieldEncoding get$wire_runtime(int r4) throws IOException {
            if (r4 == 0) goto L15;
            if (r4 == 1) goto L18;
            if (r4 == 2) goto L17;
            if (r4 != 5) goto L11;
            return FieldEncoding.FIXED32;
        L11:
            throw new ProtocolException("Unexpected FieldEncoding: " + r4);
        L17:
            return FieldEncoding.LENGTH_DELIMITED;
        L18:
            return FieldEncoding.FIXED64;
        L15:
            return FieldEncoding.VARINT;
        }
    }

    @Metadata
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[FieldEncoding.values().length];
            $EnumSwitchMapping$0 = r0;
            r0[FieldEncoding.VARINT.ordinal()] = 1;
            r0[FieldEncoding.FIXED32.ordinal()] = 2;
            r0[FieldEncoding.FIXED64.ordinal()] = 3;
            r0[FieldEncoding.LENGTH_DELIMITED.ordinal()] = 4;
        }
    }

    static {
        FieldEncoding r1 = new FieldEncoding("VARINT", 0, 0);
        VARINT = r1;
        FieldEncoding r2 = new FieldEncoding("FIXED64", 1, 1);
        FIXED64 = r2;
        FieldEncoding r3 = new FieldEncoding("LENGTH_DELIMITED", 2, 2);
        LENGTH_DELIMITED = r3;
        FieldEncoding r4 = new FieldEncoding("FIXED32", 3, 5);
        FIXED32 = r4;
        $VALUES = new FieldEncoding[]{r1, r2, r3, r4};
        Companion = new Companion(null);
    }

    private FieldEncoding(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    @JvmStatic
    @NotNull
    public static final FieldEncoding get$wire_runtime(int r1) throws IOException {
        return Companion.get$wire_runtime(r1);
    }

    public static FieldEncoding valueOf(String r1) {
        return (FieldEncoding) Enum.valueOf(FieldEncoding.class, r1);
    }

    public static FieldEncoding[] values() {
        return (FieldEncoding[]) $VALUES.clone();
    }

    public final int getValue$wire_runtime() {
        return this.value;
    }

    @NotNull
    public final ProtoAdapter<?> rawProtoAdapter() {
        int r0 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (r0 == 1) goto L16;
        if (r0 == 2) goto L19;
        if (r0 == 3) goto L18;
        if (r0 != 4) goto L12;
        return ProtoAdapter.BYTES;
    L12:
        throw new NoWhenBranchMatchedException();
    L18:
        return ProtoAdapter.FIXED64;
    L19:
        return ProtoAdapter.FIXED32;
    L16:
        return ProtoAdapter.UINT64;
    }
}
