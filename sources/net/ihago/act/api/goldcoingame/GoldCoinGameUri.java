package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GoldCoinGameUri extends Enum<GoldCoinGameUri> implements WireEnum {
    private static final /* synthetic */ GoldCoinGameUri[] $VALUES = null;
    public static final ProtoAdapter<GoldCoinGameUri> ADAPTER = null;
    public static final GoldCoinGameUri UNRECOGNIZED = null;
    public static final GoldCoinGameUri UriDoubleProcessStatusNotify = null;
    public static final GoldCoinGameUri UriNone = null;
    private final int value;

    static {
        GoldCoinGameUri r0 = new GoldCoinGameUri("UriNone", 0, 0);
        UriNone = r0;
        GoldCoinGameUri r1 = new GoldCoinGameUri("UriDoubleProcessStatusNotify", 1, 101);
        UriDoubleProcessStatusNotify = r1;
        GoldCoinGameUri r3 = new GoldCoinGameUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new GoldCoinGameUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(GoldCoinGameUri.class);
    }

    private GoldCoinGameUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GoldCoinGameUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 101) goto L8;
        return UNRECOGNIZED;
    L8:
        return UriDoubleProcessStatusNotify;
    L10:
        return UriNone;
    }

    public static GoldCoinGameUri valueOf(String r1) {
        return (GoldCoinGameUri) Enum.valueOf(GoldCoinGameUri.class, r1);
    }

    public static GoldCoinGameUri[] values() {
        return (GoldCoinGameUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
