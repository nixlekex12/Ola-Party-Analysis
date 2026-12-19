package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final enum CacheFlag extends Enum<CacheFlag> {
    private static final /* synthetic */ CacheFlag[] $VALUES = null;
    public static final EnumSet<CacheFlag> ALL = null;
    public static final CacheFlag ICON = null;
    public static final CacheFlag IMAGE = null;
    public static final CacheFlag NONE = null;
    public static final CacheFlag VIDEO = null;

    static {
        CacheFlag r0 = new CacheFlag("NONE", 0);
        NONE = r0;
        CacheFlag r1 = new CacheFlag("ICON", 1);
        ICON = r1;
        CacheFlag r3 = new CacheFlag("IMAGE", 2);
        IMAGE = r3;
        CacheFlag r5 = new CacheFlag("VIDEO", 3);
        VIDEO = r5;
        $VALUES = new CacheFlag[]{r0, r1, r3, r5};
        ALL = EnumSet.allOf(CacheFlag.class);
    }

    private CacheFlag(String r1, int r2) {
        super(r1, r2);
    }

    public static CacheFlag valueOf(String r1) {
        return (CacheFlag) Enum.valueOf(CacheFlag.class, r1);
    }

    public static CacheFlag[] values() {
        return (CacheFlag[]) $VALUES.clone();
    }
}
