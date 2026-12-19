package net.ihago.money.api.couples;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECpType extends Enum<ECpType> implements WireEnum {
    private static final /* synthetic */ ECpType[] $VALUES = null;
    public static final ProtoAdapter<ECpType> ADAPTER = null;
    public static final ECpType CP_TYPE_EASY_GIFT = null;
    public static final ECpType CP_TYPE_NONE = null;
    public static final ECpType CP_TYPE_PICK_ME = null;
    public static final ECpType CP_TYPE_PRIVILEGE_ACTIVE = null;
    public static final ECpType CP_TYPE_SEND_EACH_OTHER = null;
    public static final ECpType UNRECOGNIZED = null;
    private final int value;

    static {
        ECpType r0 = new ECpType("CP_TYPE_NONE", 0, 0);
        CP_TYPE_NONE = r0;
        ECpType r1 = new ECpType("CP_TYPE_PICK_ME", 1, 1);
        CP_TYPE_PICK_ME = r1;
        ECpType r3 = new ECpType("CP_TYPE_SEND_EACH_OTHER", 2, 2);
        CP_TYPE_SEND_EACH_OTHER = r3;
        ECpType r5 = new ECpType("CP_TYPE_PRIVILEGE_ACTIVE", 3, 3);
        CP_TYPE_PRIVILEGE_ACTIVE = r5;
        ECpType r7 = new ECpType("CP_TYPE_EASY_GIFT", 4, 4);
        CP_TYPE_EASY_GIFT = r7;
        ECpType r9 = new ECpType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ECpType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECpType.class);
    }

    private ECpType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECpType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return CP_TYPE_EASY_GIFT;
    L16:
        return CP_TYPE_PRIVILEGE_ACTIVE;
    L18:
        return CP_TYPE_SEND_EACH_OTHER;
    L20:
        return CP_TYPE_PICK_ME;
    L22:
        return CP_TYPE_NONE;
    }

    public static ECpType valueOf(String r1) {
        return (ECpType) Enum.valueOf(ECpType.class, r1);
    }

    public static ECpType[] values() {
        return (ECpType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
