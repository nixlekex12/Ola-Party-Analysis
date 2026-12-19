package com.yy.hiyo.channel.component.seat.holder;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import com.bumptech.glide.load.DataSource;
import com.hiyo.hgimage.api.ImageData;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.speakwave.SeatSpeakWaveBean;
import com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.cbase.widget.seat.speakwave.SeatSpeakWaveContainer;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.component.hat.HatView;
import com.yy.hiyo.channel.component.seat.SeatAnimationManager;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.widget.StrokeTextView;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.cp.base.bean.CpSeatData;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.WaveView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class h<T extends SeatItem> extends BaseItemBinder.ViewHolder<T> {
    private static final String G = null;
    private static final int H = 0;
    private static final int I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @ColorInt
    private static final int f941J = 0;

    @ColorInt
    private static final int K = 0;
    private static final int L = 0;
    protected Set<Integer> A;
    private HagoOfficialLabel B;
    protected com.yy.hiyo.channel.component.seat.bean.c C;
    private final u<String> D;
    private final u<com.yy.hiyo.wallet.base.privilege.bean.b> E;
    private CpSeatData F;
    protected com.yy.hiyo.channel.cbase.context.c b;
    protected RecycleImageView c;
    protected StrokeTextView d;
    protected YYTextView f;
    protected HeadFrameImageView g;
    protected float h;
    protected RecycleImageView i;
    private com.yy.hiyo.channel.component.seat.k.a j;
    private String k;
    protected SeatSpeakWaveContainer l;
    private SVGAImageView m;
    private final int n;
    private HeadFrameType o;
    private SVGAImageView p;
    private String q;
    protected com.yy.hiyo.channel.cbase.tools.c r;
    protected com.yy.hiyo.channel.cbase.plugintools.b s;
    private YYPlaceHolderView t;
    private YYPlaceHolderView u;
    private HatView v;
    private m w;
    private com.yy.appbase.degrade.b<Boolean> x;
    protected SeatAnimationManager y;
    protected Set<Integer> z;

    class a extends com.yy.appbase.degrade.d<Boolean> {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void a() {
            if (h.x(this.a) == false) goto L6;
            this.a.g.getFrameSvga().H(-1.0d, false);
            this.a.g.getFrameSvga().A();
            return;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void b() {
            if (h.x(this.a) == false) goto L6;
            this.a.g.getFrameSvga().H(0.5d, false);
            return;
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            h((Boolean) r1);
        }

        public void h(Boolean r1) {
        }
    }

    class b implements com.yy.base.imageloader.g.f {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            h r4 = this.a;
            r4.g.setTag(R.id.avatar, h.y(r4));
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r3) {
            this.a.g.setTag(R.id.avatar, "");
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class c implements j0 {
        final long a;
        final /* synthetic */ long b;
        final /* synthetic */ h c;

        c(h r1, long r2) {
            this.c = r1;
            this.b = r2;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.j0
        public void n(List<Integer> r6) {
            if (r6 != null) goto L7;
            com.yy.base.featurelog.d.b("FTHeadFrame", "SeatItemHolder getSingleHeadFrame list null", new Object[0]);
            return;
        L7:
            if (r6.size() != 0) goto L11;
            com.yy.base.featurelog.d.b("FTHeadFrame", "SeatItemHolder getSingleHeadFrame list size 0", new Object[0]);
            return;
        L11:
            if (this.c.g != null) goto L13;
            return;
        L13:
            if (com.yy.base.g.f == false) goto L15;
            com.yy.base.featurelog.d.b("FTHeadFrame", "SeatItemHolder getSingleHeadFrame uid:%s, headFrame:%s", new Object[]{Long.valueOf(this.a), r6.get(0)});
        L15:
            t.a r7 = ((t) ServiceManagerProxy.d().U(t.class)).W3(r6.get(0).intValue());
            if (r7 != null) goto L18;
        L22:
            h.z(this.c, "");
            return;
        L18:
            if (p1.G(r7.a) == false) goto L22;
            if (r7.b == true) goto L22;
            h.z(this.c, r7.a);
        }
    }

    class d implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ h a;

        d(h r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (h.A(this.a) == null) goto L6;
            h.A(this.a).setLoops(1);
            com.yy.framework.core.ui.svga.i.m(h.A(this.a), r3, true);
            d1.u("key_show_goden_beans_svga", true);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r1) {
        }
    }

    class e implements com.yy.appbase.service.callback.d {
        final /* synthetic */ h a;

        e(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            if (r2 == false) goto L4;
            h.B(this.a).setVisibility(0);
            this.a.v0();
            return;
        L4:
            h.B(this.a).setVisibility(8);
            this.a.V();
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            h.B(this.a).setVisibility(8);
            this.a.V();
        }
    }

    static {
        G = x1.s(75);
        H = Color.parseColor("#cccccc");
        I = Color.parseColor("#ffc102");
        f941J = Color.parseColor("#28d5a5");
        K = Color.parseColor("#ffc102");
        L = w0.d(15.0f);
    }

    public h(View r3, com.yy.hiyo.channel.cbase.context.c r4) {
        super(r3);
        this.n = 1;
        this.z = new HashSet();
        this.A = new HashSet();
        this.B = null;
        this.D = new com.yy.hiyo.channel.component.seat.holder.c(this);
        this.E = new com.yy.hiyo.channel.component.seat.holder.d(this);
        initView();
        D();
        this.b = r4;
        this.y = new SeatAnimationManager(r3, this.z, this.A);
        this.l.getWaveView().setDuration(2000);
        this.l.getWaveView().setStyle(Paint.Style.FILL);
        this.l.getWaveView().setMaxRadiusRate(1.4f);
        this.l.getWaveView().setInterpolator(new androidx.interpolator.view.animation.c());
        this.l.getWaveView().setInitialRadius(x0.d(R.dimen.seat_item_size) / 2);
    }

    static /* synthetic */ SVGAImageView A(h r0) {
        return r0.m;
    }

    static /* synthetic */ HagoOfficialLabel B(h r0) {
        return r0.B;
    }

    private com.yy.framework.core.ui.gradienttextview.a H(com.yy.hiyo.wallet.base.privilege.bean.b r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList();
        if (r.f(r5.b()) == true) goto L12;
        Iterator<String> r1 = r5.b().iterator();
    L9:
        if (r1.hasNext() == false) goto L12;
        r0.add(Integer.valueOf(com.yy.base.utils.i.e(r1.next())));
    L12:
        return new com.yy.framework.core.ui.gradienttextview.a(r5.e(), r5.c(), r0, r5.f());
    }

    private void L() {
        if (this.x == null) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class) == null) goto L9;
        this.x = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("seat", new a(this));
        return;
    }

    private void M(SeatItem r2) {
        if (G() != null) goto L5;
        return;
    L5:
        ViewGroup.LayoutParams r0 = G().getLayoutParams();
        r0.height = J(r2);
    }

    private /* synthetic */ void O(Object r3) {
        if (Boolean.TRUE.equals(r3) == false) goto L6;
        h0();
        SeatTrack.INSTANCE.hostBlankClick(this.k);
        return;
    L6:
        if (getData().isLocked() == true) goto L8;
        this.j.a9(getData().index, null);
        return;
    L8:
        Context r4 = this.itemView.getContext();
        if (getData().index != 1) goto L11;
        int r0 = R.string.tips_seat_locked_sub_group;
    L12:
        ToastUtils.l(r4, r0);
        return;
    L11:
        r0 = R.string.tips_room_bean_locked;
        goto L12
    }

    private /* synthetic */ void P(View r3) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatItemHolder", "item on click %s", new Object[]{getData()});
        if (getData().hasUser() == false) goto L6;
        this.j.a1(getData());
        return;
    L6:
        if (this.j.uc(getData()) == true) goto L10;
        ((SeatPresenter) this.b.getPresenter(SeatPresenter.class)).Gf(com.yy.hiyo.mvp.base.callback.c.d(this.b, new g(this)));
        return;
    }

    private /* synthetic */ boolean Q(View r5) {
        if (getData().hasUser() == true) goto L5;
        return true;
    L5:
        if (getData().index > 4) goto L7;
        BubbleStyle.ArrowDirection r6 = BubbleStyle.ArrowDirection.Down;
    L8:
        ((IRevenueToolsModulePresenter) this.b.getPresenter(IRevenueToolsModulePresenter.class)).Mf(this.g, getData().uid, r6);
        return true;
    L7:
        r6 = BubbleStyle.ArrowDirection.Up;
        goto L8
    }

    private /* synthetic */ void R(String r2) {
        if (p1.G(r2) == false) goto L8;
        StrokeTextView r0 = this.d;
        if (r0 == null) goto L9;
        r0.setTextColor(com.yy.base.utils.i.e(r2));
        return;
    L9:
        return;
    }

    private /* synthetic */ void S(com.yy.hiyo.wallet.base.privilege.bean.b r1) {
        b0(r1);
    }

    private void Z(SeatItem r3) {
        this.f.setBackgroundResource(R.drawable.room_seat_index);
        Drawable r0 = this.f.getBackground();
        if (r3.userInfo.sex != ESexType.ESTFemale.getValue()) goto L5;
        int r4 = 0;
    L6:
        r0.setLevel(r4);
        return;
    L5:
        r4 = 1;
        goto L6
    }

    private void a0(String r2, com.yy.hiyo.wallet.base.privilege.bean.b r3) {
        StrokeTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(r2);
        b0(r3);
        return;
    }

    private void b0(com.yy.hiyo.wallet.base.privilege.bean.b r4) {
        if (this.d != null) goto L5;
        return;
    L5:
        if (PrivilegeHelper.a.g().x(r4) == false) goto L7;
        this.d.setStrokeWidth(w0.d(1.0f));
        this.d.setStrokeColor(-1);
        this.d.setNeedStroke(true);
        this.d.setGradientColor(H(r4));
        return;
    L7:
        this.d.setGradientColor(null);
        this.d.setTextColor(-1);
        this.d.setNeedStroke(false);
    }

    private void h0() {
        m r0 = this.w;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        SeatMenuPresenter r1 = (SeatMenuPresenter) this.b.getPresenter(SeatMenuPresenter.class);
        m r2 = new m(this.f.getContext());
        r2.xc(this.f, r1);
        r1.nf(getData());
        this.w = r2;
    }

    private void initView() {
        this.l = (SeatSpeakWaveContainer) this.itemView.findViewById(R.id.speak_anim);
        this.t = (YYPlaceHolderView) this.itemView.findViewById(R.id.ll_calculator);
        this.u = (YYPlaceHolderView) this.itemView.findViewById(R.id.header_place);
        this.v = (HatView) this.itemView.findViewById(R.id.hat);
        this.g = (HeadFrameImageView) this.itemView.findViewById(R.id.avatar);
        this.f = (YYTextView) this.itemView.findViewById(R.id.seat_index);
        this.d = (StrokeTextView) this.itemView.findViewById(R.id.nick_name);
        this.B = (HagoOfficialLabel) this.itemView.findViewById(R.id.hagoOfficialIv);
        this.c = (RecycleImageView) this.itemView.findViewById(R.id.micIcon);
        this.i = (RecycleImageView) this.itemView.findViewById(R.id.ready_icon);
        this.m = (SVGAImageView) this.itemView.findViewById(R.id.golden_bean_svga);
        this.p = (SVGAImageView) this.itemView.findViewById(R.id.level_up_svga);
        this.g.setOnClickListener(new com.yy.hiyo.channel.component.seat.holder.e(this));
        this.g.setOnLongClickListener(new f(this));
        this.F = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq().getCpSeatData();
        HeadFrameType r0 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0();
        this.o = r0;
        com.yy.base.event.kvo.a.a(r0, this, "onMyHeadFrameTypeUpdate");
        L();
    }

    private boolean k0() {
        if (ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class) != null) goto L5;
        return false;
    L5:
        SceneOptConfigItem r0 = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).PA("seat");
        if (r0 != null) goto L8;
        return false;
    L8:
        return r0.unconventionalSwitchOn;
    }

    private void n0(String r3) {
        if (this.g != null) goto L6;
        return;
    L6:
        if (getData() == null) goto L10;
        int r0 = getData().index;
    L10:
        if (getData() != null) goto L12;
    L20:
        this.g.setHeadFrame("");
        C("");
        return;
    L12:
        if (getData().hasUser() == false) goto L20;
        if (TextUtils.isEmpty(r3) == true) goto L17;
        this.g.Fc(r3, 0.9f);
    L18:
        C(r3);
        return;
    L17:
        this.g.setHeadFrame("");
        goto L18
    }

    private void o0(SeatItem r4) {
        this.g.setLeaveViewVisibility(false);
        this.g.getCircleImageView().setBorderColor(I);
        int r5 = r4.roleType;
        boolean r0 = true;
        if (r5 != 15) goto L12;
        if (getData() != null) goto L7;
    L9:
        r0 = false;
    L10:
        f0(r0);
        YYTextView r6 = this.f;
        int r1 = R.drawable.icon_seat_host;
    L14:
        r6.setBackgroundResource(r1);
        if (this.f.getVisibility() != 4) goto L25;
        this.f.getLayoutParams().width = -2;
        this.f.getLayoutParams().height = -2;
        this.f.setBackgroundResource(0);
    L26:
        e0(null);
        return;
    L25:
        y0(this.f);
        goto L26
    L7:
        if (getData().hasUser() == false) goto L9;
    L12:
        if (r5 != 10) goto L16;
        f0(true);
        r6 = this.f;
        r1 = R.drawable.icon_seat_administorter;
        goto L14
    L16:
        if (getData() != null) goto L18;
    L20:
        r0 = false;
    L21:
        f0(r0);
        r6 = this.f;
        r1 = R.drawable.icon_room_host;
        goto L14
    L18:
        if (getData().hasUser() == false) goto L20;
        goto L20
    }

    private void r0(SeatItem r5) {
        if (r5 != null) goto L4;
    L20:
        o0(r5);
        return;
    L4:
        if (r5.hasUser() == false) goto L20;
        CpSeatData r0 = this.F;
        if (r0 == null) goto L20;
        if (r0.getCpSeatIndex().containsKey(Long.valueOf(r5.uid)) == false) goto L20;
        if (r5.userInfo.sex != ESexType.ESTFemale.getValue()) goto L12;
        int r1 = R.drawable.icon_cp_owner_female;
    L13:
        f0(true);
        if (this.F.getCpSeatIndex().get(Long.valueOf(r5.uid)).booleanValue() == false) goto L19;
        o0(r5);
        e0("");
        SeatAnimationManager r2 = this.y;
        if (r2 == null) goto L18;
        r2.N(this.f, r1);
    L18:
        this.F.getCpSeatIndex().put(Long.valueOf(r5.uid), Boolean.FALSE);
        return;
    L19:
        this.f.setBackgroundResource(r1);
        e0("");
        return;
    L12:
        r1 = R.drawable.icon_cp_owner_male;
        goto L13
    }

    public static /* synthetic */ void s(h r0, com.yy.hiyo.wallet.base.privilege.bean.b r1) {
        r0.S(r1);
    }

    private void s0() {
        T r0 = getData();
        if (N() == false) goto L5;
        r0(r0);
        return;
    L5:
        f0(true);
        if (getData().hasUser() == false) goto L23;
        this.f.setTextSize(10.0f);
        e0(String.valueOf(r0.index));
        CpSeatData r1 = this.F;
        if (r1 != null) goto L10;
    L22:
        Z(r0);
        return;
    L10:
        if (r1.getCpSeatIndex().containsKey(Long.valueOf(r0.uid)) == false) goto L22;
        if (r0.userInfo.sex != ESexType.ESTFemale.getValue()) goto L14;
        int r2 = R.drawable.icon_cp_female;
    L16:
        if (this.F.getCpSeatIndex().get(Long.valueOf(r0.uid)).booleanValue() == false) goto L21;
        Z(r0);
        SeatAnimationManager r3 = this.y;
        if (r3 == null) goto L20;
        r3.N(this.f, r2);
    L20:
        this.F.getCpSeatIndex().put(Long.valueOf(r0.uid), Boolean.FALSE);
        return;
    L21:
        this.f.setBackgroundResource(r2);
        return;
    L14:
        r2 = R.drawable.icon_cp_male;
        goto L16
    L23:
        W();
        this.f.getLayoutParams().width = -2;
        this.f.getLayoutParams().height = -2;
        this.f.setBackgroundResource(0);
        e0(x0.l(R.string.short_tips_seat_index, new Object[]{Integer.valueOf(r0.index)}));
    }

    public static /* synthetic */ void t(h r0, View r1) {
        r0.P(r1);
    }

    public static /* synthetic */ boolean u(h r0, View r1) {
        return r0.Q(r1);
    }

    private void u0(SeatItem r3) {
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

    public static /* synthetic */ void v(h r0, String r1) {
        r0.R(r1);
    }

    public static /* synthetic */ void w(h r0, Object r1) {
        r0.O(r1);
    }

    private void w0(Object r2) {
        if ((r2 instanceof com.yy.hiyo.channel.component.seat.bean.b) == false) goto L5;
        i0();
    L5:
        getData().payLoad = null;
    }

    static /* synthetic */ boolean x(h r0) {
        return r0.k0();
    }

    static /* synthetic */ String y(h r0) {
        return r0.q;
    }

    static /* synthetic */ void z(h r0, String r1) {
        r0.n0(r1);
    }

    protected void C(String r1) {
    }

    protected void D() {
        this.z.add(Integer.valueOf(R.id.speak_anim));
        this.z.add(Integer.valueOf(R.id.avatar));
        this.z.add(Integer.valueOf(R.id.hat));
        this.z.add(Integer.valueOf(R.id.micIcon));
        this.z.add(Integer.valueOf(R.id.ready_icon));
        this.A.add(Integer.valueOf(R.id.seat_index));
        this.A.add(Integer.valueOf(R.id.nick_name));
        this.A.add(Integer.valueOf(R.id.ll_calculator));
    }

    public CircleImageView E() {
        return this.g.getCircleImageView();
    }

    public float F() {
        return this.h;
    }

    protected View G() {
        return this.itemView;
    }

    public YYPlaceHolderView I() {
        return this.u;
    }

    protected int J(SeatItem r1) {
        if (r1.mCalculatorData.k() == false) goto L5;
        float r2 = 96.0f;
    L7:
        return w0.d(r2);
    L5:
        r2 = 76.0f;
        goto L7
    }

    @Nullable
    protected String K() {
        com.yy.hiyo.channel.component.seat.bean.c r0 = this.C;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.a();
    }

    protected boolean N() {
        if (getData().index == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void T() {
        if (getData() != null) goto L5;
    L10:
        boolean r0 = true;
    L11:
        if (r0 == true) goto L14;
        t0(getData());
        return;
    L14:
        return;
    L5:
        if (getData().hasUser() == true) goto L10;
        if (getData().isLocked() == true) goto L10;
        r0 = false;
        goto L11
    }

    public void U(int r2, String r3) {
        SeatAnimationManager r0 = this.y;
        if (r0 == null) goto L6;
        r0.D(r2, r3);
        return;
    }

    protected void V() {
        this.d.setMaxWidth(w0.n(56.0f));
    }

    protected void W() {
        this.f.setTextSize(12.0f);
    }

    /* JADX WARN: Type inference failed for: r0v53, types: [com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.yy.hiyo.mvp.base.h] */
    public void X(T r9) {
        super.setData(r9);
        if (this.r != null) goto L10;
        if (com.yy.hiyo.channel.base.bean.l.b.g() == false) goto L7;
        com.yy.hiyo.channel.cbase.tools.c r0 = new com.yy.hiyo.channel.component.seat.widget.b(this.b, this.t);
    L8:
        this.r = r0;
        goto L10
    L7:
        r0 = ((IRevenueToolsModulePresenter) this.b.getPresenter(IRevenueToolsModulePresenter.class)).Ff(this.t);
    L10:
        if (this.s != null) goto L13;
        this.s = ((IPlayToolsManager) this.b.getPresenter(IPlayToolsManager.class)).lf(this.u);
    L13:
        if (com.yy.base.g.f == false) goto L16;
        com.yy.base.logger.m.o();
    L16:
        if (r.e(this.q) == false) goto L18;
    L21:
        boolean r1 = true;
    L22:
        this.q = r9.userInfo.avatar;
        SeatAnimationManager r3 = this.y;
        if (r3 == null) goto L26;
        r3.r(r9.uid, r9.index);
    L26:
        if (com.yy.base.g.f == true) goto L28;
    L34:
        HatView r4 = this.v;
        if (r4 == null) goto L37;
        r4.W(r9.uid);
    L37:
        CpSeatData r5 = this.F;
        if (r5 == null) goto L40;
        com.yy.base.event.kvo.a.a(r5, this, "onSeatIndexBgUpdate");
    L40:
        this.l.setData(this.b.getChannel().A3().C3(r9.uid));
        SeatSpeakWaveBean r6 = this.l.getData();
        if (r6 == null) goto L47;
        UserInfoKS r7 = r9.userInfo;
        if (r7 == null) goto L45;
        int r8 = r7.sex;
    L46:
        r6.setSex(r8);
        goto L47
    L45:
        r8 = 0;
    L47:
        this.g.setSvgaImageViewVisible(false);
        if (r9.hasUser() == false) goto L66;
        if (r1 == true) goto L53;
        if (p1.k(String.valueOf(this.g.getTag(R.id.avatar)), this.q) == false) goto L53;
    L57:
        com.yy.weight.press.c.c(this.g.getCircleImageView(), 1.0f);
        y0(this.f);
        if (N() == false) goto L60;
        r0(r9);
    L65:
        x0();
        this.d.setVisibility(0);
        a0(r9.userInfo.nick, r9.nobleColor.f());
        SeatPresenter r2 = (SeatPresenter) this.b.getPresenter(SeatPresenter.class);
        r9.nickNameColor.o(this.D);
        r9.nickNameColor.j(r2.getMvpContext().G2(), this.D);
        r9.nobleColor.o(this.E);
        r9.nobleColor.j(r2.getMvpContext().G2(), this.E);
        u0(r9);
        long r10 = r9.uid;
    L74:
        m0(r10);
        M(r9);
        if (this.r == null) goto L81;
        com.yy.hiyo.channel.cbase.context.c r11 = this.b;
        if (r11 == null) goto L79;
        boolean r12 = r11.getChannel().Q2().Xb();
        this.r.setHatOpen(r12);
    L80:
        this.r.c(r9);
    L82:
        com.yy.hiyo.channel.cbase.plugintools.b r13 = this.s;
        if (r13 == null) goto L85;
        r13.c(r9);
    L85:
        Object r14 = r9.payLoad;
        if (r14 == null) goto L89;
        w0(r14);
    L89:
        if (r9.isSpeaking == false) goto L91;
        j0();
    L92:
        if (r12 == false) goto L94;
    L95:
        if (r12 == true) goto L97;
        return;
    L97:
        if (r9.mCalculatorData.j() == false) goto L103;
    L98:
        r9.mCalculatorData.u(false);
        r9.mCalculatorData.q(false);
        SVGAImageView r15 = this.p;
        if (r15 == null) goto L104;
        DyResLoader.a.m(r15, x2.c, true);
        return;
    L104:
        return;
    L103:
        return;
    L94:
        if (r9.mCalculatorData.l() == true) goto L98;
    L91:
        l0();
        goto L92
    L79:
        r12 = false;
        goto L80
    L81:
        r12 = false;
        goto L82
    L60:
        this.g.setLeaveViewVisibility(false);
        CircleImageView r16 = this.g.getCircleImageView();
        if (r9.isSpeaking == false) goto L63;
        int r17 = f941J;
    L64:
        r16.setBorderColor(r17);
        s0();
        goto L65
    L63:
        r17 = 0;
    L53:
        if (r9.userInfo.sex != ESexType.ESTFemale.getValue()) goto L55;
        int r18 = R.drawable.icon_avatar_default_female;
    L56:
        Y(r9.uid);
        com.yy.base.imageloader.g.s0(this.g.getCircleImageView(), r9.userInfo.avatar + G).q(x0.e(r18)).h(r18).v(new b(this)).m();
        goto L57
    L55:
        r18 = R.drawable.icon_avatar_default_male;
        goto L56
    L66:
        this.d.setTextColor(-1);
        n0("");
        this.g.setLeaveViewVisibility(false);
        this.g.getCircleImageView().setBorderColor(0);
        t0(r9);
        com.yy.weight.press.c.c(this.g, 0.2f);
        StrokeTextView r19 = this.d;
        if (N() == false) goto L69;
        int r20 = 0;
    L70:
        r19.setVisibility(r20);
        if (N() == false) goto L73;
        this.d.setNeedStroke(false);
        a0(x0.k(R.string.short_tips_channel_host), r9.nobleColor.f());
    L73:
        this.c.setVisibility(8);
        this.i.setVisibility(8);
        s0();
        r10 = -1;
        goto L74
    L69:
        r20 = 8;
        goto L70
    L28:
        if (r9.uid <= 0) goto L34;
        if (r9.hasUser() == true) goto L34;
        throw new RuntimeException("SeatItemHolder user data error data:" + r9);
    L18:
        if (p1.m(this.q, r9.userInfo.avatar) == false) goto L21;
        r1 = false;
        goto L22
    }

    protected void Y(long r3) {
        ((t) ServiceManagerProxy.d().U(t.class)).at(r3, new c(this, r3));
    }

    public void c0(com.yy.hiyo.channel.component.seat.k.a r2) {
        this.j = r2;
        com.yy.hiyo.channel.cbase.tools.c r0 = this.r;
        if (r0 == null) goto L6;
        r0.setOnSeatItemListener(r2);
        return;
    }

    public void d0(String r2) {
        this.k = r2;
        com.yy.hiyo.channel.cbase.tools.c r0 = this.r;
        if (r0 == null) goto L6;
        r0.setRoomId(r2);
        return;
    }

    public void destroy() {
        m r0 = this.w;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        com.yy.hiyo.channel.cbase.tools.c r1 = this.r;
        if (r1 == null) goto L8;
        r1.setOnSeatItemListener(null);
        this.r.destroy();
        this.r = null;
    L8:
        com.yy.hiyo.channel.cbase.plugintools.b r2 = this.s;
        if (r2 == null) goto L11;
        r2.destroy();
        this.s = null;
    L11:
        com.yy.appbase.degrade.b<Boolean> r3 = this.x;
        if (r3 == null) goto L14;
        r3.destroy();
        this.x = null;
    L14:
        SeatAnimationManager r4 = this.y;
        if (r4 == null) goto L17;
        r4.s();
        this.y = null;
    L17:
        SeatSpeakWaveContainer r5 = this.l;
        if (r5 == null) goto L21;
        r5.destroy();
        return;
    }

    protected void e0(String r2) {
        YYTextView r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setText(r2);
    }

    protected void f0(boolean r2) {
        YYTextView r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 4;
        goto L8
    }

    public void g0(com.yy.hiyo.channel.component.seat.bean.c r1) {
        this.C = r1;
    }

    public void i0() {
        DyResLoader.a.c(x2.k, new d(this));
    }

    public void j0() {
        com.yy.base.logger.m.o();
        if (isViewHide() == false) goto L5;
    L13:
        CircleImageView r0 = this.g.getCircleImageView();
        if (N() == false) goto L16;
        int r1 = K;
    L17:
        r0.setBorderColor(r1);
        return;
    L16:
        r1 = f941J;
        goto L17
    L5:
        if (getData().userInfo == null) goto L13;
        if (getData().userInfo.uid <= 0) goto L13;
        WaveView r2 = this.l.getWaveView();
        if (N() == false) goto L11;
        int r3 = K;
    L12:
        r2.setColor(r3);
        this.l.B8();
        goto L13
    L11:
        r3 = f941J;
        goto L12
    }

    public void l0() {
        if (com.yy.base.logger.m.o() == true) goto L5;
        getData();
    L5:
        SeatSpeakWaveContainer r0 = this.l;
        if (getData() != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        r0.p9(r1);
        return;
    L8:
        if (getData().hasUser() == false) goto L10;
        r1 = true;
        goto L11
    }

    public void m0(long r4) {
        if (r4 > 0) goto L6;
        this.B.setVisibility(8);
        V();
        return;
    L6:
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r4, new e(this));
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onMyHeadFrameTypeUpdate(com.yy.base.event.kvo.b r6) {
        if (getData() != null) goto L6;
        return;
    L6:
        if (getData().uid == com.yy.appbase.account.b.n()) goto L9;
        return;
    L9:
        if (this.g == null) goto L20;
        com.yy.base.featurelog.d.b("FTHeadFrame", "SeatItemHolder onMyHeadFrameTypeUpdate:%s", new Object[]{Integer.valueOf((int) ((HeadFrameType) r6.t()).headFrameType)});
        t.a r7 = ((t) ServiceManagerProxy.d().U(t.class)).W3((int) ((HeadFrameType) r6.t()).headFrameType);
        if (r7 != null) goto L13;
    L17:
        String r8 = "";
    L18:
        n0(r8);
        return;
    L13:
        if (p1.G(r7.a) == false) goto L17;
        if (r7.b == true) goto L17;
        r8 = r7.a;
        goto L18
    }

    @KvoMethodAnnotation(name = "kvo_cp_seat_index", sourceClass = CpSeatData.class)
    public void onSeatIndexBgUpdate(com.yy.base.event.kvo.b r1) {
        if (getData() != null) goto L5;
        return;
    L5:
        if (getData().hasUser() == false) goto L9;
        s0();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.base.logger.m.o();
        HatView r0 = this.v;
        if (r0 == null) goto L5;
        r0.X();
    L5:
        this.l.Y();
        HeadFrameType r1 = this.o;
        if (r1 == null) goto L8;
        com.yy.base.event.kvo.a.h(r1, this, "onMyHeadFrameTypeUpdate");
    L8:
        com.yy.hiyo.channel.cbase.plugintools.b r2 = this.s;
        if (r2 == null) goto L11;
        r2.destroy();
        this.s = null;
    L11:
        CpSeatData r3 = this.F;
        if (r3 == null) goto L15;
        com.yy.base.event.kvo.a.h(r3, this, "onSeatIndexBgUpdate");
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        X((SeatItem) r1);
    }

    protected void t0(SeatItem r4) {
        this.g.setSvgaImageViewVisible(false);
        if (r4.isLocked() == false) goto L6;
        ImageData.Builder<Drawable> r5 = com.yy.base.imageloader.g.s0(this.g.getCircleImageView(), "").p(R.drawable.bg_seat_lock);
    L5:
        r5.m();
        return;
    L6:
        String r6 = K();
        if (TextUtils.isEmpty(r6) == false) goto L9;
    L15:
        ImageData.c r7 = com.yy.base.imageloader.g.s0(this.g.getCircleImageView(), r6);
    L16:
        r5 = r7.p(R.drawable.room_seat_add);
        goto L5
    L9:
        if (o.n(r6) == true) goto L15;
        if (r6.endsWith(".svga") == false) goto L14;
        com.yy.base.imageloader.g.s0(this.g.getCircleImageView(), "").m();
        this.g.setSvgaImageViewVisible(true);
        com.yy.framework.core.ui.svga.i.m(this.g.getSvgaImageView(), r6, true);
        return;
    L14:
        r7 = com.yy.base.imageloader.g.s0(this.g.getCircleImageView(), "");
        goto L16
    }

    protected void v0() {
        this.d.setMaxWidth(w0.n(40.0f));
    }

    protected void x0() {
        if (getData().isGameReady() == false) goto L5;
        this.i.setVisibility(0);
        this.i.setImageResource(R.drawable.icon_seat_ready);
        return;
    L5:
        this.i.setVisibility(8);
    }

    protected void y0(YYTextView r2) {
        ViewGroup.LayoutParams r3 = this.f.getLayoutParams();
        int r0 = L;
        r3.width = r0;
        this.f.getLayoutParams().height = r0;
    }
}
