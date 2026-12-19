package com.yy.hiyo.gamelist.home.adapter.item.tag;

import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.weight.press.d;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.gamelist.home.adapter.item.b<TagItemData> {
    private YYTextView f;

    public c(View r2) {
        super(r2);
        this.f = (YYTextView) r2.findViewById(R.id.tv_tag);
        r2.setOnClickListener(new b(this));
        d.c(r2);
    }

    public static /* synthetic */ void I(c r0, View r1) {
        r0.lambda$new$0(r1);
    }

    private /* synthetic */ void lambda$new$0(View r1) {
        C(w());
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        J((TagItemData) r1);
    }

    public void J(TagItemData r2) {
        super.A(r2);
        this.f.setText(r2.text);
    }
}
