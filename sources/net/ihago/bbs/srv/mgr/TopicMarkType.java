package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum TopicMarkType extends Enum<TopicMarkType> implements WireEnum {
    private static final /* synthetic */ TopicMarkType[] $VALUES = null;
    public static final ProtoAdapter<TopicMarkType> ADAPTER = null;
    public static final TopicMarkType TOPIC_MARK_TYPE_DISTINCT = null;
    public static final TopicMarkType TOPIC_MARK_TYPE_FOLLOW = null;
    public static final TopicMarkType TOPIC_MARK_TYPE_HOT = null;
    public static final TopicMarkType TOPIC_MARK_TYPE_NEW = null;
    public static final TopicMarkType TOPIC_MARK_TYPE_NONE = null;
    public static final TopicMarkType TOPIC_MARK_TYPE_OFFICIAL = null;
    public static final TopicMarkType UNRECOGNIZED = null;
    private final int value;

    static {
        TopicMarkType r0 = new TopicMarkType("TOPIC_MARK_TYPE_NONE", 0, 0);
        TOPIC_MARK_TYPE_NONE = r0;
        TopicMarkType r1 = new TopicMarkType("TOPIC_MARK_TYPE_HOT", 1, 1);
        TOPIC_MARK_TYPE_HOT = r1;
        TopicMarkType r3 = new TopicMarkType("TOPIC_MARK_TYPE_NEW", 2, 2);
        TOPIC_MARK_TYPE_NEW = r3;
        TopicMarkType r5 = new TopicMarkType("TOPIC_MARK_TYPE_OFFICIAL", 3, 3);
        TOPIC_MARK_TYPE_OFFICIAL = r5;
        TopicMarkType r7 = new TopicMarkType("TOPIC_MARK_TYPE_DISTINCT", 4, 5);
        TOPIC_MARK_TYPE_DISTINCT = r7;
        TopicMarkType r9 = new TopicMarkType("TOPIC_MARK_TYPE_FOLLOW", 5, 6);
        TOPIC_MARK_TYPE_FOLLOW = r9;
        TopicMarkType r12 = new TopicMarkType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r12;
        $VALUES = new TopicMarkType[]{r0, r1, r3, r5, r7, r9, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(TopicMarkType.class);
    }

    private TopicMarkType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TopicMarkType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 5) goto L18;
        if (r1 == 6) goto L16;
        return UNRECOGNIZED;
    L16:
        return TOPIC_MARK_TYPE_FOLLOW;
    L18:
        return TOPIC_MARK_TYPE_DISTINCT;
    L20:
        return TOPIC_MARK_TYPE_OFFICIAL;
    L22:
        return TOPIC_MARK_TYPE_NEW;
    L24:
        return TOPIC_MARK_TYPE_HOT;
    L26:
        return TOPIC_MARK_TYPE_NONE;
    }

    public static TopicMarkType valueOf(String r1) {
        return (TopicMarkType) Enum.valueOf(TopicMarkType.class, r1);
    }

    public static TopicMarkType[] values() {
        return (TopicMarkType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
