package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.bean.c0;
import com.yy.hiyo.bbs.databinding.k1;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends BaseItemBinder.ViewHolder<c0> {

    @NotNull
    private final k1 b;

    @NotNull
    private final b c;

    @NotNull
    private final CircleImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYLinearLayout g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final FollowView k;

    @NotNull
    private final HagoOfficialLabel l;

    @NotNull
    private final YYView m;

    public static final class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ p a;

        a(p r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "followStatus");
            b r0 = p.w(this.a);
            c0 r1 = this.a.getData();
            Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
            r0.g3(r4, r1);
            return true;
        }
    }

    public interface b {
        void Q0(@NotNull c0 r1);

        void g3(@NotNull RelationInfo r1, @NotNull c0 r2);
    }

    public static final class c implements com.yy.appbase.service.callback.d {
        final /* synthetic */ p a;

        c(p r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            HagoOfficialLabel r0 = p.x(this.a);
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
            HagoOfficialLabel r0 = p.x(this.a);
            if (r0 == null) goto L7;
            r0.setVisibility(8);
            return;
        }
    }

    public p(@NotNull k1 r5, @NotNull b r6) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        Intrinsics.checkNotNullParameter(r6, "followStatusClickListener");
        super(r5.b());
        this.b = r5;
        this.c = r6;
        CircleImageView r7 = r5.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.avatar");
        this.d = r7;
        YYTextView r0 = r5.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.nickName");
        this.f = r0;
        YYLinearLayout r1 = r5.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.llSexAge");
        this.g = r1;
        RecycleImageView r2 = r5.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.ivSex");
        this.h = r2;
        YYTextView r3 = r5.j;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvAge");
        this.i = r3;
        YYTextView r4 = r5.k;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.userMsg");
        this.j = r4;
        FollowView r8 = r5.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.llFollow");
        this.k = r8;
        HagoOfficialLabel r9 = r5.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.hagoOfficialIv");
        this.l = r9;
        YYView r10 = r5.l;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.viewOnline");
        this.m = r10;
        r8.setClickInterceptor(new a(this));
        r7.setOnClickListener(new n(this));
        r0.setOnClickListener(new o(this));
    }

    public static /* synthetic */ void s(p r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void t(p r0, View r1) {
        v(r0, r1);
    }

    private static final void u(p r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        b r3 = r1.c;
        c0 r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.Q0(r4);
    }

    private static final void v(p r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        b r3 = r1.c;
        c0 r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.Q0(r4);
    }

    public static final /* synthetic */ b w(p r0) {
        return r0.c;
    }

    public static final /* synthetic */ HagoOfficialLabel x(p r0) {
        return r0.l;
    }

    private final void z(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new c(this));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        this.k.jc(getData().b().uid);
        super.onViewAttach();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        this.k.uc();
        super.onViewDetach();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(c0 r1) {
        y(r1);
    }

    public void y(@NotNull c0 r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        com.yy.base.imageloader.g.S(this.d, r5.b().avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r5.b().sex), com.yy.appbase.ui.utils.b.a(r5.b().sex));
        this.d.setBorderColor(x0.b(R.color.color_e1e1e1));
        this.d.setBorderWidth(CommonExtensionsKt.d(Double.valueOf(0.5d)).intValue());
        this.f.setText(r5.b().nick);
        if (r5.b().sex != 1) goto L5;
        this.h.setImageResource(R.drawable.icon_male);
        YYLinearLayout r0 = this.g;
        int r1 = R.drawable.shape_post_user_male_info_bg;
    L6:
        r0.setBackgroundResource(r1);
        this.i.setText(String.valueOf(com.yy.base.utils.m.e(r5.b().birthday)));
        this.j.setText(r5.b().city);
        YYView r2 = this.m;
        if (r5.a() == false) goto L9;
        int r3 = 0;
    L10:
        r2.setVisibility(r3);
        this.k.jc(r5.b().uid);
        z(r5.b().uid);
        return;
    L9:
        r3 = 8;
        goto L10
    L5:
        this.h.setImageResource(R.drawable.icon_female);
        r0 = this.g;
        r1 = R.drawable.shape_post_user_female_info_bg;
        goto L6
    }
}
