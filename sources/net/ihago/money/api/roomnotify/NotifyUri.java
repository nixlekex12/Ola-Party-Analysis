package net.ihago.money.api.roomnotify;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyUri extends Enum<NotifyUri> implements WireEnum {
    private static final /* synthetic */ NotifyUri[] $VALUES = null;
    public static final ProtoAdapter<NotifyUri> ADAPTER = null;
    public static final NotifyUri UNRECOGNIZED = null;
    public static final NotifyUri kUriFloatingMsg = null;
    public static final NotifyUri kUriNone = null;
    public static final NotifyUri kUriPopMsg = null;
    public static final NotifyUri kUriRoomMsg = null;
    private final int value;

    static {
        NotifyUri r0 = new NotifyUri("kUriNone", 0, 0);
        kUriNone = r0;
        NotifyUri r1 = new NotifyUri("kUriPopMsg", 1, 1);
        kUriPopMsg = r1;
        NotifyUri r3 = new NotifyUri("kUriFloatingMsg", 2, 2);
        kUriFloatingMsg = r3;
        NotifyUri r5 = new NotifyUri("kUriRoomMsg", 3, 3);
        kUriRoomMsg = r5;
        NotifyUri r7 = new NotifyUri("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new NotifyUri[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyUri.class);
    }

    private NotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyUri fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kUriRoomMsg;
    L14:
        return kUriFloatingMsg;
    L16:
        return kUriPopMsg;
    L18:
        return kUriNone;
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
