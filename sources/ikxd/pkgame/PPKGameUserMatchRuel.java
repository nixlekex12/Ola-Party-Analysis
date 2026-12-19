package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PPKGameUserMatchRuel extends Enum<PPKGameUserMatchRuel> implements WireEnum {
    private static final /* synthetic */ PPKGameUserMatchRuel[] $VALUES = null;
    public static final ProtoAdapter<PPKGameUserMatchRuel> ADAPTER = null;
    public static final PPKGameUserMatchRuel UNRECOGNIZED = null;
    public static final PPKGameUserMatchRuel k_pkgame_user_match_rule_age = null;
    public static final PPKGameUserMatchRuel k_pkgame_user_match_rule_ai = null;
    public static final PPKGameUserMatchRuel k_pkgame_user_match_rule_guide = null;
    public static final PPKGameUserMatchRuel k_pkgame_user_match_rule_location = null;
    public static final PPKGameUserMatchRuel k_pkgame_user_match_rule_none = null;
    public static final PPKGameUserMatchRuel k_pkgame_user_match_rule_whitelist = null;
    private final int value;

    static {
        PPKGameUserMatchRuel r0 = new PPKGameUserMatchRuel("k_pkgame_user_match_rule_none", 0, 0);
        k_pkgame_user_match_rule_none = r0;
        PPKGameUserMatchRuel r1 = new PPKGameUserMatchRuel("k_pkgame_user_match_rule_location", 1, 1);
        k_pkgame_user_match_rule_location = r1;
        PPKGameUserMatchRuel r3 = new PPKGameUserMatchRuel("k_pkgame_user_match_rule_age", 2, 2);
        k_pkgame_user_match_rule_age = r3;
        PPKGameUserMatchRuel r5 = new PPKGameUserMatchRuel("k_pkgame_user_match_rule_whitelist", 3, 3);
        k_pkgame_user_match_rule_whitelist = r5;
        PPKGameUserMatchRuel r7 = new PPKGameUserMatchRuel("k_pkgame_user_match_rule_guide", 4, 4);
        k_pkgame_user_match_rule_guide = r7;
        PPKGameUserMatchRuel r9 = new PPKGameUserMatchRuel("k_pkgame_user_match_rule_ai", 5, 5);
        k_pkgame_user_match_rule_ai = r9;
        PPKGameUserMatchRuel r11 = new PPKGameUserMatchRuel("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new PPKGameUserMatchRuel[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(PPKGameUserMatchRuel.class);
    }

    private PPKGameUserMatchRuel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PPKGameUserMatchRuel fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return k_pkgame_user_match_rule_ai;
    L18:
        return k_pkgame_user_match_rule_guide;
    L20:
        return k_pkgame_user_match_rule_whitelist;
    L22:
        return k_pkgame_user_match_rule_age;
    L24:
        return k_pkgame_user_match_rule_location;
    L26:
        return k_pkgame_user_match_rule_none;
    }

    public static PPKGameUserMatchRuel valueOf(String r1) {
        return (PPKGameUserMatchRuel) Enum.valueOf(PPKGameUserMatchRuel.class, r1);
    }

    public static PPKGameUserMatchRuel[] values() {
        return (PPKGameUserMatchRuel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
