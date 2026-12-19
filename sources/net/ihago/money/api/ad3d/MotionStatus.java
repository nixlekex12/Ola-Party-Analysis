package net.ihago.money.api.ad3d;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MotionStatus extends Enum<MotionStatus> implements WireEnum {
    private static final /* synthetic */ MotionStatus[] $VALUES = null;
    public static final ProtoAdapter<MotionStatus> ADAPTER = null;
    public static final MotionStatus MOTION_STATUS_NONE = null;
    public static final MotionStatus MOTION_STATUS_NOT_TYRONED = null;
    public static final MotionStatus MOTION_STATUS_TYRONED = null;
    public static final MotionStatus UNRECOGNIZED = null;
    private final int value;

    static {
        MotionStatus r0 = new MotionStatus("MOTION_STATUS_NONE", 0, 0);
        MOTION_STATUS_NONE = r0;
        MotionStatus r1 = new MotionStatus("MOTION_STATUS_NOT_TYRONED", 1, 1);
        MOTION_STATUS_NOT_TYRONED = r1;
        MotionStatus r3 = new MotionStatus("MOTION_STATUS_TYRONED", 2, 2);
        MOTION_STATUS_TYRONED = r3;
        MotionStatus r5 = new MotionStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MotionStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MotionStatus.class);
    }

    private MotionStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MotionStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return MOTION_STATUS_TYRONED;
    L12:
        return MOTION_STATUS_NOT_TYRONED;
    L14:
        return MOTION_STATUS_NONE;
    }

    public static MotionStatus valueOf(String r1) {
        return (MotionStatus) Enum.valueOf(MotionStatus.class, r1);
    }

    public static MotionStatus[] values() {
        return (MotionStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
