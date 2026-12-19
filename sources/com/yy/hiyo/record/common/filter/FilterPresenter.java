package com.yy.hiyo.record.common.filter;

import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.sticker.StickerData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FilterPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final t<com.yy.hiyo.record.data.a> a;

    @NotNull
    private final ArrayList<com.yy.hiyo.record.data.h> b;

    @NotNull
    private final t<com.yy.hiyo.record.data.h> c;

    @NotNull
    private final t<Integer> d;

    @NotNull
    private final t<Integer> f;

    @Nullable
    private com.yy.hiyo.record.data.f g;

    @NotNull
    private final com.yy.hiyo.record.data.b h;
    private long i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.sticker.c {
        final /* synthetic */ FilterPresenter a;

        b(FilterPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.sticker.c
        public void a(int r9) {
            m.l("FilterPresenter", "Load Filter Failed " + r9, new Object[0]);
            this.a.ff().q(new com.yy.hiyo.record.data.a(5, R.string.tips_loading_fail, 0, 4, null));
        }

        @Override // com.yy.hiyo.sticker.c
        public void b(@NotNull List<StickerData> r10) {
            Intrinsics.checkNotNullParameter(r10, "dataList");
            m.l("FilterPresenter", "Load Filter success? " + r10.size(), new Object[0]);
            if (r10.isEmpty() == false) goto L7;
            this.a.ef().clear();
            t<com.yy.hiyo.record.data.a> r11 = this.a.ff();
            com.yy.hiyo.record.data.a r7 = new com.yy.hiyo.record.data.a(5, R.string.content_empty_tips, 0, 4, null);
        L5:
            r11.q(r7);
            return;
        L7:
            this.a.ef().clear();
            this.a.ef().add(this.a.cf());
            com.yy.hiyo.record.data.h r0 = this.a.bf().f();
            FilterPresenter r2 = this.a;
            Iterator<T> r12 = r10.iterator();
            boolean r3 = false;
        L9:
            if (r12.hasNext() == false) goto L25;
            StickerData r4 = (StickerData) r12.next();
            com.yy.hiyo.record.data.f r6 = new com.yy.hiyo.record.data.f(r4, null, 2, null);
            if ((r0 instanceof com.yy.hiyo.record.data.f) == true) goto L13;
        L14:
            com.yy.hiyo.record.data.f r8 = r2.hf();
            if (r8 == null) goto L21;
            StickerData r9 = r8.e();
            if (r9 == null) goto L21;
            if (r9.getId() != r4.getId()) goto L21;
            boolean r5 = true;
        L22:
            if (r5 == false) goto L24;
        L23:
            r2.sf(r6);
            r3 = true;
        L24:
            r2.ef().add(r6);
        L21:
            r5 = false;
            goto L22
        L13:
            if (((com.yy.hiyo.record.data.f) r0).e().getId() == r4.getId()) goto L23;
        L25:
            FilterPresenter r13 = this.a;
            if (r3 == false) goto L28;
            com.yy.hiyo.record.data.f r1 = r13.hf();
            Intrinsics.e(r1);
            FilterPresenter.Ze(r13, r1);
        L29:
            r11 = this.a.ff();
            r7 = new com.yy.hiyo.record.data.a(4, 0, 0, 6, null);
            goto L5
        L28:
            r13.bf().q(this.a.cf());
            this.a.cf().b(true);
            goto L29
        }
    }

    public static final class c implements com.yy.hiyo.sticker.d {
        final /* synthetic */ com.yy.hiyo.record.data.f a;
        final /* synthetic */ FilterPresenter b;

        c(com.yy.hiyo.record.data.f r1, FilterPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.sticker.d
        public void a() {
            m.l("FilterPresenter", "getFilter Failed", new Object[0]);
        }

        @Override // com.yy.hiyo.sticker.d
        public void success(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "path");
            this.a.f(r3);
            if (Intrinsics.c(this.a, this.b.hf()) == false) goto L5;
            FilterPresenter.Ye(this.b, this.a);
            this.b.sf(null);
        L5:
            m.l("FilterPresenter", "getFilter Success " + r3 + ' ' + this.a.e().getId(), new Object[0]);
        }
    }

    static {
        j = new a(null);
    }

    public FilterPresenter() {
        t<com.yy.hiyo.record.data.a> r0 = new t();
        this.a = r0;
        this.b = new ArrayList();
        t<com.yy.hiyo.record.data.h> r1 = new t();
        this.c = r1;
        this.d = new t();
        t<Integer> r2 = new t();
        this.f = r2;
        com.yy.hiyo.record.data.b r3 = new com.yy.hiyo.record.data.b();
        this.h = r3;
        this.i = 2;
        r0.q(new com.yy.hiyo.record.data.a(0, 0, 0, 6, null));
        r1.q(r3);
        r2.q(100);
    }

    public static /* synthetic */ void Xe(FilterPresenter r0, com.yy.hiyo.record.data.h r1) {
        lf(r0, r1);
    }

    public static final /* synthetic */ void Ye(FilterPresenter r0, com.yy.hiyo.record.data.h r1) {
        r0.mf(r1);
    }

    public static final /* synthetic */ void Ze(FilterPresenter r0, com.yy.hiyo.record.data.f r1) {
        r0.nf(r1);
    }

    private final int af(com.yy.hiyo.record.data.h r5) {
        Iterator<T> r0 = this.b.iterator();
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

    private final void kf(final com.yy.hiyo.record.data.h r2) {
        if (u.O() == false) goto L5;
        int r3 = af(r2);
        this.d.q(Integer.valueOf(r3));
        return;
    L5:
        u.W(new j(this, r2));
    }

    private static final void lf(FilterPresenter r1, com.yy.hiyo.record.data.h r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$item");
        r1.kf(r2);
    }

    private final void mf(com.yy.hiyo.record.data.h r3) {
        com.yy.hiyo.record.data.h r0 = this.c.f();
        if (r0 == null) goto L5;
        r0.b(false);
        kf(r0);
    L5:
        r3.b(true);
        kf(r3);
        this.c.q(r3);
    }

    private final void nf(com.yy.hiyo.record.data.f r4) {
        ((com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class)).gq(r4.e().getId(), new c(r4, this));
    }

    @NotNull
    public final t<com.yy.hiyo.record.data.h> bf() {
        return this.c;
    }

    @NotNull
    public final com.yy.hiyo.record.data.b cf() {
        return this.h;
    }

    @NotNull
    public final t<Integer> df() {
        return this.f;
    }

    @NotNull
    public final ArrayList<com.yy.hiyo.record.data.h> ef() {
        return this.b;
    }

    @NotNull
    public final t<com.yy.hiyo.record.data.a> ff() {
        return this.a;
    }

    public final long gf() {
        return this.i;
    }

    @Nullable
    public final com.yy.hiyo.record.data.f hf() {
        return this.g;
    }

    @NotNull
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final t<Integer> m793if() {
        return this.d;
    }

    public final void jf() {
        com.yy.hiyo.record.data.a r0 = this.a.f();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L9;
        return;
    L9:
        this.a.q(new com.yy.hiyo.record.data.a(6, 0, 0, 6, null));
        ((com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class)).v6(new b(this));
        return;
    L5:
        if (r0.b() != 6) goto L7;
        r1 = true;
        goto L7
    }

    public final void pf() {
        qf(this.h);
    }

    public final void qf(@NotNull com.yy.hiyo.record.data.h r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        if (Intrinsics.c(r2, this.h) == false) goto L5;
    L8:
        mf(this.h);
        this.g = null;
        return;
    L5:
        if ((r2 instanceof com.yy.hiyo.record.data.f) == false) goto L8;
        com.yy.hiyo.record.data.f r3 = (com.yy.hiyo.record.data.f) r2;
        this.g = r3;
        nf(r3);
    }

    public final void rf(long r1) {
        this.i = r1;
    }

    public final void sf(@Nullable com.yy.hiyo.record.data.f r1) {
        this.g = r1;
    }

    public final void tf(int r2) {
        this.f.q(Integer.valueOf(r2));
    }
}
