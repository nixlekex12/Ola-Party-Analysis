package com.yy.hiyo.newhome.homgdialog.gold;

import android.app.Dialog;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements f {
    private final int a;

    @Nullable
    private YYImageView b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    public a(int r1) {
        this.a = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.j0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r3) {
        if (r3 == null) goto L4;
        r3.setContentView(R.layout.view_gold_award);
    L4:
        YYTextView r0 = null;
        if (r3 == null) goto L7;
        YYImageView r1 = (YYImageView) r3.findViewById(R.id.iv_award_icon);
    L8:
        this.b = r1;
        if (r3 == null) goto L11;
        YYTextView r2 = (YYTextView) r3.findViewById(R.id.tv_award);
    L12:
        this.c = r2;
        if (r3 == null) goto L15;
        r0 = (YYTextView) r3.findViewById(R.id.tv_desc);
    L15:
        this.d = r0;
        YYTextView r4 = this.c;
        if (r4 == null) goto L20;
        StringBuilder r5 = new StringBuilder();
        r5.append('+');
        r5.append(this.a);
        r4.setText(r5.toString());
        return;
    L20:
        return;
    L11:
        r2 = null;
        goto L12
    L7:
        r1 = null;
        goto L8
    }
}
