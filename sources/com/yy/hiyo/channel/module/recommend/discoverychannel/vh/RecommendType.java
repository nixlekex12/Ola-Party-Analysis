package com.yy.hiyo.channel.module.recommend.discoverychannel.vh;

/* JADX INFO: loaded from: classes7.dex */
public final enum RecommendType extends Enum<RecommendType> {
    private static final /* synthetic */ RecommendType[] $VALUES = null;
    public static final RecommendType Find = null;
    public static final RecommendType More = null;

    private static final /* synthetic */ RecommendType[] $values() {
        return new RecommendType[]{Find, More};
    }

    static {
        Find = new RecommendType("Find", 0);
        More = new RecommendType("More", 1);
        $VALUES = $values();
    }

    private RecommendType(String r1, int r2) {
        super(r1, r2);
    }

    public static RecommendType valueOf(String r1) {
        return (RecommendType) Enum.valueOf(RecommendType.class, r1);
    }

    public static RecommendType[] values() {
        return (RecommendType[]) $VALUES.clone();
    }
}
