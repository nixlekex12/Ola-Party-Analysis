package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EPageTabType extends Enum<EPageTabType> implements WireEnum {
    private static final /* synthetic */ EPageTabType[] $VALUES = null;
    public static final ProtoAdapter<EPageTabType> ADAPTER = null;
    public static final EPageTabType E_PAGE_TAB_FOLLOW = null;
    public static final EPageTabType E_PAGE_TAB_NONE = null;
    public static final EPageTabType E_PAGE_TAB_PEOPLE = null;
    public static final EPageTabType E_PAGE_TAB_SQUARE = null;
    public static final EPageTabType UNRECOGNIZED = null;
    private final int value;

    static {
        EPageTabType r0 = new EPageTabType("E_PAGE_TAB_NONE", 0, 0);
        E_PAGE_TAB_NONE = r0;
        EPageTabType r1 = new EPageTabType("E_PAGE_TAB_FOLLOW", 1, 1);
        E_PAGE_TAB_FOLLOW = r1;
        EPageTabType r3 = new EPageTabType("E_PAGE_TAB_SQUARE", 2, 2);
        E_PAGE_TAB_SQUARE = r3;
        EPageTabType r5 = new EPageTabType("E_PAGE_TAB_PEOPLE", 3, 3);
        E_PAGE_TAB_PEOPLE = r5;
        EPageTabType r7 = new EPageTabType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EPageTabType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPageTabType.class);
    }

    private EPageTabType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPageTabType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return E_PAGE_TAB_PEOPLE;
    L14:
        return E_PAGE_TAB_SQUARE;
    L16:
        return E_PAGE_TAB_FOLLOW;
    L18:
        return E_PAGE_TAB_NONE;
    }

    public static EPageTabType valueOf(String r1) {
        return (EPageTabType) Enum.valueOf(EPageTabType.class, r1);
    }

    public static EPageTabType[] values() {
        return (EPageTabType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
