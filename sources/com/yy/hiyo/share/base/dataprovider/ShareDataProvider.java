package com.yy.hiyo.share.base.dataprovider;

import androidx.annotation.MainThread;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.share.base.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class ShareDataProvider implements com.yy.hiyo.share.base.d {
    private long a;
    private com.yy.hiyo.share.base.dataprovider.e b;
    private Queue<com.yy.hiyo.share.base.dataprovider.c> c;
    private int d;
    private List<com.yy.hiyo.share.base.k> e;
    private com.yy.hiyo.share.base.dataprovider.b f;

    public static final enum BuildTaskType extends Enum<BuildTaskType> {
        private static final /* synthetic */ BuildTaskType[] $VALUES = null;
        public static final BuildTaskType TASK_IMAGE = null;
        public static final BuildTaskType TASK_TEXT = null;
        public static final BuildTaskType TASK_TITLE = null;
        public static final BuildTaskType TASK_URL = null;

        static {
            BuildTaskType r0 = new BuildTaskType("TASK_TITLE", 0);
            TASK_TITLE = r0;
            BuildTaskType r1 = new BuildTaskType("TASK_TEXT", 1);
            TASK_TEXT = r1;
            BuildTaskType r3 = new BuildTaskType("TASK_IMAGE", 2);
            TASK_IMAGE = r3;
            BuildTaskType r5 = new BuildTaskType("TASK_URL", 3);
            TASK_URL = r5;
            $VALUES = new BuildTaskType[]{r0, r1, r3, r5};
        }

        private BuildTaskType(String r1, int r2) {
            super(r1, r2);
        }

        public static BuildTaskType valueOf(String r1) {
            return (BuildTaskType) Enum.valueOf(BuildTaskType.class, r1);
        }

        public static BuildTaskType[] values() {
            return (BuildTaskType[]) $VALUES.clone();
        }
    }

    class a extends com.yy.hiyo.share.base.dataprovider.c<String> {
        final /* synthetic */ ShareDataProvider b;

        a(ShareDataProvider r1, long r2) {
            this.b = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.a
        public /* bridge */ /* synthetic */ void a(Object r1) {
            d((String) r1);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.c
        public void c() {
            m.l("FTSHAREBase", "buildUrl start", new Object[0]);
            this.b.x(this);
        }

        public void d(String r4) {
            ShareDataProvider.l(this.b, b(), r4);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[BuildTaskType.values().length];
            a = r0;
            r0[BuildTaskType.TASK_TITLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[BuildTaskType.TASK_TEXT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[BuildTaskType.TASK_IMAGE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[BuildTaskType.TASK_URL.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ ShareDataProvider a;

        c(ShareDataProvider r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ShareDataProvider.g(this.a) > 0) goto L5;
        L7:
            ShareDataProvider.h(this.a);
            ShareDataProvider.m(this.a).i();
            ShareDataProvider.n(this.a).clear();
            ShareDataProvider.o(this.a).clear();
            BuildTaskType[] r0 = this.a.B();
            if (r0 == null) goto L18;
            int r2 = r0.length;
            int r3 = 0;
        L10:
            if (r3 >= r2) goto L18;
            BuildTaskType r4 = r0[r3];
            if (r4 == null) goto L17;
            ShareDataProvider r5 = this.a;
            com.yy.hiyo.share.base.dataprovider.c r6 = ShareDataProvider.p(r5, ShareDataProvider.g(r5), r4);
            if (r6 == null) goto L17;
            ShareDataProvider.o(this.a).offer(r6);
        L17:
            r3 = r3 + 1;
        L18:
            ShareDataProvider.k(this.a, 0);
            return;
        L5:
            if (ShareDataProvider.i(this.a) != 0) goto L7;
        }
    }

    class d implements Runnable {
        final /* synthetic */ com.yy.hiyo.share.base.k a;
        final /* synthetic */ ShareDataProvider b;

        d(ShareDataProvider r1, com.yy.hiyo.share.base.k r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ShareDataProvider.i(this.b) != 2) goto L8;
            com.yy.hiyo.share.base.k r0 = this.a;
            if (r0 == null) goto L17;
            r0.a(ShareDataProvider.m(this.b));
            return;
        L17:
            return;
        L8:
            if (ShareDataProvider.i(this.b) != 1) goto L13;
            if (this.a == null) goto L19;
            ShareDataProvider.n(this.b).add(this.a);
            return;
        L19:
            return;
        L13:
            if (this.a == null) goto L15;
            ShareDataProvider.n(this.b).add(this.a);
        L15:
            ShareDataProvider.q(this.b);
        }
    }

    class e implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ ShareDataProvider c;

        e(ShareDataProvider r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == ShareDataProvider.g(this.c)) goto L5;
            return;
        L5:
            m.l("FTSHAREBase", "onTitleReady, title:%s", new Object[]{this.b});
            ShareDataProvider.m(this.c).l(this.b);
            ShareDataProvider.r(this.c);
        }
    }

    class f implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ ShareDataProvider c;

        f(ShareDataProvider r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == ShareDataProvider.g(this.c)) goto L5;
            return;
        L5:
            m.l("FTSHAREBase", "onTextReady, text:%s", new Object[]{this.b});
            ShareDataProvider.m(this.c).k(this.b);
            ShareDataProvider.r(this.c);
        }
    }

    class g implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ ShareDataProvider c;

        g(ShareDataProvider r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == ShareDataProvider.g(this.c)) goto L5;
            return;
        L5:
            m.l("FTSHAREBase", "onImageReady, image path:%s", new Object[]{this.b});
            ShareDataProvider.m(this.c).j(this.b);
            ShareDataProvider.r(this.c);
        }
    }

    class h implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ ShareDataProvider c;

        h(ShareDataProvider r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == ShareDataProvider.g(this.c)) goto L5;
            return;
        L5:
            m.l("FTSHAREBase", "onUrlReady, url:%s", new Object[]{this.b});
            ShareDataProvider.m(this.c).m(this.b);
            ShareDataProvider.r(this.c);
        }
    }

    class i extends com.yy.hiyo.share.base.dataprovider.c<String> {
        final /* synthetic */ ShareDataProvider b;

        i(ShareDataProvider r1, long r2) {
            this.b = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.a
        public /* bridge */ /* synthetic */ void a(Object r1) {
            d((String) r1);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.c
        public void c() {
            m.l("FTSHAREBase", "buildTitle start", new Object[0]);
            this.b.w(this);
        }

        public void d(String r4) {
            ShareDataProvider.s(this.b, b(), r4);
        }
    }

    class j extends com.yy.hiyo.share.base.dataprovider.c<String> {
        final /* synthetic */ ShareDataProvider b;

        j(ShareDataProvider r1, long r2) {
            this.b = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.a
        public /* bridge */ /* synthetic */ void a(Object r1) {
            d((String) r1);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.c
        public void c() {
            m.l("FTSHAREBase", "buildText start", new Object[0]);
            this.b.v(this);
        }

        public void d(String r4) {
            ShareDataProvider.t(this.b, b(), r4);
        }
    }

    class k extends com.yy.hiyo.share.base.dataprovider.c<String> {
        final /* synthetic */ ShareDataProvider b;

        k(ShareDataProvider r1, long r2) {
            this.b = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.a
        public /* bridge */ /* synthetic */ void a(Object r1) {
            d((String) r1);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.c
        public void c() {
            m.l("FTSHAREBase", "buildImage start", new Object[0]);
            this.b.u(this);
        }

        public void d(String r4) {
            ShareDataProvider.j(this.b, b(), r4);
        }
    }

    public ShareDataProvider() {
        this.b = new com.yy.hiyo.share.base.dataprovider.e();
        this.c = new LinkedList();
        this.d = 0;
        this.e = new ArrayList();
        M();
    }

    private void D() {
        com.yy.hiyo.share.base.dataprovider.c r0 = this.c.poll();
        if (r0 != null) goto L5;
        G();
        return;
    L5:
        r0.c();
    }

    private void G() {
        this.d = 2;
        E();
        Iterator<com.yy.hiyo.share.base.k> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(this.b);
        goto L4
    L6:
        this.e.clear();
    }

    private void H(long r2, String r4) {
        z(new g(this, r2, r4));
    }

    private void I(long r2, String r4) {
        z(new f(this, r2, r4));
    }

    private void J(long r2, String r4) {
        z(new e(this, r2, r4));
    }

    private void K(long r2, String r4) {
        z(new h(this, r2, r4));
    }

    private void N() {
        this.d = 1;
        F();
        D();
    }

    static /* synthetic */ long g(ShareDataProvider r2) {
        return r2.a;
    }

    static /* synthetic */ long h(ShareDataProvider r4) {
        long r0 = r4.a;
        r4.a = 1 + r0;
        return r0;
    }

    static /* synthetic */ int i(ShareDataProvider r0) {
        return r0.d;
    }

    static /* synthetic */ void j(ShareDataProvider r0, long r1, String r3) {
        r0.H(r1, r3);
    }

    static /* synthetic */ int k(ShareDataProvider r0, int r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void l(ShareDataProvider r0, long r1, String r3) {
        r0.K(r1, r3);
    }

    static /* synthetic */ com.yy.hiyo.share.base.dataprovider.e m(ShareDataProvider r0) {
        return r0.b;
    }

    static /* synthetic */ List n(ShareDataProvider r0) {
        return r0.e;
    }

    static /* synthetic */ Queue o(ShareDataProvider r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiyo.share.base.dataprovider.c p(ShareDataProvider r0, long r1, BuildTaskType r3) {
        return r0.y(r1, r3);
    }

    static /* synthetic */ void q(ShareDataProvider r0) {
        r0.N();
    }

    static /* synthetic */ void r(ShareDataProvider r0) {
        r0.D();
    }

    static /* synthetic */ void s(ShareDataProvider r0, long r1, String r3) {
        r0.J(r1, r3);
    }

    static /* synthetic */ void t(ShareDataProvider r0, long r1, String r3) {
        r0.I(r1, r3);
    }

    private com.yy.hiyo.share.base.dataprovider.c y(long r3, BuildTaskType r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        int r6 = b.a[r5.ordinal()];
        if (r6 == 1) goto L18;
        if (r6 == 2) goto L21;
        if (r6 == 3) goto L20;
        if (r6 == 4) goto L19;
        return null;
    L19:
        return new a(this, r3);
    L20:
        return new k(this, r3);
    L21:
        return new j(this, r3);
    L18:
        return new i(this, r3);
    }

    public static void z(@NotNull Runnable r1) {
        if (u.O() == false) goto L5;
        r1.run();
        return;
    L5:
        u.W(r1);
    }

    public com.yy.hiyo.share.base.dataprovider.b A() {
        return this.f;
    }

    protected BuildTaskType[] B() {
        return new BuildTaskType[]{BuildTaskType.TASK_TITLE, BuildTaskType.TASK_IMAGE, BuildTaskType.TASK_URL, BuildTaskType.TASK_TEXT};
    }

    public n C() {
        return this.b;
    }

    protected void E() {
        com.yy.hiyo.share.base.dataprovider.b r0 = this.f;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    protected void F() {
        com.yy.hiyo.share.base.dataprovider.b r0 = this.f;
        if (r0 == null) goto L6;
        r0.onStart();
        return;
    }

    public void L() {
        d(null);
    }

    public void M() {
        z(new c(this));
    }

    @Override // com.yy.hiyo.share.base.d
    public void b(com.yy.hiyo.share.base.dataprovider.b r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.share.base.d
    public void d(com.yy.hiyo.share.base.k r2) {
        z(new d(this, r2));
    }

    @MainThread
    protected void u(com.yy.hiyo.share.base.dataprovider.a<String> r1) {
        throw null;
    }

    @MainThread
    protected void v(com.yy.hiyo.share.base.dataprovider.a<String> r2) {
        r2.a(null);
    }

    @MainThread
    protected void w(com.yy.hiyo.share.base.dataprovider.a<String> r2) {
        r2.a(null);
    }

    @MainThread
    protected void x(com.yy.hiyo.share.base.dataprovider.a<String> r2) {
        r2.a(null);
    }
}
