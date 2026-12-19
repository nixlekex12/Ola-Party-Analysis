package kmm.com.hummer.im._internals.mq;

import co.touchlab.stately.collections.IsoMutableList;
import co.touchlab.stately.collections.IsoMutableMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static e b;

    @NotNull
    private static e c;

    @NotNull
    private static e d;

    @NotNull
    private static e e;

    @Metadata
    public static final class a implements e.a {

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.b$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C2757a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ IsoMutableList<kmm.com.hummer.im.service.a.c> a;

            /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.b$a$a$a, reason: collision with other inner class name */
            @Metadata
            public static final class C2758a implements kmm.com.hummer.im.model.completion.d<List<? extends kmm.com.hummer.im.model.b>> {
                final /* synthetic */ Map<String, kmm.com.hummer.im.model.completion.g<Long>> a;

                C2758a(Map<String, kmm.com.hummer.im.model.completion.g<Long>> r1) {
                    this.a = r1;
                }

                public void a(@NotNull List<kmm.com.hummer.im.model.b> r8) {
                    Intrinsics.checkNotNullParameter(r8, "result");
                    Iterator<kmm.com.hummer.im.model.b> r9 = r8.iterator();
                L4:
                    if (r9.hasNext() == false) goto L8;
                    kmm.com.hummer.im.model.b r0 = r9.next();
                    String r1 = b.a(b.a, r0.b(), r0.c(), r0.a(), r0.e());
                    kmm.com.hummer.im.model.completion.g<Long> r2 = this.a.get(r1);
                    if (r2 == null) goto L4;
                    kmm.com.hummer.im.model.completion.a.e(r2, Long.valueOf(r0.d()));
                    goto L4
                }

                @Override // kmm.com.hummer.im.model.completion.d
                public /* bridge */ /* synthetic */ void onSuccess(List<? extends kmm.com.hummer.im.model.b> r1) {
                    a(r1);
                }
            }

            /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.b$a$a$b, reason: collision with other inner class name */
            @Metadata
            public static final class C2759b implements kmm.com.hummer.im.model.completion.b {
                final /* synthetic */ IsoMutableList<kmm.com.hummer.im.service.a.c> a;

                C2759b(IsoMutableList<kmm.com.hummer.im.service.a.c> r1) {
                    this.a = r1;
                }

                @Override // kmm.com.hummer.im.model.completion.b
                public void a(@NotNull kmm.com.hummer.im.f r5) {
                    Intrinsics.checkNotNullParameter(r5, "error");
                    int r0 = this.a.size();
                    int r1 = 0;
                L3:
                    if (r1 >= r0) goto L8;
                    kmm.com.hummer.im.service.a.c r2 = this.a.get(r1);
                    if ((r2 instanceof l) == false) goto L7;
                    kmm.com.hummer.im.model.completion.a.b(((l) r2).o(), r5);
                L7:
                    r1 = r1 + 1;
                    goto L3
                }
            }

            C2757a(IsoMutableList<kmm.com.hummer.im.service.a.c> r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                kmm.com.hummer.im._internals.bridge.h.d("BSPCS", kmm.com.hummer.im._internals.log.trace.a.f.a("maxSeqIdBatcher.callback").e("start"));
                IsoMutableMap r0 = new IsoMutableMap(null, null, 3, null);
                LinkedHashMap r1 = new LinkedHashMap();
                int r2 = this.a.size();
                int r3 = 0;
            L3:
                if (r3 >= r2) goto L11;
                kmm.com.hummer.im.service.a.c r4 = this.a.get(r3);
                if ((r4 instanceof l) == false) goto L10;
                l r5 = (l) r4;
                kmm.com.hummer.im.model.a r6 = new kmm.com.hummer.im.model.a(r5.p(), r5.s());
                r1.put(b.a(b.a, r5.q(), r5.r(), r5.p(), r5.s()), r5.o());
                v r7 = new v(r5.q(), r5.r());
                Set r8 = (Set) r0.get(r7);
                if (r8 != null) goto L9;
                r8 = new HashSet();
                r0.put(r7, r8);
            L9:
                r8.add(r6);
            L10:
                r3 = r3 + 1;
                goto L3
            L11:
                Iterator r9 = kotlin.collections.r.U0(r0.keySet()).iterator();
            L13:
                if (r9.hasNext() == false) goto L20;
                v r10 = (v) r9.next();
                Set r11 = (Set) r0.get(r10);
                if (r11 == null) goto L13;
                kmm.com.hummer.im.service.a r12 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
                if (r12 == null) goto L13;
                r12.r(new h(r10, r11, new kmm.com.hummer.im.model.completion.g().f(new C2758a(r1)).e(new C2759b(this.a))));
                goto L13
            }
        }

        a() {
        }

        @Override // kmm.com.hummer.im._internals.mq.e.a
        public void a(@NotNull IsoMutableList<kmm.com.hummer.im.service.a.c> r3) {
            Intrinsics.checkNotNullParameter(r3, "rpcList");
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new C2757a(r3));
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C2760b implements e.a {

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.b$b$a */
        @Metadata
        public static final class a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ IsoMutableList<kmm.com.hummer.im.service.a.c> a;

            /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.b$b$a$a, reason: collision with other inner class name */
            @Metadata
            public static final class C2761a implements kmm.com.hummer.im.model.completion.d<List<? extends kmm.com.hummer.im._internals.services.mq.c>> {
                final /* synthetic */ Map<String, kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d>> a;

                C2761a(Map<String, kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d>> r1) {
                    this.a = r1;
                }

                public void a(@NotNull List<kmm.com.hummer.im._internals.services.mq.c> r8) {
                    Intrinsics.checkNotNullParameter(r8, "result");
                    Iterator<kmm.com.hummer.im._internals.services.mq.c> r9 = r8.iterator();
                L4:
                    if (r9.hasNext() == false) goto L8;
                    kmm.com.hummer.im._internals.services.mq.c r0 = r9.next();
                    String r1 = b.a(b.a, r0.e(), r0.f(), r0.a(), r0.g());
                    kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d> r2 = this.a.get(r1);
                    if (r2 == null) goto L4;
                    kmm.com.hummer.im.model.completion.a.e(r2, new kmm.com.hummer.im._internals.services.mq.d(r0.d(), r0.b(), r0.c()));
                    goto L4
                }

                @Override // kmm.com.hummer.im.model.completion.d
                public /* bridge */ /* synthetic */ void onSuccess(List<? extends kmm.com.hummer.im._internals.services.mq.c> r1) {
                    a(r1);
                }
            }

            /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.b$b$a$b, reason: collision with other inner class name */
            @Metadata
            public static final class C2762b implements kmm.com.hummer.im.model.completion.b {
                final /* synthetic */ IsoMutableList<kmm.com.hummer.im.service.a.c> a;

                C2762b(IsoMutableList<kmm.com.hummer.im.service.a.c> r1) {
                    this.a = r1;
                }

                @Override // kmm.com.hummer.im.model.completion.b
                public void a(@NotNull kmm.com.hummer.im.f r5) {
                    Intrinsics.checkNotNullParameter(r5, "error");
                    int r0 = this.a.size();
                    int r1 = 0;
                L3:
                    if (r1 >= r0) goto L8;
                    kmm.com.hummer.im.service.a.c r2 = this.a.get(r1);
                    if ((r2 instanceof q) == false) goto L7;
                    kmm.com.hummer.im.model.completion.a.b(((q) r2).o(), r5);
                L7:
                    r1 = r1 + 1;
                    goto L3
                }
            }

            a(IsoMutableList<kmm.com.hummer.im.service.a.c> r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                kmm.com.hummer.im._internals.bridge.h.d("BSPCS", kmm.com.hummer.im._internals.log.trace.a.f.a("msgBatcher.callback").e("start"));
                IsoMutableMap r1 = new IsoMutableMap(null, null, 3, null);
                LinkedHashMap r2 = new LinkedHashMap();
                int r3 = this.a.size();
                int r4 = 0;
            L3:
                if (r4 >= r3) goto L11;
                kmm.com.hummer.im.service.a.c r5 = this.a.get(r4);
                if ((r5 instanceof q) == false) goto L10;
                q r6 = (q) r5;
                kmm.com.hummer.im._internals.services.mq.b r7 = new kmm.com.hummer.im._internals.services.mq.b(r6.q(), r6.u(), r6.t(), r6.p(), r6.x());
                r2.put(b.a(b.a, r6.r(), r6.s(), r6.q(), r6.u()), r6.o());
                v r8 = new v(r6.r(), r6.s());
                Set r9 = (Set) r1.get(r8);
                if (r9 != null) goto L9;
                r9 = new HashSet();
                r1.put(r8, r9);
            L9:
                r9.add(r7);
            L10:
                r4 = r4 + 1;
                goto L3
            L11:
                Iterator r10 = kotlin.collections.r.U0(r1.keySet()).iterator();
            L13:
                if (r10.hasNext() == false) goto L20;
                v r11 = (v) r10.next();
                Set r12 = (Set) r1.get(r11);
                if (r12 == null) goto L13;
                kmm.com.hummer.im.service.a r13 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
                if (r13 == null) goto L13;
                r13.r(new o(r11, r12, new kmm.com.hummer.im.model.completion.g().f(new C2761a(r2)).e(new C2762b(this.a))));
                goto L13
            }
        }

        C2760b() {
        }

        @Override // kmm.com.hummer.im._internals.mq.e.a
        public void a(@NotNull IsoMutableList<kmm.com.hummer.im.service.a.c> r3) {
            Intrinsics.checkNotNullParameter(r3, "rpcList");
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(r3));
        }
    }

    @Metadata
    public static final class c implements e.a {

        @Metadata
        public static final class a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ IsoMutableList<kmm.com.hummer.im.service.a.c> a;

            /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.b$c$a$a, reason: collision with other inner class name */
            @Metadata
            public static final class C2763a implements kmm.com.hummer.im.model.completion.d<List<? extends kmm.com.hummer.im.model.b>> {
                final /* synthetic */ Map<String, kmm.com.hummer.im.model.completion.g<Long>> a;

                C2763a(Map<String, kmm.com.hummer.im.model.completion.g<Long>> r1) {
                    this.a = r1;
                }

                public void a(@NotNull List<kmm.com.hummer.im.model.b> r8) {
                    Intrinsics.checkNotNullParameter(r8, "result");
                    Iterator<kmm.com.hummer.im.model.b> r9 = r8.iterator();
                L4:
                    if (r9.hasNext() == false) goto L9;
                    kmm.com.hummer.im.model.b r0 = r9.next();
                    String r1 = b.a(b.a, r0.b(), r0.c(), r0.a(), r0.e());
                    kmm.com.hummer.im.model.completion.g<Long> r2 = this.a.get(r1);
                    if (r2 != null) goto L7;
                    kmm.com.hummer.im._internals.bridge.h.e("BSPCS", kmm.com.hummer.im._internals.log.trace.a.f.a("seqIdBatcher.result").e("onSuccess not found callback").c("queueId", Integer.valueOf(r0.b())).c("region", r0.c()).c("groupId", Long.valueOf(r0.a())).c("topic", r0.e()).c("generatedKey", r1));
                    goto L4
                L7:
                    kmm.com.hummer.im.model.completion.a.e(r2, Long.valueOf(r0.d()));
                    goto L4
                }

                @Override // kmm.com.hummer.im.model.completion.d
                public /* bridge */ /* synthetic */ void onSuccess(List<? extends kmm.com.hummer.im.model.b> r1) {
                    a(r1);
                }
            }

            /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.b$c$a$b, reason: collision with other inner class name */
            @Metadata
            public static final class C2764b implements kmm.com.hummer.im.model.completion.b {
                final /* synthetic */ IsoMutableList<kmm.com.hummer.im.service.a.c> a;

                C2764b(IsoMutableList<kmm.com.hummer.im.service.a.c> r1) {
                    this.a = r1;
                }

                @Override // kmm.com.hummer.im.model.completion.b
                public void a(@NotNull kmm.com.hummer.im.f r5) {
                    Intrinsics.checkNotNullParameter(r5, "error");
                    kmm.com.hummer.im._internals.bridge.h.e("BSPCS", kmm.com.hummer.im._internals.log.trace.a.f.a("seqIdBatcher.result").e("onFailure").c("error", r5));
                    int r0 = this.a.size();
                    int r1 = 0;
                L3:
                    if (r1 >= r0) goto L8;
                    kmm.com.hummer.im.service.a.c r2 = this.a.get(r1);
                    if ((r2 instanceof m) == false) goto L7;
                    kmm.com.hummer.im.model.completion.a.b(((m) r2).o(), r5);
                L7:
                    r1 = r1 + 1;
                    goto L3
                }
            }

            a(IsoMutableList<kmm.com.hummer.im.service.a.c> r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                LinkedHashMap r1 = new LinkedHashMap();
                LinkedHashMap r2 = new LinkedHashMap();
                int r3 = this.a.size();
                int r4 = 0;
            L4:
                if (r4 >= r3) goto L12;
                kmm.com.hummer.im.service.a.c r7 = this.a.get(r4);
                if ((r7 instanceof m) == false) goto L11;
                m r8 = (m) r7;
                kmm.com.hummer.im.model.a r9 = new kmm.com.hummer.im.model.a(r8.p(), r8.s());
                String r10 = b.a(b.a, r8.q(), r8.r(), r8.p(), r8.s());
                kmm.com.hummer.im._internals.bridge.h.a("BSPCS", kmm.com.hummer.im._internals.log.trace.a.f.a("seqIdBatcher.callback").e("assembleKey").c("queueId", Integer.valueOf(r8.q())).c("region", r8.r()).c("groupId", Long.valueOf(r8.p())).c("topic", r8.s()).c("key", r10));
                r2.put(r10, r8.o());
                v r5 = new v(r8.q(), r8.r());
                Set r6 = (Set) r1.get(r5);
                if (r6 != null) goto L10;
                r6 = new HashSet();
                r1.put(r5, r6);
            L10:
                r6.add(r9);
            L11:
                r4 = r4 + 1;
                goto L4
            L12:
                kmm.com.hummer.im._internals.bridge.h.d("BSPCS", kmm.com.hummer.im._internals.log.trace.a.f.a("seqIdBatcher.callback").e("start").c("requestMap.size", Integer.valueOf(r1.size())));
                Iterator r11 = kotlin.collections.r.U0(r1.keySet()).iterator();
            L14:
                if (r11.hasNext() == false) goto L21;
                v r12 = (v) r11.next();
                Set r13 = (Set) r1.get(r12);
                if (r13 == null) goto L14;
                kmm.com.hummer.im.service.a r14 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
                if (r14 == null) goto L14;
                r14.r(new i(r12, r13, new kmm.com.hummer.im.model.completion.g().f(new C2763a(r2)).e(new C2764b(this.a))));
                goto L14
            }
        }

        c() {
        }

        @Override // kmm.com.hummer.im._internals.mq.e.a
        public void a(@NotNull IsoMutableList<kmm.com.hummer.im.service.a.c> r3) {
            Intrinsics.checkNotNullParameter(r3, "rpcList");
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(r3));
        }
    }

    @Metadata
    public static final class d implements e.a {

        @Metadata
        public static final class a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ IsoMutableList<kmm.com.hummer.im.service.a.c> a;

            a(IsoMutableList<kmm.com.hummer.im.service.a.c> r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                kmm.com.hummer.im._internals.bridge.h.d("BSPCS", kmm.com.hummer.im._internals.log.trace.a.f.a("sharedSeqIdReportBatcher.callback").e("start"));
                IsoMutableMap r0 = new IsoMutableMap(null, null, 3, null);
                int r2 = this.a.size();
                int r3 = 0;
            L3:
                if (r3 >= r2) goto L11;
                kmm.com.hummer.im.service.a.c r4 = this.a.get(r3);
                if ((r4 instanceof t) == false) goto L10;
                t r5 = (t) r4;
                kmm.com.hummer.im.model.c r6 = new kmm.com.hummer.im.model.c(r5.o(), r5.s(), r5.r());
                v r7 = new v(r5.p(), r5.q());
                Set r8 = (Set) r0.get(r7);
                if (r8 != null) goto L9;
                r8 = new HashSet();
                r0.put(r7, r8);
            L9:
                r8.add(r6);
            L10:
                r3 = r3 + 1;
                goto L3
            L11:
                Iterator r9 = kotlin.collections.r.U0(r0.keySet()).iterator();
            L13:
                if (r9.hasNext() == false) goto L20;
                v r10 = (v) r9.next();
                Set r11 = (Set) r0.get(r10);
                if (r11 == null) goto L13;
                kmm.com.hummer.im.service.a r12 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
                if (r12 == null) goto L13;
                r12.r(new r(r10, r11, null));
                goto L13
            }
        }

        d() {
        }

        @Override // kmm.com.hummer.im._internals.mq.e.a
        public void a(@NotNull IsoMutableList<kmm.com.hummer.im.service.a.c> r3) {
            Intrinsics.checkNotNullParameter(r3, "rpcList");
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(r3));
        }
    }

    static {
        a = new b();
        b = new e(new C2760b());
        c = new e(new a());
        d = new e(new c());
        e = new e(new d());
    }

    private b() {
    }

    public static final /* synthetic */ String a(b r0, int r1, String r2, long r3, String r5) {
        return r0.b(r1, r2, r3, r5);
    }

    private final String b(int r3, String r4, long r5, String r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r3);
        r0.append('_');
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0.append(r4);
        r0.append('_');
        r0.append(r5);
        r0.append('_');
        if (r7 != null) goto L8;
        r7 = "";
    L8:
        r0.append(r7);
        return r0.toString();
    }

    @NotNull
    public final e c() {
        return c;
    }

    @NotNull
    public final e d() {
        return b;
    }

    @NotNull
    public final e e() {
        return d;
    }

    @NotNull
    public final e f() {
        return e;
    }
}
