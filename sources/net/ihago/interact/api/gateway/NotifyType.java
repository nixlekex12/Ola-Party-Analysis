package net.ihago.interact.api.gateway;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyType extends Enum<NotifyType> implements WireEnum {
    private static final /* synthetic */ NotifyType[] $VALUES = null;
    public static final ProtoAdapter<NotifyType> ADAPTER = null;
    public static final NotifyType All = null;
    public static final NotifyType BatchUser = null;
    public static final NotifyType Channel = null;
    public static final NotifyType ChannelSitting = null;
    public static final NotifyType None = null;
    public static final NotifyType UNRECOGNIZED = null;
    public static final NotifyType User = null;
    private final int value;

    static {
        NotifyType r0 = new NotifyType("None", 0, 0);
        None = r0;
        NotifyType r1 = new NotifyType("User", 1, 1);
        User = r1;
        NotifyType r3 = new NotifyType("BatchUser", 2, 2);
        BatchUser = r3;
        NotifyType r5 = new NotifyType("Channel", 3, 3);
        Channel = r5;
        NotifyType r7 = new NotifyType("ChannelSitting", 4, 4);
        ChannelSitting = r7;
        NotifyType r9 = new NotifyType("All", 5, 5);
        All = r9;
        NotifyType r11 = new NotifyType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new NotifyType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyType.class);
    }

    private NotifyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return All;
    L18:
        return ChannelSitting;
    L20:
        return Channel;
    L22:
        return BatchUser;
    L24:
        return User;
    L26:
        return None;
    }

    public static NotifyType valueOf(String r1) {
        return (NotifyType) Enum.valueOf(NotifyType.class, r1);
    }

    public static NotifyType[] values() {
        return (NotifyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
