package net.ihago.channel.srv.roompk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ChannelStatus extends Enum<ChannelStatus> implements WireEnum {
    private static final /* synthetic */ ChannelStatus[] $VALUES = null;
    public static final ProtoAdapter<ChannelStatus> ADAPTER = null;
    public static final ChannelStatus CS_CAN_INVITE = null;
    public static final ChannelStatus CS_IS_NOT_CHAT = null;
    public static final ChannelStatus CS_IS_PKING = null;
    public static final ChannelStatus CS_MASTER_IS_NOT_IN_ROOM = null;
    public static final ChannelStatus CS_NONE = null;
    public static final ChannelStatus UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelStatus r0 = new ChannelStatus("CS_NONE", 0, 0);
        CS_NONE = r0;
        ChannelStatus r1 = new ChannelStatus("CS_CAN_INVITE", 1, 1);
        CS_CAN_INVITE = r1;
        ChannelStatus r3 = new ChannelStatus("CS_MASTER_IS_NOT_IN_ROOM", 2, 2);
        CS_MASTER_IS_NOT_IN_ROOM = r3;
        ChannelStatus r5 = new ChannelStatus("CS_IS_NOT_CHAT", 3, 3);
        CS_IS_NOT_CHAT = r5;
        ChannelStatus r7 = new ChannelStatus("CS_IS_PKING", 4, 4);
        CS_IS_PKING = r7;
        ChannelStatus r9 = new ChannelStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ChannelStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelStatus.class);
    }

    private ChannelStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return CS_IS_PKING;
    L16:
        return CS_IS_NOT_CHAT;
    L18:
        return CS_MASTER_IS_NOT_IN_ROOM;
    L20:
        return CS_CAN_INVITE;
    L22:
        return CS_NONE;
    }

    public static ChannelStatus valueOf(String r1) {
        return (ChannelStatus) Enum.valueOf(ChannelStatus.class, r1);
    }

    public static ChannelStatus[] values() {
        return (ChannelStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
