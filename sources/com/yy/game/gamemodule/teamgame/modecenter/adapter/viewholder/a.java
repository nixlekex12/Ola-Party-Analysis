package com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<T> extends RecyclerView.a0 {
    private View b;

    protected a(View r1) {
        super(r1);
        this.b = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void s(Object r1) {
        if (r1 != 0) goto L4;
        return;
    L4:
        t(r1);
    }

    protected abstract void t(T r1);

    public View u() {
        return this.b;
    }
}
