package net.ihago.interact.api.room;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FootballErrCode extends Enum<FootballErrCode> implements WireEnum {
    private static final /* synthetic */ FootballErrCode[] $VALUES = null;
    public static final ProtoAdapter<FootballErrCode> ADAPTER = null;
    public static final FootballErrCode FootballErrCodeFullTeam = null;
    public static final FootballErrCode FootballErrCodeNone = null;
    public static final FootballErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        FootballErrCode r0 = new FootballErrCode("FootballErrCodeNone", 0, 0);
        FootballErrCodeNone = r0;
        FootballErrCode r1 = new FootballErrCode("FootballErrCodeFullTeam", 1, 10001);
        FootballErrCodeFullTeam = r1;
        FootballErrCode r3 = new FootballErrCode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new FootballErrCode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(FootballErrCode.class);
    }

    private FootballErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FootballErrCode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 10001) goto L8;
        return UNRECOGNIZED;
    L8:
        return FootballErrCodeFullTeam;
    L10:
        return FootballErrCodeNone;
    }

    public static FootballErrCode valueOf(String r1) {
        return (FootballErrCode) Enum.valueOf(FootballErrCode.class, r1);
    }

    public static FootballErrCode[] values() {
        return (FootballErrCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
