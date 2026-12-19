package com.duowan.sword.plugin.kotlinx;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum Abi extends Enum<Abi> {
    private static final /* synthetic */ Abi[] $VALUES = null;
    public static final Abi ARM64_V8A = null;
    public static final Abi ARMEABI_V7A = null;
    public static final Abi UNKNOWN = null;

    private static final /* synthetic */ Abi[] $values() {
        return new Abi[]{ARMEABI_V7A, ARM64_V8A, UNKNOWN};
    }

    static {
        ARMEABI_V7A = new Abi("ARMEABI_V7A", 0);
        ARM64_V8A = new Abi("ARM64_V8A", 1);
        UNKNOWN = new Abi(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
        $VALUES = $values();
    }

    private Abi(String r1, int r2) {
        super(r1, r2);
    }

    public static Abi valueOf(String r1) {
        return (Abi) Enum.valueOf(Abi.class, r1);
    }

    public static Abi[] values() {
        return (Abi[]) $VALUES.clone();
    }
}
