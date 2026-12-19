package net.ihago.room.api.bigemoji;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EEmojiType extends Enum<EEmojiType> implements WireEnum {
    private static final /* synthetic */ EEmojiType[] $VALUES = null;
    public static final ProtoAdapter<EEmojiType> ADAPTER = null;
    public static final EEmojiType EmojiNormal = null;
    public static final EEmojiType Exclusive = null;
    public static final EEmojiType UNRECOGNIZED = null;
    private final int value;

    static {
        EEmojiType r0 = new EEmojiType("EmojiNormal", 0, 0);
        EmojiNormal = r0;
        EEmojiType r1 = new EEmojiType("Exclusive", 1, 1);
        Exclusive = r1;
        EEmojiType r3 = new EEmojiType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EEmojiType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EEmojiType.class);
    }

    private EEmojiType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EEmojiType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Exclusive;
    L10:
        return EmojiNormal;
    }

    public static EEmojiType valueOf(String r1) {
        return (EEmojiType) Enum.valueOf(EEmojiType.class, r1);
    }

    public static EEmojiType[] values() {
        return (EEmojiType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
