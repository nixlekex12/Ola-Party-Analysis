package net.ihago.ymicro.api.pkgameactivity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DropPropScene extends Enum<DropPropScene> implements WireEnum {
    private static final /* synthetic */ DropPropScene[] $VALUES = null;
    public static final ProtoAdapter<DropPropScene> ADAPTER = null;
    public static final DropPropScene EDPS_GAME_RESULT = null;
    public static final DropPropScene EDPS_NONE = null;
    public static final DropPropScene EDPS_STAY_HOMEPAGE = null;
    public static final DropPropScene UNRECOGNIZED = null;
    private final int value;

    static {
        DropPropScene r0 = new DropPropScene("EDPS_NONE", 0, 0);
        EDPS_NONE = r0;
        DropPropScene r1 = new DropPropScene("EDPS_GAME_RESULT", 1, 1);
        EDPS_GAME_RESULT = r1;
        DropPropScene r3 = new DropPropScene("EDPS_STAY_HOMEPAGE", 2, 2);
        EDPS_STAY_HOMEPAGE = r3;
        DropPropScene r5 = new DropPropScene("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new DropPropScene[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(DropPropScene.class);
    }

    private DropPropScene(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DropPropScene fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EDPS_STAY_HOMEPAGE;
    L12:
        return EDPS_GAME_RESULT;
    L14:
        return EDPS_NONE;
    }

    public static DropPropScene valueOf(String r1) {
        return (DropPropScene) Enum.valueOf(DropPropScene.class, r1);
    }

    public static DropPropScene[] values() {
        return (DropPropScene[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
