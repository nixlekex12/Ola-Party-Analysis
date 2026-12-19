package net.ihago.channel.srv.themeroom;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CoThemeTaskID extends Enum<CoThemeTaskID> implements WireEnum {
    private static final /* synthetic */ CoThemeTaskID[] $VALUES = null;
    public static final ProtoAdapter<CoThemeTaskID> ADAPTER = null;
    public static final CoThemeTaskID CoThemeTaskID_GiftValue = null;
    public static final CoThemeTaskID CoThemeTaskID_None = null;
    public static final CoThemeTaskID UNRECOGNIZED = null;
    private final int value;

    static {
        CoThemeTaskID r0 = new CoThemeTaskID("CoThemeTaskID_None", 0, 0);
        CoThemeTaskID_None = r0;
        CoThemeTaskID r1 = new CoThemeTaskID("CoThemeTaskID_GiftValue", 1, 1);
        CoThemeTaskID_GiftValue = r1;
        CoThemeTaskID r3 = new CoThemeTaskID("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new CoThemeTaskID[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(CoThemeTaskID.class);
    }

    private CoThemeTaskID(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CoThemeTaskID fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return CoThemeTaskID_GiftValue;
    L10:
        return CoThemeTaskID_None;
    }

    public static CoThemeTaskID valueOf(String r1) {
        return (CoThemeTaskID) Enum.valueOf(CoThemeTaskID.class, r1);
    }

    public static CoThemeTaskID[] values() {
        return (CoThemeTaskID[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
