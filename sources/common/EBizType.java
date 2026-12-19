package common;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EBizType extends Enum<EBizType> implements WireEnum {
    private static final /* synthetic */ EBizType[] $VALUES = null;
    public static final ProtoAdapter<EBizType> ADAPTER = null;
    public static final EBizType EBizTypeAction = null;
    public static final EBizType EBizTypeExt = null;
    public static final EBizType EBizTypeInfos = null;
    public static final EBizType EBizTypeNone = null;
    public static final EBizType UNRECOGNIZED = null;
    private final int value;

    static {
        EBizType r0 = new EBizType("EBizTypeNone", 0, 0);
        EBizTypeNone = r0;
        EBizType r1 = new EBizType("EBizTypeAction", 1, 10);
        EBizTypeAction = r1;
        EBizType r3 = new EBizType("EBizTypeInfos", 2, 11);
        EBizTypeInfos = r3;
        EBizType r5 = new EBizType("EBizTypeExt", 3, 12);
        EBizTypeExt = r5;
        EBizType r7 = new EBizType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EBizType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EBizType.class);
    }

    private EBizType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EBizType fromValue(int r0) {
        if (r0 == 0) goto L13;
        switch(r0) {
            case 10: goto L11;
            case 11: goto L9;
            case 12: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return EBizTypeExt;
    L9:
        return EBizTypeInfos;
    L11:
        return EBizTypeAction;
    L13:
        return EBizTypeNone;
    }

    public static EBizType valueOf(String r1) {
        return (EBizType) Enum.valueOf(EBizType.class, r1);
    }

    public static EBizType[] values() {
        return (EBizType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
