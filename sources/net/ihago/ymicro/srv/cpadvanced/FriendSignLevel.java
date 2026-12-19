package net.ihago.ymicro.srv.cpadvanced;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FriendSignLevel extends Enum<FriendSignLevel> implements WireEnum {
    private static final /* synthetic */ FriendSignLevel[] $VALUES = null;
    public static final ProtoAdapter<FriendSignLevel> ADAPTER = null;
    public static final FriendSignLevel FRIEND_SIGN_LEVEL_NONE = null;
    public static final FriendSignLevel FRIEND_SIGN_LEVEL_ONE = null;
    public static final FriendSignLevel FRIEND_SIGN_LEVEL_THREE = null;
    public static final FriendSignLevel FRIEND_SIGN_LEVEL_TWO = null;
    public static final FriendSignLevel UNRECOGNIZED = null;
    private final int value;

    static {
        FriendSignLevel r0 = new FriendSignLevel("FRIEND_SIGN_LEVEL_NONE", 0, 0);
        FRIEND_SIGN_LEVEL_NONE = r0;
        FriendSignLevel r1 = new FriendSignLevel("FRIEND_SIGN_LEVEL_ONE", 1, 1);
        FRIEND_SIGN_LEVEL_ONE = r1;
        FriendSignLevel r3 = new FriendSignLevel("FRIEND_SIGN_LEVEL_TWO", 2, 2);
        FRIEND_SIGN_LEVEL_TWO = r3;
        FriendSignLevel r5 = new FriendSignLevel("FRIEND_SIGN_LEVEL_THREE", 3, 3);
        FRIEND_SIGN_LEVEL_THREE = r5;
        FriendSignLevel r7 = new FriendSignLevel("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new FriendSignLevel[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(FriendSignLevel.class);
    }

    private FriendSignLevel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FriendSignLevel fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return FRIEND_SIGN_LEVEL_THREE;
    L14:
        return FRIEND_SIGN_LEVEL_TWO;
    L16:
        return FRIEND_SIGN_LEVEL_ONE;
    L18:
        return FRIEND_SIGN_LEVEL_NONE;
    }

    public static FriendSignLevel valueOf(String r1) {
        return (FriendSignLevel) Enum.valueOf(FriendSignLevel.class, r1);
    }

    public static FriendSignLevel[] values() {
        return (FriendSignLevel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
