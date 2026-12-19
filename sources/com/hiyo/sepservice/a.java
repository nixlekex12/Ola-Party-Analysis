package com.hiyo.sepservice;

import android.os.Process;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a {

    @Nullable
    private static Integer a;

    static {
    }

    public static final int a() {
        Integer r0 = a;
        if (r0 != null) goto L6;
        int r1 = Process.myPid();
        a = Integer.valueOf(r1);
        return r1;
    L6:
        return r0.intValue();
    }
}
