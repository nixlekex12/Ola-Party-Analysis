package net.ihago.social.api.aiencourage;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum InvokeType extends Enum<InvokeType> implements WireEnum {
    private static final /* synthetic */ InvokeType[] $VALUES = null;
    public static final ProtoAdapter<InvokeType> ADAPTER = null;
    public static final InvokeType AiAddFriends = null;
    public static final InvokeType AiInviteGame = null;
    public static final InvokeType AiSendIMMsg = null;
    public static final InvokeType InvokeTypeNotUse = null;
    public static final InvokeType UNRECOGNIZED = null;
    private final int value;

    static {
        InvokeType r0 = new InvokeType("InvokeTypeNotUse", 0, 0);
        InvokeTypeNotUse = r0;
        InvokeType r1 = new InvokeType("AiSendIMMsg", 1, 1);
        AiSendIMMsg = r1;
        InvokeType r3 = new InvokeType("AiAddFriends", 2, 2);
        AiAddFriends = r3;
        InvokeType r5 = new InvokeType("AiInviteGame", 3, 4);
        AiInviteGame = r5;
        InvokeType r7 = new InvokeType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new InvokeType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(InvokeType.class);
    }

    private InvokeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static InvokeType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 4) goto L12;
        return UNRECOGNIZED;
    L12:
        return AiInviteGame;
    L14:
        return AiAddFriends;
    L16:
        return AiSendIMMsg;
    L18:
        return InvokeTypeNotUse;
    }

    public static InvokeType valueOf(String r1) {
        return (InvokeType) Enum.valueOf(InvokeType.class, r1);
    }

    public static InvokeType[] values() {
        return (InvokeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
