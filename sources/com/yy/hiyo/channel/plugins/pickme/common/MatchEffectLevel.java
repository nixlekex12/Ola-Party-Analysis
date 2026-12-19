package com.yy.hiyo.channel.plugins.pickme.common;

/* JADX INFO: loaded from: classes7.dex */
public final enum MatchEffectLevel extends Enum<MatchEffectLevel> {
    private static final /* synthetic */ MatchEffectLevel[] $VALUES = null;
    public static final MatchEffectLevel LOWER = null;
    public static final MatchEffectLevel MEDIUM = null;
    public static final MatchEffectLevel PRIMARY = null;
    public static final MatchEffectLevel ULTIMATE = null;

    private static final /* synthetic */ MatchEffectLevel[] $values() {
        return new MatchEffectLevel[]{LOWER, PRIMARY, MEDIUM, ULTIMATE};
    }

    static {
        LOWER = new MatchEffectLevel("LOWER", 0);
        PRIMARY = new MatchEffectLevel("PRIMARY", 1);
        MEDIUM = new MatchEffectLevel("MEDIUM", 2);
        ULTIMATE = new MatchEffectLevel("ULTIMATE", 3);
        $VALUES = $values();
    }

    private MatchEffectLevel(String r1, int r2) {
        super(r1, r2);
    }

    public static MatchEffectLevel valueOf(String r1) {
        return (MatchEffectLevel) Enum.valueOf(MatchEffectLevel.class, r1);
    }

    public static MatchEffectLevel[] values() {
        return (MatchEffectLevel[]) $VALUES.clone();
    }
}
