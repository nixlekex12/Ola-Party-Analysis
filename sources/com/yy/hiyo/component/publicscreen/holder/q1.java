package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.component.publicscreen.msg.FirstGuideMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeConstraintLayout;

/* JADX INFO: loaded from: classes5.dex */
public class q1 extends d<FirstGuideMsg> {
    private YYThemeConstraintLayout r;

    public q1(@NonNull View r2) {
        super(r2, false);
        YYThemeConstraintLayout r3 = (YYThemeConstraintLayout) r2.findViewById(R.id.cl_c_invite);
        this.r = r3;
        r3.setOnClickListener(new p1(this));
    }

    public static /* synthetic */ void e0(q1 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    private /* synthetic */ void lambda$new$0(View r1) {
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected Drawable C(com.yy.hiyo.component.publicscreen.theme.h r3) {
        if (this.j != 1) goto L7;
        return super.H(r3);
    L7:
        return super.C(r3);
    }
}
