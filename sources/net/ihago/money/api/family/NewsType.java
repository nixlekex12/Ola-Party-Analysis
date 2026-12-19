package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NewsType extends Enum<NewsType> implements WireEnum {
    private static final /* synthetic */ NewsType[] $VALUES = null;
    public static final ProtoAdapter<NewsType> ADAPTER = null;
    public static final NewsType NEWS_TYPE_IDENTITY = null;
    public static final NewsType NEWS_TYPE_JOIN = null;
    public static final NewsType NEWS_TYPE_RECEIVE_GIFT = null;
    public static final NewsType NEWS_TYPE_SEND_GIFT = null;
    public static final NewsType NEWS_TYPE_UPGRADE = null;
    public static final NewsType UNRECOGNIZED = null;
    private final int value;

    static {
        NewsType r0 = new NewsType("NEWS_TYPE_SEND_GIFT", 0, 0);
        NEWS_TYPE_SEND_GIFT = r0;
        NewsType r1 = new NewsType("NEWS_TYPE_RECEIVE_GIFT", 1, 1);
        NEWS_TYPE_RECEIVE_GIFT = r1;
        NewsType r3 = new NewsType("NEWS_TYPE_JOIN", 2, 2);
        NEWS_TYPE_JOIN = r3;
        NewsType r5 = new NewsType("NEWS_TYPE_UPGRADE", 3, 3);
        NEWS_TYPE_UPGRADE = r5;
        NewsType r7 = new NewsType("NEWS_TYPE_IDENTITY", 4, 4);
        NEWS_TYPE_IDENTITY = r7;
        NewsType r9 = new NewsType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new NewsType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(NewsType.class);
    }

    private NewsType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NewsType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return NEWS_TYPE_IDENTITY;
    L16:
        return NEWS_TYPE_UPGRADE;
    L18:
        return NEWS_TYPE_JOIN;
    L20:
        return NEWS_TYPE_RECEIVE_GIFT;
    L22:
        return NEWS_TYPE_SEND_GIFT;
    }

    public static NewsType valueOf(String r1) {
        return (NewsType) Enum.valueOf(NewsType.class, r1);
    }

    public static NewsType[] values() {
        return (NewsType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
