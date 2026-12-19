package com.apm.insight.l;

import android.annotation.TargetApi;
import android.os.Debug;
import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public class c {
    static final a a = null;

    /* JADX INFO: renamed from: com.apm.insight.l.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class a {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 r1) {
            this();
        }

        public int a(Debug.MemoryInfo r1) {
            return -1;
        }

        public int b(Debug.MemoryInfo r1) {
            return -1;
        }

        public int c(Debug.MemoryInfo r1) {
            return -1;
        }
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    private static class b extends a {
        private b() {
            super(null);
        }

        /* synthetic */ b(AnonymousClass1 r1) {
            this();
        }

        @Override // com.apm.insight.l.c.a
        public int a(Debug.MemoryInfo r1) {
            return r1.getTotalPrivateClean();
        }

        @Override // com.apm.insight.l.c.a
        public int b(Debug.MemoryInfo r1) {
            return r1.getTotalSharedClean();
        }

        @Override // com.apm.insight.l.c.a
        public int c(Debug.MemoryInfo r1) {
            return r1.getTotalSwappablePss();
        }
    }

    static {
        a = new b(null);
    }

    public static int a(Debug.MemoryInfo r1) {
        return a.a(r1);
    }

    public static int b(Debug.MemoryInfo r1) {
        return a.b(r1);
    }

    public static int c(Debug.MemoryInfo r1) {
        return a.c(r1);
    }
}
