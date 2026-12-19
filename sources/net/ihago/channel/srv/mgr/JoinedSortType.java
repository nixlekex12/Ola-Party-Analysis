package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum JoinedSortType extends Enum<JoinedSortType> implements WireEnum {
    private static final /* synthetic */ JoinedSortType[] $VALUES = null;
    public static final ProtoAdapter<JoinedSortType> ADAPTER = null;
    public static final JoinedSortType JOINED_SORT_TYPE_ACTIVE = null;
    public static final JoinedSortType JOINED_SORT_TYPE_NONE = null;
    public static final JoinedSortType JOINED_SORT_TYPE_NOSORT = null;
    public static final JoinedSortType UNRECOGNIZED = null;
    private final int value;

    static {
        JoinedSortType r0 = new JoinedSortType("JOINED_SORT_TYPE_NONE", 0, 0);
        JOINED_SORT_TYPE_NONE = r0;
        JoinedSortType r1 = new JoinedSortType("JOINED_SORT_TYPE_NOSORT", 1, 1);
        JOINED_SORT_TYPE_NOSORT = r1;
        JoinedSortType r3 = new JoinedSortType("JOINED_SORT_TYPE_ACTIVE", 2, 2);
        JOINED_SORT_TYPE_ACTIVE = r3;
        JoinedSortType r5 = new JoinedSortType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new JoinedSortType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(JoinedSortType.class);
    }

    private JoinedSortType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static JoinedSortType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return JOINED_SORT_TYPE_ACTIVE;
    L12:
        return JOINED_SORT_TYPE_NOSORT;
    L14:
        return JOINED_SORT_TYPE_NONE;
    }

    public static JoinedSortType valueOf(String r1) {
        return (JoinedSortType) Enum.valueOf(JoinedSortType.class, r1);
    }

    public static JoinedSortType[] values() {
        return (JoinedSortType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
