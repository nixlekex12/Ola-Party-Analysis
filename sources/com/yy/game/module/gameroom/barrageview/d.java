package com.yy.game.module.gameroom.barrageview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarrageShowTransView;

/* JADX INFO: loaded from: classes5.dex */
public class d extends YYRelativeLayout {
    private BarrageShowTransView a;
    private RecycleImageView b;
    private b c;

    class a implements View.OnClickListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (d.S(this.a) == null) goto L6;
            d.S(this.a).a();
            return;
        }
    }

    public interface b {
        void a();
    }

    public d(Context r1) {
        super(r1);
        T(r1);
    }

    static /* synthetic */ b S(d r0) {
        return r0.c;
    }

    public void T(Context r2) {
        View r3 = View.inflate(r2, R.layout.game_message_layout, this);
        this.a = (BarrageShowTransView) r3.findViewById(R.id.view_barrage_show);
        RecycleImageView r4 = (RecycleImageView) r3.findViewById(R.id.message_entrance);
        this.b = r4;
        r4.setOnClickListener(new a(this));
    }

    public void U(String r3, String r4, int r5) {
        this.a.jc(com.yy.appbase.widget.barrage.a.d().a(r3).d(r4).b(r5).c());
    }

    public void V(int r3) {
        BarrageShowTransView r0 = this.a;
        if (r0 == null) goto L6;
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0.getLayoutParams();
        r1.topMargin = r3;
        this.a.setLayoutParams(r1);
        m.l("MessageBarrageView", "updateBarrageView, marginTop:%d", new Object[]{Integer.valueOf(r3)});
        return;
    }

    public void W(boolean r2) {
        RecycleImageView r0 = this.b;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 4;
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.xc(2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.clear();
    }

    public void setCallback(b r1) {
        this.c = r1;
    }
}
