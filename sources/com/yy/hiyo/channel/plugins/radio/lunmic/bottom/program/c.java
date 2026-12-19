package com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends BaseItemBinder.ViewHolder<AnchorScheduleInfo> {

    @NotNull
    public static final b d = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.databinding.a b;

    @NotNull
    private final d c;

    public static final class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "followStatus");
            d r0 = c.w(this.a);
            AnchorScheduleInfo r1 = this.a.getData();
            Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
            r0.b(r1, r4);
            return com.yy.hiyo.relation.base.follow.view.a.C2278a.a(this, r4);
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<AnchorScheduleInfo, c> {
            final /* synthetic */ d b;

            a(d r1) {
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
            protected c q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.hiyo.channel.plugins.radio.lunmic.databinding.a r4 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.a.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new c(r4, this.b);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<AnchorScheduleInfo, c> a(@NotNull d r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new a(r2);
        }
    }

    static {
        d = new b(null);
    }

    public c(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.databinding.a r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        r2.d.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.a(this));
        r2.f.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.b(this));
        r2.b.setClickInterceptor(new a(this));
    }

    public static /* synthetic */ void s(c r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void t(c r0, View r1) {
        v(r0, r1);
    }

    private static final void u(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        d r3 = r1.c;
        AnchorScheduleInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
    }

    private static final void v(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        d r3 = r1.c;
        AnchorScheduleInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
    }

    public static final /* synthetic */ d w(c r0) {
        return r0.c;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(AnchorScheduleInfo r1) {
        x(r1);
    }

    public void x(@NotNull AnchorScheduleInfo r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        if (getAdapterPosition() != 0) goto L5;
        ViewGroup.LayoutParams r0 = this.b.c.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        r1.i = R.id.timeState;
        r1.h = -1;
    L6:
        com.yy.base.imageloader.g.Q(this.b.d, r7.getUserInfo().avatar);
        this.b.f.setText(r7.getUserInfo().nick);
        this.b.g.setText(r7.getUserInfo().sign);
        this.b.h.setText(r7.getDayShowText());
        if (r7.isNow() == false) goto L9;
        this.b.i.setBackgroundResource(R.drawable.bg_ffc102_20dp);
        YYTextView r2 = this.b.h;
        int r3 = R.color.color_ffc102;
    L10:
        r2.setTextColor(x0.b(r3));
        if (r7.getUid() != com.yy.appbase.account.b.n()) goto L13;
        FollowView r8 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.followView");
        k.E(r8);
        return;
    L13:
        FollowView r4 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.followView");
        k.Y(r4);
        this.b.b.setTextState(1);
        this.b.b.jc(r7.getUid());
        return;
    L9:
        this.b.i.setBackgroundResource(R.drawable.bg_eeeeee_circle);
        r2 = this.b.h;
        r3 = R.color.color_666666;
        goto L10
    L5:
        ViewGroup.LayoutParams r5 = this.b.c.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5;
        r6.h = 0;
        r6.i = -1;
        goto L6
    }
}
