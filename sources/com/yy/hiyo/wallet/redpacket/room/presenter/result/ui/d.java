package com.yy.hiyo.wallet.redpacket.room.presenter.result.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.live.party.R;
import com.yy.appbase.util.x;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.redpacket.PacketInfo;
import net.ihago.money.api.redpacket.WinnerInfo;

/* JADX INFO: loaded from: classes9.dex */
public class d extends l implements View.OnClickListener, a {
    View a;
    YYTextView b;
    YYFrameLayout c;
    RedPacketFailedHeadView d;
    RedPacketSuccessHeadView f;
    RecyclerView g;
    RecycleImageView h;
    YYButton i;
    private e j;
    private List<WinnerInfo> k;
    int l;
    private String m;
    b n;

    public d(Context r2, b r3, String r4) {
        super(r2);
        this.k = new ArrayList();
        createView(r2);
        setCanHideOutside(false);
        this.n = r3;
        this.m = r4;
    }

    private void U(PacketInfo r3) {
        if (g.f == false) goto L11;
        if (r3 == null) goto L12;
        View r0 = this.a;
        if (r0 == null) goto L13;
        TextView r1 = (TextView) r0.findViewById(R.id.test_packet_id);
        if (r1 == null) goto L14;
        r1.setVisibility(0);
        r1.setText(r3.id);
        return;
    L14:
        return;
    L13:
        return;
    L12:
        return;
    }

    private void V(int r3, PacketInfo r4) {
        this.c.removeAllViews();
        this.c.addView(getFailHead());
        this.i.setVisibility(8);
        if (r3 != 10) goto L6;
        getFailHead().setContent(x0.k(R.string.lucky_porket_has_been_issued));
        return;
    L6:
        if (r3 == 11) goto L8;
        return;
    L8:
        if (com.yy.hiyo.wallet.redpacket.a.b(r4) == false) goto L10;
        getFailHead().setContent(x0.k(R.string.short_lucky_pocket));
        com.yy.hiyo.wallet.prop.gift.statis.a.m0(this.m);
        return;
    L10:
        getFailHead().setContent(x0.k(R.string.lucky_pocket_is_finished));
        com.yy.hiyo.wallet.prop.gift.statis.a.h0(this.m);
    }

    private void W(int r3, com.yy.hiyo.wallet.redpacket.room.presenter.e r4) {
        if (r3 != 10) goto L5;
    L9:
        V(r3, r4.b());
        return;
    L5:
        if (r3 == 11) goto L9;
        if (r3 != 0) goto L11;
        Z(r4.b(), c0(r4.d(), com.yy.appbase.account.b.n()));
        return;
    }

    private void X(PacketInfo r5) {
        this.b.setText(String.format(x0.l(R.string.persent_in_persent, new Object[]{r5.current, r5.total}), new Object[0]) + "  " + x0.k(R.string.short_tips_total) + " " + r5.current_diamonds + "/" + r5.diamonds);
    }

    private void Z(PacketInfo r6, int r7) {
        if (r6 != null) goto L6;
        m.d("FTRedPacketResultPanel", "updateSuccessView packetInfo == null", new Object[0]);
        return;
    L6:
        this.i.setVisibility(0);
        this.c.removeAllViews();
        this.c.addView(getSuccessHead());
        if (this.l != 0) goto L10;
        String r1 = x.b(r6.sender_nick, 8);
        getSuccessHead().setTitle(String.format(x0.k(R.string.lucky_pocket_result_title), new Object[]{r1}));
        getSuccessHead().hc(r6.sender_avatar);
        getSuccessHead().gc(r7);
        com.yy.hiyo.wallet.prop.gift.statis.a.r0(r7, this.m);
        return;
    }

    private int c0(List<WinnerInfo> r6, long r7) {
        if (r.f(r6) == false) goto L5;
        return 0;
    L5:
        Iterator<WinnerInfo> r8 = r6.iterator();
    L7:
        if (r8.hasNext() == false) goto L12;
        WinnerInfo r0 = r8.next();
        if (r0.uid.longValue() != r7) goto L7;
        return r0.diamonds.intValue();
    L12:
        return 0;
    }

    private void createView(Context r3) {
        View r4 = LayoutInflater.from(r3).inflate(R.layout.layout_red_packet_result, this, false);
        this.a = r4;
        this.c = (YYFrameLayout) r4.findViewById(R.id.layout_head_continer);
        this.g = (RecyclerView) this.a.findViewById(R.id.result_list);
        this.h = (RecycleImageView) this.a.findViewById(R.id.img_close);
        this.b = (YYTextView) this.a.findViewById(R.id.red_package_count);
        YYButton r5 = (YYButton) this.a.findViewById(R.id.btn_share);
        this.i = r5;
        r5.setOnClickListener(new c(this));
        this.h.setOnClickListener(this);
        setContent(this.a);
        this.g.setLayoutManager(new LinearLayoutManager(this.mContext));
        new i(this.mContext, 1).setDrawable(x0.e(R.drawable.shape_redresultlist_divider));
        e r6 = new e(this.mContext, this.k, this);
        this.j = r6;
        this.g.setAdapter(r6);
    }

    public void Y(int r5, com.yy.hiyo.wallet.redpacket.room.presenter.e r6) {
        if (r6 != null) goto L5;
    L9:
        m.d("FTRedPacketResultPanel", "updatePanelView packetResult is null", new Object[0]);
        return;
    L5:
        if (r6.b() == null) goto L9;
        m.l("FTRedPacketResultPanel", "updatePanelView packetId: %s", new Object[]{r6.a()});
        this.l = r5;
        W(r5, r6);
        X(r6.b());
        U(r6.b());
    }

    public void b0(List<WinnerInfo> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.k.clear();
        this.k.addAll(r2);
        this.j.notifyDataSetChanged();
    }

    public RedPacketFailedHeadView getFailHead() {
        if (this.d != null) goto L6;
        this.d = new RedPacketFailedHeadView(getContext());
    L6:
        return this.d;
    }

    public RedPacketSuccessHeadView getSuccessHead() {
        if (this.f != null) goto L6;
        this.f = new RedPacketSuccessHeadView(getContext());
    L6:
        return this.f;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.img_close) goto L6;
        hide(false);
        return;
    L6:
        if (r3.getId() != R.id.btn_share) goto L12;
        b r4 = this.n;
        if (r4 == null) goto L13;
        r4.a();
        com.yy.hiyo.wallet.prop.gift.statis.a.s0(this.m);
        return;
    L13:
        return;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        m.l("FTRedPacketResultPanel", "result panel onHidden", new Object[0]);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShown() {
        super.onShown();
        m.l("FTRedPacketResultPanel", "result panel onShown", new Object[0]);
    }
}
