package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum cardType extends Enum<cardType> implements WireEnum {
    private static final /* synthetic */ cardType[] $VALUES = null;
    public static final ProtoAdapter<cardType> ADAPTER = null;
    public static final cardType UNRECOGNIZED = null;
    public static final cardType k_card_type_none = null;
    public static final cardType k_card_type_rectangle = null;
    public static final cardType k_card_type_square = null;
    private final int value;

    static {
        cardType r0 = new cardType("k_card_type_none", 0, 0);
        k_card_type_none = r0;
        cardType r1 = new cardType("k_card_type_rectangle", 1, 1);
        k_card_type_rectangle = r1;
        cardType r3 = new cardType("k_card_type_square", 2, 2);
        k_card_type_square = r3;
        cardType r5 = new cardType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new cardType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(cardType.class);
    }

    private cardType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static cardType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return k_card_type_square;
    L12:
        return k_card_type_rectangle;
    L14:
        return k_card_type_none;
    }

    public static cardType valueOf(String r1) {
        return (cardType) Enum.valueOf(cardType.class, r1);
    }

    public static cardType[] values() {
        return (cardType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
