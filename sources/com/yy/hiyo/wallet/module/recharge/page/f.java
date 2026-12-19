package com.yy.hiyo.wallet.module.recharge.page;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.module.recharge.page.viewholder.RechargeCrystalItemHolder;
import com.yy.hiyo.wallet.module.recharge.page.viewholder.RechargeDiamondItemHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class f extends RecyclerView.Adapter<com.yy.hiyo.wallet.module.recharge.page.viewholder.b> {
    private final List<ProductItemInfo> i;
    private e j;
    private String k;
    private int l;
    private int m;

    public f(e r2, int r3) {
        this.i = new ArrayList();
        this.l = 4;
        this.j = r2;
        this.m = r3;
    }

    private com.yy.hiyo.wallet.module.recharge.page.viewholder.b r(ViewGroup r5) {
        if (this.m != 1826) goto L7;
        return new RechargeCrystalItemHolder(LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_diamond_item_new_b, r5, false), this.l, this.k);
    L7:
        return new RechargeDiamondItemHolder(LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_diamond_item_new_b, r5, false), this.l, this.k);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int r0 = this.i.size();
        if (r0 <= 6) goto L6;
        return 6;
    L6:
        return r0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        t((com.yy.hiyo.wallet.module.recharge.page.viewholder.b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewDetachedFromWindow(@NonNull RecyclerView.a0 r1) {
        v((com.yy.hiyo.wallet.module.recharge.page.viewholder.b) r1);
    }

    public List<ProductItemInfo> s() {
        return this.i;
    }

    public void setData(List<ProductItemInfo> r2) {
        if (r.f(r2) == false) goto L5;
        return;
    L5:
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
    }

    public void t(@NonNull com.yy.hiyo.wallet.module.recharge.page.viewholder.b r4, int r5) {
        ProductItemInfo r0 = this.i.get(r5);
        if (r0 != null) goto L5;
    L7:
        String r1 = "";
    L8:
        r4.v(r1);
        r4.t(r5, r0);
        return;
    L5:
        if (p1.k(this.k, r0.productId) == false) goto L7;
        r1 = this.k;
        goto L8
    }

    @NonNull
    public com.yy.hiyo.wallet.module.recharge.page.viewholder.b u(@NonNull ViewGroup r1, int r2) {
        com.yy.hiyo.wallet.module.recharge.page.viewholder.b r3 = r(r1);
        r3.w(this.j);
        return r3;
    }

    public void v(@NonNull com.yy.hiyo.wallet.module.recharge.page.viewholder.b r1) {
        super.onViewDetachedFromWindow(r1);
    }

    public void w(@NonNull int r1) {
        this.l = r1;
    }

    public void x(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L24;
        this.k = r4;
        if ("default".equals(r4) == true) goto L7;
    L9:
        Iterator<ProductItemInfo> r5 = this.i.iterator();
    L11:
        if (r5.hasNext() == false) goto L25;
        ProductItemInfo r0 = r5.next();
        if (r0 == null) goto L11;
        if (r0.getProductId().equals(this.k) == false) goto L11;
        notifyItemChanged(this.i.indexOf(r0));
        return;
    L25:
        return;
    L7:
        if (this.i.size() <= 0) goto L9;
        this.k = this.i.get(0).getProductId();
        goto L9
    }
}
