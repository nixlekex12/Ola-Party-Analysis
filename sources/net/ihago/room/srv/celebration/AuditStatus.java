package net.ihago.room.srv.celebration;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AuditStatus extends Enum<AuditStatus> implements WireEnum {
    private static final /* synthetic */ AuditStatus[] $VALUES = null;
    public static final ProtoAdapter<AuditStatus> ADAPTER = null;
    public static final AuditStatus AuditStatusFailed = null;
    public static final AuditStatus AuditStatusIng = null;
    public static final AuditStatus AuditStatusNone = null;
    public static final AuditStatus AuditStatusPunished = null;
    public static final AuditStatus AuditStatusSendFailed = null;
    public static final AuditStatus AuditStatusSuc = null;
    public static final AuditStatus UNRECOGNIZED = null;
    private final int value;

    static {
        AuditStatus r0 = new AuditStatus("AuditStatusNone", 0, 0);
        AuditStatusNone = r0;
        AuditStatus r1 = new AuditStatus("AuditStatusIng", 1, 1);
        AuditStatusIng = r1;
        AuditStatus r3 = new AuditStatus("AuditStatusSuc", 2, 2);
        AuditStatusSuc = r3;
        AuditStatus r5 = new AuditStatus("AuditStatusFailed", 3, 3);
        AuditStatusFailed = r5;
        AuditStatus r7 = new AuditStatus("AuditStatusSendFailed", 4, 4);
        AuditStatusSendFailed = r7;
        AuditStatus r9 = new AuditStatus("AuditStatusPunished", 5, 11);
        AuditStatusPunished = r9;
        AuditStatus r11 = new AuditStatus("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new AuditStatus[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(AuditStatus.class);
    }

    private AuditStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AuditStatus fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 11) goto L16;
        return UNRECOGNIZED;
    L16:
        return AuditStatusPunished;
    L18:
        return AuditStatusSendFailed;
    L20:
        return AuditStatusFailed;
    L22:
        return AuditStatusSuc;
    L24:
        return AuditStatusIng;
    L26:
        return AuditStatusNone;
    }

    public static AuditStatus valueOf(String r1) {
        return (AuditStatus) Enum.valueOf(AuditStatus.class, r1);
    }

    public static AuditStatus[] values() {
        return (AuditStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
