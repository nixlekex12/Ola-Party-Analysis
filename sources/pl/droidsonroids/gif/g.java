package pl.droidsonroids.gif;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes12.dex */
final class g extends ScheduledThreadPoolExecutor {

    static /* synthetic */ class a {
    }

    private static final class b {
        private static final g a = null;

        static {
            a = new g(null);
        }

        static /* synthetic */ g a() {
            return a;
        }
    }

    private g() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }

    /* synthetic */ g(a r1) {
        this();
    }

    static g a() {
        return b.a();
    }
}
