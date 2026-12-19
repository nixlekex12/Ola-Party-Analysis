package net.ihago.act.api.lowactive;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum LowactiveUri extends Enum<LowactiveUri> implements WireEnum {
    private static final /* synthetic */ LowactiveUri[] $VALUES = null;
    public static final ProtoAdapter<LowactiveUri> ADAPTER = null;
    public static final LowactiveUri UNRECOGNIZED = null;
    public static final LowactiveUri UriFollowGuide = null;
    public static final LowactiveUri UriNone = null;
    private final int value;

    static {
        LowactiveUri r0 = new LowactiveUri("UriNone", 0, 0);
        UriNone = r0;
        LowactiveUri r1 = new LowactiveUri("UriFollowGuide", 1, 1);
        UriFollowGuide = r1;
        LowactiveUri r3 = new LowactiveUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new LowactiveUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(LowactiveUri.class);
    }

    private LowactiveUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static LowactiveUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return UriFollowGuide;
    L10:
        return UriNone;
    }

    public static LowactiveUri valueOf(String r1) {
        return (LowactiveUri) Enum.valueOf(LowactiveUri.class, r1);
    }

    public static LowactiveUri[] values() {
        return (LowactiveUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
