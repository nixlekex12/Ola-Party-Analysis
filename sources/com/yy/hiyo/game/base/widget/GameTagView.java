package com.yy.hiyo.game.base.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class GameTagView extends YYTextView {
    public static final int DEFAULT_HEIGHT = 0;
    public static final int DEFAULT_WIDTH = 0;
    private InnerBitmapLoadListener mBitmapLoadListener;

    @ColorInt
    private int mContentBgColor;

    @IdRes
    private int mContentDrawableId;
    private int mCornerType;
    private String mUrl;

    @Retention(RetentionPolicy.SOURCE)
    @interface CornerType {
    }

    private class InnerBitmapLoadListener implements g.d {
        WeakReference<View> mReference;
        final /* synthetic */ GameTagView this$0;
        String url;

        InnerBitmapLoadListener(GameTagView r1, View r2, String r3) {
            this.this$0 = r1;
            this.mReference = new WeakReference(r2);
            this.url = r3;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            m.e("GameTagView", r2);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r4) {
            if (TextUtils.isEmpty(this.url) == false) goto L5;
            return;
        L5:
            if (this.url.equals(GameTagView.access$000(this.this$0)) == false) goto L19;
            WeakReference<View> r0 = this.mReference;
            if (r0 == null) goto L10;
            View r1 = r0.get();
        L11:
            if (r1 != null) goto L13;
            return;
        L13:
            if (r1.getContext() == null) goto L18;
            r1.setBackground(new BitmapDrawable(r1.getResources(), r4));
            return;
        L18:
            return;
        L10:
            r1 = null;
            goto L11
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, @Nullable DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, @Nullable DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    static {
        DEFAULT_WIDTH = w0.d(28.0f);
        DEFAULT_HEIGHT = w0.d(16.0f);
    }

    public GameTagView(Context r1) {
        super(r1);
        this.mContentBgColor = Integer.MIN_VALUE;
        init();
    }

    public GameTagView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mContentBgColor = Integer.MIN_VALUE;
        init();
    }

    public GameTagView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mContentBgColor = Integer.MIN_VALUE;
        init();
    }

    static /* synthetic */ String access$000(GameTagView r0) {
        return r0.mUrl;
    }

    private int getContentDrawableId() {
        return R.id.tag_content_color;
    }

    private void init() {
        setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        setContentDrawableId(R.id.tag_content_color);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    public void setBgUrl(String r5) {
        setBackgroundToNull();
        this.mUrl = r5;
        this.mBitmapLoadListener = new InnerBitmapLoadListener(this, this, r5);
        g.I(getContext(), r5, this.mBitmapLoadListener, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setContentBgColor(int r4) {
        Drawable r0 = getBackground();
        if ((r0 instanceof LayerDrawable) == true) goto L5;
    L9:
        invalidate();
        com.yy.weight.e.d(this, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        return;
    L5:
        if (r4 == Integer.MIN_VALUE) goto L9;
        Drawable r1 = ((LayerDrawable) r0).findDrawableByLayerId(getContentDrawableId());
        if (r1 == null) goto L9;
        r1.setColorFilter(new PorterDuffColorFilter(r4, PorterDuff.Mode.SRC_IN));
        goto L9
    }

    public void setContentDrawableId(int r2) {
        this.mUrl = "";
        setBackgroundToNull();
        this.mContentDrawableId = r2;
    }

    public void setCornerType(int r2) {
        this.mCornerType = r2;
        if (r2 != 0) goto L5;
        int r3 = R.drawable.game_tag_normal;
    L9:
        setBackgroundResource(r3);
        return;
    L5:
        if (r2 != 2) goto L11;
        r3 = R.drawable.game_tag_top_right;
        goto L9
    }

    public void setSize(int r2, int r3) {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        r0.width = r2;
        r0.height = r3;
        setLayoutParams(r0);
    }
}
