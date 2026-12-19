package net.ihago.inform.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ESpamType extends Enum<ESpamType> implements WireEnum {
    private static final /* synthetic */ ESpamType[] $VALUES = null;
    public static final ProtoAdapter<ESpamType> ADAPTER = null;
    public static final ESpamType E_SPAM_TYPE_LIMIT = null;
    public static final ESpamType E_SPAM_TYPE_LINK = null;
    public static final ESpamType E_SPAM_TYPE_NONE = null;
    public static final ESpamType UNRECOGNIZED = null;
    private final int value;

    static {
        ESpamType r0 = new ESpamType("E_SPAM_TYPE_NONE", 0, 0);
        E_SPAM_TYPE_NONE = r0;
        ESpamType r1 = new ESpamType("E_SPAM_TYPE_LIMIT", 1, 1);
        E_SPAM_TYPE_LIMIT = r1;
        ESpamType r3 = new ESpamType("E_SPAM_TYPE_LINK", 2, 2);
        E_SPAM_TYPE_LINK = r3;
        ESpamType r5 = new ESpamType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ESpamType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESpamType.class);
    }

    private ESpamType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESpamType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return E_SPAM_TYPE_LINK;
    L12:
        return E_SPAM_TYPE_LIMIT;
    L14:
        return E_SPAM_TYPE_NONE;
    }

    public static ESpamType valueOf(String r1) {
        return (ESpamType) Enum.valueOf(ESpamType.class, r1);
    }

    public static ESpamType[] values() {
        return (ESpamType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
