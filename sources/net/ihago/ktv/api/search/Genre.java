package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Genre extends Enum<Genre> implements WireEnum {
    private static final /* synthetic */ Genre[] $VALUES = null;
    public static final ProtoAdapter<Genre> ADAPTER = null;
    public static final Genre UNRECOGNIZED = null;
    public static final Genre kGenreBallad = null;
    public static final Genre kGenreElectron = null;
    public static final Genre kGenreJazz = null;
    public static final Genre kGenreOther = null;
    public static final Genre kGenrePop = null;
    public static final Genre kGenreRap = null;
    public static final Genre kGenreRnB = null;
    public static final Genre kGenreRock = null;
    public static final Genre kGenreRural = null;
    public static final Genre kGenreUnknown = null;
    private final int value;

    static {
        Genre r0 = new Genre("kGenreUnknown", 0, 0);
        kGenreUnknown = r0;
        Genre r1 = new Genre("kGenreBallad", 1, 1);
        kGenreBallad = r1;
        Genre r3 = new Genre("kGenreRock", 2, 2);
        kGenreRock = r3;
        Genre r5 = new Genre("kGenreRural", 3, 3);
        kGenreRural = r5;
        Genre r7 = new Genre("kGenreRap", 4, 4);
        kGenreRap = r7;
        Genre r9 = new Genre("kGenreElectron", 5, 5);
        kGenreElectron = r9;
        Genre r11 = new Genre("kGenreJazz", 6, 6);
        kGenreJazz = r11;
        Genre r13 = new Genre("kGenreRnB", 7, 7);
        kGenreRnB = r13;
        Genre r15 = new Genre("kGenrePop", 8, 8);
        kGenrePop = r15;
        Genre r14 = new Genre("kGenreOther", 9, 9);
        kGenreOther = r14;
        Genre r12 = new Genre("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r12;
        $VALUES = new Genre[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(Genre.class);
    }

    private Genre(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Genre fromValue(int r0) {
        switch(r0) {
            case 0: goto L24;
            case 1: goto L22;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L16;
            case 5: goto L14;
            case 6: goto L12;
            case 7: goto L10;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kGenreOther;
    L8:
        return kGenrePop;
    L10:
        return kGenreRnB;
    L12:
        return kGenreJazz;
    L14:
        return kGenreElectron;
    L16:
        return kGenreRap;
    L18:
        return kGenreRural;
    L20:
        return kGenreRock;
    L22:
        return kGenreBallad;
    L24:
        return kGenreUnknown;
    }

    public static Genre valueOf(String r1) {
        return (Genre) Enum.valueOf(Genre.class, r1);
    }

    public static Genre[] values() {
        return (Genre[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
