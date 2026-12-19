package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NoticeProcessStatus extends Enum<NoticeProcessStatus> implements WireEnum {
    private static final /* synthetic */ NoticeProcessStatus[] $VALUES = null;
    public static final ProtoAdapter<NoticeProcessStatus> ADAPTER = null;
    public static final NoticeProcessStatus NPS_NONE = null;
    public static final NoticeProcessStatus NPS_PROCESSED = null;
    public static final NoticeProcessStatus NPS_UNPROCESSED = null;
    public static final NoticeProcessStatus UNRECOGNIZED = null;
    private final int value;

    static {
        NoticeProcessStatus r0 = new NoticeProcessStatus("NPS_NONE", 0, 0);
        NPS_NONE = r0;
        NoticeProcessStatus r1 = new NoticeProcessStatus("NPS_UNPROCESSED", 1, 1);
        NPS_UNPROCESSED = r1;
        NoticeProcessStatus r3 = new NoticeProcessStatus("NPS_PROCESSED", 2, 2);
        NPS_PROCESSED = r3;
        NoticeProcessStatus r5 = new NoticeProcessStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new NoticeProcessStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(NoticeProcessStatus.class);
    }

    private NoticeProcessStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NoticeProcessStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return NPS_PROCESSED;
    L12:
        return NPS_UNPROCESSED;
    L14:
        return NPS_NONE;
    }

    public static NoticeProcessStatus valueOf(String r1) {
        return (NoticeProcessStatus) Enum.valueOf(NoticeProcessStatus.class, r1);
    }

    public static NoticeProcessStatus[] values() {
        return (NoticeProcessStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
