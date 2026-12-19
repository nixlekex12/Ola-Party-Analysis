package com.yy.hiyo.emotion.base.emoji;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class i extends YYFrameLayout {
    private j a;
    private RecyclerView b;
    private me.drakeet.multitype.f c;

    class a extends BaseItemBinder<com.yy.hiyo.emotion.base.emoji.a, c> {
        final /* synthetic */ GridLayoutManager b;
        final /* synthetic */ i c;

        a(i r1, GridLayoutManager r2) {
            this.c = r1;
            this.b = r2;
        }

        public static /* synthetic */ void q(a r0, com.yy.hiyo.emotion.base.emoji.a r1) {
            r0.r(r1);
        }

        private /* synthetic */ void r(com.yy.hiyo.emotion.base.emoji.a r2) {
            if (i.gc(this.c) == null) goto L6;
            i.gc(this.c).a(r2);
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull Object r2) {
            s((c) r1, (com.yy.hiyo.emotion.base.emoji.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        protected /* bridge */ /* synthetic */ void l(@NonNull BaseItemBinder.ViewHolder r1, @NonNull com.yy.hiyo.emotion.base.emoji.a r2) {
            s((c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return t(r1, r2);
        }

        protected void s(@NonNull c r3, @NonNull com.yy.hiyo.emotion.base.emoji.a r4) {
            super.l(r3, r4);
            ViewGroup.LayoutParams r5 = r3.itemView.getLayoutParams();
            r5.height = this.b.getWidth() / this.b.k();
            r3.v(new h(this));
        }

        @NonNull
        protected c t(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new c(k(r3, r4, R.layout.layout_msg_emotion_item));
        }
    }

    public i(Context r1, j r2) {
        super(r1);
        this.a = r2;
        init();
    }

    static /* synthetic */ j gc(i r0) {
        return r0.a;
    }

    private void hc() {
        ArrayList r0 = new ArrayList();
        r0.addAll(EmojiManager.INSTANCE.getEmojiData());
        YYRecyclerView r1 = new YYRecyclerView(getContext(), "EmojiView");
        this.b = r1;
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        addView(this.b);
        GridLayoutManager r2 = new GridLayoutManager(getContext(), 7);
        this.b.setLayoutManager(r2);
        this.b.setHasFixedSize(true);
        me.drakeet.multitype.f r3 = new me.drakeet.multitype.f();
        this.c = r3;
        r3.w(com.yy.hiyo.emotion.base.emoji.a.class, new a(this, r2));
        this.c.y(r0);
        this.b.setAdapter(this.c);
    }

    private void init() {
        hc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
