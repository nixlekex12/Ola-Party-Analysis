package com.yy.hiyo.pk.video.business.invite.vh;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.pksys.PkRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends BaseItemBinder.ViewHolder<com.yy.hiyo.pk.video.data.entity.j> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final com.yy.hiyo.pk.databinding.j b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.invite.vh.t$a$a, reason: collision with other inner class name */
        public static final class C2224a extends BaseItemBinder<com.yy.hiyo.pk.video.data.entity.j, t> {
            C2224a() {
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
            protected t q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.hiyo.pk.databinding.j r5 = com.yy.hiyo.pk.databinding.j.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new t(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.pk.video.data.entity.j, t> a() {
            return new C2224a();
        }
    }

    static {
        c = new a(null);
    }

    public t(@NotNull com.yy.hiyo.pk.databinding.j r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    @SuppressLint({"SetTextI18n"})
    public void s(@NotNull com.yy.hiyo.pk.video.data.entity.j r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        if (r7.g() != 1) goto L5;
        YYTextView r0 = this.b.c;
        int r1 = R.string.videopk_record_pk_type1;
    L6:
        r0.setText(x0.k(r1));
        RecycleImageView r2 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.videoPkRecordStateIv");
        com.yy.weight.extensions.k.Y(r2);
        int r3 = r7.e();
        if (r3 != PkRes.Win.getValue()) goto L11;
        RecycleImageView r4 = this.b.b;
        int r5 = R.drawable.icon_pk_level_record_win;
    L9:
        r4.setImageResource(r5);
    L17:
        CircleImageView r6 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.videoPkUser1Iv");
        com.yy.weight.extensions.k.q(r6, r7.c().avatar, 40, 40);
        this.b.j.setText(r7.c().nick);
        CircleImageView r8 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.videoPkUser2Iv");
        com.yy.weight.extensions.k.q(r8, r7.d().avatar, 40, 40);
        this.b.l.setText(r7.d().nick);
        YYTextView r9 = this.b.g;
        StringBuilder r10 = new StringBuilder();
        r10.append('+');
        r10.append(r7.f());
        r9.setText(r10.toString());
        YYTextView r11 = this.b.d;
        StringBuilder r12 = new StringBuilder();
        r12.append('+');
        r12.append(r7.b());
        r11.setText(r12.toString());
        long r13 = r7.b();
        YYTextView r14 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.videoPkResultExtraTv");
        if (r13 <= 0) goto L20;
        com.yy.weight.extensions.k.Y(r14);
    L21:
        this.b.h.setText(s1.o(r7.a() * ((long) 1000), "%04d-%02d-%02d %02d:%02d"));
        return;
    L20:
        com.yy.weight.extensions.k.E(r14);
        goto L21
    L11:
        if (r3 != PkRes.Lose.getValue()) goto L14;
        r4 = this.b.b;
        r5 = R.drawable.icon_pk_level_record_lose;
        goto L9
    L14:
        if (r3 != PkRes.Tie.getValue()) goto L16;
        r4 = this.b.b;
        r5 = R.drawable.icon_pk_level_record_tie;
        goto L9
    L16:
        RecycleImageView r15 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.videoPkRecordStateIv");
        com.yy.weight.extensions.k.J(r15);
        goto L17
    L5:
        r0 = this.b.c;
        r1 = R.string.videopk_record_pk_type2;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.pk.video.data.entity.j r1) {
        s(r1);
    }
}
