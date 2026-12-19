package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PopupListType extends Enum<PopupListType> implements WireEnum {
    private static final /* synthetic */ PopupListType[] $VALUES = null;
    public static final ProtoAdapter<PopupListType> ADAPTER = null;
    public static final PopupListType EPLT_NONE = null;
    public static final PopupListType EPLT_PRELIST = null;
    public static final PopupListType EPLT_SHOWLIST = null;
    public static final PopupListType UNRECOGNIZED = null;
    private final int value;

    static {
        PopupListType r0 = new PopupListType("EPLT_NONE", 0, 0);
        EPLT_NONE = r0;
        PopupListType r1 = new PopupListType("EPLT_PRELIST", 1, 1);
        EPLT_PRELIST = r1;
        PopupListType r3 = new PopupListType("EPLT_SHOWLIST", 2, 2);
        EPLT_SHOWLIST = r3;
        PopupListType r5 = new PopupListType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PopupListType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PopupListType.class);
    }

    private PopupListType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PopupListType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EPLT_SHOWLIST;
    L12:
        return EPLT_PRELIST;
    L14:
        return EPLT_NONE;
    }

    public static PopupListType valueOf(String r1) {
        return (PopupListType) Enum.valueOf(PopupListType.class, r1);
    }

    public static PopupListType[] values() {
        return (PopupListType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
