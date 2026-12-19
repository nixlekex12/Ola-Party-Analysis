package net.matrix.advert.api.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyUri extends Enum<NotifyUri> implements WireEnum {
    private static final /* synthetic */ NotifyUri[] $VALUES = null;
    public static final ProtoAdapter<NotifyUri> ADAPTER = null;
    public static final NotifyUri NotifyUriNoShowAd = null;
    public static final NotifyUri NotifyUriNone = null;
    public static final NotifyUri NotifyUriRefreshAdConf = null;
    public static final NotifyUri UNRECOGNIZED = null;
    private final int value;

    static {
        NotifyUri r0 = new NotifyUri("NotifyUriNone", 0, 0);
        NotifyUriNone = r0;
        NotifyUri r1 = new NotifyUri("NotifyUriRefreshAdConf", 1, 1);
        NotifyUriRefreshAdConf = r1;
        NotifyUri r3 = new NotifyUri("NotifyUriNoShowAd", 2, 2);
        NotifyUriNoShowAd = r3;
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
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return NotifyUriNoShowAd;
    L12:
        return NotifyUriRefreshAdConf;
    L14:
        return NotifyUriNone;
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
