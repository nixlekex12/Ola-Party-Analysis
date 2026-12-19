package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AdvertiseRetCode extends Enum<AdvertiseRetCode> implements WireEnum {
    private static final /* synthetic */ AdvertiseRetCode[] $VALUES = null;
    public static final ProtoAdapter<AdvertiseRetCode> ADAPTER = null;
    public static final AdvertiseRetCode UNRECOGNIZED = null;
    public static final AdvertiseRetCode kRetCodeInternal = null;
    public static final AdvertiseRetCode kRetCodeInvalidHeader = null;
    public static final AdvertiseRetCode kRetCodeInvalidParam = null;
    public static final AdvertiseRetCode kRetCodeOK = null;
    public static final AdvertiseRetCode kRetCodeSameVersion = null;
    private final int value;

    static {
        AdvertiseRetCode r0 = new AdvertiseRetCode("kRetCodeOK", 0, 0);
        kRetCodeOK = r0;
        AdvertiseRetCode r1 = new AdvertiseRetCode("kRetCodeSameVersion", 1, 1);
        kRetCodeSameVersion = r1;
        AdvertiseRetCode r3 = new AdvertiseRetCode("kRetCodeInvalidHeader", 2, 2);
        kRetCodeInvalidHeader = r3;
        AdvertiseRetCode r5 = new AdvertiseRetCode("kRetCodeInvalidParam", 3, 3);
        kRetCodeInvalidParam = r5;
        AdvertiseRetCode r7 = new AdvertiseRetCode("kRetCodeInternal", 4, 1000);
        kRetCodeInternal = r7;
        AdvertiseRetCode r9 = new AdvertiseRetCode("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new AdvertiseRetCode[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(AdvertiseRetCode.class);
    }

    private AdvertiseRetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AdvertiseRetCode fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 1000) goto L14;
        return UNRECOGNIZED;
    L14:
        return kRetCodeInternal;
    L16:
        return kRetCodeInvalidParam;
    L18:
        return kRetCodeInvalidHeader;
    L20:
        return kRetCodeSameVersion;
    L22:
        return kRetCodeOK;
    }

    public static AdvertiseRetCode valueOf(String r1) {
        return (AdvertiseRetCode) Enum.valueOf(AdvertiseRetCode.class, r1);
    }

    public static AdvertiseRetCode[] values() {
        return (AdvertiseRetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
