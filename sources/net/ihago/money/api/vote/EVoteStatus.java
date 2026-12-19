package net.ihago.money.api.vote;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EVoteStatus extends Enum<EVoteStatus> implements WireEnum {
    private static final /* synthetic */ EVoteStatus[] $VALUES = null;
    public static final ProtoAdapter<EVoteStatus> ADAPTER = null;
    public static final EVoteStatus STATUS_CLOSED = null;
    public static final EVoteStatus STATUS_END = null;
    public static final EVoteStatus STATUS_FORCE_CLOSED = null;
    public static final EVoteStatus STATUS_NONE = null;
    public static final EVoteStatus STATUS_VOTE = null;
    public static final EVoteStatus UNRECOGNIZED = null;
    private final int value;

    static {
        EVoteStatus r0 = new EVoteStatus("STATUS_NONE", 0, 0);
        STATUS_NONE = r0;
        EVoteStatus r1 = new EVoteStatus("STATUS_VOTE", 1, 1);
        STATUS_VOTE = r1;
        EVoteStatus r3 = new EVoteStatus("STATUS_END", 2, 2);
        STATUS_END = r3;
        EVoteStatus r5 = new EVoteStatus("STATUS_CLOSED", 3, 3);
        STATUS_CLOSED = r5;
        EVoteStatus r7 = new EVoteStatus("STATUS_FORCE_CLOSED", 4, 4);
        STATUS_FORCE_CLOSED = r7;
        EVoteStatus r9 = new EVoteStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new EVoteStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(EVoteStatus.class);
    }

    private EVoteStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EVoteStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return STATUS_FORCE_CLOSED;
    L16:
        return STATUS_CLOSED;
    L18:
        return STATUS_END;
    L20:
        return STATUS_VOTE;
    L22:
        return STATUS_NONE;
    }

    public static EVoteStatus valueOf(String r1) {
        return (EVoteStatus) Enum.valueOf(EVoteStatus.class, r1);
    }

    public static EVoteStatus[] values() {
        return (EVoteStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
