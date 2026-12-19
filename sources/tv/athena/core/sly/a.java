package tv.athena.core.sly;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    public static final C2841a a = null;

    /* JADX INFO: renamed from: tv.athena.core.sly.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2841a {
        private C2841a() {
        }

        public /* synthetic */ C2841a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@NotNull c r2) {
            Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
            b.h.c(r2);
        }

        public final boolean b(@NotNull Object r2) {
            Intrinsics.g(r2, "observer");
            return b.h.d(r2);
        }

        public final boolean c(@NotNull Object r2) {
            Intrinsics.g(r2, "observer");
            return b.h.e(r2);
        }
    }

    static {
        a = new C2841a(null);
    }
}
