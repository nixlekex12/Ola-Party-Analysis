package net.ihago.base.api.subaccount;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PopWindowMode extends Enum<PopWindowMode> implements WireEnum {
    private static final /* synthetic */ PopWindowMode[] $VALUES = null;
    public static final ProtoAdapter<PopWindowMode> ADAPTER = null;
    public static final PopWindowMode NOTHING = null;
    public static final PopWindowMode POP = null;
    public static final PopWindowMode UNRECOGNIZED = null;
    private final int value;

    static {
        PopWindowMode r0 = new PopWindowMode("NOTHING", 0, 0);
        NOTHING = r0;
        PopWindowMode r1 = new PopWindowMode("POP", 1, 1);
        POP = r1;
        PopWindowMode r3 = new PopWindowMode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new PopWindowMode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(PopWindowMode.class);
    }

    private PopWindowMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PopWindowMode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return POP;
    L10:
        return NOTHING;
    }

    public static PopWindowMode valueOf(String r1) {
        return (PopWindowMode) Enum.valueOf(PopWindowMode.class, r1);
    }

    public static PopWindowMode[] values() {
        return (PopWindowMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
