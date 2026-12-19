package com.yy.hiyo.channel.component.music.playlist;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.component.music.MusicHelper;

/* JADX INFO: loaded from: classes6.dex */
public class PlaylistWindow extends DefaultWindow {
    private d a;

    public PlaylistWindow(Context r2, a r3) {
        super(r2, r3, "PlaylistWindow");
        this.a = new d(r2, r3);
        getBaseLayer().addView(this.a);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.a.getTitleBar();
    }

    public d getPage() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        if (MusicHelper.n() == false) goto L7;
        return StatusBarManager.COLOR_WHITE;
    L7:
        return StatusBarManager.COLOR_GREEN;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }
}
