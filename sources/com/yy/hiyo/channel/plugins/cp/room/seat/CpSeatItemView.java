package com.yy.hiyo.channel.plugins.cp.room.seat;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.lifecycle.u;
import com.bumptech.glide.load.DataSource;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.channel.base.bean.speakwave.SeatSpeakWaveBean;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.cbase.widget.seat.speakwave.SeatSpeakWaveContainer;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.component.hat.HatView;
import com.yy.hiyo.channel.component.seat.SeatAnimationManager;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.SeatMenuPresenter;
import com.yy.hiyo.channel.component.seat.holder.m;
import com.yy.hiyo.channel.component.seat.k;
import com.yy.hiyo.channel.component.seat.widget.StrokeTextView;
import com.yy.hiyo.channel.databinding.y5;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class CpSeatItemView extends YYConstraintLayout {

    @Nullable
    private String A;

    @Nullable
    private com.yy.hiyo.channel.cbase.tools.c B;

    @Nullable
    private com.yy.hiyo.channel.cbase.plugintools.b C;

    @Nullable
    private YYPlaceHolderView D;

    @Nullable
    private HatView E;

    @Nullable
    private m F;

    @Nullable
    private com.yy.appbase.degrade.b<Boolean> G;

    @Nullable
    private SeatAnimationManager H;

    @NotNull
    private Set<Integer> I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private Set<Integer> f954J;

    @Nullable
    private HagoOfficialLabel K;

    @NotNull
    private final com.yy.base.event.kvo.helper.a L;

    @Nullable
    private SeatItem M;

    @NotNull
    private final y5 N;

    @NotNull
    private final u<String> O;

    @NotNull
    private final u<com.yy.hiyo.wallet.base.privilege.bean.b> P;

    @Nullable
    private CpSeatData Q;
    private final String d;

    @Nullable
    private com.yy.hiyo.channel.cbase.context.c<?> f;

    @NotNull
    private final String g;
    private final int h;
    private final int i;

    @ColorInt
    private final int j;

    @ColorInt
    private final int k;
    private final int l;

    @Nullable
    private RecycleImageView m;

    @Nullable
    private StrokeTextView n;

    @Nullable
    private YYTextView o;

    @Nullable
    private HeadFrameImageView p;
    private float q;

    @Nullable
    private RecycleImageView r;

    @Nullable
    private k.a s;

    @Nullable
    private String t;

    @Nullable
    private SeatSpeakWaveContainer u;

    @Nullable
    private SVGAImageView v;
    private final int w;
    private final int x;

    @Nullable
    private HeadFrameType y;

    @Nullable
    private SVGAImageView z;

    public static final class a extends com.yy.appbase.degrade.d<Boolean> {
        final /* synthetic */ CpSeatItemView a;

        a(CpSeatItemView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void a() {
            if (CpSeatItemView.B3(this.a) == false) goto L6;
            HeadFrameImageView r0 = this.a.getMAvatar();
            Intrinsics.e(r0);
            r0.getFrameSvga().H(-1.0d, false);
            HeadFrameImageView r1 = this.a.getMAvatar();
            Intrinsics.e(r1);
            r1.getFrameSvga().A();
            return;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void b() {
            if (CpSeatItemView.B3(this.a) == false) goto L6;
            HeadFrameImageView r0 = this.a.getMAvatar();
            Intrinsics.e(r0);
            r0.getFrameSvga().H(0.5d, false);
            return;
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            h(((Boolean) r1).booleanValue());
        }

        public void h(boolean r1) {
        }
    }

    public static final class b implements com.yy.base.imageloader.g.f {
        final /* synthetic */ CpSeatItemView a;

        b(CpSeatItemView r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            HeadFrameImageView r4 = this.a.getMAvatar();
            Intrinsics.e(r4);
            r4.setTag(R.id.avatar, CpSeatItemView.w3(this.a));
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            HeadFrameImageView r4 = this.a.getMAvatar();
            Intrinsics.e(r4);
            r4.setTag(R.id.avatar, "");
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public static final class c implements j0 {
        private long a;
        final /* synthetic */ CpSeatItemView b;

        c(long r1, CpSeatItemView r3) {
            this.b = r3;
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@NotNull List<Integer> r6) {
            Intrinsics.checkNotNullParameter(r6, "list");
            if (r6.size() != 0) goto L7;
            com.yy.base.featurelog.d.b("FTHeadFrame", "SeatItemHolder getSingleHeadFrame list size 0", new Object[0]);
            return;
        L7:
            if (this.b.getMAvatar() != null) goto L9;
            return;
        L9:
            if (com.yy.base.g.f == false) goto L11;
            com.yy.base.featurelog.d.b("FTHeadFrame", "SeatItemHolder getSingleHeadFrame uid:%s, headFrame:%s", new Object[]{Long.valueOf(this.a), r6.get(0)});
        L11:
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L16;
            t r1 = (t) r0.U(t.class);
            if (r1 == null) goto L16;
            t.a r7 = r1.W3(r6.get(0).intValue());
        L17:
            if (r7 != null) goto L19;
        L23:
            HeadFrameImageView r8 = this.b.getMAvatar();
            Intrinsics.e(r8);
            r8.setHeadFrame("");
            this.b.C3("");
            return;
        L19:
            if (p1.G(r7.a) == false) goto L23;
            if (r7.b == true) goto L23;
            HeadFrameImageView r2 = this.b.getMAvatar();
            Intrinsics.e(r2);
            r2.Fc(r7.a, 0.9f);
            this.b.C3(r7.a);
            return;
        L16:
            r7 = null;
            goto L17
        }
    }

    public static final class d implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ CpSeatItemView a;

        d(CpSeatItemView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "filePath");
            if (CpSeatItemView.y3(this.a) == null) goto L6;
            SVGAImageView r0 = CpSeatItemView.y3(this.a);
            Intrinsics.e(r0);
            r0.setLoops(1);
            i.m(CpSeatItemView.y3(this.a), r3, true);
            d1.u("key_show_goden_beans_svga", true);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }
    }

    public static final class e implements com.yy.appbase.service.callback.d {
        final /* synthetic */ CpSeatItemView a;

        e(CpSeatItemView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            if (r2 == false) goto L4;
            HagoOfficialLabel r3 = CpSeatItemView.z3(this.a);
            Intrinsics.e(r3);
            r3.setVisibility(0);
            this.a.p4();
            return;
        L4:
            HagoOfficialLabel r4 = CpSeatItemView.z3(this.a);
            Intrinsics.e(r4);
            r4.setVisibility(8);
            this.a.V3();
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            HagoOfficialLabel r0 = CpSeatItemView.z3(this.a);
            Intrinsics.e(r0);
            r0.setVisibility(8);
            this.a.V3();
        }
    }

    public CpSeatItemView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        this.d = x1.s(75);
        this.g = "FTVoiceRoomSeat_SeatItemHolder";
        this.h = Color.parseColor("#cccccc");
        this.i = Color.parseColor("#ffc102");
        this.j = Color.parseColor("#28d5a5");
        this.k = Color.parseColor("#ffc102");
        this.l = w0.d(15.0f);
        this.w = 1;
        this.x = 1;
        this.I = new HashSet();
        this.f954J = new HashSet();
        this.L = new com.yy.base.event.kvo.helper.a(this);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        y5 r7 = y5.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Voi…mChannelBinding::inflate)");
        this.N = r7;
        this.O = new com.yy.hiyo.channel.plugins.cp.room.seat.a(this);
        this.P = new com.yy.hiyo.channel.plugins.cp.room.seat.b(this);
        M3();
        D3();
        setClipChildren(false);
        setClipToPadding(false);
        this.H = new SeatAnimationManager(this, this.I, this.f954J);
        SeatSpeakWaveContainer r8 = this.u;
        Intrinsics.e(r8);
        r8.getWaveView().setDuration(2000);
        SeatSpeakWaveContainer r9 = this.u;
        Intrinsics.e(r9);
        r9.getWaveView().setStyle(Paint.Style.FILL);
        SeatSpeakWaveContainer r10 = this.u;
        Intrinsics.e(r10);
        r10.getWaveView().setMaxRadiusRate(1.4f);
        SeatSpeakWaveContainer r11 = this.u;
        Intrinsics.e(r11);
        r11.getWaveView().setInterpolator(new androidx.interpolator.view.animation.c());
        SeatSpeakWaveContainer r12 = this.u;
        Intrinsics.e(r12);
        r12.getWaveView().setInitialRadius(x0.d(R.dimen.seat_item_size) / 2);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r13 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r7 = y5.c(r13, this, true);
        goto L7
    }

    public static final /* synthetic */ boolean B3(CpSeatItemView r0) {
        return r0.c4();
    }

    private final com.yy.framework.core.ui.gradienttextview.a H3(com.yy.hiyo.wallet.base.privilege.bean.b r5) {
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

    private final void K3() {
        if (this.G == null) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class) == null) goto L9;
        this.G = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("seat", new a(this));
        return;
    }

    private final void L3(SeatItem r2) {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        r0.height = J3(r2);
    }

    private final void M3() {
        y5 r0 = this.N;
        this.u = r0.p;
        this.D = r0.j;
        this.E = r0.g;
        HeadFrameImageView r1 = r0.b;
        this.p = r1;
        this.o = r0.o;
        this.n = r0.l;
        this.K = r0.f;
        this.m = r0.k;
        this.r = r0.n;
        this.v = r0.d;
        this.z = r0.i;
        Intrinsics.e(r1);
        r1.setOnClickListener(new com.yy.hiyo.channel.plugins.cp.room.seat.c(this));
        HeadFrameImageView r2 = this.p;
        Intrinsics.e(r2);
        r2.setOnLongClickListener(new com.yy.hiyo.channel.plugins.cp.room.seat.d(this));
        this.Q = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq().getCpSeatData();
        HeadFrameType r3 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0();
        this.y = r3;
        this.L.d(r3);
        K3();
    }

    private static final void N3(final CpSeatItemView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l(r3.g, "item on click %s", new Object[]{r3.getData()});
        SeatItem r5 = r3.getData();
        Intrinsics.e(r5);
        if (r5.hasUser() == false) goto L5;
        k.a r6 = r3.s;
        Intrinsics.e(r6);
        r6.a1(r3.getData());
        return;
    L5:
        com.yy.hiyo.channel.cbase.context.c<?> r7 = r3.f;
        Intrinsics.e(r7);
        ((SeatPresenter) r7.getPresenter(SeatPresenter.class)).Gf(com.yy.hiyo.mvp.base.callback.c.d(r3.f, new com.yy.hiyo.channel.plugins.cp.room.seat.e(r3)));
    }

    private static final void O3(CpSeatItemView r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(Boolean.TRUE, Boolean.valueOf(r2)) == false) goto L5;
        r1.X3();
        SeatTrack.INSTANCE.hostBlankClick(r1.t);
        return;
    L5:
        SeatItem r3 = r1.getData();
        Intrinsics.e(r3);
        if (r3.isLocked() == true) goto L8;
        k.a r4 = r1.s;
        Intrinsics.e(r4);
        SeatItem r5 = r1.getData();
        Intrinsics.e(r5);
        r4.a9(r5.index, null);
        return;
    L8:
        Context r6 = r1.getContext();
        SeatItem r7 = r1.getData();
        Intrinsics.e(r7);
        if (r7.index != 1) goto L11;
        int r8 = R.string.tips_seat_locked_sub_group;
    L12:
        ToastUtils.l(r6, r8);
        return;
    L11:
        r8 = R.string.tips_room_bean_locked;
        goto L12
    }

    private static final boolean P3(CpSeatItemView r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        SeatItem r6 = r4.getData();
        Intrinsics.e(r6);
        if (r6.hasUser() == false) goto L11;
        SeatItem r7 = r4.getData();
        Intrinsics.e(r7);
        if (r7.index > 4) goto L7;
        BubbleStyle.ArrowDirection r8 = BubbleStyle.ArrowDirection.Down;
    L8:
        com.yy.hiyo.channel.cbase.context.c<?> r0 = r4.f;
        Intrinsics.e(r0);
        IRevenueToolsModulePresenter r1 = (IRevenueToolsModulePresenter) r0.getPresenter(IRevenueToolsModulePresenter.class);
        HeadFrameImageView r2 = r4.p;
        Intrinsics.e(r2);
        SeatItem r9 = r4.getData();
        Intrinsics.e(r9);
        r1.Mf(r2, r9.uid, r8);
        return true;
    L7:
        r8 = BubbleStyle.ArrowDirection.Up;
        goto L8
    L11:
        return true;
    }

    private final boolean Q3() {
        SeatItem r0 = getData();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.index != 1) goto L7;
        return true;
    }

    private static final void R3(CpSeatItemView r1, com.yy.hiyo.wallet.base.privilege.bean.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "nobleColorConfig");
        r1.setNickColor(r2);
    }

    private static final void S3(CpSeatItemView r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (p1.G(r2) == false) goto L8;
        StrokeTextView r3 = r1.n;
        if (r3 == null) goto L9;
        Intrinsics.e(r3);
        r3.setTextColor(com.yy.base.utils.i.e(r2));
        return;
    L9:
        return;
    }

    private final void W3(String r2, com.yy.hiyo.wallet.base.privilege.bean.b r3) {
        StrokeTextView r0 = this.n;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        r0.setText(r2);
        setNickColor(r3);
        return;
    }

    private final void X3() {
        com.yy.hiyo.channel.cbase.context.c<?> r0 = this.f;
        Intrinsics.e(r0);
        SeatMenuPresenter r1 = (SeatMenuPresenter) r0.getPresenter(SeatMenuPresenter.class);
        YYTextView r2 = this.o;
        Intrinsics.e(r2);
        m r3 = new m(r2.getContext());
        r3.xc(this.o, r1);
        r1.nf(getData());
        this.F = r3;
    }

    private final boolean c4() {
        if (ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class) != null) goto L5;
        return false;
    L5:
        SceneOptConfigItem r0 = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).PA("seat");
        if (r0 != null) goto L8;
        return false;
    L8:
        return r0.unconventionalSwitchOn;
    }

    private final void f4(String r2, float r3) {
        HeadFrameImageView r0 = this.p;
        Intrinsics.e(r0);
        if (r0 == null) goto L5;
        r0.Fc(r2, r3);
    L6:
        C3(r2);
        return;
    L5:
        r2 = "";
        r0.setHeadFrame("");
        goto L6
    }

    private final void i4(SeatItem r5) {
        HeadFrameImageView r0 = this.p;
        Intrinsics.e(r0);
        r0.setLeaveViewVisibility(false);
        HeadFrameImageView r1 = this.p;
        Intrinsics.e(r1);
        r1.getCircleImageView().setBorderColor(this.i);
        Intrinsics.e(r5);
        int r6 = r5.roleType;
        boolean r2 = true;
        if (r6 != 15) goto L15;
        YYTextView r7 = this.o;
        Intrinsics.e(r7);
        SeatItem r3 = getData();
        if (r3 != null) goto L7;
    L9:
        r2 = false;
    L10:
        if (r2 == false) goto L12;
        int r4 = 0;
    L13:
        r7.setVisibility(r4);
        YYTextView r8 = this.o;
        Intrinsics.e(r8);
        int r9 = R.drawable.icon_seat_host;
    L17:
        r8.setBackgroundResource(r9);
        YYTextView r10 = this.o;
        Intrinsics.e(r10);
        if (r10.getVisibility() != 4) goto L31;
        YYTextView r11 = this.o;
        Intrinsics.e(r11);
        r11.getLayoutParams().width = -2;
        YYTextView r12 = this.o;
        Intrinsics.e(r12);
        r12.getLayoutParams().height = -2;
        YYTextView r13 = this.o;
        Intrinsics.e(r13);
        r13.setBackgroundResource(0);
    L32:
        YYTextView r14 = this.o;
        Intrinsics.e(r14);
        r14.setText(null);
        return;
    L31:
        v4(this.o);
        goto L32
    L12:
        r4 = 4;
        goto L13
    L7:
        if (r3.hasUser() != true) goto L9;
    L15:
        if (r6 != 10) goto L18;
        YYTextView r15 = this.o;
        Intrinsics.e(r15);
        r15.setVisibility(0);
        r8 = this.o;
        Intrinsics.e(r8);
        r9 = R.drawable.icon_seat_administorter;
        goto L17
    L18:
        YYTextView r16 = this.o;
        Intrinsics.e(r16);
        SeatItem r17 = getData();
        if (r17 != null) goto L21;
    L23:
        r2 = false;
    L24:
        if (r2 == false) goto L26;
        int r18 = 0;
    L27:
        r16.setVisibility(r18);
        r8 = this.o;
        Intrinsics.e(r8);
        r9 = R.drawable.icon_room_host;
        goto L17
    L26:
        r18 = 4;
        goto L27
    L21:
        if (r17.hasUser() != true) goto L23;
        goto L23
    }

    private final void j4(SeatItem r5) {
        if (r5 != null) goto L4;
    L17:
        i4(r5);
        return;
    L4:
        if (r5.hasUser() == false) goto L17;
        CpSeatData r0 = this.Q;
        if (r0 == null) goto L17;
        Intrinsics.e(r0);
        if (r0.getCpSeatIndex().containsKey(Long.valueOf(r5.uid)) == false) goto L17;
        if (r5.userInfo.sex != ESexType.ESTFemale.getValue()) goto L12;
        int r1 = R.drawable.icon_cp_owner_female;
    L13:
        YYTextView r2 = this.o;
        Intrinsics.e(r2);
        r2.setVisibility(0);
        CpSeatData r3 = this.Q;
        Intrinsics.e(r3);
        Boolean r4 = r3.getCpSeatIndex().get(Long.valueOf(r5.uid));
        Intrinsics.e(r4);
        if (r4.booleanValue() == false) goto L16;
        i4(r5);
        SeatAnimationManager r6 = this.H;
        Intrinsics.e(r6);
        YYTextView r7 = this.o;
        Intrinsics.e(r7);
        r6.N(r7, r1);
        CpSeatData r8 = this.Q;
        Intrinsics.e(r8);
        r8.getCpSeatIndex().put(Long.valueOf(r5.uid), Boolean.FALSE);
        return;
    L16:
        YYTextView r9 = this.o;
        Intrinsics.e(r9);
        r9.setBackgroundResource(r1);
        return;
    L12:
        r1 = R.drawable.icon_cp_owner_male;
        goto L13
    }

    private final void l4() {
        SeatItem r0 = getData();
        if (Q3() == false) goto L5;
        j4(r0);
        return;
    L5:
        YYTextView r1 = this.o;
        Intrinsics.e(r1);
        r1.setVisibility(0);
        if (r0 != null) goto L8;
    L10:
        boolean r3 = false;
    L11:
        if (r3 == false) goto L25;
        YYTextView r2 = this.o;
        Intrinsics.e(r2);
        r2.setTextSize(10.0f);
        YYTextView r4 = this.o;
        Intrinsics.e(r4);
        r4.setText(String.valueOf(r0.index));
        CpSeatData r5 = this.Q;
        if (r5 == null) goto L24;
        Intrinsics.e(r5);
        if (r5.getCpSeatIndex().containsKey(Long.valueOf(r0.uid)) == false) goto L24;
        if (r0.userInfo.sex != ESexType.ESTFemale.getValue()) goto L19;
        int r6 = R.drawable.icon_cp_female;
    L20:
        CpSeatData r7 = this.Q;
        Intrinsics.e(r7);
        Boolean r8 = r7.getCpSeatIndex().get(Long.valueOf(r0.uid));
        Intrinsics.e(r8);
        if (r8.booleanValue() == false) goto L23;
        setIndex(r0);
        SeatAnimationManager r9 = this.H;
        Intrinsics.e(r9);
        YYTextView r10 = this.o;
        Intrinsics.e(r10);
        r9.N(r10, r6);
        CpSeatData r11 = this.Q;
        Intrinsics.e(r11);
        r11.getCpSeatIndex().put(Long.valueOf(r0.uid), Boolean.FALSE);
        return;
    L23:
        YYTextView r12 = this.o;
        Intrinsics.e(r12);
        r12.setBackgroundResource(r6);
        return;
    L19:
        r6 = R.drawable.icon_cp_male;
    L24:
        setIndex(r0);
        return;
    L25:
        YYTextView r13 = this.o;
        Intrinsics.e(r13);
        r13.setTextSize(12.0f);
        YYTextView r14 = this.o;
        Intrinsics.e(r14);
        r14.getLayoutParams().width = -2;
        YYTextView r15 = this.o;
        Intrinsics.e(r15);
        r15.getLayoutParams().height = -2;
        YYTextView r16 = this.o;
        Intrinsics.e(r16);
        r16.setBackgroundResource(0);
        YYTextView r17 = this.o;
        Intrinsics.e(r17);
        com.yy.hiyo.channel.cbase.context.c<?> r18 = this.f;
        if (r18 == null) goto L34;
        e0 r19 = r18.getChannel();
        if (r19 == null) goto L34;
        com.yy.hiyo.channel.base.service.d1 r20 = r19.t3();
        if (r20 == null) goto L34;
        if (r20.O(com.yy.appbase.account.b.n()) != true) goto L34;
        boolean r21 = true;
    L35:
        if (r21 == true) goto L64;
        com.yy.hiyo.channel.cbase.context.c<?> r22 = this.f;
        if (r22 == null) goto L45;
        e0 r23 = r22.getChannel();
        if (r23 == null) goto L45;
        com.yy.hiyo.channel.base.service.d1 r24 = r23.t3();
        if (r24 == null) goto L45;
        if (r24.N() != true) goto L45;
        boolean r25 = true;
    L46:
        if (r25 == true) goto L64;
        com.yy.hiyo.channel.cbase.context.c<?> r26 = this.f;
        if (r26 == null) goto L56;
        e0 r27 = r26.getChannel();
        if (r27 == null) goto L56;
        com.yy.hiyo.channel.base.service.d1 r28 = r27.t3();
        if (r28 == null) goto L56;
        if (r28.J() != true) goto L56;
        boolean r29 = true;
    L57:
        if (r29 == true) goto L64;
        Object[] r30 = new Object[1];
        if (r0 == null) goto L62;
        Integer r31 = Integer.valueOf(r0.index);
    L63:
        r30[0] = r31;
        String r32 = x0.l(R.string.short_tips_seat_index, r30);
    L65:
        r17.setText(r32);
        return;
    L62:
        r31 = null;
    L56:
        r29 = false;
    L45:
        r25 = false;
    L64:
        r32 = x0.k(R.string.short_tips_invite_seat);
    L34:
        r21 = false;
        goto L35
    L8:
        if (r0.hasUser() != true) goto L10;
        r3 = true;
        goto L11
    }

    private final void o4(SeatItem r3) {
        if (r3.isMicForbidden() == false) goto L6;
        RecycleImageView r4 = this.m;
        Intrinsics.e(r4);
        r4.setVisibility(0);
        RecycleImageView r5 = this.m;
        Intrinsics.e(r5);
        r5.setImageResource(R.drawable.icon_voiceforbid);
        return;
    L6:
        if (r3.isMicOpen() == true) goto L8;
        RecycleImageView r6 = this.m;
        Intrinsics.e(r6);
        r6.setImageResource(R.drawable.icon_voiceoff);
        RecycleImageView r7 = this.m;
        Intrinsics.e(r7);
        r7.setVisibility(0);
        return;
    L8:
        RecycleImageView r8 = this.m;
        Intrinsics.e(r8);
        r8.setVisibility(8);
    }

    public static /* synthetic */ boolean r3(CpSeatItemView r0, View r1) {
        return P3(r0, r1);
    }

    public static /* synthetic */ void s3(CpSeatItemView r0, View r1) {
        N3(r0, r1);
    }

    private final void setHeadFrame(long r3) {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((t) r0.U(t.class)).at(r3, new c(r3, this));
    }

    private final void setIndex(SeatItem r3) {
        YYTextView r0 = this.o;
        Intrinsics.e(r0);
        r0.setBackgroundResource(R.drawable.room_seat_index);
        YYTextView r1 = this.o;
        Intrinsics.e(r1);
        Drawable r2 = r1.getBackground();
        if (r3.userInfo.sex != ESexType.ESTFemale.getValue()) goto L5;
        int r4 = 0;
    L6:
        r2.setLevel(r4);
        return;
    L5:
        r4 = 1;
        goto L6
    }

    private final void setNickColor(com.yy.hiyo.wallet.base.privilege.bean.b r4) {
        if (this.n == null) goto L9;
        com.yy.hiyo.wallet.base.privilege.service.f r0 = PrivilegeHelper.a.g();
        Intrinsics.e(r0);
        if (r0.x(r4) == false) goto L7;
        StrokeTextView r1 = this.n;
        Intrinsics.e(r1);
        r1.setStrokeWidth(w0.d(1.0f));
        StrokeTextView r2 = this.n;
        Intrinsics.e(r2);
        r2.setStrokeColor(-1);
        StrokeTextView r3 = this.n;
        Intrinsics.e(r3);
        r3.setNeedStroke(true);
        StrokeTextView r5 = this.n;
        Intrinsics.e(r5);
        r5.setGradientColor(H3(r4));
        return;
    L7:
        StrokeTextView r6 = this.n;
        Intrinsics.e(r6);
        r6.setGradientColor(null);
        StrokeTextView r7 = this.n;
        Intrinsics.e(r7);
        r7.setTextColor(-1);
        StrokeTextView r8 = this.n;
        Intrinsics.e(r8);
        r8.setNeedStroke(false);
        return;
    }

    public static /* synthetic */ void t3(CpSeatItemView r0, com.yy.hiyo.wallet.base.privilege.bean.b r1) {
        R3(r0, r1);
    }

    private final void t4(Object r2) {
        if ((r2 instanceof com.yy.hiyo.channel.component.seat.bean.b) == false) goto L5;
        Y3();
    L5:
        SeatItem r3 = getData();
        if (r3 == null) goto L10;
        r3.payLoad = null;
        return;
    }

    public static /* synthetic */ void u3(CpSeatItemView r0, String r1) {
        S3(r0, r1);
    }

    public static /* synthetic */ void v3(CpSeatItemView r0, boolean r1) {
        O3(r0, r1);
    }

    public static final /* synthetic */ String w3(CpSeatItemView r0) {
        return r0.A;
    }

    public static final /* synthetic */ SVGAImageView y3(CpSeatItemView r0) {
        return r0.v;
    }

    public static final /* synthetic */ HagoOfficialLabel z3(CpSeatItemView r0) {
        return r0.K;
    }

    protected final void C3(@Nullable String r1) {
    }

    protected final void D3() {
        this.I.add(Integer.valueOf(R.id.speak_anim));
        this.I.add(Integer.valueOf(R.id.avatar));
        this.I.add(Integer.valueOf(R.id.hat));
        this.I.add(Integer.valueOf(R.id.micIcon));
        this.I.add(Integer.valueOf(R.id.ready_icon));
        this.f954J.add(Integer.valueOf(R.id.seat_index));
        this.f954J.add(Integer.valueOf(R.id.nick_name));
        this.f954J.add(Integer.valueOf(R.id.ll_calculator));
    }

    protected final int J3(@NotNull SeatItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (r2.mCalculatorData.k() == false) goto L5;
        float r3 = 96.0f;
    L7:
        return w0.d(r3);
    L5:
        r3 = 76.0f;
        goto L7
    }

    public final void T3(int r2, @Nullable String r3) {
        SeatAnimationManager r0 = this.H;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        Intrinsics.e(r3);
        r0.D(r2, r3);
        return;
    }

    protected final void V3() {
        StrokeTextView r0 = this.n;
        Intrinsics.e(r0);
        r0.setMaxWidth(w0.n(56.0f));
    }

    public final void Y3() {
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = x2.k;
        Intrinsics.checkNotNullExpressionValue(r1, "gift_golden_bean_guide");
        r0.c(r1, new d(this));
    }

    public final void a4() {
        boolean r1 = false;
        if (com.yy.base.logger.m.o() == true) goto L10;
        String r0 = this.g;
        Object[] r3 = new Object[1];
        SeatItem r4 = getData();
        if (r4 == null) goto L7;
        Integer r5 = Integer.valueOf(r4.index);
    L8:
        r3[0] = r5;
        com.yy.base.logger.m.b(r0, "startSpeakAnim %d", r3);
        goto L10
    L7:
        r5 = null;
    L10:
        if (isAttachToWindow() == true) goto L12;
    L30:
        HeadFrameImageView r2 = this.p;
        Intrinsics.e(r2);
        CircleImageView r6 = r2.getCircleImageView();
        if (Q3() == false) goto L33;
        int r7 = this.k;
    L34:
        r6.setBorderColor(r7);
        return;
    L33:
        r7 = this.j;
        goto L34
    L12:
        if (isWindowInVisible() == true) goto L30;
        if (getVisibility() != 0) goto L16;
        r1 = true;
    L16:
        if (r1 == false) goto L30;
        SeatItem r8 = getData();
        if (r8 == null) goto L22;
        UserInfoKS r9 = r8.userInfo;
        if (r9 == null) goto L22;
        long r10 = r9.uid;
    L24:
        if (r10 <= 0) goto L30;
        SeatSpeakWaveContainer r11 = this.u;
        Intrinsics.e(r11);
        WaveView r12 = r11.getWaveView();
        if (Q3() == false) goto L28;
        int r13 = this.k;
    L29:
        r12.setColor(r13);
        SeatSpeakWaveContainer r14 = this.u;
        Intrinsics.e(r14);
        r14.B8();
        goto L30
    L28:
        r13 = this.j;
    L22:
        r10 = 0;
        goto L24
    }

    public final void d4() {
        boolean r1 = true;
        if (com.yy.base.logger.m.o() == false) goto L5;
    L11:
        SeatSpeakWaveContainer r0 = this.u;
        Intrinsics.e(r0);
        SeatItem r3 = getData();
        if (r3 != null) goto L14;
    L16:
        r1 = false;
    L17:
        r0.p9(r1);
        return;
    L14:
        if (r3.hasUser() != true) goto L16;
    L5:
        if (getData() == null) goto L11;
        String r2 = this.g;
        Object[] r4 = new Object[1];
        SeatItem r5 = getData();
        if (r5 == null) goto L9;
        Integer r6 = Integer.valueOf(r5.index);
    L10:
        r4[0] = r6;
        com.yy.base.logger.m.b(r2, "stopSpeakAnim %d", r4);
        goto L11
    L9:
        r6 = null;
        goto L10
    }

    public final void destroy() {
        m r0 = this.F;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.destroy();
    L5:
        com.yy.hiyo.channel.cbase.tools.c r1 = this.B;
        if (r1 == null) goto L8;
        Intrinsics.e(r1);
        r1.setOnSeatItemListener(null);
        com.yy.hiyo.channel.cbase.tools.c r2 = this.B;
        Intrinsics.e(r2);
        r2.destroy();
        this.B = null;
    L8:
        com.yy.hiyo.channel.cbase.plugintools.b r3 = this.C;
        if (r3 == null) goto L11;
        r3.destroy();
    L11:
        this.C = null;
        com.yy.appbase.degrade.b<Boolean> r4 = this.G;
        if (r4 == null) goto L14;
        Intrinsics.e(r4);
        r4.destroy();
        this.G = null;
    L14:
        SeatAnimationManager r5 = this.H;
        if (r5 == null) goto L18;
        Intrinsics.e(r5);
        r5.s();
        this.H = null;
        return;
    }

    public final void e4(long r4) {
        if (r4 > 0) goto L6;
        HagoOfficialLabel r5 = this.K;
        Intrinsics.e(r5);
        r5.setVisibility(8);
        V3();
        return;
    L6:
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r4, new e(this));
    }

    @Nullable
    public final CircleImageView getAvatar() {
        HeadFrameImageView r0 = this.p;
        Intrinsics.e(r0);
        return r0.getCircleImageView();
    }

    public final float getAvatarRotation() {
        return this.q;
    }

    @Nullable
    public final SeatItem getData() {
        return this.M;
    }

    @NotNull
    protected final Set<Integer> getFirstHalfField() {
        return this.I;
    }

    @Nullable
    public final YYPlaceHolderView getHeadPlaceHolder() {
        return this.N.h;
    }

    @Nullable
    protected final SeatAnimationManager getMAnimationManager() {
        return this.H;
    }

    @Nullable
    public final HeadFrameImageView getMAvatar() {
        return this.p;
    }

    @Nullable
    public final com.yy.hiyo.channel.cbase.context.c<?> getMRoomPageContext() {
        return this.f;
    }

    @NotNull
    protected final Set<Integer> getSecondHalfField() {
        return this.f954J;
    }

    public final long getUid() {
        SeatItem r0 = this.M;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.uid;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected final void n4(@NotNull SeatItem r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        HeadFrameImageView r0 = this.p;
        Intrinsics.e(r0);
        ImageData.c r1 = com.yy.base.imageloader.g.s0(r0.getCircleImageView(), "");
        if (r3.isLocked() == false) goto L5;
        int r4 = R.drawable.bg_seat_lock;
    L6:
        r1.p(r4).m();
        return;
    L5:
        r4 = R.drawable.room_seat_add;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        HatView r0 = this.E;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.X();
    L5:
        SeatSpeakWaveContainer r1 = this.u;
        Intrinsics.e(r1);
        r1.Y();
        com.yy.hiyo.channel.cbase.plugintools.b r2 = this.C;
        if (r2 == null) goto L8;
        r2.destroy();
    L8:
        this.C = null;
        this.L.a();
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public final void onMyHeadFrameTypeUpdate(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "event");
        if (getData() != null) goto L5;
        return;
    L5:
        SeatItem r0 = getData();
        Intrinsics.e(r0);
        if (r0.uid == com.yy.appbase.account.b.n()) goto L9;
        return;
    L9:
        if (this.p == null) goto L19;
        com.yy.base.event.kvo.e r2 = r7.t();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.appbase.kvo.HeadFrameType");
        com.yy.base.featurelog.d.b("FTHeadFrame", "SeatItemHolder onMyHeadFrameTypeUpdate:%s", new Object[]{Integer.valueOf((int) ((HeadFrameType) r2).headFrameType)});
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        t r3 = (t) r1.U(t.class);
        com.yy.base.event.kvo.e r8 = r7.t();
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.appbase.kvo.HeadFrameType");
        t.a r9 = r3.W3((int) ((HeadFrameType) r8).headFrameType);
        if (r9 != null) goto L13;
    L17:
        HeadFrameImageView r10 = this.p;
        Intrinsics.e(r10);
        r10.setHeadFrame("");
        C3("");
        return;
    L13:
        if (p1.G(r9.a) == false) goto L17;
        if (r9.b == true) goto L17;
        f4(r9.a, 0.9f);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_cp_seat_index", sourceClass = CpSeatData.class)
    public final void onSeatIndexBgUpdate(@Nullable com.yy.base.event.kvo.b r1) {
        SeatItem r2 = getData();
        Intrinsics.e(r2);
        if (r2.hasUser() == false) goto L6;
        l4();
        return;
    }

    protected final void p4() {
        StrokeTextView r0 = this.n;
        Intrinsics.e(r0);
        r0.setMaxWidth(w0.n(40.0f));
    }

    public final void setData(@NotNull SeatItem r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        this.M = r9;
        if (this.B != null) goto L6;
        com.yy.hiyo.channel.cbase.context.c<?> r0 = this.f;
        Intrinsics.e(r0);
        IRevenueToolsModulePresenter r1 = (IRevenueToolsModulePresenter) r0.getPresenter(IRevenueToolsModulePresenter.class);
        YYPlaceHolderView r2 = this.D;
        Intrinsics.e(r2);
        com.yy.hiyo.channel.cbase.tools.c r3 = r1.Ff(r2);
        this.B = r3;
        Intrinsics.e(r3);
        r3.setOnSeatItemListener(this.s);
    L6:
        if (this.C != null) goto L9;
        com.yy.hiyo.channel.cbase.context.c<?> r4 = this.f;
        Intrinsics.e(r4);
        this.C = ((IPlayToolsManager) r4.getPresenter(IPlayToolsManager.class)).lf(getHeadPlaceHolder());
    L9:
        if (com.yy.base.g.f == false) goto L12;
        com.yy.base.logger.m.o();
    L12:
        if (r.e(this.A) == false) goto L14;
    L17:
        boolean r5 = true;
    L18:
        this.A = r9.userInfo.avatar;
        if (com.yy.base.g.f == true) goto L21;
    L27:
        HatView r6 = this.E;
        if (r6 == null) goto L30;
        Intrinsics.e(r6);
        r6.W(r9.uid);
    L30:
        CpSeatData r7 = this.Q;
        if (r7 == null) goto L33;
        this.L.d(r7);
    L33:
        SeatAnimationManager r8 = this.H;
        if (r8 == null) goto L37;
        if (r8 == null) goto L37;
        r8.r(r9.uid, r9.index);
    L37:
        SeatSpeakWaveContainer r10 = this.u;
        Intrinsics.e(r10);
        com.yy.hiyo.channel.cbase.context.c<?> r11 = this.f;
        Intrinsics.e(r11);
        r10.setData(r11.getChannel().A3().C3(r9.uid));
        SeatSpeakWaveContainer r12 = this.u;
        Intrinsics.e(r12);
        SeatSpeakWaveBean r13 = r12.getData();
        if (r13 == null) goto L44;
        UserInfoKS r14 = r9.userInfo;
        if (r14 == null) goto L42;
        int r15 = r14.sex;
    L43:
        r13.setSex(r15);
        goto L44
    L42:
        r15 = 0;
    L44:
        String r16 = null;
        if (r9.hasUser() == false) goto L67;
        if (r5 == true) goto L54;
        HeadFrameImageView r17 = this.p;
        Intrinsics.e(r17);
        Object r18 = r17.getTag(R.id.avatar);
        if (r18 == null) goto L50;
        String r19 = r18.toString();
    L52:
        if (p1.k(r19, this.A) == false) goto L54;
    L58:
        HeadFrameImageView r20 = this.p;
        Intrinsics.e(r20);
        com.yy.weight.press.c.c(r20.getCircleImageView(), 1.0f);
        v4(this.o);
        if (Q3() == false) goto L61;
        j4(r9);
    L66:
        u4();
        StrokeTextView r21 = this.n;
        Intrinsics.e(r21);
        r21.setVisibility(0);
        String r22 = r9.userInfo.nick;
        Intrinsics.checkNotNullExpressionValue(r22, "data.userInfo.nick");
        W3(r22, r9.nobleColor.f());
        com.yy.hiyo.channel.cbase.context.c<?> r23 = this.f;
        Intrinsics.e(r23);
        SeatPresenter r24 = (SeatPresenter) r23.getPresenter(SeatPresenter.class);
        r9.nickNameColor.o(this.O);
        r9.nickNameColor.j(((com.yy.hiyo.channel.cbase.context.c) r24.getMvpContext()).G2(), this.O);
        r9.nobleColor.o(this.P);
        r9.nobleColor.j(((com.yy.hiyo.channel.cbase.context.c) r24.getMvpContext()).G2(), this.P);
        o4(r9);
        long r25 = r9.uid;
    L75:
        e4(r25);
        L3(r9);
        if (this.B == null) goto L82;
        com.yy.hiyo.channel.cbase.context.c<?> r26 = this.f;
        if (r26 == null) goto L80;
        Intrinsics.e(r26);
        boolean r27 = r26.getChannel().Q2().Xb();
        com.yy.hiyo.channel.cbase.tools.c r28 = this.B;
        Intrinsics.e(r28);
        r28.setHatOpen(r27);
    L81:
        com.yy.hiyo.channel.cbase.tools.c r29 = this.B;
        Intrinsics.e(r29);
        r29.c(r9);
    L83:
        com.yy.hiyo.channel.cbase.plugintools.b r30 = this.C;
        if (r30 == null) goto L86;
        r30.c(r9);
    L86:
        Object r31 = r9.payLoad;
        if (r31 == null) goto L90;
        Intrinsics.checkNotNullExpressionValue(r31, "data.payLoad");
        t4(r31);
    L90:
        if (r9.isSpeaking == false) goto L92;
        a4();
    L93:
        if (r27 == false) goto L95;
    L96:
        if (r27 == true) goto L98;
    L102:
        com.yy.hiyo.channel.cbase.context.c<?> r32 = this.f;
        if (r32 == null) goto L107;
        e0 r33 = r32.getChannel();
        if (r33 == null) goto L107;
        r16 = r33.e();
    L107:
        setRoomId(r16);
        return;
    L98:
        if (r9.mCalculatorData.j() == false) goto L102;
    L99:
        r9.mCalculatorData.u(false);
        r9.mCalculatorData.q(false);
        SVGAImageView r34 = this.z;
        if (r34 == null) goto L102;
        DyResLoader r35 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r36 = x2.c;
        Intrinsics.checkNotNullExpressionValue(r36, "calculator_level_up");
        r35.m(r34, r36, true);
        goto L102
    L95:
        if (r9.mCalculatorData.l() == true) goto L99;
    L92:
        d4();
        goto L93
    L80:
        r27 = false;
        goto L81
    L82:
        r27 = false;
        goto L83
    L61:
        HeadFrameImageView r37 = this.p;
        Intrinsics.e(r37);
        r37.setLeaveViewVisibility(false);
        HeadFrameImageView r38 = this.p;
        Intrinsics.e(r38);
        CircleImageView r39 = r38.getCircleImageView();
        if (r9.isSpeaking == false) goto L64;
        int r40 = this.j;
    L65:
        r39.setBorderColor(r40);
        l4();
        goto L66
    L64:
        r40 = 0;
        goto L65
    L50:
        r19 = null;
    L54:
        if (r9.userInfo.sex != ESexType.ESTFemale.getValue()) goto L56;
        int r41 = R.drawable.icon_avatar_default_female;
    L57:
        setHeadFrame(r9.uid);
        HeadFrameImageView r42 = this.p;
        Intrinsics.e(r42);
        com.yy.base.imageloader.g.s0(r42.getCircleImageView(), r9.userInfo.avatar + this.d).q(x0.e(r41)).h(r41).v(new b(this)).m();
        goto L58
    L56:
        r41 = R.drawable.icon_avatar_default_male;
        goto L57
    L67:
        StrokeTextView r43 = this.n;
        Intrinsics.e(r43);
        r43.setTextColor(-1);
        HeadFrameImageView r44 = this.p;
        Intrinsics.e(r44);
        r44.Fc("", 0.9f);
        C3("");
        HeadFrameImageView r45 = this.p;
        Intrinsics.e(r45);
        r45.setLeaveViewVisibility(false);
        HeadFrameImageView r46 = this.p;
        Intrinsics.e(r46);
        r46.getCircleImageView().setBorderColor(0);
        n4(r9);
        com.yy.weight.press.c.c(this.p, 0.2f);
        StrokeTextView r47 = this.n;
        Intrinsics.e(r47);
        if (Q3() == false) goto L70;
        int r48 = 0;
    L71:
        r47.setVisibility(r48);
        if (Q3() == false) goto L74;
        StrokeTextView r49 = this.n;
        Intrinsics.e(r49);
        r49.setNeedStroke(false);
        String r50 = x0.k(R.string.short_tips_channel_host);
        Intrinsics.checkNotNullExpressionValue(r50, "getString(R.string.short_tips_channel_host)");
        W3(r50, r9.nobleColor.f());
    L74:
        RecycleImageView r51 = this.m;
        Intrinsics.e(r51);
        r51.setVisibility(8);
        RecycleImageView r52 = this.r;
        Intrinsics.e(r52);
        r52.setVisibility(8);
        l4();
        r25 = -1;
        goto L75
    L70:
        r48 = 8;
        goto L71
    L21:
        if (r9.uid <= 0) goto L27;
        if (r9.hasUser() == true) goto L27;
        throw new RuntimeException("SeatItemHolder user data error data:" + r9);
    L14:
        if (p1.m(this.A, r9.userInfo.avatar) == false) goto L17;
        r5 = false;
        goto L18
    }

    protected final void setFirstHalfField(@NotNull Set<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.I = r2;
    }

    protected final void setMAnimationManager(@Nullable SeatAnimationManager r1) {
        this.H = r1;
    }

    public final void setMAvatar(@Nullable HeadFrameImageView r1) {
        this.p = r1;
    }

    public final void setMRoomPageContext(@Nullable com.yy.hiyo.channel.cbase.context.c<?> r1) {
        this.f = r1;
    }

    public final void setOnSeatItemListener(@Nullable k.a r2) {
        this.s = r2;
        com.yy.hiyo.channel.cbase.tools.c r3 = this.B;
        if (r3 == null) goto L6;
        Intrinsics.e(r3);
        r3.setOnSeatItemListener(this.s);
        return;
    }

    public final void setRoomId(@Nullable String r2) {
        this.t = r2;
        com.yy.hiyo.channel.cbase.tools.c r0 = this.B;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        r0.setRoomId(r2);
        return;
    }

    protected final void setSecondHalfField(@NotNull Set<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f954J = r2;
    }

    protected final void u4() {
        SeatItem r0 = getData();
        if (r0 == null) goto L5;
        boolean r1 = r0.isGameReady();
    L6:
        if (r1 == false) goto L8;
        RecycleImageView r2 = this.r;
        Intrinsics.e(r2);
        r2.setVisibility(0);
        RecycleImageView r3 = this.r;
        Intrinsics.e(r3);
        r3.setImageResource(R.drawable.icon_seat_ready);
        return;
    L8:
        RecycleImageView r4 = this.r;
        Intrinsics.e(r4);
        r4.setVisibility(8);
        return;
    L5:
        r1 = false;
        goto L6
    }

    protected final void v4(@Nullable YYTextView r2) {
        YYTextView r3 = this.o;
        Intrinsics.e(r3);
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        r4.width = this.l;
        YYTextView r5 = this.o;
        Intrinsics.e(r5);
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        r6.height = this.l;
    }
}
