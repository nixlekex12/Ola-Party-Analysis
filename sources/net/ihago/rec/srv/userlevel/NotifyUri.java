package net.ihago.rec.srv.userlevel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyUri extends Enum<NotifyUri> implements WireEnum {
    private static final /* synthetic */ NotifyUri[] $VALUES = null;
    public static final ProtoAdapter<NotifyUri> ADAPTER = null;
    public static final NotifyUri UNRECOGNIZED = null;
    public static final NotifyUri URI_ADDSCORE_NEW_NOTIFY = null;
    public static final NotifyUri URI_NONE = null;
    public static final NotifyUri URI_UPLEVEL_NOTIFY = null;
    private final int value;

    static {
        NotifyUri r0 = new NotifyUri("URI_NONE", 0, 0);
        URI_NONE = r0;
        NotifyUri r1 = new NotifyUri("URI_UPLEVEL_NOTIFY", 1, 10);
        URI_UPLEVEL_NOTIFY = r1;
        NotifyUri r3 = new NotifyUri("URI_ADDSCORE_NEW_NOTIFY", 2, 20);
        URI_ADDSCORE_NEW_NOTIFY = r3;
        NotifyUri r5 = new NotifyUri("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new NotifyUri[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyUri.class);
    }

    private NotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyUri fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 10) goto L12;
        if (r1 == 20) goto L10;
        return UNRECOGNIZED;
    L10:
        return URI_ADDSCORE_NEW_NOTIFY;
    L12:
        return URI_UPLEVEL_NOTIFY;
    L14:
        return URI_NONE;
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
