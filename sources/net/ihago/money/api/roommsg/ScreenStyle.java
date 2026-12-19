package net.ihago.money.api.roommsg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ScreenStyle extends Enum<ScreenStyle> implements WireEnum {
    private static final /* synthetic */ ScreenStyle[] $VALUES = null;
    public static final ProtoAdapter<ScreenStyle> ADAPTER = null;
    public static final ScreenStyle UNRECOGNIZED = null;
    public static final ScreenStyle kScreenStyleNone = null;
    public static final ScreenStyle kScreenStyleNormal = null;
    private final int value;

    static {
        ScreenStyle r0 = new ScreenStyle("kScreenStyleNone", 0, 0);
        kScreenStyleNone = r0;
        ScreenStyle r1 = new ScreenStyle("kScreenStyleNormal", 1, 1);
        kScreenStyleNormal = r1;
        ScreenStyle r3 = new ScreenStyle("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ScreenStyle[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ScreenStyle.class);
    }

    private ScreenStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ScreenStyle fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kScreenStyleNormal;
    L10:
        return kScreenStyleNone;
    }

    public static ScreenStyle valueOf(String r1) {
        return (ScreenStyle) Enum.valueOf(ScreenStyle.class, r1);
    }

    public static ScreenStyle[] values() {
        return (ScreenStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
