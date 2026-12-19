package net.ihago.money.api.floatingwindow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FloatingWindowUri extends Enum<FloatingWindowUri> implements WireEnum {
    private static final /* synthetic */ FloatingWindowUri[] $VALUES = null;
    public static final ProtoAdapter<FloatingWindowUri> ADAPTER = null;
    public static final FloatingWindowUri UNRECOGNIZED = null;
    public static final FloatingWindowUri kUriClose = null;
    public static final FloatingWindowUri kUriNone = null;
    public static final FloatingWindowUri kUriReset = null;
    private final int value;

    static {
        FloatingWindowUri r0 = new FloatingWindowUri("kUriNone", 0, 0);
        kUriNone = r0;
        FloatingWindowUri r1 = new FloatingWindowUri("kUriReset", 1, 1);
        kUriReset = r1;
        FloatingWindowUri r3 = new FloatingWindowUri("kUriClose", 2, 2);
        kUriClose = r3;
        FloatingWindowUri r5 = new FloatingWindowUri("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new FloatingWindowUri[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(FloatingWindowUri.class);
    }

    private FloatingWindowUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FloatingWindowUri fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kUriClose;
    L12:
        return kUriReset;
    L14:
        return kUriNone;
    }

    public static FloatingWindowUri valueOf(String r1) {
        return (FloatingWindowUri) Enum.valueOf(FloatingWindowUri.class, r1);
    }

    public static FloatingWindowUri[] values() {
        return (FloatingWindowUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
