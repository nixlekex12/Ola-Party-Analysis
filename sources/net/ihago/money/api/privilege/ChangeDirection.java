package net.ihago.money.api.privilege;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ChangeDirection extends Enum<ChangeDirection> implements WireEnum {
    private static final /* synthetic */ ChangeDirection[] $VALUES = null;
    public static final ProtoAdapter<ChangeDirection> ADAPTER = null;
    public static final ChangeDirection CHANGE_DIRECTION_NONE = null;
    public static final ChangeDirection CHANGE_DIRECTION_PORTRAIT = null;
    public static final ChangeDirection CHANGE_DIRECTION_TRANSVERSE = null;
    public static final ChangeDirection UNRECOGNIZED = null;
    private final int value;

    static {
        ChangeDirection r0 = new ChangeDirection("CHANGE_DIRECTION_NONE", 0, 0);
        CHANGE_DIRECTION_NONE = r0;
        ChangeDirection r1 = new ChangeDirection("CHANGE_DIRECTION_PORTRAIT", 1, 1);
        CHANGE_DIRECTION_PORTRAIT = r1;
        ChangeDirection r3 = new ChangeDirection("CHANGE_DIRECTION_TRANSVERSE", 2, 2);
        CHANGE_DIRECTION_TRANSVERSE = r3;
        ChangeDirection r5 = new ChangeDirection("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ChangeDirection[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChangeDirection.class);
    }

    private ChangeDirection(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChangeDirection fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CHANGE_DIRECTION_TRANSVERSE;
    L12:
        return CHANGE_DIRECTION_PORTRAIT;
    L14:
        return CHANGE_DIRECTION_NONE;
    }

    public static ChangeDirection valueOf(String r1) {
        return (ChangeDirection) Enum.valueOf(ChangeDirection.class, r1);
    }

    public static ChangeDirection[] values() {
        return (ChangeDirection[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
