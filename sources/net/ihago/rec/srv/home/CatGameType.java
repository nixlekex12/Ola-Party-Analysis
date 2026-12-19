package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CatGameType extends Enum<CatGameType> implements WireEnum {
    private static final /* synthetic */ CatGameType[] $VALUES = null;
    public static final ProtoAdapter<CatGameType> ADAPTER = null;
    public static final CatGameType ECGT_3D_SCENE = null;
    public static final CatGameType ECGT_INTERACTION_GAME = null;
    public static final CatGameType ECGT_NONE = null;
    public static final CatGameType ECGT_PARTY_GAME = null;
    public static final CatGameType UNRECOGNIZED = null;
    private final int value;

    static {
        CatGameType r0 = new CatGameType("ECGT_NONE", 0, 0);
        ECGT_NONE = r0;
        CatGameType r1 = new CatGameType("ECGT_INTERACTION_GAME", 1, 1);
        ECGT_INTERACTION_GAME = r1;
        CatGameType r3 = new CatGameType("ECGT_PARTY_GAME", 2, 2);
        ECGT_PARTY_GAME = r3;
        CatGameType r5 = new CatGameType("ECGT_3D_SCENE", 3, 3);
        ECGT_3D_SCENE = r5;
        CatGameType r7 = new CatGameType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new CatGameType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(CatGameType.class);
    }

    private CatGameType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CatGameType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ECGT_3D_SCENE;
    L14:
        return ECGT_PARTY_GAME;
    L16:
        return ECGT_INTERACTION_GAME;
    L18:
        return ECGT_NONE;
    }

    public static CatGameType valueOf(String r1) {
        return (CatGameType) Enum.valueOf(CatGameType.class, r1);
    }

    public static CatGameType[] values() {
        return (CatGameType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
