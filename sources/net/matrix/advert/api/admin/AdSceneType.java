package net.matrix.advert.api.admin;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AdSceneType extends Enum<AdSceneType> implements WireEnum {
    private static final /* synthetic */ AdSceneType[] $VALUES = null;
    public static final ProtoAdapter<AdSceneType> ADAPTER = null;
    public static final AdSceneType AdSceneTypeAll = null;
    public static final AdSceneType AdSceneTypeChannel = null;
    public static final AdSceneType AdSceneTypeGame = null;
    public static final AdSceneType AdSceneTypeNone = null;
    public static final AdSceneType AdSceneTypeOther = null;
    public static final AdSceneType UNRECOGNIZED = null;
    private final int value;

    static {
        AdSceneType r0 = new AdSceneType("AdSceneTypeNone", 0, 0);
        AdSceneTypeNone = r0;
        AdSceneType r1 = new AdSceneType("AdSceneTypeAll", 1, 1);
        AdSceneTypeAll = r1;
        AdSceneType r3 = new AdSceneType("AdSceneTypeGame", 2, 2);
        AdSceneTypeGame = r3;
        AdSceneType r5 = new AdSceneType("AdSceneTypeChannel", 3, 3);
        AdSceneTypeChannel = r5;
        AdSceneType r7 = new AdSceneType("AdSceneTypeOther", 4, 4);
        AdSceneTypeOther = r7;
        AdSceneType r9 = new AdSceneType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new AdSceneType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(AdSceneType.class);
    }

    private AdSceneType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AdSceneType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return AdSceneTypeOther;
    L16:
        return AdSceneTypeChannel;
    L18:
        return AdSceneTypeGame;
    L20:
        return AdSceneTypeAll;
    L22:
        return AdSceneTypeNone;
    }

    public static AdSceneType valueOf(String r1) {
        return (AdSceneType) Enum.valueOf(AdSceneType.class, r1);
    }

    public static AdSceneType[] values() {
        return (AdSceneType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
