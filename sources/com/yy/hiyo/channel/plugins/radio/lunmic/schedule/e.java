package com.yy.hiyo.channel.plugins.radio.lunmic.schedule;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends BaseItemBinder.ViewHolder<AnchorScheduleInfo> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.databinding.c b;

    @NotNull
    private final h c;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.lunmic.schedule.e$a$a, reason: collision with other inner class name */
        public static final class C1635a extends BaseItemBinder<AnchorScheduleInfo, e> {
            final /* synthetic */ h b;

            C1635a(h r1) {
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
            protected e q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.hiyo.channel.plugins.radio.lunmic.databinding.c r4 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.c.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new e(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<AnchorScheduleInfo, e> a(@NotNull h r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1635a(r2);
        }
    }

    static {
        d = new a(null);
    }

    public e(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.databinding.c r2, @NotNull h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        RoundImageView r4 = r2.c;
        if (r4 == null) goto L5;
        r4.setOnClickListener(new b(this));
    L5:
        YYImageView r5 = r2.d;
        if (r5 == null) goto L8;
        r5.setOnClickListener(new c(this));
    L8:
        YYImageView r6 = r2.f;
        if (r6 == null) goto L12;
        r6.setOnClickListener(new d(this));
        return;
    }

    public static /* synthetic */ void s(e r0, View r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void t(e r0, View r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void u(e r0, View r1) {
        v(r0, r1);
    }

    private static final void v(e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        h r3 = r1.c;
        AnchorScheduleInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
    }

    private static final void w(e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        h r3 = r1.c;
        AnchorScheduleInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.c(r4);
    }

    private static final void x(e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        h r3 = r1.c;
        AnchorScheduleInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.d(r4);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(AnchorScheduleInfo r1) {
        y(r1);
    }

    public void y(@NotNull AnchorScheduleInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        if (getAdapterPosition() != 0) goto L5;
        ViewGroup.LayoutParams r0 = this.b.b.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        r1.i = R.id.timeState;
        r1.h = -1;
    L6:
        com.yy.base.imageloader.g.Q(this.b.c, r4.getUserInfo().avatar);
        this.b.g.setText(r4.getUserInfo().nick);
        this.b.h.setText(r4.getFormatTime());
        this.b.i.setBackgroundResource(R.drawable.bg_eeeeee_circle);
        this.b.h.setTextColor(x0.b(R.color.color_666666));
        return;
    L5:
        ViewGroup.LayoutParams r2 = this.b.b.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
        r3.h = 0;
        r3.i = -1;
        goto L6
    }
}
