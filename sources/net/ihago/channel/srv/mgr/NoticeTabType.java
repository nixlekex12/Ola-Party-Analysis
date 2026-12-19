package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NoticeTabType extends Enum<NoticeTabType> implements WireEnum {
    private static final /* synthetic */ NoticeTabType[] $VALUES = null;
    public static final ProtoAdapter<NoticeTabType> ADAPTER = null;
    public static final NoticeTabType NTT_MESSAGE = null;
    public static final NoticeTabType NTT_NONE = null;
    public static final NoticeTabType NTT_REQUEST = null;
    public static final NoticeTabType UNRECOGNIZED = null;
    private final int value;

    static {
        NoticeTabType r0 = new NoticeTabType("NTT_NONE", 0, 0);
        NTT_NONE = r0;
        NoticeTabType r1 = new NoticeTabType("NTT_REQUEST", 1, 1);
        NTT_REQUEST = r1;
        NoticeTabType r3 = new NoticeTabType("NTT_MESSAGE", 2, 2);
        NTT_MESSAGE = r3;
        NoticeTabType r5 = new NoticeTabType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new NoticeTabType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(NoticeTabType.class);
    }

    private NoticeTabType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NoticeTabType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return NTT_MESSAGE;
    L12:
        return NTT_REQUEST;
    L14:
        return NTT_NONE;
    }

    public static NoticeTabType valueOf(String r1) {
        return (NoticeTabType) Enum.valueOf(NoticeTabType.class, r1);
    }

    public static NoticeTabType[] values() {
        return (NoticeTabType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
