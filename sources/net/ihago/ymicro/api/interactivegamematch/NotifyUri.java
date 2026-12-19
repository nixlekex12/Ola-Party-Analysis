package net.ihago.ymicro.api.interactivegamematch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyUri extends Enum<NotifyUri> implements WireEnum {
    private static final /* synthetic */ NotifyUri[] $VALUES = null;
    public static final ProtoAdapter<NotifyUri> ADAPTER = null;
    public static final NotifyUri ENU_ACCEPT = null;
    public static final NotifyUri ENU_CANCEL_INVITE = null;
    public static final NotifyUri ENU_INVITE = null;
    public static final NotifyUri ENU_NONE = null;
    public static final NotifyUri ENU_RANDOM_MATCH_OK = null;
    public static final NotifyUri ENU_REJECT = null;
    public static final NotifyUri UNRECOGNIZED = null;
    private final int value;

    static {
        NotifyUri r0 = new NotifyUri("ENU_NONE", 0, 0);
        ENU_NONE = r0;
        NotifyUri r1 = new NotifyUri("ENU_INVITE", 1, 1);
        ENU_INVITE = r1;
        NotifyUri r3 = new NotifyUri("ENU_CANCEL_INVITE", 2, 2);
        ENU_CANCEL_INVITE = r3;
        NotifyUri r5 = new NotifyUri("ENU_ACCEPT", 3, 3);
        ENU_ACCEPT = r5;
        NotifyUri r7 = new NotifyUri("ENU_REJECT", 4, 4);
        ENU_REJECT = r7;
        NotifyUri r9 = new NotifyUri("ENU_RANDOM_MATCH_OK", 5, 5);
        ENU_RANDOM_MATCH_OK = r9;
        NotifyUri r11 = new NotifyUri("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new NotifyUri[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyUri.class);
    }

    private NotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyUri fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return ENU_RANDOM_MATCH_OK;
    L18:
        return ENU_REJECT;
    L20:
        return ENU_ACCEPT;
    L22:
        return ENU_CANCEL_INVITE;
    L24:
        return ENU_INVITE;
    L26:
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
