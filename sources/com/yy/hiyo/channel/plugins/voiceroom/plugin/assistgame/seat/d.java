package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.SeatMenuPresenter;
import com.yy.hiyo.channel.component.seat.holder.m;
import com.yy.hiyo.channel.component.seat.k;
import com.yy.weight.WaveView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.image.CircleImageView;
import net.ihago.uinfo.api.uinfo.ESexType;

/* JADX INFO: loaded from: classes7.dex */
public class d extends BaseItemBinder.ViewHolder<SeatItem> {
    private static final String l = null;

    @ColorInt
    private static final int m = 0;

    @ColorInt
    private static final int n = 0;
    private static final int o = 0;
    private com.yy.hiyo.channel.cbase.context.c b;
    protected RecycleImageView c;
    protected YYTextView d;
    protected CircleImageView f;
    private k.a g;
    private String h;
    protected WaveView i;
    private String j;
    private m k;

    class a implements g.f {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            d r4 = this.a;
            r4.f.setTag(R.id.avatar, d.v(r4));
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r3) {
            this.a.f.setTag(R.id.avatar, "");
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    static {
        l = x1.s(75);
        m = Color.parseColor("#31ffdb");
        n = Color.parseColor("#ffc102");
        o = w0.d(8.0f);
    }

    public d(View r1, com.yy.hiyo.channel.cbase.context.c r2) {
        super(r1);
        this.b = r2;
        initView();
    }

    private void D() {
        com.yy.hiyo.channel.cbase.context.c r0 = this.b;
        if (r0 == null) goto L5;
        SeatMenuPresenter r1 = (SeatMenuPresenter) r0.getPresenter(SeatMenuPresenter.class);
        m r2 = new m(this.d.getContext());
        r2.xc(this.f, r1);
        r1.nf(getData());
        this.k = r2;
        return;
    L5:
        com.yy.base.logger.m.d("FTVoiceRoomSeat_AssistGameSeatItemHolder", "showMenu mRoomPageContext is null", new Object[0]);
    }

    private void G(SeatItem r4) {
        int r5 = r4.roleType;
        if (r5 != 15) goto L12;
        YYTextView r6 = this.d;
        if (getData() != null) goto L7;
    L9:
        int r2 = 4;
    L10:
        r6.setVisibility(r2);
        YYTextView r7 = this.d;
        int r3 = R.drawable.icon_seat_host;
    L14:
        r7.setBackgroundResource(r3);
        if (this.d.getVisibility() != 4) goto L25;
        this.d.getLayoutParams().width = -2;
        this.d.getLayoutParams().height = -2;
        this.d.setBackgroundResource(0);
    L26:
        this.d.setText(null);
        return;
    L25:
        ViewGroup.LayoutParams r8 = this.d.getLayoutParams();
        int r0 = o;
        r8.width = r0;
        this.d.getLayoutParams().height = r0;
        goto L26
    L7:
        if (getData().hasUser() == false) goto L9;
        r2 = 0;
        goto L10
    L12:
        if (r5 != 10) goto L15;
        this.d.setVisibility(0);
        r7 = this.d;
        r3 = R.drawable.icon_seat_administorter;
        goto L14
    L15:
        YYTextView r9 = this.d;
        if (getData() != null) goto L18;
    L20:
        int r10 = 4;
    L21:
        r9.setVisibility(r10);
        r7 = this.d;
        r3 = R.drawable.icon_room_host;
        goto L14
    L18:
        if (getData().hasUser() == false) goto L20;
        r10 = 0;
        goto L21
    }

    private void H() {
        SeatItem r0 = getData();
        int r2 = 1;
        if (getData().index != 1) goto L5;
        G(getData());
        return;
    L5:
        this.d.setVisibility(0);
        this.d.setBackgroundResource(R.drawable.room_seat_index);
        Drawable r1 = this.d.getBackground();
        if (r0.userInfo.sex != ESexType.ESTFemale.getValue()) goto L8;
        r2 = 0;
    L8:
        r1.setLevel(r2);
        this.d.setText(String.valueOf(r0.index));
    }

    private void I(SeatItem r3) {
        CircleImageView r0 = this.f;
        if (r3.isLocked() == false) goto L5;
        int r4 = R.drawable.bg_seat_lock;
    L6:
        g.R(r0, "", r4);
        return;
    L5:
        r4 = R.drawable.room_seat_add;
        goto L6
    }

    private void J(SeatItem r3) {
        if (r3.isMicForbidden() == false) goto L6;
        this.c.setVisibility(0);
        this.c.setImageResource(R.drawable.icon_voiceforbid);
        return;
    L6:
        if (r3.isMicOpen() == true) goto L8;
        this.c.setImageResource(R.drawable.icon_voiceoff);
        this.c.setVisibility(0);
        return;
    L8:
        this.c.setVisibility(8);
    }

    private void initView() {
        int r0 = e.a() + w0.d(6.0f);
        this.itemView.getLayoutParams().width = r0;
        this.itemView.getLayoutParams().height = r0;
        WaveView r1 = (WaveView) this.itemView.findViewById(R.id.speak_anim);
        this.i = r1;
        r1.setDuration(2000);
        this.i.setStyle(Paint.Style.FILL);
        this.i.setMaxRadiusRate(1.15f);
        this.i.setInterpolator(new androidx.interpolator.view.animation.c());
        this.i.setInitialRadius(e.a() / 2);
        this.i.getLayoutParams().width = r0;
        this.i.getLayoutParams().height = r0;
        this.f = (CircleImageView) this.itemView.findViewById(R.id.avatar);
        this.d = (YYTextView) this.itemView.findViewById(R.id.seat_index);
        this.c = (RecycleImageView) this.itemView.findViewById(R.id.micIcon);
        this.f.setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.a(this));
        this.f.setOnLongClickListener(new b(this));
        this.f.getLayoutParams().width = e.a();
        this.f.getLayoutParams().height = e.a();
        com.yy.hiyo.channel.cbase.context.c r2 = this.b;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.getChannel().R2().yf().mode != 104) goto L9;
        ShapeDrawable r3 = new ShapeDrawable(new OvalShape());
        r3.getPaint().setColor(855638016);
        this.f.setBackground(r3);
        return;
    }

    public static /* synthetic */ void s(d r0, Object r1) {
        r0.x(r1);
    }

    public static /* synthetic */ void t(d r0, View r1) {
        r0.y(r1);
    }

    public static /* synthetic */ boolean u(d r0, View r1) {
        return r0.z(r1);
    }

    static /* synthetic */ String v(d r0) {
        return r0.j;
    }

    private /* synthetic */ void x(Object r3) {
        if (Boolean.TRUE.equals(r3) == false) goto L6;
        D();
        SeatTrack.INSTANCE.hostBlankClick(this.h);
        return;
    L6:
        if (getData().isLocked() == true) goto L11;
        k.a r4 = this.g;
        if (r4 == null) goto L10;
        r4.a9(getData().index, null);
        return;
    L10:
        com.yy.base.logger.m.d("FTVoiceRoomSeat_AssistGameSeatItemHolder", "initView mOnSeatItemListener is null", new Object[0]);
        return;
    L11:
        Context r5 = this.itemView.getContext();
        if (getData().index != 1) goto L14;
        int r0 = R.string.tips_seat_locked_sub_group;
    L15:
        ToastUtils.l(r5, r0);
        return;
    L14:
        r0 = R.string.tips_room_bean_locked;
        goto L15
    }

    private /* synthetic */ void y(View r4) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_AssistGameSeatItemHolder", "item on click %s", new Object[]{getData()});
        if (getData().hasUser() == false) goto L8;
        k.a r5 = this.g;
        if (r5 == null) goto L7;
        r5.a1(getData());
        return;
    L7:
        com.yy.base.logger.m.d("FTVoiceRoomSeat_AssistGameSeatItemHolder", "initView mOnSeatItemListener is null", new Object[0]);
        return;
    L8:
        com.yy.hiyo.channel.cbase.context.c r6 = this.b;
        if (r6 == null) goto L11;
        ((SeatPresenter) r6.getPresenter(SeatPresenter.class)).Gf(com.yy.hiyo.mvp.base.callback.c.d(this.b, new c(this)));
        return;
    L11:
        com.yy.base.logger.m.d("FTVoiceRoomSeat_AssistGameSeatItemHolder", "initView mRoomPageContext is null", new Object[0]);
    }

    private /* synthetic */ boolean z(View r5) {
        if (getData().hasUser() == false) goto L10;
        BubbleStyle.ArrowDirection r6 = BubbleStyle.ArrowDirection.Up;
        com.yy.hiyo.channel.cbase.context.c r0 = this.b;
        if (r0 == null) goto L7;
        ((IRevenueToolsModulePresenter) r0.getPresenter(IRevenueToolsModulePresenter.class)).Mf(this.f, getData().uid, r6);
        return true;
    L7:
        com.yy.base.logger.m.d("FTVoiceRoomSeat_AssistGameSeatItemHolder", "initView setOnLongClickListener mRoomPageContext is null", new Object[0]);
        return true;
    L10:
        return true;
    }

    public void A(SeatItem r8) {
        super.setData(r8);
        if (com.yy.base.g.f == false) goto L6;
        com.yy.base.logger.m.o();
    L6:
        if (r.e(this.j) == false) goto L8;
    L11:
        boolean r0 = true;
    L12:
        this.j = r8.userInfo.avatar;
        if (com.yy.base.g.f == false) goto L22;
        if (r8.uid <= 0) goto L22;
        if (r8.hasUser() == true) goto L22;
        throw new RuntimeException("SeatItemHolder user data error data:" + r8.toString());
    L22:
        if (r8.hasUser() == false) goto L36;
        if (r0 == true) goto L27;
        if (p1.k(String.valueOf(this.f.getTag(R.id.avatar)), this.j) == false) goto L27;
    L31:
        com.yy.weight.press.c.c(this.f, 1.0f);
        ViewGroup.LayoutParams r1 = this.d.getLayoutParams();
        int r2 = o;
        r1.width = r2;
        this.d.getLayoutParams().height = r2;
        if (r8.index != 1) goto L34;
        G(r8);
    L35:
        J(r8);
    L38:
        if (r8.isSpeaking == false) goto L40;
        E();
        return;
    L40:
        F();
        return;
    L34:
        H();
    L27:
        if (r8.userInfo.sex != ESexType.ESTFemale.getValue()) goto L29;
        int r3 = R.drawable.icon_avatar_default_female;
    L30:
        g.s0(this.f, r8.userInfo.avatar + l).q(x0.e(r3)).h(r3).v(new a(this)).m();
        goto L31
    L29:
        r3 = R.drawable.icon_avatar_default_male;
        goto L30
    L36:
        I(r8);
        com.yy.weight.press.c.c(this.f, 0.2f);
        this.c.setVisibility(8);
        H();
        goto L38
    L8:
        if (p1.m(this.j, r8.userInfo.avatar) == false) goto L11;
        r0 = false;
        goto L12
    }

    public void B(k.a r1) {
        this.g = r1;
    }

    public void C(String r1) {
        this.h = r1;
    }

    public void E() {
        com.yy.base.logger.m.o();
        WaveView r0 = this.i;
        if (getData().index != 1) goto L5;
        int r1 = n;
    L6:
        r0.setColor(r1);
        this.i.o();
        return;
    L5:
        r1 = m;
        goto L6
    }

    public void F() {
        if (com.yy.base.logger.m.o() == true) goto L5;
        getData();
    L5:
        this.i.p();
    }

    public void destroy() {
        m r0 = this.k;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.g = null;
        this.b = null;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.base.logger.m.o();
        this.i.q();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(SeatItem r1) {
        A(r1);
    }

    public CircleImageView w() {
        return this.f;
    }
}
