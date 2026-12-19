package com.yy.hiyo.im.session.friend.base;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.hiyo.relation.base.potential.UserLabel;
import com.yy.hiyo.relation.base.symbol.FriendSymbolView;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public abstract class i extends BaseItemBinder.ViewHolder<com.yy.hiyo.im.session.friend.bean.a> {
    private final int b;
    private final boolean c;

    @Nullable
    private l d;

    @NotNull
    private final FollowView f;
    private final CircleImageView g;
    private final TextView h;
    private final YYImageView i;
    private final YYTextView j;
    private final YYView k;
    private final YYTextView l;
    private final ImageView m;
    private final YYSvgaImageView n;
    private final YYTextView o;
    private final HagoOfficialLabel p;
    private final YYTextView q;
    private final YYTextView r;

    @NotNull
    private final FriendSymbolView s;
    private final YYTextView t;

    @NotNull
    private final com.yy.base.event.kvo.helper.a u;

    public static final class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r8) {
            Intrinsics.checkNotNullParameter(r8, "followStatus");
            if (this.a.getData() == null) goto L8;
            l r0 = i.B(this.a);
            if (r0 == null) goto L8;
            com.yy.hiyo.im.session.friend.bean.a r1 = this.a.getData();
            Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
            r0.a(r1);
        L8:
            if (r8.isFollow() == false) goto L10;
            com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_click").p("follow_uid", "" + this.a.getData().i());
            StringBuilder r2 = new StringBuilder();
        L11:
            r2.append("");
            r2.append(this.a.H());
            com.yy.yylite.commonbase.hiido.i.O(r9.p("follow_enter_type", r2.toString()));
            return true;
        L10:
            r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_uid", "" + this.a.getData().i());
            r2 = new StringBuilder();
            goto L11
        }
    }

    public static final class b implements com.yy.hiyo.relation.base.follow.view.b {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.b
        public void a(int r4) {
            m.l("AbsFanFollowViewHolder", "onListen updateFollowEPath ePath = " + r4 + " hash = " + hashCode(), new Object[0]);
            i.C(this.a).setText(com.yy.hiyo.relation.base.follow.c.a.a(r4));
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            if (Intrinsics.c(i.z(this.a).getTag(R.id.yy_recycled), com.yy.appbase.c.i) == true) goto L5;
            return;
        L5:
            ImageView r3 = i.A(this.a);
            Intrinsics.checkNotNullExpressionValue(r3, "onlineIcon");
            com.yy.weight.extensions.k.J(r3);
            YYSvgaImageView r4 = i.z(this.a);
            Intrinsics.checkNotNullExpressionValue(r4, "inRoomSvga");
            com.yy.weight.extensions.k.Y(r4);
            i.z(this.a).A();
        }
    }

    public static final class d implements com.yy.appbase.service.callback.d {
        final /* synthetic */ i a;

        d(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            HagoOfficialLabel r0 = i.y(this.a);
            if (r0 == null) goto L10;
            if (r2 == false) goto L7;
            int r3 = 0;
        L8:
            r0.setVisibility(r3);
            return;
        L7:
            r3 = 8;
            goto L8
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            HagoOfficialLabel r0 = i.y(this.a);
            if (r0 == null) goto L7;
            r0.setVisibility(8);
            return;
        }
    }

    public i(@NotNull View r5, int r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "itemView");
        super(r5);
        this.b = r6;
        this.c = r7;
        View r8 = r5.findViewById(R.id.follow_view);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.follow_view)");
        FollowView r9 = (FollowView) r8;
        this.f = r9;
        CircleImageView r0 = (CircleImageView) r5.findViewById(R.id.avatar);
        this.g = r0;
        this.h = (TextView) r5.findViewById(R.id.nickName);
        this.i = (YYImageView) r5.findViewById(R.id.sex);
        YYTextView r1 = (YYTextView) r5.findViewById(R.id.age);
        this.j = r1;
        this.k = (YYView) r5.findViewById(R.id.divider);
        this.l = (YYTextView) r5.findViewById(R.id.location);
        this.m = (ImageView) r5.findViewById(R.id.iv_online);
        this.n = (YYSvgaImageView) r5.findViewById(R.id.onlineSvga);
        this.o = (YYTextView) r5.findViewById(R.id.tvSource);
        this.p = (HagoOfficialLabel) r5.findViewById(R.id.hagoOfficialIv);
        this.q = (YYTextView) r5.findViewById(R.id.emojiView);
        this.r = (YYTextView) r5.findViewById(R.id.acListView);
        View r2 = r5.findViewById(R.id.symbolView);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.symbolView)");
        this.s = (FriendSymbolView) r2;
        this.t = (YYTextView) r5.findViewById(R.id.tvCp);
        this.u = new com.yy.base.event.kvo.helper.a(this);
        r5.setOnClickListener(new e(this));
        r0.setOnClickListener(new f(this));
        Intrinsics.checkNotNullExpressionValue(r1, "age");
        com.yy.weight.extensions.k.D(r1, FontUtils.FontType.HagoNumber);
        r9.Cc();
        r9.setClickInterceptor(new a(this));
        if (r7 == false) goto L6;
        r9.setFollowEPathListener(new b(this));
        return;
    }

    public /* synthetic */ i(View r1, int r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ ImageView A(i r0) {
        return r0.m;
    }

    public static final /* synthetic */ l B(i r0) {
        return r0.d;
    }

    public static final /* synthetic */ YYTextView C(i r0) {
        return r0.o;
    }

    private final void M(UserLabel r3, int r4) {
        if (r3.getHighDevice() == false) goto L7;
        this.q.setVisibility(0);
        YYTextView r5 = this.q;
        String r6 = "📱";
    L5:
        r5.setText(r6);
        return;
    L7:
        if (r3.getCafe() == true) goto L9;
    L11:
        this.q.setVisibility(8);
        return;
    L9:
        if (r4 <= 1) goto L11;
        this.q.setVisibility(0);
        r5 = this.q;
        r6 = "☕️";
        goto L5
    }

    private final void P(UserLabel r5) {
        if ((!r5.getAcList().isEmpty()) == false) goto L11;
        this.r.setVisibility(0);
        Iterator<String> r6 = r5.getAcList().iterator();
        String r0 = "";
    L6:
        if (r6.hasNext() == false) goto L9;
        r0 = r0 + r6.next();
        goto L6
    L9:
        if (TextUtils.isEmpty(r0) == true) goto L11;
        this.r.setText(r0);
        return;
    L11:
        this.r.setVisibility(8);
    }

    private final void R(long r2) {
        if (((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).gg(r2) == false) goto L5;
        YYTextView r3 = this.t;
        Intrinsics.checkNotNullExpressionValue(r3, "tvCp");
        com.yy.weight.extensions.k.Y(r3);
        return;
    L5:
        YYTextView r4 = this.t;
        Intrinsics.checkNotNullExpressionValue(r4, "tvCp");
        com.yy.weight.extensions.k.E(r4);
    }

    private final void S(final long r3) {
        final com.yy.hiyo.relation.base.potential.a r0 = (com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.potential.a.class);
        r0.Qj(new g(r0, r3, this));
    }

    private static final void T(com.yy.hiyo.relation.base.potential.a r1, long r2, i r4, Integer r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullExpressionValue(r5, "dataType");
        if (r5.intValue() <= 0) goto L5;
        UserLabel r3 = r1.Dh(r2);
        r4.u.d(r3);
        return;
    L5:
        r4.q.setVisibility(8);
        r4.r.setVisibility(8);
    }

    private final void U(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new d(this));
    }

    private final void W() {
        final com.yy.hiyo.relation.base.potential.a r0 = (com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.potential.a.class);
        r0.Qj(new h(r0, this));
    }

    private static final void X(com.yy.hiyo.relation.base.potential.a r4, i r5, Integer r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullExpressionValue(r6, "dataType");
        if (r4.fL(r6.intValue()) == false) goto L5;
        r5.M(r4.Dh(r5.getData().i()), r6.intValue());
    L7:
        if (r4.UH(r6.intValue()) == false) goto L9;
        r5.P(r4.Dh(r5.getData().i()));
        return;
    L9:
        r5.r.setVisibility(8);
        return;
    L5:
        r5.q.setVisibility(8);
        goto L7
    }

    public static /* synthetic */ void s(i r0, View r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void t(com.yy.hiyo.relation.base.potential.a r0, i r1, Integer r2) {
        X(r0, r1, r2);
    }

    public static /* synthetic */ void u(i r0, View r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void v(com.yy.hiyo.relation.base.potential.a r0, long r1, i r3, Integer r4) {
        T(r0, r1, r3, r4);
    }

    private static final void w(i r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getData() == null) goto L8;
        l r3 = r1.d;
        if (r3 == null) goto L9;
        com.yy.hiyo.im.session.friend.bean.a r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.c(r4);
        return;
    L9:
        return;
    }

    private static final void x(i r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getData() == null) goto L8;
        l r3 = r1.d;
        if (r3 == null) goto L9;
        com.yy.hiyo.im.session.friend.bean.a r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.b(r4);
        return;
    L9:
        return;
    }

    public static final /* synthetic */ HagoOfficialLabel y(i r0) {
        return r0.p;
    }

    public static final /* synthetic */ YYSvgaImageView z(i r0) {
        return r0.n;
    }

    public void D(@Nullable com.yy.hiyo.im.session.friend.bean.a r5) {
        if (r5 == null) goto L5;
        this.f.lc(r5.i(), com.yy.hiyo.relation.base.follow.c.a.b(String.valueOf(this.b)));
        return;
    }

    protected final YYTextView E() {
        return this.j;
    }

    protected final CircleImageView F() {
        return this.g;
    }

    protected final YYView G() {
        return this.k;
    }

    public final int H() {
        return this.b;
    }

    @NotNull
    protected final FollowView I() {
        return this.f;
    }

    protected final YYTextView J() {
        return this.l;
    }

    protected final TextView K() {
        return this.h;
    }

    protected final YYImageView L() {
        return this.i;
    }

    public void N(@NotNull com.yy.hiyo.im.session.friend.bean.a r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        String r0 = r7.b() + x1.s(75);
        int r1 = com.yy.appbase.ui.utils.b.a(r7.h());
        com.yy.base.imageloader.g.S(this.g, r0, r1, r1);
        this.h.setText(r7.g());
        if (r7.k() == false) goto L5;
        View r2 = this.itemView;
        int r3 = R.drawable.bg_item_new_friend_selector;
    L6:
        r2.setBackgroundResource(r3);
        D(r7);
        UserOnlineDBBean r4 = r7.j();
        int r5 = 0;
        if (r4 == null) goto L15;
        m.l("AbsFanFollowViewHolder", "observer" + r4, new Object[0]);
        if (r4.isOnline() == true) goto L11;
        this.m.setVisibility(4);
        YYSvgaImageView r6 = this.n;
        Intrinsics.checkNotNullExpressionValue(r6, "inRoomSvga");
        com.yy.weight.extensions.k.E(r6);
    L16:
        U(r7.i());
        S(r7.i());
        YYTextView r8 = this.o;
        if (this.c == true) goto L20;
        r5 = 8;
    L20:
        r8.setVisibility(r5);
        this.s.i(r7.i());
        R(r7.i());
        return;
    L11:
        this.m.setVisibility(0);
        if (r4.isInRoom() == false) goto L14;
        this.m.setImageResource(0);
        YYSvgaImageView r9 = this.n;
        Intrinsics.checkNotNullExpressionValue(r9, "inRoomSvga");
        com.yy.weight.extensions.k.Y(r9);
        YYSvgaImageView r10 = this.n;
        com.yy.hiyo.dyres.inner.d r11 = com.yy.appbase.c.i;
        r10.setTag(R.id.yy_recycled, r11);
        YYSvgaImageView r12 = this.n;
        Intrinsics.checkNotNullExpressionValue(r12, "inRoomSvga");
        com.yy.weight.extensions.k.E(r12);
        DyResLoader r13 = DyResLoader.a;
        YYSvgaImageView r14 = this.n;
        Intrinsics.checkNotNullExpressionValue(r11, "svga_common_in_room");
        r13.k(r14, r11, new c(this));
        goto L16
    L14:
        YYSvgaImageView r15 = this.n;
        Intrinsics.checkNotNullExpressionValue(r15, "inRoomSvga");
        com.yy.weight.extensions.k.J(r15);
        this.m.setImageResource(R.drawable.shape_contact_user_status_online_small);
        goto L16
    L15:
        this.m.setVisibility(4);
        this.m.setImageResource(0);
        goto L16
    L5:
        r2 = this.itemView;
        r3 = R.drawable.bg_item_selector;
        goto L6
    }

    public final void O(@Nullable l r1) {
        this.d = r1;
    }

    protected final void Q() {
        if (p1.E(getData().d()) == false) goto L10;
        if (getData().e() == false) goto L7;
        YYTextView r0 = this.j;
        Intrinsics.checkNotNullExpressionValue(r0, "age");
        com.yy.weight.extensions.k.E(r0);
        YYView r1 = this.k;
        Intrinsics.checkNotNullExpressionValue(r1, "divider");
        com.yy.weight.extensions.k.E(r1);
        YYTextView r2 = this.l;
        Intrinsics.checkNotNullExpressionValue(r2, "location");
        com.yy.weight.extensions.k.E(r2);
        return;
    L7:
        YYTextView r3 = this.j;
        Intrinsics.checkNotNullExpressionValue(r3, "age");
        com.yy.weight.extensions.k.Y(r3);
        YYView r4 = this.k;
        Intrinsics.checkNotNullExpressionValue(r4, "divider");
        com.yy.weight.extensions.k.E(r4);
        YYTextView r5 = this.l;
        Intrinsics.checkNotNullExpressionValue(r5, "location");
        com.yy.weight.extensions.k.E(r5);
        YYTextView r6 = this.j;
        String r7 = p1.p("%d", new Object[]{Integer.valueOf(getData().a())});
    L8:
        r6.setText(r7);
        return;
    L10:
        if (getData().e() == false) goto L12;
        YYTextView r8 = this.j;
        Intrinsics.checkNotNullExpressionValue(r8, "age");
        com.yy.weight.extensions.k.E(r8);
        YYView r9 = this.k;
        Intrinsics.checkNotNullExpressionValue(r9, "divider");
        com.yy.weight.extensions.k.E(r9);
    L13:
        YYTextView r10 = this.l;
        Intrinsics.checkNotNullExpressionValue(r10, "location");
        com.yy.weight.extensions.k.Y(r10);
        r6 = this.l;
        r7 = getData().d();
        goto L8
    L12:
        YYTextView r11 = this.j;
        Intrinsics.checkNotNullExpressionValue(r11, "age");
        com.yy.weight.extensions.k.Y(r11);
        YYView r12 = this.k;
        Intrinsics.checkNotNullExpressionValue(r12, "divider");
        com.yy.weight.extensions.k.Y(r12);
        this.j.setText(String.valueOf(getData().a()));
        goto L13
    }

    protected final void V() {
        if (getData().f() == false) goto L5;
        YYImageView r0 = this.i;
        Intrinsics.checkNotNullExpressionValue(r0, "sex");
        com.yy.weight.extensions.k.E(r0);
        return;
    L5:
        YYImageView r1 = this.i;
        Intrinsics.checkNotNullExpressionValue(r1, "sex");
        com.yy.weight.extensions.k.Y(r1);
        if (getData().h() != 1) goto L8;
        YYImageView r2 = this.i;
        int r3 = R.drawable.icon_male_round;
    L9:
        r2.setImageResource(r3);
        return;
    L8:
        r2 = this.i;
        r3 = R.drawable.icon_female_round;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.im.session.friend.bean.a r1) {
        N(r1);
    }

    @KvoMethodAnnotation(name = "kvo_ac_list", sourceClass = UserLabel.class)
    public final void updateAcListLabel(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        W();
    }

    @KvoMethodAnnotation(name = "kvo_have_cafe", sourceClass = UserLabel.class)
    public final void updateCafeLabel(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        W();
    }

    @KvoMethodAnnotation(name = "kvo_high_device", sourceClass = UserLabel.class)
    public final void updateHighDeviceLabel(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        W();
    }
}
