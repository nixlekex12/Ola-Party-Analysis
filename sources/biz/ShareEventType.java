package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ShareEventType extends Enum<ShareEventType> implements WireEnum {
    private static final /* synthetic */ ShareEventType[] $VALUES = null;
    public static final ProtoAdapter<ShareEventType> ADAPTER = null;
    public static final ShareEventType SHARE_GAME = null;
    public static final ShareEventType SHARE_NONE = null;
    public static final ShareEventType SHARE_ROOM = null;
    public static final ShareEventType UNRECOGNIZED = null;
    private final int value;

    static {
        ShareEventType r0 = new ShareEventType("SHARE_NONE", 0, 0);
        SHARE_NONE = r0;
        ShareEventType r1 = new ShareEventType("SHARE_ROOM", 1, 1);
        SHARE_ROOM = r1;
        ShareEventType r3 = new ShareEventType("SHARE_GAME", 2, 2);
        SHARE_GAME = r3;
        ShareEventType r5 = new ShareEventType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ShareEventType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ShareEventType.class);
    }

    private ShareEventType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShareEventType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return SHARE_GAME;
    L12:
        return SHARE_ROOM;
    L14:
        return SHARE_NONE;
    }

    public static ShareEventType valueOf(String r1) {
        return (ShareEventType) Enum.valueOf(ShareEventType.class, r1);
    }

    public static ShareEventType[] values() {
        return (ShareEventType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
