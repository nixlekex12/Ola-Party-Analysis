package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BackgroundExpandType extends Enum<BackgroundExpandType> implements WireEnum {
    private static final /* synthetic */ BackgroundExpandType[] $VALUES = null;
    public static final ProtoAdapter<BackgroundExpandType> ADAPTER = null;
    public static final BackgroundExpandType BET_NONE = null;
    public static final BackgroundExpandType BET_OVERLAY_ATTR_INFO = null;
    public static final BackgroundExpandType BET_USER_INFO = null;
    public static final BackgroundExpandType UNRECOGNIZED = null;
    private final int value;

    static {
        BackgroundExpandType r0 = new BackgroundExpandType("BET_NONE", 0, 0);
        BET_NONE = r0;
        BackgroundExpandType r1 = new BackgroundExpandType("BET_USER_INFO", 1, 1);
        BET_USER_INFO = r1;
        BackgroundExpandType r3 = new BackgroundExpandType("BET_OVERLAY_ATTR_INFO", 2, 3);
        BET_OVERLAY_ATTR_INFO = r3;
        BackgroundExpandType r5 = new BackgroundExpandType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new BackgroundExpandType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(BackgroundExpandType.class);
    }

    private BackgroundExpandType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BackgroundExpandType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 3) goto L10;
        return UNRECOGNIZED;
    L10:
        return BET_OVERLAY_ATTR_INFO;
    L12:
        return BET_USER_INFO;
    L14:
        return BET_NONE;
    }

    public static BackgroundExpandType valueOf(String r1) {
        return (BackgroundExpandType) Enum.valueOf(BackgroundExpandType.class, r1);
    }

    public static BackgroundExpandType[] values() {
        return (BackgroundExpandType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
