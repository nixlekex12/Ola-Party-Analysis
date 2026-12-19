package com.yy.hiyo.channel.component.setting.adapter.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.databinding.n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends BaseVH<com.yy.hiyo.channel.component.setting.data.i> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final n0 d;

    @Nullable
    private com.yy.hiyo.channel.component.setting.callback.b f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.adapter.viewholder.g$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1346a extends BaseItemBinder<com.yy.hiyo.channel.component.setting.data.i, g> {
            final /* synthetic */ com.yy.hiyo.channel.component.setting.callback.b b;

            C1346a(com.yy.hiyo.channel.component.setting.callback.b r1) {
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
            protected g q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                n0 r8 = n0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…lackListBinding::inflate)");
                g r9 = new g(r8);
                g.x(r9, this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = n0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.component.setting.data.i, g> a(@Nullable com.yy.hiyo.channel.component.setting.callback.b r2) {
            return new C1346a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public g(@NotNull n0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
    }

    private final void A(UserInfoKS r7) {
        if (r7 == null) goto L13;
        this.d.i.setText(r7.nick);
        com.yy.base.imageloader.g.K(this.d.c, r7.avatar, R.drawable.icon_avatar_default_female);
        if (TextUtils.isEmpty(r7.lastLoginLocation) == true) goto L6;
        String r0 = r7.lastLoginLocation;
        String r1 = "userInfoKS.lastLoginLocation";
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, r1);
        this.d.b.setText(x0.l(R.string.hint_member_info_age_local, new Object[]{Integer.valueOf(m.e(r7.birthday)), r0}));
        if (r7.sex != ESexType.ESTFemale.getValue()) goto L10;
        YYImageView r8 = this.d.d;
        int r2 = R.drawable.icon_round_female;
    L11:
        r8.setImageResource(r2);
        return;
    L10:
        r8 = this.d.d;
        r2 = R.drawable.icon_round_male;
        goto L11
    L6:
        r0 = x0.k(R.string.profile_no_location);
        r1 = "getString(R.string.profile_no_location)";
        goto L7
    }

    public static /* synthetic */ void w(g r0, com.yy.hiyo.channel.component.setting.data.i r1, View r2) {
        z(r0, r1, r2);
    }

    public static final /* synthetic */ void x(g r0, com.yy.hiyo.channel.component.setting.callback.b r1) {
        r0.f = r1;
    }

    private static final void z(g r0, com.yy.hiyo.channel.component.setting.data.i r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        com.yy.hiyo.channel.component.setting.callback.b r3 = r0.f;
        if (r3 == null) goto L6;
        r3.a(r1, r0.getAdapterPosition());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.component.setting.data.i) r1);
    }

    public void y(@NotNull final com.yy.hiyo.channel.component.setting.data.i r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        com.yy.hiyo.channel.component.setting.data.g r0 = r9.c();
        A(r0.c());
        ChannelUser r1 = r0.a();
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.roleType);
    L6:
        int r3 = 8;
        if (r2 == null) goto L14;
        if (r2.intValue() != 15) goto L14;
        YYImageView r4 = this.d.f;
        int r5 = R.drawable.icon_group_host;
    L12:
        r4.setImageDrawable(x0.e(r5));
    L26:
        YYImageView r6 = this.d.h;
        if (r0.b() != 1) goto L29;
        r3 = 0;
    L29:
        r6.setVisibility(r3);
        YYTextView r7 = this.d.g;
        if (r9.f() == false) goto L32;
        int r8 = R.string.btn_black_member_added;
    L33:
        r7.setText(x0.k(r8));
        this.d.g.setEnabled(!r9.f());
        YYTextView r10 = this.d.g;
        if (r9.f() == false) goto L36;
        int r11 = R.color.transparent;
    L37:
        r10.setBackground(x0.e(r11));
        YYTextView r12 = this.d.g;
        if (r9.f() == false) goto L40;
        int r13 = R.color.color_999999;
    L41:
        r12.setTextColor(x0.b(r13));
        this.d.g.setOnClickListener(new f(this, r9));
        return;
    L40:
        r13 = R.color.white;
        goto L41
    L36:
        r11 = R.drawable.bg_channel_member_invite;
        goto L37
    L32:
        r8 = R.string.btn_black_member_add;
    L14:
        if (r2 == null) goto L20;
        if (r2.intValue() != 10) goto L20;
        r4 = this.d.f;
        r5 = R.drawable.icon_group_administrator;
    L20:
        if (r2 != null) goto L23;
    L25:
        this.d.f.setVisibility(8);
        goto L26
    L23:
        if (r2.intValue() != 5) goto L25;
        r4 = this.d.f;
        r5 = R.drawable.icon_group_member;
        goto L12
    L5:
        r2 = null;
        goto L6
    }
}
