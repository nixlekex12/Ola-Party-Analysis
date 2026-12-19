package com.yy.hiyo.channel.plugins.general.playpannel;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.BaseRoomGameContext;
import com.yy.hiyo.channel.base.bean.GroupPlayData;
import com.yy.hiyo.channel.base.bean.g2;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.o0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.general.seat.voiceseat.ChannelGroupVoiceSeatPresenter;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GroupPlayMiniWaitPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a v = null;
    private boolean h;

    @Nullable
    private com.yy.hiyo.channel.plugins.general.playpannel.c i;

    @NotNull
    private final kotlin.j j;
    private int k;
    private int l;
    private int m;
    private int n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;

    @SuppressLint({"ClickableViewAccessibility"})
    @NotNull
    private final View.OnTouchListener r;

    @NotNull
    private final u<List<SeatItem>> s;

    @Nullable
    private Object t;

    @NotNull
    private final Object u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ RoundImageView a;
        final /* synthetic */ YYTextView b;

        b(RoundImageView r1, YYTextView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("GroupPlayMiniWaitPresenter", "onError " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r6) {
            Intrinsics.checkNotNullParameter(r6, "userInfo");
            com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "onUISuccess", new Object[0]);
            RoundImageView r1 = this.a;
            YYTextView r2 = this.b;
            com.yy.base.imageloader.g.Q(r1, r6.get(0).avatar + x1.s(75));
            if (r2 == null) goto L7;
            r2.setText(r6.get(0).nick);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements t {
        final /* synthetic */ GroupPlayMiniWaitPresenter a;
        final /* synthetic */ Object b;

        c(GroupPlayMiniWaitPresenter r1, Object r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void c(GroupPlayMiniWaitPresenter r0, List r1) {
            d(r0, r1);
        }

        private static final void d(GroupPlayMiniWaitPresenter r2, List r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$avatarUrl");
            if (com.yy.appbase.util.u.j(GroupPlayMiniWaitPresenter.nf(r2)) == false) goto L14;
            return;
        L14:
            com.yy.hiyo.channel.plugins.general.playpannel.c r4 = GroupPlayMiniWaitPresenter.nf(r2);     // Catch: IllegalStateException -> L11
            if (r4 == null) goto L16;
            ImageListView r5 = r4.getWaitSeatListView();     // Catch: IllegalStateException -> L11
            if (r5 == null) goto L17;
            r5.h(r3, null, 1);     // Catch: IllegalStateException -> L11
            return;
        L17:
            return;
        L16:
            return;
        L11:
            e = move-exception;
            e.printStackTrace();
            com.yy.base.logger.m.d("GroupPlayMiniWaitPresenter", "setWaitSeatAvatar IllegalStateException", new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("GroupPlayMiniWaitPresenter", "onError " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            if (com.yy.appbase.util.u.j(GroupPlayMiniWaitPresenter.nf(this.a)) == false) goto L5;
            return;
        L5:
            Object r0 = this.a.sf();
            Object r1 = this.b;
            GroupPlayMiniWaitPresenter r2 = this.a;
            monitor-enter(r0);
        L32:
            th = move-exception;
            throw th;
        L8:
            if (Intrinsics.c(r1, r2.vf()) == true) goto L11;
            monitor-exit(r0);
            return;
        L11:
            Unit r3 = Unit.a;     // Catch: Throwable -> L32
            monitor-exit(r0);
            boolean r4 = false;
            com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "onUISuccess", new Object[0]);
            final ArrayList r6 = new ArrayList();
            Iterator<T> r7 = r5.iterator();
        L15:
            if (r7.hasNext() == false) goto L17;
            String r8 = ((UserInfoKS) r7.next()).avatar;
            Intrinsics.checkNotNullExpressionValue(r8, "it.avatar");
            r6.add(r8);
            goto L15
        L17:
            final GroupPlayMiniWaitPresenter r9 = this.a;
            Runnable r10 = new m(r9, r6);
            com.yy.hiyo.channel.plugins.general.playpannel.c r11 = GroupPlayMiniWaitPresenter.nf(this.a);
            if (r11 == null) goto L24;
            ImageListView r12 = r11.getWaitSeatListView();
            if (r12 == null) goto L24;
            if (r12.isComputingLayout() != true) goto L24;
            r4 = true;
        L24:
            if (r4 == false) goto L30;
            com.yy.hiyo.channel.plugins.general.playpannel.c r13 = GroupPlayMiniWaitPresenter.nf(this.a);
            if (r13 == null) goto L38;
            ImageListView r14 = r13.getWaitSeatListView();
            if (r14 == null) goto L39;
            r14.post(r10);
            return;
        L39:
            return;
        L38:
            return;
        L30:
            r10.run();
        }
    }

    static {
        v = new a(null);
    }

    public GroupPlayMiniWaitPresenter() {
        this.h = true;
        this.j = kotlin.k.b(new GroupPlayMiniWaitPresenter$mBinder$2(this));
        this.o = kotlin.k.b(new GroupPlayMiniWaitPresenter$seatService$2(this));
        this.p = kotlin.k.b(new GroupPlayMiniWaitPresenter$groupPlayService$2(this));
        this.q = kotlin.k.b(new GroupPlayMiniWaitPresenter$gamePlayService$2(this));
        this.r = new i(this);
        this.s = new j(this);
        this.u = new Object();
    }

    private final void Af(long r8, final RoundImageView r10, final YYTextView r11) {
        final UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r8);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…ss.java).getUserInfo(uid)");
        if (r1.ver <= 0) goto L5;
        com.yy.base.taskexecutor.u.W(new l(r1, r10, r11));
        return;
    L5:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r8, new b(r10, r11));
    }

    private static final void Bf(UserInfoKS r3, RoundImageView r4, YYTextView r5) {
        Intrinsics.checkNotNullParameter(r3, "$userInfoKS");
        com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "onUISuccess", new Object[0]);
        com.yy.base.imageloader.g.Q(r4, r3.avatar + x1.s(75));
        if (r5 == null) goto L7;
        r5.setText(r3.nick);
        return;
    }

    private final void Cf() {
        int r0 = 0;
        com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "setDefaultPosition", new Object[0]);
        if (this.h == false) goto L9;
        this.h = false;
        com.yy.hiyo.channel.plugins.general.playpannel.c r1 = this.i;
        if (r1 == null) goto L7;
        r0 = r1.getDefaultTop();
    L7:
        Df(r0);
        return;
    }

    private final void Df(int r4) {
        com.yy.hiyo.channel.plugins.general.playpannel.c r0 = this.i;
        View r1 = null;
        if (r0 == null) goto L7;
        View r2 = r0.getMiniRoot();
        if (r2 == null) goto L7;
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
    L9:
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L23;
        com.yy.hiyo.channel.plugins.general.playpannel.c r5 = this.i;
        if (r5 == null) goto L15;
        View r6 = r5.getMiniRoot();
        if (r6 == null) goto L15;
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
    L16:
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) r7;
        r8.topMargin = r4;
        com.yy.hiyo.channel.plugins.general.playpannel.c r9 = this.i;
        if (r9 == null) goto L19;
        r1 = r9.getMiniRoot();
    L19:
        if (r1 == null) goto L24;
        r1.setLayoutParams(r8);
        return;
    L24:
        return;
    L15:
        r7 = null;
        goto L16
    L23:
        return;
    L7:
        r3 = null;
        goto L9
    }

    private final void Ef(List<g2> r4) {
        ArrayList r0 = new ArrayList();
        if (r4 == null) goto L8;
        Iterator<T> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L8;
        r0.add(Long.valueOf(((g2) r5.next()).a()));
    L8:
        Object r6 = new Object();
        Object r1 = this.u;
        monitor-enter(r1);
        this.t = r6;     // Catch: Throwable -> L14
        Unit r2 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r1);
        ((g0) ServiceManagerProxy.getService(g0.class)).O6(r0, new c(this, r6));
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private final void Ff() {
        com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "unBindObserver", new Object[0]);
        tf().a();
    }

    private final void Gf() {
        com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "updatePanelStatus", new Object[0]);
        boolean r1 = rf().a().getMIsPannelSpread();
        List<m1> r2 = wf().Af();
        List<g2> r3 = rf().e9();
        BaseRoomGameContext r4 = qf().B6();
        RecycleImageView r5 = null;
        if (r4 == null) goto L5;
        Boolean r6 = Boolean.valueOf(r4.getGamePlaying());
    L7:
        if (r1 == false) goto L9;
    L270:
        com.yy.hiyo.channel.plugins.general.playpannel.c r0 = this.i;
        if (r0 == null) goto L278;
        r0.setVisibility(8);
        return;
    L278:
        return;
    L9:
        if ((!r2.isEmpty()) == true) goto L15;
        if ((!r3.isEmpty()) == true) goto L15;
        if (Intrinsics.c(r6, Boolean.TRUE) == false) goto L270;
    L15:
        if (xf() == true) goto L270;
        com.yy.hiyo.channel.plugins.general.playpannel.c r7 = this.i;
        if (r7 == null) goto L20;
        r7.setVisibility(0);
    L20:
        com.yy.hiyo.channel.plugins.general.playpannel.c r8 = this.i;
        if (r8 == null) goto L24;
        r8.post(new k(this));
    L24:
        if ((!r2.isEmpty()) == true) goto L30;
        if ((!r3.isEmpty()) == true) goto L30;
        if (Intrinsics.c(r6, Boolean.TRUE) == true) goto L30;
        return;
    L30:
        if (r2.size() < 1) goto L77;
        com.yy.hiyo.channel.plugins.general.playpannel.c r9 = this.i;
        if (r9 == null) goto L34;
        RecycleImageView r10 = r9.getEmptySeatIcon();
    L35:
        if (r10 == null) goto L38;
        r10.setVisibility(8);
    L38:
        com.yy.hiyo.channel.plugins.general.playpannel.c r11 = this.i;
        if (r11 == null) goto L41;
        RoundImageView r12 = r11.getAvatar();
    L42:
        if (r12 == null) goto L45;
        r12.setVisibility(0);
    L45:
        com.yy.hiyo.channel.plugins.general.playpannel.c r13 = this.i;
        if (r13 == null) goto L48;
        RoundImageView r14 = r13.getAvatarBg();
    L49:
        if (r14 == null) goto L52;
        r14.setVisibility(0);
    L52:
        com.yy.hiyo.channel.plugins.general.playpannel.c r15 = this.i;
        if (r15 == null) goto L57;
        RoundImageView r16 = r15.getAvatarBg();
        if (r16 == null) goto L57;
        r16.setImageResource(com.yy.base.utils.i.e("#ffffff"));
    L57:
        com.yy.hiyo.channel.plugins.general.playpannel.c r17 = this.i;
        if (r17 == null) goto L60;
        RoundImageView r18 = r17.getAvatarBg();
    L61:
        com.yy.base.imageloader.g.P(r18, R.color.white);
        com.yy.hiyo.channel.plugins.general.playpannel.c r19 = this.i;
        if (r19 == null) goto L64;
        YYTextView r20 = r19.getSpeakNick();
    L65:
        if (r20 == null) goto L68;
        r20.setVisibility(0);
    L68:
        long r21 = r2.get(0).b;
        com.yy.hiyo.channel.plugins.general.playpannel.c r22 = this.i;
        if (r22 == null) goto L71;
        RoundImageView r23 = r22.getAvatar();
    L72:
        com.yy.hiyo.channel.plugins.general.playpannel.c r24 = this.i;
        if (r24 == null) goto L75;
        YYTextView r25 = r24.getSpeakNick();
    L76:
        Af(r21, r23, r25);
    L117:
        if (r3.size() != 0) goto L139;
        com.yy.hiyo.channel.plugins.general.playpannel.c r26 = this.i;
        if (r26 == null) goto L121;
        YYConstraintLayout r27 = r26.getEmptySeat();
    L122:
        if (r27 == null) goto L125;
        r27.setVisibility(0);
    L125:
        com.yy.hiyo.channel.plugins.general.playpannel.c r28 = this.i;
        if (r28 == null) goto L128;
        ImageListView r29 = r28.getWaitSeatListView();
    L129:
        if (r29 == null) goto L132;
        r29.setVisibility(8);
    L132:
        com.yy.hiyo.channel.plugins.general.playpannel.c r30 = this.i;
        if (r30 == null) goto L135;
        YYTextView r31 = r30.getWaitSeatNumView();
    L136:
        if (r31 == null) goto L172;
        r31.setVisibility(8);
    L172:
        com.yy.hiyo.channel.plugins.general.playpannel.c r32 = this.i;
        if (r32 == null) goto L175;
        YYTextView r33 = r32.getTipView();
    L176:
        if (r33 == null) goto L179;
        r33.setVisibility(8);
    L179:
        com.yy.hiyo.channel.plugins.general.playpannel.c r34 = this.i;
        if (r34 == null) goto L182;
        RecycleImageView r35 = r34.getTipIconView();
    L183:
        if (r35 == null) goto L187;
        r35.setVisibility(8);
    L187:
        if (r2.isEmpty() == true) goto L189;
        return;
    L189:
        if (Intrinsics.c(r6, Boolean.TRUE) == false) goto L277;
        com.yy.hiyo.channel.plugins.general.playpannel.c r36 = this.i;
        if (r36 == null) goto L193;
        RoundImageView r37 = r36.getAvatar();
    L194:
        if (r37 == null) goto L197;
        r37.setVisibility(8);
    L197:
        com.yy.hiyo.channel.plugins.general.playpannel.c r38 = this.i;
        if (r38 == null) goto L200;
        YYTextView r39 = r38.getSpeakNick();
    L201:
        if (r39 == null) goto L204;
        r39.setVisibility(8);
    L204:
        com.yy.hiyo.channel.plugins.general.playpannel.c r40 = this.i;
        if (r40 == null) goto L207;
        RoundImageView r41 = r40.getAvatarBg();
    L208:
        if (r41 == null) goto L211;
        r41.setVisibility(8);
    L211:
        com.yy.hiyo.channel.plugins.general.playpannel.c r42 = this.i;
        if (r42 == null) goto L214;
        RecycleImageView r43 = r42.getEmptySeatIcon();
    L215:
        if (r43 == null) goto L218;
        r43.setVisibility(8);
    L218:
        com.yy.hiyo.channel.plugins.general.playpannel.c r44 = this.i;
        if (r44 == null) goto L221;
        YYConstraintLayout r45 = r44.getEmptySeat();
    L222:
        if (r45 == null) goto L225;
        r45.setVisibility(4);
    L225:
        com.yy.hiyo.channel.plugins.general.playpannel.c r46 = this.i;
        if (r46 == null) goto L228;
        ImageListView r47 = r46.getWaitSeatListView();
    L229:
        if (r47 == null) goto L232;
        r47.setVisibility(8);
    L232:
        com.yy.hiyo.channel.plugins.general.playpannel.c r48 = this.i;
        if (r48 == null) goto L235;
        YYTextView r49 = r48.getWaitSeatNumView();
    L236:
        if (r49 == null) goto L239;
        r49.setVisibility(8);
    L239:
        com.yy.hiyo.channel.plugins.general.playpannel.c r50 = this.i;
        if (r50 == null) goto L242;
        YYTextView r51 = r50.getTipView();
    L243:
        if (r51 == null) goto L246;
        r51.setVisibility(0);
    L246:
        com.yy.hiyo.channel.plugins.general.playpannel.c r52 = this.i;
        if (r52 == null) goto L249;
        RecycleImageView r53 = r52.getTipIconView();
    L250:
        if (r53 == null) goto L253;
        r53.setVisibility(0);
    L253:
        com.yy.hiyo.channel.plugins.general.playpannel.c r54 = this.i;
        if (r54 == null) goto L256;
        YYTextView r55 = r54.getTipView();
    L257:
        if (r55 == null) goto L260;
        r55.setText(x0.k(R.string.mini_panel_game));
    L260:
        com.yy.hiyo.channel.plugins.general.playpannel.c r56 = this.i;
        if (r56 == null) goto L265;
        YYTextView r57 = r56.getTipView();
        if (r57 == null) goto L265;
        r57.setTextColor(com.yy.base.utils.i.e("#FFBA0B"));
    L265:
        com.yy.hiyo.channel.plugins.general.playpannel.c r58 = this.i;
        if (r58 == null) goto L268;
        r5 = r58.getTipIconView();
    L268:
        com.yy.base.imageloader.g.P(r5, R.drawable.ico_mini_panel_game);
        return;
    L256:
        r55 = null;
        goto L257
    L249:
        r53 = null;
        goto L250
    L242:
        r51 = null;
        goto L243
    L235:
        r49 = null;
        goto L236
    L228:
        r47 = null;
        goto L229
    L221:
        r45 = null;
        goto L222
    L214:
        r43 = null;
        goto L215
    L207:
        r41 = null;
        goto L208
    L200:
        r39 = null;
        goto L201
    L193:
        r37 = null;
        goto L194
    L277:
        return;
    L182:
        r35 = null;
        goto L183
    L175:
        r33 = null;
        goto L176
    L135:
        r31 = null;
        goto L136
    L128:
        r29 = null;
        goto L129
    L121:
        r27 = null;
        goto L122
    L139:
        com.yy.hiyo.channel.plugins.general.playpannel.c r59 = this.i;
        if (r59 == null) goto L142;
        YYConstraintLayout r60 = r59.getEmptySeat();
    L143:
        if (r60 == null) goto L146;
        r60.setVisibility(4);
    L146:
        com.yy.hiyo.channel.plugins.general.playpannel.c r61 = this.i;
        if (r61 == null) goto L149;
        ImageListView r62 = r61.getWaitSeatListView();
    L150:
        if (r62 == null) goto L153;
        r62.setVisibility(0);
    L153:
        com.yy.hiyo.channel.plugins.general.playpannel.c r63 = this.i;
        if (r63 == null) goto L156;
        YYTextView r64 = r63.getWaitSeatNumView();
    L157:
        if (r64 == null) goto L160;
        r64.setVisibility(0);
    L160:
        com.yy.hiyo.channel.plugins.general.playpannel.c r65 = this.i;
        if (r65 == null) goto L163;
        YYTextView r66 = r65.getWaitSeatNumView();
    L164:
        if (r66 == null) goto L167;
        r66.setText(String.valueOf(rf().e9().size()));
    L167:
        int r67 = 3;
        if (rf().e9().size() <= 3) goto L170;
        List<g2> r68 = rf().e9();
    L171:
        Ef(r68.subList(0, r67));
        goto L172
    L170:
        r68 = rf().e9();
        r67 = rf().e9().size();
        goto L171
    L163:
        r66 = null;
        goto L164
    L156:
        r64 = null;
        goto L157
    L149:
        r62 = null;
        goto L150
    L142:
        r60 = null;
        goto L143
    L75:
        r25 = null;
        goto L76
    L71:
        r23 = null;
        goto L72
    L64:
        r20 = null;
        goto L65
    L60:
        r18 = null;
        goto L61
    L48:
        r14 = null;
        goto L49
    L41:
        r12 = null;
        goto L42
    L34:
        r10 = null;
        goto L35
    L77:
        com.yy.hiyo.channel.plugins.general.playpannel.c r69 = this.i;
        if (r69 == null) goto L80;
        RecycleImageView r70 = r69.getEmptySeatIcon();
    L81:
        if (r70 == null) goto L84;
        r70.setVisibility(0);
    L84:
        com.yy.hiyo.channel.plugins.general.playpannel.c r71 = this.i;
        if (r71 == null) goto L87;
        RoundImageView r72 = r71.getAvatar();
    L88:
        if (r72 == null) goto L91;
        r72.setVisibility(8);
    L91:
        com.yy.hiyo.channel.plugins.general.playpannel.c r73 = this.i;
        if (r73 == null) goto L94;
        RoundImageView r74 = r73.getAvatarBg();
    L95:
        if (r74 == null) goto L98;
        r74.setVisibility(0);
    L98:
        com.yy.hiyo.channel.plugins.general.playpannel.c r75 = this.i;
        if (r75 == null) goto L101;
        RoundImageView r76 = r75.getAvatarBg();
    L102:
        com.yy.base.imageloader.g.P(r76, R.drawable.bg_mini_panel_no_voice);
        com.yy.hiyo.channel.plugins.general.playpannel.c r77 = this.i;
        if (r77 == null) goto L105;
        YYTextView r78 = r77.getSpeakNick();
    L106:
        if (r78 == null) goto L109;
        r78.setVisibility(0);
    L109:
        com.yy.hiyo.channel.plugins.general.playpannel.c r79 = this.i;
        if (r79 == null) goto L112;
        YYTextView r80 = r79.getSpeakNick();
    L113:
        if (r80 == null) goto L117;
        r80.setText(x0.k(R.string.tip_master_or_owner_not_in_mic));
        goto L117
    L112:
        r80 = null;
        goto L113
    L105:
        r78 = null;
        goto L106
    L101:
        r76 = null;
        goto L102
    L94:
        r74 = null;
        goto L95
    L87:
        r72 = null;
        goto L88
    L80:
        r70 = null;
        goto L81
    L5:
        r6 = null;
        goto L7
    }

    private static final void Hf(GroupPlayMiniWaitPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Cf();
    }

    public static /* synthetic */ void jf(GroupPlayMiniWaitPresenter r0) {
        Hf(r0);
    }

    public static /* synthetic */ void kf(UserInfoKS r0, RoundImageView r1, YYTextView r2) {
        Bf(r0, r1, r2);
    }

    public static /* synthetic */ void lf(GroupPlayMiniWaitPresenter r0, List r1) {
        zf(r0, r1);
    }

    public static /* synthetic */ boolean mf(GroupPlayMiniWaitPresenter r0, View r1, MotionEvent r2) {
        return yf(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.general.playpannel.c nf(GroupPlayMiniWaitPresenter r0) {
        return r0.i;
    }

    private final void pf() {
        com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "bindObserver", new Object[0]);
        tf().d(rf().a());
        tf().d(qf().B6());
    }

    private final com.yy.hiyo.channel.base.service.c qf() {
        return (com.yy.hiyo.channel.base.service.c) this.q.getValue();
    }

    private final o0 rf() {
        return (o0) this.p.getValue();
    }

    private final com.yy.base.event.kvo.helper.a tf() {
        return (com.yy.base.event.kvo.helper.a) this.j.getValue();
    }

    private final h1 wf() {
        return (h1) this.o.getValue();
    }

    private final boolean xf() {
        EnterParam r0 = getChannel().v();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
    L14:
        return false;
    L10:
        if (getChannel().t().baseInfo.isFamily() == true) goto L14;
        if (rf().a().getMFirstCreate() == false) goto L14;
        return true;
    L5:
        if (r0.entry != 23) goto L7;
        r1 = true;
        goto L8
    }

    private static final boolean yf(GroupPlayMiniWaitPresenter r5, View r6, MotionEvent r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        int r0 = 0;
        if (r5.rf().a().getMIsPannelSpread() == false) goto L5;
        return false;
    L5:
        int r8 = r7.getAction() & 255;
        if (r8 == 0) goto L43;
        if (r8 != 1) goto L9;
        int r9 = ((int) r7.getRawX()) - r5.l;
        int r10 = ((int) r7.getRawY()) - r5.m;
        if (Math.abs(r9) <= ViewConfiguration.getTouchSlop()) goto L39;
    L49:
        return true;
    L39:
        if (Math.abs(r10) > ViewConfiguration.getTouchSlop()) goto L49;
        if (r5.rf().a().getMIsPannelSpread() == true) goto L49;
        r5.rf().Z(true);
        goto L49
    L9:
        if (r8 != 2) goto L49;
        int r11 = ((int) r7.getRawY()) - r5.k;
        com.yy.hiyo.channel.plugins.general.playpannel.c r2 = r5.i;
        if (r2 == null) goto L16;
        View r3 = r2.getMiniRoot();
        if (r3 == null) goto L16;
        int r4 = r3.getTop();
    L17:
        int r12 = r11 + r4;
        int r13 = w0.d(0.0f);
        com.yy.hiyo.channel.plugins.general.playpannel.c r14 = r5.i;
        if (r14 == null) goto L20;
        int r15 = r14.getMoveMaxTop();
    L22:
        if (e0.i() == false) goto L28;
        if (r13 > r12) goto L26;
        if (r12 > r15) goto L26;
        r0 = 1;
    L26:
        if (r0 == 0) goto L35;
        r5.Df(r12);
    L35:
        r5.k = (int) r7.getRawY();
        goto L49
    L28:
        if (r12 < 0) goto L35;
        if (r12 <= r15) goto L31;
        r12 = r15;
    L31:
        if (r12 < r13) goto L34;
        r13 = r12;
    L34:
        r5.Df(r13);
        goto L35
    L20:
        r15 = 0;
    L16:
        r4 = 0;
        goto L17
    L43:
        BottomPresenter r16 = (BottomPresenter) r5.getPresenter(BottomPresenter.class);
        if (r16 == null) goto L48;
        Rect r17 = r16.gg();
        if (r17 == null) goto L48;
        r0 = r17.top;
    L48:
        r5.n = r0;
        r5.k = (int) r7.getRawY();
        r5.l = (int) r7.getRawX();
        r5.m = (int) r7.getRawY();
        goto L49
    }

    private static final void zf(GroupPlayMiniWaitPresenter r0, List r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Gf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "onDestroy", new Object[0]);
        this.h = false;
        Ff();
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().o(this.s);
    }

    @NotNull
    public final Object sf() {
        return this.u;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "setContainer", new Object[0]);
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        com.yy.hiyo.channel.plugins.general.playpannel.c r0 = new com.yy.hiyo.channel.plugins.general.playpannel.c(r1);
        this.i = r0;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.playpannel.GroupPlayMinWaitPanelView");
        ((YYPlaceHolderView) r4).c(r0);
        com.yy.hiyo.channel.plugins.general.playpannel.c r5 = this.i;
        if (r5 == null) goto L10;
        View r6 = r5.getMiniRoot();
        if (r6 == null) goto L10;
        r6.setOnTouchListener(this.r);
    L10:
        this.h = true;
        com.yy.hiyo.channel.plugins.general.playpannel.c r7 = this.i;
        if (r7 == null) goto L14;
        r7.setVisibility(8);
    L14:
        pf();
        Gf();
        ((ChannelGroupVoiceSeatPresenter) getPresenter(ChannelGroupVoiceSeatPresenter.class)).U8().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), this.s);
    }

    @Nullable
    public final com.yy.hiyo.channel.plugins.general.playpannel.c uf() {
        return this.i;
    }

    @KvoMethodAnnotation(name = "kvo_first_create_channel_group", sourceClass = GroupPlayData.class)
    public final void updateFirstCreatePanel(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 == null) goto L9;
        com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "first_create_channel_group:" + r4.booleanValue(), new Object[0]);
        Gf();
        return;
    }

    @KvoMethodAnnotation(name = "game_playing", sourceClass = BaseRoomGameContext.class)
    public final void updateGamePanelMode(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.booleanValue() == true) goto L10;
    L12:
        com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "GAME_PLAYING:" + r4.booleanValue(), new Object[0]);
        Gf();
        return;
    L10:
        if (rf().a().getMIsPannelSpread() == true) goto L12;
        rf().Z(true);
        goto L12
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_panel_spread_status", sourceClass = GroupPlayData.class)
    public final void updatePlayPannelVisible(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 == null) goto L9;
        com.yy.base.logger.m.l("GroupPlayMiniWaitPresenter", "panel_spread_status:" + r4.booleanValue(), new Object[0]);
        Gf();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_wait_seat_list", sourceClass = GroupPlayData.class)
    public final void updateWaitSeatList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        Gf();
    }

    @Nullable
    public final Object vf() {
        return this.t;
    }
}
