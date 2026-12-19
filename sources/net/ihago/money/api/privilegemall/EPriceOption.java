package net.ihago.money.api.privilegemall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EPriceOption extends Enum<EPriceOption> implements WireEnum {
    private static final /* synthetic */ EPriceOption[] $VALUES = null;
    public static final ProtoAdapter<EPriceOption> ADAPTER = null;
    public static final EPriceOption EPriceTypeDiscount = null;
    public static final EPriceOption EPriceTypeFree = null;
    public static final EPriceOption EPriceTypeNormal = null;
    public static final EPriceOption UNRECOGNIZED = null;
    private final int value;

    static {
        EPriceOption r0 = new EPriceOption("EPriceTypeNormal", 0, 0);
        EPriceTypeNormal = r0;
        EPriceOption r1 = new EPriceOption("EPriceTypeDiscount", 1, 1);
        EPriceTypeDiscount = r1;
        EPriceOption r3 = new EPriceOption("EPriceTypeFree", 2, 2);
        EPriceTypeFree = r3;
        EPriceOption r5 = new EPriceOption("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EPriceOption[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPriceOption.class);
    }

    private EPriceOption(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPriceOption fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EPriceTypeFree;
    L12:
        return EPriceTypeDiscount;
    L14:
        return EPriceTypeNormal;
    }

    public static EPriceOption valueOf(String r1) {
        return (EPriceOption) Enum.valueOf(EPriceOption.class, r1);
    }

    public static EPriceOption[] values() {
        return (EPriceOption[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
