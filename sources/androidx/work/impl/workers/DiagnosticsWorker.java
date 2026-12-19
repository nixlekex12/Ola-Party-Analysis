package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.g;
import androidx.work.impl.model.h;
import androidx.work.impl.model.k;
import androidx.work.impl.model.p;
import androidx.work.impl.model.q;
import androidx.work.impl.model.t;
import androidx.work.j;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class DiagnosticsWorker extends Worker {
    private static final String a = null;

    static {
        a = j.f("DiagnosticsWrkr");
    }

    public DiagnosticsWorker(@NonNull Context r1, @NonNull WorkerParameters r2) {
        super(r1, r2);
    }

    @NonNull
    private static String b(@NonNull p r3, @Nullable String r4, @Nullable Integer r5, @NonNull String r6) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", new Object[]{r3.a, r3.c, r5, r3.b.name(), r4, r6});
    }

    @NonNull
    private static String c(@NonNull k r6, @NonNull t r7, @NonNull h r8, @NonNull List<p> r9) {
        StringBuilder r0 = new StringBuilder();
        if (Build.VERSION.SDK_INT < 23) goto L5;
        String r1 = "Job Id";
    L6:
        r0.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", new Object[]{r1}));
        Iterator<p> r10 = r9.iterator();
    L8:
        if (r10.hasNext() == false) goto L14;
        p r2 = r10.next();
        Integer r3 = null;
        g r4 = r8.b(r2.a);
        if (r4 == null) goto L12;
        r3 = Integer.valueOf(r4.b);
    L12:
        r0.append(b(r2, TextUtils.join(",", r6.b(r2.a)), r3, TextUtils.join(",", r7.a(r2.a))));
        goto L8
    L14:
        return r0.toString();
    L5:
        r1 = "Alarm Id";
        goto L6
    }

    @Override // androidx.work.Worker
    @NonNull
    public ListenableWorker.a doWork() {
        WorkDatabase r0 = androidx.work.impl.j.k(getApplicationContext()).o();
        q r1 = r0.L();
        k r2 = r0.J();
        t r3 = r0.M();
        h r4 = r0.I();
        List<p> r5 = r1.l(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1));
        List<p> r6 = r1.t();
        List<p> r7 = r1.h(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        if (r5 != null) goto L5;
    L7:
        if (r6 != null) goto L9;
    L11:
        if (r7 == null) goto L16;
        if (r7.isEmpty() == true) goto L16;
        j r8 = j.c();
        String r9 = a;
        r8.d(r9, "Enqueued work:\n\n", new Throwable[0]);
        j.c().d(r9, c(r2, r3, r4, r7), new Throwable[0]);
    L16:
        return ListenableWorker.a.c();
    L9:
        if (r6.isEmpty() == true) goto L11;
        j r10 = j.c();
        String r11 = a;
        r10.d(r11, "Running work:\n\n", new Throwable[0]);
        j.c().d(r11, c(r2, r3, r4, r6), new Throwable[0]);
        goto L11
    L5:
        if (r5.isEmpty() == true) goto L7;
        j r12 = j.c();
        String r13 = a;
        r12.d(r13, "Recently completed work:\n\n", new Throwable[0]);
        j.c().d(r13, c(r2, r3, r4, r5), new Throwable[0]);
        goto L7
    }
}
