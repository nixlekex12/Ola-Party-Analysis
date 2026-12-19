package com.yy.hiyo.channel.creator;

import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import biz.ChannelEnterMode;
import biz.ChannelLockEnterMode;
import biz.PluginInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ShowInfo;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyCreateManager implements com.yy.framework.core.t {

    @NotNull
    public static final a c = null;

    @NotNull
    private final c0 a;

    @NotNull
    private final q b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;
        final /* synthetic */ Function0<Unit> b;

        b(com.yy.hiyo.channel.base.service.j r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.framework.core.v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a.e());
            this.b.invoke();
        }
    }

    static {
        c = new a(null);
    }

    public PartyCreateManager(@NotNull c0 r2) {
        Intrinsics.checkNotNullParameter(r2, "serviceManager");
        this.a = r2;
        this.b = new q(r2);
    }

    public static final /* synthetic */ String a(PartyCreateManager r0, Message r1) {
        return r0.n(r1);
    }

    public static final /* synthetic */ String b(PartyCreateManager r0, String r1) {
        return r0.o(r1);
    }

    public static final /* synthetic */ q c(PartyCreateManager r0) {
        return r0.b;
    }

    public static final /* synthetic */ String d(PartyCreateManager r0, String r1) {
        return r0.q(r1);
    }

    private final String n(Message r4) {
        String r5 = (String) r4.getData().get("name");
        String r0 = "";
        if (r5 != null) goto L6;
        r5 = "";
    L6:
        if (TextUtils.isEmpty(r5) == false) goto L22;
        com.yy.hiyo.channel.creator.bean.d r6 = (com.yy.hiyo.channel.creator.bean.d) com.yy.base.utils.json.a.j(d1.o("key_last_create_3d_fill_in_info"), com.yy.hiyo.channel.creator.bean.d.class);
        if (r6 != null) goto L10;
    L13:
        com.yy.appbase.service.g0 r7 = (com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class);
        if (r7 == null) goto L20;
        UserInfoKS r8 = r7.u3(com.yy.appbase.account.b.n());
        if (r8 == null) goto L20;
        String r9 = r8.nick;
        if (r9 == null) goto L20;
        r0 = r9;
    L20:
        String r10 = x0.l(R.string.auto_create_3d_party_name, new Object[]{r0});
        Intrinsics.checkNotNullExpressionValue(r10, "{\n                val ni…          )\n            }");
        return r10;
    L10:
        if (TextUtils.isEmpty(r6.c()) == true) goto L13;
        return r6.c();
    L22:
        return r5;
    }

    private final String o(String r3) {
        com.yy.hiyo.channel.creator.bean.d r0 = (com.yy.hiyo.channel.creator.bean.d) com.yy.base.utils.json.a.j(d1.o("key_last_create_3d_fill_in_info"), com.yy.hiyo.channel.creator.bean.d.class);
        if (r0 != null) goto L5;
        return r3;
    L5:
        if (TextUtils.isEmpty(r0.c()) == false) goto L7;
        return r3;
    L7:
        if (TextUtils.isEmpty(r0.b()) == true) goto L12;
        String r4 = r0.b();
        Intrinsics.e(r4);
        return r4;
    L12:
        return r3;
    }

    private final String p() {
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class);
        if (r0 == null) goto L9;
        UserInfoKS r1 = r0.u3(com.yy.appbase.account.b.n());
        if (r1 == null) goto L9;
        String r2 = r1.nick;
        if (r2 == null) goto L9;
    L10:
        String r3 = x0.l(R.string.modify_default_channel_name, new Object[]{r2});
        Intrinsics.checkNotNullExpressionValue(r3, "getString(\n             …       nickName\n        )");
        return r3;
    L9:
        r2 = "";
        goto L10
    }

    private final String q(String r4) {
        c0 r0 = ServiceManagerProxy.d();
        String r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L7;
        GameInfo r5 = r2.getGameInfoByIdWithType(r4, GameInfoSource.IN_VOICE_ROOM);
    L8:
        if (r5 == null) goto L10;
        r1 = r5.getGname();
    L10:
        if (r1 != null) goto L13;
        return "";
    L13:
        return r1;
    L7:
        r5 = null;
        goto L8
    }

    private final void s() {
        String r0 = new JSONObject(j0.e(kotlin.o.a("enterSuccess", Boolean.TRUE))).toString();
        Intrinsics.checkNotNullExpressionValue(r0, "JSONObject(mapOf(\n      …rue\n        )).toString()");
        String r1 = BaseJsParam.dataParam(r0).toString();
        Intrinsics.checkNotNullExpressionValue(r1, "dataParam(post).toString()");
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        ((com.yy.appbase.service.h0) r2.U(com.yy.appbase.service.h0.class)).Ih("", com.yy.appbase.web.h.q, r1);
    }

    private final void t(com.yy.hiyo.channel.base.service.j r2, Message r3, com.yy.framework.core.ui.dialog.frame.h r4, Function0<Unit> r5) {
        this.b.h(r2, r4, new b(r2, r5));
    }

    public final void e(@NotNull Message r11, @NotNull com.yy.framework.core.ui.dialog.frame.h r12, @NotNull Function0<Unit> r13) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r12, "dialogManager");
        Intrinsics.checkNotNullParameter(r13, "checkCb");
        c0 r0 = ServiceManagerProxy.c();
        String r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r2 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r3 = r2.T0();
    L8:
        Uri r4 = (Uri) r11.getData().getParcelable("uri");
        if (r4 == null) goto L12;
        String r5 = r4.getQueryParameter("gameExtend");
        if (r5 == null) goto L12;
    L13:
        Object r6 = r11.getData().get("sceneUpgrade");
        if ((r6 instanceof Boolean) == false) goto L16;
        Boolean r7 = (Boolean) r6;
    L18:
        if (r7 == null) goto L20;
        boolean r8 = r7.booleanValue();
    L21:
        boolean r9 = true;
        if (r8 == false) goto L24;
    L27:
        boolean r10 = true;
    L28:
        boolean r14 = Intrinsics.c(r5, "openPhoto");
        Object r15 = r11.getData().get("gid");
        Intrinsics.f(r15, "null cannot be cast to non-null type kotlin.String");
        String r16 = (String) r15;
        Object r17 = r11.getData().get("usedGid");
        Boolean r18 = Boolean.TRUE;
        if (Intrinsics.c(r17, r18) == false) goto L32;
        r16 = o(r16);
    L32:
        if (TextUtils.isEmpty(r16) == false) goto L35;
        return;
    L35:
        if (Intrinsics.c(r11.getData().get("skipConfirm"), r18) == false) goto L38;
        r13.invoke();
        return;
    L38:
        if (r3 == null) goto L52;
        com.yy.hiyo.channel.base.service.plugin.a r19 = r3.R2();
        if (r19 == null) goto L46;
        ChannelPluginData r20 = r19.yf();
        if (r20 == null) goto L46;
        if (r20.mode != 19) goto L46;
        boolean r21 = true;
    L47:
        if (r21 == false) goto L52;
        if (Intrinsics.c(r11.getData().get("openDress"), r18) == false) goto L52;
        Message r110 = Message.obtain();
        r110.what = com.yy.appbase.a.d.a;
        Bundle r111 = new Bundle();
        r111.putBoolean("openDress", true);
        r110.setData(r111);
        com.yy.framework.core.v.r().v(r110);
        return;
    L46:
        r21 = false;
    L52:
        if (r3 == null) goto L114;
        com.yy.hiyo.channel.base.service.plugin.a r22 = r3.R2();
        if (r22 == null) goto L60;
        ChannelPluginData r23 = r22.yf();
        if (r23 == null) goto L60;
        if (r23.mode != 1) goto L60;
        boolean r24 = true;
    L61:
        if (r24 == true) goto L114;
        com.yy.hiyo.channel.base.service.d1 r25 = r3.t3();
        if (r25 != null) goto L65;
    L67:
        boolean r26 = false;
    L69:
        if (r26 == false) goto L98;
        com.yy.hiyo.channel.base.service.plugin.a r27 = r3.R2();
        if (r27 == null) goto L75;
        ChannelPluginData r28 = r27.yf();
        if (r28 == null) goto L75;
        String r29 = r28.getPluginId();
    L77:
        if (Intrinsics.c(r29, r16) == false) goto L98;
        com.yy.base.logger.m.l("ChannelCreateManager", "same room", new Object[0]);
        Long r112 = (Long) r11.getData().get("imTargetUid");
        if (r112 != null) goto L81;
    L83:
        Boolean r113 = (Boolean) r11.getData().get("mini");
        Boolean r114 = (Boolean) r11.getData().get("gameCardList");
        com.yy.framework.core.v.r().a(com.yy.appbase.a.d.a);
        if (r113 == null) goto L91;
        if (r114 == null) goto L91;
        if (r113.booleanValue() == true) goto L91;
        if (r114.booleanValue() == false) goto L91;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.d.U0);
    L91:
        if (r10 == true) goto L93;
        if (r14 == true) goto L93;
        return;
    L93:
        if (r10 == false) goto L95;
        Message r115 = Message.obtain();
        r115.what = com.yy.hiyo.channel.cbase.d.N;
        r115.obj = r18;
        com.yy.framework.core.v.r().v(r115);
    L95:
        if (r14 == false) goto L117;
        com.yy.framework.core.v.r().a(com.yy.hiyo.channel.cbase.d.O);
        return;
    L117:
        return;
    L81:
        if (r112.longValue() == 0) goto L83;
        String r116 = r3.e();
        Intrinsics.checkNotNullExpressionValue(r116, "channel.channelId");
        r(r116, r112.longValue());
    L75:
        r29 = null;
    L98:
        com.yy.hiyo.channel.base.service.d1 r30 = r3.t3();
        if (r30 != null) goto L101;
    L103:
        r9 = false;
    L104:
        if (r9 == true) goto L112;
        com.yy.hiyo.channel.base.service.plugin.a r31 = r3.R2();
        if (r31 == null) goto L111;
        ChannelPluginData r32 = r31.yf();
        if (r32 == null) goto L111;
        r1 = r32.getPluginId();
    L111:
        if (Intrinsics.c(r1, r16) == true) goto L114;
    L112:
        com.yy.base.logger.m.l("ChannelCreateManager", "createMyRoomFromUri current room", new Object[0]);
        t(r3, r11, r12, r13);
        return;
    L101:
        if (r30.S1() == true) goto L103;
    L65:
        if (r25.S1() != true) goto L67;
        r26 = true;
    L60:
        r24 = false;
    L114:
        r13.invoke();
        return;
    L24:
        if (Intrinsics.c(r5, "sceneUpgrade") == true) goto L27;
        r10 = false;
        goto L28
    L20:
        r8 = false;
        goto L21
    L16:
        r7 = null;
    L12:
        r5 = "";
    L7:
        r3 = null;
        goto L8
    }

    public final void f(@NotNull final Message r2, @NotNull com.yy.framework.core.ui.dialog.frame.h r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r3, "dialogManager");
        e(r2, r3, new PartyCreateManager$create3DPartyFromUri$1(r2, this));
    }

    public final void g(@NotNull String r19) {
        Intrinsics.checkNotNullParameter(r19, "gid");
        String r7 = d1.p("key_exit_channel_name", p());
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        Integer r8 = null;
        if (r2 == null) goto L5;
        GameInfo r3 = r2.getGameInfoByIdWithType(r19, GameInfoSource.IN_VOICE_ROOM);
    L6:
        if (r3 != null) goto L11;
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L10;
        r3 = r0.getGameInfoByGid(r19);
        goto L11
    L10:
        r3 = null;
    L11:
        GameInfo r9 = r3;
        com.yy.hiyo.channel.creator.bean.g r10 = new com.yy.hiyo.channel.creator.bean.g(r19, 300, "GAME", 0, 8, null);
        r10.j(r9);
        PluginInfo r1 = this.b.f(r10);
        ShowInfo r4 = new ShowInfo.Builder().show_type(1).name(r7).enter_mode(1).lock_enter_mode(2).plugin_info(r1).build();
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.d.f;
        EnterParam r6 = EnterParam.obtain("", EnterParam.e.p);
        if (r9 == null) goto L14;
        r6.gameInfo = new com.yy.hiyo.channel.base.c(r9.gid, r9.getRoomTemplate(), r9.getModulerVer());
    L14:
        r6.entryInfo = new EntryInfo(FirstEntType.CREATE_CHANNEL, null, null, 6, null);
        StringBuilder r11 = new StringBuilder();
        r11.append("showInfo channelName: ");
        r11.append(r4.name);
        r11.append(" pluginInfoType:");
        if (r1 == null) goto L17;
        r8 = r1.type;
    L17:
        r11.append(r8);
        com.yy.base.logger.m.l("ChannelCreateManager", r11.toString(), new Object[0]);
        r6.showInfo = r4;
        r5.obj = r6;
        com.yy.framework.core.v.r().v(r5);
        return;
    L5:
        r3 = null;
        goto L6
    }

    public final void h(@NotNull Message r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
        String r10 = r9.getData().getString("game_id", "");
        GameInfo r0 = ((com.yy.hiyo.game.service.i) this.a.U(com.yy.hiyo.game.service.i.class)).getGameInfoByIdWithType(r10, GameInfoSource.IN_VOICE_ROOM);
        if (r0 != null) goto L5;
        return;
    L5:
        JSONObject r2 = com.yy.base.utils.json.a.e();
        r2.put("plugin_launcher", String.valueOf(com.yy.appbase.account.b.n()));
        PluginInfo.Builder r11 = new PluginInfo.Builder().type(Integer.valueOf(com.yy.hiyo.channel.cbase.utils.a.c(r0))).pid(r10);
        String r3 = r0.getModulerVer();
        if (r3 == null) goto L10;
        Long r4 = kotlin.text.h.p(r3);
        if (r4 == null) goto L10;
        long r5 = r4.longValue();
    L11:
        EnterParam r12 = EnterParam.of("").Z(209).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, null, null, 6, null)).w0(new ShowInfo.Builder().show_type(1).enter_mode(Integer.valueOf(ChannelEnterMode.CEM_FREE.getValue())).lock_enter_mode(Integer.valueOf(ChannelLockEnterMode.CLEM_ONLY_GUEST_PASSWORD.getValue())).plugin_info(r11.ver(Long.valueOf(r5)).templ(Long.valueOf(r0.getRoomTemplate())).ext(r2.toString()).build()).name(p()).build()).V();
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        r1.obj = r12;
        com.yy.framework.core.v.r().v(r1);
        return;
    L10:
        r5 = 0;
        goto L11
    }

    public final void i(@NotNull final Message r2, @NotNull com.yy.framework.core.ui.dialog.frame.h r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r3, "dialogManager");
        e(r2, r3, new PartyCreateManager$createMyRoomFromUri$1(r2, this));
    }

    public final void j(@NotNull Message r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
        String r0 = r9.getData().getString("plugin_id", "");
        String r1 = r9.getData().getString("group_id", "");
        String r10 = r9.getData().getString("room_name", "");
        GameInfo r3 = ((com.yy.hiyo.game.service.i) this.a.U(com.yy.hiyo.game.service.i.class)).getGameInfoByIdWithType(r0, GameInfoSource.IN_VOICE_ROOM);
        if (r3 != null) goto L5;
        return;
    L5:
        int r4 = com.yy.hiyo.channel.cbase.utils.a.c(r3);
        JSONObject r5 = com.yy.base.utils.json.a.e();
        r5.put("plugin_launcher", String.valueOf(com.yy.appbase.account.b.n()));
        PluginInfo.Builder r2 = new PluginInfo.Builder().type(Integer.valueOf(r4)).pid(r0);
        String r6 = r3.getModulerVer();
        if (r6 == null) goto L10;
        Long r7 = kotlin.text.h.p(r6);
        if (r7 == null) goto L10;
        long r8 = r7.longValue();
    L11:
        EnterParam r11 = EnterParam.of("").Z(191).w0(new ShowInfo.Builder().show_type(1).name(r10).enter_mode(Integer.valueOf(ChannelEnterMode.CEM_FREE.getValue())).lock_enter_mode(Integer.valueOf(ChannelLockEnterMode.CLEM_ONLY_GUEST_PASSWORD.getValue())).plugin_info(r2.ver(Long.valueOf(r8)).templ(Long.valueOf(r3.getRoomTemplate())).ext(r5.toString()).build()).build()).a0(new EntryInfo(FirstEntType.CREATE_CHANNEL, null, null, 6, null)).U(r1).V();
        Message r12 = Message.obtain();
        r12.what = com.yy.appbase.a.d.f;
        r12.obj = r11;
        com.yy.framework.core.v.r().v(r12);
        return;
    L10:
        r8 = 0;
        goto L11
    }

    public final void k(@NotNull Message r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.MessageBody.MSG);
        long r2 = 0;
        long r0 = r14.getData().getLong("uid", 0);
        String r4 = r14.getData().getString("gid", "");
        String r5 = r14.getData().getString("room_name", "");
        int r15 = r14.getData().getInt("discover_page_type", 0);
        com.yy.hiyo.game.service.i r7 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r7 == null) goto L21;
        GameInfo r8 = r7.getGameInfoByIdWithType(r4, GameInfoSource.IN_VOICE_ROOM);
        if (r8 == null) goto L22;
        int r9 = com.yy.hiyo.channel.cbase.utils.a.c(r8);
        JSONObject r10 = com.yy.base.utils.json.a.e();
        r10.put("plugin_launcher", String.valueOf(com.yy.appbase.account.b.n()));
        PluginInfo.Builder r6 = new PluginInfo.Builder().type(Integer.valueOf(r9)).pid(r4);
        String r11 = r8.getModulerVer();
        if (r11 == null) goto L12;
        Long r12 = kotlin.text.h.p(r11);
        if (r12 == null) goto L12;
        r2 = r12.longValue();
    L12:
        ShowInfo r3 = new ShowInfo.Builder().show_type(1).name(r5).enter_mode(Integer.valueOf(ChannelEnterMode.CEM_FREE.getValue())).lock_enter_mode(Integer.valueOf(ChannelLockEnterMode.CLEM_ONLY_GUEST_PASSWORD.getValue())).plugin_info(r6.ver(Long.valueOf(r2)).templ(Long.valueOf(r8.getRoomTemplate())).ext(r10.toString()).build()).build();
        if (r15 != 1) goto L15;
        EntryInfo r16 = new EntryInfo(FirstEntType.DISCOVER_TAB, "1", null, 4, null);
    L19:
        Message r13 = Message.obtain();
        r13.what = com.yy.appbase.a.d.f;
        EnterParam r17 = EnterParam.obtain("", 178);
        r17.showInfo = r3;
        r17.enterUid = r0;
        r17.entryInfo = r16;
        r13.obj = r17;
        com.yy.framework.core.v.r().v(r13);
        com.yy.hiyo.channel.base.hiido.a.a.q(5);
        return;
    L15:
        if (r15 == 2) goto L17;
        r16 = new EntryInfo(FirstEntType.CREATE_CHANNEL, null, null, 6, null);
        goto L19
    L17:
        r16 = new EntryInfo(FirstEntType.DISCOVER_TAB, "4", "1");
        goto L19
    L22:
        return;
    }

    public final void l(@NotNull Message r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.MSG);
        String r0 = r10.getData().getString("gid", "");
        String r1 = r10.getData().getString("room_name", "");
        String r3 = r10.getData().getString("parentCid", "");
        String r11 = r10.getData().getString("card_id", "");
        com.yy.hiyo.game.service.i r4 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r4 == null) goto L15;
        GameInfo r5 = r4.getGameInfoByIdWithType(r0, GameInfoSource.IN_VOICE_ROOM);
        if (r5 == null) goto L16;
        int r6 = com.yy.hiyo.channel.cbase.utils.a.c(r5);
        JSONObject r7 = com.yy.base.utils.json.a.e();
        r7.put("plugin_launcher", String.valueOf(com.yy.appbase.account.b.n()));
        PluginInfo.Builder r2 = new PluginInfo.Builder().type(Integer.valueOf(r6)).pid(r0);
        String r8 = r5.getModulerVer();
        if (r8 == null) goto L12;
        Long r9 = kotlin.text.h.p(r8);
        if (r9 == null) goto L12;
        long r12 = r9.longValue();
    L13:
        ShowInfo r13 = new ShowInfo.Builder().show_type(2).channel_cid(r3).name(r1).enter_mode(Integer.valueOf(ChannelEnterMode.CEM_FREE.getValue())).lock_enter_mode(Integer.valueOf(ChannelLockEnterMode.CLEM_ONLY_GUEST_PASSWORD.getValue())).plugin_info(r2.ver(Long.valueOf(r12)).templ(Long.valueOf(r5.getRoomTemplate())).ext(r7.toString()).build()).build();
        Message r14 = Message.obtain();
        r14.what = com.yy.appbase.a.d.f;
        EnterParam r15 = EnterParam.obtain("", 192);
        r15.showInfo = r13;
        r15.entryInfo = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "17", null, 4, null);
        HashMap<String, Object> r16 = r15.extra;
        Intrinsics.checkNotNullExpressionValue(r16, "enterParam.extra");
        r16.put("create_team_up_from_channel", Boolean.TRUE);
        HashMap<String, Object> r17 = r15.extra;
        Intrinsics.checkNotNullExpressionValue(r17, "enterParam.extra");
        r17.put("key_team_up_card_id", r11);
        r14.obj = r15;
        com.yy.framework.core.v.r().v(r14);
        return;
    L12:
        r12 = 0;
        goto L13
    L16:
        return;
    }

    public final void m(@NotNull Message r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.MessageBody.MSG);
        Object r0 = r14.getData().get("gid");
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.String");
        String r3 = (String) r0;
        Object r1 = r14.getData().get(RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        String r2 = (String) r1;
        Object r4 = r14.getData().get("groupParty");
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r9 = ((Boolean) r4).booleanValue();
        Object r5 = r14.getData().get("mini");
        GameInfo r6 = null;
        if ((r5 instanceof Boolean) == false) goto L5;
        Boolean r7 = (Boolean) r5;
    L6:
        if (r7 == null) goto L8;
        boolean r10 = r7.booleanValue();
    L10:
        if ((r14.getData().get("channelName") instanceof String) == false) goto L12;
        Object r15 = r14.getData().get("channelName");
        Intrinsics.f(r15, "null cannot be cast to non-null type kotlin.String");
        String r16 = (String) r15;
    L14:
        if (TextUtils.isEmpty(r16) == false) goto L16;
        r16 = x0.k(R.string.title_mlbb_default_room_name);
    L16:
        com.yy.hiyo.game.service.i r8 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r8 == null) goto L19;
        r6 = r8.getGameInfoByIdWithType(r3, GameInfoSource.IN_VOICE_ROOM);
    L19:
        com.yy.hiyo.channel.creator.bean.g r12 = new com.yy.hiyo.channel.creator.bean.g(r3, 400, "GAME", 0, 8, null);
        r12.j(r6);
        PluginInfo r11 = this.b.f(r12);
        ShowInfo.Builder r13 = new ShowInfo.Builder();
        if (r9 == false) goto L22;
        r13.show_type(2);
        r13.channel_cid(r2);
    L23:
        r13.name(r16);
        r13.enter_mode(Integer.valueOf(ChannelEnterMode.CEM_FREE.getValue()));
        r13.lock_enter_mode(Integer.valueOf(ChannelLockEnterMode.CLEM_ONLY_GUEST_PASSWORD.getValue()));
        r13.plugin_info(r11);
        ShowInfo r17 = r13.build();
        Message r18 = Message.obtain();
        r18.what = com.yy.appbase.a.d.f;
        if (r9 == false) goto L26;
        int r19 = EnterParam.e.t;
    L27:
        EnterParam r20 = EnterParam.obtain("", r19);
        r20.backRoomId = r2;
        r20.showInfo = r17;
        r20.entryInfo = new EntryInfo(FirstEntType.CREATE_CHANNEL, null, null, 6, null);
        HashMap<String, Object> r110 = r20.extra;
        Intrinsics.checkNotNullExpressionValue(r110, "enterParam.extra");
        r110.put("create_mini_window", Boolean.valueOf(r10));
        r18.obj = r20;
        com.yy.framework.core.v.r().v(r18);
        return;
    L26:
        r19 = 178;
        goto L27
    L22:
        r13.show_type(1);
        goto L23
    L12:
        r16 = "";
        goto L14
    L8:
        r10 = false;
        goto L10
    L5:
        r7 = null;
        goto L6
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.NOTIFICATION);
        Object r0 = r7.b;
        if (r0 == null) goto L17;
        int r1 = com.yy.appbase.notify.a.H;
        if (r1 == r7.a) goto L7;
        return;
    L7:
        if ((r0 instanceof String) == false) goto L19;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.String");
        String r2 = (String) r0;
        if (r.e(r2) == false) goto L11;
        return;
    L11:
        Long r8 = (Long) ((com.yy.hiyo.channel.base.l) this.a.U(com.yy.hiyo.channel.base.l.class)).tm(r2).v().extra.get("send_create_room_im");
        if (r8 == null) goto L20;
        z.i().t(r1, this);
        s();
        if (r8.longValue() == 0) goto L21;
        r(r2, r8.longValue());
        q.b.a(r2);
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    }

    public final void r(@NotNull String r21, long r22) {
        Intrinsics.checkNotNullParameter(r21, RemoteMessageConst.Notification.CHANNEL_ID);
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        String r2 = null;
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r3 = r1.tm(r21);
        if (r3 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r4 = r3.R2();
        if (r4 == null) goto L11;
        ChannelPluginData r5 = r4.yf();
        if (r5 == null) goto L11;
        String r17 = r5.getPluginId();
    L12:
        com.yy.hiyo.channel.base.service.j r6 = r1.tm(r21);
        if (r6 == null) goto L21;
        com.yy.hiyo.channel.base.service.y r7 = r6.x();
        if (r7 == null) goto L21;
        ChannelDetailInfo r8 = r7.a1();
        if (r8 == null) goto L21;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L21;
        String r10 = r9.name;
    L22:
        com.yy.hiyo.channel.base.service.j r11 = r1.tm(r21);
        if (r11 == null) goto L29;
        com.yy.hiyo.channel.base.service.plugin.a r12 = r11.R2();
        if (r12 == null) goto L29;
        ChannelPluginData r13 = r12.yf();
        if (r13 == null) goto L29;
        int r19 = r13.mode;
    L30:
        com.yy.hiyo.channel.base.service.j r14 = r1.tm(r21);
        if (r14 == null) goto L56;
        com.yy.hiyo.channel.base.service.y r15 = r14.x();
        if (r15 == null) goto L56;
        ChannelDetailInfo r16 = r15.a1();
        if (r16 == null) goto L56;
        ChannelInfo r18 = r16.baseInfo;
        if (r18 == null) goto L56;
        String r20 = r18.avatar;
        if (r20 == null) goto L56;
        if (r20.length() != 0) goto L43;
        boolean r23 = true;
    L44:
        if (r23 == false) goto L55;
        com.yy.hiyo.channel.base.service.j r24 = r1.tm(r21);
        if (r24 == null) goto L54;
        com.yy.hiyo.channel.base.service.y r25 = r24.x();
        if (r25 == null) goto L54;
        ChannelDetailInfo r26 = r25.a1();
        if (r26 == null) goto L54;
        ChannelInfo r27 = r26.baseInfo;
        if (r27 == null) goto L54;
        r2 = r27.roomAvatar;
    L54:
        r20 = r2;
    L55:
        String r110 = r20;
    L57:
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r28 = com.yy.hiyo.im.n.a.L(r22, "", "", r21, r10, "", null, false, "", "", "", "", r110, "", "", r17, "", r19);
        com.yy.hiyo.im.l r29 = ((com.yy.hiyo.im.r) this.a.U(com.yy.hiyo.im.r.class)).wx();
        Intrinsics.checkNotNullExpressionValue(r29, "serviceManager.getServic…::class.java).sendService");
        com.yy.hiyo.im.l.a.a(r29, (com.yy.hiyo.im.base.m) r28.first, (ImMessageDBBean) r28.second, null, 4, null);
        return;
    L43:
        r23 = false;
    L56:
        r110 = null;
    L29:
        r19 = -1;
    L21:
        r10 = null;
    L11:
        r17 = null;
        goto L12
    }
}
