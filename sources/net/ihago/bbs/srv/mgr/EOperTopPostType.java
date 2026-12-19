package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EOperTopPostType extends Enum<EOperTopPostType> implements WireEnum {
    private static final /* synthetic */ EOperTopPostType[] $VALUES = null;
    public static final ProtoAdapter<EOperTopPostType> ADAPTER = null;
    public static final EOperTopPostType E_OPER_ESSENCE = null;
    public static final EOperTopPostType E_OPER_FIXED = null;
    public static final EOperTopPostType E_OPER_NONE = null;
    public static final EOperTopPostType E_OPER_TOP = null;
    public static final EOperTopPostType UNRECOGNIZED = null;
    private final int value;

    static {
        EOperTopPostType r0 = new EOperTopPostType("E_OPER_NONE", 0, 0);
        E_OPER_NONE = r0;
        EOperTopPostType r1 = new EOperTopPostType("E_OPER_FIXED", 1, 1);
        E_OPER_FIXED = r1;
        EOperTopPostType r3 = new EOperTopPostType("E_OPER_ESSENCE", 2, 2);
        E_OPER_ESSENCE = r3;
        EOperTopPostType r5 = new EOperTopPostType("E_OPER_TOP", 3, 3);
        E_OPER_TOP = r5;
        EOperTopPostType r7 = new EOperTopPostType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EOperTopPostType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EOperTopPostType.class);
    }

    private EOperTopPostType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EOperTopPostType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return E_OPER_TOP;
    L14:
        return E_OPER_ESSENCE;
    L16:
        return E_OPER_FIXED;
    L18:
        return E_OPER_NONE;
    }

    public static EOperTopPostType valueOf(String r1) {
        return (EOperTopPostType) Enum.valueOf(EOperTopPostType.class, r1);
    }

    public static EOperTopPostType[] values() {
        return (EOperTopPostType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
