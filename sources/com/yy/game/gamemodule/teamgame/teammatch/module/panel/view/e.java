package com.yy.game.gamemodule.teamgame.teammatch.module.panel.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;

/* JADX INFO: loaded from: classes5.dex */
public class e extends com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.a<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c> {

    class a extends BaseItemBinder<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c, com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.c> {
        final /* synthetic */ e b;

        a(e r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(a r0, com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.c r1, View r2) {
            r0.r(r1, r2);
        }

        private /* synthetic */ void r(com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.c r1, View r2) {
            f r3 = this.b.c;
            if (r3 == null) goto L6;
            r3.b(r1.getData());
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
        protected com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.c s(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            final com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.c r5 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.holder.c(r3.inflate(R.layout.item_game_share_friend, r4, false));
            r5.b.setOnClickListener(new d(this, r5));
            return r5;
        }
    }

    public e(@NonNull Context r1) {
        super(r1);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.a
    protected void gc() {
        this.a.w(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c.class, new a(this));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
