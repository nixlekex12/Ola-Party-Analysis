package com.yy.hiyo.matchlistbase.matchlist;

/* JADX INFO: loaded from: classes8.dex */
public final enum UpdateType extends Enum<UpdateType> {
    private static final /* synthetic */ UpdateType[] $VALUES = null;
    public static final UpdateType FORCE = null;
    public static final UpdateType NORMAL = null;
    public static final UpdateType UNKNOW = null;
    public static final UpdateType UPDATE_COUNT = null;

    private static final /* synthetic */ UpdateType[] $values() {
        return new UpdateType[]{UNKNOW, NORMAL, UPDATE_COUNT, FORCE};
    }

    static {
        UNKNOW = new UpdateType("UNKNOW", 0);
        NORMAL = new UpdateType("NORMAL", 1);
        UPDATE_COUNT = new UpdateType("UPDATE_COUNT", 2);
        FORCE = new UpdateType("FORCE", 3);
        $VALUES = $values();
    }

    private UpdateType(String r1, int r2) {
        super(r1, r2);
    }

    public static UpdateType valueOf(String r1) {
        return (UpdateType) Enum.valueOf(UpdateType.class, r1);
    }

    public static UpdateType[] values() {
        return (UpdateType[]) $VALUES.clone();
    }
}
