package com.yy.hiyo.channel.module.recommend.miniradio;

import android.content.Context;
import android.graphics.Color;
import com.yy.framework.core.ui.DefaultWindow;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MiniRadioWindow extends DefaultWindow {

    @Nullable
    private MiniRadioPage a;

    public MiniRadioWindow(@Nullable Context r2, @Nullable a r3) {
        super(r2, r3, "MiniRadioWindow");
        setWindowType(119);
        this.a = new MiniRadioPage(r2, r3);
        getBaseLayer().addView(this.a);
    }

    @Nullable
    public final MiniRadioPage getMPage() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        return Color.parseColor("#922CDF");
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        MiniRadioPage r0 = this.a;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    public final void setMPage(@Nullable MiniRadioPage r1) {
        this.a = r1;
    }
}
