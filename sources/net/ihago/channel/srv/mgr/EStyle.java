package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EStyle extends Enum<EStyle> implements WireEnum {
    private static final /* synthetic */ EStyle[] $VALUES = null;
    public static final ProtoAdapter<EStyle> ADAPTER = null;
    public static final EStyle NoStyle = null;
    public static final EStyle StyleOne = null;
    public static final EStyle StyleThree = null;
    public static final EStyle StyleTwo = null;
    public static final EStyle UNRECOGNIZED = null;
    private final int value;

    static {
        EStyle r0 = new EStyle("NoStyle", 0, 0);
        NoStyle = r0;
        EStyle r1 = new EStyle("StyleOne", 1, 1);
        StyleOne = r1;
        EStyle r3 = new EStyle("StyleTwo", 2, 2);
        StyleTwo = r3;
        EStyle r5 = new EStyle("StyleThree", 3, 3);
        StyleThree = r5;
        EStyle r7 = new EStyle("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EStyle[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EStyle.class);
    }

    private EStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EStyle fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return StyleThree;
    L14:
        return StyleTwo;
    L16:
        return StyleOne;
    L18:
        return NoStyle;
    }

    public static EStyle valueOf(String r1) {
        return (EStyle) Enum.valueOf(EStyle.class, r1);
    }

    public static EStyle[] values() {
        return (EStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
