package com.facebook.appevents;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum FlushResult extends Enum<FlushResult> {
    private static final /* synthetic */ FlushResult[] $VALUES = null;
    public static final FlushResult NO_CONNECTIVITY = null;
    public static final FlushResult SERVER_ERROR = null;
    public static final FlushResult SUCCESS = null;
    public static final FlushResult UNKNOWN_ERROR = null;

    private static final /* synthetic */ FlushResult[] $values() {
        return new FlushResult[]{SUCCESS, SERVER_ERROR, NO_CONNECTIVITY, UNKNOWN_ERROR};
    }

    static {
        SUCCESS = new FlushResult("SUCCESS", 0);
        SERVER_ERROR = new FlushResult("SERVER_ERROR", 1);
        NO_CONNECTIVITY = new FlushResult("NO_CONNECTIVITY", 2);
        UNKNOWN_ERROR = new FlushResult("UNKNOWN_ERROR", 3);
        $VALUES = $values();
    }

    private FlushResult(String r1, int r2) {
        super(r1, r2);
    }

    public static FlushResult valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (FlushResult) Enum.valueOf(FlushResult.class, r1);
    }

    public static FlushResult[] values() {
        FlushResult[] r0 = $VALUES;
        return (FlushResult[]) Arrays.copyOf(r0, r0.length);
    }
}
