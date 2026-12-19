package com.bytedance.sdk.openadsdk.pvs;

import com.bytedance.sdk.component.utils.sUS;
import com.yy.base.taskexecutor.hook.a;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pvs {
    private final ExecutorService pvs;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.pvs.pvs$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.pvs.pvs$pvs, reason: collision with other inner class name */
    private class CallableC0257pvs implements Callable<Void> {
        private final File icD;
        final /* synthetic */ pvs pvs;

        private CallableC0257pvs(pvs r1, File r2) {
            this.pvs = r1;
            this.icD = r2;
        }

        /* synthetic */ CallableC0257pvs(pvs r1, File r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        @Override // java.util.concurrent.Callable
        public /* synthetic */ Void call() throws Exception {
            return pvs();
        }

        public Void pvs() throws Exception {
            pvs.pvs(this.pvs, this.icD);
            return null;
        }
    }

    public pvs() {
        this.pvs = a.h("\u200bcom.bytedance.sdk.openadsdk.pvs.pvs", "com.bytedance.sdk.openadsdk.pvs.pvs#<init>");
    }

    private void icD(File r1) throws IOException {
        sUS.icD(r1);     // Catch: Throwable -> L5
    L3:
        pvs(sUS.pvs(r1.getParentFile()));
    }

    static /* synthetic */ void pvs(pvs r0, File r1) throws IOException {
        r0.icD(r1);
    }

    long icD(List<File> r5) {
        Iterator<File> r6 = r5.iterator();
        long r0 = 0;
    L4:
        if (r6.hasNext() == false) goto L6;
        r0 = r0 + r6.next().length();
        goto L4
    L6:
        return r0;
    }

    public void pvs(File r4) throws IOException {
        this.pvs.submit(new CallableC0257pvs(this, r4, null));
    }

    protected abstract void pvs(List<File> r1);

    protected abstract boolean pvs(long r1, int r3);

    protected abstract boolean pvs(File r1, long r2, int r4);
}
