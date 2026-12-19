package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NoticeReadFlag extends Enum<NoticeReadFlag> implements WireEnum {
    private static final /* synthetic */ NoticeReadFlag[] $VALUES = null;
    public static final ProtoAdapter<NoticeReadFlag> ADAPTER = null;
    public static final NoticeReadFlag NRF_NONE = null;
    public static final NoticeReadFlag NRF_READ = null;
    public static final NoticeReadFlag NRF_UNREAD = null;
    public static final NoticeReadFlag UNRECOGNIZED = null;
    private final int value;

    static {
        NoticeReadFlag r0 = new NoticeReadFlag("NRF_NONE", 0, 0);
        NRF_NONE = r0;
        NoticeReadFlag r1 = new NoticeReadFlag("NRF_UNREAD", 1, 1);
        NRF_UNREAD = r1;
        NoticeReadFlag r3 = new NoticeReadFlag("NRF_READ", 2, 2);
        NRF_READ = r3;
        NoticeReadFlag r5 = new NoticeReadFlag("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new NoticeReadFlag[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(NoticeReadFlag.class);
    }

    private NoticeReadFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NoticeReadFlag fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return NRF_READ;
    L12:
        return NRF_UNREAD;
    L14:
        return NRF_NONE;
    }

    public static NoticeReadFlag valueOf(String r1) {
        return (NoticeReadFlag) Enum.valueOf(NoticeReadFlag.class, r1);
    }

    public static NoticeReadFlag[] values() {
        return (NoticeReadFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
