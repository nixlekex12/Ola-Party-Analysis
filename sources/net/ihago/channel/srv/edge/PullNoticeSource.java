package net.ihago.channel.srv.edge;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PullNoticeSource extends Enum<PullNoticeSource> implements WireEnum {
    private static final /* synthetic */ PullNoticeSource[] $VALUES = null;
    public static final ProtoAdapter<PullNoticeSource> ADAPTER = null;
    public static final PullNoticeSource PULL_NOTICE_SOURCE_FLOAT_WINDOW = null;
    public static final PullNoticeSource PULL_NOTICE_SOURCE_INDEX = null;
    public static final PullNoticeSource UNRECOGNIZED = null;
    public static final PullNoticeSource UNSPECIFIED = null;
    private final int value;

    static {
        PullNoticeSource r0 = new PullNoticeSource("UNSPECIFIED", 0, 0);
        UNSPECIFIED = r0;
        PullNoticeSource r1 = new PullNoticeSource("PULL_NOTICE_SOURCE_INDEX", 1, 1);
        PULL_NOTICE_SOURCE_INDEX = r1;
        PullNoticeSource r3 = new PullNoticeSource("PULL_NOTICE_SOURCE_FLOAT_WINDOW", 2, 2);
        PULL_NOTICE_SOURCE_FLOAT_WINDOW = r3;
        PullNoticeSource r5 = new PullNoticeSource("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PullNoticeSource[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PullNoticeSource.class);
    }

    private PullNoticeSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PullNoticeSource fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PULL_NOTICE_SOURCE_FLOAT_WINDOW;
    L12:
        return PULL_NOTICE_SOURCE_INDEX;
    L14:
        return UNSPECIFIED;
    }

    public static PullNoticeSource valueOf(String r1) {
        return (PullNoticeSource) Enum.valueOf(PullNoticeSource.class, r1);
    }

    public static PullNoticeSource[] values() {
        return (PullNoticeSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
