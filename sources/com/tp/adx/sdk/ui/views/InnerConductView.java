package com.tp.adx.sdk.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tp.adx.sdk.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class InnerConductView extends FrameLayout {
    public ImageView a;
    public c b;

    public class a implements View.OnClickListener {
        public final /* synthetic */ InnerConductView a;

        public a(InnerConductView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            c r3 = this.a.b;
            if (r3 == null) goto L6;
            ((com.tp.ads.g.a.C0634a) r3).a("button");
            return;
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ InnerConductView a;

        public b(InnerConductView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            c r3 = this.a.b;
            if (r3 == null) goto L6;
            ((com.tp.ads.g.a.C0634a) r3).a(RemoteMessageConst.Notification.ICON);
            return;
        }
    }

    public interface c {
    }

    public InnerConductView(Context r1, AttributeSet r2) {
        super(r1, r2);
        a(r1);
    }

    public void a(Context r2) {
        View.inflate(r2, ResourceUtils.getLayoutIdByName(r2, "tp_inner_layout_conduct"), this);
        this.a = (ImageView) findViewById(ResourceUtils.getViewIdByName(r2, "tp_img_icon"));
        ((Button) findViewById(ResourceUtils.getViewIdByName(r2, "tp_btn_cta"))).setOnClickListener(new a(this));
        this.a.setOnClickListener(new b(this));
    }
}
