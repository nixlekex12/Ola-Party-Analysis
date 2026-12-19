package com.didichuxing.doraemonkit.kit.test;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum TestMode extends Enum<TestMode> {
    private static final /* synthetic */ TestMode[] $VALUES = null;
    public static final TestMode CLIENT = null;
    public static final TestMode HOST = null;
    public static final TestMode UNKNOWN = null;

    static {
        TestMode r1 = new TestMode(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        UNKNOWN = r1;
        TestMode r2 = new TestMode("HOST", 1);
        HOST = r2;
        TestMode r3 = new TestMode("CLIENT", 2);
        CLIENT = r3;
        $VALUES = new TestMode[]{r1, r2, r3};
    }

    private TestMode(String r1, int r2) {
        super(r1, r2);
    }

    public static TestMode valueOf(String r1) {
        return (TestMode) Enum.valueOf(TestMode.class, r1);
    }

    public static TestMode[] values() {
        return (TestMode[]) $VALUES.clone();
    }
}
