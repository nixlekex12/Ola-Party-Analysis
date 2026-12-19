package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PopupUserType extends Enum<PopupUserType> implements WireEnum {
    private static final /* synthetic */ PopupUserType[] $VALUES = null;
    public static final ProtoAdapter<PopupUserType> ADAPTER = null;
    public static final PopupUserType EPTUT_BLACKLIST_FILE = null;
    public static final PopupUserType EPTUT_GRAY_UID = null;
    public static final PopupUserType EPTUT_NONE = null;
    public static final PopupUserType EPTUT_WHITELIST_FILE = null;
    public static final PopupUserType EPTUT_WHITELIST_UIDS = null;
    public static final PopupUserType UNRECOGNIZED = null;
    private final int value;

    static {
        PopupUserType r0 = new PopupUserType("EPTUT_NONE", 0, 0);
        EPTUT_NONE = r0;
        PopupUserType r1 = new PopupUserType("EPTUT_WHITELIST_UIDS", 1, 1);
        EPTUT_WHITELIST_UIDS = r1;
        PopupUserType r3 = new PopupUserType("EPTUT_WHITELIST_FILE", 2, 2);
        EPTUT_WHITELIST_FILE = r3;
        PopupUserType r5 = new PopupUserType("EPTUT_GRAY_UID", 3, 3);
        EPTUT_GRAY_UID = r5;
        PopupUserType r7 = new PopupUserType("EPTUT_BLACKLIST_FILE", 4, 4);
        EPTUT_BLACKLIST_FILE = r7;
        PopupUserType r9 = new PopupUserType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new PopupUserType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(PopupUserType.class);
    }

    private PopupUserType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PopupUserType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return EPTUT_BLACKLIST_FILE;
    L16:
        return EPTUT_GRAY_UID;
    L18:
        return EPTUT_WHITELIST_FILE;
    L20:
        return EPTUT_WHITELIST_UIDS;
    L22:
        return EPTUT_NONE;
    }

    public static PopupUserType valueOf(String r1) {
        return (PopupUserType) Enum.valueOf(PopupUserType.class, r1);
    }

    public static PopupUserType[] values() {
        return (PopupUserType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
