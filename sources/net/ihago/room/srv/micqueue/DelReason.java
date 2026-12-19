package net.ihago.room.srv.micqueue;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DelReason extends Enum<DelReason> implements WireEnum {
    private static final /* synthetic */ DelReason[] $VALUES = null;
    public static final ProtoAdapter<DelReason> ADAPTER = null;
    public static final DelReason UNRECOGNIZED = null;
    public static final DelReason kReasonCancelMic = null;
    public static final DelReason kReasonLeave = null;
    public static final DelReason kReasonMasterDel = null;
    public static final DelReason kReasonNone = null;
    public static final DelReason kReasonOnMic = null;
    public static final DelReason kReasonOnMicFailed = null;
    private final int value;

    static {
        DelReason r0 = new DelReason("kReasonNone", 0, 0);
        kReasonNone = r0;
        DelReason r1 = new DelReason("kReasonOnMic", 1, 1);
        kReasonOnMic = r1;
        DelReason r3 = new DelReason("kReasonLeave", 2, 2);
        kReasonLeave = r3;
        DelReason r5 = new DelReason("kReasonCancelMic", 3, 3);
        kReasonCancelMic = r5;
        DelReason r7 = new DelReason("kReasonMasterDel", 4, 4);
        kReasonMasterDel = r7;
        DelReason r9 = new DelReason("kReasonOnMicFailed", 5, 5);
        kReasonOnMicFailed = r9;
        DelReason r11 = new DelReason("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new DelReason[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(DelReason.class);
    }

    private DelReason(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DelReason fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return kReasonOnMicFailed;
    L18:
        return kReasonMasterDel;
    L20:
        return kReasonCancelMic;
    L22:
        return kReasonLeave;
    L24:
        return kReasonOnMic;
    L26:
        return kReasonNone;
    }

    public static DelReason valueOf(String r1) {
        return (DelReason) Enum.valueOf(DelReason.class, r1);
    }

    public static DelReason[] values() {
        return (DelReason[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
