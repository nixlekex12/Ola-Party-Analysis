package com.yy.hiyo.pk.video.business.invite.vh;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends BaseItemBinder.ViewHolder<com.yy.hiyo.pk.video.data.entity.i> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final com.yy.hiyo.pk.databinding.k b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.invite.vh.s$a$a, reason: collision with other inner class name */
        public static final class C2223a extends BaseItemBinder<com.yy.hiyo.pk.video.data.entity.i, s> {
            C2223a() {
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
            protected s q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.hiyo.pk.databinding.k r5 = com.yy.hiyo.pk.databinding.k.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new s(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.pk.video.data.entity.i, s> a() {
            return new C2223a();
        }
    }

    static {
        c = new a(null);
    }

    public s(@NotNull com.yy.hiyo.pk.databinding.k r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b());
        this.b = r3;
        YYTextView r0 = r3.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.rewardRecordTotalTv");
        com.yy.weight.extensions.k.H(r0);
        YYTextView r1 = r3.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.rewardRecordCurTv");
        com.yy.weight.extensions.k.H(r1);
        YYTextView r2 = r3.i;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.rewardRecordTotalPkWinRateTv");
        com.yy.weight.extensions.k.H(r2);
        YYTextView r4 = r3.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.rewardRecordCurPkWinRateTv");
        com.yy.weight.extensions.k.H(r4);
    }

    @SuppressLint({"SetTextI18n"})
    public void s(@NotNull com.yy.hiyo.pk.video.data.entity.i r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        this.b.k.setText(String.valueOf(r9.c()));
        this.b.f.setText(String.valueOf(r9.a()));
        d0 r0 = d0.a;
        float r3 = 100;
        String r1 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(r9.d() * r3)}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "format(format, *args)");
        this.b.i.setText(r1 + '%');
        String r10 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(r9.b() * r3)}, 1));
        Intrinsics.checkNotNullExpressionValue(r10, "format(format, *args)");
        this.b.c.setText(r10 + '%');
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.pk.video.data.entity.i r1) {
        s(r1);
    }
}
