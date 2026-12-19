package com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.weight.FlowLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.plugins.radio.lunmic.data.c> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.databinding.g b;
    private final boolean c;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.lunmic.bottom.tabs.o$a$a, reason: collision with other inner class name */
        public static final class C1633a extends BaseItemBinder<com.yy.hiyo.channel.plugins.radio.lunmic.data.c, o> {
            final /* synthetic */ boolean b;
            final /* synthetic */ q c;

            C1633a(boolean r1, q r2) {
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
            protected o q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.hiyo.channel.plugins.radio.lunmic.databinding.g r5 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.g.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new o(r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.plugins.radio.lunmic.data.c, o> a(boolean r2, @NotNull q r3) {
            Intrinsics.checkNotNullParameter(r3, "clickListener");
            return new C1633a(r2, r3);
        }
    }

    static {
        d = new a(null);
    }

    public o(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.databinding.g r2, boolean r3, @NotNull final q r4) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        r2.f.setOnClickListener(new m(r4, this));
        r2.i.setOnClickListener(new n(this, r4));
    }

    public static /* synthetic */ void s(q r0, o r1, View r2) {
        u(r0, r1, r2);
    }

    public static /* synthetic */ void t(o r0, q r1, View r2) {
        v(r0, r1, r2);
    }

    private static final void u(q r0, o r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$listener");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.plugins.radio.lunmic.data.c r3 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        r0.a(r3);
    }

    private static final void v(o r2, q r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$listener");
        if (r2.getData().d() == true) goto L6;
        Long r5 = r2.getData().b().uid;
        Intrinsics.checkNotNullExpressionValue(r5, "data.userInfo.uid");
        r3.b(r5.longValue());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.plugins.radio.lunmic.data.c r1) {
        w(r1);
    }

    public void w(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.data.c r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        com.yy.base.imageloader.g.Q(this.b.f, r6.b().avatar);
        this.b.k.setText(r6.b().nick);
        this.b.h.setText(String.valueOf(getAdapterPosition() + 1));
        Long r0 = r6.b().sex;
        if (r0 != null) goto L6;
    L8:
        this.b.d.setImageResource(R.drawable.icon_round_male);
        YYLinearLayout r1 = this.b.c;
        int r2 = R.drawable.bg_channel_online_age_and_sex_male;
    L9:
        r1.setBackgroundResource(r2);
        int r3 = com.yy.base.utils.m.e(r6.b().birthday);
        this.b.b.setText(String.valueOf(r3));
        com.yy.hiyo.channel.plugins.radio.lunmic.bottom.d r4 = com.yy.hiyo.channel.plugins.radio.lunmic.bottom.d.a;
        FlowLayout r5 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.medalsFlowLayout");
        r4.c(r6, r5);
        if (this.c == false) goto L12;
        YYImageView r7 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.iconOperationIv");
        com.yy.weight.extensions.k.Y(r7);
    L14:
        if (r6.d() == false) goto L16;
        YYImageView r8 = this.b.i;
        int r9 = R.drawable.icon_loop_mic_sort;
    L17:
        r8.setImageResource(r9);
        return;
    L16:
        r8 = this.b.i;
        r9 = R.drawable.ico_invite_delete;
        goto L17
    L12:
        YYImageView r10 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.iconOperationIv");
        com.yy.weight.extensions.k.E(r10);
        goto L14
    L6:
        if (r0.longValue() != 0) goto L8;
        this.b.d.setImageResource(R.drawable.icon_round_female);
        r1 = this.b.c;
        r2 = R.drawable.bg_channel_online_age_and_sex_female;
        goto L9
    }
}
