package com.duowan.hiyo.dress.innner.business.send.dialog;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class e extends BaseItemBinder.ViewHolder<com.yy.hiyo.relation.base.friend.data.a> {

    @NotNull
    private final com.duowan.hiyo.dress.databinding.a b;

    @NotNull
    private final Function1<UserInfoKS, Unit> c;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull ViewGroup r2, @NotNull com.duowan.hiyo.dress.databinding.a r3, @NotNull Function1<? super UserInfoKS, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r3.b());
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ e(ViewGroup r1, com.duowan.hiyo.dress.databinding.a r2, Function1 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = com.duowan.hiyo.dress.databinding.a.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void s(e r0, com.yy.hiyo.relation.base.friend.data.a r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(e r0, com.yy.hiyo.relation.base.friend.data.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.c.invoke(r1.a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.relation.base.friend.data.a r1) {
        t(r1);
    }

    public void t(@NotNull final com.yy.hiyo.relation.base.friend.data.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if (TextUtils.isEmpty(r4.a().avatar3d) == true) goto L5;
        String r0 = r4.a().avatar3d;
    L6:
        g.C(this.b.d, r0, 50, 50);
        if (r4.a().sex != 1) goto L9;
        YYImageView r1 = this.b.f;
        int r2 = R.drawable.dress_mall_icon_friends_list_gender_male;
    L10:
        r1.setImageResource(r2);
        this.b.i.setText(r4.a().nick);
        this.b.g.setText(String.valueOf(m.e(r4.a().birthday)));
        this.b.h.setText(r4.a().region);
        this.b.b.setOnClickListener(new d(this, r4));
        return;
    L9:
        r1 = this.b.f;
        r2 = R.drawable.dress_mall_icon_friends_list_gender_female;
        goto L10
    L5:
        r0 = r4.a().avatar;
        goto L6
    }
}
