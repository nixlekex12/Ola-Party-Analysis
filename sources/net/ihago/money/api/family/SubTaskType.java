package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SubTaskType extends Enum<SubTaskType> implements WireEnum {
    private static final /* synthetic */ SubTaskType[] $VALUES = null;
    public static final ProtoAdapter<SubTaskType> ADAPTER = null;
    public static final SubTaskType Activist = null;
    public static final SubTaskType MemberCallback = null;
    public static final SubTaskType None = null;
    public static final SubTaskType Sycophant = null;
    public static final SubTaskType UNRECOGNIZED = null;
    private final int value;

    static {
        SubTaskType r0 = new SubTaskType("Sycophant", 0, 0);
        Sycophant = r0;
        SubTaskType r1 = new SubTaskType("None", 1, 2);
        None = r1;
        SubTaskType r3 = new SubTaskType("Activist", 2, 3);
        Activist = r3;
        SubTaskType r6 = new SubTaskType("MemberCallback", 3, 4);
        MemberCallback = r6;
        SubTaskType r8 = new SubTaskType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r8;
        $VALUES = new SubTaskType[]{r0, r1, r3, r6, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(SubTaskType.class);
    }

    private SubTaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SubTaskType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 2) goto L16;
        if (r1 == 3) goto L14;
        if (r1 == 4) goto L12;
        return UNRECOGNIZED;
    L12:
        return MemberCallback;
    L14:
        return Activist;
    L16:
        return None;
    L18:
        return Sycophant;
    }

    public static SubTaskType valueOf(String r1) {
        return (SubTaskType) Enum.valueOf(SubTaskType.class, r1);
    }

    public static SubTaskType[] values() {
        return (SubTaskType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
