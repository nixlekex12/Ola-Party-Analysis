package net.ihago.money.api.anchortask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GiftType extends Enum<GiftType> implements WireEnum {
    private static final /* synthetic */ GiftType[] $VALUES = null;
    public static final ProtoAdapter<GiftType> ADAPTER = null;
    public static final GiftType UNRECOGNIZED = null;
    public static final GiftType kTypeAroundSweep = null;
    public static final GiftType kTypeGiftNone = null;
    public static final GiftType kTypeHappyGame = null;
    public static final GiftType kTypeUpDown = null;
    public static final GiftType kTypeUpgrade = null;
    private final int value;

    static {
        GiftType r0 = new GiftType("kTypeGiftNone", 0, 0);
        kTypeGiftNone = r0;
        GiftType r1 = new GiftType("kTypeUpgrade", 1, 1);
        kTypeUpgrade = r1;
        GiftType r3 = new GiftType("kTypeUpDown", 2, 2);
        kTypeUpDown = r3;
        GiftType r5 = new GiftType("kTypeAroundSweep", 3, 3);
        kTypeAroundSweep = r5;
        GiftType r7 = new GiftType("kTypeHappyGame", 4, 4);
        kTypeHappyGame = r7;
        GiftType r9 = new GiftType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new GiftType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(GiftType.class);
    }

    private GiftType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GiftType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kTypeHappyGame;
    L16:
        return kTypeAroundSweep;
    L18:
        return kTypeUpDown;
    L20:
        return kTypeUpgrade;
    L22:
        return kTypeGiftNone;
    }

    public static GiftType valueOf(String r1) {
        return (GiftType) Enum.valueOf(GiftType.class, r1);
    }

    public static GiftType[] values() {
        return (GiftType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
