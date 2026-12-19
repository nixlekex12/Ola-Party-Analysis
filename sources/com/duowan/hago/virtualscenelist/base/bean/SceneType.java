package com.duowan.hago.virtualscenelist.base.bean;

/* JADX INFO: loaded from: classes2.dex */
public final enum SceneType extends Enum<SceneType> {
    private static final /* synthetic */ SceneType[] $VALUES = null;
    public static final SceneType ALL = null;
    public static final SceneType ONLY_MANAGE = null;
    public static final SceneType ONLY_PAY_MANAGE = null;

    private static final /* synthetic */ SceneType[] $values() {
        return new SceneType[]{ALL, ONLY_MANAGE, ONLY_PAY_MANAGE};
    }

    static {
        ALL = new SceneType("ALL", 0);
        ONLY_MANAGE = new SceneType("ONLY_MANAGE", 1);
        ONLY_PAY_MANAGE = new SceneType("ONLY_PAY_MANAGE", 2);
        $VALUES = $values();
    }

    private SceneType(String r1, int r2) {
        super(r1, r2);
    }

    public static SceneType valueOf(String r1) {
        return (SceneType) Enum.valueOf(SceneType.class, r1);
    }

    public static SceneType[] values() {
        return (SceneType[]) $VALUES.clone();
    }
}
