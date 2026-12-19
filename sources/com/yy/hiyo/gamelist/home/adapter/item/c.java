package com.yy.hiyo.gamelist.home.adapter.item;

import android.text.TextUtils;
import android.view.View;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;

/* JADX INFO: loaded from: classes8.dex */
public class c<T extends AItemData> extends b<T> {
    private SVGAImageView f;

    public c(View r1) {
        super(r1);
        J(r1);
    }

    private void I() {
        if ((w() instanceof AGameItemData) == false) goto L10;
        String r0 = ((AGameItemData) w()).gameSvgaUrl;
        if (TextUtils.isEmpty(r0) == true) goto L11;
        SVGAImageView r1 = this.f;
        if (r1 == null) goto L12;
        i.m(r1, r0, true);
        return;
    L12:
        return;
    L11:
        return;
    }

    private void J(View r2) {
        this.f = (SVGAImageView) r2.findViewById(R.id.svga);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        I();
    }
}
