package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Language extends Enum<Language> implements WireEnum {
    private static final /* synthetic */ Language[] $VALUES = null;
    public static final ProtoAdapter<Language> ADAPTER = null;
    public static final Language UNRECOGNIZED = null;
    public static final Language kLangCantonese = null;
    public static final Language kLangChinese = null;
    public static final Language kLangEnglish = null;
    public static final Language kLangFilipino = null;
    public static final Language kLangFrench = null;
    public static final Language kLangGerman = null;
    public static final Language kLangIndonesian = null;
    public static final Language kLangItalian = null;
    public static final Language kLangJapanese = null;
    public static final Language kLangKorean = null;
    public static final Language kLangMalay = null;
    public static final Language kLangOther = null;
    public static final Language kLangPortuguese = null;
    public static final Language kLangRussian = null;
    public static final Language kLangSpanish = null;
    public static final Language kLangThai = null;
    public static final Language kLangUnknown = null;
    public static final Language kLangVietnamese = null;
    private final int value;

    static {
        Language r0 = new Language("kLangUnknown", 0, 0);
        kLangUnknown = r0;
        Language r1 = new Language("kLangEnglish", 1, 1);
        kLangEnglish = r1;
        Language r3 = new Language("kLangChinese", 2, 2);
        kLangChinese = r3;
        Language r5 = new Language("kLangJapanese", 3, 3);
        kLangJapanese = r5;
        Language r7 = new Language("kLangKorean", 4, 4);
        kLangKorean = r7;
        Language r9 = new Language("kLangItalian", 5, 5);
        kLangItalian = r9;
        Language r11 = new Language("kLangMalay", 6, 6);
        kLangMalay = r11;
        Language r13 = new Language("kLangThai", 7, 7);
        kLangThai = r13;
        Language r15 = new Language("kLangFilipino", 8, 8);
        kLangFilipino = r15;
        Language r14 = new Language("kLangCantonese", 9, 9);
        kLangCantonese = r14;
        Language r12 = new Language("kLangVietnamese", 10, 10);
        kLangVietnamese = r12;
        Language r10 = new Language("kLangSpanish", 11, 11);
        kLangSpanish = r10;
        Language r8 = new Language("kLangFrench", 12, 12);
        kLangFrench = r8;
        Language r6 = new Language("kLangRussian", 13, 13);
        kLangRussian = r6;
        Language r4 = new Language("kLangGerman", 14, 14);
        kLangGerman = r4;
        Language r2 = new Language("kLangPortuguese", 15, 15);
        kLangPortuguese = r2;
        Language r16 = new Language("kLangOther", 16, 16);
        kLangOther = r16;
        Language r17 = new Language("kLangIndonesian", 17, 17);
        kLangIndonesian = r17;
        Language r18 = new Language("UNRECOGNIZED", 18, -1);
        UNRECOGNIZED = r18;
        $VALUES = new Language[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18};
        ADAPTER = ProtoAdapter.newEnumAdapter(Language.class);
    }

    private Language(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Language fromValue(int r0) {
        switch(r0) {
            case 0: goto L40;
            case 1: goto L38;
            case 2: goto L36;
            case 3: goto L34;
            case 4: goto L32;
            case 5: goto L30;
            case 6: goto L28;
            case 7: goto L26;
            case 8: goto L24;
            case 9: goto L22;
            case 10: goto L20;
            case 11: goto L18;
            case 12: goto L16;
            case 13: goto L14;
            case 14: goto L12;
            case 15: goto L10;
            case 16: goto L8;
            case 17: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kLangIndonesian;
    L8:
        return kLangOther;
    L10:
        return kLangPortuguese;
    L12:
        return kLangGerman;
    L14:
        return kLangRussian;
    L16:
        return kLangFrench;
    L18:
        return kLangSpanish;
    L20:
        return kLangVietnamese;
    L22:
        return kLangCantonese;
    L24:
        return kLangFilipino;
    L26:
        return kLangThai;
    L28:
        return kLangMalay;
    L30:
        return kLangItalian;
    L32:
        return kLangKorean;
    L34:
        return kLangJapanese;
    L36:
        return kLangChinese;
    L38:
        return kLangEnglish;
    L40:
        return kLangUnknown;
    }

    public static Language valueOf(String r1) {
        return (Language) Enum.valueOf(Language.class, r1);
    }

    public static Language[] values() {
        return (Language[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
