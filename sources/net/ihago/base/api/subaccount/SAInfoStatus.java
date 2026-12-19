package net.ihago.base.api.subaccount;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum SAInfoStatus extends Enum<SAInfoStatus> implements WireEnum {
    private static final /* synthetic */ SAInfoStatus[] $VALUES = null;
    public static final ProtoAdapter<SAInfoStatus> ADAPTER = null;
    public static final SAInfoStatus OFFLINE = null;
    public static final SAInfoStatus SAINFO_STATUS_OK = null;
    public static final SAInfoStatus UNRECOGNIZED = null;
    private final int value;

    static {
        SAInfoStatus r0 = new SAInfoStatus("SAINFO_STATUS_OK", 0, 0);
        SAINFO_STATUS_OK = r0;
        SAInfoStatus r1 = new SAInfoStatus("OFFLINE", 1, 1);
        OFFLINE = r1;
        SAInfoStatus r3 = new SAInfoStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new SAInfoStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(SAInfoStatus.class);
    }

    private SAInfoStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SAInfoStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return OFFLINE;
    L10:
        return SAINFO_STATUS_OK;
    }

    public static SAInfoStatus valueOf(String r1) {
        return (SAInfoStatus) Enum.valueOf(SAInfoStatus.class, r1);
    }

    public static SAInfoStatus[] values() {
        return (SAInfoStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
