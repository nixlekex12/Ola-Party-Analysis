package com.yy.hiyo.videoeffect;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.EffectItemDBBean;
import com.yy.appbase.data.EffectMaskDBBean;
import com.yy.appbase.data.LocalEffectItemBDBean;
import com.yy.appbase.data.LocalEffectMaskBDBean;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ad;
import com.yy.appbase.unifyconfig.config.t0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.videoeffect.orangefilter.data.EffectCategory;
import com.yy.mediaservice.d0;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.mask.GetMasksReq;
import net.ihago.money.api.mask.GetMasksRes;
import net.ihago.money.api.mask.MaskGroupInfo;
import net.ihago.money.api.mask.MaskIconInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class m implements com.yy.hiyo.videoeffect.orangefilter.a {

    @NotNull
    public static final a A = null;

    @NotNull
    private static final m B = null;

    @NotNull
    private String a;

    @NotNull
    private List<LocalEffectItemBDBean> b;

    @NotNull
    private CopyOnWriteArrayList<LocalEffectItemBDBean> c;

    @NotNull
    private final Object d;

    @NotNull
    private List<EffectItemDBBean> f;

    @NotNull
    private final Object g;

    @NotNull
    private List<LocalEffectMaskBDBean> h;

    @NotNull
    private List<LocalEffectMaskBDBean> i;

    @NotNull
    private List<EffectMaskDBBean> j;

    @NotNull
    private AtomicInteger k;

    @NotNull
    private AtomicInteger l;

    @Nullable
    private com.yy.hiyo.videoeffect.core.b<LocalEffectMaskBDBean> m;

    @Nullable
    private com.yy.hiyo.videoeffect.core.a<LocalEffectItemBDBean> n;
    private boolean o;
    private boolean p;
    private boolean q;

    @NotNull
    private String r;

    @NotNull
    private t s;
    private int t;
    private int u;
    private boolean v;
    private boolean w;
    private boolean x;

    @NotNull
    private final Runnable y;

    @NotNull
    private final Runnable z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final com.yy.hiyo.videoeffect.orangefilter.a a() {
            return m.C();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r4, T r5) {
            EffectMaskDBBean r6 = ((LocalEffectMaskBDBean) r4).a();
            Long r0 = null;
            if (r6 == null) goto L5;
            Long r7 = Long.valueOf(r6.expireTime);
        L6:
            EffectMaskDBBean r8 = ((LocalEffectMaskBDBean) r5).a();
            if (r8 == null) goto L10;
            r0 = Long.valueOf(r8.expireTime);
        L10:
            return kotlin.comparisons.a.d(r7, r0);
        L5:
            r7 = null;
            goto L6
        }
    }

    public static final class c implements downloader.e {
        final /* synthetic */ m a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        c(m r1, String r2, int r3, String r4, String r5, String r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(@NotNull downloader.c r2) {
            Intrinsics.checkNotNullParameter(r2, "downloader");
            com.yy.base.logger.m.o();
        }

        @Override // downloader.e
        public void c(@NotNull downloader.c r1, long r2, long r4) {
            Intrinsics.checkNotNullParameter(r1, "downloader");
        }

        @Override // downloader.e
        public void d(@NotNull downloader.c r2, int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "downloader");
            Intrinsics.checkNotNullParameter(r4, "errorInfo");
            com.yy.base.logger.m.l("OrangeFilterService", "onError,[downloader, errorType:" + r3 + ", errorInfo:" + r4 + "]:", new Object[0]);
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(@NotNull downloader.c r5) {
            Intrinsics.checkNotNullParameter(r5, "downloader");
            com.yy.base.logger.m.l("OrangeFilterService", "onComplete,[path:" + r5.d() + "] ", new Object[0]);
            m.v(this.a, this.b, this.c, this.d + File.separator + this.e);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.data.j.l<LocalEffectItemBDBean> {
        final /* synthetic */ m a;

        d(m r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(m r0) {
            c(r0);
        }

        private static final void c(m r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            m.s(r1);
        }

        @Override // com.yy.appbase.data.j.l
        public void a(@Nullable ArrayList<LocalEffectItemBDBean> r5) {
            if (r5 == null) goto L13;
            ArrayList r1 = new ArrayList();
            Iterator<T> r6 = r5.iterator();
        L6:
            if (r6.hasNext() == false) goto L14;
            Object r2 = r6.next();
            if (((LocalEffectItemBDBean) r2).a() == null) goto L10;
            boolean r3 = true;
        L11:
            if (r3 == false) goto L6;
            r1.add(r2);
            goto L6
        L10:
            r3 = false;
        L14:
            if (r1 == null) goto L16;
            m.y(this.a).clear();
            m.y(this.a).addAll(r1);
        L16:
            m.x(this.a).getAndAdd(1);
            final m r7 = this.a;
            com.yy.base.taskexecutor.u.W(new n(r7));
            return;
        L13:
            r1 = null;
            goto L14
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.appbase.data.j.l<LocalEffectMaskBDBean> {
        final /* synthetic */ m a;
        final /* synthetic */ int b;

        e(m r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void b(m r0, int r1) {
            c(r0, r1);
        }

        private static final void c(m r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            m.t(r1, r2);
        }

        @Override // com.yy.appbase.data.j.l
        public void a(@Nullable ArrayList<LocalEffectMaskBDBean> r11) {
            if (r11 == null) goto L20;
            m r1 = this.a;
            if (com.yy.appbase.extension.a.a(Boolean.valueOf(!r11.isEmpty())) == false) goto L20;
            ArrayList r2 = new ArrayList();
            Iterator<T> r12 = r11.iterator();
        L8:
            if (r12.hasNext() == false) goto L19;
            Object r3 = r12.next();
            EffectMaskDBBean r4 = ((LocalEffectMaskBDBean) r3).a();
            if (r4 != null) goto L12;
        L16:
            boolean r5 = false;
        L17:
            if (r5 == false) goto L8;
            r2.add(r3);
            goto L8
        L12:
            if (r4.expireTime <= s1.k()) goto L14;
        L15:
            r5 = true;
            goto L17
        L14:
            if (r4.expireTime != (-1)) goto L16;
        L19:
            m.z(r1).clear();
            m.z(r1).addAll(r2);
        L20:
            m.A(this.a).getAndAdd(1);
            final m r13 = this.a;
            final int r0 = this.b;
            com.yy.base.taskexecutor.u.W(new o(r13, r0));
        }
    }

    public static final class f implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ m a;
        final /* synthetic */ Ref$IntRef b;
        final /* synthetic */ int c;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> d;

        f(m r1, Ref$IntRef r2, int r3, com.yy.appbase.callback.b<Boolean> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1.booleanValue(), r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r5, @Nullable String r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            com.yy.appbase.callback.b<Boolean> r0 = this.d;
            if (r0 == null) goto L5;
            r0.O1(Boolean.FALSE, new Object[0]);
        L5:
            com.yy.base.logger.m.d("OrangeFilterService", "onn fail:" + r5 + ", msg:" + r6 + ", ext:" + r7, new Object[0]);
        }

        public void a(boolean r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.l("OrangeFilterService", "checkFileVaild on success:" + r4 + ", ext:" + r5, new Object[0]);
            if (r4 == false) goto L8;
            this.a.h0(this.b.element, this.c);
            com.yy.appbase.callback.b<Boolean> r6 = this.d;
            if (r6 == null) goto L9;
            r6.O1(Boolean.TRUE, new Object[0]);
            return;
        L9:
            return;
        }
    }

    public static final class g implements com.yy.appbase.unifyconfig.e<t0> {
        final /* synthetic */ m a;

        g(m r1) {
            this.a = r1;
        }

        public void a(@Nullable t0 r3) {
            if (r3 == null) goto L5;
            com.yy.base.logger.m.l("OrangeFilterService", "prepareDefaultFilter onUpdateConfig", new Object[0]);
            m.D(this.a);
            UnifyConfig.INSTANCE.unregisterListener(BssCode.BEAUTY_FILTER, this);
            return;
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((t0) r1);
        }
    }

    @SourceDebugExtension
    public static final class h extends com.yy.hiyo.proto.callback.k<GetMasksRes> {
        final /* synthetic */ m g;
        final /* synthetic */ int h;

        h(m r1, int r2) {
            this.g = r1;
            this.h = r2;
            super("Moneyapimask.GetMasksRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetMasksRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("OrangeFilterService", "requestNewMaskListInner onError=" + r3 + ", code=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetMasksRes) r1, r2, r4);
        }

        public void x(@NotNull GetMasksRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            com.yy.base.logger.m.l("OrangeFilterService", "requestNewMaskListInner onResponse code=" + r5, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L19;
            com.yy.base.logger.m.l("OrangeFilterService", "requestNewMaskListInner onResponse " + r4.sequence + 65292 + r4.type + 65292 + r4.infos, new Object[0]);
            Integer r6 = r4.type;
            if (r6 != null) goto L8;
            return;
        L8:
            if (r6.intValue() != 4) goto L20;
            List<MaskGroupInfo> r8 = r4.infos;
            if (r8 != null) goto L12;
        L15:
            boolean r9 = true;
        L16:
            if (r9 == true) goto L21;
            m.u(this.g, r4.infos.get(0), this.h);
            return;
        L21:
            return;
        L12:
            if (r8.isEmpty() == true) goto L15;
            r9 = false;
            goto L16
        L20:
            return;
        }
    }

    static {
        A = new a(null);
        B = new m();
    }

    public m() {
        this.a = "";
        this.b = new ArrayList();
        this.c = new CopyOnWriteArrayList();
        this.d = new Object();
        this.f = new ArrayList();
        this.g = new Object();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new AtomicInteger(0);
        this.l = new AtomicInteger(0);
        this.r = "";
        this.s = t.g.a();
        this.y = new i(this);
        this.z = new j(this);
    }

    public static final /* synthetic */ AtomicInteger A(m r0) {
        return r0.l;
    }

    private static final void A0(int r1, int r2) {
        z.i().l(y.b(r1, Integer.valueOf(r2)));
    }

    public static final /* synthetic */ m C() {
        return B;
    }

    private static final void C0(m r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.S(r2);
    }

    public static final /* synthetic */ void D(m r0) {
        r0.l0();
    }

    private final void E() {
        if (this.k.get() < 2) goto L64;
        Object r0 = this.d;
        monitor-enter(r0);
        this.c.clear();     // Catch: Throwable -> L61
        Unit r1 = Unit.a;     // Catch: Throwable -> L61
        monitor-exit(r0);
        Object r2 = this.g;
        monitor-enter(r2);
        Iterator<EffectItemDBBean> r3 = this.f.iterator();     // Catch: Throwable -> L58
    L12:
        if (r3.hasNext() == false) goto L40;
        EffectItemDBBean r4 = r3.next();     // Catch: Throwable -> L58
        Iterator<T> r5 = this.b.iterator();     // Catch: Throwable -> L58
    L15:
        if (r5.hasNext() == false) goto L22;
        Object r6 = r5.next();     // Catch: Throwable -> L58
        if (r4.id != ((LocalEffectItemBDBean) r6).id) goto L19;
        boolean r7 = true;
    L20:
        if (r7 == false) goto L15;
    L23:
        LocalEffectItemBDBean r8 = (LocalEffectItemBDBean) r6;     // Catch: Throwable -> L58
        if (r8 != null) goto L33;
        LocalEffectItemBDBean r9 = new LocalEffectItemBDBean();     // Catch: Throwable -> L58
        r9.id = r4.id;     // Catch: Throwable -> L58
        r9.b(r4);     // Catch: Throwable -> L58
        Object r10 = this.d;     // Catch: Throwable -> L58
        monitor-enter(r10);     // Catch: Throwable -> L58
        this.c.add(r9);     // Catch: Throwable -> L30
    L28:
        monitor-exit(r10);     // Catch: Throwable -> L58
        goto L12
    L30:
        th = move-exception;
        throw th;     // Catch: Throwable -> L58
    L33:
        r10 = this.d;     // Catch: Throwable -> L58
        monitor-enter(r10);     // Catch: Throwable -> L58
        this.c.add(r8);     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        throw th;     // Catch: Throwable -> L58
    L19:
        r7 = false;
        goto L20
    L22:
        r6 = null;
        goto L23
    L40:
        Unit r11 = Unit.a;     // Catch: Throwable -> L58
        monitor-exit(r2);
        Object r12 = this.d;
        monitor-enter(r12);
        Iterator<LocalEffectItemBDBean> r13 = this.c.iterator();     // Catch: Throwable -> L55
    L46:
        if (r13.hasNext() == false) goto L52;
        LocalEffectItemBDBean r14 = r13.next();     // Catch: Throwable -> L55
        EffectItemDBBean r15 = r14.a();     // Catch: Throwable -> L55
        if (r15 == null) goto L46;
        if (r15.isDefault() == false) goto L46;
        Nm(r14.id);     // Catch: Throwable -> L55
        goto L46
    L52:
        Unit r16 = Unit.a;     // Catch: Throwable -> L55
        monitor-exit(r12);
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.videoeffect.c(this));
        w0(0);
        return;
    L55:
        th = move-exception;
        throw th;
    L58:
        th = move-exception;
        throw th;
    L61:
        th = move-exception;
        throw th;
    }

    private static final void H(m r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.o = true;
        com.yy.hiyo.videoeffect.core.a<LocalEffectItemBDBean> r0 = r2.n;
        if (r0 == null) goto L6;
        r0.a(r2.c, 0);
        return;
    }

    private final void J(EffectCategory r4) {
        if (r4.getIcons() == null) goto L14;
        List<EffectItemDBBean> r0 = r4.getIcons();
        Intrinsics.e(r0);
        if ((!r0.isEmpty()) == false) goto L14;
        Object r1 = this.g;
        monitor-enter(r1);
        this.f.clear();     // Catch: Throwable -> L11
        List<EffectItemDBBean> r2 = this.f;     // Catch: Throwable -> L11
        List<EffectItemDBBean> r5 = r4.getIcons();     // Catch: Throwable -> L11
        Intrinsics.e(r5);     // Catch: Throwable -> L11
        r2.addAll(r5);     // Catch: Throwable -> L11
        monitor-exit(r1);
    L11:
        th = move-exception;
        throw th;
    L14:
        this.k.getAndAdd(1);
        E();
    }

    private final void K(int r12) {
        if (this.l.get() < 2) goto L69;
        com.yy.base.logger.m.l("OrangeFilterService", "checkMaskFileDownload", new Object[0]);
        this.l.getAndSet(0);
        this.i.clear();
        final Ref$BooleanRef r1 = new Ref$BooleanRef();
        ArrayList r3 = new ArrayList();
        Iterator<EffectMaskDBBean> r4 = this.j.iterator();
    L6:
        if (r4.hasNext() == false) goto L24;
        EffectMaskDBBean r5 = r4.next();
        com.yy.base.logger.m.l("OrangeFilterService", "checkMaskFileDownload " + r5, new Object[0]);
        Iterator<T> r7 = this.h.iterator();
    L9:
        if (r7.hasNext() == false) goto L16;
        Object r8 = r7.next();
        if (r5.id != ((LocalEffectMaskBDBean) r8).id) goto L13;
        boolean r9 = true;
    L14:
        if (r9 == false) goto L9;
    L17:
        LocalEffectMaskBDBean r10 = (LocalEffectMaskBDBean) r8;
        com.yy.base.logger.m.l("OrangeFilterService", "checkMaskFileDownload localFilter " + r10, new Object[0]);
        if (r10 == null) goto L19;
        r10.b(r5);
        r10.classify = r12;
        r3.add(r10);
        goto L6
    L19:
        LocalEffectMaskBDBean r11 = new LocalEffectMaskBDBean();
        r11.id = r5.id;
        r11.b(r5);
        r11.classify = r12;
        if (this.h.size() <= 0) goto L22;
        r11.isNew = true;
        r1.element = true;
    L22:
        r3.add(r11);
        goto L6
    L13:
        r9 = false;
        goto L14
    L16:
        r8 = null;
        goto L17
    L24:
        ArrayList r13 = new ArrayList();
        Iterator r2 = r3.iterator();
    L26:
        if (r2.hasNext() == false) goto L35;
        Object r6 = r2.next();
        EffectMaskDBBean r14 = ((LocalEffectMaskBDBean) r6).a();
        if (r14 != null) goto L30;
    L32:
        boolean r15 = false;
    L33:
        if (r15 == false) goto L26;
        r13.add(r6);
        goto L26
    L30:
        if (r14.expireTime <= 0) goto L32;
        r15 = true;
        goto L33
    L35:
        List r16 = kotlin.collections.r.J0(r13, new b());
        ArrayList r17 = new ArrayList();
        Iterator r18 = r3.iterator();
    L37:
        if (r18.hasNext() == false) goto L46;
        Object r19 = r18.next();
        EffectMaskDBBean r20 = ((LocalEffectMaskBDBean) r19).a();
        if (r20 != null) goto L41;
    L43:
        boolean r21 = false;
    L44:
        if (r21 == false) goto L37;
        r17.add(r19);
        goto L37
    L41:
        if (r20.expireTime != (-1)) goto L43;
        r21 = true;
        goto L44
    L46:
        this.i.addAll(r16);
        this.i.addAll(r17);
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.videoeffect.d(this, r1));
        w0(1);
        return;
    }

    private static final void N(m r2, Ref$BooleanRef r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$hasNew");
        com.yy.hiyo.videoeffect.core.b<LocalEffectMaskBDBean> r0 = r2.m;
        if (r0 == null) goto L6;
        r0.a(r2.i, r3.element, 0);
        return;
    }

    private final void O(MaskGroupInfo r4, int r5) {
        if (r4 == null) goto L19;
        List<MaskIconInfo> r1 = r4.icons;
        if (r1 != null) goto L7;
    L10:
        boolean r2 = true;
    L11:
        if (r2 == true) goto L19;
        ArrayList r3 = new ArrayList();
        Iterator<MaskIconInfo> r6 = r4.icons.iterator();
    L14:
        if (r6.hasNext() == false) goto L18;
        EffectMaskDBBean r7 = EffectMaskDBBean.a(r6.next());
        if (r7 == null) goto L14;
        r3.add(r7);
        goto L14
    L18:
        this.j.clear();
        this.j.addAll(r3);
        goto L19
    L7:
        if (r1.isEmpty() == true) goto L10;
        r2 = false;
    L19:
        this.l.getAndAdd(1);
        K(r5);
    }

    private static final void R(LocalEffectMaskBDBean r3) {
        Intrinsics.checkNotNullParameter(r3, "$item");
        c0 r0 = ServiceManagerProxy.d();
        com.yy.appbase.data.j r1 = null;
        if (r0 == null) goto L5;
        com.yy.appbase.service.o r2 = (com.yy.appbase.service.o) r0.U(com.yy.appbase.service.o.class);
    L6:
        if (r2 == null) goto L8;
        r1 = r2.Pk(LocalEffectMaskBDBean.class);
    L8:
        if (r1 == null) goto L11;
        r1.U(r3, false);
        return;
    L11:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void S(int r14) {
        com.yy.base.logger.m.l("OrangeFilterService", "deleteFilter,[id:%" + r14 + ']', new Object[0]);     // Catch: Exception -> L26
        c0 r1 = ServiceManagerProxy.d();     // Catch: Exception -> L26
        if (r1 == null) goto L6;
        com.yy.appbase.service.o r2 = (com.yy.appbase.service.o) r1.U(com.yy.appbase.service.o.class);     // Catch: Exception -> L26
    L7:
        Intrinsics.e(r2);     // Catch: Exception -> L26
        com.yy.appbase.data.j r3 = r2.Pk(LocalEffectItemBDBean.class);     // Catch: Exception -> L26
        Iterator<T> r4 = this.c.iterator();     // Catch: Exception -> L26
    L9:
        if (r4.hasNext() == false) goto L16;
        Object r5 = r4.next();     // Catch: Exception -> L26
        if (r14 != ((LocalEffectItemBDBean) r5).id) goto L13;
        boolean r7 = true;
    L14:
        if (r7 == false) goto L9;
    L17:
        LocalEffectItemBDBean r6 = (LocalEffectItemBDBean) r5;     // Catch: Exception -> L26
        if (r6 == null) goto L36;
        String r8 = r6.unzipPath;     // Catch: Exception -> L26
        Intrinsics.checkNotNullExpressionValue(r8, "filter.unzipPath");     // Catch: Exception -> L26
        int r15 = kotlin.text.h.n0(r8, "/", 0, false, 6, null);     // Catch: Exception -> L26
        if (r15 <= 0) goto L24;
        String r9 = r6.unzipPath;     // Catch: Exception -> L26
        Intrinsics.checkNotNullExpressionValue(r9, "filter.unzipPath");     // Catch: Exception -> L26
        String r16 = r9.substring(0, r15);     // Catch: Exception -> L26
        Intrinsics.checkNotNullExpressionValue(r16, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: Exception -> L26
        if (new File(r16).isDirectory() == false) goto L24;
        w1.C(new File(r16));     // Catch: Exception -> L26
    L24:
        r6.unzipPath = null;     // Catch: Exception -> L26
        r3.U(r6, true);     // Catch: Exception -> L26
        return;
    L36:
        return;
    L13:
        r7 = false;
        goto L14
    L16:
        r5 = null;
        goto L17
    L6:
        r2 = null;
    L26:
        e = move-exception;
        e.printStackTrace();
    }

    private final void T(String r10, String r11, String r12, String r13, int r14) {
        com.yy.base.logger.m.l("OrangeFilterService", "downLoadFile,[url:" + r10 + ", fileFolder:" + r11 + ", fileName:" + r12 + ", model:" + r13 + ", id:" + r14 + "] ", new Object[0]);
        downloader.c.a r0 = new downloader.c.a(r10, r11, r12);
        r0.m(true);
        r0.n(DownloadBussinessGroup.b);
        r0.f(new c(this, r13, r14, r11, r12, r10));
        r0.a().k();
    }

    private final void W(String r5, int r6, String r7) {
        if (Intrinsics.c(r5, "filter") == false) goto L19;
        Object r0 = this.d;
        monitor-enter(r0);
        Iterator<LocalEffectItemBDBean> r1 = this.c.iterator();     // Catch: Throwable -> L15
    L8:
        if (r1.hasNext() == false) goto L12;
        LocalEffectItemBDBean r2 = r1.next();     // Catch: Throwable -> L15
        if (r2.id != r6) goto L8;
        r2.zipPath = r7;     // Catch: Throwable -> L15
        u0(r5, r6, r7);     // Catch: Throwable -> L15
        goto L8
    L12:
        Unit r8 = Unit.a;     // Catch: Throwable -> L15
        monitor-exit(r0);
        return;
    L15:
        th = move-exception;
        throw th;
    L19:
        if (Intrinsics.c(r5, "mask") == false) goto L26;
        Iterator<LocalEffectMaskBDBean> r3 = this.i.iterator();
    L22:
        if (r3.hasNext() == false) goto L40;
        LocalEffectMaskBDBean r4 = r3.next();
        if (r4.id != r6) goto L22;
        r4.zipPath = r7;
        u0(r5, r6, r7);
        goto L22
    L40:
        return;
    }

    private final String X(String r3) {
        String r4 = com.yy.base.utils.filestorage.b.l().p() + File.separator + r3;
        if (new File(r4).exists() == true) goto L5;
    L6:
        new File(r4).mkdirs();
    L7:
        return r4;
    L5:
        if (new File(r4).isDirectory() == true) goto L7;
        goto L6
    }

    private final void Y(final int r2, final int r3) {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.videoeffect.g(r2, this, r3));
    }

    private final String Yn() {
        if (TextUtils.isEmpty(this.a) == true) goto L7;
        return this.a;
    L7:
        if (com.yy.base.g.f == true) goto L9;
    L12:
        String r0 = ((com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class)).Yn();
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IVideoPlaySer…          .textureSupport");
        this.a = r0;
        return r0;
    L9:
        if (TextUtils.isEmpty("") == true) goto L12;
        this.a = "";
        return "";
    }

    private static final void Z(int r2, m r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        com.yy.appbase.service.o r1 = (com.yy.appbase.service.o) r0.U(com.yy.appbase.service.o.class);
    L6:
        Intrinsics.e(r1);
        com.yy.appbase.data.j r5 = r1.Pk(LocalEffectItemBDBean.class);
        if (r2 != 0) goto L11;
        if (r5 != null) goto L10;
        return;
    L10:
        r5.F(new d(r3));
        return;
    L11:
        com.yy.appbase.data.j r6 = r1.Pk(LocalEffectMaskBDBean.class);
        if (r6 != null) goto L14;
        return;
    L14:
        r6.F(new e(r3, r4));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void b(int r0, int r1) {
        A0(r0, r1);
    }

    public static /* synthetic */ void c(int r0, m r1) {
        x0(r0, r1);
    }

    public static /* synthetic */ void d(int r0, m r1, int r2) {
        Z(r0, r1, r2);
    }

    private final void d0() {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.videoeffect.b(this));
    }

    public static /* synthetic */ void e(m r0) {
        n0(r0);
    }

    public static /* synthetic */ void f(m r0, Ref$BooleanRef r1) {
        N(r0, r1);
    }

    private static final void g0(m r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.BEAUTY_FILTER);
        if (r0 == null) goto L5;
        String r1 = r0.mConfigContent;
    L7:
        if (r1 != null) goto L9;
    L12:
        boolean r3 = true;
    L14:
        if (r3 == false) goto L25;
        com.yy.base.logger.m.d("OrangeFilterService", "滤镜列表为空，请查看ibigboss 是否配置了了滤镜列表，key:beauty_filter", new Object[0]);
        return;
    L25:
    L22:
        e = move-exception;
        com.yy.base.logger.m.c("OrangeFilterService", "FilterList parse", e, new Object[0]);
        return;
    L17:
        if (com.yy.base.utils.g.e() == false) goto L19;
        com.yy.base.logger.m.l("OrangeFilterService", "getFilterListFromUnifyConfig:" + r1, new Object[0]);     // Catch: Exception -> L22
    L20:
        EffectCategory r2 = (EffectCategory) com.yy.base.utils.json.a.j(r1, EffectCategory.class);     // Catch: Exception -> L22
        Intrinsics.checkNotNullExpressionValue(r2, "filterData");     // Catch: Exception -> L22
        r6.J(r2);     // Catch: Exception -> L22
        return;
    L19:
        com.yy.base.logger.m.l("OrangeFilterService", "getFilterListFromUnifyConfig:%d", new Object[]{Integer.valueOf(r1.length())});     // Catch: Exception -> L22
        goto L20
    L9:
        if (r1.length() == 0) goto L12;
        r3 = false;
        goto L14
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void h(m r0, int r1) {
        C0(r0, r1);
    }

    public static /* synthetic */ void i(String r0, int r1, String r2, m r3) {
        v0(r0, r1, r2, r3);
    }

    private final void i0(int r2) {
        w0(0);
        z0(0, r2);
    }

    private final void k0(int r2) {
        w0(1);
        z0(1, r2);
    }

    public static /* synthetic */ void l(m r0) {
        q0(r0);
    }

    private final void l0() {
        d0();
        Y(0, -1);
    }

    private final void m0(int r4) {
        GetMasksReq.Builder r0 = new GetMasksReq.Builder().sequence(Long.valueOf(System.nanoTime())).request_version("").type(4).uid(Long.valueOf(com.yy.appbase.account.b.n())).texture_support(Yn()).version(CommonHttpHeader.getHagoAppVerStr()).os("2").categoryId("0");
        String r1 = Build.MODEL;
        GetMasksReq r2 = r0.machine(r1).model(r1).classify(Integer.valueOf(r4)).build();
        com.yy.hiyo.proto.r.o().M(r2, new h(this, r4));
    }

    public static /* synthetic */ void n(m r0) {
        g0(r0);
    }

    private static final void n0(m r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.p == false) goto L5;
        String r4 = String.valueOf(r3.t);
    L6:
        com.yy.yylite.commonbase.hiido.i.I("live/beautyIntensity", 0, r4);
        return;
    L5:
        r4 = "0";
        goto L6
    }

    public static /* synthetic */ void p(m r0) {
        H(r0);
    }

    public static /* synthetic */ void q(LocalEffectMaskBDBean r0) {
        R(r0);
    }

    private static final void q0(m r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.q == false) goto L5;
        String r4 = String.valueOf(r3.u);
    L6:
        com.yy.yylite.commonbase.hiido.i.I("live/bigeyethinface", 0, r4);
        return;
    L5:
        r4 = "0";
        goto L6
    }

    public static final /* synthetic */ void s(m r0) {
        r0.E();
    }

    public static final /* synthetic */ void t(m r0, int r1) {
        r0.K(r1);
    }

    public static final /* synthetic */ void u(m r0, MaskGroupInfo r1, int r2) {
        r0.O(r1, r2);
    }

    private final void u0(final String r2, final int r3, final String r4) {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.videoeffect.f(r2, r3, r4, this));
    }

    public static final /* synthetic */ void v(m r0, String r1, int r2, String r3) {
        r0.W(r1, r2, r3);
    }

    private static final void v0(String r7, int r8, String r9, m r10) {
        Intrinsics.checkNotNullParameter(r7, "$model");
        Intrinsics.checkNotNullParameter(r9, "$path");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        com.yy.base.logger.m.l("OrangeFilterService", "unzipFile,[model:" + r7 + ", id:" + r8 + ", path:" + r9 + "]:", new Object[0]);
        StringBuilder r0 = new StringBuilder();
        StringBuilder r1 = new StringBuilder();
        r1.append(r7);
        r1.append('1');
        r0.append(r10.X(r1.toString()));
        r0.append(File.separator);
        r0.append(r8);
        String r2 = r0.toString();
        if (w1.K0(r9, r2, true) == true) goto L5;
        com.yy.base.logger.m.l("OrangeFilterService", "unzipFile failed,[model:" + r7 + ", id:" + r8 + ", path:" + r9 + "]:", new Object[0]);
        return;
    L5:
        if (Intrinsics.c(r7, "filter") == false) goto L21;
        Object r3 = r10.d;
        monitor-enter(r3);
        Iterator<LocalEffectItemBDBean> r4 = r10.c.iterator();     // Catch: Throwable -> L17
    L10:
        if (r4.hasNext() == false) goto L14;
        LocalEffectItemBDBean r5 = r4.next();     // Catch: Throwable -> L17
        if (r5.id != r8) goto L10;
        r5.unzipPath = r2;     // Catch: Throwable -> L17
        r5.effectPath = r2;     // Catch: Throwable -> L17
        r10.i0(r8);     // Catch: Throwable -> L17
        com.yy.base.logger.m.l("OrangeFilterService", "unzipFilterFile success,[model:" + r7 + ", id:" + r8 + ", path:" + r9 + " unzipPath:" + r2 + "]:", new Object[0]);     // Catch: Throwable -> L17
        goto L10
    L14:
        Unit r11 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(r3);
        return;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (Intrinsics.c(r7, "mask") == false) goto L42;
        Iterator<LocalEffectMaskBDBean> r6 = r10.i.iterator();
    L24:
        if (r6.hasNext() == false) goto L44;
        LocalEffectMaskBDBean r12 = r6.next();
        if (r12.id != r8) goto L24;
        r12.unzipPath = r2;
        r12.effectPath = r2;
        r10.k0(r8);
        com.yy.base.logger.m.l("OrangeFilterService", "unzipMaskFile success,[model:" + r7 + ", id:" + r8 + ", path:" + r9 + " unzipPath:" + r2 + "]:", new Object[0]);
        goto L24
    L44:
        return;
    }

    private final void w0(final int r2) {
        com.yy.base.taskexecutor.u.q(new l(r2, this));
    }

    public static final /* synthetic */ AtomicInteger x(m r0) {
        return r0.k;
    }

    private static final void x0(int r3, m r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.appbase.service.o r2 = null;
        if (r3 != 0) goto L12;
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L7;
        r2 = (com.yy.appbase.service.o) r5.U(com.yy.appbase.service.o.class);
    L7:
        Intrinsics.e(r2);
        com.yy.appbase.data.j r6 = r2.Pk(LocalEffectItemBDBean.class);
        if (r6 == null) goto L10;
        r6.w();
    L10:
        if (r6 == null) goto L20;
        Collection r7 = r4.c;
    L18:
        r6.V(r7, true);
        return;
    L20:
        return;
    L12:
        c0 r8 = ServiceManagerProxy.d();
        if (r8 == null) goto L15;
        r2 = (com.yy.appbase.service.o) r8.U(com.yy.appbase.service.o.class);
    L15:
        Intrinsics.e(r2);
        r6 = r2.Pk(LocalEffectMaskBDBean.class);
        if (r6 == null) goto L21;
        r7 = r4.i;
        goto L18
    }

    public static final /* synthetic */ List y(m r0) {
        return r0.b;
    }

    public static final /* synthetic */ List z(m r0) {
        return r0.h;
    }

    private final void z0(int r2, final int r3) {
        if (r2 != 0) goto L4;
        final int r4 = com.yy.hiyo.videoeffect.core.c.a.b();
    L6:
        if (com.yy.base.taskexecutor.u.O() == false) goto L8;
        z.i().l(y.b(r4, Integer.valueOf(r3)));
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new k(r4, r3));
        return;
    L4:
        r4 = com.yy.hiyo.videoeffect.core.c.a.c();
        goto L6
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void Dp(int r20) {
        float r3 = r20 / 100.0f;
        if (r3 <= 1.0E-5f) goto L5;
        boolean r5 = true;
    L6:
        this.q = r5;
        this.u = r20;
        if (r5 == false) goto L12;
        com.yy.hiyo.voice.base.bean.g r1 = new com.yy.hiyo.voice.base.bean.g(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 1023, null);
        r1.j(this.r);
        r1.k(r3);
        d0 r2 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r2 == null) goto L11;
        r2.LH(r1);
    L11:
        com.yy.base.logger.m.l("OrangeFilterService", "setBigEyeThinFaceIntensity,[value:" + r3 + ']', new Object[0]);
    L15:
        com.yy.base.taskexecutor.u.Y(this.z);
        com.yy.base.taskexecutor.u.X(this.z, 1000);
        return;
    L12:
        r1 = new com.yy.hiyo.voice.base.bean.g(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 1023, null);
        r1.k(0.0f);
        d0 r4 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r4 == null) goto L15;
        r4.LH(r1);
        goto L15
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    @NotNull
    public String ED(@Nullable String r9) {
        if (r9 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L27;
        File r3 = new File(r9);
        if (r3.exists() == false) goto L34;
        String[] r10 = r3.list();
        if (r10 == null) goto L35;
        int r4 = r10.length;
        int r5 = 0;
    L15:
        if (r5 >= r4) goto L36;
        String r6 = r10[r5];
        if (r6 == null) goto L26;
        if (r6.length() <= 0) goto L21;
        boolean r7 = true;
    L22:
        if (r7 == false) goto L26;
        if (kotlin.text.h.y(r6, ".filter", false, 2, null) == false) goto L26;
        return r6;
    L21:
        r7 = false;
    L26:
        r5 = r5 + 1;
        goto L15
    L36:
        return "";
    L35:
        return "";
    L34:
        return "";
    L27:
        return "";
    L5:
        if (r9.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void J4() {
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void Nm(int r9) {
        Iterator<T> r0 = this.c.iterator();
    L3:
        boolean r2 = true;
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (r9 != ((LocalEffectItemBDBean) r1).id) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L3;
    L12:
        LocalEffectItemBDBean r3 = (LocalEffectItemBDBean) r1;
        if (r3 == null) goto L22;
        String r10 = r3.effectPath;
        if (r10 != null) goto L17;
    L20:
        if (r2 == false) goto L29;
        String r5 = r3.a().url;
        Intrinsics.checkNotNullExpressionValue(r5, "filter.item.url");
        T(r5, X("filter"), r3.id + ".zip", "filter", r3.id);
        return;
    L29:
        return;
    L17:
        if (r10.length() == 0) goto L20;
        r2 = false;
        goto L20
    L22:
        com.yy.base.logger.m.l("OrangeFilterService", "downLoadFilter,[id:" + r9 + "]  no exist", new Object[0]);
        return;
    L8:
        r4 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void Ov(@NotNull com.yy.hiyo.videoeffect.core.a<LocalEffectItemBDBean> r5) {
        Intrinsics.checkNotNullParameter(r5, "listCallback");
        com.yy.base.logger.m.l("OrangeFilterService", "requestFilterList", new Object[0]);
        if (this.o == false) goto L5;
        r5.a(this.c, 0);
        return;
    L5:
        this.n = r5;
        d0();
        Y(0, -1);
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    @NotNull
    public String RB() {
        return this.r;
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void UF() {
        g r0 = new g(this);
        UnifyConfig.INSTANCE.registerListener(BssCode.BEAUTY_FILTER, r0);
        com.yy.base.logger.m.l("OrangeFilterService", "prepareDefaultFilter", new Object[0]);
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void Vk(int r7, @Nullable com.yy.appbase.callback.b<Boolean> r8) {
        int r0 = d1.l("OF_DEVICE_LEVEL", -1);
        if (r0 < 0) goto L5;
        int r1 = r0;
    L6:
        Ref$IntRef r2 = new Ref$IntRef();
        r2.element = 2;
        if (r1 != 0) goto L9;
        r2.element = 0;
    L15:
        this.s.fq(new f(this, r2, r1, r8));
        com.yy.base.logger.m.l("OrangeFilterService", "initService performance:" + r2.element + " settingLevel:" + r0 + " configLevel:" + r7, new Object[0]);
        return;
    L9:
        if (r1 == 1) goto L13;
        if (r1 != 2) goto L15;
        r2.element = 2;
        goto L15
    L13:
        r2.element = 1;
        goto L15
    L5:
        r1 = r7;
        goto L6
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    @Nullable
    public LocalEffectItemBDBean Z6() {
        if (this.o == false) goto L21;
        Object r0 = this.d;
        monitor-enter(r0);
        Iterator<LocalEffectItemBDBean> r1 = this.c.iterator();     // Catch: Throwable -> L18
    L8:
        if (r1.hasNext() == false) goto L15;
        LocalEffectItemBDBean r2 = r1.next();     // Catch: Throwable -> L18
        EffectItemDBBean r3 = r2.a();     // Catch: Throwable -> L18
        if (r3 == null) goto L8;
        if (r3.isDefault() == false) goto L8;
        monitor-exit(r0);
        return r2;
    L15:
        Unit r4 = Unit.a;     // Catch: Throwable -> L18
        monitor-exit(r0);
        return null;
    L18:
        th = move-exception;
        throw th;
    L21:
        return null;
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void cH(int r9) {
        Iterator<T> r0 = this.i.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (r9 != ((LocalEffectMaskBDBean) r1).id) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L4;
    L12:
        LocalEffectMaskBDBean r2 = (LocalEffectMaskBDBean) r1;
        if (r2 != null) goto L15;
    L17:
        com.yy.base.logger.m.l("OrangeFilterService", "downLoadMask,[id:" + r9 + "]  no exist", new Object[0]);
        return;
    L15:
        if (r2.a() == null) goto L17;
        String r4 = r2.a().url;
        Intrinsics.checkNotNullExpressionValue(r4, "mask.item.url");
        T(r4, X("mask"), r2.id + ".zip", "mask", r2.id);
        return;
    L8:
        r3 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void dl(int r6, @Nullable com.yy.appbase.callback.b<Boolean> r7) {
        Iterator<T> r0 = this.i.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (r6 != ((LocalEffectMaskBDBean) r1).id) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L4;
    L12:
        LocalEffectMaskBDBean r2 = (LocalEffectMaskBDBean) r1;
        if (r2 == null) goto L22;
        this.x = true;
        com.yy.base.logger.m.l("OrangeFilterService", "useMask,[id:" + r6 + "]  path:" + r2.unzipPath + ' ', new Object[0]);
        if (com.yy.base.utils.r.e(r2.unzipPath) == false) goto L17;
    L19:
        com.yy.base.logger.m.l("OrangeFilterService", "useMask,isn`t exist,path is " + r2.unzipPath, new Object[0]);
        if (com.yy.base.g.f == false) goto L30;
        ToastUtils.q(com.yy.base.g.b, "面具文件不存在，请检查配置", 0);
        return;
    L30:
        return;
    L17:
        if (new File(r2.unzipPath).exists() == false) goto L19;
        d0 r3 = (d0) ServiceManagerProxy.getService(d0.class);
        com.yy.hiyo.voice.base.bean.c.a r5 = com.yy.hiyo.voice.base.bean.c.g;
        String r8 = String.valueOf(r6);
        String r9 = r2.unzipPath;
        Intrinsics.checkNotNullExpressionValue(r9, "mask.unzipPath");
        r3.Ve(r5.a(r8, r9), r7);
        return;
    L22:
        com.yy.base.logger.m.l("OrangeFilterService", "useMask error can`t no find,[id:" + r6 + "] ", new Object[0]);
        this.x = false;
        return;
    L8:
        r4 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void fd(int r19) {
        float r3 = r19 / 100.0f;
        if (r3 <= 1.0E-5f) goto L5;
        boolean r5 = true;
    L6:
        this.p = r5;
        this.t = r19;
        if (r5 == true) goto L9;
        com.yy.hiyo.voice.base.bean.g r1 = new com.yy.hiyo.voice.base.bean.g(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 1023, null);
        r1.h(0.0f);
        d0 r2 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r2 == null) goto L18;
        r2.LH(r1);
    L18:
        com.yy.base.taskexecutor.u.Y(this.y);
        com.yy.base.taskexecutor.u.X(this.y, 1000);
        return;
    L9:
        if (this.v == true) goto L11;
        J4();
    L11:
        com.yy.hiyo.voice.base.bean.g r4 = new com.yy.hiyo.voice.base.bean.g(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 1023, null);
        r4.j(this.r);
        r4.h(r3);
        d0 r6 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r6 == null) goto L14;
        r6.LH(r4);
    L14:
        com.yy.base.logger.m.l("OrangeFilterService", "setBeautyIntensity,[value:" + r3 + ']', new Object[0]);
        goto L18
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void gB(int r4, @NotNull com.yy.hiyo.videoeffect.core.b<LocalEffectMaskBDBean> r5) {
        Intrinsics.checkNotNullParameter(r5, "listCallback");
        com.yy.base.logger.m.l("OrangeFilterService", "requestNewMaskList", new Object[0]);
        this.m = r5;
        m0(r4);
        Y(1, r4);
    }

    public final void h0(int r3, int r4) {
        com.yy.base.logger.m.l("OrangeFilterService", "initVenus deviceLevel:" + r3 + " reallyLevel:" + r4 + ' ', new Object[0]);
        com.yy.hiyo.voice.base.bean.h r0 = new com.yy.hiyo.voice.base.bean.h(r3, this.s.G4(), Boolean.valueOf(ad.b.a()));
        d0 r5 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r5 == null) goto L6;
        r5.hL(r0);
        return;
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void jI() {
        this.r = "";
        com.yy.hiyo.voice.base.bean.g r0 = new com.yy.hiyo.voice.base.bean.g(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 1023, null);
        r0.j(this.r);
        d0 r1 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r1 == null) goto L6;
        r1.LH(r0);
        return;
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void jM() {
        com.yy.base.logger.m.l("OrangeFilterService", "destroyService", new Object[0]);
        t0();
        d0 r1 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r1 == null) goto L5;
        r1.ld();
    L5:
        this.n = null;
        this.m = null;
        this.v = false;
        this.w = false;
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void ln(int r15) {
        com.yy.base.logger.m.l("OrangeFilterService", "setFilterIntensity,[intensity:" + r15 + "] ", new Object[0]);
        com.yy.hiyo.voice.base.bean.g r13 = new com.yy.hiyo.voice.base.bean.g(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 1023, null);
        r13.i(((float) r15) / 100.0f);
        d0 r16 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r16 == null) goto L6;
        r16.LH(r13);
        return;
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void pO(@NotNull String r18) {
        Intrinsics.checkNotNullParameter(r18, "filePath");
        com.yy.base.logger.m.l("OrangeFilterService", "useFilter, filePath:" + r18, new Object[0]);
        this.r = r18;
        if (new File(this.r).exists() == false) goto L8;
        com.yy.hiyo.voice.base.bean.g r1 = new com.yy.hiyo.voice.base.bean.g(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 1023, null);
        r1.j(this.r);
        d0 r2 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r2 == null) goto L11;
        r2.LH(r1);
        return;
    L11:
        return;
    L8:
        if (com.yy.base.g.f == false) goto L13;
        ToastUtils.q(com.yy.base.g.b, "滤镜文件不存在，请检查配置，压缩zip名称和 name 字段要一致", 0);
        return;
    }

    public void t0() {
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void tH(int r5) {
        Iterator<LocalEffectMaskBDBean> r0 = this.i.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        final LocalEffectMaskBDBean r1 = r0.next();
        if (r1.id != r5) goto L4;
        com.yy.base.logger.m.l("OrangeFilterService", "clickMask new id = " + r5, new Object[0]);
        r1.isNew = false;
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.videoeffect.h(r1));
        return;
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void uF(int r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        com.yy.base.logger.m.l("OrangeFilterService", "closeMask", new Object[0]);
        ((d0) ServiceManagerProxy.getService(d0.class)).Ve(com.yy.hiyo.voice.base.bean.c.g.a(String.valueOf(r4), ""), r5);
    }

    @Override // com.yy.hiyo.videoeffect.orangefilter.a
    public void y9(final int r19) {
        Iterator<T> r2 = this.c.iterator();
    L4:
        if (r2.hasNext() == false) goto L11;
        Object r3 = r2.next();
        if (r19 != ((LocalEffectItemBDBean) r3).id) goto L8;
        boolean r5 = true;
    L9:
        if (r5 == false) goto L4;
    L12:
        LocalEffectItemBDBean r4 = (LocalEffectItemBDBean) r3;
        if (r4 == null) goto L22;
        String r6 = r4.unzipPath + '/' + ED(r4.unzipPath);
        com.yy.base.logger.m.l("OrangeFilterService", "useFilter,[id:" + r19 + "] path:" + r6, new Object[0]);
        this.r = r6;
        if (new File(this.r).exists() == false) goto L19;
        com.yy.hiyo.voice.base.bean.g r1 = new com.yy.hiyo.voice.base.bean.g(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 1023, null);
        r1.j(this.r);
        d0 r7 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r7 == null) goto L29;
        r7.LH(r1);
        return;
    L29:
        return;
    L19:
        com.yy.base.logger.m.l("OrangeFilterService", "useFilter,filter id:" + r19 + " isn`t exist,path is " + this.r, new Object[0]);
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.videoeffect.e(this, r19));
        if (com.yy.base.g.f == false) goto L31;
        ToastUtils.q(com.yy.base.g.b, "滤镜文件不存在，请检查配置，压缩zip名称和 name 字段要一致", 0);
        return;
    L31:
        return;
    L22:
        com.yy.base.logger.m.l("OrangeFilterService", "useFilter error can`t no find,[id:" + r19 + "] ", new Object[0]);
        return;
    L8:
        r5 = false;
        goto L9
    L11:
        r3 = null;
        goto L12
    }
}
