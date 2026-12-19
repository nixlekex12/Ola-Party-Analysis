package com.hiyo.netquality.detect;

import android.content.Context;
import com.hiyo.netquality.common.NetQualityTask;
import com.hiyo.netquality.diagno.model.CheckNetworkType;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public class c {

    @NotNull
    private final AtomicBoolean isStart;

    @Nullable
    private a processListener;

    @Metadata
    public interface a {
        void a(@NotNull CheckNetworkType r1, int r2, @Nullable BaseTestResult r3);
    }

    public c() {
        this.isStart = new AtomicBoolean(false);
    }

    public static /* synthetic */ void a(a r0, CheckNetworkType r1, int r2, BaseTestResult r3) {
        updateProgress$lambda$3$lambda$2(r0, r1, r2, r3);
    }

    private final void updateProgress(final CheckNetworkType r4, final int r5, final BaseTestResult r6) {
        final a r0 = this.processListener;
        if (r0 == null) goto L6;
        NetQualityTask.a.c(new b(r0, r4, r5, r6));
        return;
    }

    private static final void updateProgress$lambda$3$lambda$2(a r1, CheckNetworkType r2, int r3, BaseTestResult r4) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        Intrinsics.checkNotNullParameter(r2, "$type");
        r1.a(r2, r3, r4);
    }

    @Nullable
    public final a getProcessListener() {
        return this.processListener;
    }

    protected void onStartTest(@NotNull com.hiyo.netquality.diagno.tester.a<?> r2, @NotNull CheckNetworkType r3) {
        Intrinsics.checkNotNullParameter(r2, "tester");
        Intrinsics.checkNotNullParameter(r3, "type");
    }

    protected void onTestFinish(@NotNull com.hiyo.netquality.diagno.tester.a<?> r2, @NotNull CheckNetworkType r3) {
        Intrinsics.checkNotNullParameter(r2, "tester");
        Intrinsics.checkNotNullParameter(r3, "type");
    }

    public final void setProcessListener(@Nullable a r1) {
        this.processListener = r1;
    }

    @NotNull
    public final HashMap<String, Map<String, BaseTestResult>> startDiagnose(@NotNull List<? extends CheckNetworkType> r17, @NotNull List<String> r18, @Nullable Context r19) {
        Intrinsics.checkNotNullParameter(r17, "checkList");
        Intrinsics.checkNotNullParameter(r18, "hostList");
        HashMap<String, Map<String, BaseTestResult>> r1 = new HashMap();
        int r5 = 1;
        this.isStart.set(true);
        Iterator<T> r3 = r18.iterator();
    L4:
        if (r3.hasNext() == false) goto L28;
        String r4 = (String) r3.next();
        if (this.isStart.get() == false) goto L27;
        HashMap r6 = new HashMap();
        int r8 = 0;
        if (((r17.isEmpty() ? 1 : 0) ^ r5) == 0) goto L11;
        int r7 = 100 / r17.size();
        int r10 = 0;
    L12:
        int r11 = r17.size() - r5;
        Iterator<T> r12 = r17.iterator();
    L14:
        if (r12.hasNext() == false) goto L26;
        Object r13 = r12.next();
        int r14 = r8 + 1;
        if (r8 >= 0) goto L18;
        r.v();
    L18:
        CheckNetworkType r15 = (CheckNetworkType) r13;
        if (this.isStart.get() == false) goto L25;
        com.hiyo.netquality.diagno.tester.a<?> r16 = com.hiyo.netquality.diagno.tester.b.a.a(r15, r19);
        onStartTest(r16, r15);
        BaseTestResult r110 = r16.executeTest(r4);
        String r9 = r15.name;
        Intrinsics.checkNotNullExpressionValue(r9, "type.name");
        r6.put(r9, r110);
        r10 = r10 + r7;
        if (r8 != r11) goto L24;
        updateProgress(r15, 100, r110);
        goto L25
    L24:
        updateProgress(r15, r10, r110);
    L25:
        r8 = r14;
        goto L14
    L26:
        r1.put(r4, r6);
        goto L27
    L11:
        r7 = 100;
        r10 = 100;
    L27:
        r5 = 1;
        goto L4
    L28:
        return r1;
    }

    public final void stopCDiagnose() {
        this.isStart.set(false);
    }
}
