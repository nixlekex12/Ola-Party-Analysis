package net.ihago.inform.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CacheType extends Enum<CacheType> implements WireEnum {
    private static final /* synthetic */ CacheType[] $VALUES = null;
    public static final ProtoAdapter<CacheType> ADAPTER = null;
    public static final CacheType CACHE_DUP_IMG = null;
    public static final CacheType CACHE_TYPE_BAN = null;
    public static final CacheType CACHE_TYPE_NODNE = null;
    public static final CacheType CACHE_TYPE_SCORE = null;
    public static final CacheType UNRECOGNIZED = null;
    private final int value;

    static {
        CacheType r0 = new CacheType("CACHE_TYPE_NODNE", 0, 0);
        CACHE_TYPE_NODNE = r0;
        CacheType r1 = new CacheType("CACHE_TYPE_BAN", 1, 1);
        CACHE_TYPE_BAN = r1;
        CacheType r3 = new CacheType("CACHE_TYPE_SCORE", 2, 2);
        CACHE_TYPE_SCORE = r3;
        CacheType r5 = new CacheType("CACHE_DUP_IMG", 3, 3);
        CACHE_DUP_IMG = r5;
        CacheType r7 = new CacheType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new CacheType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(CacheType.class);
    }

    private CacheType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CacheType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return CACHE_DUP_IMG;
    L14:
        return CACHE_TYPE_SCORE;
    L16:
        return CACHE_TYPE_BAN;
    L18:
        return CACHE_TYPE_NODNE;
    }

    public static CacheType valueOf(String r1) {
        return (CacheType) Enum.valueOf(CacheType.class, r1);
    }

    public static CacheType[] values() {
        return (CacheType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
