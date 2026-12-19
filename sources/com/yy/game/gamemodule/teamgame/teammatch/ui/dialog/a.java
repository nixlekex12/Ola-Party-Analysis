package com.yy.game.gamemodule.teamgame.teammatch.ui.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.dialog.frame.YYDialog.b;

/* JADX INFO: loaded from: classes5.dex */
public class a extends b {
    private View a;

    public a(@NonNull Context r2, View r3) {
        super(r2, R.style.BarrageDialog);
        this.a = r3;
        p();
    }

    public void p() {
        this.a.setMinimumWidth(w0.j(getContext()));
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -2);
        setContentView(this.a, r0);
        WindowManager.LayoutParams r1 = getWindow().getAttributes();
        r1.gravity = 80;
        getWindow().setAttributes(r1);
        getWindow().clearFlags(131080);
        getWindow().setSoftInputMode(5);
    }
}
