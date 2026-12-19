package net.ihago.achievement.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum WeeklyLevel extends Enum<WeeklyLevel> implements WireEnum {
    private static final /* synthetic */ WeeklyLevel[] $VALUES = null;
    public static final ProtoAdapter<WeeklyLevel> ADAPTER = null;
    public static final WeeklyLevel BRONZE = null;
    public static final WeeklyLevel DIAMOND = null;
    public static final WeeklyLevel GOLD = null;
    public static final WeeklyLevel KING = null;
    public static final WeeklyLevel SILVER = null;
    public static final WeeklyLevel UNRECOGNIZED = null;
    public static final WeeklyLevel WL_NONE = null;
    private final int value;

    static {
        WeeklyLevel r0 = new WeeklyLevel("WL_NONE", 0, 0);
        WL_NONE = r0;
        WeeklyLevel r1 = new WeeklyLevel("BRONZE", 1, 10);
        BRONZE = r1;
        WeeklyLevel r3 = new WeeklyLevel("SILVER", 2, 20);
        SILVER = r3;
        WeeklyLevel r5 = new WeeklyLevel("GOLD", 3, 30);
        GOLD = r5;
        WeeklyLevel r7 = new WeeklyLevel("DIAMOND", 4, 40);
        DIAMOND = r7;
        WeeklyLevel r9 = new WeeklyLevel("KING", 5, 50);
        KING = r9;
        WeeklyLevel r11 = new WeeklyLevel("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new WeeklyLevel[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(WeeklyLevel.class);
    }

    private WeeklyLevel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static WeeklyLevel fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 10) goto L24;
        if (r1 == 20) goto L22;
        if (r1 == 30) goto L20;
        if (r1 == 40) goto L18;
        if (r1 == 50) goto L16;
        return UNRECOGNIZED;
    L16:
        return KING;
    L18:
        return DIAMOND;
    L20:
        return GOLD;
    L22:
        return SILVER;
    L24:
        return BRONZE;
    L26:
        return WL_NONE;
    }

    public static WeeklyLevel valueOf(String r1) {
        return (WeeklyLevel) Enum.valueOf(WeeklyLevel.class, r1);
    }

    public static WeeklyLevel[] values() {
        return (WeeklyLevel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
