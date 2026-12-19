package net.ihago.money.api.paylevel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TabType extends Enum<TabType> implements WireEnum {
    private static final /* synthetic */ TabType[] $VALUES = null;
    public static final ProtoAdapter<TabType> ADAPTER = null;
    public static final TabType TabTypeDefault = null;
    public static final TabType TabTypeOther = null;
    public static final TabType TabTypePack = null;
    public static final TabType TabTypeRecharge = null;
    public static final TabType UNRECOGNIZED = null;
    private final int value;

    static {
        TabType r0 = new TabType("TabTypeDefault", 0, 0);
        TabTypeDefault = r0;
        TabType r1 = new TabType("TabTypeRecharge", 1, 1);
        TabTypeRecharge = r1;
        TabType r3 = new TabType("TabTypePack", 2, 2);
        TabTypePack = r3;
        TabType r5 = new TabType("TabTypeOther", 3, 20);
        TabTypeOther = r5;
        TabType r7 = new TabType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new TabType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(TabType.class);
    }

    private TabType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TabType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 20) goto L12;
        return UNRECOGNIZED;
    L12:
        return TabTypeOther;
    L14:
        return TabTypePack;
    L16:
        return TabTypeRecharge;
    L18:
        return TabTypeDefault;
    }

    public static TabType valueOf(String r1) {
        return (TabType) Enum.valueOf(TabType.class, r1);
    }

    public static TabType[] values() {
        return (TabType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
