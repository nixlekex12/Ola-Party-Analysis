package tv.athena.service.api;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final enum ConnectStatus extends Enum<ConnectStatus> {
    private static final /* synthetic */ ConnectStatus[] $VALUES = null;
    public static final ConnectStatus BINDED = null;
    public static final ConnectStatus CLOSE = null;
    public static final ConnectStatus CLOSED = null;
    public static final ConnectStatus CONNECTED = null;
    public static final ConnectStatus CONNECTING = null;
    public static final ConnectStatus CONNECT_TIMEOUT = null;
    public static final ConnectStatus INIT = null;
    public static final ConnectStatus UNKNOWN = null;
    private final int status;

    static {
        ConnectStatus r1 = new ConnectStatus("INIT", 0, 0);
        INIT = r1;
        ConnectStatus r2 = new ConnectStatus("CONNECTING", 1, 1);
        CONNECTING = r2;
        ConnectStatus r3 = new ConnectStatus("CONNECT_TIMEOUT", 2, 2);
        CONNECT_TIMEOUT = r3;
        ConnectStatus r4 = new ConnectStatus("CONNECTED", 3, 3);
        CONNECTED = r4;
        ConnectStatus r5 = new ConnectStatus("CLOSED", 4, 4);
        CLOSED = r5;
        ConnectStatus r6 = new ConnectStatus("CLOSE", 5, 5);
        CLOSE = r6;
        ConnectStatus r7 = new ConnectStatus("BINDED", 6, 6);
        BINDED = r7;
        ConnectStatus r8 = new ConnectStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 7, -1);
        UNKNOWN = r8;
        $VALUES = new ConnectStatus[]{r1, r2, r3, r4, r5, r6, r7, r8};
    }

    private ConnectStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.status = r3;
    }

    public static ConnectStatus valueOf(String r1) {
        return (ConnectStatus) Enum.valueOf(ConnectStatus.class, r1);
    }

    public static ConnectStatus[] values() {
        return (ConnectStatus[]) $VALUES.clone();
    }

    public final int getStatus() {
        return this.status;
    }
}
