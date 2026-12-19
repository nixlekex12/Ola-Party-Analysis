package net.ihago.room.api.calculator;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ForceCloseType extends Enum<ForceCloseType> implements WireEnum {
    private static final /* synthetic */ ForceCloseType[] $VALUES = null;
    public static final ProtoAdapter<ForceCloseType> ADAPTER = null;
    public static final ForceCloseType UNRECOGNIZED = null;
    public static final ForceCloseType kSeatNoBody = null;
    public static final ForceCloseType kSwitchMode = null;
    private final int value;

    static {
        ForceCloseType r0 = new ForceCloseType("kSeatNoBody", 0, 0);
        kSeatNoBody = r0;
        ForceCloseType r1 = new ForceCloseType("kSwitchMode", 1, 1);
        kSwitchMode = r1;
        ForceCloseType r3 = new ForceCloseType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ForceCloseType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ForceCloseType.class);
    }

    private ForceCloseType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ForceCloseType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kSwitchMode;
    L10:
        return kSeatNoBody;
    }

    public static ForceCloseType valueOf(String r1) {
        return (ForceCloseType) Enum.valueOf(ForceCloseType.class, r1);
    }

    public static ForceCloseType[] values() {
        return (ForceCloseType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
