package net.ihago.base.api.accessrecords;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EAccessNotifyUri extends Enum<EAccessNotifyUri> implements WireEnum {
    private static final /* synthetic */ EAccessNotifyUri[] $VALUES = null;
    public static final ProtoAdapter<EAccessNotifyUri> ADAPTER = null;
    public static final EAccessNotifyUri UNRECOGNIZED = null;
    public static final EAccessNotifyUri kUriAccessUserHomePage = null;
    public static final EAccessNotifyUri kUriNone = null;
    private final int value;

    static {
        EAccessNotifyUri r0 = new EAccessNotifyUri("kUriNone", 0, 0);
        kUriNone = r0;
        EAccessNotifyUri r1 = new EAccessNotifyUri("kUriAccessUserHomePage", 1, 101);
        kUriAccessUserHomePage = r1;
        EAccessNotifyUri r3 = new EAccessNotifyUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EAccessNotifyUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EAccessNotifyUri.class);
    }

    private EAccessNotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EAccessNotifyUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 101) goto L8;
        return UNRECOGNIZED;
    L8:
        return kUriAccessUserHomePage;
    L10:
        return kUriNone;
    }

    public static EAccessNotifyUri valueOf(String r1) {
        return (EAccessNotifyUri) Enum.valueOf(EAccessNotifyUri.class, r1);
    }

    public static EAccessNotifyUri[] values() {
        return (EAccessNotifyUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
