package net.ihago.base.tag;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum InfoStatus extends Enum<InfoStatus> implements WireEnum {
    private static final /* synthetic */ InfoStatus[] $VALUES = null;
    public static final ProtoAdapter<InfoStatus> ADAPTER = null;
    public static final InfoStatus INFO_STATUS_DELETED = null;
    public static final InfoStatus INFO_STATUS_NONE = null;
    public static final InfoStatus INFO_STATUS_NORMAL = null;
    public static final InfoStatus INFO_STATUS_OFFLINE = null;
    public static final InfoStatus INFO_STATUS_UNVERIFY = null;
    public static final InfoStatus INFO_STATUS_VERIFY_FAILED = null;
    public static final InfoStatus INFO_STATUS_VERIFY_PASSED = null;
    public static final InfoStatus UNRECOGNIZED = null;
    private final int value;

    static {
        InfoStatus r0 = new InfoStatus("INFO_STATUS_NONE", 0, 0);
        INFO_STATUS_NONE = r0;
        InfoStatus r1 = new InfoStatus("INFO_STATUS_NORMAL", 1, 1);
        INFO_STATUS_NORMAL = r1;
        InfoStatus r3 = new InfoStatus("INFO_STATUS_OFFLINE", 2, 2);
        INFO_STATUS_OFFLINE = r3;
        InfoStatus r5 = new InfoStatus("INFO_STATUS_UNVERIFY", 3, 11);
        INFO_STATUS_UNVERIFY = r5;
        InfoStatus r7 = new InfoStatus("INFO_STATUS_VERIFY_PASSED", 4, 12);
        INFO_STATUS_VERIFY_PASSED = r7;
        InfoStatus r9 = new InfoStatus("INFO_STATUS_VERIFY_FAILED", 5, 13);
        INFO_STATUS_VERIFY_FAILED = r9;
        InfoStatus r11 = new InfoStatus("INFO_STATUS_DELETED", 6, 100);
        INFO_STATUS_DELETED = r11;
        InfoStatus r13 = new InfoStatus("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new InfoStatus[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(InfoStatus.class);
    }

    private InfoStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static InfoStatus fromValue(int r1) {
        if (r1 == 0) goto L25;
        if (r1 == 1) goto L23;
        if (r1 == 2) goto L21;
        if (r1 == 100) goto L19;
        switch(r1) {
            case 11: goto L17;
            case 12: goto L15;
            case 13: goto L13;
            default: goto L11;
        };
    L11:
        return UNRECOGNIZED;
    L13:
        return INFO_STATUS_VERIFY_FAILED;
    L15:
        return INFO_STATUS_VERIFY_PASSED;
    L17:
        return INFO_STATUS_UNVERIFY;
    L19:
        return INFO_STATUS_DELETED;
    L21:
        return INFO_STATUS_OFFLINE;
    L23:
        return INFO_STATUS_NORMAL;
    L25:
        return INFO_STATUS_NONE;
    }

    public static InfoStatus valueOf(String r1) {
        return (InfoStatus) Enum.valueOf(InfoStatus.class, r1);
    }

    public static InfoStatus[] values() {
        return (InfoStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
