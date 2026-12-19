package kotlinx.serialization.protobuf;

import kotlin.Metadata;
import kotlinx.serialization.ExperimentalSerializationApi;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public final enum ProtoIntegerType extends Enum<ProtoIntegerType> {
    private static final /* synthetic */ ProtoIntegerType[] $VALUES = null;
    public static final ProtoIntegerType DEFAULT = null;
    public static final ProtoIntegerType FIXED = null;
    public static final ProtoIntegerType SIGNED = null;
    private final long signature;

    private static final /* synthetic */ ProtoIntegerType[] $values() {
        return new ProtoIntegerType[]{DEFAULT, SIGNED, FIXED};
    }

    static {
        DEFAULT = new ProtoIntegerType("DEFAULT", 0, 0);
        SIGNED = new ProtoIntegerType("SIGNED", 1, 8589934592L);
        FIXED = new ProtoIntegerType("FIXED", 2, 17179869184L);
        $VALUES = $values();
    }

    private ProtoIntegerType(String r1, int r2, long r3) {
        super(r1, r2);
        this.signature = r3;
    }

    public static ProtoIntegerType valueOf(String r1) {
        return (ProtoIntegerType) Enum.valueOf(ProtoIntegerType.class, r1);
    }

    public static ProtoIntegerType[] values() {
        return (ProtoIntegerType[]) $VALUES.clone();
    }

    public final long getSignature$kotlinx_serialization_protobuf() {
        return this.signature;
    }
}
