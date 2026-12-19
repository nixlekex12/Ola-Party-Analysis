package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ABTestBucket extends Enum<ABTestBucket> implements WireEnum {
    private static final /* synthetic */ ABTestBucket[] $VALUES = null;
    public static final ProtoAdapter<ABTestBucket> ADAPTER = null;
    public static final ABTestBucket UNRECOGNIZED = null;
    public static final ABTestBucket kABTestBucketA = null;
    public static final ABTestBucket kABTestBucketB = null;
    public static final ABTestBucket kABTestBucketC = null;
    public static final ABTestBucket kABTestBucketNone = null;
    public static final ABTestBucket kABTestBucketUninitialized = null;
    private final int value;

    static {
        ABTestBucket r0 = new ABTestBucket("kABTestBucketUninitialized", 0, 0);
        kABTestBucketUninitialized = r0;
        ABTestBucket r1 = new ABTestBucket("kABTestBucketNone", 1, -1);
        kABTestBucketNone = r1;
        ABTestBucket r3 = new ABTestBucket("kABTestBucketA", 2, 1);
        kABTestBucketA = r3;
        ABTestBucket r6 = new ABTestBucket("kABTestBucketB", 3, 2);
        kABTestBucketB = r6;
        ABTestBucket r8 = new ABTestBucket("kABTestBucketC", 4, 3);
        kABTestBucketC = r8;
        ABTestBucket r10 = new ABTestBucket("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r10;
        $VALUES = new ABTestBucket[]{r0, r1, r3, r6, r8, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(ABTestBucket.class);
    }

    private ABTestBucket(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ABTestBucket fromValue(int r1) {
        if (r1 == (-1)) goto L22;
        if (r1 == 0) goto L20;
        if (r1 == 1) goto L18;
        if (r1 == 2) goto L16;
        if (r1 == 3) goto L14;
        return UNRECOGNIZED;
    L14:
        return kABTestBucketC;
    L16:
        return kABTestBucketB;
    L18:
        return kABTestBucketA;
    L20:
        return kABTestBucketUninitialized;
    L22:
        return kABTestBucketNone;
    }

    public static ABTestBucket valueOf(String r1) {
        return (ABTestBucket) Enum.valueOf(ABTestBucket.class, r1);
    }

    public static ABTestBucket[] values() {
        return (ABTestBucket[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
