package com.yy.hiyo.channel.module.follow.recommend;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.m;
import com.yy.hiyo.channel.databinding.j3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends BaseVH<com.yy.hiyo.channel.module.follow.recommend.a> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final j3 d;

    @Nullable
    private Function1<? super String, Unit> f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.follow.recommend.b$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1402a extends BaseItemBinder<com.yy.hiyo.channel.module.follow.recommend.a, b> {
            final /* synthetic */ Function1<String, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1402a(Function1<? super String, Unit> r1) {
                this.b = r1;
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
            protected b q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                j3 r8 = j3.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…mendItemBinding::inflate)");
                b r9 = new b(r8);
                r9.y(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = j3.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.follow.recommend.a, b> a(@Nullable Function1<? super String, Unit> r2) {
            return new C1402a(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.follow.recommend.b$b, reason: collision with other inner class name */
    public static final class C1403b implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ b a;
        final /* synthetic */ com.yy.hiyo.channel.module.follow.recommend.a b;

        C1403b(b r1, com.yy.hiyo.channel.module.follow.recommend.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "followStatus");
            if (r4.isFollow() == true) goto L8;
            Function1<String, Unit> r0 = this.a.w();
            if (r0 == null) goto L8;
            r0.invoke(String.valueOf(this.b.a()));
        L8:
            return com.yy.hiyo.relation.base.follow.view.a.C2278a.a(this, r4);
        }
    }

    static {
        g = new a(null);
    }

    public b(@NotNull j3 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((com.yy.hiyo.channel.module.follow.recommend.a) r1);
    }

    @Nullable
    public final Function1<String, Unit> w() {
        return this.f;
    }

    public void x(@NotNull com.yy.hiyo.channel.module.follow.recommend.a r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        if (r8.b() == null) goto L5;
        UserInfo r0 = r8.b();
        Intrinsics.e(r0);
        String r1 = r0.avatar;
        Intrinsics.checkNotNullExpressionValue(r1, "data.userInfo!!.avatar");
        UserInfo r2 = r8.b();
        Intrinsics.e(r2);
        String r3 = r2.nick;
        Intrinsics.checkNotNullExpressionValue(r3, "data.userInfo!!.nick");
        UserInfo r4 = r8.b();
        Intrinsics.e(r4);
        int r5 = (int) r4.sex.longValue();
        UserInfo r6 = r8.b();
        Intrinsics.e(r6);
        String r7 = r6.birthday;
        Intrinsics.checkNotNullExpressionValue(r7, "data.userInfo!!.birthday");
    L12:
        g.C(this.d.d, r1, 50, 50);
        this.d.j.setText(r3);
        if (r5 != ESexType.ESTMale.getValue()) goto L15;
        YYImageView r9 = this.d.f;
        int r10 = R.drawable.icon_channel_game_match_male;
    L16:
        r9.setImageResource(r10);
        this.d.g.setText(String.valueOf(m.e(r7)));
        RelationInfo r11 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r8.a());
        YYView r12 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.divider");
        int r13 = 0;
        if (r11.isFan() == false) goto L19;
        int r14 = 0;
    L20:
        r12.setVisibility(r14);
        YYTextView r15 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.tvDescribe");
        if (r11.isFan() == true) goto L24;
        r13 = 8;
    L24:
        r15.setVisibility(r13);
        this.d.i.uc();
        this.d.i.jc(r8.a());
        this.d.i.setClickInterceptor(new C1403b(this, r8));
        return;
    L19:
        r14 = 8;
        goto L20
    L15:
        r9 = this.d.f;
        r10 = R.drawable.icon_channel_game_match_female;
        goto L16
    L5:
        UserInfoKS r16 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r8.a());
        Intrinsics.checkNotNullExpressionValue(r16, "serviceOf<IUserInfoServi…>().getUserInfo(data.uid)");
        if (f.f(r16) == true) goto L8;
    L10:
        String r17 = r16.avatar;
        String r18 = "{\n                userInfo.avatar\n            }";
    L11:
        Intrinsics.checkNotNullExpressionValue(r17, r18);
        String r19 = r16.nick;
        Intrinsics.checkNotNullExpressionValue(r19, "userInfo.nick");
        r5 = r16.sex;
        String r20 = r16.birthday;
        Intrinsics.checkNotNullExpressionValue(r20, "userInfo.birthday");
        r7 = r20;
        r1 = r17;
        r3 = r19;
        goto L12
    L8:
        if (CommonExtensionsKt.k(r16.avatar3d) == false) goto L10;
        r17 = r16.avatar3d;
        r18 = "{\n                userInfo.avatar3d\n            }";
        goto L11
    }

    public final void y(@Nullable Function1<? super String, Unit> r1) {
        this.f = r1;
    }
}
