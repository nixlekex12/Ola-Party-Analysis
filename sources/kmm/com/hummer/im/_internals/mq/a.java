package kmm.com.hummer.im._internals.mq;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static c b;

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2754a implements c.a {

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.a$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C2755a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ Set<String> a;
            final /* synthetic */ Set<String> b;

            /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.a$a$a$a, reason: collision with other inner class name */
            @Metadata
            public static final class C2756a implements kmm.com.hummer.im.a {
                final /* synthetic */ Set<String> a;

                C2756a(Set<String> r1) {
                    this.a = r1;
                }

                @Override // kmm.com.hummer.im.a
                public void a(@NotNull kmm.com.hummer.im.f r3) {
                    Intrinsics.checkNotNullParameter(r3, "err");
                    kmm.com.hummer.im._internals.bridge.h.d("BGCSP", kmm.com.hummer.im._internals.log.trace.a.f.a("callback").e("subscribe groups fail").c("error", r3).c("groups", this.a));
                }

                @Override // kmm.com.hummer.im.a
                public void onSuccess() {
                    kmm.com.hummer.im._internals.bridge.h.d("BGCSP", kmm.com.hummer.im._internals.log.trace.a.f.a("callback").e("subscribe groups success").c("groups", this.a));
                }
            }

            /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.a$a$a$b */
            @Metadata
            public static final class b implements kmm.com.hummer.im.a {
                final /* synthetic */ Set<String> a;

                b(Set<String> r1) {
                    this.a = r1;
                }

                @Override // kmm.com.hummer.im.a
                public void a(@NotNull kmm.com.hummer.im.f r3) {
                    Intrinsics.checkNotNullParameter(r3, "err");
                    kmm.com.hummer.im._internals.bridge.h.d("BGCSP", kmm.com.hummer.im._internals.log.trace.a.f.a("callback").e("unsubscribe groups fail").c("error", r3).c("groups", this.a));
                }

                @Override // kmm.com.hummer.im.a
                public void onSuccess() {
                    kmm.com.hummer.im._internals.bridge.h.d("BGCSP", kmm.com.hummer.im._internals.log.trace.a.f.a("callback").e("unsubscribe groups success").c("groups", this.a));
                }
            }

            C2755a(Set<String> r1, Set<String> r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                if ((!this.a.isEmpty()) == false) goto L8;
                kmm.com.hummer.im.service.a r1 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
                if (r1 == null) goto L8;
                Set<String> r2 = this.a;
                r1.t(r2, new C2756a(r2));
            L8:
                if ((!this.b.isEmpty()) == false) goto L13;
                kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
                if (r0 == null) goto L14;
                Set<String> r3 = this.b;
                r0.e(r3, new b(r3));
                return;
            L14:
                return;
            }
        }

        C2754a() {
        }

        @Override // kmm.com.hummer.im._internals.mq.c.a
        public void a(@NotNull Set<String> r3, @NotNull Set<String> r4) {
            Intrinsics.checkNotNullParameter(r3, "subscribeGroups");
            Intrinsics.checkNotNullParameter(r4, "unsubscribeGroups");
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new C2755a(r3, r4));
        }
    }

    static {
        a = new a();
        b = new c(new C2754a());
    }

    private a() {
    }

    @NotNull
    public final c a() {
        return b;
    }
}
