package com.yy.hiyo.channel.plugins.micup.panel.determine;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.UiThread;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView;
import com.yy.hiyo.channel.plugins.micup.panel.widget.MicUpHeartView;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class MicUpDetermineView extends BaseMicUpAnimView {
    private MicUpHeartView mHeartView;

    public MicUpDetermineView(Context r1) {
        super(r1);
    }

    public MicUpDetermineView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public MicUpDetermineView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView
    protected void createView(Context r2) {
        MicUpHeartView r0 = new MicUpHeartView(r2);
        this.mHeartView = r0;
        addTopView(r0);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @UiThread
    public void updateUI(int r2) {
        MicUpHeartView r0 = this.mHeartView;
        if (r0 == null) goto L6;
        r0.setLeftLifeValue(r2);
        return;
    }
}
