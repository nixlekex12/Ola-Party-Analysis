package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PopupDaysTag extends Enum<PopupDaysTag> implements WireEnum {
    private static final /* synthetic */ PopupDaysTag[] $VALUES = null;
    public static final ProtoAdapter<PopupDaysTag> ADAPTER = null;
    public static final PopupDaysTag EPDT_30DAYS = null;
    public static final PopupDaysTag EPDT_3DAYS = null;
    public static final PopupDaysTag EPDT_7DAYS = null;
    public static final PopupDaysTag EPDT_NONE = null;
    public static final PopupDaysTag UNRECOGNIZED = null;
    private final int value;

    static {
        PopupDaysTag r0 = new PopupDaysTag("EPDT_NONE", 0, 0);
        EPDT_NONE = r0;
        PopupDaysTag r1 = new PopupDaysTag("EPDT_3DAYS", 1, 1);
        EPDT_3DAYS = r1;
        PopupDaysTag r3 = new PopupDaysTag("EPDT_7DAYS", 2, 2);
        EPDT_7DAYS = r3;
        PopupDaysTag r5 = new PopupDaysTag("EPDT_30DAYS", 3, 3);
        EPDT_30DAYS = r5;
        PopupDaysTag r7 = new PopupDaysTag("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new PopupDaysTag[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(PopupDaysTag.class);
    }

    private PopupDaysTag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PopupDaysTag fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EPDT_30DAYS;
    L14:
        return EPDT_7DAYS;
    L16:
        return EPDT_3DAYS;
    L18:
        return EPDT_NONE;
    }

    public static PopupDaysTag valueOf(String r1) {
        return (PopupDaysTag) Enum.valueOf(PopupDaysTag.class, r1);
    }

    public static PopupDaysTag[] values() {
        return (PopupDaysTag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
