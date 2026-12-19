package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum HagoTVSceneType extends Enum<HagoTVSceneType> implements WireEnum {
    private static final /* synthetic */ HagoTVSceneType[] $VALUES = null;
    public static final ProtoAdapter<HagoTVSceneType> ADAPTER = null;
    public static final HagoTVSceneType None_Scene = null;
    public static final HagoTVSceneType Square_Scene = null;
    public static final HagoTVSceneType UNRECOGNIZED = null;
    private final int value;

    static {
        HagoTVSceneType r0 = new HagoTVSceneType("None_Scene", 0, 0);
        None_Scene = r0;
        HagoTVSceneType r1 = new HagoTVSceneType("Square_Scene", 1, 1);
        Square_Scene = r1;
        HagoTVSceneType r3 = new HagoTVSceneType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new HagoTVSceneType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(HagoTVSceneType.class);
    }

    private HagoTVSceneType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static HagoTVSceneType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Square_Scene;
    L10:
        return None_Scene;
    }

    public static HagoTVSceneType valueOf(String r1) {
        return (HagoTVSceneType) Enum.valueOf(HagoTVSceneType.class, r1);
    }

    public static HagoTVSceneType[] values() {
        return (HagoTVSceneType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
