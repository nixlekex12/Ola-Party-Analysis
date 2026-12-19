package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EPageSubTabType extends Enum<EPageSubTabType> implements WireEnum {
    private static final /* synthetic */ EPageSubTabType[] $VALUES = null;
    public static final ProtoAdapter<EPageSubTabType> ADAPTER = null;
    public static final EPageSubTabType E_PAGE_SUB_TAB_NONE = null;
    public static final EPageSubTabType E_PAGE_SUB_TAB_PEOPLE_LIVE = null;
    public static final EPageSubTabType E_PAGE_SUB_TAB_PEOPLE_ONLINE = null;
    public static final EPageSubTabType E_PAGE_SUB_TAB_PEOPLE_PARTY = null;
    public static final EPageSubTabType E_PAGE_SUB_TAB_PEOPLE_REC = null;
    public static final EPageSubTabType UNRECOGNIZED = null;
    private final int value;

    static {
        EPageSubTabType r0 = new EPageSubTabType("E_PAGE_SUB_TAB_NONE", 0, 0);
        E_PAGE_SUB_TAB_NONE = r0;
        EPageSubTabType r1 = new EPageSubTabType("E_PAGE_SUB_TAB_PEOPLE_REC", 1, 1);
        E_PAGE_SUB_TAB_PEOPLE_REC = r1;
        EPageSubTabType r3 = new EPageSubTabType("E_PAGE_SUB_TAB_PEOPLE_ONLINE", 2, 2);
        E_PAGE_SUB_TAB_PEOPLE_ONLINE = r3;
        EPageSubTabType r5 = new EPageSubTabType("E_PAGE_SUB_TAB_PEOPLE_PARTY", 3, 3);
        E_PAGE_SUB_TAB_PEOPLE_PARTY = r5;
        EPageSubTabType r7 = new EPageSubTabType("E_PAGE_SUB_TAB_PEOPLE_LIVE", 4, 4);
        E_PAGE_SUB_TAB_PEOPLE_LIVE = r7;
        EPageSubTabType r9 = new EPageSubTabType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new EPageSubTabType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPageSubTabType.class);
    }

    private EPageSubTabType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPageSubTabType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return E_PAGE_SUB_TAB_PEOPLE_LIVE;
    L16:
        return E_PAGE_SUB_TAB_PEOPLE_PARTY;
    L18:
        return E_PAGE_SUB_TAB_PEOPLE_ONLINE;
    L20:
        return E_PAGE_SUB_TAB_PEOPLE_REC;
    L22:
        return E_PAGE_SUB_TAB_NONE;
    }

    public static EPageSubTabType valueOf(String r1) {
        return (EPageSubTabType) Enum.valueOf(EPageSubTabType.class, r1);
    }

    public static EPageSubTabType[] values() {
        return (EPageSubTabType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
