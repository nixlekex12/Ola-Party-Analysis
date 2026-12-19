package com.yy.hiyo.user.profile.instagramphotos;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes9.dex */
public class b extends RecyclerView.l {
    private int a;

    public b(Context r1) {
        this.a = w0.d(2.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
        super.getItemOffsets(r1, r2, r3, r4);
        int r5 = this.a;
        r1.left = r5;
        r1.top = r5;
        r1.right = r5;
        r1.bottom = r5;
    }
}
