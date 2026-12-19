package net.ihago.room.api.bigemoji;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EmojiCase extends Enum<EmojiCase> implements WireEnum {
    private static final /* synthetic */ EmojiCase[] $VALUES = null;
    public static final ProtoAdapter<EmojiCase> ADAPTER = null;
    public static final EmojiCase EMOJI_CASE_NONE = null;
    public static final EmojiCase EMOJI_CASE_VIDEO_ROOM = null;
    public static final EmojiCase UNRECOGNIZED = null;
    private final int value;

    static {
        EmojiCase r0 = new EmojiCase("EMOJI_CASE_NONE", 0, 0);
        EMOJI_CASE_NONE = r0;
        EmojiCase r1 = new EmojiCase("EMOJI_CASE_VIDEO_ROOM", 1, 10);
        EMOJI_CASE_VIDEO_ROOM = r1;
        EmojiCase r3 = new EmojiCase("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EmojiCase[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EmojiCase.class);
    }

    private EmojiCase(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EmojiCase fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 10) goto L8;
        return UNRECOGNIZED;
    L8:
        return EMOJI_CASE_VIDEO_ROOM;
    L10:
        return EMOJI_CASE_NONE;
    }

    public static EmojiCase valueOf(String r1) {
        return (EmojiCase) Enum.valueOf(EmojiCase.class, r1);
    }

    public static EmojiCase[] values() {
        return (EmojiCase[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
