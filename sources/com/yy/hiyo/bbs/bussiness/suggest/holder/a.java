package com.yy.hiyo.bbs.bussiness.suggest.holder;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.m;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.q0;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.hiyo.relation.base.follow.view.c;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends BaseItemBinder.ViewHolder<q0> {

    @NotNull
    private final CircleImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final FollowView f;

    @NotNull
    private final YYTextView g;
    private int h;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.suggest.holder.a$a, reason: collision with other inner class name */
    public static final class C1118a implements com.yy.hiyo.relation.base.follow.view.a {
        C1118a() {
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "followStatus");
            b1.a.O0();
            return false;
        }
    }

    public static final class b implements c {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.c
        public void a(@NotNull RelationInfo r1, @Nullable Relation r2) {
            Intrinsics.checkNotNullParameter(r1, "followStatus");
            if (a.s(this.a).getMeasuredWidth() <= a.t(this.a)) goto L6;
            a r3 = this.a;
            a.u(r3, a.s(r3).getMeasuredWidth());
        L6:
            if (a.t(this.a) <= a.s(this.a).getLayoutParams().width) goto L9;
            ViewGroup.LayoutParams r4 = a.s(this.a).getLayoutParams();
            r4.width = a.t(this.a);
            return;
        }
    }

    public a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.avatar)");
        this.b = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.nick);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.nick)");
        this.c = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.content)");
        this.d = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.follow_view);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.follow_view)");
        this.f = (FollowView) r4;
        View r5 = r3.findViewById(R.id.sex_age_tv);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.sex_age_tv)");
        this.g = (YYTextView) r5;
        this.h = CommonExtensionsKt.d(74).intValue();
    }

    public static final /* synthetic */ FollowView s(a r0) {
        return r0.f;
    }

    public static final /* synthetic */ int t(a r0) {
        return r0.h;
    }

    public static final /* synthetic */ void u(a r0, int r1) {
        r0.h = r1;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.f.uc();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(q0 r1) {
        v(r1);
    }

    public void v(@NotNull q0 r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        g.R(this.b, r5.c() + x1.s(75), R.drawable.icon_avatar_default_female);
        this.c.setText(r5.e());
        this.d.setText(r5.f());
        this.f.jc(r5.h());
        this.f.setClickInterceptor(new C1118a());
        this.f.setFollowStatusListener(new b(this));
        this.g.setText(String.valueOf(m.e(r5.b())));
        if (r5.g() != 0) goto L5;
        Drawable r6 = x0.e(R.drawable.icon_female);
        Intrinsics.checkNotNullExpressionValue(r6, "getDrawable(R.drawable.icon_female)");
        int r0 = R.drawable.female_bg;
    L6:
        this.g.setCompoundDrawablesRelativeWithIntrinsicBounds(r6, null, null, null);
        this.g.setBackgroundResource(r0);
        return;
    L5:
        r6 = x0.e(R.drawable.icon_male);
        Intrinsics.checkNotNullExpressionValue(r6, "getDrawable(R.drawable.icon_male)");
        r0 = R.drawable.male_bg;
        goto L6
    }
}
