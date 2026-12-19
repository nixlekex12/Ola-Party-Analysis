package com.yy.hiyo.share.invite;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.ui.toast.h;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d extends YYLinearLayout implements View.OnClickListener {
    private com.yy.hiyo.share.invite.a a;
    private LinearLayout b;
    private SimpleTitleBar c;
    private View d;
    private YYLinearLayout f;

    class a implements View.OnClickListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (d.r(this.a) == null) goto L6;
            d.r(this.a).onBack();
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.N(com.yy.base.g.b) == true) goto L6;
            h.c(x0.k(R.string.network_error), 0);
            return;
        }
    }

    public d(Context r2, com.yy.hiyo.share.invite.a r3) {
        super(r2);
        View.inflate(r2, R.layout.share_select_list_page, this);
        this.a = r3;
        this.c = (SimpleTitleBar) findViewById(R.id.stb);
        this.b = (LinearLayout) findViewById(R.id.ll_platform_container);
        this.d = findViewById(R.id.platform_other);
        this.f = (YYLinearLayout) findViewById(R.id.ll_content_view);
        this.d.setOnClickListener(this);
        this.c.setLeftTitle(getResources().getString(R.string.share_platform_title));
        this.c.C3(R.drawable.icon_nav_back, new a(this));
        u();
    }

    private void A(int r3) {
        com.yy.hiyo.share.invite.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.xq(r3, "invitefriend");
        return;
    }

    static /* synthetic */ com.yy.hiyo.share.invite.a r(d r0) {
        return r0.a;
    }

    private void s() {
        YYTextView r0 = new YYTextView(getContext());
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-1, -2);
        r1.leftMargin = w0.d(15.0f);
        r1.rightMargin = w0.d(15.0f);
        r1.bottomMargin = w0.d(3.0f);
        r1.topMargin = w0.d(3.0f);
        r0.setLayoutParams(r1);
        r0.setTextColor(i.e("#999999"));
        r0.setTextSize(2, 11.0f);
        r0.setLineSpacing(10.0f, 1.0f);
        r0.setText(p1.p(x0.k(R.string.tips_vietnam_invite_platform), new Object[]{this.a.kF()}));
        this.b.addView(r0);
    }

    private void u() {
        com.yy.hiyo.share.invite.a r0 = this.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.Pq() == false) goto L8;
        List<com.yy.hiyo.share.base.a> r1 = this.a.RG();
    L9:
        if (r1 != null) goto L12;
        return;
    L12:
        if (this.a.Pq() == false) goto L14;
        r1 = this.a.EA(r1);
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
        r2.bottomMargin = 0;
        this.c.setLayoutParams(r2);
        s();
    L14:
        Iterator<com.yy.hiyo.share.base.a> r3 = r1.iterator();
    L16:
        if (r3.hasNext() == false) goto L43;
        com.yy.hiyo.share.base.a r4 = r3.next();
        View r5 = LayoutInflater.from(getContext()).inflate(R.layout.share_select_list_page_item, this.b, false);
        switch(r4.b()) {
            case 1: goto L29;
            case 2: goto L28;
            case 3: goto L27;
            case 4: goto L19;
            case 5: goto L26;
            case 6: goto L25;
            case 7: goto L24;
            case 8: goto L19;
            case 9: goto L23;
            case 10: goto L22;
            case 11: goto L21;
            case 12: goto L20;
            default: goto L19;
        };
    L19:
        int r6 = 0;
        int r7 = 0;
    L30:
        TextView r8 = (TextView) r5.findViewById(R.id.tv_platform);
        YYImageView r9 = (YYImageView) r5.findViewById(R.id.iv_platform);
        r8.setText(r4.c());
        r5.setId(r6);
        r5.setOnClickListener(this);
        r9.setImageResource(r7);
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
        if (r10 == null) goto L34;
        int r11 = w0.d(30.0f);
        r10.width = r11;
        r10.height = r11;
        r9.setLayoutParams(r10);
    L34:
        if (this.a.Pq() == false) goto L42;
        YYTextView r12 = (YYTextView) r5.findViewById(R.id.tv_hot);
        int r13 = 0;
    L37:
        if (r13 >= this.a.Fz().size()) goto L42;
        if (p1.n(x0.k(r4.c()), this.a.Fz().get(r13)) == true) goto L40;
        r13 = r13 + 1;
        goto L37
    L40:
        r12.setVisibility(0);
    L42:
        this.b.addView(r5);
        goto L16
    L20:
        r6 = R.id.share_platform_xender;
        r7 = R.drawable.ico_share_xender_small;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "4").p("page_id", "1"));
        goto L30
    L21:
        r6 = R.id.share_platform_zalo;
        r7 = R.drawable.ico_share_zalo_small;
        goto L30
    L22:
        r6 = R.id.share_copy_link;
        r7 = R.drawable.ico_share_copy_link;
        goto L30
    L23:
        r6 = R.id.share_platform_vk;
        r7 = R.drawable.ico_share_vk;
        goto L30
    L24:
        r6 = R.id.share_platform_snapchat;
        r7 = R.drawable.ico_share_snapchat;
        goto L30
    L25:
        r6 = R.id.share_platform_messenger;
        r7 = R.drawable.ico_share_messenger;
        goto L30
    L26:
        r6 = R.id.share_platform_facebook;
        r7 = R.drawable.ico_share_facebook_small;
        goto L30
    L27:
        r6 = R.id.share_platform_instagram;
        r7 = R.drawable.ico_share_ins_small;
        goto L30
    L28:
        r6 = R.id.share_platform_whatsapp;
        r7 = R.drawable.ico_share_whatsapp_small;
        goto L30
    L29:
        r6 = R.id.share_platform_line;
        r7 = R.drawable.ico_share_line_small;
        goto L30
    L43:
        return;
    L8:
        r1 = this.a.gi();
        goto L9
    }

    private void z(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "1").p("share_channel", r4));
    }

    public View getOffsetView() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r5) {
        u.W(new b(this));
        if (r5.getId() != R.id.share_platform_whatsapp) goto L6;
        A(2);
        z("3");
        return;
    L6:
        if (r5.getId() != R.id.share_platform_vk) goto L10;
        A(9);
        String r6 = "6";
    L8:
        z(r6);
        return;
    L10:
        if (r5.getId() != R.id.share_platform_facebook) goto L13;
        A(5);
        z("1");
        return;
    L13:
        if (r5.getId() != R.id.share_platform_messenger) goto L17;
        int r7 = 6;
    L15:
        A(r7);
        return;
    L17:
        if (r5.getId() != R.id.share_platform_instagram) goto L20;
        A(3);
        r6 = "4";
        goto L8
    L20:
        if (r5.getId() != R.id.share_platform_line) goto L23;
        A(1);
        r6 = "2";
        goto L8
    L23:
        if (r5.getId() != R.id.platform_other) goto L26;
        A(0);
        r6 = "5";
        goto L8
    L26:
        if (r5.getId() != R.id.share_platform_zalo) goto L29;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "3").p("page_id", "1"));
        r7 = 11;
        goto L15
    L29:
        if (r5.getId() != R.id.share_platform_xender) goto L32;
        A(12);
        r6 = "12";
        goto L8
    L32:
        if (r5.getId() != R.id.share_copy_link) goto L35;
        r7 = 10;
        goto L15
    L35:
        if (r5.getId() != R.id.share_platform_snapchat) goto L41;
        A(7);
        r6 = "13";
        goto L8
    }
}
