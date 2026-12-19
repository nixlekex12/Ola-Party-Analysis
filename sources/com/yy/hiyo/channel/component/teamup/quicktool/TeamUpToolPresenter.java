package com.yy.hiyo.channel.component.teamup.quicktool;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import biz.PicSendMode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.ic;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.teamup.ITeamUpPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TeamUpToolPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {
    private QuickToolsView h;

    @NotNull
    private final kotlin.j i;
    private boolean j;

    @NotNull
    private final com.yy.hiyo.channel.base.callback.h k;

    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Integer.valueOf(((com.yy.hiyo.channel.component.teamup.quicktool.a) r1).d()), Integer.valueOf(((com.yy.hiyo.channel.component.teamup.quicktool.a) r2).d()));
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpToolPresenter a;

        b(TeamUpToolPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            TeamUpToolPresenter.pf(this.a);
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            TeamUpToolPresenter.pf(this.a);
        }
    }

    public static final class c extends com.yy.hiyo.camera.base.ablum_select.listener.b {
        final /* synthetic */ com.yy.hiyo.camera.base.a a;
        final /* synthetic */ TeamUpToolPresenter b;

        c(com.yy.hiyo.camera.base.a r1, TeamUpToolPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.appbase.service.callback.m
        public void L5(@Nullable String r4) {
            super.L5(r4);
            if (r.e(r4) == false) goto L7;
            m.d("BaseToolEvent", "chooseFromGallery onFinish path null", new Object[0]);
            return;
        L7:
            if (x1.A(r4) == false) goto L12;
            BottomPresenter r0 = (BottomPresenter) this.b.getPresenter(BottomPresenter.class);
            if (r0 == null) goto L13;
            Intrinsics.e(r4);
            r0.Ph(new String[]{r4});
            return;
        L13:
            return;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.hiyo.camera.base.ablum_select.listener.a
        public void V5() {
            super.V5();
            this.a.Zq();
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.hiyo.camera.base.ablum_select.listener.a
        public void W9(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.appbase.service.callback.m
        public void onBackPress() {
            super.onBackPress();
            this.a.Zq();
        }
    }

    public static final class d implements QuickToolsView.d {
        final /* synthetic */ TeamUpToolPresenter a;

        d(TeamUpToolPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.teamup.quicktool.QuickToolsView.d
        public void a() {
            TeamUpToolPresenter.kf(this.a);
        }

        @Override // com.yy.hiyo.channel.component.teamup.quicktool.QuickToolsView.d
        public void b() {
            this.a.sf();
            com.yy.hiyo.channel.cbase.module.teamup.a.a.G(this.a.e(), TeamUpToolPresenter.mf(this.a), TeamUpToolPresenter.nf(this.a));
        }

        @Override // com.yy.hiyo.channel.component.teamup.quicktool.QuickToolsView.d
        public void c() {
            this.a.tf();
        }

        @Override // com.yy.hiyo.channel.component.teamup.quicktool.QuickToolsView.d
        public void d() {
            TeamUpToolPresenter.lf(this.a);
            com.yy.hiyo.channel.cbase.module.teamup.a.a.B(this.a.e(), TeamUpToolPresenter.mf(this.a), TeamUpToolPresenter.nf(this.a));
        }
    }

    public TeamUpToolPresenter() {
        this.i = kotlin.k.b(new TeamUpToolPresenter$dialogLinkManager$2(this));
        this.k = new k(this);
    }

    private final void bindData() {
        List<com.yy.hiyo.channel.component.teamup.quicktool.a> r0 = qf();
        QuickToolsView r2 = null;
        if (r0.isEmpty() == false) goto L9;
        QuickToolsView r1 = this.h;
        if (r1 != null) goto L7;
        Intrinsics.x("mView");
    L8:
        com.yy.weight.extensions.k.E(r2);
        return;
    L7:
        r2 = r1;
        goto L8
    L9:
        QuickToolsView r3 = this.h;
        if (r3 != null) goto L12;
        Intrinsics.x("mView");
        r3 = null;
    L12:
        r3.setData(r0);
        QuickToolsView r4 = this.h;
        if (r4 != null) goto L15;
        Intrinsics.x("mView");
    L16:
        com.yy.weight.extensions.k.Y(r2);
        return;
    L15:
        r2 = r4;
        goto L16
    }

    private final com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.i.getValue();
    }

    public static /* synthetic */ void jf(TeamUpToolPresenter r0, String r1, q r2) {
        yf(r0, r1, r2);
    }

    public static final /* synthetic */ void kf(TeamUpToolPresenter r0) {
        r0.rf();
    }

    public static final /* synthetic */ void lf(TeamUpToolPresenter r0) {
        r0.uf();
    }

    public static final /* synthetic */ String mf(TeamUpToolPresenter r0) {
        return r0.vf();
    }

    public static final /* synthetic */ String nf(TeamUpToolPresenter r0) {
        return r0.wf();
    }

    public static final /* synthetic */ void pf(TeamUpToolPresenter r0) {
        r0.zf();
    }

    private final List<com.yy.hiyo.channel.component.teamup.quicktool.a> qf() {
        ArrayList r0 = new ArrayList();
        ic.b r1 = ic.b.a();
        if (r1 == null) goto L41;
        ic.c r3 = r1.a();
        if (r3 != null) goto L7;
    L9:
        ic.c r4 = r1.d();
        Boolean r5 = null;
        if (r4 == null) goto L23;
        String r6 = getChannel().R2().yf().getPluginId();
        boolean r7 = getChannel().t().baseInfo.sendPicSwitch;
        this.j = r7;
        if (r4.b() == false) goto L23;
        if (r4.c() == null) goto L21;
        List<String> r8 = r4.c();
        if (r8 == null) goto L18;
        Boolean r9 = Boolean.valueOf(r8.contains(r6));
    L20:
        if (com.yy.appbase.extension.a.a(r9) == false) goto L23;
    L18:
        r9 = null;
    L21:
        if (r7 == false) goto L23;
        String r10 = x0.k(R.string.teamup_tools_screenshot);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.teamup_tools_screenshot)");
        r0.add(new com.yy.hiyo.channel.component.teamup.quicktool.a(R.drawable.icon_teamup_screenshot, r10, 2, r4.a()));
        com.yy.hiyo.channel.cbase.module.teamup.a.a.C(e(), vf(), wf());
    L23:
        ic.c r11 = r1.b();
        if (r11 == null) goto L35;
        String r12 = getChannel().R2().yf().getPluginId();
        if (r11.b() == false) goto L35;
        if (r11.c() == null) goto L34;
        List<String> r13 = r11.c();
        if (r13 == null) goto L33;
        r5 = Boolean.valueOf(r13.contains(r12));
    L33:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L35;
    L34:
        String r14 = x0.k(R.string.teamup_tools_code);
        Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.teamup_tools_code)");
        r0.add(new com.yy.hiyo.channel.component.teamup.quicktool.a(R.drawable.icon_teamup_code, r14, 3, r11.a()));
        com.yy.hiyo.channel.cbase.module.teamup.a.a.J(e(), vf(), wf());
    L35:
        ic.c r2 = r1.c();
        if (r2 == null) goto L41;
        if (r2.b() == false) goto L41;
        String r15 = x0.k(R.string.feedback_title);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.feedback_title)");
        r0.add(new com.yy.hiyo.channel.component.teamup.quicktool.a(R.drawable.icon_teamup_feedback, r15, 4, r2.a()));
        goto L41
    L7:
        if (r3.b() == false) goto L9;
        String r16 = x0.k(R.string.teamup_tools_card);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.teamup_tools_card)");
        r0.add(new com.yy.hiyo.channel.component.teamup.quicktool.a(R.drawable.icon_teamup_card, r16, 1, r3.a()));
    L41:
        if (r0.size() <= 1) goto L43;
        kotlin.collections.r.z(r0, new a());
    L43:
        return r0;
    }

    private final void rf() {
        ((m1) ServiceManagerProxy.getService(m1.class)).qg(com.yy.appbase.account.b.n(), new b(this));
    }

    private final void uf() {
        AlbumConfig r0 = AlbumConfig.getDefault();
        r0.singleSelectMode = true;
        r0.maxCount = 1;
        r0.type = 5;
        r0.mMediaMode = 4;
        r0.styleType = 3;
        Map<String, Object> r1 = r0.toolMap;
        Intrinsics.checkNotNullExpressionValue(r1, "toolMap");
        r1.put("PAGESOURCE", "6");
        Map<String, Object> r2 = r0.toolMap;
        Intrinsics.checkNotNullExpressionValue(r2, "toolMap");
        r2.put("TOOL_RECORD_EXIT_CHANNEL", Boolean.FALSE);
        com.yy.appbase.permission.i r3 = new com.yy.appbase.permission.i(2);
        com.yy.hiyo.camera.base.d r4 = new com.yy.hiyo.camera.base.d(6, 1.0f);
        r4.h(r3);
        com.yy.hiyo.camera.base.a r5 = (com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class);
        if (r5 == null) goto L6;
        r5.Ep("FTChannelBottomBar", r4, r0, new c(r5, this));
        return;
    }

    private final String vf() {
        com.yy.hiyo.channel.base.service.plugin.a r0 = getChannel().R2();
        if (r0 == null) goto L7;
        ChannelPluginData r1 = r0.yf();
        if (r1 == null) goto L7;
        return r1.getPluginId();
    L7:
        return null;
    }

    private final String wf() {
        return String.valueOf(getChannel().t3().d4());
    }

    private final View xf() {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.h = new QuickToolsView(r1, null, 0, 6, null);
        bindData();
        QuickToolsView r0 = this.h;
        if (r0 != null) goto L5;
        Intrinsics.x("mView");
        r0 = null;
    L5:
        r0.setOnClickListener(new d(this));
        QuickToolsView r2 = this.h;
        if (r2 != null) goto L9;
        Intrinsics.x("mView");
        return null;
    L9:
        return r2;
    }

    private static final void yf(TeamUpToolPresenter r3, String r4, q r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r5.b != q.b.o0) goto L17;
        NotifyDataDefine.SetPicSendMode r6 = r5.c.g0;
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L15;
        com.yy.hiyo.channel.base.service.j r7 = r0.tm(r4);
        if (r7 == null) goto L15;
        if (r6.picSendMode != PicSendMode.PSM_ENABLE.getValue()) goto L11;
        boolean r1 = true;
    L12:
        r7.x().Te(r1);
        if (r1 == r3.j) goto L15;
        r3.j = r1;
        r3.bindData();
        goto L15
    L11:
        r1 = false;
    L15:
        m.l("TeamUpMatchPresenter", "onReceive UriSetPicSendMode data = " + r6, new Object[0]);
        return;
    }

    private final void zf() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == false) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> r1 = ((m1) ServiceManagerProxy.getService(m1.class)).a().getGameInfoList();
        if (r1 != null) goto L8;
    L11:
        boolean r2 = true;
    L12:
        if (r2 == false) goto L31;
        com.yy.hiyo.channel.base.service.plugin.a r3 = getChannel().R2();
        if (r3 == null) goto L18;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L18;
        String r5 = r4.getPluginId();
    L20:
        if (TextUtils.isEmpty(r5) == false) goto L27;
        List<GameInfo> r6 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getCreateRoomOuterGameList();
        if (r6 == null) goto L26;
        GameInfo r7 = r6.get(0);
        if (r7 == null) goto L26;
        r5 = r7.gid;
    L26:
        r5 = null;
    L27:
        BasePresenter r0 = getPresenter(ITeamUpPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(ITeamUpPresenter::class.java)");
        ITeamUpPresenter r8 = (ITeamUpPresenter) r0;
        if (r5 != null) goto L30;
        r5 = "";
    L30:
        ITeamUpPresenter.uf(r8, r5, false, 2, null);
        return;
    L18:
        r5 = null;
        goto L20
    L31:
        ((ITeamUpPresenter) getPresenter(ITeamUpPresenter.class)).vf();
        return;
    L8:
        if (r1.isEmpty() == true) goto L11;
        r2 = false;
        goto L12
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L8;
        l r5 = (l) r4.U(l.class);
        if (r5 == null) goto L9;
        r5.Cb(this.k);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r2) {
        super.la(r2);
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L8;
        l r4 = (l) r3.U(l.class);
        if (r4 == null) goto L9;
        r4.Fl(this.k);
        return;
    L9:
        return;
    }

    public final void sf() {
        if (getChannel().T2().W8() == false) goto L5;
        j r1 = new j(getChannel().s3().Tb());
        r1.r(new TeamUpToolPresenter$clickCodeAction$dialog$1$1(this));
        getDialogLinkManager().x(r1);
        com.yy.hiyo.channel.cbase.module.teamup.a.a.H(e(), vf(), wf());
        return;
    L5:
        ToastUtils.m(com.yy.base.g.b, R.string.teamup_code_only_micup, 0);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        ((YYPlaceHolderView) r2).c(xf());
    }

    public final void tf() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "rome_feedback_click").p("room_id", e()).p("gid", cf()).p("User_role", String.valueOf(getChannel().t3().d4()));
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…e.myRoleCache.toString())");
        com.yy.appbase.extensions.e.b(r0);
        v r1 = v.r();
        Message r2 = Message.obtain();
        r2.what = com.yy.hiyo.mixmodule.base.b.i;
        r2.arg1 = 11;
        r2.arg2 = 12;
        r1.v(r2);
    }
}
