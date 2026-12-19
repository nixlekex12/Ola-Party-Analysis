package com.google.common.util.concurrent;

import java.util.concurrent.locks.LockSupport;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
final class q {
    static void a(@CheckForNull Object r2, long r3) {
        LockSupport.parkNanos(r2, Math.min(r3, 2147483647999999999L));
    }
}
