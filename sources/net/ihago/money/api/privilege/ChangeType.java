package net.ihago.money.api.privilege;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ChangeType extends Enum<ChangeType> implements WireEnum {
    private static final /* synthetic */ ChangeType[] $VALUES = null;
    public static final ProtoAdapter<ChangeType> ADAPTER = null;
    public static final ChangeType CHANGE_TYPE_NONE = null;
    public static final ChangeType CHANGE_TYPE_ONE_ROW = null;
    public static final ChangeType CHANGE_TYPE_SINGLE_WORD = null;
    public static final ChangeType UNRECOGNIZED = null;
    private final int value;

    static {
        ChangeType r0 = new ChangeType("CHANGE_TYPE_NONE", 0, 0);
        CHANGE_TYPE_NONE = r0;
        ChangeType r1 = new ChangeType("CHANGE_TYPE_ONE_ROW", 1, 1);
        CHANGE_TYPE_ONE_ROW = r1;
        ChangeType r3 = new ChangeType("CHANGE_TYPE_SINGLE_WORD", 2, 2);
        CHANGE_TYPE_SINGLE_WORD = r3;
        ChangeType r5 = new ChangeType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ChangeType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChangeType.class);
    }

    private ChangeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChangeType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CHANGE_TYPE_SINGLE_WORD;
    L12:
        return CHANGE_TYPE_ONE_ROW;
    L14:
        return CHANGE_TYPE_NONE;
    }

    public static ChangeType valueOf(String r1) {
        return (ChangeType) Enum.valueOf(ChangeType.class, r1);
    }

    public static ChangeType[] values() {
        return (ChangeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
