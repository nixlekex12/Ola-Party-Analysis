package com.yy.hiyo.channel.plugins.multivideo;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.x7;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.module.recommend.base.bean.f0;
import com.yy.hiyo.channel.plugins.multivideo.business.bottom.MultiVideoBottomPresenter;
import com.yy.hiyo.channel.plugins.multivideo.view.MultiVideoView;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import com.yy.hiyo.voice.base.mediav1.bean.StreamSubType;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.Notify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiVideoWatchPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.framework.core.t {

    @NotNull
    public static final a C = null;

    @NotNull
    private final MultiVideoWatchPresenter$statusListener$1 A;

    @NotNull
    private final com.yy.hiyo.channel.base.service.y.g B;
    private boolean h;
    private volatile boolean i;

    @Nullable
    private Bitmap j;

    @Nullable
    private com.yy.hiyo.voice.base.channelvoice.d k;

    @NotNull
    private final CopyOnWriteArrayList<com.yy.hiyo.voice.base.channelvoice.g> l;

    @NotNull
    private final List<com.yy.hiyo.voice.base.bean.i> m;
    private long n;
    private int o;

    @NotNull
    private s p;
    private boolean q;

    @Nullable
    private volatile MultiVideoView r;

    @Nullable
    private List<com.yy.hiyo.voice.base.bean.d> s;
    private final Map<Long, com.yy.hiyo.voice.base.bean.d> t;
    private final Map<Long, com.yy.hiyo.voice.base.bean.d> u;
    private boolean v;
    private boolean w;

    @NotNull
    private final f x;

    @NotNull
    private final e y;

    @NotNull
    private final d z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements View.OnLayoutChangeListener {
        final /* synthetic */ MultiVideoWatchPresenter a;

        b(MultiVideoWatchPresenter r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(@Nullable View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            int r10 = r9 - r7;
            int r11 = r4 - r2;
            int r12 = r5 - r3;
            if ((r8 - r6) != r11) goto L6;
            if (r10 != r12) goto L6;
            return;
        L6:
            if (MultiVideoWatchPresenter.uf(this.a) == true) goto L8;
            return;
        L8:
            if (MultiVideoWatchPresenter.tf(this.a) == null) goto L21;
            boolean r13 = false;
            com.yy.base.logger.m.l("MultiVideoWatchPresenter", "onLayoutChange  " + r11 + " x " + r12, new Object[0]);
            ArrayList<com.yy.hiyo.voice.base.bean.i> r14 = t.a.b(r.U0(MultiVideoWatchPresenter.sf(this.a).values()), r11, r12);
            MultiVideoWatchPresenter.zf(this.a, r14);
            com.yy.hiyo.voice.base.channelvoice.d r15 = MultiVideoWatchPresenter.pf(this.a);
            if (r15 != null) goto L12;
        L14:
            if (r13 == false) goto L22;
            MultiVideoView r16 = MultiVideoWatchPresenter.tf(this.a);
            if (r16 == null) goto L23;
            r16.P(r14);
            return;
        L23:
            return;
        L22:
            return;
        L12:
            if (r15.b() != true) goto L14;
            r13 = true;
            goto L14
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<Map<Long, ? extends Boolean>> {
        final /* synthetic */ MultiVideoWatchPresenter a;

        c(MultiVideoWatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Map<Long, ? extends Boolean> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            Object r5 = kotlin.collections.j.H(r4);
            if ((r5 instanceof Boolean) == false) goto L5;
            MultiVideoWatchPresenter.xf(this.a, ((Boolean) r5).booleanValue());
        L5:
            MultiVideoWatchPresenter.Qf(this.a, false, 1, null);
        }

        public void a(@Nullable Map<Long, Boolean> r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            if (r5 == null) goto L10;
            LinkedHashMap r1 = new LinkedHashMap();
            Iterator<Map.Entry<Long, Boolean>> r7 = r5.entrySet().iterator();
        L6:
            if (r7.hasNext() == false) goto L11;
            Map.Entry<Long, Boolean> r2 = r7.next();
            if (r2.getValue().booleanValue() == false) goto L6;
            r1.put(r2.getKey(), r2.getValue());
        L11:
            MultiVideoWatchPresenter r8 = this.a;
            if (r1 != null) goto L14;
        L17:
            boolean r3 = true;
        L18:
            MultiVideoWatchPresenter.wf(r8, !r3);
            Object r9 = kotlin.collections.j.H(r6);
            if ((r9 instanceof Boolean) == false) goto L21;
            MultiVideoWatchPresenter.xf(this.a, ((Boolean) r9).booleanValue());
        L21:
            Object r10 = com.yy.framework.core.v.r().i(com.yy.hiyo.channel.b.t);
            if ((r10 instanceof Boolean) == false) goto L24;
            Boolean r11 = (Boolean) r10;
        L26:
            if (Intrinsics.c(r11, Boolean.TRUE) == true) goto L34;
            MultiVideoWatchPresenter.Qf(this.a, false, 1, null);
            return;
        L34:
            return;
        L24:
            r11 = null;
            goto L26
        L14:
            if (r1.isEmpty() == true) goto L17;
            r3 = false;
            goto L18
        L10:
            r1 = null;
            goto L11
        }
    }

    public static final class d extends com.yy.mediaservice.rtc.callback.e {
        final /* synthetic */ MultiVideoWatchPresenter a;

        d(MultiVideoWatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.e, com.yy.mediaservice.rtc.callback.b
        public void onSpeakingChanged(@NotNull Map<Long, Integer> r2) {
            Intrinsics.checkNotNullParameter(r2, "speakList");
            super.onSpeakingChanged(r2);
            MultiVideoView r0 = MultiVideoWatchPresenter.tf(this.a);
            if (r0 == null) goto L6;
            r0.N(r2);
            return;
        }
    }

    public static final class e extends com.yy.mediaservice.rtc.callback.f {
        final /* synthetic */ MultiVideoWatchPresenter a;

        e(MultiVideoWatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void R0(@Nullable String r4, @NotNull com.yy.hiyo.voice.base.bean.e r5) {
            Intrinsics.checkNotNullParameter(r5, "stats");
            super.R0(r4, r5);
            if (r5.i() == 0) goto L5;
        L6:
            com.yy.base.logger.m.l("MultiVideoWatchPresenter", "onRemoteVideoStatsOfUid uid:" + r4 + ", stats:[totalFrozenTime:" + r5.i() + ",frozenRate:" + r5.d(), new Object[0]);
        L7:
            MultiVideoWatchPresenter.nf(this.a).a(r4, r5);
            return;
        L5:
            if (r5.d() == 0) goto L7;
            goto L6
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void onRemoteVideoPlay(@NotNull String r2, int r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "uid");
            super.onRemoteVideoPlay(r2, r3, r4, r5);
            com.yy.base.logger.m.l("MultiVideoWatchPresenter", "onRemoteVideoPlay uid:" + r2, new Object[0]);
            MultiVideoView r6 = MultiVideoWatchPresenter.tf(this.a);
            if (r6 == null) goto L6;
            r6.z(p1.X(r2));
        L6:
            if (this.a.getChannel().v() == null) goto L9;
            MultiVideoWatchPresenter r7 = this.a;
            r7.getChannel().v().mChannelTimingStat.d(StreamSubType.STREAM_SUBTYPE_THUNDER_RAW);
            r7.getChannel().v().mChannelTimingStat.g(r7.getChannel().R2().yf().mode, r7.getChannel().R2().yf().getPluginId(), true, r7.getChannel().v().entry);
            return;
        }
    }

    @SourceDebugExtension
    public static final class f implements com.yy.hiyo.channel.base.callback.forwardjoinnotify.a {
        final /* synthetic */ MultiVideoWatchPresenter a;

        f(MultiVideoWatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.forwardjoinnotify.a
        public void u(@NotNull Object r9) {
            Intrinsics.checkNotNullParameter(r9, "notify");
            if ((r9 instanceof Notify) == false) goto L15;
            Notify r10 = (Notify) r9;
            Map<Long, Boolean> r0 = r10.screen_capture_limit.limit_infos;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.screen_capture_limit.limit_infos");
            if ((!r0.isEmpty()) == false) goto L23;
            Map<Long, Boolean> r11 = r10.screen_capture_limit.limit_infos;
            Intrinsics.checkNotNullExpressionValue(r11, "notify.screen_capture_limit.limit_infos");
            MultiVideoWatchPresenter r1 = this.a;
            Iterator<Map.Entry<Long, Boolean>> r12 = r11.entrySet().iterator();
        L8:
            if (r12.hasNext() == false) goto L24;
            Map.Entry<Long, Boolean> r2 = r12.next();
            Long r3 = r2.getKey();
            long r4 = MultiVideoWatchPresenter.qf(r1);
            if (r3 == null) goto L8;
            if (r3.longValue() != r4) goto L8;
            Boolean r5 = r2.getValue();
            Intrinsics.checkNotNullExpressionValue(r5, "it.value");
            MultiVideoWatchPresenter.wf(r1, r5.booleanValue());
            MultiVideoWatchPresenter.Qf(r1, false, 1, null);
            goto L8
        L24:
            return;
        L23:
            return;
        }
    }

    static {
        C = new a(null);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.yy.hiyo.channel.plugins.multivideo.MultiVideoWatchPresenter$statusListener$1] */
    public MultiVideoWatchPresenter() {
        this.l = new CopyOnWriteArrayList();
        this.m = new ArrayList();
        this.p = new s();
        this.t = Collections.synchronizedMap(new LinkedHashMap());
        this.u = Collections.synchronizedMap(new LinkedHashMap());
        this.x = new f(this);
        this.y = new e(this);
        this.z = new d(this);
        this.A = new MultiVideoWatchPresenter$statusListener$1(this);
        this.B = new w(this);
    }

    private final boolean Bf() {
        return getChannel().t().baseInfo.isLock();
    }

    private final PreviewQuality Ef(int r2) {
        if (r2 > 3) goto L6;
        return PreviewQuality.NORMAL;
    L6:
        if (r2 > 6) goto L9;
        return PreviewQuality.LOW;
    L9:
        return PreviewQuality.EXTREMELY_LOW;
    }

    private final void Hf(List<Long> r3) {
        if (r3.isEmpty() == false) goto L6;
        return;
    L6:
        if (q9.b.c() == false) goto L9;
        getChannel().x().N1(this.B);
        com.yy.appbase.screenshot.d.a.d(r3, new c(this));
        return;
    }

    private final boolean If(Map<Long, com.yy.hiyo.voice.base.bean.d> r7, List<com.yy.hiyo.voice.base.bean.d> r8) {
        if (r7.isEmpty() == false) goto L8;
        if (r8.isEmpty() == false) goto L8;
        return true;
    L8:
        if (r7.size() != r8.size()) goto L16;
        Iterator<T> r9 = r8.iterator();
    L11:
        if (r9.hasNext() == false) goto L15;
        com.yy.hiyo.voice.base.bean.d r0 = (com.yy.hiyo.voice.base.bean.d) r9.next();
        if (Intrinsics.c(r7.get(Long.valueOf(r0.c())), r0) == true) goto L11;
        return false;
    L15:
        return true;
    L16:
        return false;
    }

    private static final void Jf(MultiVideoWatchPresenter r4, NotifyDataDefine.SetJoinMode r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "joinMode update:" + r5.joinmode, new Object[0]);
        if (r5.joinmode != 2) goto L5;
        r4.Pf(true);
        return;
    L5:
        Qf(r4, false, 1, null);
    }

    private final void Kf(final List<com.yy.hiyo.voice.base.bean.i> r2, final List<com.yy.hiyo.voice.base.bean.i> r3) {
        com.yy.base.taskexecutor.u.W(new v(r2, r3, this));
    }

    private static final void Lf(List r3, List r4, MultiVideoWatchPresenter r5) {
        Intrinsics.checkNotNullParameter(r3, "$videoLayoutParams");
        Intrinsics.checkNotNullParameter(r4, "$mic");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "updateAllViewPositionAndNotify videoLayoutParams:" + r3 + ", mic:" + r4 + "， config:" + r5.k, new Object[0]);
        List<com.yy.hiyo.voice.base.bean.i> r6 = r.A0(r3, r4);
        r5.m.clear();
        r5.m.addAll(r6);
        Iterator<T> r7 = r5.l.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        ((com.yy.hiyo.voice.base.channelvoice.g) r7.next()).a(r6);
        goto L4
    L6:
        Object r8 = com.yy.framework.core.v.r().i(com.yy.hiyo.channel.b.t);
        if ((r8 instanceof Boolean) == false) goto L9;
        Boolean r9 = (Boolean) r8;
    L11:
        if (Intrinsics.c(r9, Boolean.TRUE) == false) goto L15;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.multivideo.d.c()));
        return;
    L15:
        return;
    L9:
        r9 = null;
        goto L11
    }

    private final void Nf() {
        SharedPreferences.Editor r0 = com.yy.hiyo.voice.base.channelvoice.c.a.a().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putInt("mask_id", -1);
        r0.apply();
    }

    private final void Of(boolean r4) {
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "setInnerSecureScreen isSecure:" + r4, new Object[0]);
        Window r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().getWindow();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.context.window");
        com.yy.appbase.screenshot.d.a.e(r0, r4);
    }

    private final void Pf(boolean r5) {
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "setSecureScreen forceLock:" + r5 + " isSecureWhite:" + this.w + " secureScreen:" + this.h + " owner:" + getChannel().t3().S1(), new Object[0]);
        if (this.w == false) goto L7;
        Of(false);
        return;
    L7:
        if (this.h == false) goto L11;
        Of(true);
        return;
    L11:
        if (getChannel().t3().S1() == false) goto L14;
        Of(false);
        return;
    L14:
        if (r5 == false) goto L16;
    L20:
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "setSecureScreen lock", new Object[0]);
        Of(true);
        return;
    L16:
        if (Bf() == true) goto L20;
        Of(false);
    }

    static /* synthetic */ void Qf(MultiVideoWatchPresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.Pf(r1);
    }

    private final void Tf(String r3, String r4, int r5) {
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "stopMultiRemotePreview sid:" + r3 + ", remoteUid:" + r4 + ", seatPosition:" + r5, new Object[0]);
        MultiVideoView r6 = this.r;
        if (r6 == null) goto L5;
        r6.z(p1.X(r4));
    L5:
        com.yy.mediaservice.room.a r7 = getChannel().D3().N8();
        if (r7 == null) goto L8;
        r7.stopMultiRemotePreview(r3, r4);
    L8:
        this.p.c(r4);
    }

    private final void Uf() {
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "stopMultiVideo, mVideoSeats:" + this.t + ", state:" + this.o, new Object[0]);
        this.v = false;
        Map<Long, com.yy.hiyo.voice.base.bean.d> r0 = this.t;
        Intrinsics.checkNotNullExpressionValue(r0, "mVideoSeats");
        monitor-enter(r0);
        Map<Long, com.yy.hiyo.voice.base.bean.d> r1 = this.t;     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r1, "mVideoSeats");     // Catch: Throwable -> L12
        Iterator<Map.Entry<Long, com.yy.hiyo.voice.base.bean.d>> r2 = r1.entrySet().iterator();     // Catch: Throwable -> L12
    L6:
        if (r2.hasNext() == false) goto L8;
        Map.Entry<Long, com.yy.hiyo.voice.base.bean.d> r3 = r2.next();     // Catch: Throwable -> L12
        Tf(e(), String.valueOf(r3.getValue().c()), r3.getValue().a());     // Catch: Throwable -> L12
        goto L6
    L8:
        Unit r4 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(r0);
        ((MultiVideoStreamingPresenter) getPresenter(MultiVideoStreamingPresenter.class)).stopLive();
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private static final void Wf(com.yy.hiyo.voice.base.channelvoice.g r3, MultiVideoWatchPresenter r4) {
        Intrinsics.checkNotNullParameter(r3, "$listener");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "unRegisterMultiVideoLayoutChangeListener :" + r3, new Object[0]);
        r4.l.remove(r3);
    }

    private final void Yf(ArrayList<com.yy.hiyo.voice.base.bean.i> r13) {
        if (this.r != null) goto L5;
        return;
    L5:
        MultiVideoView r0 = this.r;
        Intrinsics.e(r0);
        int r7 = r0.v().getWidth();
        MultiVideoView r1 = this.r;
        Intrinsics.e(r1);
        com.yy.hiyo.voice.base.bean.i r2 = new com.yy.hiyo.voice.base.bean.i(0, 0, 0, 0, r7, r1.v().getHeight(), 0, 64, null);
        Bitmap r3 = this.j;
        MultiVideoView r4 = this.r;
        if (r4 == null) goto L8;
        ViewGroup r5 = r4.v();
    L9:
        Zf(r13, r2, r3, r5);
        MultiVideoView r6 = this.r;
        if (r6 == null) goto L13;
        r6.J(r13);
        return;
    L13:
        return;
    L8:
        r5 = null;
        goto L9
    }

    private final void Zf(ArrayList<com.yy.hiyo.voice.base.bean.i> r8, com.yy.hiyo.voice.base.bean.i r9, Bitmap r10, final ViewGroup r11) {
        if (r8.isEmpty() == false) goto L5;
    L10:
        boolean r0 = true;
    L11:
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "updateMultiVideoViewLayoutParam videoPositionWrappers:" + r8 + ", bgPositionWrapper:" + r9 + ", bg:" + r10 + ", v:" + r11 + ", noUserInfoInList:" + r0 + ", hasUserShowing:" + this.q, new Object[0]);
        if (r0 == false) goto L17;
        Runnable r1 = new u(r11);
        if (com.yy.base.taskexecutor.u.O() == false) goto L16;
        r1.run();
    L19:
        if (r0 == true) goto L21;
    L22:
        this.q = !r0;
        com.yy.mediaservice.room.a r2 = getChannel().D3().N8();
        if (r2 == null) goto L27;
        r2.g(r8, r9, r10, r11);
        return;
    L27:
        return;
    L21:
        if (this.q == true) goto L22;
        return;
    L16:
        com.yy.base.taskexecutor.u.W(r1);
        goto L19
    L17:
        if (r11 == null) goto L19;
        com.yy.weight.extensions.k.Z(r11);
        goto L19
    L5:
        if (r8.size() == 1) goto L7;
    L9:
        r0 = false;
        goto L11
    L7:
        if (r8.get(0).d() != com.yy.appbase.account.b.n()) goto L9;
        goto L9
    }

    private static final void ag(ViewGroup r0) {
        if (r0 == null) goto L4;
        com.yy.weight.extensions.k.F(r0);
    L4:
        if (r0 == null) goto L7;
        r0.removeAllViews();
        return;
    }

    private final void bg(List<com.yy.hiyo.voice.base.bean.d> r22, List<com.yy.hiyo.voice.base.bean.d> r23) {
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "updateSeatStatus", new Object[0]);
        MultiVideoView r5 = this.r;
        Intrinsics.e(r5);
        int r6 = r5.x().getWidth();
        MultiVideoView r7 = this.r;
        Intrinsics.e(r7);
        int r8 = r7.x().getHeight();
        PreviewQuality r9 = Ef(r22.size());
        t r10 = t.a;
        ArrayList<com.yy.hiyo.voice.base.bean.i> r11 = r10.b(r22, r6, r8);
        MultiVideoView r12 = this.r;
        Intrinsics.e(r12);
        ViewGroup r13 = r12.u();
        if (r13 == null) goto L5;
        int r14 = r13.getWidth();
    L6:
        MultiVideoView r15 = this.r;
        Intrinsics.e(r15);
        ViewGroup r16 = r15.u();
        if (r16 == null) goto L9;
        int r17 = r16.getHeight();
    L10:
        ArrayList<com.yy.hiyo.voice.base.bean.i> r18 = r10.b(r22, r14, r17);
        List<com.yy.hiyo.voice.base.bean.i> r19 = r10.a(r14, r23);
        Yf(r11);
        Iterator<T> r20 = r22.iterator();
    L11:
        boolean r110 = true;
        if (r20.hasNext() == false) goto L61;
        com.yy.hiyo.voice.base.bean.d r111 = (com.yy.hiyo.voice.base.bean.d) r20.next();
        if (r111.b() != 1) goto L44;
        com.yy.hiyo.voice.base.bean.d r112 = this.t.get(Long.valueOf(r111.c()));
        if (r112 != null) goto L18;
    L20:
        boolean r113 = false;
    L21:
        if (r113 == true) goto L44;
        if (r111.c() != com.yy.appbase.account.b.n()) goto L30;
        MultiVideoView r114 = this.r;
        if (r114 == null) goto L29;
        ViewGroup r115 = r114.w();
        if (r115 == null) goto L29;
        com.yy.weight.extensions.k.Y(r115);
    L29:
        MultiVideoStreamingPresenter r116 = (MultiVideoStreamingPresenter) getPresenter(MultiVideoStreamingPresenter.class);
        MultiVideoView r117 = this.r;
        Intrinsics.e(r117);
        r116.kf(r117.w(), r9);
    L43:
        ArrayList<com.yy.hiyo.voice.base.bean.i> r118 = r11;
    L60:
        r11 = r118;
        goto L11
    L30:
        Iterator<T> r119 = r11.iterator();
    L32:
        if (r119.hasNext() == false) goto L43;
        com.yy.hiyo.voice.base.bean.i r120 = (com.yy.hiyo.voice.base.bean.i) r119.next();
        if (r111.c() != r120.d()) goto L41;
        MultiVideoView r121 = this.r;
        ArrayList<com.yy.hiyo.voice.base.bean.i> r122 = r11;
        if (r121 == null) goto L38;
        r121.F(r111.c(), r120);
    L38:
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "start watch " + r111.c(), new Object[0]);
        com.yy.mediaservice.room.a r4 = getChannel().D3().N8();
        if (r4 == null) goto L42;
        r4.startMultiRemotePreview(e(), String.valueOf(r111.c()), 2);
    L42:
        r11 = r122;
        goto L32
    L41:
        r122 = r11;
        goto L42
    L18:
        if (r112.b() != 1) goto L20;
        r113 = true;
    L44:
        r118 = r11;
        if (r111.b() != 3) goto L60;
        com.yy.hiyo.voice.base.bean.d r21 = this.t.get(Long.valueOf(r111.c()));
        if (r21 != null) goto L49;
    L51:
        r110 = false;
    L52:
        if (r110 == false) goto L60;
        if (r111.c() == com.yy.appbase.account.b.n()) goto L59;
        MultiVideoView r24 = this.r;
        if (r24 == null) goto L58;
        r24.z(r111.c());
    L58:
        Tf(e(), String.valueOf(r111.c()), r111.a());
        goto L60
    L59:
        ((MultiVideoStreamingPresenter) getPresenter(MultiVideoStreamingPresenter.class)).stopLive();
        this.i = false;
        goto L60
    L49:
        if (r21.b() != 1) goto L51;
    L61:
        ArrayList<com.yy.hiyo.voice.base.bean.i> r123 = r11;
        Map<Long, com.yy.hiyo.voice.base.bean.d> r25 = this.t;
        Intrinsics.checkNotNullExpressionValue(r25, "mVideoSeats");
        Iterator<Map.Entry<Long, com.yy.hiyo.voice.base.bean.d>> r26 = r25.entrySet().iterator();
    L62:
        Object r27 = null;
        if (r26.hasNext() == false) goto L89;
        Map.Entry<Long, com.yy.hiyo.voice.base.bean.d> r28 = r26.next();
        long r124 = r28.getValue().c();
        Iterator<T> r125 = r22.iterator();
    L66:
        if (r125.hasNext() == false) goto L73;
        Object r126 = r125.next();
        if (((com.yy.hiyo.voice.base.bean.d) r126).c() != r124) goto L70;
        boolean r127 = true;
    L71:
        if (r127 == false) goto L66;
        r27 = r126;
        goto L73
    L70:
        r127 = false;
    L73:
        if (r27 != null) goto L62;
        if (r28.getValue().c() == com.yy.appbase.account.b.n()) goto L81;
        MultiVideoView r29 = this.r;
        if (r29 == null) goto L80;
        r29.z(r28.getValue().c());
    L80:
        Tf(e(), String.valueOf(r124), r28.getValue().a());
        goto L62
    L81:
        ((MultiVideoStreamingPresenter) getPresenter(MultiVideoStreamingPresenter.class)).stopLive();
        MultiVideoView r30 = this.r;
        if (r30 == null) goto L86;
        ViewGroup r31 = r30.w();
        if (r31 == null) goto L86;
        com.yy.weight.extensions.k.E(r31);
    L86:
        this.i = false;
        goto L62
    L89:
        if ((!r123.isEmpty()) == false) goto L101;
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "mute all config:" + this.k, new Object[0]);
        com.yy.hiyo.voice.base.channelvoice.d r1 = this.k;
        if (r1 != null) goto L93;
    L95:
        boolean r2 = false;
    L96:
        if (r2 == false) goto L101;
        com.yy.mediaservice.room.a r3 = getChannel().D3().N8();
        if (r3 == null) goto L101;
        r3.i0();
        goto L101
    L93:
        if (r1.a() != true) goto L95;
        r2 = true;
    L101:
        Iterator<T> r32 = r123.iterator();
    L103:
        if (r32.hasNext() == false) goto L110;
        Object r33 = r32.next();
        if (((com.yy.hiyo.voice.base.bean.i) r33).d() != com.yy.appbase.account.b.n()) goto L107;
        boolean r34 = true;
    L108:
        if (r34 == false) goto L103;
        r27 = r33;
        goto L110
    L107:
        r34 = false;
    L110:
        dg((com.yy.hiyo.voice.base.bean.i) r27);
        com.yy.hiyo.voice.base.channelvoice.d r35 = this.k;
        if (r35 == null) goto L115;
        boolean r36 = true;
        if (r35.b() != true) goto L115;
    L116:
        if (r36 == false) goto L123;
        MultiVideoView r37 = this.r;
        if (r37 == null) goto L120;
        r37.P(r123);
    L120:
        MultiVideoView r38 = this.r;
        if (r38 == null) goto L123;
        r38.H(r23);
    L123:
        Kf(r18, r19);
        MultiVideoStreamingPresenter r39 = (MultiVideoStreamingPresenter) getPresenter(MultiVideoStreamingPresenter.class);
        if (r39 == null) goto L151;
        r39.lf(r9);
        return;
    L151:
        return;
    L115:
        r36 = false;
        goto L116
    L9:
        r17 = 0;
        goto L10
    L5:
        r14 = 0;
        goto L6
    }

    private final void dg(com.yy.hiyo.voice.base.bean.i r4) {
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "updateSelfPreview , mic:" + r4, new Object[0]);
        if (r4 == null) goto L8;
        MultiVideoView r0 = this.r;
        if (r0 == null) goto L9;
        r0.M(r4);
        return;
    L9:
        return;
    }

    public static /* synthetic */ void jf(com.yy.hiyo.voice.base.channelvoice.g r0, MultiVideoWatchPresenter r1) {
        Wf(r0, r1);
    }

    public static /* synthetic */ void kf(MultiVideoWatchPresenter r0, NotifyDataDefine.SetJoinMode r1) {
        Jf(r0, r1);
    }

    public static /* synthetic */ void lf(List r0, List r1, MultiVideoWatchPresenter r2) {
        Lf(r0, r1, r2);
    }

    public static /* synthetic */ void mf(ViewGroup r0) {
        ag(r0);
    }

    public static final /* synthetic */ s nf(MultiVideoWatchPresenter r0) {
        return r0.p;
    }

    public static final /* synthetic */ com.yy.hiyo.voice.base.channelvoice.d pf(MultiVideoWatchPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ long qf(MultiVideoWatchPresenter r2) {
        return r2.n;
    }

    public static final /* synthetic */ List rf(MultiVideoWatchPresenter r0) {
        return r0.s;
    }

    public static final /* synthetic */ Map sf(MultiVideoWatchPresenter r0) {
        return r0.t;
    }

    public static final /* synthetic */ MultiVideoView tf(MultiVideoWatchPresenter r0) {
        return r0.r;
    }

    public static final /* synthetic */ boolean uf(MultiVideoWatchPresenter r0) {
        return r0.v;
    }

    public static final /* synthetic */ void vf(MultiVideoWatchPresenter r0) {
        r0.Nf();
    }

    public static final /* synthetic */ void wf(MultiVideoWatchPresenter r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void xf(MultiVideoWatchPresenter r0, boolean r1) {
        r0.w = r1;
    }

    public static final /* synthetic */ void yf(MultiVideoWatchPresenter r0) {
        r0.Uf();
    }

    public static final /* synthetic */ void zf(MultiVideoWatchPresenter r0, ArrayList r1) {
        r0.Yf(r1);
    }

    public final void Af() {
        MultiVideoView r0 = this.r;
        if (r0 == null) goto L6;
        r0.p();
        return;
    }

    @Nullable
    public final View Cf() {
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "getMultiLiveWatchView state:" + this.o, new Object[0]);
        MultiVideoView r0 = this.r;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.x();
    }

    @Nullable
    public final View Df() {
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "getMultiVideoMicView state:" + this.o, new Object[0]);
        if (this.v == false) goto L8;
        MultiVideoView r0 = this.r;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.t();
    L8:
        return null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        ((MultiVideoBottomPresenter) getPresenter(MultiVideoBottomPresenter.class)).yj();
        return;
    }

    public final int Ff() {
        return this.t.size();
    }

    public final void Gf(@NotNull FrameLayout r5, @Nullable Bitmap r6, @Nullable com.yy.hiyo.voice.base.channelvoice.b r7, @Nullable ViewGroup r8, @NotNull com.yy.hiyo.voice.base.channelvoice.d r9) {
        Intrinsics.checkNotNullParameter(r5, "viewGroup");
        Intrinsics.checkNotNullParameter(r9, "config");
        boolean r0 = false;
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "initMultiView", new Object[0]);
        com.yy.mediaservice.room.a r1 = getChannel().D3().N8();
        if (r1 == null) goto L6;
        r1.setMultiVideoViewAmount(6);
    L6:
        if (this.r != null) goto L23;
        this.j = r6;
        this.k = r9;
        FragmentActivity r10 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "mvpContext.context");
        this.r = new MultiVideoView(r10);
        MultiVideoView r11 = this.r;
        Intrinsics.e(r11);
        r11.A(r5, r8, r7, this.m);
        if (r7 == null) goto L10;
        long r12 = r7.getOwnerUid();
    L11:
        this.n = r12;
        this.o = 1;
        com.yy.mediaservice.room.a r13 = getChannel().D3().N8();
        if (r13 != null) goto L14;
    L16:
        if (r0 == true) goto L18;
    L22:
        Sf();
        goto L23
    L18:
        if (isDestroyed() == true) goto L22;
        List<com.yy.hiyo.voice.base.bean.d> r14 = this.s;
        if (r14 == null) goto L22;
        Intrinsics.e(r14);
        cg(r14);
        goto L22
    L14:
        if (r13.y() != true) goto L16;
        r0 = true;
        goto L16
    L10:
        r12 = 0;
    L23:
        MultiVideoView r15 = this.r;
        if (r15 == null) goto L29;
        ViewGroup r16 = r15.x();
        if (r16 == null) goto L30;
        r16.addOnLayoutChangeListener(new b(this));
        return;
    L30:
        return;
    }

    public final void Mf(@NotNull com.yy.hiyo.voice.base.channelvoice.g r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "registerMultiVideoLayoutChangeListener  " + r4 + ", notify:" + r5, new Object[0]);
        if (this.l.contains(r4) == true) goto L5;
        this.l.add(r4);
    L5:
        if (r5 == false) goto L8;
        r4.a(this.m);
        return;
    }

    public final void Rf(@NotNull x7 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        MultiVideoView r0 = this.r;
        if (r0 == null) goto L6;
        r0.E(r2);
        return;
    }

    public final void Sf() {
        MultiVideoView r0 = this.r;
        if (r0 == null) goto L6;
        r0.G();
        return;
    }

    public final void Vf(@NotNull final com.yy.hiyo.voice.base.channelvoice.g r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        com.yy.base.taskexecutor.u.W(new x(r2, this));
    }

    public final void Xf(@NotNull ArrayList<MicStatusBean> r4) {
        Intrinsics.checkNotNullParameter(r4, "micStatus");
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "updateMultiMicStatus micStatus:" + r4, new Object[0]);
        MultiVideoView r0 = this.r;
        if (r0 == null) goto L6;
        r0.K(r4);
        return;
    }

    public final void cg(@NotNull List<com.yy.hiyo.voice.base.bean.d> r10) {
        Intrinsics.checkNotNullParameter(r10, "curSeatInfo");
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if ((!r10.isEmpty()) == false) goto L9;
        this.v = true;
    L9:
        if (this.r != null) goto L12;
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "view not init!", new Object[0]);
        this.s = r10;
        return;
    L12:
        com.yy.mediaservice.room.a r0 = getChannel().D3().N8();
        if (r0 != null) goto L15;
    L17:
        boolean r1 = false;
    L18:
        if (r1 == false) goto L21;
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "media room not joined yet or view not ready", new Object[0]);
        this.s = r10;
        return;
    L21:
        this.s = null;
        ArrayList r2 = new ArrayList();
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r10.iterator();
    L23:
        if (r5.hasNext() == false) goto L33;
        com.yy.hiyo.voice.base.bean.d r6 = (com.yy.hiyo.voice.base.bean.d) r5.next();
        if (r6.b() == 1) goto L32;
        if (r6.b() == 3) goto L32;
        if (r6.b() != 2) goto L23;
        r4.add(r6);
    L32:
        r2.add(r6);
        goto L23
    L33:
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "updateSeats " + r2 + ' ' + r4, new Object[0]);
        ArrayList r3 = new ArrayList();
        Iterator<T> r11 = r10.iterator();
    L35:
        if (r11.hasNext() == false) goto L37;
        r.A(r3, r.e(Long.valueOf(((com.yy.hiyo.voice.base.bean.d) r11.next()).c())));
        goto L35
    L37:
        Hf(r3);
        Map<Long, com.yy.hiyo.voice.base.bean.d> r12 = this.t;
        Intrinsics.checkNotNullExpressionValue(r12, "mVideoSeats");
        if (If(r12, r2) == false) goto L43;
        Map<Long, com.yy.hiyo.voice.base.bean.d> r13 = this.u;
        Intrinsics.checkNotNullExpressionValue(r13, "mAudioSeats");
        if (If(r13, r4) == false) goto L43;
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "seats not changed!", new Object[0]);
        return;
    L43:
        bg(r2, r4);
        this.t.clear();
        Map<Long, com.yy.hiyo.voice.base.bean.d> r14 = this.t;
        LinkedHashMap r7 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r2, 10)), 16));
        Iterator r8 = r2.iterator();
    L45:
        if (r8.hasNext() == false) goto L47;
        Object r9 = r8.next();
        r7.put(Long.valueOf(((com.yy.hiyo.voice.base.bean.d) r9).c()), r9);
        goto L45
    L47:
        r14.putAll(r7);
        this.u.clear();
        Map<Long, com.yy.hiyo.voice.base.bean.d> r15 = this.u;
        LinkedHashMap r16 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r4, 10)), 16));
        Iterator r17 = r4.iterator();
    L49:
        if (r17.hasNext() == false) goto L51;
        Object r18 = r17.next();
        r16.put(Long.valueOf(((com.yy.hiyo.voice.base.bean.d) r18).c()), r18);
        goto L49
    L51:
        r15.putAll(r16);
        return;
    L15:
        if (r0.y() == true) goto L17;
        r1 = true;
        goto L18
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "onInit", new Object[0]);
        super.mo751if(r4);
        com.yy.framework.core.z.i().p(v2.c, this);
        com.yy.mediaservice.room.a r5 = getChannel().D3().N8();
        if (r5 == null) goto L6;
        r5.S(this.y);
        r5.C(this.A);
        r5.c0(this.z);
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r6) {
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.a);
    L6:
        int r2 = v2.c;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L20;
        Object r7 = r6.b;
        if ((r7 instanceof f0) == false) goto L21;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.base.bean.MiniInfo");
        boolean r8 = ((f0) r7).c();
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "minimizing " + r8, new Object[0]);
        MultiVideoView r3 = this.r;
        if (r3 == null) goto L16;
        r3.B(r8, r.U0(this.t.values()), r.U0(this.u.values()));
    L16:
        if (r8 == true) goto L18;
        Qf(this, false, 1, null);
        return;
    L18:
        Of(false);
        return;
    L21:
        return;
    L20:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("MultiVideoWatchPresenter", "onDestroy", new Object[0]);
        com.yy.mediaservice.room.a r0 = getChannel().D3().N8();
        if (r0 == null) goto L5;
        r0.k0(this.y);
        r0.T(this.z);
        r0.e0(this.A);
    L5:
        getChannel().x().D0(this.B);
        com.yy.mediaservice.room.a r1 = getChannel().D3().N8();
        if (r1 == null) goto L8;
        r1.k0(this.y);
    L8:
        com.yy.framework.core.z.i().t(v2.c, this);
        this.p.b();
        MultiVideoView r2 = this.r;
        if (r2 == null) goto L11;
        r2.y();
    L11:
        this.o = 4;
        this.t.clear();
        this.u.clear();
        MultiVideoView r3 = this.r;
        if (r3 == null) goto L14;
        r3.q();
    L14:
        this.l.clear();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
