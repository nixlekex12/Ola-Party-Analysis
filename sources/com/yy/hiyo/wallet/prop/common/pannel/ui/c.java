package com.yy.hiyo.wallet.prop.common.pannel.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public class c extends YYLinearLayout implements com.yy.hiyo.wallet.prop.common.pannel.adapter.a.c {
    private Context a;
    private RecyclerView b;
    private com.yy.hiyo.wallet.prop.common.pannel.adapter.a c;
    private final a d;

    public interface a {
        boolean a();

        void b(String r1);

        void c();
    }

    public c(Context r1, a r2) {
        super(r1);
        this.a = r1;
        this.d = r2;
        r();
    }

    private void r() {
        LayoutInflater.from(this.a).inflate(R.layout.layout_gift_amount, this);
        this.b = (RecyclerView) findViewById(R.id.rv_gift_amount_list);
        LinearLayoutManager r0 = new LinearLayoutManager(this.a, 1, true);
        com.yy.hiyo.wallet.prop.common.pannel.adapter.a r1 = new com.yy.hiyo.wallet.prop.common.pannel.adapter.a();
        this.c = r1;
        r1.u(this);
        this.b.setLayoutManager(r0);
        this.b.setAdapter(this.c);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.a.c
    public void a(GiftItemInfo.Number r4) {
        a r0 = this.d;
        int r1 = 0;
        if (r4 != null) goto L5;
        int r2 = 0;
    L6:
        r0.b(String.valueOf(r2));
        com.yy.hiyo.wallet.prop.common.pannel.adapter.a r3 = this.c;
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        r1 = r4.getNumber();
    L11:
        r3.v(String.valueOf(r1));
        this.c.notifyDataSetChanged();
        return;
    L13:
        return;
    L5:
        r2 = r4.getNumber();
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        if (this.d.a() == false) goto L7;
        final a r3 = this.d;
        Objects.requireNonNull(r3);
        post(new b(r3));
        return true;
    L7:
        return true;
    }

    public void s(int r2, int r3, int r4, int r5) {
        this.c.w(r2, r3, r4, r5);
    }

    public void setBackGround(int r2) {
        this.b.setBackgroundResource(r2);
    }

    public void setDate(GiftItemInfo r2) {
        com.yy.hiyo.wallet.prop.common.pannel.adapter.a r0 = this.c;
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.setData(r2.getNumberLists());
        return;
    L8:
        return;
    }

    public void setMarginBottom(int r2) {
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = r2;
    }

    public void setSelectedItem(String r2) {
        com.yy.hiyo.wallet.prop.common.pannel.adapter.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.v(r2);
        this.c.notifyDataSetChanged();
        return;
    }
}
