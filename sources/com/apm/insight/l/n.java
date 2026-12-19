package com.apm.insight.l;

import android.annotation.TargetApi;
import android.app.ActivityManager;

/* JADX INFO: loaded from: classes.dex */
public class n {
    static final a a = null;

    /* JADX INFO: renamed from: com.apm.insight.l.n$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class a {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 r1) {
            this();
        }

        public long a(ActivityManager.MemoryInfo r3) {
            return 0;
        }
    }

    @TargetApi(16)
    private static class b extends a {
        private b() {
            super(null);
        }

        /* synthetic */ b(AnonymousClass1 r1) {
            this();
        }

        @Override // com.apm.insight.l.n.a
        public long a(ActivityManager.MemoryInfo r3) {
            return r3.totalMem;
        }
    }

    static {
        a = new b(null);
    }

    public static long a(ActivityManager.MemoryInfo r2) {
        return a.a(r2);
    }
}
