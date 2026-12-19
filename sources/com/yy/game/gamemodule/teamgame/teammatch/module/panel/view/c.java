package com.yy.game.gamemodule.teamgame.teammatch.module.panel.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.r;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.a<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b> {

    class a extends BaseItemBinder<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b, com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.b> {
        final /* synthetic */ c b;

        a(c r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(a r0, com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.b r1, View r2) {
            r0.r(r1, r2);
        }

        private /* synthetic */ void r(com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.b r1, View r2) {
            f r3 = this.b.c;
            if (r3 == null) goto L6;
            r3.a(r1.getData());
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return s(r1, r2);
        }

        @NonNull
        protected com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.b s(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            final com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.b r5 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.b(r3.inflate(R.layout.item_game_share_channel, r4, false));
            r5.b.setOnClickListener(new b(this, r5));
            return r5;
        }
    }

    public c(@NonNull Context r1) {
        super(r1);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.a
    protected void gc() {
        this.a.w(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b.class, new a(this));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void jc() {
        this.a.notifyItemRangeChanged(0, r.t(getItems()), "header");
    }
}
