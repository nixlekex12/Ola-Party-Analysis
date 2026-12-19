package kmm.com.hummer.im.service;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.Map;
import kmm.com.hummer.im.f;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface b {

    @Metadata
    public static final class a {

        /* JADX INFO: renamed from: kmm.com.hummer.im.service.b$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C2785a implements kmm.com.hummer.im.b<c> {
            final /* synthetic */ kmm.com.hummer.im.a a;

            C2785a(kmm.com.hummer.im.a r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im.b
            public void a(@NotNull f r2) {
                Intrinsics.checkNotNullParameter(r2, "err");
                kmm.com.hummer.im.a r0 = this.a;
                if (r0 == null) goto L6;
                r0.a(r2);
                return;
            }

            public void b(@NotNull c r2) {
                Intrinsics.checkNotNullParameter(r2, "arg");
                kmm.com.hummer.im.a r3 = this.a;
                if (r3 == null) goto L6;
                r3.onSuccess();
                return;
            }

            @Override // kmm.com.hummer.im.b
            public /* bridge */ /* synthetic */ void onSuccess(c r1) {
                b(r1);
            }
        }

        public static void a(@NotNull b r1, @NotNull kmm.com.hummer.im.model.chat.c r2, @Nullable kmm.com.hummer.im.a r3) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            r1.o(r2, new C2785a(r3));
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im.service.b$b, reason: collision with other inner class name */
    @Metadata
    public interface InterfaceC2786b {
        void a(@NotNull kmm.com.hummer.im.model.chat.c r1);

        void b(@NotNull kmm.com.hummer.im.model.chat.c r1);

        void c(@NotNull kmm.com.hummer.im.model.chat.c r1);

        void d(@NotNull kmm.com.hummer.im.model.chat.c r1);

        void e(@NotNull kmm.com.hummer.im.model.chat.c r1);

        void f(@NotNull kmm.com.hummer.im.model.chat.c r1);
    }

    @Metadata
    public static final class c {

        @NotNull
        private final kmm.com.hummer.im.model.chat.c a;

        @NotNull
        private final Map<String, String> b;

        public c(@NotNull kmm.com.hummer.im.model.chat.c r2) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            this.a = r2;
            Map<String, String> r3 = r2.h();
            if (r3 != null) goto L5;
            r3 = j0.h();
        L5:
            this.b = r3;
        }
    }

    @Metadata
    public interface d {
        void a(@NotNull kmm.com.hummer.im.model.chat.c r1, @NotNull kmm.com.hummer.im.model.chat.c.a r2);
    }

    void b(@NotNull kmm.com.hummer.im.model.chat.c r1, @Nullable kmm.com.hummer.im.a r2);

    void m(@Nullable kmm.com.hummer.im.model.id.d r1, @NotNull InterfaceC2786b r2);

    void o(@NotNull kmm.com.hummer.im.model.chat.c r1, @Nullable kmm.com.hummer.im.b<c> r2);

    void p(@NotNull kmm.com.hummer.im.model.chat.c r1, @Nullable kmm.com.hummer.im.a r2);
}
