package com.yy.hiyo.share.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import com.yy.hiyo.share.base.p;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class j implements com.yy.framework.core.ui.dialog.frame.f, View.OnClickListener {
    private View a;
    protected LinearLayout b;
    private p c;
    private DialogInterface.OnDismissListener d;
    private Dialog f;
    private List<com.yy.hiyo.share.base.a> g;

    public j(List<com.yy.hiyo.share.base.a> r1) {
        this.g = r1;
    }

    private void d() {
        List<com.yy.hiyo.share.base.a> r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<com.yy.hiyo.share.base.a> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L26;
        com.yy.hiyo.share.base.a r2 = r1.next();
        int r5 = 0;
        View r3 = LayoutInflater.from(this.b.getContext()).inflate(R.layout.share_channel_item, this.b, false);
        ImageView r4 = (ImageView) r3.findViewById(R.id.icon);
        TextView r6 = (TextView) r3.findViewById(R.id.text);
        if (this.g.indexOf(r2) != 0) goto L12;
        ViewGroup.MarginLayoutParams r7 = (ViewGroup.MarginLayoutParams) r3.getLayoutParams();
        int r8 = w0.d(5.0f);
        r7.leftMargin = r8;
        r7.setMarginStart(r8);
    L12:
        switch(r2.b()) {
            case 0: goto L23;
            case 1: goto L22;
            case 2: goto L21;
            case 3: goto L20;
            case 4: goto L13;
            case 5: goto L19;
            case 6: goto L18;
            case 7: goto L13;
            case 8: goto L13;
            case 9: goto L17;
            case 10: goto L16;
            case 11: goto L15;
            case 12: goto L13;
            case 13: goto L14;
            default: goto L13;
        };
    L13:
        int r9 = 0;
        int r10 = 0;
    L24:
        if (r5 <= 0) goto L7;
        r4.setImageResource(r9);
        r4.setId(r10);
        r6.setText(r5);
        this.b.addView(r3);
        r4.setOnClickListener(this);
        goto L7
    L14:
        r9 = R.drawable.share_native;
        r5 = R.string.friends;
        r10 = R.id.share_native;
        goto L24
    L15:
        r9 = R.drawable.ico_share_zalo;
        r5 = R.string.share_platform_zalo;
        r10 = R.id.share_platform_zalo;
        goto L24
    L16:
        r9 = R.drawable.selector_share_copylink;
        r5 = R.string.title_share_copy_link;
        r10 = R.id.share_copy_link;
        goto L24
    L17:
        r9 = R.drawable.share_vk_icon_selector;
        r5 = R.string.share_platform_vk;
        r10 = R.id.share_platform_vk;
        goto L24
    L18:
        r9 = R.drawable.share_messenger_icon_selector;
        r5 = R.string.share_platform_messenger;
        r10 = R.id.share_platform_messenger;
        goto L24
    L19:
        r9 = R.drawable.share_facebook_icon_selector;
        r5 = R.string.share_platform_facebook;
        r10 = R.id.share_platform_facebook;
        goto L24
    L20:
        r9 = R.drawable.share_ins_icon_selector;
        r5 = R.string.share_platform_instagram;
        r10 = R.id.share_platform_instagram;
        goto L24
    L21:
        r9 = R.drawable.share_whatspp_icon_selector;
        r5 = R.string.share_platform_whatsapp;
        r10 = R.id.share_platform_whatsapp;
        goto L24
    L22:
        r9 = R.drawable.share_line_icon_selector;
        r5 = R.string.share_platform_line;
        r10 = R.id.share_platform_line;
        goto L24
    L23:
        r9 = R.drawable.selector_share_others;
        r5 = R.string.share_platform_other;
        r10 = R.id.share_others;
        goto L24
    }

    protected void a() {
        Dialog r0 = this.f;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    protected int b() {
        return R.layout.dialog_share;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    protected View c() {
        return this.a;
    }

    public void e(p r1) {
        this.c = r1;
    }

    public void f(DialogInterface.OnDismissListener r1) {
        this.d = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        this.f = r4;
        View r0 = LayoutInflater.from(r4.getContext()).inflate(b(), null);
        this.a = r0;
        this.b = (LinearLayout) r0.findViewById(R.id.ll_share_container);
        d();
        r4.setContentView(this.a);
        r4.setCancelable(true);
        r4.setCanceledOnTouchOutside(true);
        DialogInterface.OnDismissListener r1 = this.d;
        if (r1 == null) goto L5;
        r4.setOnDismissListener(r1);
    L5:
        Window r5 = r4.getWindow();
        WindowManager.LayoutParams r2 = r5.getAttributes();
        r2.gravity = 80;
        r2.height = -2;
        r2.width = -1;
        r5.setAttributes(r2);
        r5.setWindowAnimations(R.style.DialogAnimation);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        int r3 = ShareChannelIdDef.b(r2.getId());
        if (r3 == (-1)) goto L7;
        p r0 = this.c;
        if (r0 == null) goto L7;
        r0.a(r3);
    L7:
        Dialog r4 = this.f;
        if (r4 == null) goto L11;
        r4.dismiss();
        return;
    }
}
