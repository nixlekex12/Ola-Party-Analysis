package com.yy.hiyo.wallet.prop.common.pannel.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.a1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.textview.MarqueeTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends RecyclerView.Adapter<b> implements com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b {

    @NotNull
    public static final a l = null;

    @NotNull
    private final List<com.yy.hiyo.wallet.base.revenue.gift.param.b> i;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c j;
    private int k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b extends RecyclerView.a0 {

        @NotNull
        private final YYConstraintLayout b;

        @NotNull
        private final MarqueeTextView c;

        @NotNull
        private final YYTextView d;

        @NotNull
        private final YYView f;

        @NotNull
        private final CircleImageView g;

        @NotNull
        private final YYTextView h;

        @NotNull
        private final RecycleImageView i;

        @Nullable
        private com.yy.hiyo.wallet.base.revenue.gift.param.b j;

        @NotNull
        private final com.yy.base.event.kvo.helper.a k;
        final /* synthetic */ d l;

        public b(@NotNull final d r4, View r5) {
            Intrinsics.checkNotNullParameter(r5, "itemView");
            this.l = r4;
            super(r5);
            this.k = new com.yy.base.event.kvo.helper.a(this);
            View r0 = r5.findViewById(R.id.clBg);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.clBg)");
            YYConstraintLayout r1 = (YYConstraintLayout) r0;
            this.b = r1;
            View r2 = r5.findViewById(R.id.userNick);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.userNick)");
            this.c = (MarqueeTextView) r2;
            View r3 = r5.findViewById(R.id.hostLabel);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.hostLabel)");
            this.d = (YYTextView) r3;
            View r6 = r5.findViewById(R.id.endView);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.endView)");
            this.f = (YYView) r6;
            View r7 = r5.findViewById(R.id.riv_avatar);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.riv_avatar)");
            this.g = (CircleImageView) r7;
            View r8 = r5.findViewById(R.id.tv_number);
            Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tv_number)");
            this.h = (YYTextView) r8;
            View r9 = r5.findViewById(R.id.cp_img);
            Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.cp_img)");
            this.i = (RecycleImageView) r9;
            r1.setBackground(x0.e(d.r(r4)));
            r5.setOnClickListener(new e(this, r4));
        }

        public static /* synthetic */ void s(b r0, d r1, View r2) {
            t(r0, r1, r2);
        }

        private static final void t(b r0, d r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "this$1");
            com.yy.hiyo.wallet.base.revenue.gift.param.b r3 = r0.j;
            if (r3 == null) goto L10;
            Intrinsics.e(r3);
            if (r3.c() != null) goto L7;
            return;
        L7:
            if (d.s(r1) == null) goto L12;
            com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c r4 = d.s(r1);
            Intrinsics.e(r4);
            r4.L(r0.j);
            return;
        L12:
            return;
        }

        @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
        public final void onAvatar(@NotNull com.yy.base.event.kvo.b r4) {
            Intrinsics.checkNotNullParameter(r4, "eventIntent");
            com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = this.j;
            Intrinsics.e(r0);
            if (r0.b() != ESexType.ESTFemale.getValue()) goto L5;
            int r1 = R.drawable.icon_avatar_default_female;
        L6:
            g.D(this.g, (String) r4.n(""), 22, 22, r1);
            return;
        L5:
            r1 = R.drawable.icon_avatar_default_male;
            goto L6
        }

        @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
        public final void onNick(@NotNull com.yy.base.event.kvo.b r3) {
            Intrinsics.checkNotNullParameter(r3, "eventIntent");
            this.c.setText((CharSequence) r3.n(""));
        }

        public final void u(@NotNull com.yy.hiyo.wallet.base.revenue.gift.param.b r6) {
            Intrinsics.checkNotNullParameter(r6, "giftUserInfo");
            this.j = r6;
            int r1 = 0;
            if (r6.f() == false) goto L5;
            this.i.setVisibility(0);
        L7:
            if (r6.g() == false) goto L28;
            this.g.setAlpha(1.0f);
            this.b.setBackground(x0.e(d.r(this.l)));
            MarqueeTextView r0 = this.c;
            if (r6.h() == false) goto L11;
            int r4 = 8;
        L12:
            r0.setVisibility(r4);
            if (r6.e() != 1) goto L23;
            YYTextView r2 = this.d;
            if (r6.h() == false) goto L17;
            int r5 = 8;
        L18:
            r2.setVisibility(r5);
            YYView r3 = this.f;
            if (r6.h() == false) goto L21;
            int r7 = 8;
        L22:
            r3.setVisibility(r7);
        L24:
            YYTextView r8 = this.h;
            if (r6.h() == true) goto L29;
            r1 = 8;
        L29:
            r8.setVisibility(r1);
            if (r6.e() != 1) goto L34;
            this.h.setText("");
            YYTextView r9 = this.h;
            int r10 = R.drawable.new_gift_icon_host;
        L32:
            r9.setBackgroundResource(r10);
            this.k.d(r6.c());
            return;
        L34:
            if (d.s(this.l) == null) goto L36;
            YYTextView r11 = this.h;
            com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c r12 = d.s(this.l);
            Intrinsics.e(r12);
            String r13 = String.valueOf(r12.s0(r6));
        L37:
            r11.setText(r13);
            if (r6.b() != ESexType.ESTFemale.getValue()) goto L40;
            r9 = this.h;
            r10 = R.drawable.shape_receiver_bg_woman;
            goto L32
        L40:
            r9 = this.h;
            r10 = R.drawable.shape_receiver_bg_man;
            goto L32
        L36:
            r11 = this.h;
            r13 = "0";
            goto L37
        L21:
            r7 = 4;
            goto L22
        L17:
            r5 = 0;
            goto L18
        L23:
            this.d.setVisibility(8);
            this.f.setVisibility(8);
            goto L24
        L11:
            r4 = 0;
            goto L12
        L28:
            this.g.setAlpha(0.7f);
            this.b.setBackground(null);
            this.c.setVisibility(8);
            this.d.setVisibility(8);
            this.f.setVisibility(8);
            r8 = this.h;
            goto L29
        L5:
            this.i.setVisibility(8);
            goto L7
        }
    }

    static {
        l = new a(null);
    }

    public d(int r1) {
        this.k = r1;
        this.i = new ArrayList();
    }

    public static final /* synthetic */ int r(d r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c s(d r0) {
        return r0.j;
    }

    private final int t() {
        if (r.f(this.i) == true) goto L8;
        int r0 = w0.d(6.0f);
        if (this.i.size() >= 8) goto L10;
        return r0;
    L10:
        return Math.max((a1.f().m() - (w0.d(38.0f) * 8)) / 9, r0);
    L8:
        return 0;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public void f() {
        notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    @NotNull
    public List<com.yy.hiyo.wallet.base.revenue.gift.param.b> getData() {
        return this.i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (r.f(this.i) == false) goto L6;
        return 0;
    L6:
        return this.i.size();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    @NotNull
    public RecyclerView.Adapter<b> j() {
        return this;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public void k(int r1) {
        notifyItemChanged(r1);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public void m(int r1) {
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public void n(@Nullable com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c r1) {
        this.j = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        u((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return v(r1, r2);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public void p(@Nullable List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r1) {
        setData(r1);
    }

    public final void setData(@Nullable List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r4) {
        this.i.clear();
        if (r.f(r4) == false) goto L11;
        return;
    L11:
        Intrinsics.e(r4);     // Catch: Exception -> L10
        Iterator<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r5 = r4.iterator();     // Catch: Exception -> L10
    L6:
        if (r5.hasNext() == false) goto L16;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = r5.next();     // Catch: Exception -> L10
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r1 = this.i;     // Catch: Exception -> L10
        Intrinsics.e(r0);     // Catch: Exception -> L10
        Object r2 = r0.clone();     // Catch: Exception -> L10
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.revenue.gift.param.GiftUserInfo");     // Catch: Exception -> L10
        r1.add((com.yy.hiyo.wallet.base.revenue.gift.param.b) r2);     // Catch: Exception -> L10
    L16:
        return;
    }

    public void u(@NotNull b r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        com.yy.hiyo.wallet.base.revenue.gift.param.b r5 = this.i.get(r4);
        if (r5 != null) goto L6;
        m.d("GiftReceiversAdapter", "onBindViewHolder giftUserInfo is null", new Object[0]);
        return;
    L6:
        ViewGroup.LayoutParams r0 = r3.itemView.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams r1 = (RecyclerView.LayoutParams) r0;
        r1.setMarginStart(t());
        r3.itemView.setLayoutParams(r1);
        r3.u(r5);
    }

    @NotNull
    public b v(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.item_new_gift_receiver_header, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        return new b(this, r5);
    }
}
