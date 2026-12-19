package com.yy.hiyo.channel.component.play.activity;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.action.ActivityAction;

/* JADX INFO: loaded from: classes6.dex */
public class c extends a {
    private final YYTextView b;
    private final YYImageView c;

    public c(@NonNull View r2) {
        super(r2);
        this.b = (YYTextView) r2.findViewById(R.id.tv_tittle);
        this.c = (YYImageView) r2.findViewById(R.id.titleMark);
    }

    @Override // com.yy.hiyo.channel.component.play.activity.a
    void s(ActivityAction r5) {
        super.s(r5);
        if ((r5 instanceof PrivilegeActData) == false) goto L14;
        PrivilegeActData r6 = (PrivilegeActData) r5;
        this.b.setText(r6.getTittle());
        if (r6.getUseNew() == false) goto L12;
        this.c.setVisibility(8);
        this.b.setTextSize(12.0f);
        ViewGroup.LayoutParams r7 = this.b.getLayoutParams();
        if (r7 != null) goto L9;
    L11:
        this.itemView.setPadding(w0.d(10.0f), w0.d(10.0f), 0, w0.d(5.0f));
        return;
    L9:
        if ((r7 instanceof LinearLayout.LayoutParams) == false) goto L11;
        ((LinearLayout.LayoutParams) r7).leftMargin = 0;
        goto L11
    L12:
        this.c.setVisibility(0);
        this.b.setTextSize(13.0f);
        return;
    }
}
