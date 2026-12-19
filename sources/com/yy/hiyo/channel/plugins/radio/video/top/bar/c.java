package com.yy.hiyo.channel.plugins.radio.video.top.bar;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.ViewerInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends BaseItemBinder.ViewHolder<ViewerInfo> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.databinding.g b;

    @NotNull
    private final e c;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.video.top.bar.c$a$a, reason: collision with other inner class name */
        public static final class C1652a extends BaseItemBinder<ViewerInfo, c> {
            final /* synthetic */ e b;

            C1652a(e r1) {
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
                com.yy.hiyo.channel.plugins.radio.databinding.g r4 = com.yy.hiyo.channel.plugins.radio.databinding.g.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new c(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<ViewerInfo, c> a(@NotNull e r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1652a(r2);
        }

        public final void b(@NotNull com.yy.hiyo.channel.plugins.radio.databinding.g r3) {
            Intrinsics.checkNotNullParameter(r3, "vb");
            r3.d.setVisibility(4);
            YYTextView r0 = r3.c;
            r0.setBackgroundResource(R.drawable.bg_cc000000_5dp);
            r0.setTextColor(x0.b(R.color.color_ccffffff));
            CircleImageView r4 = r3.b;
            if (r4.getBorderWidth() == 0) goto L6;
            r4.setBorderWidth(0);
            return;
        }

        public final void c(@NotNull com.yy.hiyo.channel.plugins.radio.databinding.g r6, @NotNull ViewerInfo r7, int r8) {
            Intrinsics.checkNotNullParameter(r6, "vb");
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
            Integer r9 = r7.contribution;
            Intrinsics.checkNotNullExpressionValue(r9, "data.contribution");
            if (r9.intValue() <= 0) goto L5;
            r6.d.setVisibility(0);
        L6:
            if (r8 != 0) goto L8;
            int r10 = x0.b(R.color.color_f5a623);
            int r11 = x0.b(R.color.color_ffb717);
            int r1 = R.drawable.bg_black_5dp_f5a623;
            int r2 = R.drawable.icon_top_video_ranking1;
        L12:
            CircleImageView r3 = r6.b;
            if (r6.d.getVisibility() != 0) goto L21;
            if (r3.getBorderWidth() != 0) goto L18;
            r3.setBorderWidth(w0.d(0.5f));
        L18:
            if (r3.getBorderColor() == r10) goto L23;
            r3.setBorderColor(r10);
        L23:
            YYTextView r12 = r6.c;
            r12.setBackgroundResource(r1);
            r12.setTextColor(r11);
            r6.d.setImageResource(r2);
            return;
        L21:
            if (r3.getBorderWidth() == 0) goto L23;
            r3.setBorderWidth(0);
            goto L23
        L8:
            if (r8 == 1) goto L10;
            r10 = x0.b(R.color.color_ff9449);
            r11 = r10;
            r1 = R.drawable.bg_black_5dp_ff9449;
            r2 = R.drawable.icon_top_video_ranking3;
            goto L12
        L10:
            r10 = x0.b(R.color.color_9fddff);
            r11 = r10;
            r1 = R.drawable.bg_black_5dp_9fddff;
            r2 = R.drawable.icon_top_video_ranking2;
            goto L12
        L5:
            r6.d.setVisibility(4);
            goto L6
        }
    }

    static {
        d = new a(null);
    }

    public c(@NotNull com.yy.hiyo.channel.plugins.radio.databinding.g r2, @NotNull e r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        r2.d.setVisibility(4);
        YYTextView r4 = r2.c;
        r4.setText("0");
        r4.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        r2.b.setOnClickListener(new b(this));
    }

    public static /* synthetic */ void s(c r0, View r1) {
        t(r0, r1);
    }

    private static final void t(c r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Long r7 = r5.getData().uid;
        Intrinsics.checkNotNullExpressionValue(r7, "data.uid");
        if (r7.longValue() >= 0) goto L5;
        return;
    L5:
        e r8 = r5.c;
        Long r9 = r5.getData().uid;
        Intrinsics.checkNotNullExpressionValue(r9, "data.uid");
        r8.a(r9.longValue());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(ViewerInfo r1) {
        u(r1);
    }

    public void u(@NotNull ViewerInfo r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        int r0 = getAdapterPosition();
        if (r0 >= 3) goto L5;
        Long r2 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "data.uid");
        this.c.b(new com.yy.hiyo.channel.plugins.radio.video.top.bar.a(r2.longValue(), new WeakReference(this.b)), r0);
        d.c(this.b, r7, r0);
    L6:
        Integer r1 = r7.contribution;
        Intrinsics.checkNotNullExpressionValue(r1, "data.contribution");
        if (r1.intValue() <= 0) goto L9;
        YYTextView r3 = this.b.c;
        int r4 = 0;
    L10:
        r3.setVisibility(r4);
        CircleImageView r5 = this.b.b;
        if (TextUtils.isEmpty(r7.avatar) == false) goto L13;
        CircleImageView r6 = this.b.b;
        String r8 = "";
    L14:
        com.yy.base.imageloader.g.R(r6, r8, R.drawable.icon_avatar_default_male);
        this.b.c.setText(s0.a.d(r7.contribution.intValue()));
        return;
    L13:
        r6 = this.b.b;
        r8 = r7.avatar + x1.t(75, true);
        goto L14
    L9:
        r3 = this.b.c;
        r4 = 4;
        goto L10
    L5:
        d.b(this.b);
        goto L6
    }
}
