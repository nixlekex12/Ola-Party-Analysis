package com.yy.hiyo.channel.component.music.addmusic;

import android.view.View;
import androidx.annotation.Nullable;
import com.yy.architecture.LifecycleWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.channel.component.music.addmusic.mvp.AddMusicPresenter;
import com.yy.hiyo.mvp.base.h;

/* JADX INFO: loaded from: classes6.dex */
public class AddMusicWindow extends LifecycleWindow {
    private c c;

    public AddMusicWindow(h r2, f r3) {
        super(r2, r3, "AddMusic");
        AddMusicPresenter r4 = (AddMusicPresenter) r3.Zz();
        c r0 = new c(r2.getContext());
        this.c = r0;
        r0.setPresenter(r4);
        getBaseLayer().addView(this.c);
        r4.jf(this.c);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.c.getTitleBar();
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
