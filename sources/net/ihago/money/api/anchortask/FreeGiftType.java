package net.ihago.money.api.anchortask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FreeGiftType extends Enum<FreeGiftType> implements WireEnum {
    private static final /* synthetic */ FreeGiftType[] $VALUES = null;
    public static final ProtoAdapter<FreeGiftType> ADAPTER = null;
    public static final FreeGiftType UNRECOGNIZED = null;
    public static final FreeGiftType kTypeFreeGiftDay = null;
    public static final FreeGiftType kTypeFreeGiftHammer = null;
    public static final FreeGiftType kTypeFreeGiftWeek = null;
    private final int value;

    static {
        FreeGiftType r0 = new FreeGiftType("kTypeFreeGiftDay", 0, 0);
        kTypeFreeGiftDay = r0;
        FreeGiftType r1 = new FreeGiftType("kTypeFreeGiftWeek", 1, 1);
        kTypeFreeGiftWeek = r1;
        FreeGiftType r3 = new FreeGiftType("kTypeFreeGiftHammer", 2, 2);
        kTypeFreeGiftHammer = r3;
        FreeGiftType r5 = new FreeGiftType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new FreeGiftType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(FreeGiftType.class);
    }

    private FreeGiftType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FreeGiftType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kTypeFreeGiftHammer;
    L12:
        return kTypeFreeGiftWeek;
    L14:
        return kTypeFreeGiftDay;
    }

    public static FreeGiftType valueOf(String r1) {
        return (FreeGiftType) Enum.valueOf(FreeGiftType.class, r1);
    }

    public static FreeGiftType[] values() {
        return (FreeGiftType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
