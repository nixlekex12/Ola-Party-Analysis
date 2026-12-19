package net.ihago.ymicro.srv.cpadvanced;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FriendSignType extends Enum<FriendSignType> implements WireEnum {
    private static final /* synthetic */ FriendSignType[] $VALUES = null;
    public static final ProtoAdapter<FriendSignType> ADAPTER = null;
    public static final FriendSignType FRIEND_SIGN_TYPE_ACCOMPANY = null;
    public static final FriendSignType FRIEND_SIGN_TYPE_CHAT = null;
    public static final FriendSignType FRIEND_SIGN_TYPE_GAME = null;
    public static final FriendSignType FRIEND_SIGN_TYPE_NONE = null;
    public static final FriendSignType UNRECOGNIZED = null;
    private final int value;

    static {
        FriendSignType r0 = new FriendSignType("FRIEND_SIGN_TYPE_NONE", 0, 0);
        FRIEND_SIGN_TYPE_NONE = r0;
        FriendSignType r1 = new FriendSignType("FRIEND_SIGN_TYPE_CHAT", 1, 1);
        FRIEND_SIGN_TYPE_CHAT = r1;
        FriendSignType r3 = new FriendSignType("FRIEND_SIGN_TYPE_ACCOMPANY", 2, 2);
        FRIEND_SIGN_TYPE_ACCOMPANY = r3;
        FriendSignType r5 = new FriendSignType("FRIEND_SIGN_TYPE_GAME", 3, 3);
        FRIEND_SIGN_TYPE_GAME = r5;
        FriendSignType r7 = new FriendSignType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new FriendSignType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(FriendSignType.class);
    }

    private FriendSignType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FriendSignType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return FRIEND_SIGN_TYPE_GAME;
    L14:
        return FRIEND_SIGN_TYPE_ACCOMPANY;
    L16:
        return FRIEND_SIGN_TYPE_CHAT;
    L18:
        return FRIEND_SIGN_TYPE_NONE;
    }

    public static FriendSignType valueOf(String r1) {
        return (FriendSignType) Enum.valueOf(FriendSignType.class, r1);
    }

    public static FriendSignType[] values() {
        return (FriendSignType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
