package net.ihago.channel.srv.carousel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ShowStartNotifyStatus extends Enum<ShowStartNotifyStatus> implements WireEnum {
    private static final /* synthetic */ ShowStartNotifyStatus[] $VALUES = null;
    public static final ProtoAdapter<ShowStartNotifyStatus> ADAPTER = null;
    public static final ShowStartNotifyStatus SSNS_FAIL = null;
    public static final ShowStartNotifyStatus SSNS_NONE = null;
    public static final ShowStartNotifyStatus SSNS_SENT = null;
    public static final ShowStartNotifyStatus SSNS_STOP = null;
    public static final ShowStartNotifyStatus SSNS_WAIT = null;
    public static final ShowStartNotifyStatus UNRECOGNIZED = null;
    private final int value;

    static {
        ShowStartNotifyStatus r0 = new ShowStartNotifyStatus("SSNS_NONE", 0, 0);
        SSNS_NONE = r0;
        ShowStartNotifyStatus r1 = new ShowStartNotifyStatus("SSNS_WAIT", 1, 1);
        SSNS_WAIT = r1;
        ShowStartNotifyStatus r3 = new ShowStartNotifyStatus("SSNS_SENT", 2, 2);
        SSNS_SENT = r3;
        ShowStartNotifyStatus r5 = new ShowStartNotifyStatus("SSNS_STOP", 3, 3);
        SSNS_STOP = r5;
        ShowStartNotifyStatus r7 = new ShowStartNotifyStatus("SSNS_FAIL", 4, 4);
        SSNS_FAIL = r7;
        ShowStartNotifyStatus r9 = new ShowStartNotifyStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ShowStartNotifyStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ShowStartNotifyStatus.class);
    }

    private ShowStartNotifyStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShowStartNotifyStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return SSNS_FAIL;
    L16:
        return SSNS_STOP;
    L18:
        return SSNS_SENT;
    L20:
        return SSNS_WAIT;
    L22:
        return SSNS_NONE;
    }

    public static ShowStartNotifyStatus valueOf(String r1) {
        return (ShowStartNotifyStatus) Enum.valueOf(ShowStartNotifyStatus.class, r1);
    }

    public static ShowStartNotifyStatus[] values() {
        return (ShowStartNotifyStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
