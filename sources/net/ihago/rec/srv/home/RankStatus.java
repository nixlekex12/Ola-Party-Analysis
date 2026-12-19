package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RankStatus extends Enum<RankStatus> implements WireEnum {
    private static final /* synthetic */ RankStatus[] $VALUES = null;
    public static final ProtoAdapter<RankStatus> ADAPTER = null;
    public static final RankStatus RankStatus_MaxUP = null;
    public static final RankStatus RankStatus_None = null;
    public static final RankStatus UNRECOGNIZED = null;
    private final int value;

    static {
        RankStatus r0 = new RankStatus("RankStatus_None", 0, 0);
        RankStatus_None = r0;
        RankStatus r1 = new RankStatus("RankStatus_MaxUP", 1, 1);
        RankStatus_MaxUP = r1;
        RankStatus r3 = new RankStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new RankStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(RankStatus.class);
    }

    private RankStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RankStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return RankStatus_MaxUP;
    L10:
        return RankStatus_None;
    }

    public static RankStatus valueOf(String r1) {
        return (RankStatus) Enum.valueOf(RankStatus.class, r1);
    }

    public static RankStatus[] values() {
        return (RankStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
