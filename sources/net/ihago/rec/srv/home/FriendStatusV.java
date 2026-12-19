package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FriendStatusV extends Enum<FriendStatusV> implements WireEnum {
    private static final /* synthetic */ FriendStatusV[] $VALUES = null;
    public static final ProtoAdapter<FriendStatusV> ADAPTER = null;
    public static final FriendStatusV Channel = null;
    public static final FriendStatusV Gaming = null;
    public static final FriendStatusV Living = null;
    public static final FriendStatusV None = null;
    public static final FriendStatusV UNRECOGNIZED = null;
    private final int value;

    static {
        FriendStatusV r0 = new FriendStatusV("None", 0, 0);
        None = r0;
        FriendStatusV r1 = new FriendStatusV("Gaming", 1, 1);
        Gaming = r1;
        FriendStatusV r3 = new FriendStatusV("Channel", 2, 2);
        Channel = r3;
        FriendStatusV r5 = new FriendStatusV("Living", 3, 3);
        Living = r5;
        FriendStatusV r7 = new FriendStatusV("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new FriendStatusV[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(FriendStatusV.class);
    }

    private FriendStatusV(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FriendStatusV fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return Living;
    L14:
        return Channel;
    L16:
        return Gaming;
    L18:
        return None;
    }

    public static FriendStatusV valueOf(String r1) {
        return (FriendStatusV) Enum.valueOf(FriendStatusV.class, r1);
    }

    public static FriendStatusV[] values() {
        return (FriendStatusV[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
