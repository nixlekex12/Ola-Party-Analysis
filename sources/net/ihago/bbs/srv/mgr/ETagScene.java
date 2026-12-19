package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ETagScene extends Enum<ETagScene> implements WireEnum {
    private static final /* synthetic */ ETagScene[] $VALUES = null;
    public static final ProtoAdapter<ETagScene> ADAPTER = null;
    public static final ETagScene E_NONE = null;
    public static final ETagScene E_SCENE_COMMON_SEARCH = null;
    public static final ETagScene E_SCENE_CREATE_POST = null;
    public static final ETagScene UNRECOGNIZED = null;
    private final int value;

    static {
        ETagScene r0 = new ETagScene("E_NONE", 0, 0);
        E_NONE = r0;
        ETagScene r1 = new ETagScene("E_SCENE_CREATE_POST", 1, 1);
        E_SCENE_CREATE_POST = r1;
        ETagScene r3 = new ETagScene("E_SCENE_COMMON_SEARCH", 2, 2);
        E_SCENE_COMMON_SEARCH = r3;
        ETagScene r5 = new ETagScene("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ETagScene[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETagScene.class);
    }

    private ETagScene(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETagScene fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return E_SCENE_COMMON_SEARCH;
    L12:
        return E_SCENE_CREATE_POST;
    L14:
        return E_NONE;
    }

    public static ETagScene valueOf(String r1) {
        return (ETagScene) Enum.valueOf(ETagScene.class, r1);
    }

    public static ETagScene[] values() {
        return (ETagScene[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
