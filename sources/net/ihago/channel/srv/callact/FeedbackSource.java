package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FeedbackSource extends Enum<FeedbackSource> implements WireEnum {
    private static final /* synthetic */ FeedbackSource[] $VALUES = null;
    public static final ProtoAdapter<FeedbackSource> ADAPTER = null;
    public static final FeedbackSource FS_IM = null;
    public static final FeedbackSource FS_NONE = null;
    public static final FeedbackSource FS_ROOM = null;
    public static final FeedbackSource UNRECOGNIZED = null;
    private final int value;

    static {
        FeedbackSource r0 = new FeedbackSource("FS_NONE", 0, 0);
        FS_NONE = r0;
        FeedbackSource r1 = new FeedbackSource("FS_IM", 1, 1);
        FS_IM = r1;
        FeedbackSource r3 = new FeedbackSource("FS_ROOM", 2, 2);
        FS_ROOM = r3;
        FeedbackSource r5 = new FeedbackSource("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new FeedbackSource[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(FeedbackSource.class);
    }

    private FeedbackSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FeedbackSource fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return FS_ROOM;
    L12:
        return FS_IM;
    L14:
        return FS_NONE;
    }

    public static FeedbackSource valueOf(String r1) {
        return (FeedbackSource) Enum.valueOf(FeedbackSource.class, r1);
    }

    public static FeedbackSource[] values() {
        return (FeedbackSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
