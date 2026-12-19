package net.ihago.channel.srv.secretcall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum HeartBeatType extends Enum<HeartBeatType> implements WireEnum {
    private static final /* synthetic */ HeartBeatType[] $VALUES = null;
    public static final ProtoAdapter<HeartBeatType> ADAPTER = null;
    public static final HeartBeatType HBT_NONE = null;
    public static final HeartBeatType HBT_TALKING = null;
    public static final HeartBeatType UNRECOGNIZED = null;
    private final int value;

    static {
        HeartBeatType r0 = new HeartBeatType("HBT_NONE", 0, 0);
        HBT_NONE = r0;
        HeartBeatType r1 = new HeartBeatType("HBT_TALKING", 1, 1);
        HBT_TALKING = r1;
        HeartBeatType r3 = new HeartBeatType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new HeartBeatType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(HeartBeatType.class);
    }

    private HeartBeatType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static HeartBeatType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return HBT_TALKING;
    L10:
        return HBT_NONE;
    }

    public static HeartBeatType valueOf(String r1) {
        return (HeartBeatType) Enum.valueOf(HeartBeatType.class, r1);
    }

    public static HeartBeatType[] values() {
        return (HeartBeatType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
