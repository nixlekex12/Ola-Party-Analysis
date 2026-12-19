package com.yy.hiyo.wallet.redpacket.room.presenter.send.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationSet;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.framework.core.ui.l;
import java.util.List;
import net.ihago.money.api.redpacket.SendGear;

/* JADX INFO: loaded from: classes9.dex */
public class d extends l {
    private com.yy.hiyo.wallet.redpacket.room.presenter.send.a a;
    private RecyclerView b;
    private com.yy.hiyo.wallet.redpacket.room.presenter.send.ui.b c;

    class a implements View.OnClickListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (d.U(this.a) == null) goto L6;
            d.U(this.a).a();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            d.V(this.a, false);
            if (d.U(this.a) == null) goto L6;
            d.U(this.a).onClick();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            d.W(this.a, false);
            if (d.U(this.a) == null) goto L6;
            d.U(this.a).onClose();
            return;
        }
    }

    public d(Context r1, com.yy.hiyo.wallet.redpacket.room.presenter.send.a r2) {
        super(r1);
        this.a = r2;
        setCanHideOutside(false);
        setCanKeyback(false);
        createView(r1);
        setHideAnim(new AnimationSet(false));
    }

    static /* synthetic */ com.yy.hiyo.wallet.redpacket.room.presenter.send.a U(d r0) {
        return r0.a;
    }

    static /* synthetic */ void V(d r0, boolean r1) {
        r0.hide(r1);
    }

    static /* synthetic */ void W(d r0, boolean r1) {
        r0.hide(r1);
    }

    private void createView(Context r5) {
        View r0 = LayoutInflater.from(r5).inflate(R.layout.layout_red_packet_send, this, false);
        setContent(r0);
        TextView r1 = (TextView) r0.findViewById(R.id.packet_title);
        r1.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        if ("ae".equalsIgnoreCase(com.yy.appbase.account.b.w()) == false) goto L5;
    L8:
        int r2 = R.drawable.green_send_title_bg;
    L9:
        r1.setBackgroundResource(r2);
        this.b = (RecyclerView) r0.findViewById(R.id.diamond_list);
        GridLayoutManager r3 = new GridLayoutManager(r5, 3);
        r3.setOrientation(1);
        this.b.setLayoutManager(r3);
        com.yy.hiyo.wallet.redpacket.room.presenter.send.ui.b r6 = new com.yy.hiyo.wallet.redpacket.room.presenter.send.ui.b(this.a);
        this.c = r6;
        this.b.setAdapter(r6);
        r0.findViewById(R.id.packet_quest).setOnClickListener(new a(this));
        r0.findViewById(R.id.packet_send).setOnClickListener(new b(this));
        r0.findViewById(R.id.packet_close).setOnClickListener(new c(this));
        return;
    L5:
        if ("id".equalsIgnoreCase(com.yy.appbase.account.b.w()) == true) goto L8;
        r2 = R.drawable.packet_send_title_bg;
        goto L9
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setGearList(List<SendGear> r2) {
        com.yy.hiyo.wallet.redpacket.room.presenter.send.ui.b r0 = this.c;
        if (r0 == null) goto L6;
        r0.setData(r2);
        return;
    }
}
