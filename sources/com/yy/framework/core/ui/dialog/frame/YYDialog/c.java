package com.yy.framework.core.ui.dialog.frame.YYDialog;

import android.content.Context;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public class c extends a {
    public c(@NonNull Context r2) {
        super(r2, R.style.fullscreen_dialog);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.a, android.app.Dialog
    public void show() {
        WindowManager.LayoutParams r0 = getWindow().getAttributes();
        r0.width = -1;
        r0.height = -2;
        getWindow().setAttributes(r0);
        super.show();
    }
}
