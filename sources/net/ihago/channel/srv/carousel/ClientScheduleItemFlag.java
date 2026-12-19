package net.ihago.channel.srv.carousel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ClientScheduleItemFlag extends Enum<ClientScheduleItemFlag> implements WireEnum {
    private static final /* synthetic */ ClientScheduleItemFlag[] $VALUES = null;
    public static final ProtoAdapter<ClientScheduleItemFlag> ADAPTER = null;
    public static final ClientScheduleItemFlag CSIF_ADD = null;
    public static final ClientScheduleItemFlag CSIF_DEL = null;
    public static final ClientScheduleItemFlag CSIF_NONE = null;
    public static final ClientScheduleItemFlag CSIF_UPDATE = null;
    public static final ClientScheduleItemFlag UNRECOGNIZED = null;
    private final int value;

    static {
        ClientScheduleItemFlag r0 = new ClientScheduleItemFlag("CSIF_NONE", 0, 0);
        CSIF_NONE = r0;
        ClientScheduleItemFlag r1 = new ClientScheduleItemFlag("CSIF_ADD", 1, 1);
        CSIF_ADD = r1;
        ClientScheduleItemFlag r3 = new ClientScheduleItemFlag("CSIF_DEL", 2, 2);
        CSIF_DEL = r3;
        ClientScheduleItemFlag r5 = new ClientScheduleItemFlag("CSIF_UPDATE", 3, 3);
        CSIF_UPDATE = r5;
        ClientScheduleItemFlag r7 = new ClientScheduleItemFlag("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ClientScheduleItemFlag[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ClientScheduleItemFlag.class);
    }

    private ClientScheduleItemFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ClientScheduleItemFlag fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return CSIF_UPDATE;
    L14:
        return CSIF_DEL;
    L16:
        return CSIF_ADD;
    L18:
        return CSIF_NONE;
    }

    public static ClientScheduleItemFlag valueOf(String r1) {
        return (ClientScheduleItemFlag) Enum.valueOf(ClientScheduleItemFlag.class, r1);
    }

    public static ClientScheduleItemFlag[] values() {
        return (ClientScheduleItemFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
