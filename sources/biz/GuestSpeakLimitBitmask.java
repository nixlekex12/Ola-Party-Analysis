package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum GuestSpeakLimitBitmask extends Enum<GuestSpeakLimitBitmask> implements WireEnum {
    private static final /* synthetic */ GuestSpeakLimitBitmask[] $VALUES = null;
    public static final ProtoAdapter<GuestSpeakLimitBitmask> ADAPTER = null;
    public static final GuestSpeakLimitBitmask GSA_AUDIO = null;
    public static final GuestSpeakLimitBitmask GSA_GAME_INVITE = null;
    public static final GuestSpeakLimitBitmask GSA_IMAGE = null;
    public static final GuestSpeakLimitBitmask GSA_NONE = null;
    public static final GuestSpeakLimitBitmask GSA_RAND_EMOJI = null;
    public static final GuestSpeakLimitBitmask GSA_TEXT = null;
    public static final GuestSpeakLimitBitmask UNRECOGNIZED = null;
    private final int value;

    static {
        GuestSpeakLimitBitmask r0 = new GuestSpeakLimitBitmask("GSA_NONE", 0, 0);
        GSA_NONE = r0;
        GuestSpeakLimitBitmask r1 = new GuestSpeakLimitBitmask("GSA_TEXT", 1, 1);
        GSA_TEXT = r1;
        GuestSpeakLimitBitmask r3 = new GuestSpeakLimitBitmask("GSA_IMAGE", 2, 2);
        GSA_IMAGE = r3;
        GuestSpeakLimitBitmask r5 = new GuestSpeakLimitBitmask("GSA_AUDIO", 3, 4);
        GSA_AUDIO = r5;
        GuestSpeakLimitBitmask r7 = new GuestSpeakLimitBitmask("GSA_GAME_INVITE", 4, 8);
        GSA_GAME_INVITE = r7;
        GuestSpeakLimitBitmask r10 = new GuestSpeakLimitBitmask("GSA_RAND_EMOJI", 5, 16);
        GSA_RAND_EMOJI = r10;
        GuestSpeakLimitBitmask r11 = new GuestSpeakLimitBitmask("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new GuestSpeakLimitBitmask[]{r0, r1, r3, r5, r7, r10, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(GuestSpeakLimitBitmask.class);
    }

    private GuestSpeakLimitBitmask(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GuestSpeakLimitBitmask fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 4) goto L20;
        if (r1 == 8) goto L18;
        if (r1 == 16) goto L16;
        return UNRECOGNIZED;
    L16:
        return GSA_RAND_EMOJI;
    L18:
        return GSA_GAME_INVITE;
    L20:
        return GSA_AUDIO;
    L22:
        return GSA_IMAGE;
    L24:
        return GSA_TEXT;
    L26:
        return GSA_NONE;
    }

    public static GuestSpeakLimitBitmask valueOf(String r1) {
        return (GuestSpeakLimitBitmask) Enum.valueOf(GuestSpeakLimitBitmask.class, r1);
    }

    public static GuestSpeakLimitBitmask[] values() {
        return (GuestSpeakLimitBitmask[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
