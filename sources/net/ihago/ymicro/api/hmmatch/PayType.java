package net.ihago.ymicro.api.hmmatch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PayType extends Enum<PayType> implements WireEnum {
    private static final /* synthetic */ PayType[] $VALUES = null;
    public static final ProtoAdapter<PayType> ADAPTER = null;
    public static final PayType EPT_EXPIRE_TIMES = null;
    public static final PayType EPT_FREE_TIMES = null;
    public static final PayType EPT_NARMAL_TIMES = null;
    public static final PayType EPT_NONE = null;
    public static final PayType UNRECOGNIZED = null;
    private final int value;

    static {
        PayType r0 = new PayType("EPT_NONE", 0, 0);
        EPT_NONE = r0;
        PayType r1 = new PayType("EPT_FREE_TIMES", 1, 1);
        EPT_FREE_TIMES = r1;
        PayType r3 = new PayType("EPT_EXPIRE_TIMES", 2, 2);
        EPT_EXPIRE_TIMES = r3;
        PayType r5 = new PayType("EPT_NARMAL_TIMES", 3, 3);
        EPT_NARMAL_TIMES = r5;
        PayType r7 = new PayType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new PayType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(PayType.class);
    }

    private PayType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PayType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EPT_NARMAL_TIMES;
    L14:
        return EPT_EXPIRE_TIMES;
    L16:
        return EPT_FREE_TIMES;
    L18:
        return EPT_NONE;
    }

    public static PayType valueOf(String r1) {
        return (PayType) Enum.valueOf(PayType.class, r1);
    }

    public static PayType[] values() {
        return (PayType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
