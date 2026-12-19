package com.tradplus.crosspro.ui;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.CommonUtil;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.base.network.util.ImageLoader;
import com.tradplus.ads.base.network.util.ResourceEntry;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.BitmapUtil;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.crosspro.ui.util.ViewUtil;

/* JADX INFO: loaded from: classes4.dex */
public class EndCardView extends RelativeLayout {
    private RoundImageView bgIv;
    private int direction;
    private int mBlurBgIndex;
    private int mCloseButtonIndex;
    private int mEndCardIndex;
    private ImageView mEndCardIv;
    private int mHeight;
    private OnEndCardListener mListener;
    private int mOrientation;
    private int mWidth;

    public interface OnEndCardListener {
        void onClickEndCard();

        void onCloseEndCard();
    }

    class a implements ImageLoader.ImageLoaderListener {
        final /* synthetic */ CPAdResponse a;
        final /* synthetic */ EndCardView b;

        a(EndCardView r1, CPAdResponse r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.tradplus.ads.base.network.util.ImageLoader.ImageLoaderListener
        public void onFail(String r3, String r4) {
            LogUtil.ownShow("getend_card url = " + r3 + " emsg = " + r4);
        }

        @Override // com.tradplus.ads.base.network.util.ImageLoader.ImageLoaderListener
        public void onSuccess(String r4, Bitmap r5) {
            EndCardView r0 = this.b;
            if (TextUtils.equals(r4, EndCardView.access$100(r0, this.a, EndCardView.access$000(r0))) == false) goto L6;
            EndCardView.access$200(this.b).setImageBitmap(r5);
            Bitmap r6 = BitmapUtil.blurBitmap(this.b.getContext(), r5);
            EndCardView.access$300(this.b).setImageBitmap(r6);
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ EndCardView a;

        b(EndCardView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (EndCardView.access$400(this.a) == null) goto L6;
            EndCardView.access$400(this.a).onClickEndCard();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ EndCardView a;

        c(EndCardView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (EndCardView.access$400(this.a) == null) goto L6;
            EndCardView.access$400(this.a).onCloseEndCard();
            return;
        }
    }

    public EndCardView(ViewGroup r2, int r3, int r4, CPAdResponse r5, int r6, OnEndCardListener r7, int r8) {
        super(r2.getContext());
        this.mBlurBgIndex = 0;
        this.mEndCardIndex = 1;
        this.mCloseButtonIndex = 2;
        this.mListener = r7;
        this.mOrientation = r6;
        this.direction = r8;
        this.mWidth = r3;
        this.mHeight = r4;
        init();
        attachTo(r2);
        loadBitmap(r5);
    }

    static /* synthetic */ int access$000(EndCardView r0) {
        return r0.direction;
    }

    static /* synthetic */ String access$100(EndCardView r0, CPAdResponse r1, int r2) {
        return r0.getEndCardWithDeviceType(r1, r2);
    }

    static /* synthetic */ ImageView access$200(EndCardView r0) {
        return r0.mEndCardIv;
    }

    static /* synthetic */ RoundImageView access$300(EndCardView r0) {
        return r0.bgIv;
    }

    static /* synthetic */ OnEndCardListener access$400(EndCardView r0) {
        return r0.mListener;
    }

    private void attachTo(ViewGroup r4) {
        if (r4.getChildCount() != 2) goto L5;
        r4.removeViewAt(0);
    L5:
        r4.addView(this, 0, new RelativeLayout.LayoutParams(-1, -1));
    }

    private String getEndCardByIndex(CPAdResponse r6, int r7) {
        int r0 = 0;
    L4:
        if (r0 >= r6.getEnd_card().size()) goto L10;
        if (r6.getEnd_card().get(r0).getType().equals((r7 + 1) + "") == true) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        return r6.getEnd_card().get(r0).getUrl();
    L10:
        return "";
    }

    private String getEndCardWithDeviceType(CPAdResponse r4, int r5) {
        LogUtil.ownShow("getEnd_cardcpAdResponse = " + JSON.toJSONString(r4));
        if (TextUtils.equals(TPDataManager.getInstance().getDeviceType(), "1") == false) goto L14;
        if (this.mOrientation != 2) goto L9;
        String r6 = getEndCardByIndex(r4, 1);
        if (TextUtils.isEmpty(r6) == false) goto L22;
        this.mEndCardIv.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return getEndCardByIndex(r4, 0);
    L22:
        return r6;
    L9:
        String r7 = getEndCardByIndex(r4, 0);
        if (TextUtils.isEmpty(r7) == false) goto L24;
        this.mEndCardIv.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return getEndCardByIndex(r4, 1);
    L24:
        return r7;
    L14:
        if (this.mOrientation != 2) goto L18;
        String r8 = getEndCardByIndex(r4, 3);
        if (TextUtils.isEmpty(r8) == true) goto L26;
        return r8;
    L26:
        return getEndCardByIndex(r4, 2);
    L18:
        String r9 = getEndCardByIndex(r4, 2);
        if (TextUtils.isEmpty(r9) == true) goto L21;
        return r9;
    L21:
        return getEndCardByIndex(r4, 3);
    }

    private void init() {
        RoundImageView r0 = new RoundImageView(getContext());
        this.bgIv = r0;
        r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.mEndCardIv = new RoundImageView(getContext());
        ViewGroup.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(this.mWidth, this.mHeight);
        r2.addRule(13);
        addView(this.bgIv, this.mBlurBgIndex, r1);
        addView(this.mEndCardIv, this.mEndCardIndex, r2);
        setOnClickListener(new b(this));
        initCloseButton();
    }

    private void initCloseButton() {
        if (getChildAt(this.mCloseButtonIndex) == null) goto L5;
        removeViewAt(this.mCloseButtonIndex);
    L5:
        ImageView r0 = new ImageView(getContext());
        r0.setImageResource(CommonUtil.getResId(getContext(), "cp_video_close", "drawable"));
        int r1 = (int) TypedValue.applyDimension(1, 29.0f, getContext().getResources().getDisplayMetrics());
        int r2 = (int) TypedValue.applyDimension(1, 30.0f, getContext().getResources().getDisplayMetrics());
        int r3 = (int) TypedValue.applyDimension(1, 19.0f, getContext().getResources().getDisplayMetrics());
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(r1, r1);
        r4.addRule(11);
        r4.rightMargin = r3;
        r4.topMargin = r2;
        addView(r0, this.mCloseButtonIndex, r4);
        ViewUtil.expandTouchArea(r0, r1 / 2);
        r0.setOnClickListener(new c(this));
    }

    private void loadBitmap(CPAdResponse r6) {
        ImageLoader.getInstance(getContext()).load(new ResourceEntry(1, getEndCardWithDeviceType(r6, this.direction)), this.mWidth, this.mHeight, new a(this, r6));     // Catch: Exception -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
