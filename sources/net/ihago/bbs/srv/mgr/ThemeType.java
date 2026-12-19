package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ThemeType extends Enum<ThemeType> implements WireEnum {
    private static final /* synthetic */ ThemeType[] $VALUES = null;
    public static final ProtoAdapter<ThemeType> ADAPTER = null;
    public static final ThemeType THEME_NONE = null;
    public static final ThemeType THEME_NORMAL = null;
    public static final ThemeType THEME_TOP_OF_WEEK = null;
    public static final ThemeType UNRECOGNIZED = null;
    private final int value;

    static {
        ThemeType r0 = new ThemeType("THEME_NONE", 0, 0);
        THEME_NONE = r0;
        ThemeType r1 = new ThemeType("THEME_TOP_OF_WEEK", 1, 1);
        THEME_TOP_OF_WEEK = r1;
        ThemeType r3 = new ThemeType("THEME_NORMAL", 2, 2);
        THEME_NORMAL = r3;
        ThemeType r5 = new ThemeType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ThemeType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ThemeType.class);
    }

    private ThemeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ThemeType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return THEME_NORMAL;
    L12:
        return THEME_TOP_OF_WEEK;
    L14:
        return THEME_NONE;
    }

    public static ThemeType valueOf(String r1) {
        return (ThemeType) Enum.valueOf(ThemeType.class, r1);
    }

    public static ThemeType[] values() {
        return (ThemeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
