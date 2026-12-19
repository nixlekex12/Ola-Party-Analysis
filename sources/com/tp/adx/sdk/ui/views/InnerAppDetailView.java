package com.tp.adx.sdk.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tp.adx.sdk.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class InnerAppDetailView extends FrameLayout {
    public InnerSecondEndCardView.f a;
    public Button b;
    public ImageView c;
    public TextView d;
    public InnerScrollDetailView f;

    public class a implements View.OnClickListener {
        public final /* synthetic */ InnerAppDetailView a;

        public a(InnerAppDetailView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            InnerSecondEndCardView.f r2 = this.a.a;
            if (r2 == null) goto L6;
            r2.a();
            return;
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ InnerAppDetailView a;

        public b(InnerAppDetailView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            InnerSecondEndCardView.f r4 = this.a.a;
            if (r4 == null) goto L6;
            r4.a("", "button");
            return;
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ InnerAppDetailView a;

        public c(InnerAppDetailView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            InnerSecondEndCardView.f r4 = this.a.a;
            if (r4 == null) goto L6;
            r4.a("", "background");
            return;
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ InnerAppDetailView a;

        public d(InnerAppDetailView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            InnerSecondEndCardView.f r4 = this.a.a;
            if (r4 == null) goto L6;
            r4.a("", "background");
            return;
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ InnerAppDetailView a;

        public e(InnerAppDetailView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            InnerSecondEndCardView.f r4 = this.a.a;
            if (r4 == null) goto L6;
            r4.a("", RemoteMessageConst.Notification.ICON);
            return;
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ InnerAppDetailView a;

        public f(InnerAppDetailView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            InnerSecondEndCardView.f r4 = this.a.a;
            if (r4 == null) goto L6;
            r4.a("", "appname");
            return;
        }
    }

    public InnerAppDetailView(Context r1, AttributeSet r2) {
        super(r1, r2);
        a(r1);
    }

    public void a(Context r3) {
        if (r3.getResources().getConfiguration().orientation != 2) goto L5;
        String r0 = "tp_inner_layout_app_detail_hor";
    L6:
        View.inflate(r3, ResourceUtils.getLayoutIdByName(r3, r0), this);
        Button r1 = (Button) findViewById(ResourceUtils.getViewIdByName(r3, "tp_inner_btn_close"));
        this.b = r1;
        r1.setOnClickListener(new a(this));
        ((Button) findViewById(ResourceUtils.getViewIdByName(r3, "tp_inner_btn_cta"))).setOnClickListener(new b(this));
        ((LinearLayout) findViewById(ResourceUtils.getViewIdByName(r3, "tp_inner_layout_detail"))).setOnClickListener(new c(this));
        ((Button) findViewById(ResourceUtils.getViewIdByName(r3, "tp_inner_btn_cover"))).setOnClickListener(new d(this));
        ImageView r2 = (ImageView) findViewById(ResourceUtils.getViewIdByName(r3, "tp_inner_img_icon"));
        this.c = r2;
        r2.setOnClickListener(new e(this));
        TextView r4 = (TextView) findViewById(ResourceUtils.getViewIdByName(r3, "tp_inner_tv_name"));
        this.d = r4;
        r4.setOnClickListener(new f(this));
        this.f = (InnerScrollDetailView) findViewById(ResourceUtils.getViewIdByName(r3, "tp_inner_scroll_detail"));
        return;
    L5:
        r0 = "tp_inner_layout_app_detail";
        goto L6
    }

    public void setOnSecondEndCardClickListener(InnerSecondEndCardView.f r1) {
        this.a = r1;
    }
}
