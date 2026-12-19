package com.yy.hiyo.channel.component.invite.pvp;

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
public class n extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.base.bean.invite.c> implements View.OnClickListener {
    private final HashMap<View, Integer> b;
    private LinearLayout c;
    private b d;

    class a extends BaseItemBinder<com.yy.hiyo.channel.base.bean.invite.c, n> {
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
        protected n q(@NonNull LayoutInflater r5, @NonNull ViewGroup r6) {
            YYLinearLayout r7 = new YYLinearLayout(r6.getContext());
            r7.setOrientation(0);
            r7.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            HorizontalScrollView r1 = new HorizontalScrollView(r6.getContext());
            r1.addView(r7);
            r1.setHorizontalScrollBarEnabled(false);
            n r8 = new n(r1, null);
            r8.E(this.b);
            return r8;
        }
    }

    public interface b {
        void a(int r1);

        void p();
    }

    private n(ViewGroup r2) {
        super(r2);
        this.b = new HashMap();
        this.c = (LinearLayout) r2.getChildAt(0);
    }

    /* synthetic */ n(ViewGroup r1, a r2) {
        this(r1);
    }

    private static /* synthetic */ void A(View r1) {
        r1.setVisibility(8);
    }

    private /* synthetic */ void B(View r1) {
        F(r1);
    }

    private /* synthetic */ void C(View r1) {
        F(r1);
    }

    private void F(final View r6) {
        Integer r0 = this.b.get(r6);
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        r6.animate().cancel();
        if (r1 < 12) goto L11;
        r6.animate().alpha(0.0f).setDuration(1000).withEndAction(new k(r6)).start();
        return;
    L11:
        if (r6.getAlpha() != 0.0f) goto L13;
        ViewPropertyAnimator r2 = r6.animate().alpha(1.0f).setDuration(1000);
        Runnable r3 = new l(this, r6);
    L14:
        r2.withEndAction(r3).start();
        this.b.put(r6, Integer.valueOf(r1 + 1));
        return;
    L13:
        r2 = r6.animate().alpha(0.0f).setDuration(1000);
        r3 = new m(this, r6);
        goto L14
    L5:
        r1 = r0.intValue();
        goto L6
    }

    public static /* synthetic */ void s(View r0) {
        A(r0);
    }

    public static /* synthetic */ void t(n r0, View r1) {
        r0.C(r1);
    }

    public static /* synthetic */ void u(n r0, View r1) {
        r0.B(r1);
    }

    private void v(com.yy.hiyo.share.base.a r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        boolean r0 = z();
        int r6 = r5.b();
        int r2 = 0;
        if (r6 == 1) goto L52;
        if (r6 == 2) goto L47;
        if (r6 != 3) goto L11;
        int r1 = R.drawable.select_share_ins_bg;
        int r7 = 0;
        r2 = R.id.share_platform_instagram;
    L56:
        x(r2, r1, r7);
        return;
    L11:
        if (r6 == 5) goto L41;
        if (r6 != 6) goto L15;
        r1 = R.drawable.select_share_messenger_bg;
        r7 = 0;
        r2 = R.id.share_platform_messenger;
        goto L56
    L15:
        if (r6 != 9) goto L17;
        r1 = R.drawable.select_share_vk_bg;
        r7 = 0;
        r2 = R.id.share_platform_vk;
        goto L56
    L17:
        if (r6 == 10) goto L34;
        if (r6 == 13) goto L29;
        if (r6 == 17) goto L23;
        r7 = 0;
        r1 = 0;
        goto L56
    L23:
        r1 = R.drawable.select_share_post;
        if (d1.g("key_shre_room_to_post_gudie", true) == false) goto L26;
        r7 = 1291829506;
    L27:
        r2 = R.id.share_room_to_bbs;
        goto L56
    L26:
        r7 = 0;
        goto L27
    L29:
        if (r0 == false) goto L31;
        r1 = R.drawable.select_share_native_channel_bg;
    L32:
        r7 = 0;
        r2 = R.id.share_native;
        goto L56
    L31:
        r1 = R.drawable.select_share_native_bg;
        goto L32
    L34:
        if (r0 == false) goto L36;
        r1 = R.drawable.select_share_copy_channel_bg;
    L37:
        r7 = 0;
        r2 = R.id.share_copy_link;
        goto L56
    L36:
        r1 = R.drawable.select_share_copy_bg;
        goto L37
    L41:
        if (r0 == false) goto L43;
        r1 = R.drawable.select_share_fb_channel_bg;
    L44:
        r7 = 0;
        r2 = R.id.share_platform_facebook;
        goto L56
    L43:
        r1 = R.drawable.select_share_fb_bg;
        goto L44
    L47:
        if (r0 == false) goto L49;
        r1 = R.drawable.select_share_whatsapp_channel_bg;
    L50:
        r7 = 0;
        r2 = R.id.share_platform_whatsapp;
        goto L56
    L49:
        r1 = R.drawable.select_share_whatsapp_bg;
        goto L50
    L52:
        if (r0 == false) goto L54;
        r1 = R.drawable.select_share_line_channel_bg;
    L55:
        r7 = 0;
        r2 = R.id.share_platform_line;
        goto L56
    L54:
        r1 = R.drawable.select_share_line_bg;
        goto L55
    }

    private void w() {
        x(R.id.channel_family_call, R.drawable.icon_family_call_room_launch, 0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "entry_show"));
    }

    private void x(int r6, int r7, @ColorInt int r8) {
        if (r6 <= 0) goto L16;
        View r0 = null;
        if (r8 == 0) goto L6;
        r0 = new View(this.c.getContext());
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(w0.d(50.0f), w0.d(50.0f));
        r2.gravity = 49;
        r2.topMargin = w0.d(5.0f);
        r0.setLayoutParams(r2);
        GradientDrawable r3 = new GradientDrawable();
        r3.setColor(r8);
        r3.setShape(1);
        r0.setBackground(r3);
    L6:
        YYImageView r9 = new YYImageView(this.c.getContext());
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(w0.d(40.0f), w0.d(40.0f));
        r4.topMargin = w0.d(10.0f);
        r4.gravity = 49;
        r9.setLayoutParams(r4);
        r9.setBackgroundResource(r7);
        YYFrameLayout r10 = new YYFrameLayout(this.c.getContext());
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(w0.d(60.0f), w0.d(60.0f));
        if (z() == false) goto L9;
        r1.weight = 1.0f;
    L9:
        r10.setLayoutParams(r1);
        if (r0 == null) goto L12;
        r10.addView(r0);
    L12:
        r10.addView(r9);
        r10.setId(r6);
        this.c.addView(r10);
        r10.setOnClickListener(this);
        if (r0 == null) goto L17;
        r0.setAlpha(0.0f);
        F(r0);
        return;
    L17:
        return;
    }

    public static BaseItemBinder y(b r1) {
        return new a(r1);
    }

    private boolean z() {
        return true;
    }

    public void D(com.yy.hiyo.channel.base.bean.invite.c r3) {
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

    public void E(b r1) {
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
        D(r1);
    }
}
