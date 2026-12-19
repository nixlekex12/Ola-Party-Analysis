package com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChallengeGameTabPresenter {

    @NotNull
    public static final a j = null;

    @NotNull
    private final ChannelPageContext<com.yy.hiyo.channel.cbase.c> a;

    @NotNull
    private List<GameInfo> b;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private ChallengeGamePanel c;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> d;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> e;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> f;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> g;
    private boolean h;

    @Nullable
    private Function1<? super com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a, Unit> i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements IRoomGameListCallback {
        final /* synthetic */ i a;
        final /* synthetic */ ChallengeGameTabPresenter b;

        b(i r1, ChallengeGameTabPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r2) {
            i r3 = this.a;
            if (r3 == null) goto L7;
            List<GameInfo> r4 = r3.getFloatGameInfoList();
            if (r4 == null) goto L7;
            ChallengeGameTabPresenter.d(this.b, r4);
        L7:
            ChallengeGameTabPresenter.c(this.b);
        }
    }

    static {
        j = new a(null);
    }

    public ChallengeGameTabPresenter(@NotNull ChannelPageContext<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mMvpContext");
        this.a = r2;
        this.b = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r3 instanceof q2) == false) goto L5;
        this.h = ((q2) r3).a().x;
    L5:
        this.i = new ChallengeGameTabPresenter$callback$1(this);
    }

    public static /* synthetic */ void a(ChallengeGameTabPresenter r0, List r1) {
        m(r0, r1);
    }

    public static final /* synthetic */ ChannelPageContext b(ChallengeGameTabPresenter r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(ChallengeGameTabPresenter r0) {
        r0.i();
    }

    public static final /* synthetic */ void d(ChallengeGameTabPresenter r0, List r1) {
        r0.b = r1;
    }

    private final void e() {
        if (this.h == false) goto L6;
        this.e.clear();
        ArrayList<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> r0 = this.e;
        String r6 = x0.k(R.string.short_tips_clg_defender);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.short_tips_clg_defender)");
        r0.add(new com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a(1, "", R.drawable.icon_challenge_game, "", r6, null, null, 96, null));
        return;
    }

    private final void f() {
        c0 r0 = this.a.getServiceManager();
        if (r0 == null) goto L5;
        i r1 = (i) r0.U(i.class);
    L6:
        if (r1 == null) goto L8;
        boolean r2 = r1.hasLoadInRoomGameList();
    L9:
        if (r2 == false) goto L15;
        if (r1 == null) goto L14;
        List<GameInfo> r3 = r1.getFloatGameInfoList();
        if (r3 == null) goto L14;
        this.b = r3;
    L14:
        i();
        return;
    L15:
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(new b(r1, this));
        return;
    L8:
        r2 = false;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    private final void h(List<? extends ActivityAction> r13) {
        this.f.clear();
        if (r13 == null) goto L12;
        Iterator<T> r14 = r13.iterator();
    L6:
        if (r14.hasNext() == false) goto L12;
        ActivityAction r0 = (ActivityAction) r14.next();
        float r1 = r0.windowScale;
        if (r1 <= 0.0f) goto L10;
        String r11 = String.valueOf(r1);
    L11:
        ArrayList<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> r2 = this.f;
        String r6 = r0.iconUrl;
        Intrinsics.checkNotNullExpressionValue(r6, "it.iconUrl");
        String r8 = "" + r0.originType;
        String r9 = r0.title;
        Intrinsics.checkNotNullExpressionValue(r9, "it.title");
        String r10 = r0.linkUrl;
        Intrinsics.checkNotNullExpressionValue(r10, "it.linkUrl");
        r2.add(new com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a(3, r6, R.drawable.bg_b3ffffff_8dp, r8, r9, r10, r11));
        goto L6
    L10:
        r11 = "";
    L12:
        n();
    }

    private final void i() {
        this.g.clear();
        Iterator<GameInfo> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        GameInfo r1 = r0.next();
        ArrayList<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> r2 = this.g;
        String r5 = r1.getIconUrl();
        Intrinsics.checkNotNullExpressionValue(r5, "info.iconUrl");
        String r7 = r1.gid;
        Intrinsics.checkNotNullExpressionValue(r7, "info.gid");
        String r8 = r1.getGname();
        Intrinsics.checkNotNullExpressionValue(r8, "info.gname");
        String r9 = r1.gid;
        Intrinsics.checkNotNullExpressionValue(r9, "info.gid");
        r2.add(new com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a(2, r5, R.drawable.bg_b3ffffff_8dp, r7, r8, r9, r1.popupsProportion()));
        goto L4
    L6:
        n();
    }

    private final void l() {
        c0 r0 = this.a.getServiceManager();
        if (r0 == null) goto L8;
        com.yy.hiyo.wallet.base.floatplay.c r1 = (com.yy.hiyo.wallet.base.floatplay.c) r0.U(com.yy.hiyo.wallet.base.floatplay.c.class);
        if (r1 == null) goto L9;
        r1.hg(this.a.getChannel().t3().d4(), true, new d(this));
        return;
    L9:
        return;
    }

    private static final void m(ChallengeGameTabPresenter r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Object[] r0 = new Object[1];
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.size());
    L6:
        r0[0] = r1;
        m.l("ChallengeGameTabPresenter", "requestFloatActivities size: %s", r0);
        r3.h(r4);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void n() {
        this.d.clear();
        this.d.addAll(this.e);
        this.d.addAll(this.f);
        this.d.addAll(this.g);
        ChallengeGamePanel r0 = this.c;
        if (r0 == null) goto L6;
        r0.s3(this.d);
        return;
    }

    @Nullable
    public final View g() {
        ChannelPageContext<com.yy.hiyo.channel.cbase.c> r0 = this.a;
        if (r0 == null) goto L7;
        FragmentActivity r1 = r0.getContext();
        if (r1 == null) goto L7;
        ChallengeGamePanel r2 = new ChallengeGamePanel(r1, this.i);
    L8:
        this.c = r2;
        e();
        if (Intrinsics.c(this.a.getChannel().R2().yf().getPluginId(), "base") == true) goto L11;
        l();
        f();
    L11:
        n();
        return this.c;
    L7:
        r2 = null;
        goto L8
    }

    public final void j() {
        this.d.clear();
    }

    public final void k() {
    }
}
