package net.ihago.channel.srv.themeroom;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ThemeType extends Enum<ThemeType> implements WireEnum {
    private static final /* synthetic */ ThemeType[] $VALUES = null;
    public static final ProtoAdapter<ThemeType> ADAPTER = null;
    public static final ThemeType ThemeType_CoCreate = null;
    public static final ThemeType ThemeType_None = null;
    public static final ThemeType ThemeType_Normal = null;
    public static final ThemeType UNRECOGNIZED = null;
    private final int value;

    static {
        ThemeType r0 = new ThemeType("ThemeType_None", 0, 0);
        ThemeType_None = r0;
        ThemeType r1 = new ThemeType("ThemeType_Normal", 1, 1);
        ThemeType_Normal = r1;
        ThemeType r3 = new ThemeType("ThemeType_CoCreate", 2, 2);
        ThemeType_CoCreate = r3;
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
        return ThemeType_CoCreate;
    L12:
        return ThemeType_Normal;
    L14:
        return ThemeType_None;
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
