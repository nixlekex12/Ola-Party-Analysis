package com.yy.hiyo.component.publicscreen.holder;

import android.content.Context;
import android.os.Message;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import biz.SourceEntry;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.UserTagSource;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.model.NewUserTagData;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class y0 extends d<EnterRoomMsg> {
    private final CircleImageView r;
    private final YYTextView s;
    private final RecycleImageView t;
    private final RecycleImageView u;
    private final YYTextView v;
    private final UserTagsLayout w;
    private int x;
    private HashMap<String, String> y;

    public y0(@NonNull View r6) {
        super(r6, false);
        this.x = -1;
        CircleImageView r0 = (CircleImageView) r6.findViewById(R.id.iv_c_head);
        this.r = r0;
        YYTextView r1 = (YYTextView) r6.findViewById(R.id.tv_c_text);
        this.s = r1;
        this.t = (RecycleImageView) r6.findViewById(R.id.iv_c_img);
        RecycleImageView r2 = (RecycleImageView) r6.findViewById(R.id.iv_tag);
        this.u = r2;
        YYTextView r3 = (YYTextView) r6.findViewById(R.id.tv_new_tag);
        this.v = r3;
        UserTagsLayout r7 = (UserTagsLayout) r6.findViewById(R.id.userTagsLayout);
        this.w = r7;
        r7.setClickSource(UserTagSource.ENTER_ROOM_MSG);
        r0.setOnClickListener(new r0(this));
        r1.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        com.yy.appbase.unifyconfig.config.a r8 = UnifyConfig.INSTANCE.getConfigData(BssCode.ENTER_ROOM_SOURCE_CONFIG);
        if ((r8 instanceof com.yy.appbase.unifyconfig.config.t3) == false) goto L5;
        this.y = ((com.yy.appbase.unifyconfig.config.t3) r8).a().a();
    L5:
        r3.setOnClickListener(new s0());
        r2.setOnClickListener(new t0());
    }

    public static /* synthetic */ void e0(y0 r0) {
        r0.y0();
    }

    public static /* synthetic */ void f0(com.yy.hiyo.channel.base.bean.d2.a r0, View r1) {
        s0(r0, r1);
    }

    public static /* synthetic */ void g0(y0 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void h0(y0 r0, Spannable r1) {
        r0.t0(r1);
    }

    public static /* synthetic */ void i0(View r0) {
        lambda$new$1(r0);
    }

    public static /* synthetic */ void j0(View r0) {
        r0(r0);
    }

    public static /* synthetic */ Unit k0(y0 r0, Spannable r1) {
        return r0.o0(r1);
    }

    private /* synthetic */ void lambda$new$0(View r1) {
        y0();
    }

    private static /* synthetic */ void lambda$new$1(View r1) {
        ToastUtils.l(com.yy.base.g.b, R.string.tip_new_user_tag_click);
    }

    private int m0(Context r3) {
        int r0 = this.x;
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        int r4 = r3.getResources().getDimensionPixelSize(R.dimen.dp_5);
        this.x = r4;
        return r4;
    }

    private void n0(EnterRoomMsg r6, String r7) {
        ChainSpan.L().e().w(r6.getNick(), new Object[]{com.yy.weight.span.f.d().c(-1).b()}).k(new u0(this)).g().d().w(r7, new Object[]{com.yy.weight.span.f.d().c(com.yy.base.utils.x0.b(R.color.color_ffec87)).b()}).h(new v0(this));
    }

    private /* synthetic */ Unit o0(Spannable r1) {
        z0(r1);
        return null;
    }

    @KvoMethodAnnotation(name = "dataChangedFlag", sourceClass = NewUserTagData.class, thread = 1)
    private void onNewUseLabelsChange(@NotNull com.yy.base.event.kvo.b r6) {
        EnterRoomMsg r0 = E();
        if (r0 != null) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.f(((NewUserTagData) r6.t()).getLabels()) == false) goto L7;
        return;
    L7:
        if (r0.isNewComer() == true) goto L9;
        return;
    L9:
        if (r0.getUpgradeLabelId() <= 0) goto L15;
        v0(r0);
        return;
    }

    private static /* synthetic */ void r0(View r1) {
        ToastUtils.l(com.yy.base.g.b, R.string.tips_click_first_charge_label);
    }

    private static /* synthetic */ void s0(com.yy.hiyo.channel.base.bean.d2.a r0, View r1) {
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r0.c());
    }

    private /* synthetic */ void t0(Spannable r4) {
        if (this.w.getVisibility() != 8) goto L5;
        int r0 = 0;
    L6:
        w0(r4, (this.r.getWidth() + m0(this.r.getContext())) + r0);
        return;
    L5:
        r0 = this.w.getMeasuredWidth();
        goto L6
    }

    private void u0(EnterRoomMsg r3) {
        if (r3.isNobleEntry() == true) goto L5;
    L8:
        this.t.setVisibility(8);
    L9:
        this.t.setOnClickListener(null);
        return;
    L5:
        if (com.yy.base.utils.p1.E(r3.getNobleIcon()) == true) goto L8;
        this.t.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.t, r3.getNobleIcon());
        goto L9
    }

    private void v0(EnterRoomMsg r3) {
        if (r3.isFirstCharge() == false) goto L5;
        this.u.setVisibility(0);
    L6:
        this.v.setVisibility(8);
        return;
    L5:
        this.u.setVisibility(8);
        goto L6
    }

    private void w0(Spannable r4, int r5) {
        r4.setSpan(new LeadingMarginSpan.Standard(r5, 0), 0, r4.length(), 18);
        this.s.setText(r4);
    }

    private void x0(EnterRoomMsg r20) {
        com.yy.hiyo.channel.base.service.l r1 = (com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class);
        List<com.yy.hiyo.channel.base.bean.u1> r2 = r20.getTitleCards();
        boolean r3 = true;
        com.yy.base.logger.m.l("EnterRoomMsgHolder", "setVipCards size %s", new Object[]{Integer.valueOf(com.yy.base.utils.r.t(r2))});
        List<com.yy.hiyo.channel.base.bean.e2> r9 = r1.OE(r2);
        if (E().isNewComer() == false) goto L14;
        com.yy.hiyo.channel.base.l r4 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r4 == null) goto L14;
        com.yy.hiyo.channel.base.service.j r5 = r4.T0();
        if (r5 == null) goto L14;
        if (r5.w3().oc() == true) goto L14;
        String r7 = "";
        com.yy.hiyo.channel.base.bean.e2 r6 = new com.yy.hiyo.channel.base.bean.e2(new com.yy.hiyo.channel.base.bean.d2.a(0, 0, "", "", "", "", "", ""), "", "", 0);
        r6.f(true);
        r9.clear();
        r9.add(r6);
        if (r5.R2().yf() == null) goto L13;
        r7 = r5.R2().yf().getPluginId();
    L13:
        com.yy.hiyo.channel.base.hiido.c.a.g(1, r20.getUid(), r5.e(), r7);
        boolean r8 = true;
    L16:
        if (com.yy.base.utils.r.f(r9) == true) goto L20;
        this.w.t(r9, UserTagLocation.LOCATION_MSG_APP.getLocation(), r20.getUid(), com.yy.base.utils.w0.d(20.0f));
        this.w.setVisibility(0);
        ViewGroup.LayoutParams r10 = this.w.getLayoutParams();
        if (r10 == null) goto L25;
        r10.width = -2;
    L23:
        this.w.requestLayout();
    L25:
        if (r20.isNobleEntry() == true) goto L27;
    L29:
        r3 = false;
    L30:
        if (r8 == false) goto L32;
    L31:
        this.t.setVisibility(8);
        return;
    L32:
        if (r3 == false) goto L34;
        u0(r20);
        return;
    L34:
        com.yy.hiyo.channel.base.bean.u1 r11 = r20.getVipBackgroundCard();
        if (r11 == null) goto L31;
        List<com.yy.hiyo.channel.base.bean.e2> r12 = r1.OE(Collections.singletonList(r11));
        if (com.yy.base.utils.r.f(r12) == true) goto L31;
        this.t.setVisibility(0);
        final com.yy.hiyo.channel.base.bean.d2.a r13 = r12.get(0).b();
        com.yy.base.imageloader.g.Q(this.t, r13.a());
        this.t.setOnClickListener(new w0(r13));
        return;
    L27:
        if (com.yy.base.utils.p1.E(r20.getNobleIcon()) == true) goto L29;
    L20:
        this.w.setVisibility(8);
        this.w.removeAllViews();
        ViewGroup.LayoutParams r14 = this.w.getLayoutParams();
        if (r14 == null) goto L25;
        r14.width = 0;
    L14:
        r8 = false;
        goto L16
    }

    private void y0() {
        if (this.d == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.k;
        r0.obj = Long.valueOf(E().getUid());
        this.d.b(r0);
        return;
    }

    private void z0(final Spannable r3) {
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.s.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r0).leftMargin = m0(this.s.getContext());
        this.s.setLayoutParams(r0);
        this.r.post(new x0(this, r3));
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        l0((EnterRoomMsg) r1, r2);
    }

    public void l0(EnterRoomMsg r4, int r5) {
        super.A(r4, r5);
        com.yy.base.logger.m.l("EnterRoomMsgHolder", "bindView source = " + r4.getSource(), new Object[0]);
        com.yy.base.imageloader.g.Q(this.r, r4.getIconUrl() + com.yy.base.utils.x1.r());
        if (r4.isOwner() == true) goto L5;
    L7:
        int r6 = R.string.tips_enter_room;
    L8:
        n0(r4, com.yy.base.utils.x0.k(r6));
        if (ChannelDefine.a(this.j) == false) goto L11;
        this.r.setVisibility(8);
        return;
    L11:
        this.r.setVisibility(0);
        x0(r4);
        v0(r4);
        this.q.e("new_user_tag", ((com.yy.hiyo.component.publicscreen.model.a) ServiceManagerProxy.getService(com.yy.hiyo.component.publicscreen.model.a.class)).getData());
        return;
    L5:
        if (r4.getSource() != SourceEntry.SE_FRIEND_BROADCAST.getValue()) goto L7;
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "owner_screen_welcome_show"));
        r6 = R.string.tips_enter_room_from_broadcast;
        goto L8
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected void z() {
        this.s.setSingleLine();
        this.s.setEllipsize(TextUtils.TruncateAt.END);
        ViewGroup.LayoutParams r0 = this.s.getLayoutParams();
        r0.width = -1;
        this.s.setLayoutParams(r0);
        this.s.setMovementMethod(null);
    }
}
