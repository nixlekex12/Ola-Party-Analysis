package com.yy.hiyo.channel.plugins.party3d.setting;

/* JADX INFO: loaded from: classes7.dex */
public final enum Type extends Enum<Type> {
    private static final /* synthetic */ Type[] $VALUES = null;
    public static final Type DEBUG = null;
    public static final Type MUSIC = null;
    public static final Type REPORT = null;
    public static final Type RESET_SCORE = null;
    public static final Type ROOM_COVER = null;
    public static final Type ROOM_NAME = null;
    public static final Type SOLO_SHOW = null;
    public static final Type SWITCH_SCENE = null;

    private static final /* synthetic */ Type[] $values() {
        return new Type[]{REPORT, SWITCH_SCENE, ROOM_NAME, ROOM_COVER, MUSIC, DEBUG, SOLO_SHOW, RESET_SCORE};
    }

    static {
        REPORT = new Type("REPORT", 0);
        SWITCH_SCENE = new Type("SWITCH_SCENE", 1);
        ROOM_NAME = new Type("ROOM_NAME", 2);
        ROOM_COVER = new Type("ROOM_COVER", 3);
        MUSIC = new Type("MUSIC", 4);
        DEBUG = new Type("DEBUG", 5);
        SOLO_SHOW = new Type("SOLO_SHOW", 6);
        RESET_SCORE = new Type("RESET_SCORE", 7);
        $VALUES = $values();
    }

    private Type(String r1, int r2) {
        super(r1, r2);
    }

    public static Type valueOf(String r1) {
        return (Type) Enum.valueOf(Type.class, r1);
    }

    public static Type[] values() {
        return (Type[]) $VALUES.clone();
    }
}
