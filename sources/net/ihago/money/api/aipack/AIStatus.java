package net.ihago.money.api.aipack;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AIStatus extends Enum<AIStatus> implements WireEnum {
    private static final /* synthetic */ AIStatus[] $VALUES = null;
    public static final ProtoAdapter<AIStatus> ADAPTER = null;
    public static final AIStatus AI_STATUS_EFFECTING = null;
    public static final AIStatus AI_STATUS_EXPIRED = null;
    public static final AIStatus AI_STATUS_NONE = null;
    public static final AIStatus AI_STATUS_NOT_BUY = null;
    public static final AIStatus AI_STATUS_RENEW_PERIOD = null;
    public static final AIStatus UNRECOGNIZED = null;
    private final int value;

    static {
        AIStatus r0 = new AIStatus("AI_STATUS_NONE", 0, 0);
        AI_STATUS_NONE = r0;
        AIStatus r1 = new AIStatus("AI_STATUS_NOT_BUY", 1, 1);
        AI_STATUS_NOT_BUY = r1;
        AIStatus r3 = new AIStatus("AI_STATUS_EXPIRED", 2, 2);
        AI_STATUS_EXPIRED = r3;
        AIStatus r5 = new AIStatus("AI_STATUS_RENEW_PERIOD", 3, 3);
        AI_STATUS_RENEW_PERIOD = r5;
        AIStatus r7 = new AIStatus("AI_STATUS_EFFECTING", 4, 4);
        AI_STATUS_EFFECTING = r7;
        AIStatus r9 = new AIStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new AIStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(AIStatus.class);
    }

    private AIStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AIStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return AI_STATUS_EFFECTING;
    L16:
        return AI_STATUS_RENEW_PERIOD;
    L18:
        return AI_STATUS_EXPIRED;
    L20:
        return AI_STATUS_NOT_BUY;
    L22:
        return AI_STATUS_NONE;
    }

    public static AIStatus valueOf(String r1) {
        return (AIStatus) Enum.valueOf(AIStatus.class, r1);
    }

    public static AIStatus[] values() {
        return (AIStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
