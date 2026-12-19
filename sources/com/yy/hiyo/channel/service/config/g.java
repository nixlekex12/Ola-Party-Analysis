package com.yy.hiyo.channel.service.config;

import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g implements com.yy.hiyo.channel.service.request.cinfo.b.o {

    @NotNull
    private final com.yy.hiyo.channel.service.request.a a;

    @NotNull
    private final com.yy.hiyo.channel.service.myjoin.g b;

    @Nullable
    private Boolean c;

    @Nullable
    private Boolean d;

    @Nullable
    private Object e;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ g a;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.config.g$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1676a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;
            final /* synthetic */ Object[] d;

            public RunnableC1676a(com.yy.appbase.callback.b r1, int r2, String r3, Object[] r4) {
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

        @SourceDebugExtension
        public static final class b implements com.yy.hiyo.channel.base.l.f {
            final /* synthetic */ g a;
            final /* synthetic */ Boolean b;
            final /* synthetic */ Object[] c;
            final /* synthetic */ com.yy.appbase.callback.b<Boolean> d;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.config.g$a$b$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1677a implements Runnable {
                final /* synthetic */ com.yy.appbase.callback.b a;
                final /* synthetic */ int b;
                final /* synthetic */ Exception c;

                public RunnableC1677a(com.yy.appbase.callback.b r1, int r2, Exception r3) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    com.yy.appbase.callback.b r0 = this.a;
                    int r1 = this.b;
                    Exception r2 = this.c;
                    if (r2 == null) goto L5;
                    String r3 = r2.getMessage();
                L6:
                    r0.W8(r1, r3, new Object[0]);
                    return;
                L5:
                    r3 = null;
                    goto L6
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.config.g$a$b$b, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1678b implements Runnable {
                final /* synthetic */ g a;
                final /* synthetic */ Boolean b;
                final /* synthetic */ boolean c;
                final /* synthetic */ Object[] d;
                final /* synthetic */ com.yy.appbase.callback.b f;

                public RunnableC1678b(g r1, Boolean r2, boolean r3, Object[] r4, com.yy.appbase.callback.b r5) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.f = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    g.f(this.a, this.b);
                    g.h(this.a, Boolean.valueOf(this.c));
                    Object[] r0 = this.d;
                    if (r0.length <= 0) goto L5;
                    g.g(this.a, r0[0]);
                L5:
                    g r1 = this.a;
                    g.c(r1, this.f, g.d(r1));
                }
            }

            b(g r1, Boolean r2, Object[] r3, com.yy.appbase.callback.b<Boolean> r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.yy.hiyo.channel.base.l.f
            public void a(int r3, @Nullable Exception r4) {
                com.yy.appbase.callback.b<Boolean> r0 = this.d;
                if (u.O() == false) goto L8;
                if (r4 == null) goto L6;
                String r5 = r4.getMessage();
            L7:
                r0.W8(r3, r5, new Object[0]);
                return;
            L6:
                r5 = null;
                goto L7
            L8:
                u.W(new RunnableC1677a(r0, r3, r4));
            }

            @Override // com.yy.hiyo.channel.base.l.f
            public void b(@Nullable ArrayList<MyJoinChannelItem> r10) {
                if (r10 == null) goto L26;
                Iterator<T> r11 = r10.iterator();
            L6:
                if (r11.hasNext() == false) goto L22;
                Object r2 = r11.next();
                MyJoinChannelItem r3 = (MyJoinChannelItem) r2;
                ChannelPluginData r4 = r3.mPluginData;
                if (r4 != null) goto L10;
            L12:
                boolean r5 = false;
            L13:
                if (r5 == true) goto L15;
            L19:
                boolean r6 = false;
            L20:
                if (r6 == false) goto L6;
            L24:
                if (((MyJoinChannelItem) r2) == null) goto L26;
                boolean r7 = true;
            L27:
                g r8 = this.a;
                Boolean r9 = this.b;
                Object[] r12 = this.c;
                com.yy.appbase.callback.b<Boolean> r13 = this.d;
                if (u.O() == false) goto L33;
                g.f(r8, r9);
                g.h(r8, Boolean.valueOf(r7));
                if (r12.length <= 0) goto L32;
                g.g(r8, r12[0]);
            L32:
                g.c(r8, r13, g.d(r8));
                return;
            L33:
                u.W(new RunnableC1678b(r8, r9, r7, r12, r13));
                return;
            L15:
                if (r3.isFamily() == false) goto L19;
                if (r3.ownerUid != com.yy.appbase.account.b.n()) goto L19;
                r6 = true;
                goto L20
            L10:
                if (r4.mode != 1) goto L12;
                r5 = true;
                goto L13
            L22:
                r2 = null;
            L26:
                r7 = false;
                goto L27
            }
        }

        a(g r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<Boolean> r0 = this.b;
            if (u.O() == false) goto L5;
            r0.W8(r4, r5, new Object[]{r6});
            return;
        L5:
            u.W(new RunnableC1676a(r0, r4, r5, r6));
        }

        public void a(@Nullable Boolean r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            g.e(this.a).f0(new b(this.a, r5, r6, this.b), false);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ g a;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;
            final /* synthetic */ Object[] d;

            public a(com.yy.appbase.callback.b r1, int r2, String r3, Object[] r4) {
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

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.config.g$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1679b implements Runnable {
            final /* synthetic */ g a;
            final /* synthetic */ Boolean b;
            final /* synthetic */ Object[] c;
            final /* synthetic */ com.yy.appbase.callback.b d;

            public RunnableC1679b(g r1, Boolean r2, Object[] r3, com.yy.appbase.callback.b r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                g.f(this.a, this.b);
                Object[] r0 = this.c;
                if (r0.length != 0) goto L5;
                boolean r1 = true;
            L7:
                if ((!r1) == false) goto L9;
                g.g(this.a, r0[0]);
            L9:
                g r2 = this.a;
                g.c(r2, this.d, g.d(r2));
                return;
            L5:
                r1 = false;
                goto L7
            }
        }

        b(g r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<Boolean> r0 = this.b;
            if (u.O() == false) goto L5;
            r0.W8(r4, r5, new Object[]{r6});
            return;
        L5:
            u.W(new a(r0, r4, r5, r6));
        }

        public void a(@Nullable Boolean r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            g r0 = this.a;
            com.yy.appbase.callback.b<Boolean> r1 = this.b;
            if (u.O() == false) goto L12;
            g.f(r0, r5);
            if (r6.length != 0) goto L7;
            boolean r7 = true;
        L9:
            if ((!r7) == false) goto L11;
            g.g(r0, r6[0]);
        L11:
            g.c(r0, r1, g.d(r0));
            return;
        L7:
            r7 = false;
            goto L9
        L12:
            u.W(new RunnableC1679b(r0, r5, r6, r1));
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ g a;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ Exception c;

            public a(com.yy.appbase.callback.b r1, int r2, Exception r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.callback.b r0 = this.a;
                int r1 = this.b;
                Exception r2 = this.c;
                if (r2 == null) goto L5;
                String r3 = r2.getMessage();
            L6:
                r0.W8(r1, r3, new Object[0]);
                return;
            L5:
                r3 = null;
                goto L6
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ g a;
            final /* synthetic */ boolean b;
            final /* synthetic */ com.yy.appbase.callback.b c;

            public b(g r1, boolean r2, com.yy.appbase.callback.b r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                g.h(this.a, Boolean.valueOf(this.b));
                g.k(this.a, this.c, null, 2, null);
            }
        }

        c(g r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r3, @Nullable Exception r4) {
            com.yy.appbase.callback.b<Boolean> r0 = this.b;
            if (u.O() == false) goto L8;
            if (r4 == null) goto L6;
            String r5 = r4.getMessage();
        L7:
            r0.W8(r3, r5, new Object[0]);
            return;
        L6:
            r5 = null;
            goto L7
        L8:
            u.W(new a(r0, r3, r4));
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r10) {
            boolean r1 = true;
            if (r10 == null) goto L26;
            Iterator<T> r11 = r10.iterator();
        L6:
            if (r11.hasNext() == false) goto L22;
            Object r3 = r11.next();
            MyJoinChannelItem r4 = (MyJoinChannelItem) r3;
            ChannelPluginData r5 = r4.mPluginData;
            if (r5 != null) goto L10;
        L12:
            boolean r6 = false;
        L13:
            if (r6 == true) goto L15;
        L19:
            boolean r7 = false;
        L20:
            if (r7 == false) goto L6;
        L24:
            if (((MyJoinChannelItem) r3) == null) goto L26;
        L27:
            g r12 = this.a;
            com.yy.appbase.callback.b<Boolean> r2 = this.b;
            if (u.O() == false) goto L30;
            g.h(r12, Boolean.valueOf(r1));
            g.k(r12, r2, null, 2, null);
            return;
        L30:
            u.W(new b(r12, r1, r2));
            return;
        L15:
            if (r4.isFamily() == false) goto L19;
            if (r4.ownerUid != com.yy.appbase.account.b.n()) goto L19;
            r7 = true;
            goto L20
        L10:
            if (r5.mode != 1) goto L12;
            r6 = true;
            goto L13
        L22:
            r3 = null;
        L26:
            r1 = false;
            goto L27
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ g a;

        public d(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.h(this.a, null);
        }
    }

    public g(long r1, @NotNull com.yy.hiyo.channel.service.request.a r3, @NotNull com.yy.hiyo.channel.service.myjoin.g r4) {
        Intrinsics.checkNotNullParameter(r3, "requestManager");
        Intrinsics.checkNotNullParameter(r4, "myJoinedChannelModel");
        this.a = r3;
        this.b = r4;
        com.yy.hiyo.channel.service.request.cinfo.b.A(this);
    }

    public static /* synthetic */ void b(g r0) {
        m(r0);
    }

    public static final /* synthetic */ void c(g r0, com.yy.appbase.callback.b r1, Object r2) {
        r0.j(r1, r2);
    }

    public static final /* synthetic */ Object d(g r0) {
        return r0.e;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.service.myjoin.g e(g r0) {
        return r0.b;
    }

    public static final /* synthetic */ void f(g r0, Boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void g(g r0, Object r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void h(g r0, Boolean r1) {
        r0.c = r1;
    }

    private final void j(com.yy.appbase.callback.b<Boolean> r5, Object r6) {
        Boolean r0 = this.d;
        Boolean r1 = Boolean.TRUE;
        if (Intrinsics.c(r0, r1) == false) goto L5;
    L8:
        r5.O1(r1, new Object[]{r6});
        return;
    L5:
        if (Intrinsics.c(this.c, r1) == true) goto L8;
        r5.O1(Boolean.FALSE, new Object[]{r6});
    }

    static /* synthetic */ void k(g r0, com.yy.appbase.callback.b r1, Object r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.j(r1, r2);
    }

    private static final void m(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.l();
    }

    @Override // com.yy.hiyo.channel.service.request.cinfo.b.o
    public void a(@Nullable ChannelInfo r3) {
        u.X(new f(this), 2000);
    }

    public final void i(@NotNull com.yy.appbase.callback.b<Boolean> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        Boolean r0 = this.d;
        if (r0 == null) goto L5;
    L8:
        if (r0 != null) goto L13;
        if (Intrinsics.c(this.c, Boolean.FALSE) == false) goto L13;
        com.yy.hiyo.channel.service.request.a r1 = this.a;
        com.yy.appbase.callback.b<Boolean> r2 = new b(this, r3);
    L7:
        r1.I(r2);
        return;
    L13:
        if (Intrinsics.c(this.d, Boolean.TRUE) == true) goto L15;
    L17:
        Object r4 = this.e;
        if (r4 == null) goto L20;
        j(r3, r4);
        Unit r5 = Unit.a;
    L21:
        if (r5 != null) goto L26;
        k(this, r3, null, 2, null);
        return;
    L26:
        return;
    L20:
        r5 = null;
        goto L21
    L15:
        if (this.c != null) goto L17;
        this.b.f0(new c(this, r3), false);
        return;
    L5:
        if (this.c != null) goto L8;
        r1 = this.a;
        r2 = new a(this, r3);
        goto L7
    }

    public final void l() {
        if (u.O() == false) goto L5;
        h(this, null);
        return;
    L5:
        u.W(new d(this));
    }
}
