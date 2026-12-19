package com.yy.hiyo.plugintools.bomb;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.topact.PlayToolsTopPresenter;
import com.yy.hiyo.plugintools.AbsPlayToolsPresenter;
import com.yy.hiyo.plugintools.PlayToolsManager;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.base.bomb.STATUS;
import com.yy.hiyo.plugintools.bomb.ui.BombRuleDialog;
import com.yy.hiyo.plugintools.bomb.ui.BombSeatTagView;
import com.yy.hiyo.plugintools.budredhead.ui.CountDownAnimView;
import com.yy.hiyo.plugintools.budredhead.ui.PunishmentTagView;
import com.yy.hiyo.plugintools.budredhead.ui.u;
import com.yy.hiyo.plugintools.common.data.SeatIndexHolderData;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.hitbymouth.CloseGameRes;
import net.ihago.money.api.hitbymouth.EGameNotifyURI;
import net.ihago.money.api.hitbymouth.GameNotifyInfo;
import net.ihago.money.api.hitbymouth.PlayType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BombPresenter extends AbsPlayToolsPresenter implements View.OnClickListener, com.yy.hiyo.plugintools.common.callback.b, com.yy.appbase.push.pushhiido.a<GameNotifyInfo> {

    @NotNull
    private static final a q = null;

    @NotNull
    private final j h;

    @NotNull
    private final j i;
    private boolean j;
    private boolean k;

    @NotNull
    private final j l;
    private int m;

    @NotNull
    private final Map<Integer, u> n;

    @NotNull
    private final j o;

    @NotNull
    private final j p;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.push.pushhiido.a<CloseGameRes> {
        final /* synthetic */ com.yy.appbase.callback.b<String> a;

        b(com.yy.appbase.callback.b<String> r1) {
            this.a = r1;
        }

        public void a(@Nullable CloseGameRes r3) {
            com.yy.appbase.callback.b<String> r4 = this.a;
            if (r4 == null) goto L6;
            r4.O1("", new Object[0]);
            return;
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(CloseGameRes r1) {
            a(r1);
        }
    }

    static {
        q = new a(null);
    }

    public BombPresenter() {
        this.h = k.b(new BombPresenter$binder$2(this));
        this.i = k.b(new BombPresenter$progressView$2(this));
        this.l = k.b(new BombPresenter$countDownAnimView$2(this));
        this.m = -1;
        this.n = new LinkedHashMap();
        this.o = k.b(new BombPresenter$service$2(this));
        this.p = k.b(new BombPresenter$dialogManager$2(this));
    }

    private final int Af() {
        long r0 = Bf().Zh().getFirstSeatUid();
        if (r0 > 0) goto L5;
        m.l("BombPresenter", "startSeatAnim error return punishmentUid: " + r0, new Object[0]);
        return -1;
    L5:
        int r1 = getChannel().T2().Eb(r0);
        if (Bf().Zh().getSeatData().getSelectSeatList().contains(Integer.valueOf(r1)) == true) goto L8;
        return -1;
    L8:
        return r1;
    }

    private final d Bf() {
        return (d) this.o.getValue();
    }

    private final boolean Cf() {
        ABConfig<i> r0 = com.yy.appbase.abtest.newab.d.s0;
        if (r0.matchB() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.matchC() == true) goto L8;
        return false;
    }

    private final void Ef(View r6) {
        Bf().Zh().getType();
        PlayType.PT_WORD.getValue();
        String r0 = x0.k(R.string.tips_bomb_bubble_guide);
        Intrinsics.checkNotNullExpressionValue(r0, "text");
        Pair<View, BubbleTextView> r1 = uf(r0);
        com.yy.weight.bubble.k r2 = new com.yy.weight.bubble.k(r1.getFirst(), r1.getSecond());
        r2.setCancelOnTouchOutside(true);
        r2.setCancelOnLater(5000);
        RelativeLayout r3 = ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r3, "window.extLayer");
        r2.Bc(r6, r3, BubbleStyle.ArrowDirection.Down, 0);
        com.yy.appbase.account.a.a().putBoolean("key_bomb_tro" + Bf().Zh().getType(), true);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.l();
    }

    private final void Ff() {
        if (hf() == true) goto L6;
        m.l("BombPresenter", "showRuleDialog return, isViewAttached false", new Object[0]);
        return;
    L6:
        yf().x(new BombRuleDialog(Bf().Zh(), new com.yy.hiyo.plugintools.bomb.a(this)));
        if (Bf().Zh().isManager() == false) goto L9;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.s(Bf().Zh().getType());
    L10:
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.plugintools.bomb.b(this), 3000);
        return;
    L9:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.r(Bf().Zh().getType());
        goto L10
    }

    private static final void Gf(BombPresenter r9, DialogInterface r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        m.l("BombPresenter", "current status = " + r9.Bf().Zh().getStatus(), new Object[0]);
        if (r.p(new Integer[]{Integer.valueOf(STATUS.END.getValue()), Integer.valueOf(STATUS.RESULT.getValue())}).contains(Integer.valueOf(r9.Bf().Zh().getStatus())) == true) goto L6;
        m.l("BombPresenter", "game in end or result, do not show count down anim and change status", new Object[0]);
        CountDownAnimView r3 = r9.xf();
        String r4 = x0.k(R.string.tip_bomb_start);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tip_bomb_start)");
        RelativeLayout r6 = r9.ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r6, "window.extLayer");
        r3.w3(r4, R.drawable.icon_bomb_tag, r6, 5);
        r9.Bf().Zh().setStatus(STATUS.PLAYING.getValue());
        return;
    }

    private static final void Hf(BombPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.yf().a();
    }

    private final void If() {
        this.m = -1;
        int r0 = Af();
        Iterator<Integer> r1 = Bf().Zh().getSeatData().getSelectSeatList().iterator();
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L10;
        Integer r4 = r1.next();
        Intrinsics.checkNotNullExpressionValue(r4, "seatIndex");
        int r5 = r4.intValue();
        int r6 = r3 * 300;
        if (r0 == r4.intValue()) goto L8;
        boolean r7 = true;
    L9:
        Jf(r5, r6, r7);
        r3 = r3 + 1;
        goto L4
    L8:
        r7 = false;
        goto L9
    }

    private final void Jf(int r9, int r10, boolean r11) {
        YYPlaceHolderView r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).Jf(r9 - 1);
        if (r0 == null) goto L6;
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        u r7 = new u(r2, r9, r10, this, r11);
        r7.setTagBackgroundResource(R.drawable.icon_bomb_tag);
        r0.c(r7);
        this.n.put(Integer.valueOf(r9), r7);
        r7.s3();
        return;
    }

    private final void Kf() {
        boolean r3 = true;
        boolean r4 = false;
        if ((zf().getParent() instanceof View) == true) goto L5;
    L12:
        boolean r1 = false;
    L13:
        int r5 = Bf().Zh().getStatus();
        if (r5 != STATUS.START.getValue()) goto L17;
    L15:
        boolean r6 = true;
    L20:
        if (r6 == false) goto L23;
    L21:
        boolean r7 = true;
    L26:
        if (r7 == false) goto L32;
        if (zf().getParent() != null) goto L30;
        ((PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class)).jf(zf());
    L30:
        com.yy.hiyo.plugintools.budredhead.callback.d r0 = zf();
        String r8 = x0.k(R.string.tips_paying);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.tips_paying)");
        r0.setData(r8);
    L46:
        if ((zf().getParent() instanceof View) == true) goto L48;
    L57:
        if (r4 == false) goto L61;
        if (r1 == true) goto L62;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.n(Bf().Zh().getType());
        return;
    L62:
        return;
    L61:
        return;
    L48:
        if (zf().getVisibility() != 0) goto L50;
        boolean r2 = true;
    L51:
        if (r2 == false) goto L57;
        Object r9 = zf().getParent();
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.View");
        if (((View) r9).getVisibility() == 0) goto L56;
        r3 = false;
    L56:
        r4 = r3;
        goto L57
    L50:
        r2 = false;
        goto L51
    L32:
        if (r5 != STATUS.RESULT.getValue()) goto L42;
        if (zf().getParent() != null) goto L37;
        ((PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class)).jf(zf());
    L37:
        if (Bf().Zh().isManager() == false) goto L39;
        int r10 = R.string.tips_play_again;
    L40:
        com.yy.hiyo.plugintools.budredhead.callback.d r11 = zf();
        String r12 = x0.k(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(string)");
        r11.setData(r12);
    L44:
        vf();
        goto L46
    L39:
        r10 = R.string.tips_look;
        goto L40
    L42:
        if (r5 != STATUS.END.getValue()) goto L46;
        yf().a();
        ((PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class)).lf(zf());
        goto L44
    L23:
        if (r5 == STATUS.FIRST_SEAT.getValue()) goto L21;
        r7 = false;
        goto L26
    L17:
        if (r5 == STATUS.PLAYING.getValue()) goto L15;
        r6 = false;
        goto L20
    L5:
        if (zf().getVisibility() != 0) goto L7;
        boolean r13 = true;
    L8:
        if (r13 == false) goto L12;
        Object r14 = zf().getParent();
        Intrinsics.f(r14, "null cannot be cast to non-null type android.view.View");
        if (((View) r14).getVisibility() != 0) goto L12;
        r1 = true;
        goto L13
    L7:
        r13 = false;
        goto L8
    }

    private final void Lf() {
        if (Bf().Zh().getStatus() != STATUS.FIRST_SEAT.getValue()) goto L15;
        Iterator<com.yy.hiyo.channel.cbase.plugintools.a> r0 = ((PlayToolsManager) getPresenter(PlayToolsManager.class)).sf().getList().iterator();
    L6:
        if (r0.hasNext() == false) goto L21;
        com.yy.hiyo.channel.cbase.plugintools.a r1 = r0.next();
        YYPlaceHolderView r2 = r1.X();
        if (r2 == null) goto L10;
        View r3 = r2.getContentView();
    L12:
        if ((r3 instanceof PunishmentTagView) == true) goto L6;
        FragmentActivity r4 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext.context");
        BombSeatTagView r5 = new BombSeatTagView(r4);
        r5.setPunishmentData(Bf().Zh());
        r1.b0(r5);
        goto L6
    L10:
        r3 = null;
        goto L12
    L21:
        return;
    }

    public static /* synthetic */ void mf(BombPresenter r0) {
        Hf(r0);
    }

    public static /* synthetic */ void nf(BombPresenter r0, DialogInterface r1) {
        Gf(r0, r1);
    }

    public static final /* synthetic */ boolean pf(BombPresenter r0) {
        return r0.Cf();
    }

    public static final /* synthetic */ void qf(BombPresenter r0) {
        r0.If();
    }

    public static final /* synthetic */ void rf(BombPresenter r0) {
        r0.Lf();
    }

    private final void sf() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (this.n.isEmpty() == true) goto L8;
        return;
    L8:
        if (Bf().Zh().getStatus() != STATUS.PLAYING.getValue()) goto L10;
    L11:
        Bf().Zh().setStatus(STATUS.FIRST_SEAT.getValue());
        return;
    L10:
        if (Bf().Zh().getStatus() == STATUS.START.getValue()) goto L11;
    }

    private final void tf(View r8) {
        if (Bf().Zh().isManager() == true) goto L6;
        m.l("BombPresenter", "checkShowIntroBubble return not manager", new Object[0]);
        return;
    L6:
        int r0 = Bf().Zh().getType();
        PlayType r3 = PlayType.PT_WORD;
        if (r0 != r3.getValue()) goto L17;
        if (this.k == false) goto L11;
    L14:
        m.l("BombPresenter", "checkShowIntroBubble isShowWordIntro return", new Object[0]);
        this.k = true;
        return;
    L11:
        if (com.yy.appbase.account.a.a().getBoolean("key_bomb_tro" + r3.getValue(), false) == true) goto L14;
        this.k = true;
    L22:
        Ef(r8);
        return;
    L17:
        if (this.j == false) goto L19;
    L24:
        m.l("BombPresenter", "checkShowIntroBubble isShowNumIntro return", new Object[0]);
        this.j = true;
        return;
    L19:
        if (com.yy.appbase.account.a.a().getBoolean("key_bomb_tro" + PlayType.PT_NUMBER.getValue(), false) == true) goto L24;
        this.j = true;
        goto L22
    }

    private final Pair<View, BubbleTextView> uf(String r4) {
        View r0 = View.inflate(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.layout.layout_throw_thunder_intro_bubble, null);
        r0.setBackgroundColor(x0.b(R.color.color_cc000000));
        BubbleTextView r2 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r2.setText(r4);
        r2.setFillColor(x0.b(R.color.color_cc000000));
        r2.setTextColor(x0.b(R.color.white));
        r2.setCornerRadius(w0.d(5.0f));
        return new Pair(r0, r2);
    }

    private final void vf() {
        Iterator<Map.Entry<Integer, u>> r0 = this.n.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L16;
        u r1 = r0.next().getValue();
        if (r1.getParent() == null) goto L4;
        if ((r1.getParent() instanceof ViewGroup) == false) goto L4;
        ViewParent r2 = r1.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r2).removeView(r1);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L4;
        throw e;
    }

    private final com.yy.base.event.kvo.helper.a wf() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final CountDownAnimView xf() {
        return (CountDownAnimView) this.l.getValue();
    }

    private final h yf() {
        return (h) this.p.getValue();
    }

    private final com.yy.hiyo.plugintools.budredhead.callback.d zf() {
        return (com.yy.hiyo.plugintools.budredhead.callback.d) this.i.getValue();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.b
    public void Ca(int r1, boolean r2) {
        if (r2 == false) goto L4;
        this.n.remove(Integer.valueOf(r1));
    L6:
        if (this.n.size() != 1) goto L12;
        int r3 = this.m;
        if (r3 < 0) goto L12;
        u r4 = this.n.get(Integer.valueOf(r3));
        if (r4 == null) goto L12;
        r4.t3();
        tf(r4);
    L12:
        sf();
        return;
    L4:
        this.m = r1;
        goto L6
    }

    public void Df(@Nullable GameNotifyInfo r3) {
        if (r3 == null) goto L10;
        Integer r4 = r3.uri;
        int r1 = EGameNotifyURI.URI_GAME_RESULT.getValue();
        if (r4 == null) goto L10;
        if (r4.intValue() != r1) goto L10;
        boolean r5 = true;
    L11:
        if (r5 == true) goto L13;
        return;
    L13:
        if (isDestroyed() == false) goto L15;
        return;
    L15:
        if (hf() == true) goto L18;
        m.l("BombPresenter", "showDialog return, isViewAttached false", new Object[0]);
        return;
    L18:
        ((BombOperatePresenter) getPresenter(BombOperatePresenter.class)).pf();
        return;
    L10:
        r5 = false;
        goto L11
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        Bf().Nh(this);
        wf().a();
        wf().d(((PlayToolsManager) getPresenter(PlayToolsManager.class)).sf());
        wf().d(Bf().Zh());
        return;
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void jf(@Nullable com.yy.appbase.callback.b<String> r3) {
        Bf().Th(new b(r3));
        ((BombSettingPresenter) getPresenter(BombSettingPresenter.class)).j();
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void lf(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        ((BombSettingPresenter) getPresenter(BombSettingPresenter.class)).qf();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.b
    public void n2(int r2) {
        this.n.remove(Integer.valueOf(r2));
        sf();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r2) {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.m(Bf().Zh().getType());
        if (Bf().Zh().getStatus() != STATUS.RESULT.getValue()) goto L6;
        ((BombOperatePresenter) getPresenter(BombOperatePresenter.class)).qf();
        return;
    L6:
        if (Bf().Zh().getStatus() != STATUS.PLAYING.getValue()) goto L8;
    L9:
        ((BombPlayingPresenter) getPresenter(BombPlayingPresenter.class)).rf();
        return;
    L8:
        if (Bf().Zh().getStatus() == STATUS.FIRST_SEAT.getValue()) goto L9;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Bf().ki(this);
        xf().y3();
        wf().a();
    }

    @KvoMethodAnnotation(name = "key_play_tools_list", sourceClass = SeatIndexHolderData.class)
    public final void onSeatIndexChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.weight.extensions.k.w(this, new AnonymousClass1(this));
    }

    @KvoMethodAnnotation(name = "key_bomb_status", sourceClass = BombModuleData.class)
    public final void onStatusChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        Integer r4 = (Integer) r3.o();
        if (r4 == null) goto L21;
        int r0 = STATUS.START.getValue();
        if (r4.intValue() != r0) goto L7;
        Ff();
    L19:
        Lf();
        Kf();
        return;
    L7:
        int r1 = STATUS.PLAYING.getValue();
        if (r4.intValue() == r1) goto L10;
        int r2 = STATUS.END.getValue();
        if (r4.intValue() != r2) goto L16;
        xf().t3();
        goto L19
    L16:
        int r5 = STATUS.RESULT.getValue();
        if (r4.intValue() != r5) goto L19;
        xf().v3();
        goto L19
    L10:
        if (xf().u3() == false) goto L12;
        xf().s3(new BombPresenter$onStatusChange$1$1(this));
        goto L19
    L12:
        If();
        goto L19
    }

    @Override // com.yy.appbase.push.pushhiido.a
    public /* bridge */ /* synthetic */ void onSuccess(GameNotifyInfo r1) {
        Df(r1);
    }
}
