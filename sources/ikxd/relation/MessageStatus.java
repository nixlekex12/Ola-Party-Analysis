package ikxd.relation;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum MessageStatus extends Enum<MessageStatus> implements WireEnum {
    private static final /* synthetic */ MessageStatus[] $VALUES = null;
    public static final ProtoAdapter<MessageStatus> ADAPTER = null;
    public static final MessageStatus AddFriendReqDelete = null;
    public static final MessageStatus AddFriendReqIgnore = null;
    public static final MessageStatus AddFriendReqPending = null;
    public static final MessageStatus AddFriendReqVerifyOk = null;
    public static final MessageStatus UNRECOGNIZED = null;
    private final int value;

    static {
        MessageStatus r0 = new MessageStatus("AddFriendReqVerifyOk", 0, 0);
        AddFriendReqVerifyOk = r0;
        MessageStatus r1 = new MessageStatus("AddFriendReqPending", 1, 1);
        AddFriendReqPending = r1;
        MessageStatus r3 = new MessageStatus("AddFriendReqIgnore", 2, 2);
        AddFriendReqIgnore = r3;
        MessageStatus r5 = new MessageStatus("AddFriendReqDelete", 3, 3);
        AddFriendReqDelete = r5;
        MessageStatus r7 = new MessageStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new MessageStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(MessageStatus.class);
    }

    private MessageStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MessageStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return AddFriendReqDelete;
    L14:
        return AddFriendReqIgnore;
    L16:
        return AddFriendReqPending;
    L18:
        return AddFriendReqVerifyOk;
    }

    public static MessageStatus valueOf(String r1) {
        return (MessageStatus) Enum.valueOf(MessageStatus.class, r1);
    }

    public static MessageStatus[] values() {
        return (MessageStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
