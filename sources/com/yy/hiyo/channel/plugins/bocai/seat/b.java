package com.yy.hiyo.channel.plugins.bocai.seat;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.channel.plugins.bocai.seat.bean.WealthSeatItem;

/* JADX INFO: loaded from: classes7.dex */
public class b extends h<WealthSeatItem> {
    private TextView M;
    private RecycleImageView N;
    private RelativeLayout O;
    private LinearLayout P;
    private TextView Q;

    public b(View r1, com.yy.hiyo.channel.cbase.context.c r2) {
        super(r1, r2);
        initView();
    }

    private void initView() {
        TextView r0 = (TextView) this.itemView.findViewById(R.id.seat_diamond_view);
        this.M = r0;
        FontUtils.d(r0, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        this.N = (RecycleImageView) this.itemView.findViewById(R.id.rv_diamond_view);
        this.O = (RelativeLayout) this.itemView.findViewById(R.id.rl_seat_diamond_view);
        this.P = (LinearLayout) this.itemView.findViewById(R.id.ll_seat_diamond_content);
        this.Q = (TextView) this.itemView.findViewById(R.id.tv_seat_diamond_unknow);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    public /* bridge */ /* synthetic */ void X(SeatItem r1) {
        z0((WealthSeatItem) r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z0((WealthSeatItem) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void x0() {
        super.x0();
        WealthSeatItem r0 = (WealthSeatItem) getData();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isReady() == false) goto L7;
        this.i.setVisibility(0);
        this.i.setImageResource(R.drawable.icon_seat_ready);
        return;
    L7:
        this.i.setVisibility(8);
    }

    public void z0(WealthSeatItem r7) {
        r7.mCalculatorData.t(true);
        super.X(r7);
        if (r7.hasUser() == true) goto L5;
    L4:
        this.O.setVisibility(8);
        return;
    L5:
        int r0 = WealthDataService.INSTANCE.getWealthDataModel().d();
        d.b("FTWealth", "status:%s", new Object[]{Integer.valueOf(r0)});
        if (r0 != 2) goto L4;
        this.i.setVisibility(8);
        if (r7.getDiamond() == 0) goto L4;
        this.O.setVisibility(0);
        if (r7.hasShowResult() == false) goto L13;
        this.P.setVisibility(0);
        this.Q.setVisibility(8);
        this.M.setText(r7.getDiamond() + "");
        return;
    L13:
        this.P.setVisibility(8);
        this.Q.setVisibility(0);
    }
}
