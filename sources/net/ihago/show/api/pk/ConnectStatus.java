package net.ihago.show.api.pk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ConnectStatus extends Enum<ConnectStatus> implements WireEnum {
    private static final /* synthetic */ ConnectStatus[] $VALUES = null;
    public static final ProtoAdapter<ConnectStatus> ADAPTER = null;
    public static final ConnectStatus CONNECT_STATUS_CONNECTING = null;
    public static final ConnectStatus CONNECT_STATUS_ERROR = null;
    public static final ConnectStatus CONNECT_STATUS_NONE = null;
    public static final ConnectStatus CONNECT_STATUS_WAITING = null;
    public static final ConnectStatus UNRECOGNIZED = null;
    private final int value;

    static {
        ConnectStatus r0 = new ConnectStatus("CONNECT_STATUS_NONE", 0, 0);
        CONNECT_STATUS_NONE = r0;
        ConnectStatus r1 = new ConnectStatus("CONNECT_STATUS_CONNECTING", 1, 1);
        CONNECT_STATUS_CONNECTING = r1;
        ConnectStatus r3 = new ConnectStatus("CONNECT_STATUS_WAITING", 2, 2);
        CONNECT_STATUS_WAITING = r3;
        ConnectStatus r5 = new ConnectStatus("CONNECT_STATUS_ERROR", 3, 3);
        CONNECT_STATUS_ERROR = r5;
        ConnectStatus r7 = new ConnectStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ConnectStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ConnectStatus.class);
    }

    private ConnectStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ConnectStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return CONNECT_STATUS_ERROR;
    L14:
        return CONNECT_STATUS_WAITING;
    L16:
        return CONNECT_STATUS_CONNECTING;
    L18:
        return CONNECT_STATUS_NONE;
    }

    public static ConnectStatus valueOf(String r1) {
        return (ConnectStatus) Enum.valueOf(ConnectStatus.class, r1);
    }

    public static ConnectStatus[] values() {
        return (ConnectStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
