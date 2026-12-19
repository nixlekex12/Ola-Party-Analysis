package net.ihago.money.api.anchortask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RTaskType extends Enum<RTaskType> implements WireEnum {
    private static final /* synthetic */ RTaskType[] $VALUES = null;
    public static final ProtoAdapter<RTaskType> ADAPTER = null;
    public static final RTaskType UNRECOGNIZED = null;
    public static final RTaskType kTypeBronze = null;
    public static final RTaskType kTypeGolden = null;
    public static final RTaskType kTypeHeart = null;
    public static final RTaskType kTypeSilver = null;
    private final int value;

    static {
        RTaskType r0 = new RTaskType("kTypeHeart", 0, 0);
        kTypeHeart = r0;
        RTaskType r1 = new RTaskType("kTypeBronze", 1, 1);
        kTypeBronze = r1;
        RTaskType r3 = new RTaskType("kTypeSilver", 2, 2);
        kTypeSilver = r3;
        RTaskType r5 = new RTaskType("kTypeGolden", 3, 3);
        kTypeGolden = r5;
        RTaskType r7 = new RTaskType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new RTaskType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(RTaskType.class);
    }

    private RTaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RTaskType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kTypeGolden;
    L14:
        return kTypeSilver;
    L16:
        return kTypeBronze;
    L18:
        return kTypeHeart;
    }

    public static RTaskType valueOf(String r1) {
        return (RTaskType) Enum.valueOf(RTaskType.class, r1);
    }

    public static RTaskType[] values() {
        return (RTaskType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
