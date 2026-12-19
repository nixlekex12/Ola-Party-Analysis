package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MotionType extends Enum<MotionType> implements WireEnum {
    private static final /* synthetic */ MotionType[] $VALUES = null;
    public static final ProtoAdapter<MotionType> ADAPTER = null;
    public static final MotionType MotionTypeFreestyle = null;
    public static final MotionType MotionTypeNone = null;
    public static final MotionType MotionTypeShow = null;
    public static final MotionType UNRECOGNIZED = null;
    private final int value;

    static {
        MotionType r0 = new MotionType("MotionTypeNone", 0, 0);
        MotionTypeNone = r0;
        MotionType r1 = new MotionType("MotionTypeShow", 1, 1);
        MotionTypeShow = r1;
        MotionType r3 = new MotionType("MotionTypeFreestyle", 2, 2);
        MotionTypeFreestyle = r3;
        MotionType r5 = new MotionType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MotionType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MotionType.class);
    }

    private MotionType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MotionType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return MotionTypeFreestyle;
    L12:
        return MotionTypeShow;
    L14:
        return MotionTypeNone;
    }

    public static MotionType valueOf(String r1) {
        return (MotionType) Enum.valueOf(MotionType.class, r1);
    }

    public static MotionType[] values() {
        return (MotionType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
