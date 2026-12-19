package com.tradplus.crosspro.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.base.network.util.ImageLoader;
import com.tradplus.ads.base.network.util.ResourceEntry;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class EndCardBannerView extends LinearLayout {
    private Button btn_click;
    private Context context;
    private ImageView img_icon;
    private BannerView.OnBannerClickListener onBannerClickListener;
    private TextView tv_choice;
    private TextView tv_desc;
    private TextView tv_title;

    public interface OnBannerClickListener {
        void onClick();
    }

    class a implements View.OnClickListener {
        final /* synthetic */ EndCardBannerView a;

        a(EndCardBannerView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (EndCardBannerView.access$000(this.a) == null) goto L6;
            EndCardBannerView.access$000(this.a).onClick();
            return;
        }
    }

    class b implements ImageLoader.ImageLoaderListener {
        final /* synthetic */ EndCardBannerView a;

        b(EndCardBannerView r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.base.network.util.ImageLoader.ImageLoaderListener
        public void onFail(String r1, String r2) {
        }

        @Override // com.tradplus.ads.base.network.util.ImageLoader.ImageLoaderListener
        public void onSuccess(String r1, Bitmap r2) {
            EndCardBannerView.access$100(this.a).setImageBitmap(r2);
        }
    }

    public EndCardBannerView(Context r1, AttributeSet r2) {
        super(r1, r2);
        init(r1);
    }

    public EndCardBannerView(Context r1, BannerView.OnBannerClickListener r2) {
        super(r1);
        this.onBannerClickListener = r2;
        init(r1);
    }

    static /* synthetic */ BannerView.OnBannerClickListener access$000(EndCardBannerView r0) {
        return r0.onBannerClickListener;
    }

    static /* synthetic */ ImageView access$100(EndCardBannerView r0) {
        return r0.img_icon;
    }

    private void attachTo(ViewGroup r4) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        r0.addRule(11);
        r4.addView(this, r0);
        setVisibility(8);
    }

    private void loadBitmap(CPAdResponse r5) {
        ViewGroup.LayoutParams r0 = this.img_icon.getLayoutParams();     // Catch: Exception -> L4 Throwable -> L6
        ImageLoader.getInstance(getContext()).load(new ResourceEntry(1, r5.getIcon()), r0.width, r0.height, new b(this));     // Catch: Exception -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public boolean canShow() {
        return !TextUtils.isEmpty(this.tv_title.getText().toString());
    }

    public void init(Context r2) {
        this.context = r2;
        if (DeviceUtils.isScreenLandscapeOrientation(r2) == false) goto L5;
        String r0 = "cp_layout_endcard_banner_land";
    L6:
        View.inflate(r2, ResourceUtils.getLayoutIdByName(r2, r0), this);
        this.img_icon = (ImageView) findViewById(ResourceUtils.getViewIdByName(r2, "cp_img_icon"));
        this.tv_title = (TextView) findViewById(ResourceUtils.getViewIdByName(r2, "cp_tv_title"));
        this.tv_desc = (TextView) findViewById(ResourceUtils.getViewIdByName(r2, "cp_tv_desc"));
        this.btn_click = (Button) findViewById(ResourceUtils.getViewIdByName(r2, "cp_btn_click"));
        this.tv_choice = (TextView) findViewById(ResourceUtils.getViewIdByName(r2, "cp_tv_choice"));
        return;
    L5:
        r0 = "cp_layout_endcard_banner";
        goto L6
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
