package net.ihago.space.ktv.popularity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyURI extends Enum<NotifyURI> implements WireEnum {
    private static final /* synthetic */ NotifyURI[] $VALUES = null;
    public static final ProtoAdapter<NotifyURI> ADAPTER = null;
    public static final NotifyURI NOTIFY_END_SING = null;
    public static final NotifyURI NOTIFY_NONE = null;
    public static final NotifyURI NOTIFY_POP_CHANGE = null;
    public static final NotifyURI NOTIFY_ROOM_RANK_HEAD_CHANGE = null;
    public static final NotifyURI NOTIFY_START_SING = null;
    public static final NotifyURI UNRECOGNIZED = null;
    private final int value;

    static {
        NotifyURI r0 = new NotifyURI("NOTIFY_NONE", 0, 0);
        NOTIFY_NONE = r0;
        NotifyURI r1 = new NotifyURI("NOTIFY_START_SING", 1, 1);
        NOTIFY_START_SING = r1;
        NotifyURI r3 = new NotifyURI("NOTIFY_END_SING", 2, 2);
        NOTIFY_END_SING = r3;
        NotifyURI r5 = new NotifyURI("NOTIFY_POP_CHANGE", 3, 3);
        NOTIFY_POP_CHANGE = r5;
        NotifyURI r7 = new NotifyURI("NOTIFY_ROOM_RANK_HEAD_CHANGE", 4, 11);
        NOTIFY_ROOM_RANK_HEAD_CHANGE = r7;
        NotifyURI r9 = new NotifyURI("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new NotifyURI[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyURI.class);
    }

    private NotifyURI(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyURI fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 11) goto L14;
        return UNRECOGNIZED;
    L14:
        return NOTIFY_ROOM_RANK_HEAD_CHANGE;
    L16:
        return NOTIFY_POP_CHANGE;
    L18:
        return NOTIFY_END_SING;
    L20:
        return NOTIFY_START_SING;
    L22:
        return NOTIFY_NONE;
    }

    public static NotifyURI valueOf(String r1) {
        return (NotifyURI) Enum.valueOf(NotifyURI.class, r1);
    }

    public static NotifyURI[] values() {
        return (NotifyURI[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
