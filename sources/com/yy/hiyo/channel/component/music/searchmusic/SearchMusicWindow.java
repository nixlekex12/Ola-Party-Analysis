package com.yy.hiyo.channel.component.music.searchmusic;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.component.music.MusicHelper;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SearchMusicWindow extends DefaultWindow {
    private d a;

    public SearchMusicWindow(Context r2, List<MusicPlaylistDBBean> r3, b r4) {
        super(r2, r4, "SearchMusic");
        this.a = new d(r2, r3, r4);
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

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.a.onHidden();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.a.onShown();
    }
}
