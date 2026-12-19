package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TopTabType extends Enum<TopTabType> implements WireEnum {
    private static final /* synthetic */ TopTabType[] $VALUES = null;
    public static final ProtoAdapter<TopTabType> ADAPTER = null;
    public static final TopTabType TOP_TAB_TYPE_MultiVideo = null;
    public static final TopTabType TOP_TAB_TYPE_PARTY = null;
    public static final TopTabType TOP_TAB_TYPE_PEOPLE = null;
    public static final TopTabType TOP_TAB_TYPE_SHOW = null;
    public static final TopTabType TOP_TAB_TYPE_V5 = null;
    public static final TopTabType UNRECOGNIZED = null;
    private final int value;

    static {
        TopTabType r0 = new TopTabType("TOP_TAB_TYPE_PARTY", 0, 0);
        TOP_TAB_TYPE_PARTY = r0;
        TopTabType r1 = new TopTabType("TOP_TAB_TYPE_SHOW", 1, 1);
        TOP_TAB_TYPE_SHOW = r1;
        TopTabType r3 = new TopTabType("TOP_TAB_TYPE_MultiVideo", 2, 2);
        TOP_TAB_TYPE_MultiVideo = r3;
        TopTabType r5 = new TopTabType("TOP_TAB_TYPE_PEOPLE", 3, 3);
        TOP_TAB_TYPE_PEOPLE = r5;
        TopTabType r7 = new TopTabType("TOP_TAB_TYPE_V5", 4, 4);
        TOP_TAB_TYPE_V5 = r7;
        TopTabType r9 = new TopTabType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new TopTabType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(TopTabType.class);
    }

    private TopTabType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TopTabType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return TOP_TAB_TYPE_V5;
    L16:
        return TOP_TAB_TYPE_PEOPLE;
    L18:
        return TOP_TAB_TYPE_MultiVideo;
    L20:
        return TOP_TAB_TYPE_SHOW;
    L22:
        return TOP_TAB_TYPE_PARTY;
    }

    public static TopTabType valueOf(String r1) {
        return (TopTabType) Enum.valueOf(TopTabType.class, r1);
    }

    public static TopTabType[] values() {
        return (TopTabType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
