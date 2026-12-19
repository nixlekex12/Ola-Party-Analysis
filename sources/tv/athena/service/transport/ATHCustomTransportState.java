package tv.athena.service.transport;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final enum ATHCustomTransportState extends Enum<ATHCustomTransportState> {
    private static final /* synthetic */ ATHCustomTransportState[] $VALUES = null;
    public static final ATHCustomTransportState CLOSED = null;
    public static final ATHCustomTransportState CONNECTED = null;
    public static final ATHCustomTransportState CONNECTING = null;
    public static final ATHCustomTransportState DISCONNECTED = null;
    public static final ATHCustomTransportState LOGIN = null;
    private final int channelState;

    static {
        ATHCustomTransportState r2 = new ATHCustomTransportState("CLOSED", 0, 0);
        CLOSED = r2;
        ATHCustomTransportState r3 = new ATHCustomTransportState("DISCONNECTED", 1, 1);
        DISCONNECTED = r3;
        ATHCustomTransportState r4 = new ATHCustomTransportState("CONNECTING", 2, 3);
        CONNECTING = r4;
        ATHCustomTransportState r5 = new ATHCustomTransportState("CONNECTED", 3, 4);
        CONNECTED = r5;
        ATHCustomTransportState r6 = new ATHCustomTransportState("LOGIN", 4, 5);
        LOGIN = r6;
        $VALUES = new ATHCustomTransportState[]{r2, r3, r4, r5, r6};
    }

    private ATHCustomTransportState(String r1, int r2, int r3) {
        super(r1, r2);
        this.channelState = r3;
    }

    public static ATHCustomTransportState valueOf(String r1) {
        return (ATHCustomTransportState) Enum.valueOf(ATHCustomTransportState.class, r1);
    }

    public static ATHCustomTransportState[] values() {
        return (ATHCustomTransportState[]) $VALUES.clone();
    }

    public final int getChannelState() {
        return this.channelState;
    }
}
