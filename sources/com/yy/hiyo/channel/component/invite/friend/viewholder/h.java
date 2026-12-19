package com.yy.hiyo.channel.component.invite.friend.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class h extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.base.bean.invite.c> implements View.OnClickListener {
    private LinearLayout b;
    private b c;

    class a extends BaseItemBinder<com.yy.hiyo.channel.base.bean.invite.c, h> {
        final /* synthetic */ b b;

        a(b r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected h q(@NonNull LayoutInflater r2, @NonNull ViewGroup r3) {
            YYLinearLayout r4 = new YYLinearLayout(r3.getContext());
            r4.setOrientation(0);
            int r0 = w0.d(5.0f);
            r4.setPadding(r0, 0, r0, 0);
            r4.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            h r5 = new h(r4);
            r5.w(this.b);
            return r5;
        }
    }

    public interface b {
        void a(int r1);

        void p();
    }

    public h(LinearLayout r1) {
        super(r1);
        this.b = r1;
    }

    private void s(com.yy.hiyo.share.base.a r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r0 = r4.b();
        int r2 = 0;
        if (r0 != 1) goto L7;
        r2 = R.id.share_platform_line;
        int r1 = R.drawable.select_share_line_bg;
    L29:
        t(r2, r1, r4.c());
        return;
    L7:
        if (r0 != 2) goto L9;
        r2 = R.id.share_platform_whatsapp;
        r1 = R.drawable.select_share_whatsapp_bg;
        goto L29
    L9:
        if (r0 != 3) goto L11;
        r2 = R.id.share_platform_instagram;
        r1 = R.drawable.select_share_ins_bg;
        goto L29
    L11:
        if (r0 != 5) goto L13;
        r2 = R.id.share_platform_facebook;
        r1 = R.drawable.select_share_fb_bg;
        goto L29
    L13:
        if (r0 != 6) goto L15;
        r2 = R.id.share_platform_messenger;
        r1 = R.drawable.select_share_messenger_bg;
        goto L29
    L15:
        if (r0 != 9) goto L17;
        r2 = R.id.share_platform_vk;
        r1 = R.drawable.select_share_vk_bg;
        goto L29
    L17:
        if (r0 != 10) goto L19;
        r2 = R.id.share_copy_link;
        r1 = R.drawable.select_share_copy_bg;
        goto L29
    L19:
        if (r0 == 13) goto L21;
        r1 = 0;
        goto L29
    L21:
        r2 = R.id.share_native;
        r1 = R.drawable.select_share_native_bg;
        goto L29
    }

    private void t(int r8, int r9, int r10) {
        if (r8 <= 0) goto L5;
        YYLinearLayout r0 = new YYLinearLayout(this.b.getContext());
        r0.setOrientation(1);
        int r2 = w0.d(50.0f);
        int r4 = w0.d(10.0f);
        int r3 = w0.d(10.0f);
        YYImageView r5 = new YYImageView(this.b.getContext());
        r5.setId(r8);
        r5.setBackgroundResource(r9);
        YYTextView r11 = new YYTextView(this.b.getContext());
        r11.setSingleLine();
        r11.setTextSize(12.0f);
        r11.setTextColor(com.yy.base.utils.i.e("#999999"));
        r11.setText(x0.k(r10));
        r0.addView(r5, r2, r2);
        r0.addView(r11);
        r0.setId(r8);
        this.b.addView(r0);
        ((LinearLayout.LayoutParams) r5.getLayoutParams()).gravity = 1;
        LinearLayout.LayoutParams r12 = (LinearLayout.LayoutParams) r11.getLayoutParams();
        r12.width = -1;
        r12.topMargin = w0.d(6.0f);
        r11.setGravity(1);
        LinearLayout.LayoutParams r13 = (LinearLayout.LayoutParams) r0.getLayoutParams();
        r13.topMargin = r4;
        r13.bottomMargin = r4;
        r13.leftMargin = r3;
        r13.rightMargin = r3;
        r13.width = w0.d(80.0f);
        r0.setOnClickListener(this);
        return;
    }

    public static BaseItemBinder u(b r1) {
        return new a(r1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        int r4 = r3.getId();
        b r0 = this.c;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r4 != R.id.share_platform_report) goto L8;
        r0.p();
        return;
    L8:
        int r5 = ShareChannelIdDef.b(r4);
        if (r5 == (-1)) goto L13;
        this.c.a(r5);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.base.bean.invite.c r1) {
        v(r1);
    }

    public void v(com.yy.hiyo.channel.base.bean.invite.c r4) {
        super.setData(r4);
        this.b.removeAllViews();
        if (r4 == null) goto L5;
    L7:
        Iterator<com.yy.hiyo.share.base.a> r5 = r4.b().iterator();
    L9:
        if (r5.hasNext() == false) goto L17;
        com.yy.hiyo.share.base.a r0 = r5.next();
        if (r0.b() == 5) goto L16;
        if (r0.b() == 3) goto L16;
        if (r0.b() != 2) goto L9;
    L16:
        s(r0);
        goto L9
    L17:
        t(R.id.share_platform_report, R.drawable.share_report, R.string.short_tips_share_report);
        return;
    L5:
        if (r4.b() == null) goto L7;
    }

    public void w(b r1) {
        this.c = r1;
    }
}
