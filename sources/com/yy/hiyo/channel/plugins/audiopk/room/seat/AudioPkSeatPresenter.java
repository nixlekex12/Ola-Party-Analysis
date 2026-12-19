package com.yy.hiyo.channel.plugins.audiopk.room.seat;

import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.t;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.SeatMenuPresenter;
import com.yy.hiyo.channel.component.secret.SecretWinPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.weight.bubble.BubbleStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class AudioPkSeatPresenter extends AbsRoomSeatPresenter<l> implements com.yy.hiyo.channel.plugins.audiopk.pk.a {

    @NotNull
    private static final a R = null;

    @NotNull
    private final kotlin.j L;

    @Nullable
    private com.yy.hiyo.channel.component.seat.holder.m M;
    private boolean N;

    @NotNull
    private final kotlin.j O;

    @NotNull
    private final kotlin.j P;

    @Nullable
    private List<com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a> Q;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements m {
        final /* synthetic */ AudioPkSeatPresenter a;

        b(AudioPkSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.m
        public void a() {
            AudioPkSeatPresenter r0 = this.a;
            r0.ch(0, r0.jh().getPkState());
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.m
        @NotNull
        public com.yy.hiyo.channel.base.service.j getChannel() {
            return this.a.getChannel();
        }
    }

    public static final class c implements com.yy.hiyo.channel.cbase.tools.f {
        final /* synthetic */ AudioPkSeatPresenter a;

        c(AudioPkSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.tools.f
        public void m(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        }

        @Override // com.yy.hiyo.channel.cbase.tools.f
        public void n() {
            AudioPkSeatPresenter.bh(this.a, true);
            ((PkContributionPresenter) this.a.getPresenter(PkContributionPresenter.class)).If();
        }

        @Override // com.yy.hiyo.channel.cbase.tools.f
        public void o() {
            AudioPkSeatPresenter.bh(this.a, false);
        }
    }

    static {
        R = new a(null);
    }

    public AudioPkSeatPresenter() {
        this.L = kotlin.k.b(new AudioPkSeatPresenter$dialogManager$2(this));
        this.O = kotlin.k.b(new AudioPkSeatPresenter$audioPkSeatService$2(this));
        this.P = kotlin.k.b(new AudioPkSeatPresenter$pendingDismissDialogTask$2(this));
    }

    public static /* synthetic */ void Tg(CompoundButton r0, boolean r1) {
        oh(r0, r1);
    }

    public static /* synthetic */ void Ug(AudioPkSeatPresenter r0, SeatItem r1, Boolean r2) {
        mh(r0, r1, r2);
    }

    public static /* synthetic */ void Vg(AudioPkSeatPresenter r0, Integer r1) {
        rh(r0, r1);
    }

    public static /* synthetic */ void Wg(AudioPkSeatPresenter r0, com.yy.hiyo.pk.base.audio.bean.k r1) {
        sh(r0, r1);
    }

    public static final /* synthetic */ FragmentActivity Xg(AudioPkSeatPresenter r0) {
        return r0.getContext();
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h Yg(AudioPkSeatPresenter r0) {
        return r0.gh();
    }

    public static final /* synthetic */ h1 Zg(AudioPkSeatPresenter r0) {
        return super.Qf();
    }

    public static final /* synthetic */ boolean ah(AudioPkSeatPresenter r0) {
        return r0.N;
    }

    public static final /* synthetic */ void bh(AudioPkSeatPresenter r0, boolean r1) {
        r0.N = r1;
    }

    private final com.yy.framework.core.ui.dialog.frame.h gh() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.L.getValue();
    }

    private final Runnable hh() {
        return (Runnable) this.P.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final AudioPkContext ih() {
        T r0 = getMvpContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext");
        return (AudioPkContext) r0;
    }

    private static final void mh(AudioPkSeatPresenter r3, SeatItem r4, Boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$item");
        Intrinsics.checkNotNullExpressionValue(r5, "hasPermission");
        View r0 = null;
        if (r5.booleanValue() == false) goto L10;
        View r6 = ((l) r3.w).y(r4.index - 1);
        if (r6 == null) goto L7;
        r0 = r6.findViewById(R.id.seat_index);
    L7:
        if (r0 == null) goto L18;
        r3.uh(r0, r4);
        SeatTrack.INSTANCE.hostBlankClick(r3.getRoomId());
        return;
    L18:
        return;
    L10:
        if (r4.isLocked() == true) goto L12;
        r3.a9(r4.index, null);
        return;
    L12:
        FragmentActivity r7 = ((com.yy.hiyo.channel.cbase.context.c) r3.getMvpContext()).getContext();
        if (r4.index != 1) goto L15;
        int r8 = R.string.tips_seat_locked_sub_group;
    L16:
        ToastUtils.l(r7, r8);
        return;
    L15:
        r8 = R.string.tips_room_bean_locked;
        goto L16
    }

    private final void nh(com.yy.hiyo.pk.base.audio.bean.k r5) {
        if (r5 != null) goto L8;
        if (gh().m() == false) goto L30;
        gh().a();
        return;
    L30:
        return;
    L8:
        if (gh().m() == false) goto L11;
        return;
    L11:
        if (com.yy.hiyo.channel.cbase.e.b.getBoolean("WARN_DIALOG_DISABLE", false) == true) goto L13;
        Map<String, String> r6 = r5.f();
        if (r6 == null) goto L32;
        String r7 = r6.get(SystemUtils.f());
        if (r7 == null) goto L33;
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.j r0 = new com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.j(11110);
        r0.m(x0.k(R.string.title_catch_up_warning));
        r0.s(r7);
        r0.u(null);
        r0.w(x0.k(R.string.btn_profile_card_send_gift));
        com.yy.hiyo.pk.base.audio.bean.m r1 = jh().getOwnTeam();
        if (r1 == null) goto L23;
        int r2 = r1.d();
    L24:
        com.yy.hiyo.pk.base.audio.bean.m r3 = jh().getOtherTeam();
        if (r3 == null) goto L27;
        int r4 = r3.d();
    L28:
        r0.l(r2, r4);
        final View r8 = View.inflate(getContext(), R.layout.audio_pk_warn_dialog_check_box, null);
        ((CheckBox) r8.findViewById(R.id.checkbox)).setOnCheckedChangeListener(new h());
        r0.r(new AudioPkSeatPresenter$handleSeatAlert$1$surrenderConfirmDialog$1$2(r8));
        r0.v(new AudioPkSeatPresenter$handleSeatAlert$1$surrenderConfirmDialog$1$3(this));
        r0.k(false);
        gh().y(r0);
        u.X(hh(), 3000);
        return;
    L27:
        r4 = TeamTheme.TEAM_THEME_FIRE.getValue();
        goto L28
    L23:
        r2 = TeamTheme.TEAM_THEME_ICE.getValue();
        goto L24
    L33:
        return;
    L32:
        return;
    L13:
        if (this.N == true) goto L31;
        ((PkContributionPresenter) getPresenter(PkContributionPresenter.class)).fg();
        return;
    }

    private static final void oh(CompoundButton r1, boolean r2) {
        com.yy.hiyo.channel.cbase.e.b.putBoolean("WARN_DIALOG_DISABLE", r2);
    }

    private static final void rh(AudioPkSeatPresenter r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.ph(r2.intValue());
    }

    private static final void sh(AudioPkSeatPresenter r1, com.yy.hiyo.pk.base.audio.bean.k r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.nh(r2);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected boolean Hg() {
        List<com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a> r0 = this.Q;
        if (r0 != null) goto L7;
        return true;
    L7:
        return Intrinsics.c(r0, eh().a());
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return dh();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    @NotNull
    protected List<SeatItem> Of() {
        ArrayList r0 = new ArrayList(Qf().E().size());
        Iterator<T> r1 = eh().a().iterator();
    L4:
        if (r1.hasNext() == false) goto L12;
        com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a r2 = (com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a) r1.next();
        SeatItem r3 = new SeatItem();
        r3.uid = r2.e().b;
        r3.statusFlag = r2.e().c;
        r3.index = r2.e().a;
        r3.ts = r2.e().d;
        r3.roleType = getChannel().t3().H1(r2.e().b);
        if (e0.f(r3.statusFlag) == true) goto L8;
    L10:
        boolean r4 = false;
    L11:
        r3.isSpeaking = r4;
        r3.userInfo = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r3.uid);
        r3.mCalculatorData.n(r2.d());
        r3.mCalculatorData.r(2);
        r3.theme = r2.g();
        r3.level = r2.b();
        r3.isEnemy = !Intrinsics.c(r2.a(), getChannel().e());
        r3.lost = r2.c();
        r3.warning = r2.h();
        r3.surrenderState = r2.f();
        r0.add(r3);
        goto L4
    L8:
        if (gg(Long.valueOf(r3.uid)) == false) goto L10;
        r4 = true;
        goto L11
    L12:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    @NotNull
    public h1 Qf() {
        return eh();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.component.seat.k.a
    public void Sc(@Nullable SeatItem r4, int r5, @Nullable View r6) {
        if (r4 == null) goto L11;
        if (r6 == null) goto L12;
        super.Sc(r4, r5, r6);
        if (r5 > 2) goto L8;
        BubbleStyle.ArrowDirection r7 = BubbleStyle.ArrowDirection.Down;
    L9:
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Mf(r6, r4.uid, r7);
        return;
    L8:
        r7 = BubbleStyle.ArrowDirection.Up;
        goto L9
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void T5(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        com.yy.hiyo.channel.plugins.audiopk.pk.a.C1545a.f(this, r2, r3, r4);
        l r5 = (l) this.w;
        if (r5 == null) goto L5;
        r5.e(r4);
    L5:
        ch(r3, r4);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.component.seat.k.a
    public void a1(@Nullable SeatItem r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (jh().getPkState() > 99) goto L7;
        return;
    L7:
        if (r3.hasUser() == false) goto L9;
        kh(r3);
        return;
    L9:
        lh(r3);
    }

    protected void ch(int r3, int r4) {
        k r1 = null;
        String r2 = null;
        r1 = null;
        if (r3 == 301) goto L29;
        if (r4 != 301) goto L29;
        if (TextUtils.isEmpty(jh().getPkResultCid()) == true) goto L20;
        l r5 = (l) this.w;
        if (r5 == null) goto L10;
        View r6 = r5.k6();
    L12:
        if ((r6 instanceof k) == false) goto L14;
        k r7 = (k) r6;
    L15:
        if (r7 == null) goto L39;
        String r8 = jh().getPkResultCid();
        com.yy.hiyo.pk.base.audio.bean.m r0 = jh().getOwnTeam();
        if (r0 == null) goto L19;
        r2 = r0.b();
    L19:
        r7.t3(Intrinsics.c(r8, r2));
        return;
    L39:
        return;
    L14:
        r7 = null;
        goto L15
    L10:
        r6 = null;
        goto L12
    L20:
        l r9 = (l) this.w;
        if (r9 == null) goto L23;
        View r10 = r9.k6();
    L25:
        if ((r10 instanceof k) == false) goto L27;
        r1 = (k) r10;
    L27:
        if (r1 == null) goto L41;
    L37:
        r1.s3();
        return;
    L41:
        return;
    L23:
        r10 = null;
    L29:
        l r11 = (l) this.w;
        if (r11 == null) goto L32;
        View r12 = r11.k6();
    L34:
        if ((r12 instanceof k) == false) goto L36;
        r1 = (k) r12;
    L36:
        if (r1 != null) goto L37;
        return;
    L32:
        r12 = null;
        goto L34
    }

    @NotNull
    protected l dh() {
        l r0 = new l(this);
        this.w = r0;
        r0.d(new b(this));
        ((l) this.w).f(this);
        ((l) this.w).e(jh().getPkState());
        T r1 = this.w;
        Intrinsics.checkNotNullExpressionValue(r1, "mSeatViewWrapper");
        return (l) r1;
    }

    @NotNull
    protected j eh() {
        return (j) this.O.getValue();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        qh();
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).H0(new c(this));
    }

    @NotNull
    protected final com.yy.hiyo.pk.base.audio.a jh() {
        return ih().n();
    }

    protected void kh(@NotNull SeatItem r11) {
        Intrinsics.checkNotNullParameter(r11, "item");
        com.yy.base.logger.m.l("FTAPkAudioPkSeatPresenter", "onAvatarClick: " + r11, new Object[0]);
        Long r1 = null;
        if (r11.isEnemy == false) goto L8;
        com.yy.hiyo.pk.base.audio.bean.m r0 = jh().getOtherTeam();
        if (r0 == null) goto L7;
        String r2 = r0.b();
    L9:
        String r8 = r2;
    L11:
        if (r11.isEnemy == false) goto L20;
        com.yy.hiyo.pk.base.audio.bean.m r3 = jh().getOtherTeam();
        if (r3 == null) goto L17;
        UserInfo r4 = r3.c();
        if (r4 == null) goto L17;
        r1 = r4.uid;
    L17:
        if (r1 == null) goto L20;
        long r5 = r1.longValue();
    L21:
        ProfileCardPresenter r6 = (ProfileCardPresenter) getPresenter(ProfileCardPresenter.class);
        long r7 = r11.uid;
        boolean r12 = r11.isEnemy;
        r6.Cf(r7, !r12, OpenProfileFrom.FROM_SEAT, Boolean.valueOf(!r12), r8, Long.valueOf(r5));
        return;
    L20:
        r5 = getChannel().getOwnerUid();
        goto L21
    L7:
        r8 = null;
        goto L11
    L8:
        r2 = e();
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        com.yy.hiyo.channel.component.seat.holder.m r2 = this.M;
        if (r2 == null) goto L5;
        r2.destroy();
    L5:
        this.M = null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.yy.hiyo.mvp.base.callback.a, com.yy.hiyo.mvp.base.h] */
    protected void lh(@NotNull final SeatItem r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        if (r3.isEnemy == false) goto L5;
        return;
    L5:
        Gf(com.yy.hiyo.mvp.base.callback.c.d(getMvpContext(), new g(this, r3)));
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public void ng(@Nullable SeatItem r5) {
        com.yy.base.logger.m.l("FTAPkAudioPkSeatPresenter", "onLockClick %s", new Object[]{r5});
        h1 r1 = Qf();
        Intrinsics.e(r5);
        r1.F2(true, r5.index, null);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkEnd(@NotNull String r1) {
        com.yy.hiyo.channel.plugins.audiopk.pk.a.C1545a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkPunish(@NotNull String r1) {
        com.yy.hiyo.channel.plugins.audiopk.pk.a.C1545a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkShowResult(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        getChannel().T2().g6();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkStart(@NotNull String r1) {
        com.yy.hiyo.channel.plugins.audiopk.pk.a.C1545a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPking(@NotNull String r1) {
        com.yy.hiyo.channel.plugins.audiopk.pk.a.C1545a.e(this, r1);
    }

    protected void ph(int r11) {
        com.yy.hiyo.pk.base.audio.a r12 = jh();
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        com.yy.hiyo.channel.plugins.audiopk.pk.data.b r13 = (com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r12;
        if (r13.getOwnTeam() != null) goto L5;
        return;
    L5:
        if (r13.getOtherTeam() == null) goto L16;
        j r0 = eh();
        com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a.C1550a r8 = com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a.i;
        List<com.yy.hiyo.pk.base.audio.bean.j> r2 = r13.n();
        com.yy.hiyo.pk.base.audio.bean.m r3 = r13.getOwnTeam();
        Intrinsics.e(r3);
        List<com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a> r9 = com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a.C1550a.c(r8, r2, r3, false, false, 8, null);
        List<com.yy.hiyo.pk.base.audio.bean.j> r4 = r13.m();
        com.yy.hiyo.pk.base.audio.bean.m r5 = r13.getOtherTeam();
        Intrinsics.e(r5);
        r0.d(r9, com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a.C1550a.c(r8, r4, r5, true, false, 8, null));
        this.Q = eh().a();
        ArrayList r1 = new ArrayList();
        com.yy.hiyo.pk.base.audio.bean.m r14 = r13.getOtherTeam();
        if (r14 == null) goto L13;
        UserInfo r15 = r14.c();
        if (r15 == null) goto L13;
        Long r16 = r15.uid;
        if (r16 == null) goto L13;
        r1.add(Long.valueOf(r16.longValue()));
    L13:
        ((SecretWinPresenter) getPresenter(SecretWinPresenter.class)).rf(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public void qg(@Nullable SeatItem r5) {
        com.yy.base.logger.m.l("FTAPkAudioPkSeatPresenter", "onUnLockClick %s", new Object[]{r5});
        h1 r0 = Qf();
        Intrinsics.e(r5);
        r0.F2(false, r5.index, null);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    protected void qh() {
        com.yy.hiyo.pk.base.audio.a r0 = jh();
        com.yy.hiyo.pk.base.audio.b r2 = null;
        if ((r0 instanceof com.yy.hiyo.pk.base.audio.b) == false) goto L5;
        com.yy.hiyo.pk.base.audio.b r1 = (com.yy.hiyo.pk.base.audio.b) r0;
    L6:
        if (r1 == null) goto L10;
        t<Integer> r3 = r1.a();
        if (r3 == null) goto L10;
        r3.j(getMvpContext(), new e(this));
    L10:
        com.yy.hiyo.pk.base.audio.a r4 = jh();
        if ((r4 instanceof com.yy.hiyo.pk.base.audio.b) == false) goto L13;
        r2 = (com.yy.hiyo.pk.base.audio.b) r4;
    L13:
        if (r2 == null) goto L18;
        t<com.yy.hiyo.pk.base.audio.bean.k> r5 = r2.c();
        if (r5 == null) goto L19;
        r5.j(getMvpContext(), new f(this));
        return;
    L19:
        return;
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void th(@Nullable List<com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a> r1) {
        this.Q = r1;
    }

    protected final void uh(@NotNull View r4, @NotNull SeatItem r5) {
        Intrinsics.checkNotNullParameter(r4, "anchorView");
        Intrinsics.checkNotNullParameter(r5, "seatItem");
        SeatMenuPresenter r0 = (SeatMenuPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(SeatMenuPresenter.class);
        com.yy.hiyo.channel.component.seat.holder.m r1 = new com.yy.hiyo.channel.component.seat.holder.m(r4.getContext());
        r1.xc(r4, r0);
        r0.nf(r5);
        this.M = r1;
    }
}
