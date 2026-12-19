package net.ihago.money.api.vote;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EVoteMode extends Enum<EVoteMode> implements WireEnum {
    private static final /* synthetic */ EVoteMode[] $VALUES = null;
    public static final ProtoAdapter<EVoteMode> ADAPTER = null;
    public static final EVoteMode MODE_NONE = null;
    public static final EVoteMode MODE_TEXT = null;
    public static final EVoteMode MODE_USER = null;
    public static final EVoteMode UNRECOGNIZED = null;
    private final int value;

    static {
        EVoteMode r0 = new EVoteMode("MODE_NONE", 0, 0);
        MODE_NONE = r0;
        EVoteMode r1 = new EVoteMode("MODE_USER", 1, 1);
        MODE_USER = r1;
        EVoteMode r3 = new EVoteMode("MODE_TEXT", 2, 2);
        MODE_TEXT = r3;
        EVoteMode r5 = new EVoteMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EVoteMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EVoteMode.class);
    }

    private EVoteMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EVoteMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return MODE_TEXT;
    L12:
        return MODE_USER;
    L14:
        return MODE_NONE;
    }

    public static EVoteMode valueOf(String r1) {
        return (EVoteMode) Enum.valueOf(EVoteMode.class, r1);
    }

    public static EVoteMode[] values() {
        return (EVoteMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
