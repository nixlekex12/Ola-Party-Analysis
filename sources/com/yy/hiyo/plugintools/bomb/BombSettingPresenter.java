package com.yy.hiyo.plugintools.bomb;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.e;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.base.bomb.PLAYTYPE;
import com.yy.hiyo.plugintools.base.bomb.STATUS;
import com.yy.hiyo.plugintools.base.common.ToolSeatData;
import com.yy.hiyo.plugintools.bomb.ui.create.BombSettingPanel;
import com.yy.hiyo.plugintools.common.data.ToolPanelRulesBean;
import com.yy.hiyo.plugintools.common.data.f;
import com.yy.hiyo.proto.RoomPluginType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.hitbymouth.NumberConfig;
import net.ihago.money.api.hitbymouth.StartGameRes;
import net.ihago.money.api.hitbymouth.WordItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BombSettingPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.plugintools.common.callback.c {

    @NotNull
    public static final a k = null;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.push.pushhiido.a<StartGameRes> {
        final /* synthetic */ BombSettingPresenter a;

        b(BombSettingPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable StartGameRes r3) {
            BombSettingPresenter.jf(this.a).D3();
            if (r3 != null) goto L5;
            com.yy.hiyo.plugintools.bomb.c.a.t("2", PLAYTYPE.WORD.getValue());
            return;
        L5:
            com.yy.hiyo.plugintools.bomb.c.a.t("1", PLAYTYPE.WORD.getValue());
            e.b.putBoolean("key_first_play_bomb", false);
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(StartGameRes r1) {
            a(r1);
        }
    }

    public static final class c implements com.yy.appbase.push.pushhiido.a<StartGameRes> {
        final /* synthetic */ BombSettingPresenter a;

        c(BombSettingPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable StartGameRes r3) {
            BombSettingPresenter.jf(this.a).D3();
            if (r3 != null) goto L5;
            com.yy.hiyo.plugintools.bomb.c.a.t("2", PLAYTYPE.NUM.getValue());
            return;
        L5:
            com.yy.hiyo.plugintools.bomb.c.a.t("1", PLAYTYPE.NUM.getValue());
            e.b.putBoolean("key_first_play_bomb", false);
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(StartGameRes r1) {
            a(r1);
        }
    }

    static {
        k = new a(null);
    }

    public BombSettingPresenter() {
        this.h = k.b(new BombSettingPresenter$binder$2(this));
        this.i = k.b(new BombSettingPresenter$mPanel$2(this));
        this.j = k.b(new BombSettingPresenter$service$2(this));
    }

    public static final /* synthetic */ BombSettingPanel jf(BombSettingPresenter r0) {
        return r0.nf();
    }

    private final void kf() {
        if (e.b.getBoolean("key_first_play_bomb", true) == false) goto L9;
        pf().Zh().getSeatData().setSelectAll(true);
        com.yy.base.event.kvo.list.a<Integer> r0 = pf().Zh().getSeatData().getSelectSeatList();
        ArrayList r2 = new ArrayList();
        List<m1> r3 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.seatService.getSeatData().seatList");
        Iterator<T> r1 = r3.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r2.add(Integer.valueOf(((m1) r1.next()).a));
    L8:
        r0.d(r2);
        return;
    L9:
        int r4 = -1;
        if (getChannel().T2().g6().getSeatList().isEmpty() == false) goto L12;
        int r5 = -1;
    L14:
        if (pf().Zh().getSeatData().getSelectSeatList().isEmpty() == true) goto L17;
        r4 = ((Number) r.t0(pf().Zh().getSeatData().getSelectSeatList())).intValue();
    L17:
        if (r4 <= r5) goto L25;
        m.l("BombSettingPresenter", "座位不匹配，全选", new Object[0]);
        pf().Zh().getSeatData().setSelectAll(true);
        r0 = pf().Zh().getSeatData().getSelectSeatList();
        r2 = new ArrayList();
        List<m1> r6 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r6, "channel.seatService.getSeatData().seatList");
        Iterator<T> r7 = r6.iterator();
    L20:
        if (r7.hasNext() == false) goto L8;
        r2.add(Integer.valueOf(((m1) r7.next()).a));
        goto L20
    L25:
        return;
    L12:
        List<m1> r8 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r8, "channel.seatService.getSeatData().seatList");
        r5 = ((m1) r.t0(r8)).a;
        goto L14
    }

    private final com.yy.base.event.kvo.helper.a lf() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final List<Object> mf() {
        if (B() == 21) goto L5;
        List<m1> r6 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r6, "channel.seatService.getSeatData().seatList");
        RoomPluginType r3 = RoomPluginType.RPT_KAIKOUZHONG;
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.plugintools.a.j;
        Intrinsics.checkNotNullExpressionValue(r7, "icon_seat_exmple");
        return r.p(new Object[]{new com.yy.hiyo.plugintools.common.data.d(), new f(), new com.yy.hiyo.plugintools.common.data.a(r6), new ToolPanelRulesBean(r3, r7, false), new com.yy.hiyo.plugintools.common.data.b()});
    L5:
        RoomPluginType r8 = RoomPluginType.RPT_KAIKOUZHONG;
        com.yy.hiyo.dyres.inner.d r9 = com.yy.hiyo.plugintools.a.j;
        Intrinsics.checkNotNullExpressionValue(r9, "icon_seat_exmple");
        return r.p(new Object[]{new com.yy.hiyo.plugintools.common.data.d(), new ToolPanelRulesBean(r8, r9, false), new com.yy.hiyo.plugintools.common.data.b()});
    }

    private final BombSettingPanel nf() {
        return (BombSettingPanel) this.i.getValue();
    }

    private final d pf() {
        return (d) this.j.getValue();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void A() {
        boolean r4 = false;
        if (B() != 21) goto L9;
        List r0 = new ArrayList();
        List<m1> r6 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r6, "channel.seatService.getSeatData().seatList");
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        r0.add(Integer.valueOf(((m1) r7.next()).a));
        goto L6
    L8:
        pf().Zh().getSeatData().getSelectSeatList().clear();
        pf().Zh().getSeatData().getSelectSeatList().addAll(r0);
    L38:
        ArrayList r8 = new ArrayList();
        Iterator r1 = r0.iterator();
    L40:
        if (r1.hasNext() == false) goto L42;
        r8.add(Long.valueOf(((Number) r1.next()).intValue()));
        goto L40
    L42:
        d r2 = pf();
        if (r2 == null) goto L49;
        BombModuleData r3 = r2.Zh();
        if (r3 == null) goto L49;
        if (r3.getType() != PLAYTYPE.WORD.getValue()) goto L49;
        r4 = true;
    L49:
        BombModuleData r5 = pf().Zh();
        if (r4 == false) goto L57;
        WordItem r9 = r5.getSelectWord();
        if (r9 != null) goto L54;
        return;
    L54:
        if (TextUtils.isEmpty(pf().Zh().getRandomWord()) == true) goto L56;
        d r10 = pf();
        String r11 = r9.key;
        Intrinsics.checkNotNullExpressionValue(r11, "this.key");
        r10.si(r8, r11, pf().Zh().getRandomWord(), new b(this));
        return;
    L56:
        com.yy.hiyo.plugintools.bomb.c.a.t("2", PLAYTYPE.WORD.getValue());
        return;
    L57:
        NumberConfig r12 = r5.getNumberConfig();
        if (r12 == null) goto L60;
        List<NumberConfig.Item> r13 = r12.list;
    L61:
        if (r13 != null) goto L64;
        r13 = r.m();
    L64:
        if (r13.size() <= pf().Zh().getNumRange()) goto L66;
        Long r14 = r13.get(pf().Zh().getNumRange()).min;
    L68:
        if (r13.size() <= pf().Zh().getNumRange()) goto L70;
        Long r15 = r13.get(pf().Zh().getNumRange()).max;
    L71:
        d r16 = pf();
        Intrinsics.checkNotNullExpressionValue(r14, "min");
        long r17 = r14.longValue();
        Intrinsics.checkNotNullExpressionValue(r15, "max");
        r16.oi(r8, r17, r15.longValue(), new c(this));
        return;
    L70:
        r15 = 100L;
        goto L71
    L66:
        r14 = 0L;
        goto L68
    L60:
        r13 = null;
        goto L61
    L9:
        r0 = pf().Zh().getSeatData().getSelectSeatList();
        if (r0.size() >= 2) goto L19;
        ToastUtils.n(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), x0.k(R.string.tips_member_not_allow));
        com.yy.hiyo.plugintools.bomb.c r18 = com.yy.hiyo.plugintools.bomb.c.a;
        d r19 = pf();
        if (r19 == null) goto L16;
        BombModuleData r20 = r19.Zh();
        if (r20 == null) goto L16;
        int r21 = r20.getType();
    L17:
        r18.t("2", r21);
        return;
    L16:
        r21 = PLAYTYPE.NUM.getValue();
        goto L17
    L19:
        List<m1> r22 = getChannel().T2().g6().getSeatList();
        Iterator r23 = r0.iterator();
        int r110 = 0;
    L21:
        if (r23.hasNext() == false) goto L29;
        Integer r111 = (Integer) r23.next();
        if ((r111.intValue() - 1) < 0) goto L21;
        if ((r111.intValue() - 1) >= r22.size()) goto L21;
        if (r22.get(r111.intValue() - 1).b <= 0) goto L21;
        r110 = r110 + 1;
        goto L21
    L29:
        if (r110 >= 2) goto L38;
        ToastUtils.n(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), x0.k(R.string.tips_member_not_allow));
        com.yy.hiyo.plugintools.bomb.c r24 = com.yy.hiyo.plugintools.bomb.c.a;
        d r25 = pf();
        if (r25 == null) goto L35;
        BombModuleData r26 = r25.Zh();
        if (r26 == null) goto L35;
        int r27 = r26.getType();
    L36:
        r24.t("2", r27);
        return;
    L35:
        r27 = PLAYTYPE.NUM.getValue();
        goto L36
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void C9(boolean r1) {
        com.yy.hiyo.plugintools.common.callback.c.a.c(this, r1);
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void I1() {
        com.yy.hiyo.plugintools.bomb.c.a.a();
        boolean r0 = pf().Zh().getSeatData().getSelectAll();
        pf().Zh().getSeatData().setSelectAll(!r0);
        com.yy.base.event.kvo.list.a<Integer> r1 = pf().Zh().getSeatData().getSelectSeatList();
        if (r0 == true) goto L9;
        ArrayList r2 = new ArrayList();
        List<m1> r3 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.seatService.getSeatData().seatList");
        Iterator<T> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        r2.add(Integer.valueOf(((m1) r4.next()).a));
        goto L6
    L8:
        r1.d(r2);
        return;
    L9:
        r1.clear();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void Oc(boolean r1) {
        com.yy.hiyo.plugintools.common.callback.c.a.d(this, r1);
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public double Q() {
        if (B() != 21) goto L6;
        return 0.9416d;
    L6:
        return 1.389d;
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void X2(int r5) {
        com.yy.hiyo.plugintools.bomb.c.a.f(String.valueOf(r5));
        com.yy.base.event.kvo.list.a<Integer> r0 = pf().Zh().getSeatData().getSelectSeatList();
        Iterator<Integer> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L14;
        Integer r2 = r1.next();
        Integer r3 = r2;
        if (r3 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == false) goto L4;
    L15:
        Integer r6 = r2;
        if (r6 == null) goto L18;
        r0.remove(r6);
        return;
    L18:
        r0.add(Integer.valueOf(r5));
        return;
    L9:
        if (r3.intValue() != r5) goto L11;
        r4 = true;
        goto L12
    L14:
        r2 = null;
        goto L15
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    @NotNull
    public com.yy.hiyo.channel.service.a ee() {
        d r0 = pf();
        Intrinsics.checkNotNullExpressionValue(r0, "service");
        return r0;
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void g() {
        lf().a();
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    @NotNull
    public ToolSeatData gd() {
        return pf().Zh().getSeatData();
    }

    public final void j() {
        lf().a();
        nf().D3();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        lf().a();
    }

    @KvoMethodAnnotation(name = "key_select_seat_index", sourceClass = ToolSeatData.class)
    public final void onSeatIndexChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        boolean r1 = true;
        if (B() != 21) goto L5;
        nf().setClickEnable(true);
        return;
    L5:
        com.yy.base.event.kvo.list.a r7 = (com.yy.base.event.kvo.list.a) r6.o();
        ToolSeatData r0 = pf().Zh().getSeatData();
        if (r7 != null) goto L8;
    L10:
        boolean r3 = false;
    L11:
        r0.setSelectAll(r3);
        BombSettingPanel r2 = nf();
        if (r7 == null) goto L14;
        int r8 = r7.size();
    L15:
        if (r8 > 1) goto L18;
        r1 = false;
    L18:
        r2.setClickEnable(r1);
        return;
    L14:
        r8 = 0;
        goto L15
    L8:
        if (r7.size() != getChannel().T2().g6().getSeatList().size()) goto L10;
        r3 = true;
        goto L11
    }

    @KvoMethodAnnotation(name = "key_bomb_status", sourceClass = BombModuleData.class)
    public final void onStatusChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (pf().Zh().getStatus() != STATUS.START.getValue()) goto L5;
    L6:
        j();
        return;
    L5:
        if (pf().Zh().getStatus() == STATUS.PLAYING.getValue()) goto L6;
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    public void pc() {
        nf().H3();
        com.yy.hiyo.plugintools.bomb.c.a.s();
    }

    public final void qf() {
        int r0 = pf().Zh().getType();
        PLAYTYPE r1 = PLAYTYPE.NUM;
        if (r0 != r1.getValue()) goto L5;
    L7:
        pf().A1();
        nf().J3(mf());
        kf();
        nf().a0(ef());
        lf().a();
        lf().d(pf().Zh().getSeatData());
        lf().d(pf().Zh());
        com.yy.hiyo.plugintools.bomb.c.a.b();
        return;
    L5:
        if (pf().Zh().getType() == PLAYTYPE.WORD.getValue()) goto L7;
        pf().Zh().setType(r1.getValue());
        goto L7
    }

    @Override // com.yy.hiyo.plugintools.common.callback.c
    @Nullable
    public com.yy.base.event.kvo.e tb() {
        return com.yy.hiyo.plugintools.common.callback.c.a.b(this);
    }
}
