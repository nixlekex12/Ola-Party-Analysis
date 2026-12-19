package com.yy.hiyo.channel.plugins.voiceroom.base.bottombar;

import android.view.View;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.module.chat.IChatThemeRoomPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.bigface.FacePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.chatpanel.ChatPanelEntrancePresenter;
import com.yy.hiyo.channel.component.bottombar.d;
import com.yy.hiyo.channel.component.bottombar.f;
import com.yy.hiyo.channel.component.bottombar.quickanswer.QuickAnswerManager;
import com.yy.hiyo.channel.component.bottombar.v2.BottomViewV2;
import com.yy.hiyo.channel.component.channelactivity.entrance.RoomActivityEntrancePresenter;
import com.yy.hiyo.channel.component.extbiz.GuestLimitPresenter;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.channel.component.play.activity.RoomActivityListPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.service.themeroom.e;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.bigemoji.ETabType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class VoiceRoomBottomPresenter extends BottomPresenter {
    private int K;
    private boolean L;

    @Nullable
    private d M;
    private int N;

    public static final class a implements l.e {
        final /* synthetic */ VoiceRoomBottomPresenter a;

        a(VoiceRoomBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r1, @Nullable String r2, @Nullable Exception r3) {
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r2) {
            if (r2 == null) goto L5;
            VoiceRoomBottomPresenter.Zi(this.a, r2.maxRoomInput);
            return;
        }
    }

    public VoiceRoomBottomPresenter() {
        this.N = 120;
    }

    public static final /* synthetic */ boolean Vi(VoiceRoomBottomPresenter r0) {
        return r0.cj();
    }

    public static final /* synthetic */ f Wi(VoiceRoomBottomPresenter r0) {
        return r0.xg();
    }

    public static final /* synthetic */ boolean Xi(VoiceRoomBottomPresenter r0, MyChannelControlConfig r1) {
        return r0.gj(r1);
    }

    public static final /* synthetic */ void Yi(VoiceRoomBottomPresenter r0) {
        r0.jj();
    }

    public static final /* synthetic */ void Zi(VoiceRoomBottomPresenter r0, int r1) {
        r0.N = r1;
    }

    public static final /* synthetic */ void aj(VoiceRoomBottomPresenter r0) {
        r0.lj();
    }

    public static final /* synthetic */ void bj(VoiceRoomBottomPresenter r0) {
        r0.mj();
    }

    private final boolean cj() {
        if (getChannel().t().baseInfo.mBgmMode != 2) goto L5;
    L7:
        return false;
    L5:
        if (ij() == false) goto L7;
        return true;
    }

    private final boolean gj(MyChannelControlConfig r1) {
        if (r1.enableDiyPush == true) goto L5;
    L7:
        return false;
    L5:
        if (fj() == false) goto L7;
        return true;
    }

    private final boolean ij() {
        d1 r0 = getChannel().t3();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L50;
        d1 r2 = getChannel().t3();
        if (r2 != null) goto L12;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == true) goto L50;
        long r4 = com.yy.appbase.account.b.n();
        int r5 = getChannel().t3().H1(r4);
        if (getChannel().R2().yf().mode != 14) goto L31;
        if (getChannel().T2().Fa(r4) == true) goto L51;
        if (r5 == 15) goto L52;
        d1 r6 = getChannel().t3();
        if (r6 != null) goto L25;
    L27:
        boolean r7 = false;
    L28:
        if (r7 == true) goto L56;
    L48:
        return false;
    L56:
        return true;
    L25:
        if (r6.N() != true) goto L27;
        r7 = true;
        goto L28
    L52:
        return true;
    L51:
        return true;
    L31:
        if (getChannel().R2().yf().mode != 1) goto L36;
        if (r5 == 15) goto L53;
        if (r5 != 10) goto L48;
        return true;
    L53:
        return true;
    L36:
        if (getChannel().T2().Fa(r4) == false) goto L48;
        if (getChannel().t3().J() == true) goto L54;
        if (r5 == 10) goto L55;
        d1 r8 = getChannel().t3();
        if (r8 != null) goto L43;
    L45:
        boolean r9 = false;
    L46:
        if (r9 == false) goto L48;
        return true;
    L43:
        if (r8.N() != true) goto L45;
        r9 = true;
        goto L46
    L55:
        return true;
    L54:
        return true;
    L12:
        if (r2.d4() != (-1)) goto L14;
        r3 = true;
    L50:
        return false;
    L5:
        if (r0.d4() != 1) goto L7;
        r1 = true;
        goto L8
    }

    private final void jj() {
        f r0 = xg();
        if (r0 == null) goto L6;
        r0.setAddView(1);
        return;
    }

    private final void lj() {
        f r0 = xg();
        if (r0 == null) goto L5;
        r0.setAddView(2);
    L5:
        com.yy.hiyo.cactivity.base.report.a.f(com.yy.hiyo.cactivity.base.report.a.a, "entrance_show", e(), null, 4, null);
    }

    private final void mj() {
        f r0 = xg();
        if (r0 == null) goto L5;
        r0.setAddView(3);
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.h2(uh(), eg(), "1");
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    @Nullable
    protected LiveData<List<String>> Ag() {
        return QuickAnswerManager.INSTANCE.getQuickAnswer(getContext(), getChannel().R2().yf().getPluginId());
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Dh() {
        super.Dh();
        d r0 = this.M;
        if (r0 == null) goto L6;
        r0.ed();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Ei() {
        if (hh() == false) goto L5;
    L16:
        getChannel().Q().wl(true);
        jj();
        return;
    L5:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L16;
        if (getChannel().t3().N() == true) goto L16;
        if (getChannel().t3().J() == true) goto L16;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L18;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L19;
        r1.SJ(new VoiceRoomBottomPresenter$updateAddView$1(this));
        return;
    L19:
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean I6() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Kh(@Nullable FaceDbBean r4) {
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L5;
        ((FacePresenter) getPresenter(FacePresenter.class)).If(r4);
    L6:
        d r0 = this.M;
        if (r0 == null) goto L9;
        r0.ed();
    L9:
        if (r4 != null) goto L11;
        return;
    L11:
        if (r4.getTabType() == ETabType.ETabTheme.getValue()) goto L13;
        return;
    L13:
        if (r4.getThemeId() != ((e) getChannel().c3(e.class)).fi()) goto L18;
        ((IChatThemeRoomPresenter) getPresenter(IChatThemeRoomPresenter.class)).jf();
        return;
    L18:
        return;
    L5:
        super.Kh(r4);
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public int La() {
        return 2;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean Na() {
        return true;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean Oa() {
        if (getChannel().x().Nd() == false) goto L7;
        if (getChannel().T2().W8() == true) goto L7;
    L10:
        return false;
    L7:
        if (((GuestLimitPresenter) getPresenter(GuestLimitPresenter.class)).pf() == false) goto L12;
        if (getChannel().T2().W8() == false) goto L10;
    L12:
        if (getChannel().R2().yf().isVideoMode() == true) goto L14;
    L23:
        return true;
    L14:
        if (C8() == true) goto L23;
        d1 r0 = getChannel().t3();
        if (r0 != null) goto L18;
    L20:
        boolean r1 = false;
    L21:
        if (r1 == false) goto L23;
        return false;
    L18:
        if (r0.N() == true) goto L20;
        r1 = true;
        goto L21
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Pi() {
        if (e0() == false) goto L5;
    L10:
        f r0 = xg();
        if (r0 == null) goto L16;
        r0.setPluginView(1);
        return;
    L16:
        return;
    L5:
        if (getChannel().t3().N() == true) goto L10;
        boolean r1 = ((RoomActivityListPresenter) getPresenter(RoomActivityListPresenter.class)).Jf();
        f r2 = xg();
        if (r2 == null) goto L14;
        r2.setPluginView(r1 ? 1 : 0);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean Sd() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Uh(int r1) {
        this.K = r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean ac() {
        return false;
    }

    public boolean dj() {
        return false;
    }

    public final int ej() {
        return this.K;
    }

    protected boolean fj() {
        return false;
    }

    public final void hj(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.M = r2;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void initView() {
        super.initView();
        f r0 = xg();
        if (r0 == null) goto L5;
        r0.setViewType(2);
    L5:
        ((BottomMorePresenter) getPresenter(BottomMorePresenter.class)).lf();
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L10;
        l r2 = (l) r1.U(l.class);
        if (r2 == null) goto L10;
        r2.SJ(new a(this));
    L10:
        ChannelJoinGuidePresenter r3 = (ChannelJoinGuidePresenter) getPresenter(ChannelJoinGuidePresenter.class);
        f r4 = xg();
        View r5 = null;
        if ((r4 instanceof BottomViewV2) == false) goto L13;
        BottomViewV2 r6 = (BottomViewV2) r4;
    L14:
        if (r6 == null) goto L16;
        r5 = r6.getAddView();
    L16:
        r3.pf(r5);
        View r7 = bf().m(R.id.roomActHolder);
        if (r7 == null) goto L19;
        ((RoomActivityEntrancePresenter) getPresenter(RoomActivityEntrancePresenter.class)).ta(r7);
    L19:
        getPresenter(ChatPanelEntrancePresenter.class);
        return;
    L13:
        r6 = null;
        goto L14
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void j0() {
        if (this.K <= 0) goto L5;
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(1);
        r0.setGiftCarouselAnim(sh());
        r0.setPropId(this.K);
        r0.setSelectPropPacketTab(this.L);
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).zf(r0);
        this.K = 0;
        this.L = false;
        return;
    L5:
        super.j0();
    }

    public final void kj(int r1) {
        this.K = r1;
    }

    public final void nj(boolean r1) {
        this.L = r1;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public void oe(@Nullable String r1, boolean r2, @Nullable String r3, long r4, @Nullable BaseImMsg r6) {
        super.oe(r1, r2, r3, r4, r6);
        d r5 = this.M;
        if (r5 == null) goto L6;
        r5.ed();
        return;
    }

    public final void oj() {
        this.M = null;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean qd() {
        return true;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public int re() {
        return this.N;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void xi(boolean r7) {
        int r1 = getChannel().R2().yf().getMode();
        boolean r2 = true;
        if (r1 != 14) goto L5;
        boolean r4 = true;
    L7:
        if (r1 != 18) goto L9;
        boolean r3 = true;
    L11:
        if (e0() == false) goto L13;
    L14:
        if (r4 == true) goto L31;
        if (r7 == true) goto L25;
        f r8 = xg();
        if (r8 != null) goto L19;
    L21:
        r2 = false;
    L22:
        if (r2 == true) goto L25;
        int r9 = -1;
    L26:
        if (r3 == true) goto L28;
    L30:
        ((RoomGameAndActivityListPresenter) getPresenter(RoomGameAndActivityListPresenter.class)).Mf(r9);
    L32:
        f r10 = xg();
        if (r10 == null) goto L36;
        r10.L9(false);
        return;
    L36:
        return;
    L28:
        if (getChannel().t3().S1() == true) goto L30;
    L19:
        if (r8.D2() != true) goto L21;
    L25:
        r9 = 3;
    L31:
        ((RoomGameAndActivityListPresenter) getPresenter(RoomGameAndActivityListPresenter.class)).Jf();
        goto L32
    L13:
        if (getChannel().t3().N() == false) goto L31;
    L9:
        r3 = false;
        goto L11
    L5:
        r4 = false;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void zh(boolean r2) {
        super.zh(r2);
        d r0 = this.M;
        if (r0 == null) goto L6;
        r0.s7(r2);
        return;
    }
}
