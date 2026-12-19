package net.ihago.money.api.redpacket;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EntrancePosMode extends Enum<EntrancePosMode> implements WireEnum {
    private static final /* synthetic */ EntrancePosMode[] $VALUES = null;
    public static final ProtoAdapter<EntrancePosMode> ADAPTER = null;
    public static final EntrancePosMode Fixed = null;
    public static final EntrancePosMode Last = null;
    public static final EntrancePosMode UNRECOGNIZED = null;
    private final int value;

    static {
        EntrancePosMode r0 = new EntrancePosMode("Last", 0, 0);
        Last = r0;
        EntrancePosMode r1 = new EntrancePosMode("Fixed", 1, 1);
        Fixed = r1;
        EntrancePosMode r3 = new EntrancePosMode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EntrancePosMode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EntrancePosMode.class);
    }

    private EntrancePosMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EntrancePosMode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Fixed;
    L10:
        return Last;
    }

    public static EntrancePosMode valueOf(String r1) {
        return (EntrancePosMode) Enum.valueOf(EntrancePosMode.class, r1);
    }

    public static EntrancePosMode[] values() {
        return (EntrancePosMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
