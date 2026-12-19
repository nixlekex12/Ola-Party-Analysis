package net.ihago.money.api.floatingmsg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BgColorDirection extends Enum<BgColorDirection> implements WireEnum {
    private static final /* synthetic */ BgColorDirection[] $VALUES = null;
    public static final ProtoAdapter<BgColorDirection> ADAPTER = null;
    public static final BgColorDirection BgColorDirectionLeftRight = null;
    public static final BgColorDirection BgColorDirectionNone = null;
    public static final BgColorDirection BgColorDirectionUpDown = null;
    public static final BgColorDirection UNRECOGNIZED = null;
    private final int value;

    static {
        BgColorDirection r0 = new BgColorDirection("BgColorDirectionNone", 0, 0);
        BgColorDirectionNone = r0;
        BgColorDirection r1 = new BgColorDirection("BgColorDirectionLeftRight", 1, 1);
        BgColorDirectionLeftRight = r1;
        BgColorDirection r3 = new BgColorDirection("BgColorDirectionUpDown", 2, 2);
        BgColorDirectionUpDown = r3;
        BgColorDirection r5 = new BgColorDirection("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new BgColorDirection[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(BgColorDirection.class);
    }

    private BgColorDirection(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BgColorDirection fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return BgColorDirectionUpDown;
    L12:
        return BgColorDirectionLeftRight;
    L14:
        return BgColorDirectionNone;
    }

    public static BgColorDirection valueOf(String r1) {
        return (BgColorDirection) Enum.valueOf(BgColorDirection.class, r1);
    }

    public static BgColorDirection[] values() {
        return (BgColorDirection[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
