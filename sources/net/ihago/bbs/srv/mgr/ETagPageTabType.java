package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ETagPageTabType extends Enum<ETagPageTabType> implements WireEnum {
    private static final /* synthetic */ ETagPageTabType[] $VALUES = null;
    public static final ProtoAdapter<ETagPageTabType> ADAPTER = null;
    public static final ETagPageTabType E_TAG_PAGE_TAB_ALL = null;
    public static final ETagPageTabType E_TAG_PAGE_TAB_GROUP = null;
    public static final ETagPageTabType E_TAG_PAGE_TAB_NEW = null;
    public static final ETagPageTabType E_TAG_PAGE_TAB_NONE = null;
    public static final ETagPageTabType E_TAG_PAGE_TAB_RECC = null;
    public static final ETagPageTabType E_TAG_PAGE_TAB_VIDEO = null;
    public static final ETagPageTabType UNRECOGNIZED = null;
    private final int value;

    static {
        ETagPageTabType r0 = new ETagPageTabType("E_TAG_PAGE_TAB_NONE", 0, 0);
        E_TAG_PAGE_TAB_NONE = r0;
        ETagPageTabType r1 = new ETagPageTabType("E_TAG_PAGE_TAB_ALL", 1, 1);
        E_TAG_PAGE_TAB_ALL = r1;
        ETagPageTabType r3 = new ETagPageTabType("E_TAG_PAGE_TAB_RECC", 2, 2);
        E_TAG_PAGE_TAB_RECC = r3;
        ETagPageTabType r5 = new ETagPageTabType("E_TAG_PAGE_TAB_GROUP", 3, 3);
        E_TAG_PAGE_TAB_GROUP = r5;
        ETagPageTabType r7 = new ETagPageTabType("E_TAG_PAGE_TAB_VIDEO", 4, 4);
        E_TAG_PAGE_TAB_VIDEO = r7;
        ETagPageTabType r9 = new ETagPageTabType("E_TAG_PAGE_TAB_NEW", 5, 5);
        E_TAG_PAGE_TAB_NEW = r9;
        ETagPageTabType r11 = new ETagPageTabType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ETagPageTabType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETagPageTabType.class);
    }

    private ETagPageTabType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETagPageTabType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return E_TAG_PAGE_TAB_NEW;
    L18:
        return E_TAG_PAGE_TAB_VIDEO;
    L20:
        return E_TAG_PAGE_TAB_GROUP;
    L22:
        return E_TAG_PAGE_TAB_RECC;
    L24:
        return E_TAG_PAGE_TAB_ALL;
    L26:
        return E_TAG_PAGE_TAB_NONE;
    }

    public static ETagPageTabType valueOf(String r1) {
        return (ETagPageTabType) Enum.valueOf(ETagPageTabType.class, r1);
    }

    public static ETagPageTabType[] values() {
        return (ETagPageTabType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
