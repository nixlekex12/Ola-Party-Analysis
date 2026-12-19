package com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble;

import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.e1;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.hiyo.mvp.base.i;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class SeatFollowPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements c {

    @NotNull
    public static final a t = null;

    @Nullable
    private u<List<SeatItem>> h;
    private final long i;
    private int j;

    @NotNull
    private final String k;

    @NotNull
    private final t<Triple<View, LiveData<FollowBubble.FollowState>, Long>> l;
    private long m;
    private int n;

    @Nullable
    private g o;

    @Nullable
    private Runnable p;

    @Nullable
    private e1.b q;
    private int r;

    @NotNull
    private List<Long> s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        t = new a(null);
    }

    public SeatFollowPresenter() {
        this.i = 5000;
        String r0 = x0.k(R.string.short_tips_seat_follow);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(\n        R.str…rt_tips_seat_follow\n    )");
        this.k = r0;
        this.l = new com.yy.hiyo.channel.component.seat.d();
        this.n = -1;
        this.s = r.m();
    }

    private final int Bf() {
        String r3 = com.yy.hiyo.channel.cbase.e.b.getString("SEAT_FOLLOW_GUIDE_COUNT_" + sf(), "0#0");
        if (r3 == null) goto L5;
        List r0 = h.J0(r3, new String[]{"#"}, false, 0, 6, null);
    L6:
        m.l("FollowBubble", "readShowCount " + r0, new Object[0]);
        if (r0 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L20;
        Integer r5 = h.n((String) r0.get(0));
        int r6 = tf();
        if (r5 != null) goto L17;
        return 0;
    L17:
        if (r5.intValue() == r6) goto L19;
        return 0;
    L19:
        return Integer.parseInt((String) r0.get(1));
    L20:
        return 0;
    L9:
        if (r0.size() != 2) goto L11;
        r4 = true;
        goto L12
    L5:
        r0 = null;
        goto L6
    }

    private final void Cf(int r6) {
        m.l("FollowBubble", "saveShowCount " + tf() + '#' + r6, new Object[0]);
        com.yy.hiyo.channel.cbase.e r0 = com.yy.hiyo.channel.cbase.e.b;
        StringBuilder r2 = new StringBuilder();
        r2.append("SEAT_FOLLOW_GUIDE_COUNT_");
        r2.append(sf());
        String r3 = r2.toString();
        StringBuilder r4 = new StringBuilder();
        r4.append(tf());
        r4.append('#');
        r4.append(r6);
        r0.putString(r3, r4.toString());
    }

    private final void Df(int r5, long r6) {
        View r7 = ((SeatPresenter) getPresenter(SeatPresenter.class)).Kf(r5);
        com.yy.hiyo.channel.component.seat.d r0 = new com.yy.hiyo.channel.component.seat.d();
        r0.q(FollowBubble.FollowState.NOT_FOLLOW);
        qf().n(new Triple(r7, r0, Long.valueOf(r6)));
        g r8 = this.o;
        if (r8 == null) goto L5;
        r8.a();
    L5:
        this.o = new g(r0, r6);
        n3();
        Runnable r9 = n.f(this, new e(this));
        this.p = r9;
        com.yy.base.taskexecutor.u.X(r9, this.i);
        yf(r6);
    }

    private static final void Ef(SeatFollowPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.S1();
    }

    public static /* synthetic */ void jf(SeatFollowPresenter r0) {
        Ef(r0);
    }

    public static /* synthetic */ void kf(SeatFollowPresenter r0, List r1) {
        wf(r0, r1);
    }

    public static final /* synthetic */ void lf(SeatFollowPresenter r0, int r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void mf(SeatFollowPresenter r0, List r1) {
        r0.s = r1;
    }

    private final int tf() {
        return Calendar.getInstance().get(6);
    }

    private final void uf(e1.b r6) {
        m.l("FollowBubble", "initFollowGuide %s, key: %s", new Object[]{r6, sf()});
        this.q = r6;
        this.j = Bf();
        boolean r0 = nf(r6, 0);
        m.l("FollowBubble", "initFollowGuide followCount: 0,  " + r0, new Object[0]);
        if (r0 == false) goto L6;
        zf(r6, 0);
        return;
    }

    private final void vf(long r4) {
        m.l("FollowBubble", "innerShowFollowBubble " + r4, new Object[0]);
        this.m = r4;
        this.h = new d(this);
        LiveData<List<SeatItem>> r5 = ((SeatPresenter) getPresenter(SeatPresenter.class)).U8();
        i r6 = mo770getLifeCycleOwner();
        u<List<SeatItem>> r0 = this.h;
        Intrinsics.e(r0);
        r5.j(r6, r0);
        int r7 = this.j + 1;
        this.j = r7;
        Cf(r7);
    }

    private static final void wf(SeatFollowPresenter r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 != null) goto L5;
        r4 = r.m();
    L5:
        ArrayList r0 = new ArrayList(r.w(r4, 10));
        Iterator r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        r0.add(Long.valueOf(((SeatItem) r5.next()).uid));
        goto L7
    L9:
        int r6 = r0.indexOf(Long.valueOf(r3.m));
        if (r6 >= 0) goto L12;
    L11:
        r3.S1();
        return;
    L12:
        int r1 = r3.n;
        if (r6 != r1) goto L15;
        return;
    L15:
        if (r1 != (-1)) goto L11;
        r3.n = r6;
        r3.Df(r6, r3.m);
    }

    private final void yf(long r2) {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.o3(r2);
    }

    public void Af(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L11;
        new FollowBubbleContainer(r2.H()).d(this);
        e1 r4 = (e1) UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_FOLLOW_GUIDE_CONFIG);
        if (r4 == null) goto L8;
        e1.b r5 = r4.b();
        if (r5 == null) goto L8;
    L9:
        uf(r5);
        return;
    L8:
        r5 = e1.b.a();
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.c
    public /* bridge */ /* synthetic */ LiveData E6() {
        return qf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        Af((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    protected final void Ff(long r4) {
        m.l("FollowBubble", "showFollowBubble new uid: " + r4 + ", current toFollowUid: " + this.m, new Object[0]);
        if (r4 != this.m) goto L5;
        return;
    L5:
        if (r4 <= 0) goto L19;
        e1.b r0 = this.q;
        if (r0 != null) goto L10;
        return;
    L10:
        if (nf(r0, this.r) == true) goto L12;
        return;
    L12:
        if (this.s.contains(Long.valueOf(r4)) == true) goto L18;
        vf(r4);
        return;
    L18:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.c
    public void S1() {
        m.l("FollowBubble", "hideBubble index: " + this.n + ", uid: " + this.m, new Object[0]);
        this.n = -1;
        this.m = -1;
        qf().n(null);
        g r0 = this.o;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.o = null;
        u<List<SeatItem>> r1 = this.h;
        if (r1 == null) goto L8;
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().o(r1);
        this.h = null;
    L8:
        n3();
        xf();
    }

    @NotNull
    public String getFollowText() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.c
    public void n3() {
        com.yy.base.taskexecutor.u.Y(this.p);
    }

    protected abstract boolean nf(@NotNull e1.b r1, int r2);

    protected final void pf(@NotNull final Function2<? super Integer, ? super List<Long>, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "action");
        final Function2<Integer, List<? extends Long>, Unit> r0 = new SeatFollowPresenter$fetchFollowCount$delegateAction$1(this, r6);
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).PK(com.yy.appbase.account.b.n(), new SeatFollowPresenter$fetchFollowCount$1(r0), new SeatFollowPresenter$fetchFollowCount$2(r0));
    }

    @NotNull
    public t<Triple<View, LiveData<FollowBubble.FollowState>, Long>> qf() {
        return this.l;
    }

    protected final int rf() {
        return this.j;
    }

    @NotNull
    public abstract String sf();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.c
    public void x0(long r10) {
        m.l("FollowBubble", "follow " + r10, new Object[0]);
        n3();
        Triple<View, LiveData<FollowBubble.FollowState>, Long> r0 = qf().f();
        h1 r1 = null;
        if (r0 == null) goto L5;
        LiveData<FollowBubble.FollowState> r2 = r0.getSecond();
    L7:
        if ((r2 instanceof t) == false) goto L9;
        t r3 = (t) r2;
    L10:
        if (r3 == null) goto L13;
        r3.q(FollowBubble.FollowState.LOADING);
    L13:
        ((com.yy.hiyo.relation.base.a) ((ChannelPageContext) getMvpContext()).getServiceManager().U(com.yy.hiyo.relation.base.a.class)).Bd(r10, com.yy.hiyo.relation.base.follow.c.a.b(String.valueOf(11)), new SeatFollowPresenter$follow$1(this), new SeatFollowPresenter$follow$2(this));
        LinkedHashMap r4 = new LinkedHashMap();
        EnterParam r5 = getChannel().v();
        if (r5 == null) goto L16;
        r1 = (h1) r5.getExtra("from_recommend_info", null);
    L16:
        String r6 = "token";
        if (r1 == null) goto L21;
        String r7 = r1.a();
    L19:
        r4.put(r6, r7);
    L25:
        com.yy.hiyo.channel.base.hiido.b.h(r10, e(), 11, r4);
        return;
    L21:
        if (r10 != getChannel().v().matchedUid) goto L25;
        if (com.yy.base.utils.r.e(getChannel().v().postId) == true) goto L25;
        String r8 = getChannel().v().postToken;
        Intrinsics.checkNotNullExpressionValue(r8, "channel.enterParam.postToken");
        r4.put("token", r8);
        String r9 = getChannel().v().postId;
        Intrinsics.checkNotNullExpressionValue(r9, "channel.enterParam.postId");
        r4.put("post_id", r9);
        String r11 = getChannel().v().postPageSource;
        Intrinsics.checkNotNullExpressionValue(r11, "channel.enterParam.postPageSource");
        r4.put("post_pg_source", r11);
        r7 = String.valueOf(r10);
        r6 = "send_post_uid";
        goto L19
    L9:
        r3 = null;
        goto L10
    L5:
        r2 = null;
        goto L7
    }

    protected void xf() {
    }

    public abstract void zf(@NotNull e1.b r1, int r2);
}
