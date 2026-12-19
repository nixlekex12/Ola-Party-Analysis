package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import android.os.Message;
import biz.ChannelEnterMode;
import biz.ChannelLockEnterMode;
import biz.PluginInfo;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.channel.srv.mgr.ShowInfo;
import net.ihago.ymicro.api.interactivegamematch.GetUserReadyInfoRes;
import net.ihago.ymicro.api.interactivegamematch.InviteNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class UtilsKt {

    public static final class a implements com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a {
        final /* synthetic */ WorldFightingService a;
        final /* synthetic */ InviteNotify b;

        a(WorldFightingService r1, InviteNotify r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a
        public void onError(int r3, @Nullable String r4) {
            m.d("WorldFightingService", "switch mode failed code: " + r3 + " , msg: " + r4, new Object[0]);
            UtilsKt.k(this.a, this.b, 3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a
        public void onSuccess() {
            m.l("WorldFightingService", "switch mode succeed.", new Object[0]);
            this.a.f().setSendAcceptInviteEvent(new c(this.b));
        }
    }

    public static /* synthetic */ void a(WorldFightingService r0, InviteNotify r1, Function0 r2, w1 r3) {
        d(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void b(WorldFightingService r0, GameInfo r1, EnterParam.d r2) {
        j(r0, r1, r2);
    }

    public static final void c(@NotNull final WorldFightingService r1, @NotNull j r2, @NotNull final InviteNotify r3, @NotNull final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "notify");
        Intrinsics.checkNotNullParameter(r4, "next");
        r2.T2().zc(1, new d(r1, r3, r4));
    }

    private static final void d(WorldFightingService r1, InviteNotify r2, Function0 r3, w1 r4) {
        Intrinsics.checkNotNullParameter(r1, "$this_afterSitDown");
        Intrinsics.checkNotNullParameter(r2, "$notify");
        Intrinsics.checkNotNullParameter(r3, "$next");
        if (r4 != null) goto L5;
    L8:
        m.d("WorldFightingService", "request sit down failed.", new Object[0]);
        k(r1, r2, 3);
        return;
    L5:
        if (r4.b() < 0) goto L8;
        r3.invoke();
    }

    public static final void e(@NotNull WorldFightingService r1, @Nullable j r2, @NotNull InviteNotify r3, @NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r3, "notify");
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        r1.p(new UtilsKt$exitCurrentAndCreateRoom$1(r2, r1, r4, r3));
    }

    @NotNull
    public static final String f(@NotNull GetUserReadyInfoRes r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return "GetUserReadyInfoRes(state=" + r2.state + ", self_cid=" + r2.self_cid + ", opposite_uid=" + r2.opposite_uid + ", opposite_cid=" + r2.opposite_cid + ", match_type=" + r2.match_type + ", red_team_uid=" + r2.red_team_uid + ')';
    }

    @NotNull
    public static final String g(@NotNull InviteNotify r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return "InviteNotify(inviter=" + r2.inviter + ", invitee=" + r2.invitee + ", invite_id='" + r2.invite_id + "', gid='" + r2.gid + "')";
    }

    public static final boolean h(@NotNull WorldFightingService r7, @NotNull j r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "channel");
        List<Long> r9 = r8.T2().g6().getSeatUidsList();
        if (r9 != null) goto L5;
        r9 = r.m();
    L5:
        Iterator<T> r10 = r9.iterator();
    L7:
        if (r10.hasNext() == false) goto L14;
        Object r11 = r10.next();
        Long r2 = (Long) r11;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if (r2.longValue() <= 0) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L7;
    L15:
        Long r12 = (Long) r11;
        long r4 = com.yy.appbase.account.b.n();
        if (r12 != null) goto L19;
    L21:
        return false;
    L19:
        if (r12.longValue() != r4) goto L21;
        return true;
    L11:
        r3 = false;
        goto L12
    L14:
        r11 = null;
        goto L15
    }

    public static final boolean i(@NotNull WorldFightingService r3, @NotNull j r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "channel");
        if (Intrinsics.c(r4.R2().yf().getPluginId(), "wangguojizhan_yuyinfang") == false) goto L12;
        RoomState r5 = r3.f().getPlayInfo().a();
        m.l("WorldFightingService", "hasWorldFightingStared state: " + r5, new Object[0]);
        if (r5 != RoomState.Ready) goto L8;
    L9:
        return true;
    L8:
        if (r5 == RoomState.Playing) goto L9;
        return false;
    L12:
        return false;
    }

    private static final void j(WorldFightingService r7, GameInfo r8, EnterParam.d r9) {
        String r10 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).nick;
        Intrinsics.checkNotNullExpressionValue(r10, "serviceOf<IUserInfoServi…ccountUtil.getUid()).nick");
        String r11 = x0.l(R.string.tips_channel_owner, new Object[]{r10});
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put("plugin_launcher", String.valueOf(com.yy.appbase.account.b.n()));
        PluginInfo.Builder r2 = new PluginInfo.Builder().type(Integer.valueOf(com.yy.hiyo.channel.cbase.utils.a.c(r8))).pid(r8.gid);
        String r3 = r8.getModulerVer();
        if (r3 == null) goto L7;
        Long r4 = h.p(r3);
        if (r4 == null) goto L7;
        long r5 = r4.longValue();
    L8:
        EnterParam r12 = EnterParam.of("").Z(23).a0(new EntryInfo(FirstEntType.CREATE_CHANNEL, null, null, 6, null)).w0(new ShowInfo.Builder().show_type(1).enter_mode(Integer.valueOf(ChannelEnterMode.CEM_FREE.getValue())).lock_enter_mode(Integer.valueOf(ChannelLockEnterMode.CLEM_ONLY_GUEST_PASSWORD.getValue())).plugin_info(r2.ver(Long.valueOf(r5)).templ(Long.valueOf(r8.getRoomTemplate())).ext(r1.toString()).build()).name(r11).build()).W(r9).V();
        Message r13 = Message.obtain();
        r13.what = com.yy.appbase.a.d.f;
        r13.obj = r12;
        v.r().v(r13);
        return;
    L7:
        r5 = 0;
        goto L8
    }

    public static final void k(@NotNull WorldFightingService r8, @NotNull InviteNotify r9, int r10) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "notify");
        Long r0 = r9.inviter;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.inviter");
        long r3 = r0.longValue();
        String r5 = r9.invite_id;
        Intrinsics.checkNotNullExpressionValue(r5, "notify.invite_id");
        String r6 = r9.gid;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.gid");
        r8.oL(r3, r5, r6, r10);
    }

    public static final boolean l(@NotNull WorldFightingService r4, @NotNull j r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "channel");
        m1 r6 = (m1) r.j0(r5.T2().E());
        if (r6 != null) goto L5;
        return false;
    L5:
        if (r6.b <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static final boolean m(@NotNull WorldFightingService r1, @NotNull j r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "channel");
        if (r2.R2().yf().mode == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static final boolean n(@NotNull WorldFightingService r1, @NotNull j r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "channel");
        ChannelPluginData r3 = r2.R2().yf();
        if (r3.mode == 103) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(r3.getId(), "wangguojizhan_yuyinfang") == false) goto L7;
        return true;
    }

    public static final boolean o(@NotNull WorldFightingService r1, @NotNull j r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "channel");
        if (r2.R2().yf().mode != 10) goto L5;
        return true;
    L5:
        return false;
    }

    public static final void p(@NotNull WorldFightingService r3, @NotNull j r4, @NotNull InviteNotify r5, @NotNull GameInfo r6) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "channel");
        Intrinsics.checkNotNullParameter(r5, "notify");
        Intrinsics.checkNotNullParameter(r6, "gameInfo");
        com.yy.hiyo.channel.base.bean.plugins.c r0 = new com.yy.hiyo.channel.base.bean.plugins.c();
        r0.a = 103;
        r0.b = r6.gid;
        r0.c = r6.getRoomTemplate();
        String r1 = r6.getModulerVer();
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        long r7 = 0;
    L12:
        r0.d = r7;
        r4.R2().s6(r0, new a(r3, r5));
        return;
    L11:
        String r8 = r6.getModulerVer();
        Intrinsics.checkNotNullExpressionValue(r8, "gameInfo.modulerVer");
        r7 = Long.parseLong(r8);
        goto L12
    L5:
        if (h.C(r1) == true) goto L8;
        r2 = false;
        goto L9
    }
}
