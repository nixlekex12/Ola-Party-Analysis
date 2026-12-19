package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TopPullDownItemType extends Enum<TopPullDownItemType> implements WireEnum {
    private static final /* synthetic */ TopPullDownItemType[] $VALUES = null;
    public static final ProtoAdapter<TopPullDownItemType> ADAPTER = null;
    public static final TopPullDownItemType TOP_GAME = null;
    public static final TopPullDownItemType TOP_H5 = null;
    public static final TopPullDownItemType TOP_NONE = null;
    public static final TopPullDownItemType UNRECOGNIZED = null;
    private final int value;

    static {
        TopPullDownItemType r0 = new TopPullDownItemType("TOP_NONE", 0, 0);
        TOP_NONE = r0;
        TopPullDownItemType r1 = new TopPullDownItemType("TOP_H5", 1, 1);
        TOP_H5 = r1;
        TopPullDownItemType r3 = new TopPullDownItemType("TOP_GAME", 2, 2);
        TOP_GAME = r3;
        TopPullDownItemType r5 = new TopPullDownItemType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TopPullDownItemType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TopPullDownItemType.class);
    }

    private TopPullDownItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TopPullDownItemType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return TOP_GAME;
    L12:
        return TOP_H5;
    L14:
        return TOP_NONE;
    }

    public static TopPullDownItemType valueOf(String r1) {
        return (TopPullDownItemType) Enum.valueOf(TopPullDownItemType.class, r1);
    }

    public static TopPullDownItemType[] values() {
        return (TopPullDownItemType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
