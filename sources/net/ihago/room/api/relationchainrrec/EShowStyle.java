package net.ihago.room.api.relationchainrrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EShowStyle extends Enum<EShowStyle> implements WireEnum {
    private static final /* synthetic */ EShowStyle[] $VALUES = null;
    public static final ProtoAdapter<EShowStyle> ADAPTER = null;
    public static final EShowStyle EST_BANNER = null;
    public static final EShowStyle EST_NONE = null;
    public static final EShowStyle EST_SLIDER = null;
    public static final EShowStyle UNRECOGNIZED = null;
    private final int value;

    static {
        EShowStyle r0 = new EShowStyle("EST_NONE", 0, 0);
        EST_NONE = r0;
        EShowStyle r1 = new EShowStyle("EST_BANNER", 1, 1);
        EST_BANNER = r1;
        EShowStyle r3 = new EShowStyle("EST_SLIDER", 2, 2);
        EST_SLIDER = r3;
        EShowStyle r5 = new EShowStyle("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EShowStyle[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EShowStyle.class);
    }

    private EShowStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EShowStyle fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EST_SLIDER;
    L12:
        return EST_BANNER;
    L14:
        return EST_NONE;
    }

    public static EShowStyle valueOf(String r1) {
        return (EShowStyle) Enum.valueOf(EShowStyle.class, r1);
    }

    public static EShowStyle[] values() {
        return (EShowStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
