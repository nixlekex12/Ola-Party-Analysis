package net.ihago.active.api.activity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Platform extends Enum<Platform> implements WireEnum {
    private static final /* synthetic */ Platform[] $VALUES = null;
    public static final ProtoAdapter<Platform> ADAPTER = null;
    public static final Platform Android = null;
    public static final Platform Ios = null;
    public static final Platform None = null;
    public static final Platform UNRECOGNIZED = null;
    private final int value;

    static {
        Platform r0 = new Platform("None", 0, 0);
        None = r0;
        Platform r1 = new Platform("Android", 1, 1);
        Android = r1;
        Platform r3 = new Platform("Ios", 2, 2);
        Ios = r3;
        Platform r5 = new Platform("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new Platform[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(Platform.class);
    }

    private Platform(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Platform fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return Ios;
    L12:
        return Android;
    L14:
        return None;
    }

    public static Platform valueOf(String r1) {
        return (Platform) Enum.valueOf(Platform.class, r1);
    }

    public static Platform[] values() {
        return (Platform[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
