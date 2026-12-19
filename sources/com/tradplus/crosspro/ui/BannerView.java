package com.tradplus.crosspro.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tradplus.ads.base.CommonUtil;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.base.network.util.ImageLoader;
import com.tradplus.ads.base.network.util.ResourceEntry;
import com.tradplus.ads.common.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class BannerView extends LinearLayout {
    private Button btn_click;
    private Context context;
    private ImageView img_icon;
    private OnBannerClickListener onBannerClickListener;
    private TextView tv_choice;
    private TextView tv_desc;
    private TextView tv_title;

    public interface OnBannerClickListener {
        void onClick();
    }

    class a implements View.OnClickListener {
        final /* synthetic */ BannerView a;

        a(BannerView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (BannerView.access$000(this.a) == null) goto L6;
            BannerView.access$000(this.a).onClick();
            return;
        }
    }

    class b implements ImageLoader.ImageLoaderListener {
        final /* synthetic */ BannerView a;

        b(BannerView r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.base.network.util.ImageLoader.ImageLoaderListener
        public void onFail(String r1, String r2) {
        }

        @Override // com.tradplus.ads.base.network.util.ImageLoader.ImageLoaderListener
        public void onSuccess(String r1, Bitmap r2) {
            BannerView.access$100(this.a).setImageBitmap(r2);
        }
    }

    public BannerView(Context r1, AttributeSet r2) {
        super(r1, r2);
        init(r1);
    }

    public BannerView(Context r1, OnBannerClickListener r2) {
        super(r1);
        this.onBannerClickListener = r2;
        init(r1);
    }

    static /* synthetic */ OnBannerClickListener access$000(BannerView r0) {
        return r0.onBannerClickListener;
    }

    static /* synthetic */ ImageView access$100(BannerView r0) {
        return r0.img_icon;
    }

    private void attachTo(ViewGroup r5) {
        int r0 = (int) TypedValue.applyDimension(1, 2.0f, getContext().getResources().getDisplayMetrics());
        CommonUtil.dip2px(getContext(), 80.0f);
        if (this.img_icon.getVisibility() == 0) goto L5;
        CommonUtil.dip2px(getContext(), 85.0f);
    L5:
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -2);
        r1.addRule(12);
        r1.addRule(11);
        r1.leftMargin = r0;
        r1.rightMargin = r0;
        r1.bottomMargin = r0;
        r5.addView(this, r1);
    }

    private void loadBitmap(CPAdResponse r5) {
        ViewGroup.LayoutParams r0 = this.img_icon.getLayoutParams();     // Catch: Exception -> L4 Throwable -> L6
        ImageLoader.getInstance(getContext()).load(new ResourceEntry(1, r5.getIcon()), r0.width, r0.height, new b(this));     // Catch: Exception -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public void init(Context r2) {
        this.context = r2;
        View.inflate(r2, ResourceUtils.getLayoutIdByName(r2, "cp_layout_banner"), this);
        this.img_icon = (ImageView) findViewById(ResourceUtils.getViewIdByName(r2, "cp_img_icon"));
        this.tv_title = (TextView) findViewById(ResourceUtils.getViewIdByName(r2, "cp_tv_title"));
        this.tv_desc = (TextView) findViewById(ResourceUtils.getViewIdByName(r2, "cp_tv_desc"));
        this.btn_click = (Button) findViewById(ResourceUtils.getViewIdByName(r2, "cp_btn_click"));
        this.tv_choice = (TextView) findViewById(ResourceUtils.getViewIdByName(r2, "cp_tv_choice"));
    }

    public void initView(ViewGroup r3, CPAdResponse r4) {
        this.tv_title.setText(r4.getTitle());
        this.tv_desc.setText(r4.getDescription());
        this.btn_click.setText(r4.getButton());
        this.btn_click.setOnClickListener(new a(this));
        if (TradPlus.invoker().getChinaHandler() == null) goto L5;
        TextView r0 = this.tv_choice;
        String r1 = "广告";
    L6:
        r0.setText(r1);
        loadBitmap(r4);
        attachTo(r3);
        return;
    L5:
        r0 = this.tv_choice;
        r1 = "AD";
        goto L6
    }
}
