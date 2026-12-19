package net.ihago.seventday.api.benefits;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BenefitsNotifyUri extends Enum<BenefitsNotifyUri> implements WireEnum {
    private static final /* synthetic */ BenefitsNotifyUri[] $VALUES = null;
    public static final ProtoAdapter<BenefitsNotifyUri> ADAPTER = null;
    public static final BenefitsNotifyUri UNRECOGNIZED = null;
    public static final BenefitsNotifyUri kUriEnterGuideNotify = null;
    public static final BenefitsNotifyUri kUriNone = null;
    private final int value;

    static {
        BenefitsNotifyUri r0 = new BenefitsNotifyUri("kUriNone", 0, 0);
        kUriNone = r0;
        BenefitsNotifyUri r1 = new BenefitsNotifyUri("kUriEnterGuideNotify", 1, 10);
        kUriEnterGuideNotify = r1;
        BenefitsNotifyUri r3 = new BenefitsNotifyUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new BenefitsNotifyUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(BenefitsNotifyUri.class);
    }

    private BenefitsNotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BenefitsNotifyUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 10) goto L8;
        return UNRECOGNIZED;
    L8:
        return kUriEnterGuideNotify;
    L10:
        return kUriNone;
    }

    public static BenefitsNotifyUri valueOf(String r1) {
        return (BenefitsNotifyUri) Enum.valueOf(BenefitsNotifyUri.class, r1);
    }

    public static BenefitsNotifyUri[] values() {
        return (BenefitsNotifyUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
