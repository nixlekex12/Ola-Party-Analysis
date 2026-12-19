package com.yy.hiyo.wallet.ad.ui;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;

/* JADX INFO: loaded from: classes9.dex */
public class b implements f {
    private YYFrameLayout a;
    private boolean b;

    class a implements View.OnSystemUiVisibilityChangeListener {
        final /* synthetic */ Window a;
        final /* synthetic */ b b;

        a(b r1, Window r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int r2) {
            View r0 = this.a.getDecorView();
            r0.setSystemUiVisibility((1796 | 2) | 4096);
        }
    }

    public b() {
    }

    public YYFrameLayout a() {
        return this.a;
    }

    public void b(boolean r1) {
        this.b = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        Window r0 = r4.getWindow();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.b == false) goto L7;
        r0.getDecorView().setSystemUiVisibility(2);
        r0.getDecorView().setOnSystemUiVisibilityChangeListener(new a(this, r0));
    L7:
        r4.getWindow().setLayout(-1, -1);
        r0.setContentView(R.layout.native_ad_dialog);
        this.a = (YYFrameLayout) r4.findViewById(R.id.ad_container);
    }
}
