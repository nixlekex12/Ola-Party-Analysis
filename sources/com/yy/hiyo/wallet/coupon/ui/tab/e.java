package com.yy.hiyo.wallet.coupon.ui.tab;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class e extends RecyclerView.Adapter<a> {
    private boolean i;
    private Context j;
    private List<CouponBean> k;
    private i l;

    public e(boolean r1) {
        this.i = r1;
        this.k = new ArrayList();
    }

    public static /* synthetic */ void r(e r0, boolean r1, int r2) {
        r0.x(r1, r2);
    }

    public static /* synthetic */ void s(e r0, boolean r1, int r2) {
        r0.w(r1, r2);
    }

    private /* synthetic */ void w(boolean r5, int r6) {
        if (this.k.get(r6).isCouponVaild(this.j, true) == true) goto L6;
        notifyDataSetChanged();
        return;
    L6:
        int r0 = 0;
    L8:
        if (r0 >= this.k.size()) goto L14;
        CouponBean r2 = this.k.get(r0);
        if (r0 != r6) goto L12;
        boolean r3 = true;
    L13:
        r2.isCheck = r3;
        r0 = r0 + 1;
        goto L8
    L12:
        r3 = false;
        goto L13
    L14:
        i r7 = this.l;
        if (r7 == null) goto L17;
        r7.a(this.k.get(r6));
    L17:
        notifyDataSetChanged();
    }

    private /* synthetic */ void x(boolean r4, int r5) {
        int r0 = 0;
    L4:
        if (r0 >= this.k.size()) goto L10;
        CouponBean r1 = this.k.get(r0);
        if (r0 != r5) goto L8;
        boolean r2 = true;
    L9:
        r1.isCheck = r2;
        r0 = r0 + 1;
        goto L4
    L8:
        r2 = false;
        goto L9
    L10:
        i r6 = this.l;
        if (r6 == null) goto L13;
        r6.a(this.k.get(r5));
    L13:
        notifyDataSetChanged();
    }

    public void A(List<CouponBean> r5, long r6) {
        this.k = r5;
        if (r.f(r5) == false) goto L5;
    L12:
        notifyDataSetChanged();
        return;
    L5:
        if (this.i == false) goto L12;
        Iterator<CouponBean> r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L12;
        CouponBean r0 = r7.next();
        if (r0.id != r6) goto L8;
        r0.isCheck = true;
        goto L8
    }

    public void B(i r1) {
        this.l = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<CouponBean> r0 = this.k;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        List<CouponBean> r0 = this.k;
        if (r0 != null) goto L5;
        return 0;
    L5:
        if ((r0.get(r2) instanceof com.yy.hiyo.wallet.base.pay.bean.a) == false) goto L10;
        return 1;
    L10:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        y((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return z(r1, r2);
    }

    public CouponBean t() {
        if (r.f(this.k) == true) goto L10;
        Iterator<CouponBean> r0 = this.k.iterator();
    L6:
        if (r0.hasNext() == false) goto L15;
        CouponBean r1 = r0.next();
        if (r1.isCheck == false) goto L6;
        return r1;
    L15:
        return null;
    L10:
        return null;
    }

    public int u() {
        if (r.f(this.k) == true) goto L11;
        int r0 = 0;
    L6:
        if (r0 >= this.k.size()) goto L11;
        if (this.k.get(r0).isCheck == true) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        return r0;
    L11:
        return 0;
    }

    public boolean v() {
        List<CouponBean> r0 = this.k;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.isEmpty() == true) goto L8;
        return false;
    }

    public void y(@NonNull a r2, int r3) {
        r2.s(this.k.get(r3), r3);
    }

    @NonNull
    public a z(@NonNull ViewGroup r3, int r4) {
        Context r0 = r3.getContext();
        this.j = r0;
        if (r4 != 0) goto L7;
        return new h(LayoutInflater.from(r0).inflate(R.layout.layout_coupon_tab_item, r3, false), this.i, new c(this));
    L7:
        return new l(LayoutInflater.from(r0).inflate(R.layout.layout_no_coupon_item, r3, false), new d(this));
    }
}
