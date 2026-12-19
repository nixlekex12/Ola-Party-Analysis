package com.yy.appbase.cache;

/* JADX INFO: loaded from: classes5.dex */
public final enum CacheEvictionPolicy extends Enum<CacheEvictionPolicy> {
    private static final /* synthetic */ CacheEvictionPolicy[] $VALUES = null;
    public static final CacheEvictionPolicy LRU = null;

    private static final /* synthetic */ CacheEvictionPolicy[] $values() {
        return new CacheEvictionPolicy[]{LRU};
    }

    static {
        LRU = new CacheEvictionPolicy("LRU", 0);
        $VALUES = $values();
    }

    private CacheEvictionPolicy(String r1, int r2) {
        super(r1, r2);
    }

    public static CacheEvictionPolicy valueOf(String r1) {
        return (CacheEvictionPolicy) Enum.valueOf(CacheEvictionPolicy.class, r1);
    }

    public static CacheEvictionPolicy[] values() {
        return (CacheEvictionPolicy[]) $VALUES.clone();
    }
}
