package net.ihago.social.api.discoverpeople;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EntranceType extends Enum<EntranceType> implements WireEnum {
    private static final /* synthetic */ EntranceType[] $VALUES = null;
    public static final ProtoAdapter<EntranceType> ADAPTER = null;
    public static final EntranceType Constellation = null;
    public static final EntranceType Nearby = null;
    public static final EntranceType NotUsed = null;
    public static final EntranceType PlayedBefore = null;
    public static final EntranceType Praise = null;
    public static final EntranceType SameGame = null;
    public static final EntranceType UNRECOGNIZED = null;
    private final int value;

    static {
        EntranceType r0 = new EntranceType("NotUsed", 0, 0);
        NotUsed = r0;
        EntranceType r1 = new EntranceType("Nearby", 1, 1);
        Nearby = r1;
        EntranceType r3 = new EntranceType("Constellation", 2, 2);
        Constellation = r3;
        EntranceType r5 = new EntranceType("SameGame", 3, 3);
        SameGame = r5;
        EntranceType r7 = new EntranceType("Praise", 4, 4);
        Praise = r7;
        EntranceType r9 = new EntranceType("PlayedBefore", 5, 5);
        PlayedBefore = r9;
        EntranceType r11 = new EntranceType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new EntranceType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(EntranceType.class);
    }

    private EntranceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EntranceType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return PlayedBefore;
    L18:
        return Praise;
    L20:
        return SameGame;
    L22:
        return Constellation;
    L24:
        return Nearby;
    L26:
        return NotUsed;
    }

    public static EntranceType valueOf(String r1) {
        return (EntranceType) Enum.valueOf(EntranceType.class, r1);
    }

    public static EntranceType[] values() {
        return (EntranceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
