package net.ihago.ymicro.srv.ypush;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PayloadType extends Enum<PayloadType> implements WireEnum {
    private static final /* synthetic */ PayloadType[] $VALUES = null;
    public static final ProtoAdapter<PayloadType> ADAPTER = null;
    public static final PayloadType PAYLOAD_TYPE_JSON = null;
    public static final PayloadType PAYLOAD_TYPE_OTHER = null;
    public static final PayloadType PAYLOAD_TYPE_PB = null;
    public static final PayloadType UNRECOGNIZED = null;
    private final int value;

    static {
        PayloadType r0 = new PayloadType("PAYLOAD_TYPE_PB", 0, 0);
        PAYLOAD_TYPE_PB = r0;
        PayloadType r1 = new PayloadType("PAYLOAD_TYPE_JSON", 1, 1);
        PAYLOAD_TYPE_JSON = r1;
        PayloadType r3 = new PayloadType("PAYLOAD_TYPE_OTHER", 2, 99);
        PAYLOAD_TYPE_OTHER = r3;
        PayloadType r5 = new PayloadType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PayloadType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PayloadType.class);
    }

    private PayloadType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PayloadType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 99) goto L10;
        return UNRECOGNIZED;
    L10:
        return PAYLOAD_TYPE_OTHER;
    L12:
        return PAYLOAD_TYPE_JSON;
    L14:
        return PAYLOAD_TYPE_PB;
    }

    public static PayloadType valueOf(String r1) {
        return (PayloadType) Enum.valueOf(PayloadType.class, r1);
    }

    public static PayloadType[] values() {
        return (PayloadType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
