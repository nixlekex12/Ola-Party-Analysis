package com.yy.hiyo.channel.creator;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import biz.PluginInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.config.p1;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.x;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.bean.ChannelCoverData;
import com.yy.hiyo.channel.creator.bean.RoomCreateData;
import com.yy.hiyo.channel.creator.bean.RoomPermissionData;
import com.yy.hiyo.channel.creator.share.RoomCreatorShareHelper;
import com.yy.hiyo.channel.creator.window.RoomCreateWindow;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.mvp.base.r;
import com.yy.hiyo.proto.GlobalBanInterface;
import com.yy.mediaservice.d0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ShowInfo;
import net.ihago.channel.srv.mgr.ShowPageTab;
import net.ihago.channel.srv.paidshow.ConfigInfo;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RoomCreatorController extends r implements p {

    @NotNull
    public static final a C = null;

    @NotNull
    private final kotlin.j A;

    @NotNull
    private final x B;

    @Nullable
    private RoomCreateWindow b;
    private boolean c;

    @NotNull
    private androidx.lifecycle.t<ChannelCoverData> d;

    @NotNull
    private String f;

    @NotNull
    private String g;
    private int h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;

    @Nullable
    private com.yy.hiyo.channel.creator.bean.g m;
    private long n;
    private long o;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.creator.bean.g> p;
    private boolean q;

    @NotNull
    private final q r;
    private int s;

    @NotNull
    private final kotlin.j t;

    @NotNull
    private final com.yy.hiyo.channel.creator.a u;

    @NotNull
    private final PartyCreateManager v;

    @NotNull
    private final com.yy.base.event.kvo.helper.a w;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> x;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> y;

    @NotNull
    private final m0 z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ RoomCreatorController a;
        final /* synthetic */ com.yy.hiyo.channel.base.bean.create.a b;

        b(RoomCreatorController r1, com.yy.hiyo.channel.base.bean.create.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @NotNull String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r13, @NotNull Object... r14) {
            Intrinsics.checkNotNullParameter(r14, "ext");
            if (r14.length != 0) goto L5;
            boolean r15 = true;
        L6:
            String r2 = "";
            if ((!r15) == true) goto L9;
            String r16 = "";
        L19:
            z r17 = z.i();
            int r0 = com.yy.appbase.notify.a.x0;
            com.yy.appbase.notify.notifyobj.a r1 = new com.yy.appbase.notify.notifyobj.a(r2, this.b.t);
            r1.d(r16);
            Unit r18 = Unit.a;
            r17.l(y.b(r0, r1));
            return;
        L9:
            if ((r14[0] instanceof String) == false) goto L11;
            boolean r19 = ((com.yy.hiyo.channel.base.l) this.a.getServiceManager().U(com.yy.hiyo.channel.base.l.class)).ox();
            RoomTrack r4 = RoomTrack.INSTANCE;
            Object r5 = r14[0];
            Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.String");
            r4.reportNewChannelSuccess((String) r5, "", String.valueOf(com.yy.appbase.account.b.n()), String.valueOf(this.b.j), String.valueOf(this.b.C), !r19);
            Object r110 = r14[0];
            Intrinsics.f(r110, "null cannot be cast to non-null type kotlin.String");
            String r111 = (String) r110;
        L13:
            if (r14.length <= 1) goto L17;
            Object r112 = r14[1];
            if ((r112 instanceof String) == false) goto L17;
            Intrinsics.f(r112, "null cannot be cast to non-null type kotlin.String");
            r2 = (String) r112;
        L17:
            String r11 = r2;
            r2 = r111;
            r16 = r11;
            goto L19
        L11:
            r111 = "";
            goto L13
        L5:
            r15 = false;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<Map<Long, ? extends Boolean>> {
        final /* synthetic */ RoomCreatorController a;

        c(RoomCreatorController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Map<Long, ? extends Boolean> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            RoomCreatorController.CO(this.a).n(null);
        }

        public void a(@Nullable Map<Long, Boolean> r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (r4 == null) goto L7;
            Boolean r6 = r4.get(Long.valueOf(com.yy.appbase.account.b.n()));
            if (r6 == null) goto L7;
            boolean r7 = r6.booleanValue();
        L8:
            if (r7 == true) goto L10;
        L14:
            RoomCreatorController.BO(this.a).a().setFirstShowBubble(Boolean.TRUE);
            RoomCreatorController.CO(this.a).n(Boolean.valueOf(r7));
            RoomCreatorController.DO(this.a).n(Boolean.valueOf(d1.g("key_has_secure_screen_clicked" + com.yy.appbase.account.b.n(), false)));
            return;
        L10:
            if (com.yy.base.utils.g.e() == false) goto L14;
            if (com.yy.appbase.envsetting.a.j().l() == false) goto L14;
            ((com.yy.hiyo.channel.base.u) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.u.class)).Z8(false);
            r7 = false;
        L7:
            r7 = false;
            goto L8
        }
    }

    public static final class d implements h0 {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;
        final /* synthetic */ RoomCreatorController b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        d(com.yy.hiyo.channel.base.service.j r1, RoomCreatorController r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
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
            RoomCreatorController.AO(this.b, this.c, this.d);
        }
    }

    public static final class e implements IRoomGameListCallback {
        final /* synthetic */ RoomCreatorController a;

        e(RoomCreatorController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r1) {
            RoomCreatorController.FO(this.a);
        }
    }

    static {
        C = new a(null);
    }

    public RoomCreatorController(@NotNull final com.yy.framework.core.m r4) {
        Intrinsics.checkNotNullParameter(r4, "env");
        super(r4);
        this.d = new androidx.lifecycle.t();
        this.f = "";
        this.g = "";
        this.j = -1;
        this.k = true;
        this.p = new ArrayList();
        c0 r1 = getServiceManager();
        Intrinsics.checkNotNullExpressionValue(r1, "serviceManager");
        this.r = new q(r1);
        this.s = com.yy.hiyo.channel.base.bean.create.a.b.a;
        this.t = kotlin.k.b(new RoomCreatorController$shareHelper$2(r4));
        c0 r0 = getServiceManager();
        Intrinsics.checkNotNullExpressionValue(r0, "serviceManager");
        this.u = new com.yy.hiyo.channel.creator.a(r0);
        c0 r2 = getServiceManager();
        Intrinsics.checkNotNullExpressionValue(r2, "serviceManager");
        this.v = new PartyCreateManager(r2);
        this.w = new com.yy.base.event.kvo.helper.a(this);
        this.x = new com.yy.appbase.safelivedata.a();
        this.y = new com.yy.appbase.safelivedata.a();
        this.z = new m0();
        this.A = kotlin.k.b(RoomCreatorController$createService$2.INSTANCE);
        com.hgrouter.service.b r5 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getService(ICreatedChannelService::class.java)");
        this.B = (x) r5;
    }

    public static final /* synthetic */ void AO(RoomCreatorController r0, int r1, int r2) {
        r0.IO(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.service.c BO(RoomCreatorController r0) {
        return r0.KO();
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a CO(RoomCreatorController r0) {
        return r0.x;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a DO(RoomCreatorController r0) {
        return r0.y;
    }

    public static final /* synthetic */ RoomCreatorShareHelper EO(RoomCreatorController r0) {
        return r0.NO();
    }

    public static final /* synthetic */ void FO(RoomCreatorController r0) {
        r0.QO();
    }

    private final void GO() {
        com.yy.base.logger.m.l("RoomCreatorController", "bindObserver", new Object[0]);
        this.w.d(KO().a());
    }

    private final void IO(int r3, int r4) {
        this.mDialogLinkManager.x(this.z);
        KO().ca(r4);
        KO().na(r3);
        GO();
        com.yy.hiyo.channel.creator.service.c r5 = KO();
        FragmentActivity r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        r5.W5(r6, false);
    }

    private static final void JO(com.yy.hiyo.channel.creator.bean.i r17, RoomCreatorController r18) {
        Intrinsics.checkNotNullParameter(r17, "$data");
        Intrinsics.checkNotNullParameter(r18, "this$0");
        com.yy.base.logger.m.l("RoomCreatorController", "enterChannel click enter room enterMode:" + r17.c() + " lockEnterMode:" + r17.d() + "seatPattern:" + r17.i(), new Object[0]);
        com.yy.hiyo.channel.creator.bean.g r1 = r17.h();
        boolean r5 = true;
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L9:
        if (r2 == false) goto L13;
        d1.u("key_exit_channel_game_mode", true);
        GameInfo r3 = r17.h().e();
        if (r3 == null) goto L14;
        d1.y("key_last_play_game_gid", r3.gid);
        com.yy.hiyo.channel.cbase.channelhiido.a r7 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r4 = r3.gid;
        Intrinsics.checkNotNullExpressionValue(r4, "it.gid");
        r7.G(r4);
    L14:
        r18.m = r17.h();
        PluginInfo r6 = r18.RO(r17.h());
        ShowInfo.Builder r8 = new ShowInfo.Builder().name(r17.b()).enter_mode(Integer.valueOf(r17.c())).lock_enter_mode(Integer.valueOf(r17.d())).plugin_info(r6).password(r17.e()).room_avatar(r17.g()).cover_video(r17.k()).cover_video_img(r17.j()).new_seat_pattern(Integer.valueOf(r17.i()));
        Boolean r9 = Boolean.FALSE;
        ShowInfo.Builder r10 = r8.not_show_in_public(r9);
        if (r18.KO().w8() == false) goto L17;
        r10.show_type(2).channel_cid(r18.Mq());
    L18:
        com.yy.hiyo.channel.creator.bean.g r11 = r17.h();
        if (r11 != null) goto L21;
    L23:
        boolean r12 = false;
    L24:
        if (r12 == false) goto L26;
        r10.paid_show_conf(new ConfigInfo.Builder().ticket(Long.valueOf(r17.f())).viewer(Long.valueOf(r17.a())).disable_ticket_remind(r9).build());
    L26:
        ShowInfo r13 = r10.build();
        StringBuilder r14 = new StringBuilder();
        r14.append("enterChannel showType:");
        r14.append(r13.show_type);
        r14.append(" lockEnterMode:");
        r14.append(r17.d());
        r14.append(" enterMode:");
        r14.append(r17.c());
        r14.append(" pluginInfoType:");
        String r15 = null;
        if (r6 == null) goto L29;
        Integer r16 = r6.type;
    L30:
        r14.append(r16);
        r14.append(" channel_cid:");
        r14.append(r13.channel_cid);
        r14.append(" lastCid:");
        r14.append(r18.f);
        com.yy.base.logger.m.l("RoomCreatorController", r14.toString(), new Object[0]);
        Message r19 = Message.obtain();
        r19.what = com.yy.appbase.a.d.f;
        EnterParam r20 = EnterParam.obtain("", 23);
        com.yy.hiyo.channel.base.bean.create.a r110 = r18.KO().O2();
        if (r110 == null) goto L33;
        String r111 = r110.g;
    L34:
        r20.backRoomId = r111;
        r20.showInfo = r13;
        FirstEntType r112 = FirstEntType.CREATE_CHANNEL;
        com.yy.hiyo.channel.base.bean.create.a r113 = r18.KO().O2();
        if (r113 == null) goto L37;
        String r114 = r113.f927J;
    L38:
        if (r114 != null) goto L40;
        r114 = "-1";
    L40:
        r20.entryInfo = new EntryInfo(r112, r114, null, 4, null);
        HashMap<String, Object> r21 = r20.extra;
        Intrinsics.checkNotNullExpressionValue(r21, "enterParam.extra");
        r21.put("activeId", d1.p("key_h5_to_start_page_activity_id" + com.yy.appbase.account.b.n(), ""));
        com.yy.hiyo.channel.creator.bean.g r22 = r17.h();
        if (r22 != null) goto L43;
    L45:
        boolean r23 = false;
    L46:
        if (r23 == false) goto L49;
        HashMap<String, Object> r24 = r20.extra;
        Intrinsics.checkNotNullExpressionValue(r24, "enterParam.extra");
        r24.put("show_window_animation", r9);
    L49:
        if (TextUtils.isEmpty(r18.B.Qh()) == true) goto L51;
        HashMap<String, Object> r25 = r20.extra;
        Intrinsics.checkNotNullExpressionValue(r25, "enterParam.extra");
        r25.put("back_to_module", "im_chat_module");
        HashMap<String, Object> r26 = r20.extra;
        Intrinsics.checkNotNullExpressionValue(r26, "enterParam.extra");
        r26.put("back_to_im_select_channel", r18.B.Qh());
    L51:
        HashMap<String, Object> r27 = r20.extra;
        Intrinsics.checkNotNullExpressionValue(r27, "enterParam.extra");
        r27.put("had_show_expire_dialog", Boolean.valueOf(r18.KO().a().getHadShowExpireDialog()));
        com.yy.hiyo.channel.base.bean.create.a r28 = r18.KO().O2();
        if (r28 == null) goto L54;
        EnterParam.d r29 = r28.K;
    L55:
        r20.callBack = r29;
        r19.obj = r20;
        com.yy.framework.core.v.r().v(r19);
        if (r18.KO().a().getModifyChannelNameLimitTime() <= 0) goto L58;
        r18.XO();
        r18.KO().a().setModifyChannelNameLimitTime(0);
    L58:
        com.yy.hiyo.channel.creator.bean.g r0 = r17.h();
        if (r0 == null) goto L61;
        int r30 = r0.a();
    L62:
        d1.w("key_last_create_channel_belong_tab_type", r30);
        com.yy.hiyo.channel.creator.bean.g r31 = r17.h();
        if (r31 != null) goto L65;
    L67:
        boolean r32 = false;
    L68:
        if (r32 == false) goto L71;
        String r33 = com.yy.base.utils.json.a.o(new com.yy.hiyo.channel.creator.bean.d(r17.b(), r17.g(), r17.h().b()));
        String r34 = "key_last_create_3d_fill_in_info";
    L70:
        d1.y(r34, r33);
    L79:
        StringBuilder r35 = new StringBuilder();
        r35.append('|');
        com.yy.hiyo.channel.creator.bean.g r36 = r17.h();
        if (r36 == null) goto L82;
        Integer r37 = Integer.valueOf(r36.a());
    L83:
        r35.append(r37);
        r35.append('|');
        r35.append(r17.b());
        r35.append('|');
        r35.append(r17.g());
        r35.append('|');
        com.yy.hiyo.channel.creator.bean.g r38 = r17.h();
        if (r38 == null) goto L86;
        r15 = r38.b();
    L86:
        r35.append(r15);
        r35.append('|');
        com.yy.base.logger.m.l("cpt11", r35.toString(), new Object[0]);
        return;
    L82:
        r37 = null;
        goto L83
    L71:
        com.yy.hiyo.channel.creator.bean.g r39 = r17.h();
        if (r39 != null) goto L74;
    L76:
        r5 = false;
    L77:
        if (r5 == false) goto L79;
        r33 = com.yy.base.utils.json.a.o(new com.yy.hiyo.channel.creator.bean.d(r17.b(), r17.g(), r17.h().b()));
        r34 = "key_last_create_party_fill_in_info";
        goto L70
    L74:
        if (r39.a() != ShowPageTab.SPT_VOICE.getValue()) goto L76;
    L65:
        if (r31.a() != ShowPageTab.SPT_3D_PARTY.getValue()) goto L67;
        r32 = true;
        goto L68
    L61:
        r30 = 0;
        goto L62
    L54:
        r29 = null;
        goto L55
    L43:
        if (r22.h() != true) goto L45;
        r23 = true;
        goto L46
    L37:
        r114 = null;
        goto L38
    L33:
        r111 = null;
        goto L34
    L29:
        r16 = null;
        goto L30
    L21:
        if (r11.a() != ShowPageTab.SPT_PAID_SHOW.getValue()) goto L23;
        r12 = true;
        goto L24
    L17:
        r10.show_type(1);
        d1.y("last_create_channel_cid" + com.yy.appbase.account.b.n(), r18.B.Qh());
        goto L18
    L13:
        d1.u("key_exit_channel_game_mode", false);
        goto L14
    L5:
        if (r1.g() != true) goto L7;
        r2 = true;
        goto L9
    }

    private final com.yy.hiyo.channel.creator.service.c KO() {
        return (com.yy.hiyo.channel.creator.service.c) this.A.getValue();
    }

    private final void LO(Integer r5) {
        this.l = d1.g("key_exit_channel_game_mode", false);
        if (KO().w8() == true) goto L8;
        if (r5 == null) goto L6;
        int r6 = r5.intValue();
    L7:
        this.h = r6;
        String r7 = d1.p("key_exit_channel_name", "");
        Intrinsics.checkNotNullExpressionValue(r7, "getStringValue(KEY_EXIT_CHANNEL_NAME, \"\")");
        this.g = r7;
        String r8 = "key_exit_channel_radio_video_mode";
    L12:
        this.k = d1.g(r8, true);
        return;
    L6:
        r6 = d1.l("key_exit_channel_mode", 0);
        goto L7
    L8:
        if (r5 == null) goto L10;
        int r9 = r5.intValue();
    L11:
        this.h = r9;
        String r10 = d1.p("key_exit_group_channel_name", "");
        Intrinsics.checkNotNullExpressionValue(r10, "getStringValue(KEY_EXIT_GROUP_CHANNEL_NAME, \"\")");
        this.g = r10;
        r8 = "key_exit_group_channel_radio_video_mode";
        goto L12
    L10:
        r9 = d1.l("key_exit_group_channel_mode", 0);
        goto L11
    }

    private final void MO() {
        if (q9.b.c() == true) goto L5;
        return;
    L5:
        ((com.yy.hiyo.channel.base.u) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.u.class)).to(kotlin.collections.r.e(Long.valueOf(com.yy.appbase.account.b.n())), new c(this));
    }

    private final RoomCreatorShareHelper NO() {
        return (RoomCreatorShareHelper) this.t.getValue();
    }

    private static final void OO(RoomCreatorController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.UO();
    }

    private static final void PO(RoomCreatorController r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        if (r3.intValue() >= 2) goto L8;
        RoomCreateWindow r4 = r2.b;
        if (r4 == null) goto L9;
        r4.Ec(r3.intValue());
        return;
    L9:
        return;
    }

    private final void QO() {
        com.yy.base.logger.m.l("RoomCreatorController", "initRoomTypeData", new Object[0]);
        ArrayList<com.yy.hiyo.channel.creator.bean.g> r1 = this.r.e();
        this.p.clear();
        com.yy.hiyo.channel.base.bean.create.a r2 = O2();
        if (r2 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L19;
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r1.iterator();
    L11:
        if (r5.hasNext() == false) goto L18;
        Object r6 = r5.next();
        if (((com.yy.hiyo.channel.creator.bean.g) r6).f() != 300) goto L15;
        boolean r7 = true;
    L16:
        if (r7 == false) goto L11;
        r4.add(r6);
        goto L11
    L15:
        r7 = false;
        goto L16
    L18:
        this.p.addAll(r4);
    L20:
        RoomCreateWindow r0 = this.b;
        if (r0 == null) goto L33;
        Intrinsics.e(r0);
        if (r0.Cc(1) != null) goto L25;
        return;
    L25:
        if (com.yy.appbase.util.u.j(this.b) == true) goto L35;
        RoomCreateWindow r8 = this.b;
        Intrinsics.e(r8);
        com.yy.hiyo.channel.creator.adapter.a r9 = r8.Cc(1);
        Intrinsics.e(r9);
        r9.o5(r1);
        return;
    L35:
        return;
    L33:
        return;
    L19:
        this.p.addAll(r1);
        goto L20
    L5:
        if (r2.t != 25) goto L7;
        r3 = true;
        goto L8
    }

    private final PluginInfo RO(com.yy.hiyo.channel.creator.bean.g r2) {
        return this.r.f(r2);
    }

    private final void SO() {
        RoomCreateWindow r0 = this.b;
        if (r0 == null) goto L13;
        if (r0 == null) goto L6;
        r0.K4();
    L6:
        RoomCreateWindow r1 = this.b;
        if (r1 == null) goto L9;
        r1.Bc();
    L9:
        RoomCreateWindow r2 = this.b;
        Intrinsics.e(r2);
        if (r2.getCurrentPage() == null) goto L12;
        RoomCreateWindow r3 = this.b;
        Intrinsics.e(r3);
        com.yy.hiyo.channel.creator.adapter.a r4 = r3.getCurrentPage();
        Intrinsics.e(r4);
        r4.hideLoading();
    L12:
        this.mWindowMgr.p(true, this.b);
        this.b = null;
    L13:
        this.p.clear();
        this.r.b();
        ((d0) ServiceManagerProxy.getService(d0.class)).mm();
        z.i().l(y.a(com.yy.appbase.notify.a.T));
    }

    private final int TO(int r2, boolean r3, int r4) {
        return this.r.g(r2, r3, r4);
    }

    private final void UO() {
        RoomCreateWindow r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.q == false) goto L14;
        this.q = false;
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.creator.adapter.a r1 = r0.getCurrentPage();
        if (r1 == null) goto L11;
        r1.hideLoading();
    L11:
        this.mWindowMgr.u(this.b, true);
        this.b = null;
        return;
    }

    private final void VO(com.yy.hiyo.channel.base.service.j r4, int r5, int r6) {
        q r0 = this.r;
        com.yy.framework.core.ui.dialog.frame.h r1 = getDialogLinkManager();
        Intrinsics.checkNotNullExpressionValue(r1, "dialogLinkManager");
        r0.h(r4, r1, new d(r4, this, r5, r6));
    }

    private final void WO(int r5) {
        com.yy.base.logger.m.l("RoomCreatorController", "showCreateWindow", new Object[0]);
        RoomCreateWindow r1 = this.b;
        if (r1 == null) goto L7;
        if (r1 == null) goto L6;
        r1.K4();
    L6:
        this.mWindowMgr.p(false, this.b);
    L7:
        this.i = TO(this.h, this.l, r5);
        this.j = r5;
        FragmentActivity r2 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r2, "activity");
        this.b = new RoomCreateWindow(r2, this);
        if (r5 != 0) goto L10;
        RoomTrack r6 = RoomTrack.INSTANCE;
        String r3 = "";
    L11:
        r6.reportNewRoomPageShow(r3);
        RoomCreateWindow r7 = this.b;
        if (r7 == null) goto L20;
        com.yy.hiyo.channel.creator.adapter.a r8 = r7.getCurrentPage();
        if (r8 == null) goto L20;
        com.yy.hiyo.channel.base.bean.create.a r4 = KO().O2();
        if (r4 == null) goto L18;
        Boolean r9 = Boolean.valueOf(r4.N);
    L19:
        r8.setHasShowPartyToast(com.yy.appbase.extension.a.a(r9));
        goto L20
    L18:
        r9 = null;
    L20:
        this.mWindowMgr.r(this.b, true);
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(new e(this));
        MO();
        com.yy.base.logger.m.l("cpt11", "上次tab = " + KO().fI() + ",上次mode = " + this.i, new Object[0]);
        return;
    L10:
        r6 = RoomTrack.INSTANCE;
        r3 = String.valueOf(KO().L());
        goto L11
    }

    private final void XO() {
        com.yy.appbase.ui.toast.h.j(x0.l(R.string.modify_channel_name_limit_time_tip, new Object[]{Integer.valueOf(KO().a().getModifyChannelNameLimitTime())}), x0.b(R.color.error_toast_bg), 4000, 20, 0.0f, false);
    }

    private final void YO() {
        com.yy.base.logger.m.l("RoomCreatorController", "unBindObserver", new Object[0]);
        this.w.a();
    }

    private final void resetData() {
        if (KO().hj().getFromHomeCreateSwitch() == true) goto L5;
        this.h = 0;
        this.i = 0;
        this.k = true;
        this.l = false;
        this.g = "";
        KO().sn(false);
        KO().Rn();
        this.B.Au("");
        YO();
        this.r.c();
        vO().G2().E0(Lifecycle.Event.ON_DESTROY);
        z.i().t(com.yy.framework.core.e.e, this);
        z.i().t(com.yy.appbase.notify.a.H, this);
        z.i().t(com.yy.appbase.notify.a.Z, this);
    L5:
        KO().hj().setFromHomeCreateSwitch(false);
    }

    public static /* synthetic */ void xO(RoomCreatorController r0, Integer r1) {
        PO(r0, r1);
    }

    public static /* synthetic */ void yO(com.yy.hiyo.channel.creator.bean.i r0, RoomCreatorController r1) {
        JO(r0, r1);
    }

    public static /* synthetic */ void zO(RoomCreatorController r0) {
        OO(r0);
    }

    @Override // com.yy.hiyo.channel.creator.p
    @NotNull
    public String AG() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.creator.p
    public int Ay() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.creator.p
    public void CH() {
        if (p1.b.a() == false) goto L5;
        return;
    L5:
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) vO().getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new v(this));
    }

    @Override // com.yy.hiyo.channel.creator.p
    @NotNull
    public com.yy.appbase.safelivedata.a<Boolean> Gy() {
        return this.y;
    }

    public void HO(@NotNull com.yy.hiyo.channel.base.bean.create.a r4) {
        Intrinsics.checkNotNullParameter(r4, "params");
        boolean r0 = r4.h;
        com.yy.hiyo.channel.creator.a r1 = this.u;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        r1.b(r2, r4, new b(this, r4));
    }

    @Override // com.yy.hiyo.channel.creator.p
    public int L() {
        return KO().L();
    }

    @Override // com.yy.hiyo.channel.creator.p
    @NotNull
    public String Mq() {
        com.yy.hiyo.channel.base.bean.create.a r0 = KO().O2();
        if (r0 == null) goto L5;
        String r1 = r0.F;
    L6:
        if (r1 != null) goto L9;
        return "";
    L9:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.creator.p
    public void Nq() {
        RoomCreateWindow r0 = this.b;
        if (r0 == null) goto L6;
        r0.Kc();
        return;
    }

    @Override // com.yy.hiyo.channel.creator.p
    @Nullable
    public com.yy.hiyo.channel.base.bean.create.a O2() {
        return KO().O2();
    }

    @Override // com.yy.hiyo.channel.creator.p
    @NotNull
    public RoomPermissionData SF() {
        return KO().hj();
    }

    @Override // com.yy.hiyo.channel.creator.p
    @NotNull
    public List<GameInfo> V() {
        List<GameInfo> r0 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getCreateRoomGameList();
        if (r0 != null) goto L5;
        r0 = kotlin.collections.r.m();
    L5:
        com.yy.hiyo.channel.base.bean.create.a r1 = O2();
        boolean r2 = false;
        if (r1 != null) goto L8;
    L10:
        if (r2 == false) goto L18;
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r0.iterator();
    L13:
        if (r4.hasNext() == false) goto L17;
        Object r5 = r4.next();
        if (((GameInfo) r5).getIsOutterGame() == false) goto L13;
        r3.add(r5);
        goto L13
    L17:
        return r3;
    L18:
        return r0;
    L8:
        if (r1.t != 25) goto L10;
        r2 = true;
        goto L10
    }

    @Override // com.yy.hiyo.channel.creator.p
    @NotNull
    public com.yy.framework.core.ui.dialog.frame.h W() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        Intrinsics.checkNotNullExpressionValue(r0, "mDialogLinkManager");
        return r0;
    }

    @Override // com.yy.hiyo.channel.creator.p
    @NotNull
    public List<com.yy.hiyo.channel.creator.bean.f> X8() {
        ArrayList r0 = new ArrayList();
        if (KO().hJ() == false) goto L6;
        String r3 = x0.k(R.string.tab_title_channel);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tab_title_channel)");
        r0.add(new com.yy.hiyo.channel.creator.bean.f(4, r3));
        return r0;
    L6:
        Iterator<T> r1 = KO().a().getCreateChannelTabList().iterator();
    L8:
        if (r1.hasNext() == false) goto L23;
        int r2 = ((Number) r1.next()).intValue();
        if (r2 == ShowPageTab.SPT_VOICE.getValue()) goto L11;
        if (r2 == ShowPageTab.SPT_MULTI_VIDEO.getValue()) goto L15;
        if (r2 == ShowPageTab.SPT_LIVE.getValue()) goto L18;
        if (r2 != ShowPageTab.SPT_PAID_SHOW.getValue()) goto L8;
        String r4 = x0.k(R.string.title_paid_live);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.title_paid_live)");
        com.yy.hiyo.channel.creator.bean.f r5 = new com.yy.hiyo.channel.creator.bean.f(8, r4);
    L12:
        r0.add(r5);
        goto L8
    L18:
        String r6 = x0.k(R.string.title_tab_show);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.title_tab_show)");
        r5 = new com.yy.hiyo.channel.creator.bean.f(3, r6);
        goto L12
    L15:
        String r7 = x0.k(R.string.tab_title_create_multi_video_room);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.tab_t…_create_multi_video_room)");
        r5 = new com.yy.hiyo.channel.creator.bean.f(2, r7);
        goto L12
    L11:
        String r8 = x0.k(R.string.title_tab_party);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.title_tab_party)");
        r5 = new com.yy.hiyo.channel.creator.bean.f(1, r8);
        goto L12
    L23:
        if (r0.isEmpty() == false) goto L32;
        String r10 = x0.k(R.string.title_tab_party);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.title_tab_party)");
        r0.add(new com.yy.hiyo.channel.creator.bean.f(6, r10));
        if (SF().getMultiVideoPermission() == false) goto L28;
        String r9 = x0.k(R.string.tab_title_create_multi_video_room);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tab_t…_create_multi_video_room)");
        r0.add(new com.yy.hiyo.channel.creator.bean.f(2, r9));
    L28:
        if (SF().getRadioAudioPermission() == false) goto L30;
    L31:
        String r11 = x0.k(R.string.title_tab_show);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.title_tab_show)");
        r0.add(new com.yy.hiyo.channel.creator.bean.f(3, r11));
        goto L32
    L30:
        if (SF().getRadioVideoPermission() == true) goto L31;
    L32:
        return r0;
    }

    @Override // com.yy.hiyo.channel.creator.p
    public boolean XN() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.creator.p
    @NotNull
    public com.yy.appbase.safelivedata.a<Boolean> bF() {
        return this.x;
    }

    @Override // com.yy.hiyo.channel.creator.p
    public void c4(@NotNull final com.yy.hiyo.channel.creator.bean.i r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        boolean r0 = false;
        com.yy.base.logger.m.l("RoomCreatorController", "enterChannel click enter room", new Object[0]);
        if (com.yy.base.utils.xml.a.e(1500) == false) goto L5;
        return;
    L5:
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_ENTER_SHOW});
        Runnable r1 = new w(r6, this);
        com.yy.hiyo.channel.creator.bean.g r7 = r6.h();
        if (r7 != null) goto L8;
    L10:
        if (r0 == false) goto L12;
        r1.run();
        return;
    L12:
        com.yy.hiyo.channel.creator.service.c r8 = KO();
        FragmentActivity r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        r8.vc(r2, r1);
        return;
    L8:
        if (r7.a() != ShowPageTab.SPT_3D_PARTY.getValue()) goto L10;
        r0 = true;
        goto L10
    }

    @Override // com.yy.hiyo.channel.creator.p
    public void fb(@NotNull com.yy.framework.core.ui.l r3) {
        Intrinsics.checkNotNullParameter(r3, "panel");
        RoomCreateWindow r0 = this.b;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.xc(r3, true);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.creator.p
    @NotNull
    public androidx.lifecycle.t<ChannelCoverData> h2() {
        return this.d;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r11);
        boolean r2 = false;
        KO().Hx(false);
        int r1 = r11.what;
        com.yy.hiyo.channel.base.bean.create.a r6 = null;
        com.yy.hiyo.channel.base.service.j r7 = null;
        r7 = null;
        if (r1 != com.yy.appbase.a.d.V) goto L59;
        GlobalBanInterface r3 = GlobalBanInterface.f;
        if (r3.l() == false) goto L8;
        com.yy.base.logger.m.d("RoomCreatorController", "has ban action!!!", new Object[0]);
        r3.o();
        return;
    L8:
        Object r4 = r11.obj;
        if ((r4 instanceof com.yy.hiyo.channel.base.bean.create.a) == false) goto L127;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.create.CreateChannelParams");
        com.yy.hiyo.channel.base.bean.create.a r5 = (com.yy.hiyo.channel.base.bean.create.a) r4;
        KO().Wa(r5);
        this.s = r5.j;
        com.yy.hiyo.channel.creator.service.c r8 = KO();
        int r9 = r5.t;
        if (r9 != 29) goto L13;
    L17:
        boolean r10 = false;
    L18:
        r8.sn(r10);
        x r12 = this.B;
        String r13 = r5.H;
        if (r13 != null) goto L21;
        r13 = "";
    L21:
        r12.Au(r13);
        KO().a().setHadShowExpireDialog(false);
        KO().a().setFirstShowBubble(null);
        this.x.q(null);
        c0 r14 = ServiceManagerProxy.c();
        if (r14 == null) goto L26;
        com.yy.hiyo.channel.base.l r15 = (com.yy.hiyo.channel.base.l) r14.U(com.yy.hiyo.channel.base.l.class);
        if (r15 == null) goto L26;
        com.yy.hiyo.channel.base.service.j r16 = r15.T0();
    L27:
        if (r16 == null) goto L40;
        com.yy.hiyo.channel.base.service.plugin.a r17 = r16.R2();
        if (r17 == null) goto L35;
        ChannelPluginData r18 = r17.yf();
        if (r18 == null) goto L35;
        if (r18.mode != 1) goto L35;
        boolean r19 = true;
    L36:
        if (r19 == true) goto L40;
        com.yy.base.logger.m.l("RoomCreatorController", "current room", new Object[0]);
        VO(r16, r11.arg1, r11.arg2);
        return;
    L35:
        r19 = false;
    L40:
        if (com.yy.base.env.l.o() == null) goto L57;
        com.yy.base.logger.m.l("RoomCreatorController", "coexist room", new Object[0]);
        c0 r20 = ServiceManagerProxy.c();
        if (r20 == null) goto L46;
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) r20.U(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L46;
        r7 = r0.tm(com.yy.base.env.l.o().u());
    L46:
        if (r7 == null) goto L57;
        com.yy.hiyo.channel.base.service.plugin.a r21 = r7.R2();
        if (r21 == null) goto L54;
        ChannelPluginData r22 = r21.yf();
        if (r22 == null) goto L54;
        if (r22.mode != 1) goto L54;
        r2 = true;
    L54:
        if (r2 == true) goto L57;
        VO(r7, r11.arg1, r11.arg2);
        return;
    L57:
        IO(r11.arg1, r11.arg2);
        return;
    L26:
        r16 = null;
        goto L27
    L13:
        if (r5.j == com.yy.hiyo.channel.base.bean.create.a.b.t) goto L17;
        if (r9 == 30) goto L17;
        r10 = true;
        goto L18
    L127:
        return;
    L59:
        if (r1 != com.yy.appbase.a.d.d0) goto L84;
        RoomCreateWindow r110 = this.b;
        if (r110 == null) goto L82;
        Intrinsics.e(r110);
        if (r110.getCurrentPage() == null) goto L82;
        RoomCreateWindow r111 = this.b;
        if (r111 == null) goto L67;
        r111.K4();
    L67:
        com.yy.hiyo.channel.creator.bean.g r112 = this.m;
        if (r112 == null) goto L81;
        PluginInfo r113 = RO(r112);
        if (r113 == null) goto L77;
        Integer r114 = r113.type;
        if (r114 == null) goto L77;
        if (r114.intValue() != 14) goto L77;
        r2 = true;
    L77:
        if (r2 == true) goto L81;
        RoomCreateWindow r115 = this.b;
        if (r115 == null) goto L81;
        r115.Bc();
    L81:
        this.q = true;
        com.yy.base.taskexecutor.u.X(new u(this), 1000);
    L82:
        this.r.b();
        return;
    L84:
        if (r1 != com.yy.appbase.a.d.y0) goto L90;
        Object r116 = r11.obj;
        if ((r116 instanceof String) == false) goto L88;
        PartyCreateManager r23 = this.v;
        Intrinsics.f(r116, "null cannot be cast to non-null type kotlin.String");
        r23.g((String) r116);
        return;
    L88:
        com.yy.base.logger.m.l("RoomCreatorController", "createGameMatchRoom fail enterParam is null", new Object[0]);
        return;
    L90:
        if (r1 != com.yy.appbase.a.d.D0) goto L98;
        if ((r11.obj instanceof com.yy.hiyo.channel.base.bean.create.a) == false) goto L98;
        KO().Hx(true);
        com.yy.hiyo.channel.creator.service.c r24 = KO();
        Object r117 = r11.obj;
        Intrinsics.f(r117, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.create.CreateChannelParams");
        r24.Wa((com.yy.hiyo.channel.base.bean.create.a) r117);
        RoomCreateWindow r118 = this.b;
        if (r118 == null) goto L96;
        r118.K4();
    L96:
        IO(4, 0);
        RoomTrack.INSTANCE.reportNewChannelPageShow(!((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).ox());
        return;
    L98:
        if (r1 != com.yy.appbase.a.d.J0) goto L101;
        this.v.m(r11);
        return;
    L101:
        if (r1 != com.yy.appbase.a.d.K0) goto L104;
        this.v.k(r11);
        return;
    L104:
        if (r1 != com.yy.appbase.a.d.N0) goto L107;
        this.v.l(r11);
        return;
    L107:
        if (r1 != com.yy.appbase.a.d.L0) goto L110;
        PartyCreateManager r25 = this.v;
        com.yy.framework.core.ui.dialog.frame.h r26 = getDialogLinkManager();
        Intrinsics.checkNotNullExpressionValue(r26, "dialogLinkManager");
        r25.i(r11, r26);
        return;
    L110:
        if (r1 != com.yy.appbase.a.d.X0) goto L113;
        this.v.j(r11);
        return;
    L113:
        if (r1 != com.yy.hiyo.channel.cbase.d.C) goto L121;
        Object r119 = r11.obj;
        if ((r119 instanceof com.yy.hiyo.channel.base.bean.create.a) == false) goto L117;
        r6 = (com.yy.hiyo.channel.base.bean.create.a) r119;
    L117:
        if (r6 != null) goto L119;
        return;
    L119:
        HO(r6);
        return;
    L121:
        if (r1 != com.yy.appbase.a.d.M0) goto L124;
        PartyCreateManager r27 = this.v;
        com.yy.framework.core.ui.dialog.frame.h r28 = getDialogLinkManager();
        Intrinsics.checkNotNullExpressionValue(r28, "dialogLinkManager");
        r27.f(r11, r28);
        return;
    L124:
        if (r1 != com.yy.appbase.a.d.i1) goto L140;
        this.v.h(r11);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.NOTIFICATION);
        super.notify(r10);
        int r0 = r10.a;
        if (r0 != com.yy.framework.core.e.k) goto L5;
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(null);
        return;
    L5:
        Object r11 = r10.b;
        if (r11 != null) goto L8;
    L17:
        if (r11 == null) goto L32;
        if (com.yy.appbase.notify.a.H != r0) goto L32;
        if ((r11 instanceof String) == false) goto L48;
        Intrinsics.f(r11, "null cannot be cast to non-null type kotlin.String");
        String r6 = (String) r11;
        if (com.yy.base.utils.r.e(r6) == false) goto L26;
        return;
    L26:
        if (((Long) ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(r6).v().extra.get("send_create_room_im")) == null) goto L29;
        return;
    L29:
        if (this.m == null) goto L49;
        this.n = System.currentTimeMillis() - this.o;
        q.a r1 = q.b;
        com.yy.hiyo.channel.creator.bean.g r2 = this.m;
        Intrinsics.e(r2);
        r1.d(r2, KO().L(), this.n, r6, KO().w8(), this.s);
        return;
    L49:
        return;
    L48:
        return;
    L32:
        if (com.yy.framework.core.e.s != r0) goto L34;
    L41:
        this.p.clear();
        return;
    L34:
        if (com.yy.framework.core.e.r == r0) goto L41;
        if (com.yy.appbase.notify.a.Z != r0) goto L51;
        com.yy.base.logger.m.l("RoomCreatorController", "REQUEST_ENTER_ROOM_SUCCESS", new Object[0]);
        RoomCreateWindow r12 = this.b;
        if (r12 == null) goto L52;
        r12.Mc();
        return;
    L52:
        return;
    L51:
        return;
    L8:
        if (com.yy.framework.core.e.e != r0) goto L17;
        Intrinsics.f(r11, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r11).booleanValue() == false) goto L14;
        RoomCreateWindow r13 = this.b;
        if (r13 == null) goto L44;
        Intrinsics.e(r13);
        r13.T5();
        return;
    L44:
        return;
    L14:
        RoomCreateWindow r14 = this.b;
        if (r14 == null) goto L46;
        Intrinsics.e(r14);
        r14.K4();
        return;
    }

    @Override // com.yy.hiyo.channel.creator.p
    public void onBack() {
        com.yy.base.logger.m.l("RoomCreatorController", "onBack", new Object[0]);
        SO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        super.onWindowAttach(r2);
        z.i().p(com.yy.framework.core.e.e, this);
        z.i().p(com.yy.appbase.notify.a.H, this);
        z.i().p(com.yy.framework.core.e.s, this);
        z.i().p(com.yy.framework.core.e.r, this);
        z.i().p(com.yy.appbase.notify.a.Z, this);
    }

    @Override // com.yy.framework.core.b
    public boolean onWindowBackKeyEvent() {
        com.yy.base.logger.m.l("RoomCreatorController", "onWindowBackKeyEvent", new Object[0]);
        SO();
        return true;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        this.b = null;
        this.c = false;
        resetData();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        super.onWindowHidden(r2);
        UO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        this.c = true;
        this.q = false;
        RoomCreateWindow r3 = this.b;
        if (r3 == null) goto L6;
        Intrinsics.e(r3);
        r3.T5();
        return;
    }

    @Override // com.yy.hiyo.channel.creator.p
    @NotNull
    public ArrayList<com.yy.hiyo.channel.creator.bean.g> pC() {
        return this.p;
    }

    @Override // com.yy.hiyo.channel.creator.p
    public int pI() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.creator.p
    public void sC(@NotNull com.yy.framework.core.ui.l r3) {
        Intrinsics.checkNotNullParameter(r3, "panel");
        RoomCreateWindow r0 = this.b;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(r3, true);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.creator.p
    public void showDialog(@Nullable com.yy.framework.core.ui.dialog.frame.f r2) {
        if (r2 == null) goto L5;
        this.mDialogLinkManager.x(r2);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_channel_cover_data", sourceClass = RoomCreateData.class)
    public final void updateCoverData(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        this.d.n(KO().h2());
    }

    @KvoMethodAnnotation(name = "kvo_room_create_permission", sourceClass = RoomCreateData.class)
    public final void updateCreateData(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        if (r4.i() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("RoomCreatorController", "checkCreatePermit back", new Object[0]);
        if (KO().Ky() == true) goto L8;
    L14:
        com.yy.hiyo.channel.base.bean.create.a r5 = KO().O2();
        if (r5 == null) goto L17;
        Integer r6 = r5.M;
    L18:
        LO(r6);
        WO(KO().fI());
        if (KO().w8() == false) goto L24;
        RoomCreateWindow r7 = this.b;
        if (r7 == null) goto L24;
        r7.setDisableChannelMini(true);
    L24:
        this.o = System.currentTimeMillis();
    L12:
        this.mDialogLinkManager.a();
        return;
    L17:
        r6 = null;
        goto L18
    L8:
        if (KO().hJ() == true) goto L14;
        if (KO().hj().getFromHomeCreateSwitch() == false) goto L14;
        KO().hj().setFromHomeCreateSwitch(false);
        goto L12
    }

    @Override // com.yy.hiyo.channel.creator.p
    public void w6() {
        RoomCreateWindow r0 = this.b;
        if (r0 == null) goto L6;
        r0.Jc();
        return;
    }
}
