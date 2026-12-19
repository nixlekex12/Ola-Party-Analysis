package net.ihago.money.api.usercard;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ETagStyle extends Enum<ETagStyle> implements WireEnum {
    private static final /* synthetic */ ETagStyle[] $VALUES = null;
    public static final ProtoAdapter<ETagStyle> ADAPTER = null;
    public static final ETagStyle TAG_TYPE_FULL_ICON = null;
    public static final ETagStyle TAG_TYPE_ICON_LANG_NAME = null;
    public static final ETagStyle TAG_TYPE_ICON_LEVEL = null;
    public static final ETagStyle TAG_TYPE_ICON_NAME = null;
    public static final ETagStyle TAG_TYPE_LEVEL_NAME = null;
    public static final ETagStyle UNRECOGNIZED = null;
    private final int value;

    static {
        ETagStyle r0 = new ETagStyle("TAG_TYPE_FULL_ICON", 0, 0);
        TAG_TYPE_FULL_ICON = r0;
        ETagStyle r1 = new ETagStyle("TAG_TYPE_ICON_NAME", 1, 1);
        TAG_TYPE_ICON_NAME = r1;
        ETagStyle r3 = new ETagStyle("TAG_TYPE_ICON_LEVEL", 2, 2);
        TAG_TYPE_ICON_LEVEL = r3;
        ETagStyle r5 = new ETagStyle("TAG_TYPE_LEVEL_NAME", 3, 3);
        TAG_TYPE_LEVEL_NAME = r5;
        ETagStyle r7 = new ETagStyle("TAG_TYPE_ICON_LANG_NAME", 4, 4);
        TAG_TYPE_ICON_LANG_NAME = r7;
        ETagStyle r9 = new ETagStyle("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ETagStyle[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETagStyle.class);
    }

    private ETagStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETagStyle fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return TAG_TYPE_ICON_LANG_NAME;
    L16:
        return TAG_TYPE_LEVEL_NAME;
    L18:
        return TAG_TYPE_ICON_LEVEL;
    L20:
        return TAG_TYPE_ICON_NAME;
    L22:
        return TAG_TYPE_FULL_ICON;
    }

    public static ETagStyle valueOf(String r1) {
        return (ETagStyle) Enum.valueOf(ETagStyle.class, r1);
    }

    public static ETagStyle[] values() {
        return (ETagStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
