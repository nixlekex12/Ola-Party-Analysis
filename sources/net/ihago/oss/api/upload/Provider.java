package net.ihago.oss.api.upload;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Provider extends Enum<Provider> implements WireEnum {
    private static final /* synthetic */ Provider[] $VALUES = null;
    public static final ProtoAdapter<Provider> ADAPTER = null;
    public static final Provider PROVIDER_ALI = null;
    public static final Provider PROVIDER_GOOGLE = null;
    public static final Provider PROVIDER_UNSPECIFIED = null;
    public static final Provider UNRECOGNIZED = null;
    private final int value;

    static {
        Provider r0 = new Provider("PROVIDER_UNSPECIFIED", 0, 0);
        PROVIDER_UNSPECIFIED = r0;
        Provider r1 = new Provider("PROVIDER_ALI", 1, 1);
        PROVIDER_ALI = r1;
        Provider r3 = new Provider("PROVIDER_GOOGLE", 2, 2);
        PROVIDER_GOOGLE = r3;
        Provider r5 = new Provider("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new Provider[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(Provider.class);
    }

    private Provider(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Provider fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PROVIDER_GOOGLE;
    L12:
        return PROVIDER_ALI;
    L14:
        return PROVIDER_UNSPECIFIED;
    }

    public static Provider valueOf(String r1) {
        return (Provider) Enum.valueOf(Provider.class, r1);
    }

    public static Provider[] values() {
        return (Provider[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
