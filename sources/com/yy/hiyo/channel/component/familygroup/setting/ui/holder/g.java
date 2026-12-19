package com.yy.hiyo.channel.component.familygroup.setting.ui.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.widget.NinePatchBgTagView;
import com.yy.hiyo.channel.family.FamilyMemberItemData;
import com.yy.hiyo.channel.family.FamilyModuleData;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.FlowLayout;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.MemberLabel;
import net.ihago.money.api.family.ScoreType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class g extends BaseItemBinder.ViewHolder<FamilyMemberItemData> {

    @NotNull
    public static final a m = null;

    @NotNull
    private final View b;
    private final int c;
    private final CircleImageView d;
    private final YYTextView f;
    private final YYTextView g;

    @NotNull
    private final FollowView h;
    private final YYImageView i;
    private final FlowLayout j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;
    private final NumberFormat l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.familygroup.setting.ui.holder.g$a$a, reason: collision with other inner class name */
        public static final class C1289a extends BaseItemBinder<FamilyMemberItemData, g> {
            final /* synthetic */ int b;
            final /* synthetic */ com.yy.hiyo.channel.component.familygroup.setting.callback.a c;

            C1289a(int r1, com.yy.hiyo.channel.component.familygroup.setting.callback.a r2) {
                this.b = r1;
                this.c = r2;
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
            protected g q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_familyl_member_list_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new g(r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<FamilyMemberItemData, g> a(@NotNull com.yy.hiyo.channel.component.familygroup.setting.callback.a r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "statusClickListener");
            return new C1289a(r3, r2);
        }
    }

    public static final class b implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ FamilyMemberItemData a;

        b(FamilyMemberItemData r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r6) {
            Intrinsics.checkNotNullParameter(r6, "followStatus");
            com.yy.hiyo.channel.component.familygroup.setting.d r0 = com.yy.hiyo.channel.component.familygroup.setting.d.a;
            FamilyMemberItemData r1 = this.a;
            Integer r2 = null;
            if (r1 == null) goto L7;
            UserInfo r3 = r1.getUser();
            if (r3 == null) goto L7;
            Long r4 = r3.uid;
        L8:
            String r5 = String.valueOf(r4);
            String r7 = String.valueOf(r6.getRelation().getValue());
            FamilyMemberItemData r8 = this.a;
            if (r8 == null) goto L11;
            r2 = Integer.valueOf(r8.getRoleType());
        L11:
            r0.d(r5, r7, String.valueOf(r2));
            return com.yy.hiyo.relation.base.follow.view.a.C2278a.a(this, r6);
        L7:
            r4 = null;
            goto L8
        }
    }

    static {
        m = new a(null);
    }

    public g(@NotNull View r4, int r5, @NotNull final com.yy.hiyo.channel.component.familygroup.setting.callback.a r6) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r4);
        this.b = r4;
        this.c = r5;
        CircleImageView r7 = (CircleImageView) r4.findViewById(R.id.avatar_img);
        this.d = r7;
        this.f = (YYTextView) r4.findViewById(R.id.nickTv);
        this.g = (YYTextView) r4.findViewById(R.id.decsTv);
        View r0 = r4.findViewById(R.id.follow_view);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.follow_view)");
        FollowView r1 = (FollowView) r0;
        this.h = r1;
        YYImageView r2 = (YYImageView) r4.findViewById(R.id.selectImg);
        this.i = r2;
        this.j = (FlowLayout) r4.findViewById(R.id.flowLayout);
        this.k = new com.yy.base.event.kvo.helper.a(this);
        NumberFormat r8 = p1.y(2);
        this.l = r8;
        r1.Cc();
        r8.setRoundingMode(RoundingMode.DOWN);
        r7.setOnClickListener(new d(r6, this));
        final FamilyModuleData r9 = ((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData();
        r2.setOnClickListener(new e(this, r9, r6));
    }

    private final void B(boolean r7) {
        if (this.c != 0) goto L5;
        YYImageView r8 = this.i;
        Intrinsics.checkNotNullExpressionValue(r8, "selectImg");
        k.E(r8);
        return;
    L5:
        Long r0 = getData().getUser().uid;
        long r2 = com.yy.appbase.account.b.n();
        if (r0 == null) goto L11;
        if (r0.longValue() != r2) goto L11;
    L14:
        YYImageView r1 = this.i;
        Intrinsics.checkNotNullExpressionValue(r1, "selectImg");
        k.J(r1);
    L15:
        if (r7 == false) goto L17;
        YYImageView r9 = this.i;
        int r3 = R.drawable.icon_family_selected;
    L18:
        r9.setImageResource(r3);
        return;
    L17:
        r9 = this.i;
        r3 = R.drawable.bg_gray_circle;
    L11:
        if (getData().getRoleType() == 15) goto L14;
        YYImageView r4 = this.i;
        Intrinsics.checkNotNullExpressionValue(r4, "selectImg");
        k.Y(r4);
        goto L15
    }

    private final void C(UserInfo r4) {
        CircleImageView r0 = this.d;
        if (r4 == null) goto L5;
        String r5 = r4.avatar;
    L6:
        float r1 = 50;
        com.yy.base.imageloader.g.C(r0, r5, w0.d(r1), w0.d(r1));
        return;
    L5:
        r5 = null;
        goto L6
    }

    public static /* synthetic */ void s(com.yy.hiyo.channel.component.familygroup.setting.callback.a r0, g r1, View r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void t(g r0, FamilyModuleData r1, com.yy.hiyo.channel.component.familygroup.setting.callback.a r2, View r3) {
        w(r0, r1, r2, r3);
    }

    public static /* synthetic */ void u(MemberLabel r0, View r1) {
        z(r0, r1);
    }

    private static final void v(com.yy.hiyo.channel.component.familygroup.setting.callback.a r0, g r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Long r3 = r1.getData().getUser().uid;
        Intrinsics.checkNotNullExpressionValue(r3, "data.user.uid");
        r0.M7(r3.longValue());
    }

    private static final void w(g r2, FamilyModuleData r3, com.yy.hiyo.channel.component.familygroup.setting.callback.a r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$moduleData");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        if (r2.c == 1) goto L5;
    L10:
        r2.getData().setSelected(!r2.getData().getSelected());
        int r6 = r2.c;
        boolean r7 = r2.getData().getSelected();
        FamilyMemberItemData r0 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        r4.p2(r6, r7, r0);
        r2.B(r2.getData().getSelected());
        return;
    L5:
        if (r3.isLimitSelectMaster() == false) goto L10;
        if (r2.getData().getSelected() == true) goto L10;
        ToastUtils.l(r2.b.getContext(), R.string.title_family_manager_limit);
        m.l("MemberItemHolder", "return selectStatus " + r2.c + " size : " + r3.getAddList().size(), new Object[0]);
    }

    private final String x(long r2) {
        return p1.u(r2, this.l);
    }

    private final NinePatchBgTagView y(final MemberLabel r6) {
        Context r1 = this.b.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.context");
        NinePatchBgTagView r0 = new NinePatchBgTagView(r1);
        r0.setTextColor("#ffffff");
        r0.setFont(FontUtils.FontType.ROBOTO_MEDIUM);
        r0.setTextSize(9.0f);
        String r2 = r6.bg_url;
        Intrinsics.checkNotNullExpressionValue(r2, "userTagInfo.bg_url");
        String r3 = r6.label;
        String r4 = r6.icon;
        Intrinsics.checkNotNullExpressionValue(r4, "userTagInfo.icon");
        r0.r3(r2, r3, r4, r6.jum_url);
        r0.setOnClickListener(new f(r6));
        r0.setLayoutParams(new LinearLayout.LayoutParams(-2, w0.d(20)));
        return r0;
    }

    private static final void z(MemberLabel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$userTagInfo");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0.jum_url);
    }

    public void A(@NotNull FamilyMemberItemData r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        C(r10.getUser());
        YYTextView r1 = this.f;
        UserInfo r2 = r10.getUser();
        Long r3 = null;
        if (r2 == null) goto L5;
        String r4 = r2.nick;
    L6:
        r1.setText(r4);
        this.k.a();
        this.k.d(r10);
        this.k.d(((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData());
        int r0 = ((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getSortType();
        if (r0 != ScoreType.SCORE_TYPE_CONTRIBUTE.getValue()) goto L11;
        YYTextView r5 = this.g;
        String r6 = x0.l(R.string.tips_family_default_sort_num, new Object[]{x(r10.getScore())});
    L9:
        r5.setText(r6);
    L19:
        FollowView r7 = this.h;
        UserInfo r8 = r10.getUser();
        if (r8 == null) goto L22;
        r3 = r8.uid;
    L22:
        if (r3 != null) goto L24;
        long r9 = 0;
    L25:
        r7.lc(r9, com.yy.hiyo.relation.base.follow.c.a.b("49"));
        this.h.setClickInterceptor(new b(r10));
        this.j.removeAllViews();
        List<MemberLabel> r11 = r10.getLabelList();
        if (r11 == null) goto L47;
        Iterator<T> r12 = r11.iterator();
    L29:
        if (r12.hasNext() == false) goto L56;
        MemberLabel r13 = (MemberLabel) r12.next();
        String r14 = r13.bg_url;
        Intrinsics.checkNotNullExpressionValue(r14, "it.bg_url");
        if (r14.length() != 0) goto L33;
        boolean r15 = true;
    L34:
        if (r15 == false) goto L46;
        String r16 = r13.label;
        Intrinsics.checkNotNullExpressionValue(r16, "it.label");
        if (r16.length() != 0) goto L38;
        boolean r17 = true;
    L39:
        if (r17 == false) goto L46;
        String r18 = r13.icon;
        Intrinsics.checkNotNullExpressionValue(r18, "it.icon");
        if (r18.length() <= 0) goto L43;
        boolean r19 = true;
    L44:
        if (r19 == false) goto L46;
        FlowLayout r20 = this.j;
        RecycleImageView r21 = new RecycleImageView(this.b.getContext());
        float r22 = 15;
        r21.setLayoutParams(new ViewGroup.LayoutParams(w0.d(r22), w0.d(r22)));
        com.yy.base.imageloader.g.C(r21, r13.icon, w0.d(r22), w0.d(r22));
        r20.addView(r21);
        goto L29
    L43:
        r19 = false;
        goto L44
    L38:
        r17 = false;
    L46:
        this.j.addView(y(r13));
        goto L29
    L33:
        r15 = false;
        goto L34
    L56:
        return;
    L47:
        return;
    L24:
        r9 = r3.longValue();
        goto L25
    L11:
        if (r0 != ScoreType.SCORE_TYPE_ACC_CONTRIBUTE.getValue()) goto L14;
        r5 = this.g;
        r6 = x0.l(R.string.tips_family_cal_sort_num, new Object[]{x(r10.getScore())});
        goto L9
    L14:
        if (r0 != ScoreType.SCORE_TYPE_ACC_GIFT.getValue()) goto L17;
        r5 = this.g;
        r6 = x0.l(R.string.tips_family_gift_sort_num, new Object[]{x(r10.getScore())});
        goto L9
    L17:
        if (r0 != ScoreType.SCORE_TYPE_ACC_SIGNIN.getValue()) goto L19;
        r5 = this.g;
        r6 = x0.l(R.string.tips_family_days_sort_num, new Object[]{x(r10.getScore())});
        goto L9
    L5:
        r4 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_add_size", sourceClass = FamilyModuleData.class)
    public final void addSizeChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if (this.c != 2) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.list.a r4 = (com.yy.base.event.kvo.list.a) r3.o();
        if (r4 == null) goto L14;
        FamilyMemberItemData r0 = getData();
        if (r0 == null) goto L12;
        UserInfo r1 = r0.getUser();
        if (r1 == null) goto L12;
        Long r2 = r1.uid;
    L13:
        boolean r5 = r4.contains(r2);
    L15:
        getData().setSelected(r5);
        B(r5);
        return;
    L12:
        r2 = null;
        goto L13
    L14:
        r5 = false;
        goto L15
    }

    @KvoMethodAnnotation(name = "kvo_del_size", sourceClass = FamilyModuleData.class)
    public final void delSizeChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if (this.c != 1) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.list.a r4 = (com.yy.base.event.kvo.list.a) r3.o();
        if (r4 == null) goto L14;
        FamilyMemberItemData r0 = getData();
        if (r0 == null) goto L12;
        UserInfo r1 = r0.getUser();
        if (r1 == null) goto L12;
        Long r2 = r1.uid;
    L13:
        boolean r5 = r4.contains(r2);
    L15:
        B(r5);
        return;
    L12:
        r2 = null;
        goto L13
    L14:
        r5 = false;
        goto L15
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(FamilyMemberItemData r1) {
        A(r1);
    }
}
