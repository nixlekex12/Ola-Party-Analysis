package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AwardWinnerStatus extends Enum<AwardWinnerStatus> implements WireEnum {
    private static final /* synthetic */ AwardWinnerStatus[] $VALUES = null;
    public static final ProtoAdapter<AwardWinnerStatus> ADAPTER = null;
    public static final AwardWinnerStatus AWS_EXPIRED = null;
    public static final AwardWinnerStatus AWS_NONE = null;
    public static final AwardWinnerStatus AWS_RECEIVED = null;
    public static final AwardWinnerStatus AWS_SENT = null;
    public static final AwardWinnerStatus AWS_WAIT = null;
    public static final AwardWinnerStatus UNRECOGNIZED = null;
    private final int value;

    static {
        AwardWinnerStatus r0 = new AwardWinnerStatus("AWS_NONE", 0, 0);
        AWS_NONE = r0;
        AwardWinnerStatus r1 = new AwardWinnerStatus("AWS_WAIT", 1, 1);
        AWS_WAIT = r1;
        AwardWinnerStatus r3 = new AwardWinnerStatus("AWS_SENT", 2, 2);
        AWS_SENT = r3;
        AwardWinnerStatus r5 = new AwardWinnerStatus("AWS_RECEIVED", 3, 3);
        AWS_RECEIVED = r5;
        AwardWinnerStatus r7 = new AwardWinnerStatus("AWS_EXPIRED", 4, 4);
        AWS_EXPIRED = r7;
        AwardWinnerStatus r9 = new AwardWinnerStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new AwardWinnerStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(AwardWinnerStatus.class);
    }

    private AwardWinnerStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AwardWinnerStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return AWS_EXPIRED;
    L16:
        return AWS_RECEIVED;
    L18:
        return AWS_SENT;
    L20:
        return AWS_WAIT;
    L22:
        return AWS_NONE;
    }

    public static AwardWinnerStatus valueOf(String r1) {
        return (AwardWinnerStatus) Enum.valueOf(AwardWinnerStatus.class, r1);
    }

    public static AwardWinnerStatus[] values() {
        return (AwardWinnerStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
