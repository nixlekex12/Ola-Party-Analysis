package moneycom.yy.hiyo.proto;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EPrizeValueType extends Enum<EPrizeValueType> implements WireEnum {
    private static final /* synthetic */ EPrizeValueType[] $VALUES = null;
    public static final ProtoAdapter<EPrizeValueType> ADAPTER = null;
    public static final EPrizeValueType EPrizeValueBoth = null;
    public static final EPrizeValueType EPrizeValueNone = null;
    public static final EPrizeValueType EPrizeValueNum = null;
    public static final EPrizeValueType EPrizeValuePeriod = null;
    public static final EPrizeValueType UNRECOGNIZED = null;
    private final int value;

    static {
        EPrizeValueType r0 = new EPrizeValueType("EPrizeValueNone", 0, 0);
        EPrizeValueNone = r0;
        EPrizeValueType r1 = new EPrizeValueType("EPrizeValueNum", 1, 1);
        EPrizeValueNum = r1;
        EPrizeValueType r3 = new EPrizeValueType("EPrizeValuePeriod", 2, 2);
        EPrizeValuePeriod = r3;
        EPrizeValueType r5 = new EPrizeValueType("EPrizeValueBoth", 3, 3);
        EPrizeValueBoth = r5;
        EPrizeValueType r7 = new EPrizeValueType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EPrizeValueType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPrizeValueType.class);
    }

    private EPrizeValueType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPrizeValueType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EPrizeValueBoth;
    L14:
        return EPrizeValuePeriod;
    L16:
        return EPrizeValueNum;
    L18:
        return EPrizeValueNone;
    }

    public static EPrizeValueType valueOf(String r1) {
        return (EPrizeValueType) Enum.valueOf(EPrizeValueType.class, r1);
    }

    public static EPrizeValueType[] values() {
        return (EPrizeValueType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
