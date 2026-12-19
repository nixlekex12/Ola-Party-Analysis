package net.ihago.ymicro.api.hmtagmgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TagType extends Enum<TagType> implements WireEnum {
    private static final /* synthetic */ TagType[] $VALUES = null;
    public static final ProtoAdapter<TagType> ADAPTER = null;
    public static final TagType ETT_CHARACTER = null;
    public static final TagType ETT_CONSTELLATION = null;
    public static final TagType ETT_INTEREST = null;
    public static final TagType ETT_MT_FICTION = null;
    public static final TagType ETT_MT_MANGA = null;
    public static final TagType ETT_MT_OTHERS = null;
    public static final TagType ETT_NONE = null;
    public static final TagType ETT_PERSONALITY = null;
    public static final TagType ETT_PERSONAL_RAIT = null;
    public static final TagType UNRECOGNIZED = null;
    private final int value;

    static {
        TagType r0 = new TagType("ETT_NONE", 0, 0);
        ETT_NONE = r0;
        TagType r1 = new TagType("ETT_MT_FICTION", 1, 1);
        ETT_MT_FICTION = r1;
        TagType r3 = new TagType("ETT_MT_MANGA", 2, 2);
        ETT_MT_MANGA = r3;
        TagType r5 = new TagType("ETT_MT_OTHERS", 3, 3);
        ETT_MT_OTHERS = r5;
        TagType r7 = new TagType("ETT_CHARACTER", 4, 11);
        ETT_CHARACTER = r7;
        TagType r9 = new TagType("ETT_PERSONALITY", 5, 12);
        ETT_PERSONALITY = r9;
        TagType r11 = new TagType("ETT_PERSONAL_RAIT", 6, 13);
        ETT_PERSONAL_RAIT = r11;
        TagType r13 = new TagType("ETT_INTEREST", 7, 14);
        ETT_INTEREST = r13;
        TagType r12 = new TagType("ETT_CONSTELLATION", 8, 15);
        ETT_CONSTELLATION = r12;
        TagType r10 = new TagType("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r10;
        $VALUES = new TagType[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(TagType.class);
    }

    private TagType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TagType fromValue(int r1) {
        if (r1 == 0) goto L29;
        if (r1 == 1) goto L27;
        if (r1 == 2) goto L25;
        if (r1 == 3) goto L23;
        switch(r1) {
            case 11: goto L21;
            case 12: goto L19;
            case 13: goto L17;
            case 14: goto L15;
            case 15: goto L13;
            default: goto L11;
        };
    L11:
        return UNRECOGNIZED;
    L13:
        return ETT_CONSTELLATION;
    L15:
        return ETT_INTEREST;
    L17:
        return ETT_PERSONAL_RAIT;
    L19:
        return ETT_PERSONALITY;
    L21:
        return ETT_CHARACTER;
    L23:
        return ETT_MT_OTHERS;
    L25:
        return ETT_MT_MANGA;
    L27:
        return ETT_MT_FICTION;
    L29:
        return ETT_NONE;
    }

    public static TagType valueOf(String r1) {
        return (TagType) Enum.valueOf(TagType.class, r1);
    }

    public static TagType[] values() {
        return (TagType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
