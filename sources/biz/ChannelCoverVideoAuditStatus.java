package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelCoverVideoAuditStatus extends Enum<ChannelCoverVideoAuditStatus> implements WireEnum {
    private static final /* synthetic */ ChannelCoverVideoAuditStatus[] $VALUES = null;
    public static final ProtoAdapter<ChannelCoverVideoAuditStatus> ADAPTER = null;
    public static final ChannelCoverVideoAuditStatus CCVAS_MMS = null;
    public static final ChannelCoverVideoAuditStatus CCVAS_MMS_PASS = null;
    public static final ChannelCoverVideoAuditStatus CCVAS_MMS_UM_PASS = null;
    public static final ChannelCoverVideoAuditStatus CCVAS_OPR = null;
    public static final ChannelCoverVideoAuditStatus CCVAS_OPR_PASS = null;
    public static final ChannelCoverVideoAuditStatus CCVAS_OPR_UM_PASS = null;
    public static final ChannelCoverVideoAuditStatus CHANNEL_COVER_VIDEO_AUDIT_STATUS_NONE = null;
    public static final ChannelCoverVideoAuditStatus UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelCoverVideoAuditStatus r0 = new ChannelCoverVideoAuditStatus("CHANNEL_COVER_VIDEO_AUDIT_STATUS_NONE", 0, 0);
        CHANNEL_COVER_VIDEO_AUDIT_STATUS_NONE = r0;
        ChannelCoverVideoAuditStatus r1 = new ChannelCoverVideoAuditStatus("CCVAS_MMS", 1, 1);
        CCVAS_MMS = r1;
        ChannelCoverVideoAuditStatus r3 = new ChannelCoverVideoAuditStatus("CCVAS_MMS_PASS", 2, 2);
        CCVAS_MMS_PASS = r3;
        ChannelCoverVideoAuditStatus r5 = new ChannelCoverVideoAuditStatus("CCVAS_MMS_UM_PASS", 3, 3);
        CCVAS_MMS_UM_PASS = r5;
        ChannelCoverVideoAuditStatus r7 = new ChannelCoverVideoAuditStatus("CCVAS_OPR", 4, 50);
        CCVAS_OPR = r7;
        ChannelCoverVideoAuditStatus r9 = new ChannelCoverVideoAuditStatus("CCVAS_OPR_UM_PASS", 5, 51);
        CCVAS_OPR_UM_PASS = r9;
        ChannelCoverVideoAuditStatus r11 = new ChannelCoverVideoAuditStatus("CCVAS_OPR_PASS", 6, 100);
        CCVAS_OPR_PASS = r11;
        ChannelCoverVideoAuditStatus r13 = new ChannelCoverVideoAuditStatus("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ChannelCoverVideoAuditStatus[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelCoverVideoAuditStatus.class);
    }

    private ChannelCoverVideoAuditStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelCoverVideoAuditStatus fromValue(int r1) {
        if (r1 == 0) goto L30;
        if (r1 == 1) goto L28;
        if (r1 == 2) goto L26;
        if (r1 == 3) goto L24;
        if (r1 == 50) goto L22;
        if (r1 == 51) goto L20;
        if (r1 == 100) goto L18;
        return UNRECOGNIZED;
    L18:
        return CCVAS_OPR_PASS;
    L20:
        return CCVAS_OPR_UM_PASS;
    L22:
        return CCVAS_OPR;
    L24:
        return CCVAS_MMS_UM_PASS;
    L26:
        return CCVAS_MMS_PASS;
    L28:
        return CCVAS_MMS;
    L30:
        return CHANNEL_COVER_VIDEO_AUDIT_STATUS_NONE;
    }

    public static ChannelCoverVideoAuditStatus valueOf(String r1) {
        return (ChannelCoverVideoAuditStatus) Enum.valueOf(ChannelCoverVideoAuditStatus.class, r1);
    }

    public static ChannelCoverVideoAuditStatus[] values() {
        return (ChannelCoverVideoAuditStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
