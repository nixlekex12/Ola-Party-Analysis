package com.tp.adx.sdk.ui.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.tp.adx.sdk.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class InnerProgressView extends FrameLayout {
    public ProgressBar a;
    public InnerSecondEndCardView.f b;

    public class a implements View.OnClickListener {
        public final /* synthetic */ InnerProgressView a;

        public a(InnerProgressView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            InnerSecondEndCardView.f r4 = this.a.b;
            if (r4 == null) goto L6;
            r4.a("", "background");
            return;
        }
    }

    public InnerProgressView(Context r1, AttributeSet r2) {
        super(r1, r2);
        a(r1);
    }

    private void setElectircProgress(String r4) {
        if (this.a != null) goto L10;
        return;
    L10:
        this.a.setProgressDrawable(new ClipDrawable(new ColorDrawable(Color.parseColor("#" + r4)), 3, 1));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        th.printStackTrace();
    }

    public void a(Context r2) {
        View.inflate(r2, ResourceUtils.getLayoutIdByName(r2, "tp_inner_layout_progress"), this);
        ProgressBar r3 = (ProgressBar) findViewById(ResourceUtils.getViewIdByName(r2, "tp_progress"));
        this.a = r3;
        r3.setOnClickListener(new a(this));
    }

    public void b(String r1, InnerSecondEndCardView.f r2) {
        this.b = r2;
        setElectircProgress(r1);
    }

    public void setProgress(int r2) {
        ProgressBar r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setProgress(r2);
    }
}
