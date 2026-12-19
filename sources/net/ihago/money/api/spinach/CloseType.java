package net.ihago.money.api.spinach;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CloseType extends Enum<CloseType> implements WireEnum {
    private static final /* synthetic */ CloseType[] $VALUES = null;
    public static final ProtoAdapter<CloseType> ADAPTER = null;
    public static final CloseType CloseTypeNoEnoughPaidMembers = null;
    public static final CloseType CloseTypeNone = null;
    public static final CloseType CloseTypeOwnerAction = null;
    public static final CloseType UNRECOGNIZED = null;
    private final int value;

    static {
        CloseType r0 = new CloseType("CloseTypeNone", 0, 0);
        CloseTypeNone = r0;
        CloseType r1 = new CloseType("CloseTypeOwnerAction", 1, 1);
        CloseTypeOwnerAction = r1;
        CloseType r3 = new CloseType("CloseTypeNoEnoughPaidMembers", 2, 2);
        CloseTypeNoEnoughPaidMembers = r3;
        CloseType r5 = new CloseType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new CloseType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(CloseType.class);
    }

    private CloseType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CloseType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CloseTypeNoEnoughPaidMembers;
    L12:
        return CloseTypeOwnerAction;
    L14:
        return CloseTypeNone;
    }

    public static CloseType valueOf(String r1) {
        return (CloseType) Enum.valueOf(CloseType.class, r1);
    }

    public static CloseType[] values() {
        return (CloseType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
