package com.yy.hiyo.teamup.newuserundertake.retainpanel;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.recommend.bean.g;
import com.yy.appbase.recommend.bean.s;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.appbase.util.u;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.image.RoundScaleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpRetainPanel extends YYConstraintLayout {

    @NotNull
    private final g d;

    @Nullable
    private final DefaultWindow f;

    @NotNull
    private final Function0<Unit> g;

    @NotNull
    private final String h;

    @Nullable
    private l i;

    @NotNull
    private final List<Object> j;

    @NotNull
    private final f k;

    @NotNull
    private final j l;

    @NotNull
    private final j m;

    @NotNull
    private final j n;

    @NotNull
    private final j o;

    @NotNull
    private final j p;

    @NotNull
    private final j q;

    @NotNull
    private final j r;

    @NotNull
    private final j s;

    public static final class AvatarItemVH extends BaseVH<s> {

        @NotNull
        public static final a h = null;

        @NotNull
        private final j d;

        @NotNull
        private final j f;

        @NotNull
        private final j g;

        public static final class a {

            /* JADX INFO: renamed from: com.yy.hiyo.teamup.newuserundertake.retainpanel.TeamUpRetainPanel$AvatarItemVH$a$a, reason: collision with other inner class name */
            public static final class C2361a extends BaseItemBinder<s, AvatarItemVH> {
                C2361a() {
                }

                @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
                public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                    return q(r1, r2);
                }

                @Override // com.yy.appbase.ui.adapter.BaseItemBinder
                public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                    return q(r1, r2);
                }

                @NotNull
                protected AvatarItemVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                    Intrinsics.checkNotNullParameter(r3, "inflater");
                    Intrinsics.checkNotNullParameter(r4, "parent");
                    View r5 = r3.inflate(R.layout.item_retain_user_avatar, r4, false);
                    Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                    return new AvatarItemVH(r5);
                }
            }

            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final BaseItemBinder<s, AvatarItemVH> a() {
                return new C2361a();
            }
        }

        static {
            h = new a(null);
        }

        public AvatarItemVH(@NotNull final View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3, null, 2, null);
            this.d = k.b(new TeamUpRetainPanel$AvatarItemVH$avatarIv$2(r3));
            this.f = k.b(new TeamUpRetainPanel$AvatarItemVH$sexLabelIv$2(r3));
            this.g = k.b(new TeamUpRetainPanel$AvatarItemVH$addIconIv$2(r3));
        }

        private final YYImageView w() {
            return (YYImageView) this.g.getValue();
        }

        private final RoundConerImageView x() {
            return (RoundConerImageView) this.d.getValue();
        }

        private final YYImageView y() {
            return (YYImageView) this.f.getValue();
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void setData(Object r1) {
            z((s) r1);
        }

        public void z(@NotNull s r7) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
            super.setData(r7);
            YYImageView r0 = y();
            Intrinsics.checkNotNullExpressionValue(r0, "sexLabelIv");
            com.yy.weight.extensions.k.E(r0);
            RoundConerImageView r1 = x();
            Intrinsics.checkNotNullExpressionValue(r1, "avatarIv");
            com.yy.weight.extensions.k.E(r1);
            YYImageView r2 = w();
            Intrinsics.checkNotNullExpressionValue(r2, "addIconIv");
            com.yy.weight.extensions.k.E(r2);
            String r3 = CommonExtensionsKt.h(r7.a());
            if (r3 == null) goto L9;
            RoundConerImageView r4 = x();
            Intrinsics.checkNotNullExpressionValue(r4, "avatarIv");
            com.yy.weight.extensions.k.Y(r4);
            com.yy.base.imageloader.g.C(x(), r3, 40, 40);
            if (r7.e() != 0) goto L7;
            YYImageView r8 = y();
            int r5 = R.drawable.team_up_retain_icon_female;
        L8:
            r8.setBackgroundResource(r5);
            YYImageView r9 = y();
            Intrinsics.checkNotNullExpressionValue(r9, "sexLabelIv");
            com.yy.weight.extensions.k.Y(r9);
            return;
        L7:
            r8 = y();
            r5 = R.drawable.team_up_retain_icon_male;
            goto L8
        L9:
            YYImageView r10 = w();
            Intrinsics.checkNotNullExpressionValue(r10, "addIconIv");
            com.yy.weight.extensions.k.Y(r10);
            Unit r11 = Unit.a;
        }
    }

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            if (r4.getChildAdapterPosition(r3) == 0) goto L6;
            r2.left = CommonExtensionsKt.d(15).intValue();
            return;
        }
    }

    public static final class b extends l.f {
        final /* synthetic */ TeamUpRetainPanel a;

        b(TeamUpRetainPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
            TeamUpRetainPanel.B3(this.a, null);
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void w5() {
            com.yy.hiyo.teamup.newuserundertake.a.a.c();
        }
    }

    public static final class c implements t {
        final /* synthetic */ TeamUpRetainPanel a;

        c(TeamUpRetainPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            m.l(com.yy.appbase.extensions.b.a(this), "onUISuccess", new Object[0]);
            if ((!r5.isEmpty()) == false) goto L6;
            TeamUpRetainPanel r0 = this.a;
            String r6 = r5.get(0).avatar;
            Intrinsics.checkNotNullExpressionValue(r6, "userInfo[0].avatar");
            TeamUpRetainPanel.C3(r0, r6);
            return;
        }
    }

    public TeamUpRetainPanel(@NotNull Context r20, @NotNull g r21, @Nullable DefaultWindow r22, @NotNull Function0<Unit> r23) {
        Intrinsics.checkNotNullParameter(r20, "context");
        Intrinsics.checkNotNullParameter(r21, "channelRoom");
        Intrinsics.checkNotNullParameter(r23, "backCb");
        super(r20);
        this.d = r21;
        this.f = r22;
        this.g = r23;
        this.h = "TeamUpRetainPanel";
        ArrayList r3 = new ArrayList();
        this.j = r3;
        f r4 = new f(r3);
        this.k = r4;
        this.l = k.b(new TeamUpRetainPanel$mRecyclerView$2(this));
        this.m = k.b(new TeamUpRetainPanel$mRoomAvatar$2(this));
        this.n = k.b(new TeamUpRetainPanel$mBubbleText$2(this));
        this.o = k.b(new TeamUpRetainPanel$mBackBtn$2(this));
        this.p = k.b(new TeamUpRetainPanel$mJoinBtnScan$2(this));
        this.q = k.b(new TeamUpRetainPanel$mJoinBtn$2(this));
        this.r = k.b(new TeamUpRetainPanel$mRoomName$2(this));
        this.s = k.b(new TeamUpRetainPanel$mContentLayout$2(this));
        View.inflate(r20, R.layout.team_up_retain_panel, this);
        findViewById(R.id.ivClose).setOnClickListener(new com.yy.hiyo.teamup.newuserundertake.retainpanel.a(this));
        getMJoinBtn().setOnClickListener(new com.yy.hiyo.teamup.newuserundertake.retainpanel.b(this));
        getMBackBtn().setOnClickListener(new com.yy.hiyo.teamup.newuserundertake.retainpanel.c(this));
        getMRecyclerView().setAdapter(r4);
        getMRecyclerView().setLayoutManager(new LinearLayoutManager(r20, 0, false));
        r4.w(s.class, AvatarItemVH.h.a());
        getMRecyclerView().addItemDecoration(new a());
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r21.getUserOnSeats().iterator();
        int r5 = 0;
    L4:
        if (r2.hasNext() == false) goto L12;
        Object r6 = r2.next();
        int r7 = r5 + 1;
        if (r5 >= 0) goto L8;
        r.v();
    L8:
        s r8 = (s) r6;
        if (r5 == 5) goto L12;
        r1.add(r8);
        r5 = r7;
    L12:
        int r9 = 5 - this.d.getUserOnSeats().size();
        if (1 > r9) goto L18;
        int r10 = 1;
    L15:
        r1.add(new s(0, 0, "", "", "", "", 0, false));
        if (r10 == r9) goto L18;
        r10 = r10 + 1;
    L18:
        this.j.addAll(r1);
        this.k.notifyDataSetChanged();
        N3(this.d);
        com.yy.appbase.unifyconfig.config.a r11 = UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_THEME_CONFIG);
        if (r11 != null) goto L21;
    L23:
        getMBubbleText().setText(x0.l(R.string.team_up_retain_panel_bubble_text_new, new Object[]{this.d.getOwnerNick()}));
        getMRoomName().setText(this.d.getName());
        return;
    L21:
        if ((r11 instanceof na) == false) goto L23;
        com.yy.base.imageloader.g.D(getMContentLayout(), ((na) r11).a(this.d.getGid()), Integer.MIN_VALUE, Integer.MIN_VALUE, R.drawable.retain_panel_content_bg);
        goto L23
    }

    public static final /* synthetic */ void B3(TeamUpRetainPanel r0, l r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void C3(TeamUpRetainPanel r0, String r1) {
        r0.setUserInfo(r1);
    }

    private final void D3() {
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        int r0 = -getMJoinBtnScan().getWidth();
        int r1 = getMJoinBtn().getWidth();
        getMJoinBtnScan().setX(r0);
        getMJoinBtnScan().animate().x(r1).setDuration(3141).withEndAction(new e(this)).start();
    }

    private static final void H3(TeamUpRetainPanel r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.D3();
    }

    private final void J3() {
        m.l(this.h, "hidePanel", new Object[0]);
        if (this.i == null) goto L11;
        DefaultWindow r0 = this.f;
        if (r0 == null) goto L9;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(this.i, true);
    L9:
        this.i = null;
        return;
    }

    private final void K3() {
        EnterParam r0 = EnterParam.of(this.d.getId()).Z(EnterParam.e.y).a0(new EntryInfo(FirstEntType.SUB_WINDOW, "4", "2")).V();
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        r1.obj = r0;
        v.r().v(r1);
    }

    private static final void M3(TeamUpRetainPanel r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.D3();
    }

    private final void N3(g r8) {
        boolean r2 = false;
        if (r8.getUserOnSeats().size() <= 0) goto L12;
        if (r8.getUserOnSeats().get(0).h() <= 0) goto L12;
        s r9 = r8.getUserOnSeats().get(0);
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r9.h());
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…etUserInfo(firstSeat.uid)");
        if (r1.ver <= 0) goto L10;
        String r10 = r1.avatar;
        Intrinsics.checkNotNullExpressionValue(r10, "userInfoKS.avatar");
    L9:
        setUserInfo(r10);
        return;
    L10:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r9.h(), new c(this));
        return;
    L12:
        if (r8.getAnchorAvatar().length() != 0) goto L14;
        r2 = true;
    L14:
        if (r2 == false) goto L16;
        r10 = r8.getOwnerAvatar();
        goto L9
    L16:
        r10 = r8.getAnchorAvatar();
        goto L9
    }

    private final YYTextView getMBackBtn() {
        return (YYTextView) this.o.getValue();
    }

    private final YYTextView getMBubbleText() {
        return (YYTextView) this.n.getValue();
    }

    private final RoundScaleImageView getMContentLayout() {
        return (RoundScaleImageView) this.s.getValue();
    }

    private final View getMJoinBtn() {
        return (View) this.q.getValue();
    }

    private final YYImageView getMJoinBtnScan() {
        return (YYImageView) this.p.getValue();
    }

    private final RecyclerView getMRecyclerView() {
        return (RecyclerView) this.l.getValue();
    }

    private final RoundConerImageView getMRoomAvatar() {
        return (RoundConerImageView) this.m.getValue();
    }

    private final YYTextView getMRoomName() {
        return (YYTextView) this.r.getValue();
    }

    public static /* synthetic */ void r3(TeamUpRetainPanel r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void s3(TeamUpRetainPanel r0, View r1) {
        w3(r0, r1);
    }

    private final void setUserInfo(String r4) {
        if (u.j(this) == false) goto L5;
        return;
    L5:
        int r0 = com.yy.appbase.ui.utils.b.a((int) this.d.getOwnerGender());
        com.yy.base.imageloader.g.S(getMRoomAvatar(), r4 + x1.s(75), r0, r0);
    }

    public static /* synthetic */ void t3(TeamUpRetainPanel r0) {
        M3(r0);
    }

    public static /* synthetic */ void u3(TeamUpRetainPanel r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void v3(TeamUpRetainPanel r0) {
        H3(r0);
    }

    private static final void w3(TeamUpRetainPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.J3();
        com.yy.hiyo.teamup.newuserundertake.a.a.c();
    }

    private static final void y3(TeamUpRetainPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.K3();
        r0.J3();
        com.yy.hiyo.teamup.newuserundertake.a.a.d();
    }

    private static final void z3(TeamUpRetainPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.J3();
        r0.g.invoke();
        com.yy.hiyo.teamup.newuserundertake.a.a.b();
    }

    public final void L3() {
        m.l(this.h, "showPanel", new Object[0]);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.i != null) goto L5;
        com.yy.appbase.ui.panel.a r1 = new com.yy.appbase.ui.panel.a(getContext());
        this.i = r1;
        Intrinsics.e(r1);
        l r2 = this.i;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.i;
        Intrinsics.e(r3);
        l r4 = this.i;
        Intrinsics.e(r4);
        r3.setHideAnim(r4.createBottomHideAnimation());
        l r5 = this.i;
        Intrinsics.e(r5);
        r5.setListener(new b(this));
    L5:
        l r6 = this.i;
        Intrinsics.e(r6);
        r6.setContent(this, r0);
        DefaultWindow r7 = this.f;
        if (r7 == null) goto L10;
        e0 r8 = r7.getPanelLayer();
        if (r8 == null) goto L10;
        r8.xc(this.i, true);
    L10:
        d1.u("key_t_u_retain_panel_is_show1", true);
        getMJoinBtnScan().post(new d(this));
        com.yy.hiyo.teamup.newuserundertake.a.a.e();
    }

    @NotNull
    public final String getTAG() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
