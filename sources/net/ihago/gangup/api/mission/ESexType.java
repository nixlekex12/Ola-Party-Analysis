package net.ihago.gangup.api.mission;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ESexType extends Enum<ESexType> implements WireEnum {
    private static final /* synthetic */ ESexType[] $VALUES = null;
    public static final ProtoAdapter<ESexType> ADAPTER = null;
    public static final ESexType E_ST_Female = null;
    public static final ESexType E_ST_Male = null;
    public static final ESexType E_ST_None = null;
    public static final ESexType UNRECOGNIZED = null;
    private final int value;

    static {
        ESexType r0 = new ESexType("E_ST_None", 0, 0);
        E_ST_None = r0;
        ESexType r1 = new ESexType("E_ST_Male", 1, 1);
        E_ST_Male = r1;
        ESexType r3 = new ESexType("E_ST_Female", 2, 2);
        E_ST_Female = r3;
        ESexType r5 = new ESexType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ESexType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESexType.class);
    }

    private ESexType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESexType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return E_ST_Female;
    L12:
        return E_ST_Male;
    L14:
        return E_ST_None;
    }

    public static ESexType valueOf(String r1) {
        return (ESexType) Enum.valueOf(ESexType.class, r1);
    }

    public static ESexType[] values() {
        return (ESexType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
