package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PPkGameUserMatchType extends Enum<PPkGameUserMatchType> implements WireEnum {
    private static final /* synthetic */ PPkGameUserMatchType[] $VALUES = null;
    public static final ProtoAdapter<PPkGameUserMatchType> ADAPTER = null;
    public static final PPkGameUserMatchType UNRECOGNIZED = null;
    public static final PPkGameUserMatchType k_pkgame_user_match_type_im = null;
    public static final PPkGameUserMatchType k_pkgame_user_match_type_none = null;
    public static final PPkGameUserMatchType k_pkgame_user_match_type_normal = null;
    public static final PPkGameUserMatchType k_pkgame_user_match_type_teamwork = null;
    private final int value;

    static {
        PPkGameUserMatchType r0 = new PPkGameUserMatchType("k_pkgame_user_match_type_none", 0, 0);
        k_pkgame_user_match_type_none = r0;
        PPkGameUserMatchType r1 = new PPkGameUserMatchType("k_pkgame_user_match_type_normal", 1, 1);
        k_pkgame_user_match_type_normal = r1;
        PPkGameUserMatchType r3 = new PPkGameUserMatchType("k_pkgame_user_match_type_teamwork", 2, 2);
        k_pkgame_user_match_type_teamwork = r3;
        PPkGameUserMatchType r5 = new PPkGameUserMatchType("k_pkgame_user_match_type_im", 3, 3);
        k_pkgame_user_match_type_im = r5;
        PPkGameUserMatchType r7 = new PPkGameUserMatchType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new PPkGameUserMatchType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(PPkGameUserMatchType.class);
    }

    private PPkGameUserMatchType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PPkGameUserMatchType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return k_pkgame_user_match_type_im;
    L14:
        return k_pkgame_user_match_type_teamwork;
    L16:
        return k_pkgame_user_match_type_normal;
    L18:
        return k_pkgame_user_match_type_none;
    }

    public static PPkGameUserMatchType valueOf(String r1) {
        return (PPkGameUserMatchType) Enum.valueOf(PPkGameUserMatchType.class, r1);
    }

    public static PPkGameUserMatchType[] values() {
        return (PPkGameUserMatchType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
