package com.yy.hiyo.channel.plugins.micup.panel.determine;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.plugins.micup.panel.BaseAudienceDetermineView;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class MicUpAudienceDetermineView extends BaseAudienceDetermineView {
    public MicUpAudienceDetermineView(Context r1) {
        super(r1);
    }

    public MicUpAudienceDetermineView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public MicUpAudienceDetermineView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseAudienceDetermineView, com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseAudienceDetermineView, com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseAudienceDetermineView, com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseAudienceDetermineView, com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }
}
