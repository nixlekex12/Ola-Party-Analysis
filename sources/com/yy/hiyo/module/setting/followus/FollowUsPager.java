package com.yy.hiyo.module.setting.followus;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class FollowUsPager extends YYFrameLayout {
    private Context a;
    private com.yy.hiyo.module.setting.followus.b b;

    class a implements View.OnClickListener {
        final /* synthetic */ FollowUsPager a;

        a(FollowUsPager r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (FollowUsPager.gc(this.a) == null) goto L6;
            FollowUsPager.gc(this.a).fN();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ FollowUsPager a;

        b(FollowUsPager r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (FollowUsPager.gc(this.a) == null) goto L6;
            FollowUsPager.gc(this.a).H5();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ FollowUsPager a;

        c(FollowUsPager r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (FollowUsPager.gc(this.a) == null) goto L6;
            FollowUsPager.gc(this.a).re();
            return;
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ FollowUsPager a;

        d(FollowUsPager r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (FollowUsPager.gc(this.a) == null) goto L6;
            FollowUsPager.gc(this.a).onBack();
            return;
        }
    }

    public FollowUsPager(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public FollowUsPager(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    public FollowUsPager(Context r1, com.yy.hiyo.module.setting.followus.b r2) {
        super(r1);
        this.a = r1;
        this.b = r2;
        hc();
    }

    static /* synthetic */ com.yy.hiyo.module.setting.followus.b gc(FollowUsPager r0) {
        return r0.b;
    }

    private void hc() {
        LayoutInflater.from(this.a).inflate(R.layout.layout_follow_us_on, this);
        lc();
        jc();
    }

    private void jc() {
        RelativeLayout r0 = (RelativeLayout) findViewById(R.id.rl_follow_us_fb);
        RelativeLayout r1 = (RelativeLayout) findViewById(R.id.rl_follow_us_ins);
        LinearLayout r2 = (LinearLayout) findViewById(R.id.ll_follow_us_whatsappp);
        com.yy.weight.press.a.a(r0);
        com.yy.weight.press.a.a(r1);
        r0.setOnClickListener(new a(this));
        r1.setOnClickListener(new b(this));
        r2.setOnClickListener(new c(this));
    }

    private void lc() {
        SimpleTitleBar r0 = (SimpleTitleBar) findViewById(R.id.stb_title_bar);
        r0.setLeftTitle(x0.k(R.string.title_follows_us_on));
        r0.C3(R.drawable.icon_nav_back, new d(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
