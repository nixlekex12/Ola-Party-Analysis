package com.yy.hiyo.channel.component.invite.friendV2.header;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import com.yy.yylite.commonbase.hiido.i;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class d implements View.OnClickListener {
    private final HashMap<View, Integer> a;
    private final LinearLayout b;
    private final j c;

    @Nullable
    private a d;

    public interface a {
        void a(int r1);

        void p();
    }

    private d(LinearLayout r2, j r3) {
        this.a = new HashMap();
        this.b = r2;
        this.c = r3;
    }

    public static /* synthetic */ void a(View r0) {
        h(r0);
    }

    public static /* synthetic */ void b(d r0, View r1) {
        r0.j(r1);
    }

    public static /* synthetic */ void c(d r0, View r1) {
        r0.i(r1);
    }

    private void d(com.yy.hiyo.share.base.a r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        int r2 = 0;
        if (this.c.R2().yf().getMode() != 1) goto L7;
        boolean r0 = true;
    L8:
        int r7 = r6.b();
        if (r7 == 1) goto L59;
        if (r7 == 2) goto L54;
        if (r7 != 3) goto L15;
        int r1 = R.drawable.select_share_ins_bg;
        int r3 = R.string.share_platform_instagram;
        int r8 = 0;
        r2 = R.id.share_platform_instagram;
    L63:
        f(r2, r1, r3, r8);
        return;
    L15:
        if (r7 == 5) goto L48;
        if (r7 != 6) goto L19;
        r1 = R.drawable.select_share_messenger_bg;
        r3 = R.string.share_platform_messenger;
        r8 = 0;
        r2 = R.id.share_platform_messenger;
        goto L63
    L19:
        if (r7 != 9) goto L21;
        r1 = R.drawable.select_share_vk_bg;
        r3 = R.string.share_platform_vk;
        r8 = 0;
        r2 = R.id.share_platform_vk;
        goto L63
    L21:
        if (r7 == 10) goto L41;
        if (r7 == 13) goto L36;
        if (r7 != 17) goto L27;
        r1 = R.drawable.select_share_post;
        if (d1.g("key_shre_room_to_post_gudie", true) == false) goto L33;
        r8 = 1291829506;
    L34:
        r3 = R.string.short_tips_post;
        r2 = R.id.share_room_to_bbs;
        goto L63
    L33:
        r8 = 0;
        goto L34
    L27:
        if (r7 == 19) goto L29;
        r8 = 0;
        r1 = 0;
        r3 = 0;
        goto L63
    L29:
        r1 = R.drawable.select_share_nearby;
        r3 = R.string.short_tips_nearby;
        r8 = 0;
        r2 = R.id.share_native_nearby;
        goto L63
    L36:
        if (r0 == false) goto L38;
        r1 = R.drawable.select_share_native_channel_bg;
    L39:
        r3 = R.string.string_friends;
        r8 = 0;
        r2 = R.id.share_native_friend;
        goto L63
    L38:
        r1 = R.drawable.select_share_native_bg;
        goto L39
    L41:
        if (r0 == false) goto L43;
        r1 = R.drawable.select_share_copy_channel_bg;
    L44:
        r3 = R.string.title_share_copy_link;
        r8 = 0;
        r2 = R.id.share_copy_link;
        goto L63
    L43:
        r1 = R.drawable.select_share_copy_bg;
        goto L44
    L48:
        if (r0 == false) goto L50;
        r1 = R.drawable.select_share_fb_channel_bg;
    L51:
        r3 = R.string.share_platform_facebook;
        r8 = 0;
        r2 = R.id.share_platform_facebook;
        goto L63
    L50:
        r1 = R.drawable.select_share_fb_bg;
        goto L51
    L54:
        if (r0 == false) goto L56;
        r1 = R.drawable.select_share_whatsapp_channel_bg;
    L57:
        r3 = R.string.share_platform_whatsapp;
        r8 = 0;
        r2 = R.id.share_platform_whatsapp;
        goto L63
    L56:
        r1 = R.drawable.select_share_whatsapp_bg;
        goto L57
    L59:
        if (r0 == false) goto L61;
        r1 = R.drawable.select_share_line_channel_bg;
    L62:
        r3 = R.string.share_platform_line;
        r8 = 0;
        r2 = R.id.share_platform_line;
        goto L63
    L61:
        r1 = R.drawable.select_share_line_bg;
        goto L62
    L7:
        r0 = false;
        goto L8
    }

    private void e() {
        f(R.id.channel_family_call, R.drawable.icon_family_call_room_launch, R.string.home_drawer_page_family, 0);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "entry_show"));
    }

    private void f(int r7, @DrawableRes int r8, @StringRes int r9, @ColorInt int r10) {
        if (r7 <= 0) goto L13;
        View r0 = null;
        if (r10 == 0) goto L6;
        r0 = new View(this.b.getContext());
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(w0.d(50.0f), w0.d(50.0f));
        r3.gravity = 49;
        r3.topMargin = w0.d(5.0f);
        r0.setLayoutParams(r3);
        GradientDrawable r4 = new GradientDrawable();
        r4.setColor(r10);
        r4.setShape(1);
        r0.setBackground(r4);
    L6:
        YYImageView r11 = new YYImageView(this.b.getContext());
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(w0.d(40.0f), w0.d(40.0f));
        r5.topMargin = w0.d(10.0f);
        r5.gravity = 49;
        r11.setLayoutParams(r5);
        r11.setBackgroundResource(r8);
        YYTextView r12 = new YYTextView(this.b.getContext());
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-2, -2);
        r2.gravity = 81;
        r2.bottomMargin = w0.d(10.0f);
        r12.setLayoutParams(r2);
        r12.setMaxLines(1);
        r12.setTextColor(-6710887);
        r12.setTextSize(11.0f);
        r12.setText(r9);
        r12.setEllipsize(TextUtils.TruncateAt.END);
        YYFrameLayout r13 = new YYFrameLayout(this.b.getContext());
        r13.setLayoutParams(new LinearLayout.LayoutParams(w0.d(80.0f), w0.d(78.0f)));
        if (r0 == null) goto L9;
        r13.addView(r0);
    L9:
        r13.addView(r11);
        r13.addView(r12);
        r13.setId(r7);
        this.b.addView(r13);
        r13.setOnClickListener(this);
        if (r0 == null) goto L14;
        r0.setAlpha(0.0f);
        m(r0);
        return;
    L14:
        return;
    }

    public static d g(@NonNull ViewGroup r6, @Nullable a r7, @NonNull j r8) {
        YYLinearLayout r0 = new YYLinearLayout(r6.getContext());
        r0.setOrientation(0);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        HorizontalScrollView r2 = new HorizontalScrollView(r6.getContext());
        r2.addView(r0);
        r2.setHorizontalScrollBarEnabled(false);
        r6.addView(r2, -1, -2);
        d r9 = new d(r0, r8);
        r9.l(r7);
        return r9;
    }

    private static /* synthetic */ void h(View r1) {
        r1.setVisibility(8);
    }

    private /* synthetic */ void i(View r1) {
        m(r1);
    }

    private /* synthetic */ void j(View r1) {
        m(r1);
    }

    private void m(final View r6) {
        Integer r0 = this.a.get(r6);
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        r6.animate().cancel();
        if (r1 < 12) goto L11;
        r6.animate().alpha(0.0f).setDuration(1000).withEndAction(new com.yy.hiyo.channel.component.invite.friendV2.header.a(r6)).start();
        return;
    L11:
        if (r6.getAlpha() != 0.0f) goto L13;
        ViewPropertyAnimator r2 = r6.animate().alpha(1.0f).setDuration(1000);
        Runnable r3 = new b(this, r6);
    L14:
        r2.withEndAction(r3).start();
        this.a.put(r6, Integer.valueOf(r1 + 1));
        return;
    L13:
        r2 = r6.animate().alpha(0.0f).setDuration(1000);
        r3 = new c(this, r6);
        goto L14
    L5:
        r1 = r0.intValue();
        goto L6
    }

    public void k(com.yy.hiyo.channel.base.bean.invite.c r3) {
        this.b.removeAllViews();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.b() == null) goto L18;
        Iterator<com.yy.hiyo.share.base.a> r0 = r3.b().iterator();
    L9:
        if (r0.hasNext() == false) goto L12;
        d(r0.next());
        goto L9
    L12:
        if (r3.a() == false) goto L17;
        e();
        return;
    L17:
        return;
    }

    public void l(@Nullable a r1) {
        this.d = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        int r4 = r3.getId();
        a r0 = this.d;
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
}
