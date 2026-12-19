package com.yy.hiyo.wallet.prop.common.pannel.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.c3;
import com.yy.appbase.unifyconfig.config.d3;
import com.yy.appbase.unifyconfig.config.o3;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.uinfo.api.uinfo.ESexType;

/* JADX INFO: loaded from: classes9.dex */
public class c extends RecyclerView.Adapter<a> implements com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b {
    private final List<com.yy.hiyo.wallet.base.revenue.gift.param.b> i;
    private com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c j;
    private int k;
    private boolean l;

    public class a extends RecyclerView.a0 {
        private final CircleImageView b;
        private final YYTextView c;
        private final YYImageView d;
        private final RecycleImageView f;
        private com.yy.hiyo.wallet.base.revenue.gift.param.b g;
        private final com.yy.base.event.kvo.helper.a h;
        final /* synthetic */ c i;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.common.pannel.adapter.c$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC2507a implements View.OnClickListener {
            final /* synthetic */ c a;
            final /* synthetic */ a b;

            ViewOnClickListenerC2507a(a r1, c r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r2) {
                if (a.s(this.b) != null) goto L5;
                return;
            L5:
                if (a.s(this.b).c() != null) goto L7;
                return;
            L7:
                if (c.t(this.b.i) == null) goto L12;
                c.t(this.b.i).L(a.s(this.b));
                return;
            }
        }

        public a(c r5, View r6) {
            this.i = r5;
            super(r6);
            this.h = new com.yy.base.event.kvo.helper.a(this);
            CircleImageView r0 = (CircleImageView) r6.findViewById(R.id.riv_avatar);
            this.b = r0;
            YYTextView r1 = (YYTextView) r6.findViewById(R.id.tv_number);
            this.c = r1;
            YYImageView r2 = (YYImageView) r6.findViewById(R.id.avatar_border_img);
            this.d = r2;
            this.f = (RecycleImageView) r6.findViewById(R.id.cp_img);
            r2.setBackgroundResource(c.r(r5));
            if (c.s(r5) == false) goto L10;
            r0.setBorderWidth(w0.d(1.5f));
            ViewGroup.LayoutParams r3 = r1.getLayoutParams();
            if ((r3 instanceof FrameLayout.LayoutParams) == false) goto L10;
            int r4 = w0.d(3.0f);
            FrameLayout.LayoutParams r7 = (FrameLayout.LayoutParams) r3;
            if (e0.i() == false) goto L9;
            r7.setMargins(r4, 0, 0, r4);
            goto L10
        L9:
            r7.setMargins(0, 0, r4, r4);
        L10:
            r6.setOnClickListener(new ViewOnClickListenerC2507a(this, r5));
        }

        static /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.param.b s(a r0) {
            return r0.g;
        }

        private void v(int r3, int r4) {
            ViewGroup.LayoutParams r0 = this.itemView.getLayoutParams();
            if (r0 == null) goto L5;
            r0.width = r3;
            this.itemView.setLayoutParams(r0);
        L5:
            ViewGroup.LayoutParams r1 = this.b.getLayoutParams();
            if (r1 == null) goto L8;
            r1.width = r4;
            r1.height = r4;
            this.b.setLayoutParams(r1);
        L8:
            ViewGroup.LayoutParams r5 = this.d.getLayoutParams();
            if (r5 == null) goto L11;
            r5.width = r3;
            r5.height = r3;
            this.d.setLayoutParams(r5);
        L11:
            ViewGroup.LayoutParams r6 = this.f.getLayoutParams();
            if (r6 == null) goto L15;
            r6.width = r3;
            r6.height = r3;
            this.f.setLayoutParams(r6);
            return;
        }

        @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
        public void onAvatar(com.yy.base.event.kvo.b r4) {
            if (c.s(this.i) == false) goto L5;
            return;
        L5:
            if (this.g.b() != ESexType.ESTFemale.getValue()) goto L7;
            int r0 = R.drawable.icon_avatar_default_female;
        L8:
            g.D(this.b, (String) r4.n(""), 22, 22, r0);
            return;
        L7:
            r0 = R.drawable.icon_avatar_default_male;
            goto L8
        }

        @KvoMethodAnnotation(name = "avatar3d", sourceClass = UserInfoKS.class, thread = 1)
        public void onAvatar3d(com.yy.base.event.kvo.b r7) {
            if (c.s(this.i) == true) goto L5;
            return;
        L5:
            if (this.g != null) goto L8;
            m.d("GiftReceiversAdapter", "onAvatar3d mGiftUserInfo is null", new Object[0]);
            return;
        L8:
            String r8 = (String) r7.n("");
            int r0 = this.g.b();
            ESexType r3 = ESexType.ESTFemale;
            if (r0 != r3.getValue()) goto L11;
            int r1 = R.drawable.icon_avatar_default_female;
        L13:
            if (TextUtils.isEmpty(r8) == true) goto L16;
            g.D(this.b, r8, 22, 22, r1);
            return;
        L16:
            com.yy.appbase.unifyconfig.config.a r9 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEFAULT_GENDER_DRESS);
            if ((r9 instanceof c3) == false) goto L30;
            d3 r10 = ((c3) r9).a();
            if (this.g.b() != r3.getValue()) goto L23;
            o3 r11 = r10.a();
        L21:
            String r12 = r11.a();
            if (TextUtils.isEmpty(r12) == false) goto L29;
            m.d("GiftReceiversAdapter", "onAvatar3d url is null", new Object[0]);
        L31:
            g.Z(r1, this.b, com.yy.base.imageloader.d.a());
            return;
        L29:
            g.D(this.b, r12, 22, 22, r1);
            return;
        L23:
            if (this.g.b() != ESexType.ESTMale.getValue()) goto L25;
            r11 = r10.b();
            goto L21
        L25:
            r11 = r10.c();
            goto L21
        L30:
            m.d("GiftReceiversAdapter", "onAvatar3d config is null", new Object[0]);
            goto L31
        L11:
            r1 = R.drawable.icon_avatar_default_male;
            goto L13
        }

        void t() {
            v(w0.d(36.0f), w0.d(33.0f));
        }

        public void u(@NonNull com.yy.hiyo.wallet.base.revenue.gift.param.b r4) {
            this.g = r4;
            int r1 = 0;
            if (r4.f() == false) goto L5;
            this.f.setVisibility(0);
        L7:
            if (r4.g() == false) goto L9;
            this.b.setAlpha(1.0f);
            YYImageView r0 = this.d;
        L10:
            r0.setVisibility(r1);
            if (r4.e() != 1) goto L15;
            this.c.setText("");
            YYTextView r2 = this.c;
            int r3 = R.drawable.icon_host;
        L13:
            r2.setBackgroundResource(r3);
            this.h.d(r4.c());
            return;
        L15:
            if (c.t(this.i) == null) goto L17;
            YYTextView r5 = this.c;
            String r6 = String.valueOf(c.t(this.i).s0(r4));
        L18:
            r5.setText(r6);
            if (r4.b() != ESexType.ESTFemale.getValue()) goto L21;
            r2 = this.c;
            r3 = R.drawable.shape_receiver_bg_woman;
            goto L13
        L21:
            r2 = this.c;
            r3 = R.drawable.shape_receiver_bg_man;
            goto L13
        L17:
            r5 = this.c;
            r6 = "0";
            goto L18
        L9:
            this.b.setAlpha(0.7f);
            r0 = this.d;
            r1 = 4;
            goto L10
        L5:
            this.f.setVisibility(8);
            goto L7
        }
    }

    public c(int r1) {
        this.k = r1;
        this.i = new ArrayList();
    }

    static /* synthetic */ int r(c r0) {
        return r0.k;
    }

    static /* synthetic */ boolean s(c r0) {
        return r0.l;
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c t(c r0) {
        return r0.j;
    }

    private int u() {
        if (r.f(this.i) == false) goto L5;
        return 0;
    L5:
        if (this.l == true) goto L7;
        int r0 = w0.d(6.0f);
        if (this.i.size() >= 8) goto L12;
        return r0;
    L12:
        return Math.max((a1.f().m() - (w0.d(38.0f) * 8)) / 9, r0);
    L7:
        return w0.d(4.0f);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public void f() {
        notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public List<com.yy.hiyo.wallet.base.revenue.gift.param.b> getData() {
        return this.i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (r.f(this.i) == false) goto L7;
        return 0;
    L7:
        return this.i.size();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    @NonNull
    public RecyclerView.Adapter<a> j() {
        return this;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public void k(int r1) {
        notifyItemChanged(r1);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public void m(int r2) {
        this.l = true;
        this.k = r2;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public void n(com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c r1) {
        this.j = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        v((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return w(r1, r2);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b
    public void p(@Nullable List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r1) {
        setData(r1);
    }

    public void setData(List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r3) {
        this.i.clear();
        if (r.f(r3) == false) goto L11;
        return;
    L11:
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.param.b> r4 = r3.iterator();     // Catch: Exception -> L10
    L6:
        if (r4.hasNext() == false) goto L16;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = r4.next();     // Catch: Exception -> L10
        this.i.add((com.yy.hiyo.wallet.base.revenue.gift.param.b) r0.clone());     // Catch: Exception -> L10
    L16:
        return;
    }

    public void v(@NonNull a r3, int r4) {
        com.yy.hiyo.wallet.base.revenue.gift.param.b r5 = this.i.get(r4);
        if (r5 != null) goto L6;
        m.d("GiftReceiversAdapter", "onBindViewHolder giftUserInfo is null", new Object[0]);
        return;
    L6:
        RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r3.itemView.getLayoutParams();
        r0.setMarginStart(u());
        if (this.l == false) goto L9;
        r3.t();
    L9:
        r3.itemView.setLayoutParams(r0);
        r3.u(r5);
    }

    @NonNull
    public a w(@NonNull ViewGroup r3, int r4) {
        return new a(this, LayoutInflater.from(r3.getContext()).inflate(R.layout.item_gift_receiver_header, r3, false));
    }
}
