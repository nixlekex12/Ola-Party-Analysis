package net.ihago.ktv.api.biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ExtendKey extends Enum<ExtendKey> implements WireEnum {
    private static final /* synthetic */ ExtendKey[] $VALUES = null;
    public static final ProtoAdapter<ExtendKey> ADAPTER = null;
    public static final ExtendKey Avatar = null;
    public static final ExtendKey Composer = null;
    public static final ExtendKey Copyright = null;
    public static final ExtendKey CoverImageUrl = null;
    public static final ExtendKey ExtendKeyNotUse = null;
    public static final ExtendKey Nick = null;
    public static final ExtendKey OriginalSinger = null;
    public static final ExtendKey SongName = null;
    public static final ExtendKey SongWriters = null;
    public static final ExtendKey UNRECOGNIZED = null;
    private final int value;

    static {
        ExtendKey r0 = new ExtendKey("ExtendKeyNotUse", 0, 0);
        ExtendKeyNotUse = r0;
        ExtendKey r1 = new ExtendKey("Nick", 1, 1);
        Nick = r1;
        ExtendKey r3 = new ExtendKey("Avatar", 2, 2);
        Avatar = r3;
        ExtendKey r5 = new ExtendKey("SongName", 3, 3);
        SongName = r5;
        ExtendKey r7 = new ExtendKey("OriginalSinger", 4, 4);
        OriginalSinger = r7;
        ExtendKey r9 = new ExtendKey("SongWriters", 5, 5);
        SongWriters = r9;
        ExtendKey r11 = new ExtendKey("Composer", 6, 6);
        Composer = r11;
        ExtendKey r13 = new ExtendKey("CoverImageUrl", 7, 7);
        CoverImageUrl = r13;
        ExtendKey r15 = new ExtendKey("Copyright", 8, 8);
        Copyright = r15;
        ExtendKey r14 = new ExtendKey("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r14;
        $VALUES = new ExtendKey[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(ExtendKey.class);
    }

    private ExtendKey(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ExtendKey fromValue(int r0) {
        switch(r0) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return Copyright;
    L8:
        return CoverImageUrl;
    L10:
        return Composer;
    L12:
        return SongWriters;
    L14:
        return OriginalSinger;
    L16:
        return SongName;
    L18:
        return Avatar;
    L20:
        return Nick;
    L22:
        return ExtendKeyNotUse;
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
