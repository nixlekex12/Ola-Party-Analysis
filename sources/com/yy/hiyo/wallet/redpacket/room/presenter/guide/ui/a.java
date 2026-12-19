package com.yy.hiyo.wallet.redpacket.room.presenter.guide.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationSet;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.l;

/* JADX INFO: loaded from: classes9.dex */
public class a extends l {
    private com.yy.hiyo.wallet.redpacket.room.presenter.a a;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.redpacket.room.presenter.guide.ui.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC2552a implements View.OnClickListener {
        final /* synthetic */ a a;

        ViewOnClickListenerC2552a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            a.U(this.a, false);
            if (a.V(this.a) == null) goto L6;
            a.V(this.a).onClick();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            a.W(this.a, false);
            if (a.V(this.a) == null) goto L6;
            a.V(this.a).onClose();
            return;
        }
    }

    public a(Context r1, com.yy.hiyo.wallet.redpacket.room.presenter.a r2) {
        super(r1);
        this.a = r2;
        createView(r1);
        setHideAnim(new AnimationSet(false));
    }

    static /* synthetic */ void U(a r0, boolean r1) {
        r0.hide(r1);
    }

    static /* synthetic */ com.yy.hiyo.wallet.redpacket.room.presenter.a V(a r0) {
        return r0.a;
    }

    static /* synthetic */ void W(a r0, boolean r1) {
        r0.hide(r1);
    }

    private void createView(Context r4) {
        View r5 = LayoutInflater.from(r4).inflate(R.layout.layout_red_packet_new_guide, this, false);
        setContent(r5);
        RecycleImageView r0 = (RecycleImageView) r5.findViewById(R.id.header_bg);
        if ("ae".equalsIgnoreCase(com.yy.appbase.account.b.w()) == false) goto L5;
    L8:
        int r1 = R.drawable.green_packet_header_bg;
    L9:
        r0.setImageResource(r1);
        r5.findViewById(R.id.packet_guide_send).setOnClickListener(new ViewOnClickListenerC2552a(this));
        setOnClickListener(new b(this));
        return;
    L5:
        if ("id".equalsIgnoreCase(com.yy.appbase.account.b.w()) == true) goto L8;
        r1 = R.drawable.red_packet_header_bg;
        goto L9
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
    }
}
