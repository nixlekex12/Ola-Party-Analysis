package com.yy.hiyo.record.common.effect;

import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.SimpleNetRespCallback;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.w1;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.mask.ExpressionClassify;
import net.ihago.money.api.mask.MaskIconInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class ExpressionPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> {

    @NotNull
    public static final a j = null;

    @NotNull
    private static final com.yy.hiyo.record.data.b k = null;
    private static final Pattern l = null;
    private final int a;

    @NotNull
    private final t<com.yy.hiyo.record.data.a> b;

    @NotNull
    private final ArrayList<com.yy.hiyo.record.data.h> c;

    @NotNull
    private final t<Integer> d;

    @NotNull
    private final ArrayList<downloader.c> f;

    @NotNull
    private final t<com.yy.hiyo.record.data.h> g;

    @Nullable
    private com.yy.hiyo.record.data.d h;
    private boolean i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final com.yy.hiyo.record.data.b a() {
            return ExpressionPresenter.af();
        }
    }

    public static final class b extends SimpleNetRespCallback<List<? extends com.yy.hiyo.record.data.e>> {
        final /* synthetic */ ExpressionPresenter a;

        b(ExpressionPresenter r1, String r2) {
            this.a = r1;
            super(r2);
        }

        @Override // com.yy.appbase.http.SimpleNetRespCallback, com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable com.hiyo.grace.g<?> r8, @Nullable Exception r9, int r10) {
            super.onError(r8, r9, r10);
            this.a.kf().n(new com.yy.hiyo.record.data.a(5, R.string.tips_operate_failed, 0, 4, null));
        }

        @Override // com.yy.appbase.http.SimpleNetRespCallback, com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r8, @Nullable BaseResponseBean<List<com.yy.hiyo.record.data.e>> r9, int r10) {
            super.onResponse(r8, r9, r10);
            ExpressionPresenter r11 = this.a;
            Intrinsics.e(r9);
            List<com.yy.hiyo.record.data.e> r12 = r9.data;
            Intrinsics.checkNotNullExpressionValue(r12, "res!!.data");
            List r13 = ExpressionPresenter.Ze(r11, r12);
            if ((!r13.isEmpty()) == false) goto L12;
            ArrayList<com.yy.hiyo.record.data.h> r14 = this.a.jf();
            ExpressionPresenter r15 = this.a;
            monitor-enter(r14);
            r15.jf().clear();     // Catch: Throwable -> L9
            r15.jf().add(ExpressionPresenter.j.a());     // Catch: Throwable -> L9
            r15.jf().addAll(r13);     // Catch: Throwable -> L9
            monitor-exit(r14);
            ExpressionPresenter.cf(this.a, r13);
            t<com.yy.hiyo.record.data.a> r16 = this.a.kf();
            com.yy.hiyo.record.data.a r17 = new com.yy.hiyo.record.data.a(4, 0, 0, 6, null);
        L13:
            r16.n(r17);
            return;
        L9:
            th = move-exception;
            throw th;
        L12:
            r16 = this.a.kf();
            r17 = new com.yy.hiyo.record.data.a(5, R.string.content_empty_tips, 0, 4, null);
            goto L13
        }
    }

    public static final class c implements downloader.e {
        final /* synthetic */ com.yy.hiyo.record.data.d a;
        final /* synthetic */ ExpressionPresenter b;

        c(com.yy.hiyo.record.data.d r1, ExpressionPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void g(ExpressionPresenter r0, com.yy.hiyo.record.data.d r1) {
            h(r0, r1);
        }

        private static final void h(ExpressionPresenter r1, com.yy.hiyo.record.data.d r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$expression");
            ExpressionPresenter.bf(r1, r2);
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(@NotNull downloader.c r2) {
            Intrinsics.checkNotNullParameter(r2, "downloader");
            this.a.k(2);
            ExpressionPresenter.df(this.b, this.a);
        }

        @Override // downloader.e
        public void c(@NotNull downloader.c r1, long r2, long r4) {
            Intrinsics.checkNotNullParameter(r1, "downloader");
        }

        @Override // downloader.e
        public void d(@NotNull downloader.c r1, int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r1, "downloader");
            Intrinsics.checkNotNullParameter(r3, "errorInfo");
            this.a.k(1);
            this.b.lf().remove(r1);
            ExpressionPresenter.df(this.b, this.a);
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(@NotNull downloader.c r5) {
            Intrinsics.checkNotNullParameter(r5, "downloader");
            String r0 = this.a.d();
            String r1 = n0.d(r0);
            if (Intrinsics.c(this.a.f().md5, r1) == false) goto L5;
            this.a.k(3);
            ExpressionPresenter.df(this.b, this.a);
            final ExpressionPresenter r2 = this.b;
            final com.yy.hiyo.record.data.d r3 = this.a;
            u.q(new o(r2, r3));
        L6:
            this.b.lf().remove(r5);
            return;
        L5:
            this.a.k(1);
            ExpressionPresenter.df(this.b, this.a);
            com.yy.base.logger.m.w("ExpressionViewModel", r0 + " MD5 NOT EQUAL! except: " + this.a.f().md5 + " But " + r1, new Object[0]);
            goto L6
        }
    }

    static {
        j = new a(null);
        k = new com.yy.hiyo.record.data.b();
        l = Pattern.compile("Zip_-?\\d+?_piZ");
    }

    public ExpressionPresenter() {
        this(0, 1, null);
    }

    public ExpressionPresenter(int r10) {
        this.a = r10;
        t<com.yy.hiyo.record.data.a> r11 = new t();
        this.b = r11;
        this.c = new ArrayList();
        this.d = new t();
        this.f = new ArrayList();
        t<com.yy.hiyo.record.data.h> r0 = new t();
        this.g = r0;
        r11.q(new com.yy.hiyo.record.data.a(0, 0, 0, 6, null));
        r0.q(k);
    }

    public /* synthetic */ ExpressionPresenter(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        this(r1);
    }

    private final void Af(File r13) {
        File[] r0 = r13.listFiles();
        long r3 = 0;
        if (r0 == null) goto L14;
        int r5 = r0.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L14;
        File r7 = r0[r6];
        if (l.matcher(r7.getName()).matches() == false) goto L10;
        com.yy.base.logger.m.w("ExpressionViewModel", "Had Dul Check File? " + r7.getName(), new Object[0]);
    L13:
        r6 = r6 + 1;
        goto L5
    L10:
        if (r7.isFile() == false) goto L12;
        r3 = r3 + ((r7.length() * ((long) 31)) + ((long) r7.getName().hashCode()));
        goto L13
    L12:
        r3 = r3 + ((long) r7.getName().hashCode());
    L14:
        File r1 = new File(r13, "Zip_" + r3 + "_piZ");
        com.yy.base.logger.m.l("ExpressionViewModel", r1 + " --> " + r1.createNewFile(), new Object[0]);
    }

    public static /* synthetic */ void Xe(ExpressionPresenter r0, com.yy.hiyo.record.data.h r1) {
        zf(r0, r1);
    }

    public static /* synthetic */ void Ye(com.yy.hiyo.record.data.d r0, ExpressionPresenter r1) {
        sf(r0, r1);
    }

    public static final /* synthetic */ List Ze(ExpressionPresenter r0, List r1) {
        return r0.ff(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.record.data.b af() {
        return k;
    }

    public static final /* synthetic */ void bf(ExpressionPresenter r0, com.yy.hiyo.record.data.d r1) {
        r0.wf(r1);
    }

    public static final /* synthetic */ void cf(ExpressionPresenter r0, List r1) {
        r0.xf(r1);
    }

    public static final /* synthetic */ void df(ExpressionPresenter r0, com.yy.hiyo.record.data.h r1) {
        r0.yf(r1);
    }

    private final boolean ef(File r13) {
        if (r13.isFile() == false) goto L5;
    L25:
        return false;
    L5:
        if (r13.exists() == false) goto L25;
        File[] r14 = r13.listFiles();
        long r2 = 0;
        if (r14 == null) goto L19;
        int r0 = r14.length;
        long r4 = 0;
        int r6 = 0;
    L10:
        if (r6 >= r0) goto L21;
        File r7 = r14[r6];
        if (l.matcher(r7.getName()).matches() == false) goto L15;
        String r5 = r7.getName();
        Intrinsics.checkNotNullExpressionValue(r5, "it.name");
        String r8 = r5.substring(4, r7.getName().length() - 4);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String…ing(startIndex, endIndex)");
        r4 = Long.parseLong(r8);
    L18:
        r6 = r6 + 1;
        goto L10
    L15:
        if (r7.isFile() == false) goto L17;
        r2 = r2 + ((r7.length() * ((long) 31)) + ((long) r7.getName().hashCode()));
        goto L18
    L17:
        r2 = r2 + ((long) r7.getName().hashCode());
    L21:
        if (r2 != r4) goto L24;
        return true;
    L24:
        com.yy.base.logger.m.w("ExpressionViewModel", "ResDir had Changed?? Except " + r4 + " BUT " + r2 + ' ', new Object[0]);
        goto L25
    L19:
        r4 = 0;
        goto L21
    }

    private final List<com.yy.hiyo.record.data.d> ff(List<com.yy.hiyo.record.data.e> r10) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L28;
        Iterator<T> r1 = ((com.yy.hiyo.record.data.e) r11.next()).a().iterator();
    L7:
        if (r1.hasNext() == false) goto L4;
        com.yy.hiyo.record.data.d r2 = (com.yy.hiyo.record.data.d) r1.next();
        Iterator r3 = r0.iterator();
    L10:
        if (r3.hasNext() == false) goto L14;
        Object r4 = r3.next();
        if (Intrinsics.c(((com.yy.hiyo.record.data.d) r4).f().id, r2.f().id) == false) goto L10;
    L16:
        if (((com.yy.hiyo.record.data.d) r4) != null) goto L7;
        File r5 = new File(r2.d());
        if (r5.exists() == true) goto L21;
    L27:
        r0.add(r2);
        goto L7
    L21:
        if (r5.length() <= 0) goto L27;
        if (r5.isFile() == false) goto L27;
        if (r5.canRead() == false) goto L27;
        r2.k(3);
        goto L27
    L14:
        r4 = null;
        goto L16
    L28:
        return r0;
    }

    private final void gf(com.yy.hiyo.record.data.h r3) {
        if ((r3 instanceof com.yy.hiyo.record.data.d) == false) goto L5;
        ((com.yy.hiyo.record.data.d) r3).k(4);
    L5:
        com.yy.hiyo.record.data.h r0 = this.g.f();
        Intrinsics.e(r0);
        boolean r1 = false;
        r0.b(false);
        com.yy.hiyo.record.data.h r2 = this.g.f();
        Intrinsics.e(r2);
        yf(r2);
        if (Intrinsics.c(r3, this.h) == false) goto L8;
    L9:
        r1 = true;
    L10:
        r3.b(r1);
        this.h = null;
        this.g.n(r3);
        yf(r3);
        return;
    L8:
        if ((r3 instanceof com.yy.hiyo.record.data.b) == false) goto L10;
        goto L9
    }

    private final int hf(com.yy.hiyo.record.data.h r5) {
        Iterator<T> r0 = this.c.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L9;
        r.v();
    L9:
        if (Intrinsics.c((com.yy.hiyo.record.data.h) r2, r5) == true) goto L10;
        r1 = r3;
        goto L4
    L10:
        return r1;
    L12:
        return -1;
    }

    private final void qf(com.yy.hiyo.record.data.d r4) {
        r4.k(2);
        yf(r4);
        downloader.c r0 = new downloader.c.a(r4.f().url, r4.d()).a();
        Intrinsics.checkNotNullExpressionValue(r0, "builder.build()");
        r0.j(new c(r4, this));
        this.f.add(r0);
        r0.k();
    }

    private final void rf(final com.yy.hiyo.record.data.d r2) {
        u.q(new m(r2, this));
    }

    private static final void sf(com.yy.hiyo.record.data.d r6, ExpressionPresenter r7) {
        Intrinsics.checkNotNullParameter(r6, "$expression");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        File r0 = new File(r6.j());
        if (r7.ef(r0) == false) goto L5;
        com.yy.base.logger.m.l("ExpressionViewModel", "prepareExpression: " + r6.f().id + ", OfEffect: " + r6.e() + " Res Valid Skip Unzip", new Object[0]);
        r7.gf(r6);
        return;
    L5:
        w1.C(r0);
        r0.mkdirs();
        String r1 = r6.d();
        if (Intrinsics.c(r6.f().md5, n0.d(r1)) == true) goto L8;
        w1.D(r1);
        r7.qf(r6);
        com.yy.base.logger.m.l("ExpressionViewModel", "prepareExpression: " + r6.f().id + ", Zip invalid, Re Download", new Object[0]);
        return;
    L8:
        r7.wf(r6);
        com.yy.base.logger.m.l("ExpressionViewModel", "prepareExpression: " + r6.f().id + ", Res InValid Re Unzip", new Object[0]);
    }

    private final void wf(com.yy.hiyo.record.data.d r4) {
        File r0 = new File(r4.j());
        if (w1.J0(r4.d(), r0.getAbsolutePath()) == false) goto L5;
        Af(r0);
    L5:
        gf(r4);
        com.yy.base.logger.m.l("ExpressionViewModel", "unzip Expression: " + r4.f().id + " OfEffect: " + r4.e(), new Object[0]);
    }

    private final void xf(List<com.yy.hiyo.record.data.d> r7) {
        com.yy.hiyo.record.data.h r0 = this.g.f();
        Iterator<T> r8 = r7.iterator();
        com.yy.hiyo.record.data.d r2 = null;
    L4:
        if (r8.hasNext() == false) goto L19;
        com.yy.hiyo.record.data.d r3 = (com.yy.hiyo.record.data.d) r8.next();
        if ((r0 instanceof com.yy.hiyo.record.data.d) == true) goto L8;
    L9:
        Integer r4 = r3.f().id;
        com.yy.hiyo.record.data.d r5 = this.h;
        if (r5 == null) goto L14;
        MaskIconInfo r6 = r5.f();
        if (r6 == null) goto L14;
        Integer r9 = r6.id;
    L16:
        if (Intrinsics.c(r4, r9) == false) goto L4;
    L17:
        this.h = r3;
        r2 = r3;
    L14:
        r9 = null;
        goto L16
    L8:
        if (Intrinsics.c(r3.f().id, ((com.yy.hiyo.record.data.d) r0).f().id) == true) goto L17;
    L19:
        if (r2 == null) goto L21;
        rf(r2);
        com.yy.base.logger.m.l("ExpressionViewModel", "Found Selected Expression " + r2 + ", prepare Resource", new Object[0]);
        return;
    L21:
        com.yy.hiyo.record.data.b r1 = k;
        r1.b(true);
        this.g.q(r1);
        com.yy.base.logger.m.l("ExpressionViewModel", "Not Found Selected Expression, reset", new Object[0]);
    }

    private final void yf(final com.yy.hiyo.record.data.h r2) {
        if (u.O() == false) goto L5;
        int r3 = hf(r2);
        this.d.q(Integer.valueOf(r3));
        return;
    L5:
        u.W(new n(this, r2));
    }

    private static final void zf(ExpressionPresenter r1, com.yy.hiyo.record.data.h r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$expression");
        r1.yf(r2);
    }

    @NotNull
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final t<com.yy.hiyo.record.data.h> m792if() {
        return this.g;
    }

    @NotNull
    public final ArrayList<com.yy.hiyo.record.data.h> jf() {
        return this.c;
    }

    @NotNull
    public final t<com.yy.hiyo.record.data.a> kf() {
        return this.b;
    }

    @NotNull
    public final ArrayList<downloader.c> lf() {
        return this.f;
    }

    @NotNull
    public final t<Integer> mf() {
        return this.d;
    }

    @NotNull
    public final String nf() {
        if ((this instanceof VideoExpressionPresenter) == false) goto L6;
        return "video";
    L6:
        if ((this instanceof PhotoExpressionPresenter) == false) goto L8;
        return "photo";
    L8:
        return "";
    }

    public final void pf() {
        com.yy.hiyo.record.data.a r0 = this.b.f();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
    L18:
        StringBuilder r2 = new StringBuilder();
        r2.append("loadExpressions Skip ");
        com.yy.hiyo.record.data.a r3 = this.b.f();
        if (r3 == null) goto L21;
        Long r4 = Long.valueOf(r3.b());
    L22:
        r2.append(r4);
        com.yy.base.logger.m.l("ExpressionViewModel", r2.toString(), new Object[0]);
        return;
    L21:
        r4 = null;
        goto L22
    L10:
        if ((!this.c.isEmpty()) == true) goto L18;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L16;
        this.b.n(new com.yy.hiyo.record.data.a(5, R.string.tips_network_error, 0, 4, null));
        return;
    L16:
        this.b.q(new com.yy.hiyo.record.data.a(6, 0, 0, 6, null));
        f.a.g(this.a, ExpressionClassify.UNRECOGNIZED, new b(this, "ExpressionViewModel_" + this.a));
        return;
    L5:
        if (r0.b() != 6) goto L7;
        r1 = true;
        goto L8
    }

    public final void tf() {
        vf(k);
    }

    public final void uf(long r11) {
        if (this.i == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("ExpressionViewModel", "restoreExpressFromDraft " + r11, new Object[0]);
        this.i = true;
        com.yy.hiyo.record.model.a r2 = com.yy.hiyo.record.model.a.a;
        int r12 = r2.b(r11);
        r2.i();
        if (r12 > 0) goto L8;
        return;
    L8:
        if (com.yy.base.utils.r.f(this.c) == false) goto L10;
    L19:
        com.yy.base.logger.m.l("ExpressionViewModel", "restoreExpressFromDraft set nextExp " + r12, new Object[0]);
        MaskIconInfo r5 = new MaskIconInfo.Builder().id(Integer.valueOf(r12)).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder().id(maskId).build()");
        this.h = new com.yy.hiyo.record.data.d(r5, 0, 0, 6, null);
        return;
    L10:
        if (this.c.size() == 1) goto L19;
        com.yy.base.logger.m.l("ExpressionViewModel", "restoreExpressFromDraft set nextExp and update " + r12, new Object[0]);
        MaskIconInfo r6 = new MaskIconInfo.Builder().id(Integer.valueOf(r12)).build();
        Intrinsics.checkNotNullExpressionValue(r6, "Builder().id(maskId).build()");
        this.h = new com.yy.hiyo.record.data.d(r6, 0, 0, 6, null);
        ArrayList r13 = new ArrayList();
        Iterator<T> r14 = this.c.iterator();
    L14:
        if (r14.hasNext() == false) goto L18;
        com.yy.hiyo.record.data.h r0 = (com.yy.hiyo.record.data.h) r14.next();
        if ((r0 instanceof com.yy.hiyo.record.data.d) == false) goto L14;
        r13.add(r0);
        goto L14
    L18:
        xf(r13);
    }

    public final void vf(@NotNull com.yy.hiyo.record.data.h r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        if (Intrinsics.c(r3, this.g.f()) == false) goto L6;
        return;
    L6:
        if (Intrinsics.c(r3, k) == false) goto L10;
        this.h = null;
        gf(r3);
        return;
    L10:
        if ((r3 instanceof com.yy.hiyo.record.data.d) == false) goto L16;
        com.yy.hiyo.record.data.d r4 = (com.yy.hiyo.record.data.d) r3;
        this.h = r4;
        if (r4.h() < 3) goto L14;
        rf(r4);
        return;
    L14:
        qf(r4);
        return;
    }
}
