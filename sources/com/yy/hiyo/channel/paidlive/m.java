package com.yy.hiyo.channel.paidlive;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class m extends BaseItemBinder.a<com.yy.hiyo.channel.paidlive.a> {

    @NotNull
    public static final a d = null;

    @Nullable
    private final b b;

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.o c;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.paidlive.m$a$a, reason: collision with other inner class name */
        public static final class C1539a extends BaseItemBinder<com.yy.hiyo.channel.paidlive.a, m> {
            final /* synthetic */ b b;

            C1539a(b r1) {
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
            protected m q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
                Intrinsics.checkNotNullParameter(r7, "inflater");
                Intrinsics.checkNotNullParameter(r8, "parent");
                return new m(r8, this.b, null, 4, null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.paidlive.a, m> a(@Nullable b r2) {
            return new C1539a(r2);
        }
    }

    static {
        d = new a(null);
    }

    public m(@NotNull ViewGroup r2, @Nullable b r3, @NotNull com.yy.hiyo.channel.base.databinding.o r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r4, "binding");
        super(r4.b());
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ m(ViewGroup r1, b r2, com.yy.hiyo.channel.base.databinding.o r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = com.yy.hiyo.channel.base.databinding.o.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void v(m r0, com.yy.hiyo.channel.paidlive.a r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(m r0, com.yy.hiyo.channel.paidlive.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        b r3 = r0.b;
        if (r3 == null) goto L6;
        r3.l(r1);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.channel.paidlive.a) r1);
    }

    public void w(@NotNull final com.yy.hiyo.channel.paidlive.a r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        if (Intrinsics.c(r8.a(), "custom") == true) goto L5;
    L8:
        YYTextView r0 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvNum");
        com.yy.weight.extensions.k.Y(r0);
        if (r8.b() != 0) goto L11;
        YYImageView r1 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.icon");
        com.yy.weight.extensions.k.E(r1);
        this.c.d.setText(R.string.short_tips_free);
        YYTextView r2 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvNum");
        r2.setPaddingRelative(w0.d(22), r2.getPaddingTop(), r2.getPaddingEnd(), r2.getPaddingBottom());
    L12:
        YYTextView r3 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvCustom");
        com.yy.weight.extensions.k.E(r3);
        YYTextView r4 = this.c.d;
    L7:
        r4.setSelected(r8.c());
        u(new l(this, r8));
        return;
    L11:
        YYTextView r5 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvNum");
        r5.setPaddingRelative(w0.d(44), r5.getPaddingTop(), r5.getPaddingEnd(), r5.getPaddingBottom());
        YYImageView r6 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.icon");
        com.yy.weight.extensions.k.Y(r6);
        this.c.d.setText(String.valueOf(r8.b()));
        goto L12
    L5:
        if (r8.b() > 0) goto L8;
        YYTextView r7 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvNum");
        com.yy.weight.extensions.k.E(r7);
        YYImageView r9 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.icon");
        com.yy.weight.extensions.k.E(r9);
        YYTextView r10 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.tvCustom");
        com.yy.weight.extensions.k.Y(r10);
        r4 = this.c.c;
        goto L7
    }
}
