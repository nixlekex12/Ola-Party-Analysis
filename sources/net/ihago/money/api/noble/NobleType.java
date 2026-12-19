package net.ihago.money.api.noble;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NobleType extends Enum<NobleType> implements WireEnum {
    private static final /* synthetic */ NobleType[] $VALUES = null;
    public static final ProtoAdapter<NobleType> ADAPTER = null;
    public static final NobleType NobleTypeDuke = null;
    public static final NobleType NobleTypeEarl = null;
    public static final NobleType NobleTypeKnight = null;
    public static final NobleType NobleTypeNone = null;
    public static final NobleType NobleTypeViscount = null;
    public static final NobleType UNRECOGNIZED = null;
    private final int value;

    static {
        NobleType r0 = new NobleType("NobleTypeNone", 0, 0);
        NobleTypeNone = r0;
        NobleType r1 = new NobleType("NobleTypeKnight", 1, 1);
        NobleTypeKnight = r1;
        NobleType r3 = new NobleType("NobleTypeViscount", 2, 2);
        NobleTypeViscount = r3;
        NobleType r5 = new NobleType("NobleTypeEarl", 3, 3);
        NobleTypeEarl = r5;
        NobleType r7 = new NobleType("NobleTypeDuke", 4, 4);
        NobleTypeDuke = r7;
        NobleType r9 = new NobleType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new NobleType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(NobleType.class);
    }

    private NobleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NobleType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return NobleTypeDuke;
    L16:
        return NobleTypeEarl;
    L18:
        return NobleTypeViscount;
    L20:
        return NobleTypeKnight;
    L22:
        return NobleTypeNone;
    }

    public static NobleType valueOf(String r1) {
        return (NobleType) Enum.valueOf(NobleType.class, r1);
    }

    public static NobleType[] values() {
        return (NobleType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
