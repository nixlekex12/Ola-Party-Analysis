package com.yy.hiyo.channel.plugins.micup.share;

import android.content.Context;
import android.view.View;
import com.yy.hiyo.channel.plugins.micup.share.view.ViewerShareCardView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class f extends com.yy.hiyo.share.base.viewprovider.a {
    public f(@NotNull Context r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.share.base.viewprovider.a
    protected View n() {
        return new ViewerShareCardView(o());
    }

    @Override // com.yy.hiyo.share.base.viewprovider.a
    protected int p() {
        return 314;
    }

    @Override // com.yy.hiyo.share.base.viewprovider.a
    protected int q() {
        return 600;
    }

    @Override // com.yy.hiyo.share.base.viewprovider.a
    protected void r() {
    }
}
