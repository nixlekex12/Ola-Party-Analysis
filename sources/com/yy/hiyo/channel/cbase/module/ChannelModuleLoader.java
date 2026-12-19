package com.yy.hiyo.channel.cbase.module;

import android.os.Debug;
import android.os.SystemClock;
import android.util.SparseArray;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelModuleLoader implements b {

    @NotNull
    public static final a h = null;

    @NotNull
    private static final List<String> i = null;

    @NotNull
    private static final List<String> j = null;

    @NotNull
    private static final List<String> k = null;

    @NotNull
    private static final List<String> l = null;

    @NotNull
    private final j a;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.cbase.module.a> b;

    @NotNull
    private final SparseArray<d<?, ?>> c;

    @NotNull
    private final SparseArray<List<c<?, ?>>> d;

    @NotNull
    private final Set<f> e;
    private volatile boolean f;
    private volatile boolean g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
        List<String> r0 = r.e("com.duowan.hago.channel.fake.FakeChannelModule");
        i = r0;
        List<String> r1 = r.p(new String[]{"com.yy.hiyo.channel.plugins.radio.RadioModule", "com.yy.hiyo.channel.plugins.radio.lunmic.LoopMicModule", "com.yy.hiyo.channel.plugins.multivideo.MultiVideoModule"});
        j = r1;
        List<String> r2 = r.p(new String[]{"com.yy.hiyo.channel.plugins.chat.ChatRoomModule", "com.yy.hiyo.channel.plugins.audiopk.AudioPkModule", "com.yy.hiyo.channel.plugins.innerpk.AudioInnerPkModule", "com.yy.hiyo.channel.plugins.bocai.BoCaiModule", "com.yy.hiyo.channel.plugins.micup.MicUpModule", "com.yy.hiyo.channel.plugins.pickme.PickMeModule", "com.yy.hiyo.channel.plugins.ktv.KTVModule", "com.yy.hiyo.tools.revenue.RevenueToolsModule", "com.yy.hiyo.channel.plugins.ChannelGameModule", "com.yy.hiyo.channel.plugins.general.GeneralModule", "com.yy.hiyo.component.publicscreen.PublicScreenModule", "com.yy.hiyo.channel.plugins.teamup.TeamUpModule", "com.yy.hiyo.screencapturelive.ScreenCaptureModule", "com.yy.hiyo.channel.plugins.party3d.Party3dModule", "com.yy.hiyo.channel.plugins.cp.CpModule", "com.yy.hiyo.festival.FestivalModule", "com.yy.hiyo.plugintools.PlayToolsModule", "com.yy.hiyo.channel.plugins.family.FamilyModule", "com.yy.hiyo.channel.plugins.cloudgame.CloudGameModule"});
        k = r2;
        if (l.D() == false) goto L5;
        List<String> r3 = r.A0(r0, r2);
    L6:
        l = r3;
        return;
    L5:
        r3 = r.A0(r1, r2);
        goto L6
    }

    public ChannelModuleLoader(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        this.a = r4;
        this.b = new ArrayList();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new LinkedHashSet();
        m.l("ChannelModuleLoader", hashCode() + " init channelId: %s", new Object[]{r4.e()});
        g(AnonymousClass1.INSTANCE);
    }

    public static final /* synthetic */ j d(ChannelModuleLoader r0) {
        return r0.a;
    }

    public static final /* synthetic */ ArrayList e(ChannelModuleLoader r0) {
        return r0.b;
    }

    public static final /* synthetic */ void f(ChannelModuleLoader r0) {
        r0.p();
    }

    private final void g(final Function0<Unit> r2) {
        if (this.g == false) goto L5;
        k.w(this, new ChannelModuleLoader$checkInit$1(r2));
        return;
    L5:
        k(r2);
    }

    private final void h() {
        if (this.f == false) goto L5;
        return;
    L5:
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L7:
        if (this.f == false) goto L10;
        monitor-exit(this);
        return;
    L10:
        long r0 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L19
        Iterator<T> r2 = l.iterator();     // Catch: Throwable -> L19
    L12:
        if (r2.hasNext() == false) goto L16;
        String r3 = (String) r2.next();     // Catch: Throwable -> L19
        com.yy.hiyo.channel.cbase.module.a r6 = l(r3);     // Catch: Throwable -> L19
        m.l("ChannelModuleLoader", hashCode() + " create module %s", new Object[]{r3});     // Catch: Throwable -> L19
        if (r6 == null) goto L12;
        this.b.add(r6);     // Catch: Throwable -> L19
        goto L12
    L16:
        m.l("ChannelModuleLoader", hashCode() + " create module finish time: %d", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - r0)});     // Catch: Throwable -> L19
        this.f = true;     // Catch: Throwable -> L19
        Unit r1 = Unit.a;     // Catch: Throwable -> L19
        monitor-exit(this);
    }

    private final void k(final Function0<Unit> r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.g == false) goto L8;
        k.w(this, new ChannelModuleLoader$initLoader$1$1(r2));     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        h();     // Catch: Throwable -> L11
        k.w(this, new ChannelModuleLoader$initLoader$1$2(this, r2));     // Catch: Throwable -> L11
        Unit r3 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    private final com.yy.hiyo.channel.cbase.module.a l(String r4) {
        Object r0 = Class.forName(r4).newInstance();     // Catch: Exception -> L4
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.IChannelModule");     // Catch: Exception -> L4
        return (com.yy.hiyo.channel.cbase.module.a) r0;
    L4:
        e = move-exception;
        com.yy.appbase.b.a(r4, e);
        if (g.e() == true) goto L10;
        m.d("ChannelModuleLoader", "创建模块入口失败 clsName：" + r4, new Object[0]);
        return null;
    L10:
        throw new IllegalAccessException("创建模块入口失败 clsName：" + r4);
    }

    private final void p() {
        if (this.g == false) goto L5;
        return;
    L5:
        m.l("ChannelModuleLoader", hashCode() + " onModuleInit", new Object[0]);
        Iterator<T> r0 = this.b.iterator();
    L7:
        if (r0.hasNext() == false) goto L21;
        com.yy.hiyo.channel.cbase.module.a r2 = (com.yy.hiyo.channel.cbase.module.a) r0.next();
        long r4 = System.currentTimeMillis();
        r2.h(this, this.a);
        long r6 = System.currentTimeMillis() - r4;
        if (r6 <= 150) goto L7;
        String r3 = r2.getClass().getName() + " onModuleInit 耗时：" + r6 + ", 超过150ms，请检查，不能做耗时操作";
        if (g.e() == false) goto L20;
        if (Debug.isDebuggerConnected() == true) goto L20;
        boolean r5 = d1.g("pageautoswitch", false);
        boolean r7 = d1.g("pageautovoiceswitch", false);
        if (r5 == true) goto L7;
        if (r7 == true) goto L7;
        throw new IllegalAccessException(r3);
    L20:
        m.d("ChannelModuleLoader", r3, new Object[0]);
        goto L7
    L21:
        this.g = true;
    }

    @Override // com.yy.hiyo.channel.cbase.module.b
    public void a(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "selector");
        this.e.add(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.b
    public <PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> void b(int r5, @NotNull c<PAGE, CONTEXT> r6) {
        Intrinsics.checkNotNullParameter(r6, "creator");
        if (g.e() == false) goto L9;
        d<?, ?> r0 = this.c.get(r5);
        if (r0 == null) goto L9;
        throw new IllegalAccessException("同一个玩法(" + r5 + ")设置不同的creator last: " + r0.getClass().getName() + ", now: " + r6.getClass().getName());
    L9:
        List<c<?, ?>> r1 = this.d.get(r5);
        if (r1 != null) goto L12;
    L15:
        boolean r3 = true;
    L16:
        if (r3 == false) goto L19;
        r1 = new ArrayList();
        this.d.put(r5, r1);
    L19:
        if (r1.contains(r6) == false) goto L21;
        m.d("ChannelModuleLoader", "重复调用注册 creator: %s", new Object[]{r6});
        return;
    L21:
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yy.hiyo.channel.cbase.module.IModuleMultiPluginCreator<*, *>>");
        e0.c(r1).add(r6);
        return;
    L12:
        if (r1.isEmpty() == true) goto L15;
        r3 = false;
        goto L16
    }

    @Override // com.yy.hiyo.channel.cbase.module.b
    public <PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> void c(int r5, @NotNull d<PAGE, CONTEXT> r6) {
        Intrinsics.checkNotNullParameter(r6, "creator");
        if (g.e() == false) goto L14;
        d<?, ?> r0 = this.c.get(r5);
        if (r0 == null) goto L7;
    L8:
        StringBuilder r2 = new StringBuilder();
        r2.append("同一个玩法(");
        r2.append(r5);
        r2.append(")设置不同的creator last: ");
        if (r0 == null) goto L11;
        String r7 = r0.getClass().getName();
    L12:
        r2.append(r7);
        r2.append(", now: ");
        r2.append(r6.getClass().getName());
        throw new IllegalAccessException(r2.toString());
    L11:
        r7 = null;
        goto L12
    L7:
        if (this.d.get(r5) != null) goto L8;
    L14:
        this.c.put(r5, r6);
    }

    @Nullable
    public final AbsPlugin<?, ?> i(@NotNull j r9, @NotNull EnterParam r10, @NotNull ChannelPluginData r11, @NotNull com.yy.framework.core.m r12, @NotNull com.yy.hiyo.channel.cbase.j r13, int r14) {
        Intrinsics.checkNotNullParameter(r9, "channel");
        Intrinsics.checkNotNullParameter(r10, "enterParam");
        Intrinsics.checkNotNullParameter(r11, "pluginData");
        Intrinsics.checkNotNullParameter(r12, "env");
        Intrinsics.checkNotNullParameter(r13, "pluginCallback");
        d<?, ?> r1 = this.c.get(r11.mode);
        if (r1 != null) goto L5;
        List<c<?, ?>> r0 = this.d.get(r11.mode);
        if (r0 == null) goto L30;
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r0.iterator();
    L10:
        if (r3.hasNext() == false) goto L15;
        Object r4 = r3.next();
        if (((c) r4).b(r9) == false) goto L10;
        r2.add(r4);
        goto L10
    L15:
        if (r2.size() != 1) goto L19;
        return ((c) r2.get(0)).a(r9, r10, r11, r12, r13, r14);
    L19:
        if (r2.size() <= 1) goto L30;
        StringBuilder r5 = new StringBuilder("插件必须互斥，不能同时创建，请检查");
        Iterator r6 = r2.iterator();
    L22:
        if (r6.hasNext() == false) goto L25;
        r5.append(((c) r6.next()).getClass().getName());
        r5.append(", ");
        goto L22
    L25:
        if (g.e() == true) goto L29;
        m.d("ChannelModuleLoader", r5.toString(), new Object[0]);
        return ((c) r2.get(0)).a(r9, r10, r11, r12, r13, r14);
    L29:
        throw new IllegalAccessException(r5.toString());
    L30:
        return null;
    L5:
        return r1.a(r9, r10, r11, r12, r13, r14);
    }

    @NotNull
    public final Set<f> j() {
        return this.e;
    }

    public final void m(final boolean r8, @NotNull final ChannelDetailInfo r9, @NotNull final x r10, @NotNull final EnterParam r11) {
        Intrinsics.checkNotNullParameter(r9, "info");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r11, "enterParam");
        g(new ChannelModuleLoader$onChannelJoined$1(this, r8, r11, r9, r10));
    }

    public final void n(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        g(new ChannelModuleLoader$onChannelLeaved$1(this, r2));
    }

    public final void o(@NotNull final EnterParam r2) {
        Intrinsics.checkNotNullParameter(r2, "enterParam");
        g(new ChannelModuleLoader$onChannelPreJoin$1(this, r2));
    }

    public final void q(@NotNull final AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2, @NotNull final ChannelPluginData r3, @NotNull final ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        Intrinsics.checkNotNullParameter(r3, "pluginData");
        Intrinsics.checkNotNullParameter(r4, "beforePlugin");
        g(new ChannelModuleLoader$onPluginCreated$1(this, r3, r4, r2));
    }
}
