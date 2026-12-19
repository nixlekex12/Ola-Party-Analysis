package androidx.work.impl.utils.taskexecutor;

import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface a {
    Executor a();

    void b(Runnable r1);

    j getBackgroundExecutor();
}
