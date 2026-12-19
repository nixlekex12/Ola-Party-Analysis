package net.ihago.inform.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EUnsealType extends Enum<EUnsealType> implements WireEnum {
    private static final /* synthetic */ EUnsealType[] $VALUES = null;
    public static final ProtoAdapter<EUnsealType> ADAPTER = null;
    public static final EUnsealType EUT_LIMIT = null;
    public static final EUnsealType EUT_None = null;
    public static final EUnsealType EUT_VIP = null;
    public static final EUnsealType EUT_VVIP = null;
    public static final EUnsealType UNRECOGNIZED = null;
    private final int value;

    static {
        EUnsealType r0 = new EUnsealType("EUT_None", 0, 0);
        EUT_None = r0;
        EUnsealType r1 = new EUnsealType("EUT_VIP", 1, 1);
        EUT_VIP = r1;
        EUnsealType r3 = new EUnsealType("EUT_VVIP", 2, 2);
        EUT_VVIP = r3;
        EUnsealType r5 = new EUnsealType("EUT_LIMIT", 3, 3);
        EUT_LIMIT = r5;
        EUnsealType r7 = new EUnsealType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EUnsealType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUnsealType.class);
    }

    private EUnsealType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUnsealType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EUT_LIMIT;
    L14:
        return EUT_VVIP;
    L16:
        return EUT_VIP;
    L18:
        return EUT_None;
    }

    public static EUnsealType valueOf(String r1) {
        return (EUnsealType) Enum.valueOf(EUnsealType.class, r1);
    }

    public static EUnsealType[] values() {
        return (EUnsealType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
