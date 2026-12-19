package net.ihago.interact.api.room;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyUri extends Enum<NotifyUri> implements WireEnum {
    private static final /* synthetic */ NotifyUri[] $VALUES = null;
    public static final ProtoAdapter<NotifyUri> ADAPTER = null;
    public static final NotifyUri NotifyUriFootballGameChange = null;
    public static final NotifyUri NotifyUriNone = null;
    public static final NotifyUri UNRECOGNIZED = null;
    private final int value;

    static {
        NotifyUri r0 = new NotifyUri("NotifyUriNone", 0, 0);
        NotifyUriNone = r0;
        NotifyUri r1 = new NotifyUri("NotifyUriFootballGameChange", 1, 4);
        NotifyUriFootballGameChange = r1;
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
        if (r1 == 4) goto L8;
        return UNRECOGNIZED;
    L8:
        return NotifyUriFootballGameChange;
    L10:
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
