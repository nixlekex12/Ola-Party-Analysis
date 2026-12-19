package com.yy.hiyo.channel.plugins.general.party.main;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.y0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.module.main.plugins.general.PartyPanelViewModel;
import com.yy.hiyo.channel.plugins.general.party.entrance.PartyEntrancePresenterV2;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameLobbyPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ShowInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyPresenter extends PartyPanelViewModel {

    @NotNull
    public static final a k = null;

    @Nullable
    private PartyPage h;
    private int i;

    @Nullable
    private ArrayList<WeakReference<com.yy.framework.core.ui.l.e>> j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.common.e<com.yy.hiyo.channel.component.invite.online.data.h> {
        final /* synthetic */ PartyPresenter a;
        final /* synthetic */ boolean b;

        b(PartyPresenter r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable com.yy.hiyo.channel.component.invite.online.data.h r3) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            PartyPage r0 = PartyPresenter.pf(this.a);
            if (r0 == null) goto L9;
            r0.S3(r3);
        L9:
            if (this.b == false) goto L12;
            ((PartyEntrancePresenterV2) this.a.getPresenter(PartyEntrancePresenterV2.class)).vf(r3);
            return;
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(com.yy.hiyo.channel.component.invite.online.data.h r1) {
            a(r1);
        }
    }

    public static final class c implements PartyModel.a {
        final /* synthetic */ PartyPresenter a;

        c(PartyPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.PartyModel.a
        public void a(@NotNull ArrayList<f1> r2, @NotNull ThemeItemBean r3, @Nullable List<Long> r4) {
            Intrinsics.checkNotNullParameter(r2, "roomList");
            Intrinsics.checkNotNullParameter(r3, "themeItemBean");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            PartyPresenter.qf(this.a, r2, r3);
            PartyPage r5 = PartyPresenter.pf(this.a);
            if (r5 == null) goto L9;
            r5.a4(!com.yy.base.utils.r.f(r4), r4);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.PartyModel.a
        public void b(long r1, @Nullable String r3) {
        }
    }

    public static final class d implements PartyModel.a {
        final /* synthetic */ PartyPresenter a;

        d(PartyPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.PartyModel.a
        public void a(@NotNull ArrayList<f1> r1, @NotNull ThemeItemBean r2, @Nullable List<Long> r3) {
            Intrinsics.checkNotNullParameter(r1, "roomList");
            Intrinsics.checkNotNullParameter(r2, "themeItemBean");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            PartyPresenter.qf(this.a, r1, r2);
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.PartyModel.a
        public void b(long r1, @Nullable String r3) {
        }
    }

    public static final class e implements com.yy.appbase.callback.b<List<? extends f1>> {
        e() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends f1> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable List<f1> r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
        }
    }

    static {
        k = new a(null);
    }

    public PartyPresenter() {
    }

    private final void Af() {
        PartyModel.a.d(e(), new d(this));
    }

    private final void Ef() {
        ((ThemePresenter) getPresenter(ThemePresenter.class)).lf().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), new h(this));
    }

    private static final void Ff(PartyPresenter r1, ThemeItemBean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PartyPage r3 = r1.h;
        if (r3 == null) goto L9;
        if (r2 == null) goto L6;
        String r4 = r2.getUrl();
    L7:
        r3.Y3(r4);
        return;
    L6:
        r4 = null;
        goto L7
    }

    private static final void Hf(final PartyPresenter r1, y0 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.d(new j(r1));
    }

    private static final void If(PartyPresenter r1, ChannelPermissionData r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i = r2.getGroupPartyMaxCount();
        PartyPage r3 = r1.h;
        if (r3 == null) goto L6;
        r3.c4();
        return;
    }

    private final void Of() {
        if (getChannel().t().baseInfo.isFamily() == false) goto L6;
        getChannel().E3().F5(e(), new e());
        return;
    }

    private final void Pf(ArrayList<f1> r9, ThemeItemBean r10) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r11 = r9.iterator();
    L4:
        if (r11.hasNext() == false) goto L11;
        Object r1 = r11.next();
        f1 r2 = (f1) r1;
        if (r2.a().ownerUid != com.yy.appbase.account.b.n()) goto L8;
        boolean r3 = false;
    L9:
        if (r3 == true) goto L4;
        r0.add(r1);
        goto L4
    L8:
        r3 = r2.a().isPrivate;
        goto L9
    L11:
        ((ThemePresenter) getPresenter(ThemePresenter.class)).nf(r10);
        PartyPage r12 = this.h;
        if (r12 == null) goto L20;
        r12.T3(r0);
        return;
    }

    public static /* synthetic */ void lf(PartyPresenter r0, ThemeItemBean r1) {
        Ff(r0, r1);
    }

    public static /* synthetic */ void mf(PartyPresenter r0, ChannelPermissionData r1) {
        If(r0, r1);
    }

    public static /* synthetic */ void nf(PartyPresenter r0, y0 r1) {
        Hf(r0, r1);
    }

    public static final /* synthetic */ PartyPage pf(PartyPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void qf(PartyPresenter r0, ArrayList r1, ThemeItemBean r2) {
        r0.Pf(r1, r2);
    }

    public static /* synthetic */ void yf(PartyPresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.xf(r1);
    }

    private final void zf() {
        PartyModel.a.c(e(), new c(this));
    }

    @Nullable
    public final View Bf() {
        return ((GameLobbyPresenter) getPresenter(GameLobbyPresenter.class)).Mf();
    }

    public final boolean C8() {
        return getChannel().t3().I8(com.yy.appbase.account.b.n());
    }

    public final int Cf() {
        return this.i;
    }

    public void Df(boolean r2) {
        PartyPage r0 = this.h;
        if (r0 == null) goto L6;
        r0.O3(r2);
        return;
    }

    public final int Gf() {
        return getChannel().t3().d4();
    }

    public final void Jf(@Nullable com.yy.framework.core.ui.l r4) {
        ArrayList<WeakReference<com.yy.framework.core.ui.l.e>> r0 = this.j;
        if (r0 == null) goto L18;
        Intrinsics.e(r0);
        if (r0.size() == 0) goto L26;
        ArrayList<WeakReference<com.yy.framework.core.ui.l.e>> r1 = this.j;
        Intrinsics.e(r1);
        Iterator<WeakReference<com.yy.framework.core.ui.l.e>> r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L27;
        WeakReference<com.yy.framework.core.ui.l.e> r3 = r2.next();
        if (r3 == null) goto L13;
        com.yy.framework.core.ui.l.e r5 = r3.get();
    L14:
        if (r5 == null) goto L9;
        com.yy.framework.core.ui.l.e r6 = r3.get();
        if (r6 == null) goto L9;
        r6.o9(r4);
        goto L9
    L13:
        r5 = null;
        goto L14
    L27:
        return;
    L26:
        return;
    }

    public final void Kf(@Nullable com.yy.framework.core.ui.l r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        GameLobbyPresenter r0 = (GameLobbyPresenter) getPresenter(GameLobbyPresenter.class);
        r0.fg();
        r0.dg(new PartyPresenter$onPageShown$1$1(this));
        ArrayList<WeakReference<com.yy.framework.core.ui.l.e>> r1 = this.j;
        if (r1 == null) goto L21;
        Intrinsics.e(r1);
        if (r1.size() == 0) goto L29;
        ArrayList<WeakReference<com.yy.framework.core.ui.l.e>> r2 = this.j;
        Intrinsics.e(r2);
        Iterator<WeakReference<com.yy.framework.core.ui.l.e>> r3 = r2.iterator();
    L12:
        if (r3.hasNext() == false) goto L30;
        WeakReference<com.yy.framework.core.ui.l.e> r5 = r3.next();
        if (r5 == null) goto L16;
        com.yy.framework.core.ui.l.e r6 = r5.get();
    L17:
        if (r6 == null) goto L12;
        com.yy.framework.core.ui.l.e r7 = r5.get();
        if (r7 == null) goto L12;
        r7.t3(r4);
        goto L12
    L16:
        r6 = null;
        goto L17
    L30:
        return;
    L29:
        return;
    }

    public final void Lf(@NotNull f1 r8) {
        Intrinsics.checkNotNullParameter(r8, "bean");
        boolean r1 = false;
        com.yy.base.logger.m.l("PartyPresenter", "openChannel PartyRoomBean: " + r8, new Object[0]);
        if (Intrinsics.c(r8.a().getChannelId(), ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().e()) == false) goto L6;
        com.yy.base.logger.m.l("PartyPresenter", "click the same item.", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r0 == null) goto L15;
        e0 r2 = r0.getChannel();
        if (r2 == null) goto L15;
        d1 r3 = r2.t3();
        if (r3 == null) goto L15;
        if (r3.S1() != true) goto L15;
        boolean r4 = true;
    L16:
        if (r4 == true) goto L28;
        com.yy.hiyo.channel.cbase.context.c r5 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r5 == null) goto L26;
        e0 r6 = r5.getChannel();
        if (r6 == null) goto L26;
        d1 r7 = r6.t3();
        if (r7 == null) goto L26;
        if (r7.N() != true) goto L26;
        r1 = true;
    L26:
        if (r1 == true) goto L28;
    L33:
        EnterParam r9 = EnterParam.of(r8.a().getChannelId()).Z(45).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "3", null, 4, null)).U(e()).V();
        Message r10 = Message.obtain();
        r10.what = com.yy.appbase.a.d.f;
        r10.obj = r9;
        v.r().v(r10);
        return;
    L28:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().mode != 14) goto L33;
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().isVideoMode() == false) goto L33;
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.tips_radio_video_enter_other_channel);
        return;
    L15:
        r4 = false;
        goto L16
    }

    public final void Mf() {
        ChannelDetailInfo r0 = Ze();
        if (r0 == null) goto L7;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(r1.isFamily());
    L9:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L11;
        zf();
        return;
    L11:
        Af();
        return;
    L7:
        r2 = null;
        goto L9
    }

    public void Nf(boolean r5) {
        if (this.h != null) goto L5;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.h = new PartyPage(r1, ef(), this);
    L5:
        ChannelDetailInfo r0 = Ze();
        Boolean r2 = null;
        if (r0 == null) goto L10;
        ChannelInfo r3 = r0.baseInfo;
        if (r3 == null) goto L10;
        String r4 = r3.source;
    L11:
        boolean r6 = Intrinsics.c(r4, "hago.game");
        PartyPage r7 = this.h;
        if (r7 == null) goto L14;
        r7.X3(r5, !r6, !r6);
    L14:
        ChannelDetailInfo r8 = Ze();
        if (r8 == null) goto L20;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L20;
        r2 = Boolean.valueOf(r9.isFamily());
    L20:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L22;
        zf();
    L23:
        Ef();
        Of();
        return;
    L22:
        Af();
    L10:
        r4 = null;
        goto L11
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L11;
        LiveData<y0<ChannelPermissionData>> r2 = r1.HI(false, false, false, "");
        if (r2 == null) goto L12;
        r2.j(r4.G2(), new i(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.module.main.plugins.general.PartyPanelViewModel
    public void jf(@Nullable com.yy.framework.core.ui.l.e r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        ArrayList<WeakReference<com.yy.framework.core.ui.l.e>> r0 = this.j;
        if (r0 != null) goto L7;
        this.j = new ArrayList(2);
    L15:
        ArrayList<WeakReference<com.yy.framework.core.ui.l.e>> r1 = this.j;
        Intrinsics.e(r1);
        r1.add(new WeakReference(r3));
        return;
    L7:
        Intrinsics.e(r0);
        Iterator<WeakReference<com.yy.framework.core.ui.l.e>> r2 = r0.iterator();
    L9:
        if (r2.hasNext() == false) goto L15;
        WeakReference<com.yy.framework.core.ui.l.e> r4 = r2.next();
        if (r4 == null) goto L9;
        if (r4.get() != r3) goto L9;
    }

    @Override // com.yy.hiyo.channel.module.main.plugins.general.PartyPanelViewModel
    public boolean kf() {
        PartyPage r0 = this.h;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ArrayList<WeakReference<com.yy.framework.core.ui.l.e>> r0 = this.j;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.clear();
    L5:
        PartyPage r1 = this.h;
        if (r1 == null) goto L8;
        r1.O3(false);
    L8:
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final int rf() {
        return Ze().baseInfo.channelShowPermit;
    }

    public final void sf(long r4) {
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Bf(r4, true, OpenProfileFrom.FROM_PARTY_ONLINE);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.N4();
    }

    public final void tf() {
        v.r().d(com.yy.hiyo.channel.cbase.d.t, -1, -1, e());
    }

    public final void uf() {
        ((TopPresenter) getPresenter(TopPresenter.class)).Tf();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.O4();
    }

    public final void vf() {
        ((TopPresenter) getPresenter(TopPresenter.class)).rg();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.P4();
    }

    public final void wf() {
        ChannelDetailInfo r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().x().U5(null);
        if (r0 == null) goto L15;
        ShowInfo r1 = new ShowInfo.Builder().channel_cid(r0.baseInfo.pid).show_type(2).build();
        if (com.yy.base.g.f == true) goto L7;
    L11:
        com.yy.hiyo.channel.base.bean.create.a r2 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(com.yy.hiyo.channel.base.bean.create.a.b.c).l(true).j(r1.channel_cid).c();
        r2.g = e();
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.V;
        r3.obj = r2;
        r3.arg2 = getChannel().t3().d4();
        v.r().v(r3);
        RoomTrack.INSTANCE.reportNewRoomClick(1, String.valueOf(getChannel().t3().d4()));
        PartyPage r4 = this.h;
        if (r4 == null) goto L16;
        r4.O3(false);
        return;
    L16:
        return;
    L7:
        if (TextUtils.isEmpty(r1.channel_cid) == false) goto L11;
        throw new IllegalStateException("startRoomFromGroup room_cid is null");
    }

    public final void xf(boolean r4) {
        PartyModel.a.b(getChannel(), new b(this, r4));
    }
}
