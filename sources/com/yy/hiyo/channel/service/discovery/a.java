package com.yy.hiyo.channel.service.discovery;

import com.yy.appbase.recommend.bean.c;
import com.yy.appbase.recommend.bean.j;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import common.Page;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final long a;

    @NotNull
    private final com.yy.hiyo.channel.service.request.a b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1691a implements com.yy.appbase.callback.b<List<j>> {
        final /* synthetic */ a a;
        final /* synthetic */ com.yy.appbase.callback.b<List<j>> b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1692a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;
            final /* synthetic */ Object[] d;

            public RunnableC1692a(com.yy.appbase.callback.b r1, int r2, String r3, Object[] r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(this.b, this.c, new Object[]{this.d});
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$a$b */
        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public b(com.yy.appbase.callback.b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.O1(r.m(), new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$a$c */
        @SourceDebugExtension
        public static final class c implements com.yy.appbase.callback.b<List<GroupChatClassificationData>> {
            final /* synthetic */ List<j> a;
            final /* synthetic */ a b;
            final /* synthetic */ com.yy.appbase.callback.b<List<j>> c;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$a$c$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1693a implements Runnable {
                final /* synthetic */ List a;
                final /* synthetic */ a b;
                final /* synthetic */ com.yy.appbase.callback.b c;

                public RunnableC1693a(List r1, a r2, com.yy.appbase.callback.b r3) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator r0 = this.a.iterator();
                L4:
                    if (r0.hasNext() == false) goto L7;
                    j r1 = (j) r0.next();
                    a.a(this.b, r1);
                    goto L4
                L7:
                    if (u.O() == false) goto L9;
                    this.c.O1(this.a, new Object[0]);
                    return;
                L9:
                    u.W(new b(this.c, this.a));
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$a$c$b */
            @SourceDebugExtension
            public static final class b implements Runnable {
                final /* synthetic */ com.yy.appbase.callback.b a;
                final /* synthetic */ List b;

                public b(com.yy.appbase.callback.b r1, List r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.O1(this.b, new Object[0]);
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$a$c$c, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1694c implements Runnable {
                final /* synthetic */ List a;
                final /* synthetic */ List b;
                final /* synthetic */ a c;
                final /* synthetic */ com.yy.appbase.callback.b d;

                public RunnableC1694c(List r1, List r2, a r3, com.yy.appbase.callback.b r4) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator r0 = this.a.iterator();
                L4:
                    if (r0.hasNext() == false) goto L20;
                    j r1 = (j) r0.next();
                    if (this.b == null) goto L18;
                    List<com.yy.appbase.recommend.bean.c> r2 = r1.b();
                    if (r2 == null) goto L18;
                    Iterator<T> r3 = r2.iterator();
                L11:
                    if (r3.hasNext() == false) goto L18;
                    com.yy.appbase.recommend.bean.c r4 = (com.yy.appbase.recommend.bean.c) r3.next();
                    if (r4.getSecondType() == 0) goto L15;
                    int r5 = r4.getSecondType();
                L16:
                    if (r5 == 0) goto L11;
                    r4.setClassificationData(com.yy.hiyo.channel.service.request.cinfo.d.a(r5, this.b));
                    goto L11
                L15:
                    r5 = r4.getFirstType();
                L18:
                    a.a(this.c, r1);
                    goto L4
                L20:
                    if (u.O() == false) goto L22;
                    this.d.O1(this.a, new Object[0]);
                    return;
                L22:
                    u.W(new d(this.d, this.a));
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$a$c$d */
            @SourceDebugExtension
            public static final class d implements Runnable {
                final /* synthetic */ com.yy.appbase.callback.b a;
                final /* synthetic */ List b;

                public d(com.yy.appbase.callback.b r1, List r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.O1(this.b, new Object[0]);
                }
            }

            c(List<j> r1, a r2, com.yy.appbase.callback.b<List<j>> r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(List<GroupChatClassificationData> r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
                Intrinsics.checkNotNullParameter(r5, "ext");
                List<j> r6 = this.a;
                a r7 = this.b;
                com.yy.appbase.callback.b<List<j>> r8 = this.c;
                if (u.O() == false) goto L5;
                u.S(new RunnableC1693a(r6, r7, r8));
                return;
            L5:
                Iterator<T> r0 = r6.iterator();
            L7:
                if (r0.hasNext() == false) goto L10;
                a.a(r7, (j) r0.next());
                goto L7
            L10:
                if (u.O() == false) goto L12;
                r8.O1(r6, new Object[0]);
                return;
            L12:
                u.W(new b(r8, r6));
            }

            public void a(@Nullable List<GroupChatClassificationData> r8, @NotNull Object... r9) {
                Intrinsics.checkNotNullParameter(r9, "ext");
                List<j> r10 = this.a;
                a r0 = this.b;
                com.yy.appbase.callback.b<List<j>> r1 = this.c;
                if (u.O() == false) goto L5;
                u.S(new RunnableC1694c(r10, r8, r0, r1));
                return;
            L5:
                Iterator<T> r2 = r10.iterator();
            L7:
                if (r2.hasNext() == false) goto L23;
                j r3 = (j) r2.next();
                if (r8 == null) goto L21;
                List<com.yy.appbase.recommend.bean.c> r4 = r3.b();
                if (r4 == null) goto L21;
                Iterator<T> r5 = r4.iterator();
            L14:
                if (r5.hasNext() == false) goto L21;
                com.yy.appbase.recommend.bean.c r6 = (com.yy.appbase.recommend.bean.c) r5.next();
                if (r6.getSecondType() == 0) goto L18;
                int r7 = r6.getSecondType();
            L19:
                if (r7 == 0) goto L14;
                r6.setClassificationData(com.yy.hiyo.channel.service.request.cinfo.d.a(r7, r8));
                goto L14
            L18:
                r7 = r6.getFirstType();
            L21:
                a.a(r0, r3);
                goto L7
            L23:
                if (u.O() == false) goto L25;
                r1.O1(r10, new Object[0]);
                return;
            L25:
                u.W(new d(r1, r10));
            }
        }

        C1691a(a r1, com.yy.appbase.callback.b<List<j>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<j> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<List<j>> r0 = this.b;
            if (u.O() == false) goto L5;
            r0.W8(r4, r5, new Object[]{r6});
            return;
        L5:
            u.W(new RunnableC1692a(r0, r4, r5, r6));
        }

        public void a(@Nullable List<j> r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (r4 != null) goto L6;
            u.X(new b(this.b), 0);
            return;
        L6:
            a.b(this.a).v(new c(r4, this.a, this.b));
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<j> {
        final /* synthetic */ a a;
        final /* synthetic */ com.yy.appbase.callback.b<j> b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$b$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1695a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;
            final /* synthetic */ Object[] d;

            public RunnableC1695a(com.yy.appbase.callback.b r1, int r2, String r3, Object[] r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(this.b, this.c, new Object[]{this.d});
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1696b implements com.yy.appbase.callback.b<List<GroupChatClassificationData>> {
            final /* synthetic */ j a;
            final /* synthetic */ a b;
            final /* synthetic */ com.yy.appbase.callback.b<j> c;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$b$b$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1697a implements Runnable {
                final /* synthetic */ a a;
                final /* synthetic */ j b;
                final /* synthetic */ com.yy.appbase.callback.b c;
                final /* synthetic */ Object[] d;

                public RunnableC1697a(a r1, j r2, com.yy.appbase.callback.b r3, Object[] r4) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a.a(this.a, this.b);
                    if (u.O() == false) goto L5;
                    this.c.O1(this.b, new Object[]{this.d});
                    return;
                L5:
                    u.W(new RunnableC1698b(this.c, this.b, this.d));
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$b$b$b, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1698b implements Runnable {
                final /* synthetic */ com.yy.appbase.callback.b a;
                final /* synthetic */ j b;
                final /* synthetic */ Object[] c;

                public RunnableC1698b(com.yy.appbase.callback.b r1, j r2, Object[] r3) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.O1(this.b, new Object[]{this.c});
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$b$b$c */
            @SourceDebugExtension
            public static final class c implements Runnable {
                final /* synthetic */ List a;
                final /* synthetic */ j b;
                final /* synthetic */ a c;
                final /* synthetic */ com.yy.appbase.callback.b d;
                final /* synthetic */ Object[] f;

                public c(List r1, j r2, a r3, com.yy.appbase.callback.b r4, Object[] r5) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.f = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a == null) goto L17;
                    j r0 = this.b;
                    if (r0 == null) goto L17;
                    List<com.yy.appbase.recommend.bean.c> r1 = r0.b();
                    if (r1 == null) goto L17;
                    Iterator<T> r2 = r1.iterator();
                L10:
                    if (r2.hasNext() == false) goto L17;
                    com.yy.appbase.recommend.bean.c r3 = (com.yy.appbase.recommend.bean.c) r2.next();
                    if (r3.getSecondType() == 0) goto L14;
                    int r4 = r3.getSecondType();
                L15:
                    if (r4 == 0) goto L10;
                    r3.setClassificationData(com.yy.hiyo.channel.service.request.cinfo.d.a(r4, this.a));
                    goto L10
                L14:
                    r4 = r3.getFirstType();
                L17:
                    a.a(this.c, this.b);
                    if (u.O() == false) goto L20;
                    this.d.O1(this.b, new Object[]{this.f});
                    return;
                L20:
                    u.W(new d(this.d, this.b, this.f));
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.discovery.a$b$b$d */
            @SourceDebugExtension
            public static final class d implements Runnable {
                final /* synthetic */ com.yy.appbase.callback.b a;
                final /* synthetic */ j b;
                final /* synthetic */ Object[] c;

                public d(com.yy.appbase.callback.b r1, j r2, Object[] r3) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.O1(this.b, new Object[]{this.c});
                }
            }

            C1696b(j r1, a r2, com.yy.appbase.callback.b<j> r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(List<GroupChatClassificationData> r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
                Intrinsics.checkNotNullParameter(r5, "ext");
                a r6 = this.b;
                j r7 = this.a;
                com.yy.appbase.callback.b<j> r0 = this.c;
                if (u.O() == false) goto L5;
                u.S(new RunnableC1697a(r6, r7, r0, r5));
                return;
            L5:
                a.a(r6, r7);
                if (u.O() == false) goto L8;
                r0.O1(r7, new Object[]{r5});
                return;
            L8:
                u.W(new RunnableC1698b(r0, r7, r5));
            }

            public void a(@Nullable List<GroupChatClassificationData> r8, @NotNull Object... r9) {
                Intrinsics.checkNotNullParameter(r9, "ext");
                j r3 = this.a;
                a r4 = this.b;
                com.yy.appbase.callback.b<j> r5 = this.c;
                if (u.O() == false) goto L5;
                u.S(new c(r8, r3, r4, r5, r9));
                return;
            L5:
                if (r8 == null) goto L18;
                if (r3 == null) goto L18;
                List<com.yy.appbase.recommend.bean.c> r0 = r3.b();
                if (r0 == null) goto L18;
                Iterator<T> r1 = r0.iterator();
            L11:
                if (r1.hasNext() == false) goto L18;
                com.yy.appbase.recommend.bean.c r2 = (com.yy.appbase.recommend.bean.c) r1.next();
                if (r2.getSecondType() == 0) goto L15;
                int r6 = r2.getSecondType();
            L16:
                if (r6 == 0) goto L11;
                r2.setClassificationData(com.yy.hiyo.channel.service.request.cinfo.d.a(r6, r8));
                goto L11
            L15:
                r6 = r2.getFirstType();
            L18:
                a.a(r4, r3);
                if (u.O() == false) goto L21;
                r5.O1(r3, new Object[]{r9});
                return;
            L21:
                u.W(new d(r5, r3, r9));
            }
        }

        b(a r1, com.yy.appbase.callback.b<j> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(j r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<j> r0 = this.b;
            if (u.O() == false) goto L5;
            r0.W8(r4, r5, new Object[]{r6});
            return;
        L5:
            u.W(new RunnableC1695a(r0, r4, r5, r6));
        }

        public void a(@Nullable j r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            a.b(this.a).v(new C1696b(r4, this.a, this.b));
        }
    }

    public a(long r2, @NotNull com.yy.hiyo.channel.service.request.a r4) {
        Intrinsics.checkNotNullParameter(r4, "requestManager");
        this.a = r2;
        this.b = r4;
    }

    public static final /* synthetic */ void a(a r0, j r1) {
        r0.c(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.service.request.a b(a r0) {
        return r0.b;
    }

    private final void c(j r7) {
        if (r7 == null) goto L7;
        List<c> r1 = r7.b();
        if (r1 == null) goto L7;
        int r2 = r1.size();
    L8:
        List<c> r3 = null;
        if (r7 == null) goto L11;
        List<c> r4 = r7.b();
    L12:
        m.l("DiscoveryGroupModel", String.valueOf(r4), new Object[0]);
        if (r7 == null) goto L17;
        List<c> r5 = r7.b();
        if (r5 == null) goto L17;
        int r6 = r5.size();
    L18:
        if (r6 == r2) goto L20;
        m.d("DiscoveryGroupModel", "something group is not ChannelBase", new Object[0]);
    L20:
        if (r7 == null) goto L22;
        r3 = r7.b();
    L22:
        m.l("DiscoveryGroupModel", String.valueOf(r3), new Object[0]);
        return;
    L17:
        r6 = 0;
        goto L18
    L11:
        r4 = null;
    L7:
        r2 = 0;
        goto L8
    }

    public final void d(@NotNull com.yy.appbase.callback.b<List<j>> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.b.x(new C1691a(this, r3));
    }

    public final void e(long r3, @NotNull Page r5, @NotNull com.yy.appbase.callback.b<j> r6) {
        Intrinsics.checkNotNullParameter(r5, "page");
        Intrinsics.checkNotNullParameter(r6, "callback");
        this.b.L(r3, r5, new b(this, r6));
    }
}
