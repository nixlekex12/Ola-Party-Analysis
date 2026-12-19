package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ActStatus extends Enum<ActStatus> implements WireEnum {
    private static final /* synthetic */ ActStatus[] $VALUES = null;
    public static final ActStatus ACT_STATUS_AUDIT = null;
    public static final ActStatus ACT_STATUS_CANCELED = null;
    public static final ActStatus ACT_STATUS_DELETE = null;
    public static final ActStatus ACT_STATUS_END = null;
    public static final ActStatus ACT_STATUS_NONE = null;
    public static final ActStatus ACT_STATUS_PLANNING = null;
    public static final ActStatus ACT_STATUS_PROCESSING = null;
    public static final ProtoAdapter<ActStatus> ADAPTER = null;
    public static final ActStatus UNRECOGNIZED = null;
    private final int value;

    static {
        ActStatus r0 = new ActStatus("ACT_STATUS_NONE", 0, 0);
        ACT_STATUS_NONE = r0;
        ActStatus r1 = new ActStatus("ACT_STATUS_PROCESSING", 1, 1);
        ACT_STATUS_PROCESSING = r1;
        ActStatus r3 = new ActStatus("ACT_STATUS_PLANNING", 2, 2);
        ACT_STATUS_PLANNING = r3;
        ActStatus r5 = new ActStatus("ACT_STATUS_END", 3, 3);
        ACT_STATUS_END = r5;
        ActStatus r7 = new ActStatus("ACT_STATUS_CANCELED", 4, 4);
        ACT_STATUS_CANCELED = r7;
        ActStatus r9 = new ActStatus("ACT_STATUS_DELETE", 5, 5);
        ACT_STATUS_DELETE = r9;
        ActStatus r11 = new ActStatus("ACT_STATUS_AUDIT", 6, 6);
        ACT_STATUS_AUDIT = r11;
        ActStatus r13 = new ActStatus("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ActStatus[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ActStatus.class);
    }

    private ActStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActStatus fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ACT_STATUS_AUDIT;
    L8:
        return ACT_STATUS_DELETE;
    L10:
        return ACT_STATUS_CANCELED;
    L12:
        return ACT_STATUS_END;
    L14:
        return ACT_STATUS_PLANNING;
    L16:
        return ACT_STATUS_PROCESSING;
    L18:
        return ACT_STATUS_NONE;
    }

    public static ActStatus valueOf(String r1) {
        return (ActStatus) Enum.valueOf(ActStatus.class, r1);
    }

    public static ActStatus[] values() {
        return (ActStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
