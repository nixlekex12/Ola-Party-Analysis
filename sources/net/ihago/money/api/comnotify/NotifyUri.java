package net.ihago.money.api.comnotify;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyUri extends Enum<NotifyUri> implements WireEnum {
    private static final /* synthetic */ NotifyUri[] $VALUES = null;
    public static final ProtoAdapter<NotifyUri> ADAPTER = null;
    public static final NotifyUri UNRECOGNIZED = null;
    public static final NotifyUri kUriNone = null;
    public static final NotifyUri kUriOutSideMsg = null;
    public static final NotifyUri kUriPopNotify = null;
    public static final NotifyUri kUriToastMsg = null;
    private final int value;

    static {
        NotifyUri r0 = new NotifyUri("kUriNone", 0, 0);
        kUriNone = r0;
        NotifyUri r1 = new NotifyUri("kUriPopNotify", 1, 10);
        kUriPopNotify = r1;
        NotifyUri r3 = new NotifyUri("kUriOutSideMsg", 2, 11);
        kUriOutSideMsg = r3;
        NotifyUri r5 = new NotifyUri("kUriToastMsg", 3, 12);
        kUriToastMsg = r5;
        NotifyUri r7 = new NotifyUri("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new NotifyUri[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyUri.class);
    }

    private NotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyUri fromValue(int r0) {
        if (r0 == 0) goto L13;
        switch(r0) {
            case 10: goto L11;
            case 11: goto L9;
            case 12: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kUriToastMsg;
    L9:
        return kUriOutSideMsg;
    L11:
        return kUriPopNotify;
    L13:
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
