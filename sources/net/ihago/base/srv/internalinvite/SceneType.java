package net.ihago.base.srv.internalinvite;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum SceneType extends Enum<SceneType> implements WireEnum {
    private static final /* synthetic */ SceneType[] $VALUES = null;
    public static final ProtoAdapter<SceneType> ADAPTER = null;
    public static final SceneType InviteSceneNone = null;
    public static final SceneType ThreeDParty = null;
    public static final SceneType UNRECOGNIZED = null;
    private final int value;

    static {
        SceneType r0 = new SceneType("InviteSceneNone", 0, 0);
        InviteSceneNone = r0;
        SceneType r1 = new SceneType("ThreeDParty", 1, 1000);
        ThreeDParty = r1;
        SceneType r3 = new SceneType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new SceneType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(SceneType.class);
    }

    private SceneType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SceneType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1000) goto L8;
        return UNRECOGNIZED;
    L8:
        return ThreeDParty;
    L10:
        return InviteSceneNone;
    }

    public static SceneType valueOf(String r1) {
        return (SceneType) Enum.valueOf(SceneType.class, r1);
    }

    public static SceneType[] values() {
        return (SceneType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
