package net.ihago.show.api.pk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MatchStatus extends Enum<MatchStatus> implements WireEnum {
    private static final /* synthetic */ MatchStatus[] $VALUES = null;
    public static final ProtoAdapter<MatchStatus> ADAPTER = null;
    public static final MatchStatus MatchStatus_Failed = null;
    public static final MatchStatus MatchStatus_None = null;
    public static final MatchStatus MatchStatus_Success = null;
    public static final MatchStatus MatchStatus_Timeout = null;
    public static final MatchStatus MatchStatus_Waiting = null;
    public static final MatchStatus UNRECOGNIZED = null;
    private final int value;

    static {
        MatchStatus r0 = new MatchStatus("MatchStatus_None", 0, 0);
        MatchStatus_None = r0;
        MatchStatus r1 = new MatchStatus("MatchStatus_Success", 1, 1);
        MatchStatus_Success = r1;
        MatchStatus r3 = new MatchStatus("MatchStatus_Waiting", 2, 2);
        MatchStatus_Waiting = r3;
        MatchStatus r5 = new MatchStatus("MatchStatus_Failed", 3, 3);
        MatchStatus_Failed = r5;
        MatchStatus r7 = new MatchStatus("MatchStatus_Timeout", 4, 4);
        MatchStatus_Timeout = r7;
        MatchStatus r9 = new MatchStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new MatchStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(MatchStatus.class);
    }

    private MatchStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MatchStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return MatchStatus_Timeout;
    L16:
        return MatchStatus_Failed;
    L18:
        return MatchStatus_Waiting;
    L20:
        return MatchStatus_Success;
    L22:
        return MatchStatus_None;
    }

    public static MatchStatus valueOf(String r1) {
        return (MatchStatus) Enum.valueOf(MatchStatus.class, r1);
    }

    public static MatchStatus[] values() {
        return (MatchStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
