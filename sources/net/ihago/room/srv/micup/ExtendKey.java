package net.ihago.room.srv.micup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ExtendKey extends Enum<ExtendKey> implements WireEnum {
    private static final /* synthetic */ ExtendKey[] $VALUES = null;
    public static final ProtoAdapter<ExtendKey> ADAPTER = null;
    public static final ExtendKey Avatar = null;
    public static final ExtendKey Duration = null;
    public static final ExtendKey Nick = null;
    public static final ExtendKey SongType = null;
    public static final ExtendKey UNRECOGNIZED = null;
    public static final ExtendKey UnknownKey = null;
    private final int value;

    static {
        ExtendKey r0 = new ExtendKey("UnknownKey", 0, 0);
        UnknownKey = r0;
        ExtendKey r1 = new ExtendKey("Nick", 1, 1);
        Nick = r1;
        ExtendKey r3 = new ExtendKey("Avatar", 2, 2);
        Avatar = r3;
        ExtendKey r5 = new ExtendKey("SongType", 3, 3);
        SongType = r5;
        ExtendKey r7 = new ExtendKey("Duration", 4, 4);
        Duration = r7;
        ExtendKey r9 = new ExtendKey("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ExtendKey[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ExtendKey.class);
    }

    private ExtendKey(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ExtendKey fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return Duration;
    L16:
        return SongType;
    L18:
        return Avatar;
    L20:
        return Nick;
    L22:
        return UnknownKey;
    }

    public static ExtendKey valueOf(String r1) {
        return (ExtendKey) Enum.valueOf(ExtendKey.class, r1);
    }

    public static ExtendKey[] values() {
        return (ExtendKey[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
