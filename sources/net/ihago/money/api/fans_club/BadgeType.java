package net.ihago.money.api.fans_club;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BadgeType extends Enum<BadgeType> implements WireEnum {
    private static final /* synthetic */ BadgeType[] $VALUES = null;
    public static final ProtoAdapter<BadgeType> ADAPTER = null;
    public static final BadgeType Old = null;
    public static final BadgeType Star = null;
    public static final BadgeType UNRECOGNIZED = null;
    private final int value;

    static {
        BadgeType r0 = new BadgeType("Old", 0, 0);
        Old = r0;
        BadgeType r1 = new BadgeType("Star", 1, 1);
        Star = r1;
        BadgeType r3 = new BadgeType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new BadgeType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(BadgeType.class);
    }

    private BadgeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BadgeType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Star;
    L10:
        return Old;
    }

    public static BadgeType valueOf(String r1) {
        return (BadgeType) Enum.valueOf(BadgeType.class, r1);
    }

    public static BadgeType[] values() {
        return (BadgeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
