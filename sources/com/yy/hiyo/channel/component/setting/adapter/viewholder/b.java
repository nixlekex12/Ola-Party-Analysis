package com.yy.hiyo.channel.component.setting.adapter.viewholder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.x;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.m;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.bussiness.notice.BbsLikeListWindow;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseItemBinder.ViewHolder<UserInfoKS> {

    @NotNull
    private CircleImageView b;

    @NotNull
    private YYTextView c;

    @NotNull
    private YYTextView d;

    @NotNull
    private RecycleImageView f;

    @NotNull
    private FollowView g;

    @Nullable
    private BbsLikeListWindow.a h;

    public static final class a implements View.OnClickListener {
        final /* synthetic */ b a;
        final /* synthetic */ UserInfoKS b;

        a(b r1, UserInfoKS r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r3) {
            BbsLikeListWindow.a r4 = b.s(this.a);
            if (r4 == null) goto L10;
            UserInfoKS r0 = this.b;
            if (r0 == null) goto L7;
            Long r1 = Long.valueOf(r0.uid);
        L8:
            r4.jx(r1);
            return;
        L7:
            r1 = null;
            goto L8
        }
    }

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.iv_header);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_header)");
        this.b = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_name)");
        this.c = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.tv_age);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_age)");
        this.d = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.iv_sex);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.iv_sex)");
        this.f = (RecycleImageView) r4;
        View r5 = r3.findViewById(R.id.follow_view);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.follow_view)");
        this.g = (FollowView) r5;
    }

    public static final /* synthetic */ BbsLikeListWindow.a s(b r0) {
        return r0.h;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(UserInfoKS r1) {
        t(r1);
    }

    public void t(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        com.yy.base.imageloader.g.R(this.b, r4.avatar, R.drawable.icon_avatar_default_female);
        this.c.setText(x.b(r4.nick, 30));
        com.yy.base.imageloader.g.Q(this.b, r4.avatar);
        if (r4.sex != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        RecycleImageView r1 = this.f;
        int r2 = R.drawable.icon_profile_card_female;
    L9:
        com.yy.base.imageloader.g.P(r1, r2);
        StringBuilder r3 = new StringBuilder();
        r3.append(m.e(r4.birthday));
        r3.append(", ");
        if (r.e(r4.lastLoginLocation) == true) goto L12;
        String r5 = r4.lastLoginLocation;
    L13:
        r3.append(r5);
        this.d.setText(r3.toString());
        this.itemView.setOnClickListener(new a(this, r4));
        this.g.jc(r4.uid);
        return;
    L12:
        r5 = x0.k(R.string.profile_no_location);
        goto L13
    L8:
        r1 = this.f;
        r2 = R.drawable.icon_profile_card_male;
        goto L9
    L5:
        r0 = false;
        goto L6
    }

    public final void u(@Nullable BbsLikeListWindow.a r1) {
        this.h = r1;
    }
}
