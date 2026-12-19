package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum TabType extends Enum<TabType> implements WireEnum {
    private static final /* synthetic */ TabType[] $VALUES = null;
    public static final ProtoAdapter<TabType> ADAPTER = null;
    public static final TabType TAB_TYPE_FOLLOW = null;
    public static final TabType TAB_TYPE_HOT = null;
    public static final TabType TAB_TYPE_LABEL_TYPE = null;
    public static final TabType TAB_TYPE_MY_CREATE = null;
    public static final TabType TAB_TYPE_NEW = null;
    public static final TabType TAB_TYPE_NONE = null;
    public static final TabType TAB_TYPE_RECENTLY_USED = null;
    public static final TabType UNRECOGNIZED = null;
    private final int value;

    static {
        TabType r0 = new TabType("TAB_TYPE_NONE", 0, 0);
        TAB_TYPE_NONE = r0;
        TabType r1 = new TabType("TAB_TYPE_HOT", 1, 1);
        TAB_TYPE_HOT = r1;
        TabType r3 = new TabType("TAB_TYPE_NEW", 2, 2);
        TAB_TYPE_NEW = r3;
        TabType r5 = new TabType("TAB_TYPE_FOLLOW", 3, 3);
        TAB_TYPE_FOLLOW = r5;
        TabType r7 = new TabType("TAB_TYPE_MY_CREATE", 4, 4);
        TAB_TYPE_MY_CREATE = r7;
        TabType r9 = new TabType("TAB_TYPE_RECENTLY_USED", 5, 5);
        TAB_TYPE_RECENTLY_USED = r9;
        TabType r11 = new TabType("TAB_TYPE_LABEL_TYPE", 6, 6);
        TAB_TYPE_LABEL_TYPE = r11;
        TabType r13 = new TabType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new TabType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(TabType.class);
    }

    private TabType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TabType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return TAB_TYPE_LABEL_TYPE;
    L8:
        return TAB_TYPE_RECENTLY_USED;
    L10:
        return TAB_TYPE_MY_CREATE;
    L12:
        return TAB_TYPE_FOLLOW;
    L14:
        return TAB_TYPE_NEW;
    L16:
        return TAB_TYPE_HOT;
    L18:
        return TAB_TYPE_NONE;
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
