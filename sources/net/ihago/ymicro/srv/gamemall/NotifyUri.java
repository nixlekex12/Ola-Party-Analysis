package net.ihago.ymicro.srv.gamemall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyUri extends Enum<NotifyUri> implements WireEnum {
    private static final /* synthetic */ NotifyUri[] $VALUES = null;
    public static final ProtoAdapter<NotifyUri> ADAPTER = null;
    public static final NotifyUri ENU_NONE = null;
    public static final NotifyUri ENU_SEND_PROP = null;
    public static final NotifyUri UNRECOGNIZED = null;
    private final int value;

    static {
        NotifyUri r0 = new NotifyUri("ENU_NONE", 0, 0);
        ENU_NONE = r0;
        NotifyUri r1 = new NotifyUri("ENU_SEND_PROP", 1, 1);
        ENU_SEND_PROP = r1;
        NotifyUri r3 = new NotifyUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new NotifyUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyUri.class);
    }

    private NotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ENU_SEND_PROP;
    L10:
        return ENU_NONE;
    }

    public static NotifyUri valueOf(String r1) {
        return (NotifyUri) Enum.valueOf(NotifyUri.class, r1);
    }

    public static NotifyUri[] values() {
        return (NotifyUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
