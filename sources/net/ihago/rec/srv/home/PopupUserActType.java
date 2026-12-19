package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PopupUserActType extends Enum<PopupUserActType> implements WireEnum {
    private static final /* synthetic */ PopupUserActType[] $VALUES = null;
    public static final ProtoAdapter<PopupUserActType> ADAPTER = null;
    public static final PopupUserActType EPUAT_HAVE_PLAYED = null;
    public static final PopupUserActType EPUAT_NONE = null;
    public static final PopupUserActType EPUAT_RECHARGE = null;
    public static final PopupUserActType UNRECOGNIZED = null;
    private final int value;

    static {
        PopupUserActType r0 = new PopupUserActType("EPUAT_NONE", 0, 0);
        EPUAT_NONE = r0;
        PopupUserActType r1 = new PopupUserActType("EPUAT_RECHARGE", 1, 1);
        EPUAT_RECHARGE = r1;
        PopupUserActType r3 = new PopupUserActType("EPUAT_HAVE_PLAYED", 2, 2);
        EPUAT_HAVE_PLAYED = r3;
        PopupUserActType r5 = new PopupUserActType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PopupUserActType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PopupUserActType.class);
    }

    private PopupUserActType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PopupUserActType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EPUAT_HAVE_PLAYED;
    L12:
        return EPUAT_RECHARGE;
    L14:
        return EPUAT_NONE;
    }

    public static PopupUserActType valueOf(String r1) {
        return (PopupUserActType) Enum.valueOf(PopupUserActType.class, r1);
    }

    public static PopupUserActType[] values() {
        return (PopupUserActType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
