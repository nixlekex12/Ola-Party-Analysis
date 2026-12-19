package com.yy.hiyo.share.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import com.yy.hiyo.share.base.o;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class i extends YYRelativeLayout implements com.yy.hiyo.share.base.e, View.OnClickListener {
    private Context a;
    private YYImageView b;
    private CircleImageView c;
    private YYTextView d;
    private YYTextView f;
    private YYTextView g;
    private YYLinearLayout h;
    private com.yy.hiyo.share.base.j i;

    public i(Context r1, com.yy.hiyo.share.base.j r2) {
        super(r1);
        this.a = r1;
        this.i = r2;
        S();
    }

    private void S() {
        LayoutInflater.from(this.a).inflate(R.layout.page_share_card, this);
        this.b = (YYImageView) findViewById(R.id.iv_card_bg);
        this.c = (CircleImageView) findViewById(R.id.iv_icon);
        this.d = (YYTextView) findViewById(R.id.tv_title);
        this.f = (YYTextView) findViewById(R.id.tv_subtitle);
        this.g = (YYTextView) findViewById(R.id.tv_share_tip);
        this.h = (YYLinearLayout) findViewById(R.id.llyt_channel);
    }

    public void T(List<com.yy.hiyo.share.base.a> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        int r1 = 0;
    L6:
        if (r1 >= r8.size()) goto L31;
        com.yy.hiyo.share.base.a r2 = r8.get(r1);
        YYImageView r3 = new YYImageView(this.a);
        int r4 = w0.d(40.0f);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(r4, r4);
        int r6 = w0.d(16.0f);
        if (r1 != (r8.size() - 1)) goto L14;
        if (e0.i() == false) goto L12;
        r5.leftMargin = 0;
    L18:
        switch(r2.b()) {
            case 0: goto L29;
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L26;
            case 4: goto L19;
            case 5: goto L25;
            case 6: goto L24;
            case 7: goto L23;
            case 8: goto L19;
            case 9: goto L22;
            case 10: goto L21;
            case 11: goto L20;
            default: goto L19;
        };
    L19:
        int r7 = 0;
        int r9 = 0;
    L30:
        r3.setId(r7);
        r3.setImageResource(r9);
        this.h.addView(r3, r5);
        r3.setOnClickListener(this);
        r1 = r1 + 1;
        goto L6
    L20:
        r7 = R.id.share_platform_zalo;
        r9 = R.drawable.ico_share_zalo;
        goto L30
    L21:
        r7 = R.id.share_copy_link;
        r9 = R.drawable.selector_share_copylink;
        goto L30
    L22:
        r7 = R.id.share_platform_vk;
        r9 = R.drawable.ico_share_vk;
        goto L30
    L23:
        r7 = R.id.share_platform_snapchat;
        r9 = R.drawable.ico_share_snapchat;
        goto L30
    L24:
        r7 = R.id.share_platform_messenger;
        r9 = R.drawable.ico_share_messenger;
        goto L30
    L25:
        r7 = R.id.share_platform_facebook;
        r9 = R.drawable.ico_share_facebook;
        goto L30
    L26:
        r7 = R.id.share_platform_instagram;
        r9 = R.drawable.ico_share_ins;
        goto L30
    L27:
        r7 = R.id.share_platform_whatsapp;
        r9 = R.drawable.ico_share_whatsapp;
        goto L30
    L28:
        r7 = R.id.share_platform_line;
        r9 = R.drawable.ico_share_line;
        goto L30
    L29:
        r7 = R.id.share_system;
        r9 = R.drawable.selector_share_others;
        goto L30
    L12:
        r5.rightMargin = 0;
        goto L18
    L14:
        if (e0.i() == false) goto L16;
        r5.leftMargin = r6;
        goto L18
    L16:
        r5.rightMargin = r6;
        goto L18
    }

    public void U(o r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.d.setText(r4.d);
        com.yy.base.imageloader.g.R(this.c, r4.a, r4.b);
        this.b.setImageResource(r4.c);
        this.f.setText(r4.e);
        this.g.setText(r4.f);
        T(r4.g);
    }

    @Override // com.yy.hiyo.share.base.e
    public View getContentView() {
        return this;
    }

    @Override // com.yy.hiyo.share.base.e
    public View getShareImage() {
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        int r3 = ShareChannelIdDef.b(r2.getId());
        if (r3 == (-1)) goto L8;
        com.yy.hiyo.share.base.j r0 = this.i;
        if (r0 == null) goto L9;
        r0.a(r3);
        return;
    L9:
        return;
    }
}
