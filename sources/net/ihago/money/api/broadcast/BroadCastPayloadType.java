package net.ihago.money.api.broadcast;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BroadCastPayloadType extends Enum<BroadCastPayloadType> implements WireEnum {
    private static final /* synthetic */ BroadCastPayloadType[] $VALUES = null;
    public static final ProtoAdapter<BroadCastPayloadType> ADAPTER = null;
    public static final BroadCastPayloadType UNRECOGNIZED = null;
    public static final BroadCastPayloadType kBroadCastPayloadShow = null;
    public static final BroadCastPayloadType kBroadCastPayloadUnknown = null;
    public static final BroadCastPayloadType kBroadCastPayloadVoiceChatInvite = null;
    public static final BroadCastPayloadType kBroadCastPayloadWebJump = null;
    private final int value;

    static {
        BroadCastPayloadType r0 = new BroadCastPayloadType("kBroadCastPayloadUnknown", 0, 0);
        kBroadCastPayloadUnknown = r0;
        BroadCastPayloadType r1 = new BroadCastPayloadType("kBroadCastPayloadShow", 1, 1);
        kBroadCastPayloadShow = r1;
        BroadCastPayloadType r3 = new BroadCastPayloadType("kBroadCastPayloadWebJump", 2, 2);
        kBroadCastPayloadWebJump = r3;
        BroadCastPayloadType r5 = new BroadCastPayloadType("kBroadCastPayloadVoiceChatInvite", 3, 3);
        kBroadCastPayloadVoiceChatInvite = r5;
        BroadCastPayloadType r7 = new BroadCastPayloadType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new BroadCastPayloadType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(BroadCastPayloadType.class);
    }

    private BroadCastPayloadType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BroadCastPayloadType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kBroadCastPayloadVoiceChatInvite;
    L14:
        return kBroadCastPayloadWebJump;
    L16:
        return kBroadCastPayloadShow;
    L18:
        return kBroadCastPayloadUnknown;
    }

    public static BroadCastPayloadType valueOf(String r1) {
        return (BroadCastPayloadType) Enum.valueOf(BroadCastPayloadType.class, r1);
    }

    public static BroadCastPayloadType[] values() {
        return (BroadCastPayloadType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
