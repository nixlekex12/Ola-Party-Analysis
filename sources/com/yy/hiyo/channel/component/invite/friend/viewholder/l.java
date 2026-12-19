package com.yy.hiyo.channel.component.invite.friend.viewholder;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class l extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.base.bean.invite.c> implements View.OnClickListener {
    private final HashMap<View, Integer> b;
    private LinearLayout c;
    private b d;
    private com.yy.hiyo.channel.base.service.j f;

    class a extends BaseItemBinder<com.yy.hiyo.channel.base.bean.invite.c, l> {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
        final /* synthetic */ b c;

        a(com.yy.hiyo.channel.base.service.j r1, b r2) {
            this.b = r1;
            this.c = r2;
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
        protected l q(@NonNull LayoutInflater r5, @NonNull ViewGroup r6) {
            YYLinearLayout r7 = new YYLinearLayout(r6.getContext());
            r7.setOrientation(0);
            r7.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            HorizontalScrollView r1 = new HorizontalScrollView(r6.getContext());
            r1.addView(r7);
            r1.setHorizontalScrollBarEnabled(false);
            l r8 = new l(r1, this.b, null);
            r8.D(this.c);
            return r8;
        }
    }

    public interface b {
        void a(int r1);

        void p();
    }

    private l(ViewGroup r2, com.yy.hiyo.channel.base.service.j r3) {
        super(r2);
        this.b = new HashMap();
        this.c = (LinearLayout) r2.getChildAt(0);
        this.f = r3;
    }

    /* synthetic */ l(ViewGroup r1, com.yy.hiyo.channel.base.service.j r2, a r3) {
        this(r1, r2);
    }

    private /* synthetic */ void A(View r1) {
        E(r1);
    }

    private /* synthetic */ void B(View r1) {
        E(r1);
    }

    private void E(final View r6) {
        Integer r0 = this.b.get(r6);
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        r6.animate().cancel();
        if (r1 < 12) goto L11;
        r6.animate().alpha(0.0f).setDuration(1000).withEndAction(new i(r6)).start();
        return;
    L11:
        if (r6.getAlpha() != 0.0f) goto L13;
        ViewPropertyAnimator r2 = r6.animate().alpha(1.0f).setDuration(1000);
        Runnable r3 = new j(this, r6);
    L14:
        r2.withEndAction(r3).start();
        this.b.put(r6, Integer.valueOf(r1 + 1));
        return;
    L13:
        r2 = r6.animate().alpha(0.0f).setDuration(1000);
        r3 = new k(this, r6);
        goto L14
    L5:
        r1 = r0.intValue();
        goto L6
    }

    public static /* synthetic */ void s(View r0) {
        z(r0);
    }

    public static /* synthetic */ void t(l r0, View r1) {
        r0.B(r1);
    }

    public static /* synthetic */ void u(l r0, View r1) {
        r0.A(r1);
    }

    private void v(com.yy.hiyo.share.base.a r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r1 = 0;
        if (this.f.R2().yf().getMode() != 1) goto L7;
        boolean r0 = true;
    L8:
        int r6 = r5.b();
        if (r6 == 1) goto L56;
        if (r6 == 2) goto L51;
        if (r6 != 3) goto L15;
        int r2 = R.drawable.select_share_ins_bg;
        int r7 = 0;
        r1 = R.id.share_platform_instagram;
    L60:
        x(r1, r2, r7);
        return;
    L15:
        if (r6 == 5) goto L45;
        if (r6 != 6) goto L19;
        r2 = R.drawable.select_share_messenger_bg;
        r7 = 0;
        r1 = R.id.share_platform_messenger;
        goto L60
    L19:
        if (r6 != 9) goto L21;
        r2 = R.drawable.select_share_vk_bg;
        r7 = 0;
        r1 = R.id.share_platform_vk;
        goto L60
    L21:
        if (r6 == 10) goto L38;
        if (r6 == 13) goto L33;
        if (r6 == 17) goto L27;
        r7 = 0;
        r2 = 0;
        goto L60
    L27:
        r2 = R.drawable.select_share_post;
        if (d1.g("key_shre_room_to_post_gudie", true) == false) goto L30;
        r7 = 1291829506;
    L31:
        r1 = R.id.share_room_to_bbs;
        goto L60
    L30:
        r7 = 0;
        goto L31
    L33:
        if (r0 == false) goto L35;
        r2 = R.drawable.select_share_native_channel_bg;
    L36:
        r7 = 0;
        r1 = R.id.share_native;
        goto L60
    L35:
        r2 = R.drawable.select_share_native_bg;
        goto L36
    L38:
        if (r0 == false) goto L40;
        r2 = R.drawable.select_share_copy_channel_bg;
    L41:
        r7 = 0;
        r1 = R.id.share_copy_link;
        goto L60
    L40:
        r2 = R.drawable.select_share_copy_bg;
        goto L41
    L45:
        if (r0 == false) goto L47;
        r2 = R.drawable.select_share_fb_channel_bg;
    L48:
        r7 = 0;
        r1 = R.id.share_platform_facebook;
        goto L60
    L47:
        r2 = R.drawable.select_share_fb_bg;
        goto L48
    L51:
        if (r0 == false) goto L53;
        r2 = R.drawable.select_share_whatsapp_channel_bg;
    L54:
        r7 = 0;
        r1 = R.id.share_platform_whatsapp;
        goto L60
    L53:
        r2 = R.drawable.select_share_whatsapp_bg;
        goto L54
    L56:
        if (r0 == false) goto L58;
        r2 = R.drawable.select_share_line_channel_bg;
    L59:
        r7 = 0;
        r1 = R.id.share_platform_line;
        goto L60
    L58:
        r2 = R.drawable.select_share_line_bg;
        goto L59
    L7:
        r0 = false;
        goto L8
    }

    private void w() {
        x(R.id.channel_family_call, R.drawable.icon_family_call_room_launch, 0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "entry_show"));
    }

    private void x(int r7, int r8, @ColorInt int r9) {
        if (r7 <= 0) goto L20;
        View r0 = null;
        boolean r2 = true;
        if (r9 == 0) goto L6;
        r0 = new View(this.c.getContext());
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(w0.d(50.0f), w0.d(50.0f));
        r3.gravity = 49;
        r3.topMargin = w0.d(5.0f);
        r0.setLayoutParams(r3);
        GradientDrawable r4 = new GradientDrawable();
        r4.setColor(r9);
        r4.setShape(1);
        r0.setBackground(r4);
    L6:
        YYImageView r10 = new YYImageView(this.c.getContext());
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(w0.d(40.0f), w0.d(40.0f));
        r5.topMargin = w0.d(10.0f);
        r5.gravity = 49;
        r10.setLayoutParams(r5);
        r10.setBackgroundResource(r8);
        if (this.f.R2().yf().getMode() == 1) goto L10;
        r2 = false;
    L10:
        YYFrameLayout r11 = new YYFrameLayout(this.c.getContext());
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(w0.d(60.0f), w0.d(60.0f));
        if (r2 == false) goto L13;
        r1.weight = 1.0f;
    L13:
        r11.setLayoutParams(r1);
        if (r0 == null) goto L16;
        r11.addView(r0);
    L16:
        r11.addView(r10);
        r11.setId(r7);
        this.c.addView(r11);
        r11.setOnClickListener(this);
        if (r0 == null) goto L21;
        r0.setAlpha(0.0f);
        E(r0);
        return;
    L21:
        return;
    }

    public static BaseItemBinder y(b r1, com.yy.hiyo.channel.base.service.j r2) {
        return new a(r2, r1);
    }

    private static /* synthetic */ void z(View r1) {
        r1.setVisibility(8);
    }

    public void C(com.yy.hiyo.channel.base.bean.invite.c r3) {
        super.setData(r3);
        this.c.removeAllViews();
        if (r3 == null) goto L5;
    L7:
        Iterator<com.yy.hiyo.share.base.a> r0 = r3.b().iterator();
    L9:
        if (r0.hasNext() == false) goto L12;
        v(r0.next());
        goto L9
    L12:
        if (r3.a() == false) goto L16;
        w();
        return;
    L16:
        return;
    L5:
        if (r3.b() == null) goto L7;
    }

    public void D(b r1) {
        this.d = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        int r4 = r3.getId();
        b r0 = this.d;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r4 != R.id.channel_family_call) goto L8;
        r0.p();
        return;
    L8:
        int r5 = ShareChannelIdDef.b(r4);
        if (r5 != (-1)) goto L11;
        return;
    L11:
        if (r5 != 17) goto L13;
        d1.u("key_shre_room_to_post_gudie", false);
    L13:
        this.d.a(r5);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.base.bean.invite.c r1) {
        C(r1);
    }
}
