package net.ihago.room.srv.micup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SongLibType extends Enum<SongLibType> implements WireEnum {
    private static final /* synthetic */ SongLibType[] $VALUES = null;
    public static final ProtoAdapter<SongLibType> ADAPTER = null;
    public static final SongLibType Beginner = null;
    public static final SongLibType Dangdut = null;
    public static final SongLibType IndonesianMusic = null;
    public static final SongLibType International = null;
    public static final SongLibType KPOP = null;
    public static final SongLibType LoveSong = null;
    public static final SongLibType MostPopular = null;
    public static final SongLibType UNRECOGNIZED = null;
    public static final SongLibType Younger = null;
    private final int value;

    static {
        SongLibType r0 = new SongLibType("MostPopular", 0, 0);
        MostPopular = r0;
        SongLibType r1 = new SongLibType("Beginner", 1, 1);
        Beginner = r1;
        SongLibType r3 = new SongLibType("IndonesianMusic", 2, 2);
        IndonesianMusic = r3;
        SongLibType r5 = new SongLibType("LoveSong", 3, 3);
        LoveSong = r5;
        SongLibType r7 = new SongLibType("Dangdut", 4, 4);
        Dangdut = r7;
        SongLibType r9 = new SongLibType("Younger", 5, 5);
        Younger = r9;
        SongLibType r11 = new SongLibType("International", 6, 6);
        International = r11;
        SongLibType r13 = new SongLibType("KPOP", 7, 7);
        KPOP = r13;
        SongLibType r15 = new SongLibType("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new SongLibType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(SongLibType.class);
    }

    private SongLibType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SongLibType fromValue(int r0) {
        switch(r0) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return KPOP;
    L8:
        return International;
    L10:
        return Younger;
    L12:
        return Dangdut;
    L14:
        return LoveSong;
    L16:
        return IndonesianMusic;
    L18:
        return Beginner;
    L20:
        return MostPopular;
    }

    public static SongLibType valueOf(String r1) {
        return (SongLibType) Enum.valueOf(SongLibType.class, r1);
    }

    public static SongLibType[] values() {
        return (SongLibType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
