package com.yy.hiyo.record.common.mtv.musiclib.history;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Constraints;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class MusicLibHistoryPresenter extends BasePresenter implements com.yy.hiyo.record.common.mtv.musiclib.history.a {
    private Context a;
    private ViewGroup b;
    private e c;
    private com.yy.hiyo.record.common.mtv.musiclib.data.a d;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ MusicLibHistoryPresenter b;

        a(MusicLibHistoryPresenter r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MusicLibHistoryPresenter.Xe(this.b) == null) goto L6;
            MusicLibHistoryPresenter.Xe(this.b).H3(this.a);
            return;
        }
    }

    public MusicLibHistoryPresenter(Context r1, com.yy.hiyo.record.common.mtv.musiclib.data.a r2) {
        this.a = r1;
        this.d = r2;
    }

    static /* synthetic */ e Xe(MusicLibHistoryPresenter r0) {
        return r0.c;
    }

    private void Ye() {
        List<MusicInfo> r0 = this.d.getMusicHistoryList();
        if (r0 == null) goto L11;
        if (r0.size() <= 0) goto L11;
        Iterator<MusicInfo> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L11;
        MusicInfo r2 = r1.next();
        r2.setRequested(false);
        r2.setPlayState(3);
    L11:
        if (this.c == null) goto L15;
        u.W(new a(this, r0));
        return;
    }

    private void Ze(View r3) {
        StatusBarManager.INSTANCE.addTopPadding((Activity) this.a, r3);
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.panel.a
    public void G8(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.record.common.mtv.musiclib.a r3, @NotNull com.yy.hiyo.record.common.mtv.musiclib.panel.c r4) {
        this.b = r2;
        e r5 = new e(this.a);
        this.c = r5;
        r5.setPresenter(this);
        this.c.setPanelUICallBack(r4);
        this.c.setOnSelectSongListener(r3);
        Constraints.LayoutParams r6 = new Constraints.LayoutParams(-1, -1);
        this.b.addView(this.c, r6);
        Ze(this.c);
        Ye();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
    }
}
