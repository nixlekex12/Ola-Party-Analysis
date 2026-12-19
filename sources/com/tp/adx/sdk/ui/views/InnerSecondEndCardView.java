package com.tp.adx.sdk.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tp.adx.sdk.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class InnerSecondEndCardView extends FrameLayout {
    public ImageView a;
    public ImageView b;
    public TextView c;
    public f d;

    public class a implements View.OnClickListener {
        public final /* synthetic */ InnerSecondEndCardView a;

        public a(InnerSecondEndCardView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            f r4 = this.a.d;
            if (r4 == null) goto L6;
            r4.a("", RemoteMessageConst.Notification.ICON);
            return;
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ InnerSecondEndCardView a;

        public b(InnerSecondEndCardView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            f r2 = this.a.d;
            if (r2 == null) goto L6;
            r2.a();
            return;
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ InnerSecondEndCardView a;

        public c(InnerSecondEndCardView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            f r4 = this.a.d;
            if (r4 == null) goto L6;
            r4.a("", "title");
            return;
        }
    }

    public class d implements View.OnClickListener {
        public d(InnerSecondEndCardView r1) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ InnerSecondEndCardView a;

        public e(InnerSecondEndCardView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            f r4 = this.a.d;
            if (r4 == null) goto L6;
            r4.a("", "button");
            return;
        }
    }

    public interface f {
        void a();

        void a(String r1, String r2);
    }

    public InnerSecondEndCardView(Context r1, AttributeSet r2) {
        super(r1, r2);
        a(r1);
    }

    public void a(Context r4) {
        View.inflate(r4, ResourceUtils.getLayoutIdByName(r4, "tp_inner_layout_second_endcard"), this);
        ImageView r1 = (ImageView) findViewById(ResourceUtils.getViewIdByName(r4, "tp_inner_img_endcard_icon"));
        this.a = r1;
        r1.setOnClickListener(new a(this));
        ImageView r2 = (ImageView) findViewById(ResourceUtils.getViewIdByName(r4, "tp_inner_btn_endcard_close"));
        this.b = r2;
        r2.setOnClickListener(new b(this));
        TextView r3 = (TextView) findViewById(ResourceUtils.getViewIdByName(r4, "tp_inner_tv_endcard_name"));
        this.c = r3;
        r3.setOnClickListener(new c(this));
        findViewById(ResourceUtils.getViewIdByName(r4, "tp_inner_layout_second_endcard")).setOnClickListener(new d(this));
        ((Button) findViewById(ResourceUtils.getViewIdByName(r4, "tp_inner_btn_endcard_get"))).setOnClickListener(new e(this));
    }
}
