package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EOSType extends Enum<EOSType> implements WireEnum {
    private static final /* synthetic */ EOSType[] $VALUES = null;
    public static final ProtoAdapter<EOSType> ADAPTER = null;
    public static final EOSType AllOS = null;
    public static final EOSType Android = null;
    public static final EOSType IOS = null;
    public static final EOSType UNRECOGNIZED = null;
    private final int value;

    static {
        EOSType r0 = new EOSType("AllOS", 0, 0);
        AllOS = r0;
        EOSType r1 = new EOSType("IOS", 1, 1);
        IOS = r1;
        EOSType r3 = new EOSType("Android", 2, 2);
        Android = r3;
        EOSType r5 = new EOSType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EOSType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EOSType.class);
    }

    private EOSType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EOSType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return Android;
    L12:
        return IOS;
    L14:
        return AllOS;
    }

    public static EOSType valueOf(String r1) {
        return (EOSType) Enum.valueOf(EOSType.class, r1);
    }

    public static EOSType[] values() {
        return (EOSType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
