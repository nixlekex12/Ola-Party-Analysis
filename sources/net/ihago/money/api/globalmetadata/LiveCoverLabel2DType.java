package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum LiveCoverLabel2DType extends Enum<LiveCoverLabel2DType> implements WireEnum {
    private static final /* synthetic */ LiveCoverLabel2DType[] $VALUES = null;
    public static final ProtoAdapter<LiveCoverLabel2DType> ADAPTER = null;
    public static final LiveCoverLabel2DType LiveCoverLabel2DTypeActivity = null;
    public static final LiveCoverLabel2DType LiveCoverLabel2DTypeOperate = null;
    public static final LiveCoverLabel2DType UNRECOGNIZED = null;
    private final int value;

    static {
        LiveCoverLabel2DType r0 = new LiveCoverLabel2DType("LiveCoverLabel2DTypeActivity", 0, 0);
        LiveCoverLabel2DTypeActivity = r0;
        LiveCoverLabel2DType r1 = new LiveCoverLabel2DType("LiveCoverLabel2DTypeOperate", 1, 1);
        LiveCoverLabel2DTypeOperate = r1;
        LiveCoverLabel2DType r3 = new LiveCoverLabel2DType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new LiveCoverLabel2DType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(LiveCoverLabel2DType.class);
    }

    private LiveCoverLabel2DType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static LiveCoverLabel2DType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return LiveCoverLabel2DTypeOperate;
    L10:
        return LiveCoverLabel2DTypeActivity;
    }

    public static LiveCoverLabel2DType valueOf(String r1) {
        return (LiveCoverLabel2DType) Enum.valueOf(LiveCoverLabel2DType.class, r1);
    }

    public static LiveCoverLabel2DType[] values() {
        return (LiveCoverLabel2DType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
