package com.yy.hiyo.bbs.bussiness.post.postitem.view.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes6.dex */
public class BigImageGuide extends YYFrameLayout {
    private RecycleImageView a;
    private RecycleImageView b;
    private ObjectAnimator c;

    public BigImageGuide(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        initView();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_bigimage_guide, this, true);
        this.a = (RecycleImageView) findViewById(R.id.image_handler);
        this.b = (RecycleImageView) findViewById(R.id.image_arrow);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator r0 = this.c;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        setVisibility(8);
    }
}
