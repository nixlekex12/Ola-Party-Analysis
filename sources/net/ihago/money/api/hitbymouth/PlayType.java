package net.ihago.money.api.hitbymouth;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PlayType extends Enum<PlayType> implements WireEnum {
    private static final /* synthetic */ PlayType[] $VALUES = null;
    public static final ProtoAdapter<PlayType> ADAPTER = null;
    public static final PlayType PT_NUMBER = null;
    public static final PlayType PT_WORD = null;
    public static final PlayType PlayType_NONE = null;
    public static final PlayType UNRECOGNIZED = null;
    private final int value;

    static {
        PlayType r0 = new PlayType("PlayType_NONE", 0, 0);
        PlayType_NONE = r0;
        PlayType r1 = new PlayType("PT_NUMBER", 1, 1);
        PT_NUMBER = r1;
        PlayType r3 = new PlayType("PT_WORD", 2, 2);
        PT_WORD = r3;
        PlayType r5 = new PlayType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PlayType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PlayType.class);
    }

    private PlayType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PlayType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PT_WORD;
    L12:
        return PT_NUMBER;
    L14:
        return PlayType_NONE;
    }

    public static PlayType valueOf(String r1) {
        return (PlayType) Enum.valueOf(PlayType.class, r1);
    }

    public static PlayType[] values() {
        return (PlayType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
