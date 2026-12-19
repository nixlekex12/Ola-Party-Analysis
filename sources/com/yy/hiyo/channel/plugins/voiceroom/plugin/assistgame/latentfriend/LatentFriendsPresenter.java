package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.latentfriend;

import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.z;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.AssistGameFriendsBean;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.f0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LatentFriendsPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a j = null;
    private long h;

    @NotNull
    private final b i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f0 {
        final /* synthetic */ LatentFriendsPresenter a;

        b(LatentFriendsPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.f0
        public void a(int r8) {
            if (r8 != 1) goto L5;
            m.l("LatentFriendsPresenter", "GAME_START", new Object[0]);
            if (LatentFriendsPresenter.jf(this.a) != 0) goto L16;
            LatentFriendsPresenter.kf(this.a, System.currentTimeMillis());
            return;
        L16:
            return;
        L5:
            if (r8 != 2) goto L17;
            m.l("LatentFriendsPresenter", "GAME_END", new Object[0]);
            if (LatentFriendsPresenter.jf(this.a) == 0) goto L14;
            this.a.pf(System.currentTimeMillis() - LatentFriendsPresenter.jf(this.a));
            LatentFriendsPresenter.kf(this.a, 0);
            return;
        L14:
            return;
        }
    }

    static {
        j = new a(null);
    }

    public LatentFriendsPresenter() {
        this.i = new b(this);
        m.l("LatentFriendsPresenter", "init", new Object[0]);
    }

    public static final /* synthetic */ long jf(LatentFriendsPresenter r2) {
        return r2.h;
    }

    public static final /* synthetic */ void kf(LatentFriendsPresenter r0, long r1) {
        r0.h = r1;
    }

    private final List<Long> lf() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = getChannel().T2().Af().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        m1 r2 = (m1) r1.next();
        if (r2.b == com.yy.appbase.account.b.n()) goto L4;
        if (((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r2.b).isFollow() == true) goto L4;
        r0.add(Long.valueOf(r2.b));
        goto L4
    L10:
        return r0;
    }

    private final boolean mf() {
        if (Calendar.getInstance().get(6) == d1.k("key_assist_game_follow_today" + com.yy.appbase.account.b.n())) goto L6;
        return true;
    L6:
        if (d1.k("key_assist_game_show_time" + com.yy.appbase.account.b.n()) >= z.b.a()) goto L8;
        return true;
    L8:
        return false;
    }

    private final boolean nf(long r5) {
        if (r5 <= ((z.b.b() * ((long) 60)) * ((long) 1000))) goto L5;
        return true;
    L5:
        return false;
    }

    private final void rf(List<Long> r9) {
        Iterator<T> r0 = r9.iterator();
        String r2 = "";
    L4:
        if (r0.hasNext() == false) goto L7;
        r2 = r2 + '#' + ((Number) r0.next()).longValue();
        goto L4
    L7:
        if (h.P(r2, "#", false, 2, null) == false) goto L11;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129334").p("function_id", "g_follow_show").p("to_be_followed", String.valueOf(r9.size())).p("gid", getChannel().R2().yf().getPluginId()).p("follow_uid", h.L(r2, "#", "", false, 4, null)));
        return;
    }

    private final void sf() {
        if (Calendar.getInstance().get(6) == d1.k("key_assist_game_follow_today" + com.yy.appbase.account.b.n())) goto L5;
        d1.w("key_assist_game_show_time" + com.yy.appbase.account.b.n(), 1);
        d1.w("key_assist_game_follow_today" + com.yy.appbase.account.b.n(), Calendar.getInstance().get(6));
        return;
    L5:
        d1.w("key_assist_game_show_time" + com.yy.appbase.account.b.n(), d1.l("key_assist_game_show_time" + com.yy.appbase.account.b.n(), 0) + 1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).Of(this.i);
    }

    public final void pf(long r11) {
        if (Intrinsics.c(d.X.getTest(), com.yy.appbase.abtest.newab.a.f) == false) goto L18;
        m.l("LatentFriendsPresenter", "pushLatentFriendsMsg playTime:" + r11, new Object[0]);
        if (nf(r11) == true) goto L8;
        return;
    L8:
        if (mf() == true) goto L10;
        return;
    L10:
        AssistGameFriendsBean r9 = new AssistGameFriendsBean();
        r9.setList(lf());
        String r12 = getChannel().R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r12, "channel.pluginService.curPluginData.pluginId");
        r9.setGid(r12);
        if (r9.getList().isEmpty() == false) goto L13;
        return;
    L13:
        m.l("LatentFriendsPresenter", "onPlayGameFinish gid:" + r9.getGid(), new Object[0]);
        rf(r9.getList());
        BaseImMsg r13 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().m0(getChannel().e(), getChannel().t3().d4(), com.yy.appbase.account.b.n(), r9);
        j r14 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r14 == null) goto L16;
        r14.b8(r13);
    L16:
        sf();
        return;
    }

    public final void qf() {
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).uf(this.i);
    }
}
