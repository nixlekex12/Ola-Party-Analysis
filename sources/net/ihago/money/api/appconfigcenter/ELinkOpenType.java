package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ELinkOpenType extends Enum<ELinkOpenType> implements WireEnum {
    private static final /* synthetic */ ELinkOpenType[] $VALUES = null;
    public static final ProtoAdapter<ELinkOpenType> ADAPTER = null;
    public static final ELinkOpenType ELinkOpenTypeNone = null;
    public static final ELinkOpenType ELinkOpenTypeNormalURL = null;
    public static final ELinkOpenType ELinkOpenTypeReplaceRechargeURL = null;
    public static final ELinkOpenType UNRECOGNIZED = null;
    private final int value;

    static {
        ELinkOpenType r0 = new ELinkOpenType("ELinkOpenTypeNone", 0, 0);
        ELinkOpenTypeNone = r0;
        ELinkOpenType r1 = new ELinkOpenType("ELinkOpenTypeReplaceRechargeURL", 1, 1);
        ELinkOpenTypeReplaceRechargeURL = r1;
        ELinkOpenType r3 = new ELinkOpenType("ELinkOpenTypeNormalURL", 2, 2);
        ELinkOpenTypeNormalURL = r3;
        ELinkOpenType r5 = new ELinkOpenType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ELinkOpenType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ELinkOpenType.class);
    }

    private ELinkOpenType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ELinkOpenType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ELinkOpenTypeNormalURL;
    L12:
        return ELinkOpenTypeReplaceRechargeURL;
    L14:
        return ELinkOpenTypeNone;
    }

    public static ELinkOpenType valueOf(String r1) {
        return (ELinkOpenType) Enum.valueOf(ELinkOpenType.class, r1);
    }

    public static ELinkOpenType[] values() {
        return (ELinkOpenType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
