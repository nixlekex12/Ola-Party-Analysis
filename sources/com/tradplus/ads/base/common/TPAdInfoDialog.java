package com.tradplus.ads.base.common;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tradplus.ads.base.CommonUtil;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.common.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class TPAdInfoDialog extends Dialog {
    private Button btn_close;
    private Context context;
    private boolean isAutoload;
    private LinearLayout layout_info;
    private TPAdInfo tpAdInfo;

    public TPAdInfoDialog(Context r1, TPAdInfo r2, boolean r3) {
        super(r1);
        this.context = r1;
        this.tpAdInfo = r2;
        this.isAutoload = r3;
    }

    private void bindTextView(String r4, String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        TextView r0 = new TextView(this.context);
        r0.setTextSize(18.0f);
        r0.setTextColor(this.context.getResources().getColor(R.color.white));
        r0.setPadding(20, 10, 20, 10);
        r0.setText(r4 + ":" + r5);
        this.layout_info.addView(r0);
    }

    private void setInfoText() {
        Log.i("TPSensorManager", "tpAdInfo setInfoText " + this.tpAdInfo);
        TPAdInfo r0 = this.tpAdInfo;
        if (r0 != null) goto L5;
        return;
    L5:
        bindTextView("AdUnitId", r0.tpAdUnitId);
        bindTextView("Format", this.tpAdInfo.format);
        bindTextView("Network", this.tpAdInfo.adSourceName);
        bindTextView("Network Placement", this.tpAdInfo.adSourceId);
        bindTextView("Ecpm($)", this.tpAdInfo.ecpm);
        bindTextView("Ecpmcny(￥)", this.tpAdInfo.ecpmcny);
        bindTextView("EcpmPrecision", this.tpAdInfo.ecpmPrecision);
        bindTextView("EcpmLevel", this.tpAdInfo.ecpmLevel);
        bindTextView("Load Time(ms)", this.tpAdInfo.loadTime + "");
        bindTextView("Reward Name", this.tpAdInfo.rewardName);
        bindTextView("Reward Number", this.tpAdInfo.rewardNumber + "");
        bindTextView("ISO Code", this.tpAdInfo.isoCode);
        bindTextView("isBidding", this.tpAdInfo.isBiddingNetwork + "");
        bindTextView("Waterfall Index", this.tpAdInfo.waterfallIndex + "");
        bindTextView("RequestId", this.tpAdInfo.requestId);
        bindTextView("Channel", this.tpAdInfo.channel);
        bindTextView("SubChannel", this.tpAdInfo.subChannel);
        bindTextView("SceneId", this.tpAdInfo.sceneId);
        bindTextView("BucketId", this.tpAdInfo.bucketId);
        bindTextView("SegmentId", this.tpAdInfo.segmentId);
        bindTextView("is Autoload", this.isAutoload + "");
    }

    private void setWindowSize() {
        DisplayMetrics r0 = new DisplayMetrics();
        Activity r1 = GlobalTradPlus.getInstance().getActivity();
        if (r1 != null) goto L5;
        int r2 = 1920;
        int r3 = 1080;
    L6:
        WindowManager.LayoutParams r4 = getWindow().getAttributes();
        r4.height = (int) (((double) r2) * 0.7d);
        r4.width = (int) (((double) r3) * 0.85d);
        r4.alpha = 0.7f;
        r4.dimAmount = 0.0f;
        getWindow().setAttributes(r4);
        return;
    L5:
        r1.getWindowManager().getDefaultDisplay().getMetrics(r0);
        int r5 = r0.heightPixels;
        r3 = r0.widthPixels;
        r2 = r5;
        goto L6
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        requestWindowFeature(1);
        setContentView(ResourceUtils.getLayoutIdByName(this.context, "tp_layout_adinfo"));
        this.layout_info = (LinearLayout) findViewById(CommonUtil.getResId(this.context, "tp_layout_info", "id"));
        Button r4 = (Button) findViewById(CommonUtil.getResId(this.context, "btn_close", "id"));
        this.btn_close = r4;
        r4.setOnClickListener(new AnonymousClass1(this));
        setWindowSize();
        setInfoText();
    }
}
