package com.yy.hiyo.channel.plugins.chat.theme;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.v;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.chat.IChatThemeRoomPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.bigface.FaceRedDotViewModel;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.profile.entranceshow.EntranceShowManager;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.plugins.chat.seat.ChatSeatPresenter;
import com.yy.hiyo.channel.plugins.chat.theme.dialog.ThemeTipsDialog;
import com.yy.hiyo.channel.plugins.chat.theme.panel.ThemePanel;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.service.themeroom.ChatThemeRoomData;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.themeroom.CoThemeEntranceConf;
import net.ihago.channel.srv.themeroom.ThemeInfo;
import net.ihago.channel.srv.themeroom.ThemeLevel;
import net.ihago.channel.srv.themeroom.ThemeOpenTask;
import net.ihago.channel.srv.themeroom.ThemeProgress;
import net.ihago.channel.srv.themeroom.UpgradeData;
import net.ihago.room.api.bigemoji.ETabType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ThemeRoomPresenter extends IChatThemeRoomPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements t, com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final kotlin.j i;

    @Nullable
    private ThemeBubbleView j;

    @Nullable
    private View k;

    @Nullable
    private ThemePanel l;
    private int m;

    @Nullable
    private Runnable n;
    private boolean o;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h p;

    @NotNull
    private final kotlin.j q;

    @NotNull
    private final c r;

    public static final class a implements com.yy.appbase.push.pushhiido.a<String> {
        final /* synthetic */ ThemeRoomPresenter a;

        a(ThemeRoomPresenter r1) {
            this.a = r1;
        }

        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            ThemeRoomPresenter r3 = this.a;
            ThemeBubbleView r0 = ThemeRoomPresenter.pf(r3);
            if (r0 == null) goto L5;
            Boolean r1 = Boolean.valueOf(r0.j0());
        L6:
            ThemeRoomPresenter.uf(r3, com.yy.appbase.extension.a.a(r1));
            ThemeBubbleView r4 = ThemeRoomPresenter.pf(this.a);
            if (r4 == null) goto L10;
            r4.d0();
            return;
        L10:
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(String r1) {
            a(r1);
        }
    }

    public static final class b implements com.yy.hiyo.channel.plugins.chat.theme.a {
        final /* synthetic */ ThemeRoomPresenter a;

        b(ThemeRoomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.a
        public int a() {
            return ThemeRoomPresenter.nf(this.a);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ ThemeRoomPresenter a;

        c(ThemeRoomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void JI(boolean r1, @Nullable ChannelDetailInfo r2, @Nullable x r3) {
            if (r1 == false) goto L5;
            com.yy.hiyo.channel.service.themeroom.e.Vi(ThemeRoomPresenter.sf(this.a), null, 1, null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ ThemeRoomPresenter a;
        final /* synthetic */ com.yy.hiyo.channel.service.themeroom.j b;

        public d(ThemeRoomPresenter r1, com.yy.hiyo.channel.service.themeroom.j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isDestroyed() == true) goto L6;
            ThemeRoomPresenter.xf(this.a, this.b);
            return;
        }
    }

    public static final class e implements h0 {
        final /* synthetic */ ThemeRoomPresenter a;

        e(ThemeRoomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            int r0 = this.a.Of();
            g.a.f(this.a.e(), r0, false, ThemeRoomPresenter.sf(this.a).si(r0));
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
            int r0 = this.a.Of();
            ThemeRoomPresenter.sf(this.a).Nh(r0);
            g.a.f(this.a.e(), r0, true, ThemeRoomPresenter.sf(this.a).si(r0));
        }
    }

    public static final class f extends v {
        final /* synthetic */ ThemeRoomPresenter c;
        final /* synthetic */ com.yy.hiyo.channel.service.themeroom.j d;

        f(ThemeRoomPresenter r1, com.yy.hiyo.channel.service.themeroom.j r2) {
            this.c = r1;
            this.d = r2;
            super(0);
        }

        public static /* synthetic */ void c(ThemeRoomPresenter r0, com.yy.hiyo.channel.plugins.chat.theme.panel.c r1, Function0 r2) {
            d(r0, r1, r2);
        }

        private static final void d(ThemeRoomPresenter r1, com.yy.hiyo.channel.plugins.chat.theme.panel.c r2, Function0 r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$panel");
            Intrinsics.checkNotNullParameter(r3, "$next");
            if (r1.isDestroyed() == true) goto L6;
            r1.ef().getPanelLayer().jc(r2, true);
            r3.invoke();
            return;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.channel.base.service.v
        public void b(@NotNull final Function0<Unit> r6) {
            Intrinsics.checkNotNullParameter(r6, "next");
            FragmentActivity r1 = ((ChannelPageContext) this.c.getMvpContext()).getContext();
            Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
            e0 r2 = this.c.ef().getPanelLayer();
            Intrinsics.checkNotNullExpressionValue(r2, "window.panelLayer");
            final com.yy.hiyo.channel.plugins.chat.theme.panel.c r0 = new com.yy.hiyo.channel.plugins.chat.theme.panel.c(r1, r2);
            r0.d0(this.d.b());
            r0.b0(this.d.d(), this.d.c(), this.d.a());
            this.c.ef().getPanelLayer().xc(r0, true);
            final ThemeRoomPresenter r3 = this.c;
            u.X(new j(r3, r0, r6), 6000);
        }
    }

    public ThemeRoomPresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = kotlin.k.b(new ThemeRoomPresenter$mCountDownTimer$2(this));
        this.q = kotlin.k.b(new ThemeRoomPresenter$mThemeMusicUtil$2(this));
        this.r = new c(this);
    }

    private final void Af(int r5) {
        ThemeInfo r0 = Pf().hi(r5);
        if (r0 == null) goto L8;
        List<String> r1 = r0.bg_sounds;
        Intrinsics.checkNotNullExpressionValue(r1, "bg_sounds");
        if ((!r1.isEmpty()) == false) goto L9;
        ThemeMusicUtil r2 = Nf();
        List<String> r3 = r0.bg_sounds;
        Intrinsics.checkNotNullExpressionValue(r3, "bg_sounds");
        String r4 = r0.name;
        Intrinsics.checkNotNullExpressionValue(r4, "name");
        r2.g(r3, r5, r4);
        return;
    L9:
        return;
    }

    private final void Bf(final String r4) {
        u.X(new i(this, r4), 500);
    }

    private static final void Cf(ThemeRoomPresenter r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$url");
        if (r1.isDestroyed() == true) goto L6;
        EntranceShowManager.INSTANCE.addEntranceShowNotify(r1.e(), com.yy.hiyo.channel.component.profile.entranceshow.data.a.a(r2));
        return;
    }

    private final void Df() {
        long r0 = Math.abs(System.currentTimeMillis() - com.yy.hiyo.channel.cbase.e.b.getLong("key_theme_big_face_guide", 0));
        if (r0 >= 86400000) goto L6;
        m.l("ThemeRoomPresenter", "checkBigFaceGuideRunnable return", new Object[0]);
        return;
    L6:
        m.l("ThemeRoomPresenter", "checkBigFaceGuideRunnable：" + r0, new Object[0]);
        Runnable r1 = this.n;
        if (r1 == null) goto L9;
        u.Y(r1);
    L9:
        Runnable r2 = new h(this);
        this.n = r2;
        Intrinsics.e(r2);
        u.X(r2, 180000);
    }

    private static final void Ef(ThemeRoomPresenter r10) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (r10.isDestroyed() == true) goto L50;
        UpgradeData r2 = r10.Pf().Th().getChatThemeData();
        if (r2 == null) goto L7;
        Integer r0 = r2.theme_id;
        Intrinsics.checkNotNullExpressionValue(r0, "it.theme_id");
        int r1 = r0.intValue();
        Long r3 = r2.left_time;
        Intrinsics.checkNotNullExpressionValue(r3, "it.left_time");
        long r4 = r3.longValue();
    L9:
        if (r1 > 0) goto L11;
    L43:
        m.l("ThemeRoomPresenter", "themeId:" + r1 + ", leftTime:" + r4 + ", hasSendBigFace:" + r10.o, new Object[0]);
        return;
    L11:
        if (r4 < 300) goto L43;
        if (r10.o == true) goto L43;
        Pair<Boolean, List<BigFaceTabInfoBean>> r5 = ((FaceRedDotViewModel) r10.getPresenter(FaceRedDotViewModel.class)).qf().f();
        if (r5 == null) goto L34;
        List<BigFaceTabInfoBean> r6 = r5.getSecond();
        if (r6 == null) goto L34;
        Iterator<T> r7 = r6.iterator();
    L21:
        if (r7.hasNext() == false) goto L32;
        Object r8 = r7.next();
        BigFaceTabInfoBean r9 = (BigFaceTabInfoBean) r8;
        if (r9.getTabType() == ETabType.ETabTheme.getValue()) goto L25;
    L29:
        boolean r11 = false;
    L30:
        if (r11 == false) goto L21;
    L33:
        BigFaceTabInfoBean r12 = (BigFaceTabInfoBean) r8;
    L35:
        if (r12 == null) goto L42;
        BottomPresenter r13 = (BottomPresenter) r10.getPresenter(BottomPresenter.class);
        Object[] r14 = new Object[1];
        ThemeInfo r15 = com.yy.hiyo.channel.service.themeroom.e.ki(r10.Pf(), 0, 1, null);
        if (r15 == null) goto L40;
        String r16 = r15.name;
        if (r16 == null) goto L40;
    L41:
        r14[0] = r16;
        String r17 = x0.l(R.string.chat_room_theme_tab_bigface_guide, r14);
        Intrinsics.checkNotNullExpressionValue(r17, "getString(\n             …                        )");
        r13.hi(r17);
        com.yy.hiyo.channel.cbase.e.b.putLong("key_theme_big_face_guide", System.currentTimeMillis());
        return;
    L40:
        r16 = x0.k(R.string.chat_room_theme_panel_title);
        goto L41
    L42:
        m.l("ThemeRoomPresenter", "checkBigFaceGuideRunnable info is null", new Object[0]);
        return;
    L25:
        if (r9.isOffline() == true) goto L29;
        if (r9.getThemeId() != r1) goto L29;
        r11 = true;
        goto L30
    L32:
        r8 = null;
    L34:
        r12 = null;
        goto L35
    L7:
        r4 = 0;
        r1 = 0;
        goto L9
    }

    private final void Ff(int r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        hg(this, null, 1, null);
        if (Of() > 0) goto L17;
        ThemePanel r3 = this.l;
        if (r3 == null) goto L10;
        r3.w0();
    L10:
        getMCountDownTimer().i();
        ThemePanel r4 = this.l;
        if (r4 != null) goto L13;
        return;
    L13:
        if (r4.isShowing() == false) goto L15;
        r4.U1();
        return;
    L15:
        Kf();
        return;
    }

    private final void Gf(int r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        kg(this, false, null, 3, null);
        ThemePanel r0 = this.l;
        if (r0 == null) goto L8;
        r0.w0();
    L8:
        getMCountDownTimer().i();
        mg(this, false, 1, null);
        ig(false);
        Nf().q();
        ((ChatSeatPresenter) getPresenter(ChatSeatPresenter.class)).ch();
        getChannel().A3().oM();
        ThemePanel r1 = this.l;
        if (r1 != null) goto L11;
    L14:
        com.yy.hiyo.bigface.b r2 = (com.yy.hiyo.bigface.b) ServiceManagerProxy.getService(com.yy.hiyo.bigface.b.class);
        if (r2 == null) goto L17;
        r2.PE(e(), r5, true);
        r2.L8(e(), true, null);
    L17:
        Yf();
        return;
    L11:
        if (r1.isShowing() == false) goto L13;
        r1.U1();
        goto L14
    L13:
        Kf();
        goto L14
    }

    private final void Hf(ThemeOpenTask r3) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Rf();
        gg(r3);
        Long r4 = r3.remain_secs;
        Intrinsics.checkNotNullExpressionValue(r4, "actData.remain_secs");
        Jf(r4.longValue());
    }

    private final void If(boolean r6, UpgradeData r7) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Rf();
        jg(r6, r7);
        Long r8 = r7.left_time;
        Intrinsics.checkNotNullExpressionValue(r8, "themeData.left_time");
        Jf(r8.longValue());
        mg(this, false, 1, null);
        ig(true);
        Integer r2 = r7.theme_id;
        Intrinsics.checkNotNullExpressionValue(r2, "themeData.theme_id");
        Af(r2.intValue());
        com.yy.hiyo.channel.service.themeroom.b r3 = Pf().Zh();
        Integer r4 = r7.theme_id;
        Intrinsics.checkNotNullExpressionValue(r4, "themeData.theme_id");
        ThemeInfo r5 = r3.k(r4.intValue());
        if (r5 == null) goto L8;
        String r9 = r5.mic_border;
    L9:
        ((ChatSeatPresenter) getPresenter(ChatSeatPresenter.class)).bh(r9);
        com.yy.hiyo.bigface.b r10 = (com.yy.hiyo.bigface.b) ServiceManagerProxy.getService(com.yy.hiyo.bigface.b.class);
        if (r10 == null) goto L12;
        String r11 = e();
        Integer r12 = r7.theme_id;
        Intrinsics.checkNotNullExpressionValue(r12, "themeData.theme_id");
        r10.PE(r11, r12.intValue(), false);
        r10.L8(e(), true, null);
    L12:
        this.o = false;
        Df();
        getChannel().A3().vN(1);
        return;
    L8:
        r9 = null;
        goto L9
    }

    private final void Jf(long r4) {
        if (r4 <= 0) goto L5;
        getMCountDownTimer().g(r4);
        return;
    L5:
        getMCountDownTimer().i();
    }

    private final void Kf() {
        ThemePanel r0 = this.l;
        if (r0 != null) goto L5;
    L8:
        this.l = null;
        return;
    L5:
        if (r0.isShowing() == false) goto L7;
        ef().getPanelLayer().jc(r0, false);
    L7:
        r0.destroy();
        goto L8
    }

    private final int Mf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        if ((r0 instanceof com.yy.hiyo.channel.plugins.chat.a) == false) goto L5;
        com.yy.hiyo.channel.plugins.chat.a r1 = (com.yy.hiyo.channel.plugins.chat.a) r0;
    L6:
        if (r1 != null) goto L8;
        return 0;
    L8:
        return r1.M();
    L5:
        r1 = null;
        goto L6
    }

    private final ThemeMusicUtil Nf() {
        return (ThemeMusicUtil) this.q.getValue();
    }

    private final com.yy.hiyo.channel.service.themeroom.e Pf() {
        com.yy.hiyo.channel.base.service.pluginservice.a r0 = getChannel().c3(com.yy.hiyo.channel.service.themeroom.e.class);
        Intrinsics.checkNotNullExpressionValue(r0, "channel.getPluginService…eRoomService::class.java)");
        return (com.yy.hiyo.channel.service.themeroom.e) r0;
    }

    private final void Qf(UpgradeData r10, boolean r11, ThemeOpenTask r12) {
        int r0 = 0;
        if (r10 == null) goto L12;
        Integer r2 = r10.theme_id;
        Intrinsics.checkNotNullExpressionValue(r2, "theme.theme_id");
        if (r2.intValue() <= 0) goto L12;
        If(r11, r10);
        com.yy.hiyo.channel.service.themeroom.b r13 = Pf().Zh();
        Integer r3 = r10.theme_id;
        Intrinsics.checkNotNullExpressionValue(r3, "theme.theme_id");
        int r4 = r3.intValue();
        Integer r14 = r10.cur_lv;
        Intrinsics.checkNotNullExpressionValue(r14, "theme.cur_lv");
        ThemeLevel r15 = r13.m(r4, r14.intValue());
        if (r15 == null) goto L11;
        String r16 = r15.enter_url;
        if (r16 == null) goto L11;
        Intrinsics.checkNotNullExpressionValue(r16, "enter_url");
        Bf(r16);
    L11:
        boolean r17 = false;
    L13:
        if (r17 == false) goto L19;
        if (r12 == null) goto L19;
        Integer r18 = r12.theme_id;
        Intrinsics.checkNotNullExpressionValue(r18, "act.theme_id");
        if (r18.intValue() <= 0) goto L19;
        Hf(r12);
    L19:
        if ((!Pf().Zh().j().isEmpty()) == false) goto L38;
        CoThemeEntranceConf r19 = Pf().Zh().g();
        if (r19 == null) goto L23;
        Integer r110 = r19.entrance_pub_show_cnt_daily;
    L24:
        if (r110 != null) goto L26;
        int r111 = 0;
    L27:
        com.yy.hiyo.channel.cbase.e r112 = com.yy.hiyo.channel.cbase.e.b;
        String r5 = r112.getString("key_chat_theme_act_screen_publish_cnt", "");
        String r6 = s1.g(System.currentTimeMillis(), "year-mon-day");
        if (TextUtils.isEmpty(r5) == true) goto L35;
        Intrinsics.e(r5);
        List r7 = kotlin.text.h.J0(r5, new String[]{"#"}, false, 0, 6, null);
        if (r7.size() != 2) goto L35;
        if (p1.k(r6, (String) r7.get(0)) == false) goto L35;
        r0 = p1.N((String) r7.get(1));
    L35:
        if ((r111 - r0) <= 0) goto L39;
        zf();
        r112.putString("key_chat_theme_act_screen_publish_cnt", r6 + '#' + (r0 + 1));
        return;
    L39:
        return;
    L26:
        r111 = r110.intValue();
        goto L27
    L23:
        r110 = null;
        goto L24
    L38:
        return;
    L12:
        r17 = true;
        goto L13
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Rf() {
        if ((this.k instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        if (this.j != null) goto L9;
        FragmentActivity r1 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        ThemeBubbleView r0 = new ThemeBubbleView(r1, new a(this));
        this.j = r0;
        Intrinsics.e(r0);
        r0.setOnBubbleListener(new b(this));
        View r2 = this.k;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.weight.YYPlaceHolderView");
        ThemeBubbleView r3 = this.j;
        Intrinsics.e(r3);
        ((YYPlaceHolderView) r2).c(r3);
        this.k = null;
        return;
    }

    private final void Uf(boolean r9) {
        if (r9 == false) goto L12;
        ThemeOpenTask r10 = Pf().Th().getChatThemeActData();
        if (r10 == null) goto L6;
        Integer r11 = r10.theme_id;
    L7:
        if (r11 != null) goto L9;
        int r12 = 0;
    L10:
        Vf(true, true, r12, 3);
        g.a.b(Pf().Wh(), r12, Pf().si(r12), true);
        return;
    L9:
        r12 = r11.intValue();
        goto L10
    L6:
        r11 = null;
        goto L7
    L12:
        UpgradeData r13 = Pf().Th().getChatThemeData();
        if (r13 == null) goto L21;
        g r0 = g.a;
        com.yy.hiyo.channel.base.service.e0 r1 = getChannel();
        Integer r2 = r13.theme_id;
        Intrinsics.checkNotNullExpressionValue(r2, "it.theme_id");
        int r3 = r2.intValue();
        boolean r4 = Pf().Th().isNearByEnd();
        com.yy.hiyo.channel.service.themeroom.e r5 = Pf();
        Integer r6 = r13.theme_id;
        Intrinsics.checkNotNullExpressionValue(r6, "it.theme_id");
        r0.i(r1, r3, r4, r5.si(r6.intValue()));
        com.yy.hiyo.channel.service.themeroom.e r7 = Pf();
        Integer r14 = r13.theme_id;
        Intrinsics.checkNotNullExpressionValue(r14, "it.theme_id");
        ThemeInfo r15 = r7.hi(r14.intValue());
        if (r15 != null) goto L17;
        return;
    L17:
        if (TextUtils.isEmpty(r15.jump_url) == true) goto L19;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r15.jump_url);
        return;
    L19:
        Wf(this, true, false, 0, 0, 12, null);
        return;
    }

    public static /* synthetic */ void Wf(ThemeRoomPresenter r1, boolean r2, boolean r3, int r4, int r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = false;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = 0;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = 0;
    L11:
        r1.Vf(r2, r3, r4, r5);
    }

    private final void Xf() {
        z.i().p(com.yy.framework.core.e.e, this);
    }

    private final void Yf() {
        Runnable r0 = this.n;
        if (r0 == null) goto L6;
        u.Y(r0);
        this.n = null;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Zf(final int r4) {
        if (com.yy.appbase.account.a.a().getBoolean("key_chat_theme_act_close_tips", false) == false) goto L6;
        m.l("ThemeRoomPresenter", "showAffirmOpenThemeActDialog return!", new Object[0]);
        return;
    L6:
        FragmentActivity r1 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        ThemeTipsDialog.a r0 = new ThemeTipsDialog.a(r1);
        String r2 = x0.k(R.string.chat_room_theme_act_dialog_content2);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.chat_…heme_act_dialog_content2)");
        ThemeTipsDialog.a r3 = r0.p(r2);
        String r5 = x0.k(R.string.chat_room_theme_act_dialog_tips);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.chat_…om_theme_act_dialog_tips)");
        ThemeTipsDialog r6 = r3.q(r5).n(ThemeRoomPresenter$showAffirmOpenThemeActDialog$dialog$1.INSTANCE).o(new ThemeRoomPresenter$showAffirmOpenThemeActDialog$dialog$2(this, r4)).l();
        getDialogLinkManager().x(r6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ag(final int r4) {
        FragmentActivity r1 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        ThemeTipsDialog.a r0 = new ThemeTipsDialog.a(r1);
        String r2 = x0.k(R.string.chat_room_theme_act_dialog_content1);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.chat_…heme_act_dialog_content1)");
        ThemeTipsDialog r5 = r0.p(r2).o(new ThemeRoomPresenter$showAffirmOpenThemeRoomDialog$dialog$1(this, r4)).l();
        getDialogLinkManager().x(r5);
    }

    private final void bg() {
        int r0 = Of();
        g.a.o(e(), r0, Pf().si(r0));
        f0 r1 = new f0(x0.k(R.string.chat_room_theme_close_panel), x0.k(R.string.chat_room_theme_close_btn), x0.k(R.string.cancel), true, new e(this));
        getDialogLinkManager().x(r1);
    }

    private final void cg() {
        f0 r6 = new f0(x0.k(R.string.chat_room_theme_music_add_tips), x0.k(R.string.btn_open), x0.k(R.string.cancel), true, new ThemeRoomPresenter$showPlayThemeMusicDialog$dialog$1(this));
        getDialogLinkManager().x(r6);
    }

    private final void dg(com.yy.hiyo.channel.service.themeroom.j r3) {
        getChannel().U2().b(new f(this, r3));
    }

    private final void eg(boolean r3) {
        if (r3 == false) goto L4;
        String r4 = UriProvider.B();
    L5:
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r4;
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 0;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((com.yy.appbase.service.h0) ServiceManagerProxy.c().U(com.yy.appbase.service.h0.class)).loadUrl(r0);
        return;
    L4:
        r4 = UriProvider.C();
        goto L5
    }

    private final void fg() {
        z.i().t(com.yy.framework.core.e.e, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        if (this.p != null) goto L5;
        this.p = new com.yy.framework.core.ui.dialog.frame.h(((ChannelPageContext) getMvpContext()).getContext());
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.p;
        Intrinsics.e(r0);
        return r0;
    }

    private final com.yy.hiyo.channel.pk.b getMCountDownTimer() {
        return (com.yy.hiyo.channel.pk.b) this.i.getValue();
    }

    private final void gg(ThemeOpenTask r3) {
        if (r3 == null) goto L4;
        Integer r0 = r3.theme_id;
    L5:
        boolean r1 = false;
        if (r0 != null) goto L8;
        int r2 = 0;
    L9:
        if (r2 <= 0) goto L11;
        r1 = true;
    L11:
        if (r1 == false) goto L25;
        if (r3 == null) goto L21;
        ThemeBubbleView r4 = this.j;
        if (r4 == null) goto L16;
        r4.A0(r3);
    L16:
        com.yy.hiyo.channel.service.themeroom.b r5 = Pf().Zh();
        Integer r6 = r3.theme_id;
        Intrinsics.checkNotNullExpressionValue(r6, "it.theme_id");
        ThemeProgress r7 = r5.r(r6.intValue());
        if (r7 == null) goto L21;
        ThemeBubbleView r8 = this.j;
        if (r8 == null) goto L21;
        r8.G0(r7);
    L21:
        ThemeBubbleView r9 = this.j;
        if (r9 == null) goto L31;
        com.yy.weight.extensions.k.Y(r9);
        return;
    L31:
        return;
    L25:
        if (Of() <= 0) goto L27;
        return;
    L27:
        ThemeBubbleView r10 = this.j;
        if (r10 == null) goto L33;
        com.yy.weight.extensions.k.J(r10);
        return;
    L33:
        return;
    L8:
        r2 = r0.intValue();
        goto L9
    L4:
        r0 = null;
        goto L5
    }

    static /* synthetic */ void hg(ThemeRoomPresenter r0, ThemeOpenTask r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.gg(r1);
    }

    private final void ig(boolean r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (r5 == false) goto L18;
        UpgradeData r6 = Pf().Th().getChatThemeData();
        if (r6 == null) goto L18;
        com.yy.hiyo.channel.service.themeroom.b r1 = Pf().Zh();
        Integer r2 = r6.theme_id;
        Intrinsics.checkNotNullExpressionValue(r2, "theme_id");
        int r3 = r2.intValue();
        Integer r7 = r6.cur_lv;
        Intrinsics.checkNotNullExpressionValue(r7, "cur_lv");
        ThemeLevel r8 = r1.m(r3, r7.intValue());
        if (r8 == null) goto L18;
        if (com.yy.base.g.a() <= 1) goto L13;
    L15:
        com.yy.hiyo.channel.base.bean.theme.a r4 = new com.yy.hiyo.channel.base.bean.theme.a(r8.big_url);
    L16:
        ((ThemePresenter) getPresenter(ThemePresenter.class)).Q9().q(r4);
        return;
    L13:
        if (TextUtils.isEmpty(r8.low_big_url) == true) goto L15;
        r4 = new com.yy.hiyo.channel.base.bean.theme.a(r8.low_big_url);
    L18:
        ((ThemePresenter) getPresenter(ThemePresenter.class)).Q9().q(null);
    }

    private final void jg(boolean r9, UpgradeData r10) {
        String r0 = null;
        if (r10 == null) goto L5;
        Integer r1 = r10.theme_id;
    L6:
        boolean r2 = false;
        if (r1 != null) goto L9;
        int r3 = 0;
    L10:
        boolean r4 = true;
        if (r3 <= 0) goto L13;
        boolean r5 = true;
    L14:
        if (r5 == false) goto L61;
        ThemeBubbleView r6 = this.j;
        if (r6 != null) goto L18;
    L20:
        boolean r7 = false;
    L21:
        boolean r8 = !r7;
        if (r8 == true) goto L31;
        ThemeBubbleView r11 = this.j;
        if (r11 != null) goto L26;
    L28:
        boolean r12 = false;
    L29:
        if (r12 == true) goto L31;
        r8 = true;
        goto L31
    L26:
        if (r9 != r11.k0()) goto L28;
        r12 = true;
    L31:
        if (r10 == null) goto L55;
        com.yy.hiyo.channel.service.themeroom.e r13 = Pf();
        Integer r14 = r10.theme_id;
        Intrinsics.checkNotNullExpressionValue(r14, "it.theme_id");
        ThemeInfo r15 = r13.hi(r14.intValue());
        if (r15 == null) goto L35;
        r0 = r15.entrance_url;
    L35:
        ThemeBubbleView r16 = this.j;
        if (r16 == null) goto L38;
        com.yy.hiyo.channel.service.themeroom.b r17 = Pf().Zh();
        Integer r18 = r10.theme_id;
        Intrinsics.checkNotNullExpressionValue(r18, "it.theme_id");
        r16.B0(r9, r10, r17.o(r18.intValue()), r0);
    L38:
        com.yy.hiyo.channel.service.themeroom.b r19 = Pf().Zh();
        Integer r110 = r10.theme_id;
        Intrinsics.checkNotNullExpressionValue(r110, "it.theme_id");
        ThemeProgress r111 = r19.r(r110.intValue());
        if (r111 == null) goto L44;
        ThemeBubbleView r20 = this.j;
        if (r20 == null) goto L44;
        r20.G0(r111);
    L44:
        if (TextUtils.isEmpty(r0) == true) goto L53;
        ThemeBubbleView r112 = this.j;
        if (r112 != null) goto L48;
    L50:
        r4 = false;
    L51:
        if (r4 == false) goto L53;
    L54:
        r8 = r2;
        goto L55
    L48:
        if (r112.getVisibility() != 0) goto L50;
    L53:
        r2 = r8;
    L55:
        ThemeBubbleView r113 = this.j;
        if (r113 == null) goto L58;
        com.yy.weight.extensions.k.Y(r113);
    L58:
        if (r8 == false) goto L67;
        int r114 = Of();
        g.a.s(e(), r114, r9, Pf().si(r114));
        return;
    L67:
        return;
    L18:
        if (r6.getVisibility() != 0) goto L20;
        r7 = true;
        goto L21
    L61:
        if (Pf().Th().havePlayingAct() == false) goto L63;
        return;
    L63:
        ThemeBubbleView r21 = this.j;
        if (r21 == null) goto L69;
        com.yy.weight.extensions.k.J(r21);
        return;
    L69:
        return;
    L13:
        r5 = false;
        goto L14
    L9:
        r3 = r1.intValue();
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void kf(ThemeRoomPresenter r0, String r1) {
        Cf(r0, r1);
    }

    static /* synthetic */ void kg(ThemeRoomPresenter r0, boolean r1, UpgradeData r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = false;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = null;
    L8:
        r0.jg(r1, r2);
    }

    public static /* synthetic */ void lf(ThemeRoomPresenter r0) {
        Ef(r0);
    }

    private final void lg(boolean r5) {
        if (r5 == true) goto L6;
        if (this.m != Of()) goto L6;
        return;
    L6:
        if (isDestroyed() == true) goto L43;
        if (r5 == true) goto L11;
        this.m = Of();
    L11:
        if (ServiceManagerProxy.d() == null) goto L44;
        c0 r6 = ServiceManagerProxy.d();
        com.yy.hiyo.wallet.base.revenue.prop.bean.b r0 = null;
        if (r6 == null) goto L17;
        com.yy.hiyo.wallet.base.k r7 = (com.yy.hiyo.wallet.base.k) r6.U(com.yy.hiyo.wallet.base.k.class);
        if (r7 == null) goto L17;
        com.yy.hiyo.wallet.base.revenue.prop.e r8 = r7.qm(e());
    L19:
        if (this.m <= 0) goto L27;
        com.yy.hiyo.wallet.base.revenue.prop.bean.b r1 = new com.yy.hiyo.wallet.base.revenue.prop.bean.b();
        r1.b(this.m);
        if (r8 == null) goto L23;
        GiftHandlerParam r2 = r8.e();
    L24:
        if (r2 == null) goto L33;
        r2.setExpand(r1);
    L33:
        if (r8 == null) goto L38;
        GiftHandlerParam r3 = r8.e();
        if (r3 == null) goto L38;
        r0 = r3.getExpand();
    L38:
        if (r0 == null) goto L40;
        m.l("ThemeRoomPresenter", "expand:" + com.yy.base.utils.json.a.o(r8.e().getExpand()), new Object[0]);
    L41:
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Bf();
        return;
    L40:
        m.l("ThemeRoomPresenter", "expand is null", new Object[0]);
        goto L41
    L23:
        r2 = null;
        goto L24
    L27:
        if (r8 == null) goto L29;
        GiftHandlerParam r4 = r8.e();
    L30:
        if (r4 == null) goto L33;
        r4.setExpand(null);
        goto L33
    L29:
        r4 = null;
    L17:
        r8 = null;
        goto L19
    L44:
        return;
    }

    public static final /* synthetic */ void mf(ThemeRoomPresenter r0, int r1) {
        r0.Af(r1);
    }

    static /* synthetic */ void mg(ThemeRoomPresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.lg(r1);
    }

    public static final /* synthetic */ int nf(ThemeRoomPresenter r0) {
        return r0.Mf();
    }

    public static final /* synthetic */ ThemeBubbleView pf(ThemeRoomPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ ThemeMusicUtil qf(ThemeRoomPresenter r0) {
        return r0.Nf();
    }

    public static final /* synthetic */ ThemePanel rf(ThemeRoomPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.service.themeroom.e sf(ThemeRoomPresenter r0) {
        return r0.Pf();
    }

    public static final /* synthetic */ void tf(ThemeRoomPresenter r0, UpgradeData r1, boolean r2, ThemeOpenTask r3) {
        r0.Qf(r1, r2, r3);
    }

    public static final /* synthetic */ void uf(ThemeRoomPresenter r0, boolean r1) {
        r0.Uf(r1);
    }

    public static final /* synthetic */ void vf(ThemeRoomPresenter r0, int r1) {
        r0.ag(r1);
    }

    public static final /* synthetic */ void wf(ThemeRoomPresenter r0) {
        r0.bg();
    }

    public static final /* synthetic */ void xf(ThemeRoomPresenter r0, com.yy.hiyo.channel.service.themeroom.j r1) {
        r0.dg(r1);
    }

    public static final /* synthetic */ void yf(ThemeRoomPresenter r0, boolean r1) {
        r0.eg(r1);
    }

    private final void zf() {
        String r0 = x0.k(R.string.chat_room_theme_act_screen_publish_text2);
        String r1 = com.yy.base.env.a.a() + "channel/themeroom/openActPanel?from=1";
        String r2 = com.yy.hiyo.channel.plugins.chat.c.a.f();
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r3 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        Intrinsics.checkNotNullExpressionValue(r0, "screenText");
        BaseImMsg r4 = r3.R(r2, r0, r1);
        if (isDestroyed() == true) goto L8;
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r5 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r5 == null) goto L9;
        r5.b8(r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        Tf((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    public final int Lf() {
        ThemeOpenTask r0 = Pf().Th().getChatThemeActData();
        if (r0 == null) goto L5;
        Integer r1 = r0.theme_id;
    L6:
        if (r1 != null) goto L9;
        return 0;
    L9:
        return r1.intValue();
    L5:
        r1 = null;
        goto L6
    }

    public final int Of() {
        return Pf().fi();
    }

    public void Sf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        getChannel().R2().Y2(this.r);
    }

    public void Tf(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        Xf();
        this.h.d(Pf().Th());
        final com.yy.hiyo.channel.service.themeroom.e r4 = Pf();
        r4.Yi(true, new ThemeRoomPresenter$onPageAttach$1$1(r4, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Vf(boolean r11, boolean r12, int r13, int r14) {
        final com.yy.hiyo.channel.service.themeroom.e r0 = Pf();
        if (this.l != null) goto L5;
        FragmentActivity r2 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        e0 r3 = ef().getPanelLayer();
        Intrinsics.checkNotNullExpressionValue(r3, "window.panelLayer");
        this.l = new ThemePanel(r2, r3, r0, new ThemeRoomPresenter$openThemePanel$1(this, r0));
    L5:
        e0 r1 = ef().getPanelLayer();
        ThemePanel r4 = this.l;
        Intrinsics.e(r4);
        boolean r5 = true;
        r1.xc(r4, true);
        ThemePanel r6 = this.l;
        Intrinsics.e(r6);
        r6.S1(getChannel().t3().j1(com.yy.appbase.account.b.n()), r11, r12, r13, r14);
        if (r12 == true) goto L15;
        int r15 = Of();
        g r16 = g.a;
        com.yy.hiyo.channel.base.service.e0 r17 = getChannel();
        if (r15 > 0) goto L11;
        r5 = false;
    L11:
        r16.t(r17, r5);
        if (r15 > 0) goto L16;
        r0.cj(new ThemeRoomPresenter$openThemePanel$2(this));
        return;
    L16:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        Sf((ChannelPageContext) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.chat.IChatThemeRoomPresenter
    public void jf() {
        this.o = true;
        if (Of() <= 0) goto L6;
        m.l("ThemeRoomPresenter", "removeBigFaceGuide", new Object[0]);
        Yf();
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 == null) goto L12;
        Object r0 = r3.b;
        if (r0 != null) goto L6;
        return;
    L6:
        if (com.yy.framework.core.e.e != r3.a) goto L14;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r0).booleanValue() == false) goto L10;
        m.l("ThemeRoomPresenter", "N_FOREGROUND_CHANGE: true -> checkCurrentPkState", new Object[0]);
        com.yy.hiyo.channel.service.themeroom.e.Vi(Pf(), null, 1, null);
        return;
    L10:
        m.l("ThemeRoomPresenter", "N_FOREGROUND_CHANGE: false -> checkCurrentPkState", new Object[0]);
        return;
    L14:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_interruptThemeNotify", sourceClass = ChatThemeRoomData.class, thread = 1)
    public final void onApplyOpenNewThemeNotify(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if ((r2.o() instanceof com.yy.hiyo.channel.service.themeroom.f) == false) goto L8;
        com.yy.hiyo.channel.service.themeroom.f r3 = (com.yy.hiyo.channel.service.themeroom.f) r2.o();
        if (r3 == null) goto L9;
        Zf(r3.a());
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_closeActNotify", sourceClass = ChatThemeRoomData.class, thread = 1)
    public final void onCloseThemeActNotify(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if ((r2.o() instanceof com.yy.hiyo.channel.service.themeroom.c) == false) goto L8;
        com.yy.hiyo.channel.service.themeroom.c r3 = (com.yy.hiyo.channel.service.themeroom.c) r2.o();
        if (r3 == null) goto L9;
        Ff(r3.a());
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_closeNotify", sourceClass = ChatThemeRoomData.class, thread = 1)
    public final void onCloseThemeRoomNotify(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if ((r2.o() instanceof com.yy.hiyo.channel.service.themeroom.d) == false) goto L8;
        com.yy.hiyo.channel.service.themeroom.d r3 = (com.yy.hiyo.channel.service.themeroom.d) r2.o();
        if (r3 == null) goto L9;
        Gf(r3.a());
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        if (this.m == 0) goto L5;
        this.m = 0;
        lg(true);
    L5:
        super.onDestroy();
        getMCountDownTimer().i();
        this.h.a();
        fg();
        getChannel().R2().k1(this.r);
        this.k = null;
        ThemeBubbleView r1 = this.j;
        if (r1 == null) goto L8;
        r1.n0();
    L8:
        this.j = null;
        Kf();
        Nf().f();
        Yf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Sf((ChannelPageContext) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "kvo_openActPanelNotify", sourceClass = ChatThemeRoomData.class, thread = 1)
    public final void onOpenActPanelNotify(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        if ((r5.o() instanceof com.yy.hiyo.channel.service.themeroom.g) == false) goto L8;
        com.yy.hiyo.channel.service.themeroom.g r6 = (com.yy.hiyo.channel.service.themeroom.g) r5.o();
        if (r6 == null) goto L9;
        ((ThemeRoomPresenter) ((ChannelPageContext) getMvpContext()).getPresenter(ThemeRoomPresenter.class)).Vf(false, true, r6.b(), r6.a());
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_openActNotify", sourceClass = ChatThemeRoomData.class, thread = 1)
    public final void onOpenThemeActNotify(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if ((r2.o() instanceof com.yy.hiyo.channel.service.themeroom.h) == false) goto L8;
        com.yy.hiyo.channel.service.themeroom.h r3 = (com.yy.hiyo.channel.service.themeroom.h) r2.o();
        if (r3 == null) goto L9;
        Hf(r3.a());
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_openNotify", sourceClass = ChatThemeRoomData.class, thread = 1)
    public final void onOpenThemeRoomNotify(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if ((r2.o() instanceof com.yy.hiyo.channel.service.themeroom.i) == false) goto L8;
        com.yy.hiyo.channel.service.themeroom.i r3 = (com.yy.hiyo.channel.service.themeroom.i) r2.o();
        if (r3 == null) goto L9;
        If(r3.b(), r3.a());
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_changeOwnerNotify", sourceClass = ChatThemeRoomData.class, thread = 1)
    public final void onOwnerChangedNotify(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if ((r2.o() instanceof Integer) == false) goto L10;
        Integer r3 = (Integer) r2.o();
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.intValue() <= 0) goto L12;
        cg();
        return;
    L12:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_chat_theme_act_data", sourceClass = ChatThemeRoomData.class, thread = 1)
    public final void onThemeActDataChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if ((r3.o() instanceof ThemeOpenTask) == false) goto L13;
        ThemeOpenTask r4 = (ThemeOpenTask) r3.o();
        if (r4 == null) goto L14;
        Integer r0 = r4.theme_id;
        Intrinsics.checkNotNullExpressionValue(r0, "it.theme_id");
        if (r0.intValue() <= 0) goto L11;
        gg(r4);
        Long r5 = r4.remain_secs;
        Intrinsics.checkNotNullExpressionValue(r5, "it.remain_secs");
        Jf(r5.longValue());
        ThemePanel r6 = this.l;
        if (r6 == null) goto L15;
        r6.F0();
        return;
    L15:
        return;
    L11:
        m.l("ThemeRoomPresenter", "theme id is empty!", new Object[0]);
        hg(this, null, 1, null);
        return;
    L14:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_chat_theme_data", sourceClass = ChatThemeRoomData.class, thread = 1)
    public final void onThemeDataChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if ((r4.o() instanceof UpgradeData) == false) goto L13;
        UpgradeData r5 = (UpgradeData) r4.o();
        if (r5 == null) goto L14;
        Integer r0 = r5.theme_id;
        Intrinsics.checkNotNullExpressionValue(r0, "it.theme_id");
        if (r0.intValue() > 0) goto L9;
        m.l("ThemeRoomPresenter", "theme id is empty!", new Object[0]);
        kg(this, false, null, 3, null);
        return;
    L9:
        jg(Pf().Th().isNearByEnd(), r5);
        Long r6 = r5.left_time;
        Intrinsics.checkNotNullExpressionValue(r6, "it.left_time");
        Jf(r6.longValue());
        ThemePanel r7 = this.l;
        if (r7 == null) goto L16;
        r7.H0();
        return;
    L16:
        return;
    L14:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_upgradeNotify", sourceClass = ChatThemeRoomData.class, thread = 1)
    public final void onUpgradedRoomNotify(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if ((r4.o() instanceof com.yy.hiyo.channel.service.themeroom.j) == false) goto L8;
        com.yy.hiyo.channel.service.themeroom.j r5 = (com.yy.hiyo.channel.service.themeroom.j) r4.o();
        if (r5 == null) goto L9;
        u.X(new d(this, r5), 2000);
        ig(true);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        this.k = r2;
    }
}
