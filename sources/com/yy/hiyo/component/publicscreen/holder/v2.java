package com.yy.hiyo.component.publicscreen.holder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeConstraintLayout;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class v2 extends d<GrabCusPacketMsg> {
    private final ViewGroup.LayoutParams r;
    private CircleImageView s;
    private YYTextView t;
    private YYTextView u;
    private RecycleImageView v;
    private YYThemeConstraintLayout w;
    private RecycleImageView x;
    private int y;
    private int z;

    class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ GrabCusPacketMsg a;
        final /* synthetic */ v2 b;

        a(v2 r1, GrabCusPacketMsg r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r3) {
            com.yy.base.logger.m.d("GrabCusPacketMsgHolder", "loadBitmap fail", new Object[0]);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r3) {
            if (this.b.E() == this.a) goto L5;
            return;
        L5:
            BitmapDrawable r0 = new BitmapDrawable(this.b.itemView.getResources(), r3);
            v2.j0(this.b).setBackground(r0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public v2(@NonNull View r3) {
        super(r3, false);
        this.y = -1;
        this.s = (CircleImageView) r3.findViewById(R.id.iv_c_head);
        this.t = (YYTextView) r3.findViewById(R.id.tv_c_text);
        this.u = (YYTextView) r3.findViewById(R.id.tv_c_join);
        this.v = (RecycleImageView) r3.findViewById(R.id.iv_packet);
        this.x = (RecycleImageView) r3.findViewById(R.id.icon_arrow);
        this.v.setImageDrawable(null);
        YYThemeConstraintLayout r0 = (YYThemeConstraintLayout) r3.findViewById(R.id.channel_msg_content);
        this.w = r0;
        this.r = r0.getLayoutParams();
        this.w.setThemeInterceptor(new q2());
        r3.setOnClickListener(new r2(this));
    }

    public static /* synthetic */ void e0(v2 r0) {
        r0.n0();
    }

    public static /* synthetic */ boolean f0(com.yy.hiyo.component.publicscreen.theme.h r0) {
        return o0(r0);
    }

    public static /* synthetic */ void g0(v2 r0, View r1) {
        r0.lambda$new$1(r1);
    }

    public static /* synthetic */ void h0(v2 r0, com.yy.hiyo.channel.cbase.publicscreen.msg.a r1) {
        r0.r0(r1);
    }

    public static /* synthetic */ void i0(v2 r0, View r1) {
        r0.m0(r1);
    }

    static /* synthetic */ YYThemeConstraintLayout j0(v2 r0) {
        return r0.w;
    }

    private int l0(Context r3) {
        int r0 = this.y;
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        int r4 = r3.getResources().getDimensionPixelSize(R.dimen.dp_5);
        this.y = r4;
        return r4;
    }

    private /* synthetic */ void lambda$new$1(View r4) {
        if (E().getCommonBtnMsgItem() != null) goto L5;
    L7:
        com.yy.hiyo.channel.cbase.publicscreen.callback.l<com.yy.hiyo.channel.cbase.publicscreen.msg.a> r5 = null;
    L8:
        if (r5 == null) goto L11;
        r5.W7(E().getCommonBtnMsgItem(), null);
    L11:
        if (E().getCommonBtnMsgItem() == null) goto L22;
        Map<String, Object> r6 = E().getCommonBtnMsgItem().f();
        if (r6 == null) goto L23;
        Object r0 = r6.get("activity_id");
        Object r7 = r6.get("activity_url");
        if ((r0 instanceof String) == false) goto L24;
        com.yy.hiyo.channel.cbase.channelhiido.a r1 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r2 = (String) r0;
        if ((r7 instanceof String) == false) goto L19;
        String r8 = (String) r7;
    L20:
        r1.k5(r2, r8);
        return;
    L19:
        r8 = "";
        goto L20
    L24:
        return;
    L23:
        return;
    L22:
        return;
    L5:
        if (E().getCommonBtnMsgItem().i() == null) goto L7;
        r5 = E().getCommonBtnMsgItem().i().get();
        goto L8
    }

    private /* synthetic */ void m0(View r3) {
        if (this.d == null) goto L6;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.k;
        r4.obj = Long.valueOf(E().getFrom());
        this.d.b(r4);
        return;
    }

    private /* synthetic */ void n0() {
        Object r0 = this.itemView.getParent();
        if (r0 == null) goto L6;
        int r1 = ((View) r0).getWidth();
        this.z = r1;
        this.t.setMaxWidth(r1 - com.yy.base.utils.x0.d(R.dimen.dp_5));
        return;
    }

    private static /* synthetic */ boolean o0(com.yy.hiyo.component.publicscreen.theme.h r0) {
        return true;
    }

    private /* synthetic */ void r0(com.yy.hiyo.channel.cbase.publicscreen.msg.a r3) {
        w0(r3, this.s.getWidth() + l0(this.t.getContext()));
    }

    private void s0(GrabCusPacketMsg r3, com.yy.hiyo.channel.cbase.publicscreen.msg.a r4) {
        com.yy.base.imageloader.g.H(this.itemView.getContext(), r4.b(), new a(this, r3));
    }

    private void t0(GrabCusPacketMsg r4) {
        if (r4.getCommonBtnMsgItem() == null) goto L14;
        Map<String, Object> r5 = r4.getCommonBtnMsgItem().f();
        if (r5 == null) goto L15;
        Object r0 = r5.get("activity_id");
        Object r6 = r5.get("activity_url");
        if ((r0 instanceof String) == false) goto L16;
        com.yy.hiyo.channel.cbase.channelhiido.a r1 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r2 = (String) r0;
        if ((r6 instanceof String) == false) goto L11;
        String r7 = (String) r6;
    L12:
        r1.l5(r2, r7);
        return;
    L11:
        r7 = "";
        goto L12
    L16:
        return;
    L15:
        return;
    }

    private int u0(GrabCusPacketMsg r3, com.yy.hiyo.channel.cbase.publicscreen.msg.a r4, int r5) {
        if (r4.f() == null) goto L7;
        Object r0 = r4.f().get("bg_drawable_res");
        if ((r0 instanceof Integer) == false) goto L7;
        int r1 = ((Integer) r0).intValue();
    L9:
        if (TextUtils.isEmpty(r4.a()) == true) goto L12;
        YYThemeConstraintLayout r6 = this.w;
        Drawable r7 = com.yy.base.utils.p.c(5, com.yy.base.utils.i.e(r4.a()));
    L11:
        r6.setBackground(r7);
        return r5;
    L12:
        if (r1 <= 0) goto L15;
        r6 = this.w;
        r7 = com.yy.base.utils.p.a(r1);
        goto L11
    L15:
        if (TextUtils.isEmpty(r4.b()) == true) goto L17;
        s0(r3, r4);
        return r5;
    L17:
        com.yy.hiyo.component.publicscreen.theme.h r8 = this.f.d("msg_background");
        if (r8 == null) goto L23;
        this.w.setBackground(r8.a());
        return -2;
    L23:
        return r5;
    L7:
        r1 = 0;
        goto L9
    }

    private int v0(com.yy.hiyo.channel.cbase.publicscreen.msg.a r4, int r5) {
        if (TextUtils.isEmpty(r4.c()) == true) goto L5;
        this.u.setVisibility(8);
        com.yy.base.imageloader.g.Q(this.x, r4.c() + com.yy.base.utils.x1.s(75));
        this.x.setVisibility(0);
        return r5;
    L5:
        this.x.setVisibility(8);
        if (TextUtils.isEmpty(r4.d()) == false) goto L8;
        this.u.setVisibility(8);
        this.u.setText("");
    L9:
        return -2;
    L8:
        this.u.setVisibility(0);
        this.u.setText(r4.d());
        goto L9
    }

    private void w0(com.yy.hiyo.channel.cbase.publicscreen.msg.a r10, int r11) {
        SpannableStringBuilder r7 = new SpannableStringBuilder(r10.e());
        LeadingMarginSpan.Standard r0 = new LeadingMarginSpan.Standard(r11, 0);
        com.yy.weight.utils.f r12 = new com.yy.weight.utils.f(this.t.getContext(), this.t.getResources());
        Iterator<com.yy.hiyo.channel.cbase.publicscreen.msg.a.c> r13 = r10.j().iterator();
    L4:
        if (r13.hasNext() == false) goto L8;
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.c r1 = r13.next();
        if (r1.b() != 2) goto L4;
        r12.m(r1.a(), r7, r1.c(), this.t, false);
        goto L4
    L8:
        r7.setSpan(r0, 0, r7.length(), 18);
        this.t.setText(r7);
    }

    private void x0(final com.yy.hiyo.channel.cbase.publicscreen.msg.a r3) {
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.t.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r0).leftMargin = l0(this.t.getContext());
        this.t.setLayoutParams(r0);
        this.s.post(new u2(this, r3));
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        k0((GrabCusPacketMsg) r1, r2);
    }

    public void k0(GrabCusPacketMsg r6, int r7) {
        super.A(r6, r7);
        com.yy.hiyo.channel.cbase.publicscreen.msg.a r8 = r6.getCommonBtnMsgItem();
        if (r8 != null) goto L5;
    L22:
        int r9 = this.z;
        if (r9 != 0) goto L25;
        this.itemView.post(new t2(this));
        return;
    L25:
        this.t.setMaxWidth(r9 - com.yy.base.utils.x0.d(R.dimen.dp_5));
        return;
    L5:
        if (TextUtils.isEmpty(r8.k()) == false) goto L8;
        this.s.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.s, r8.k() + com.yy.base.utils.x1.s(75));
    L12:
        if (TextUtils.isEmpty(r8.g()) == true) goto L14;
        this.v.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.v, r8.g());
    L15:
        x0(r8);
        int r10 = u0(r6, r8, v0(r8, -2));
        ViewGroup.LayoutParams r0 = this.r;
        r0.width = r10;
        this.w.setLayoutParams(r0);
        t0(r6);
        if (E().getFrom() > 0) goto L18;
    L20:
        this.s.setOnClickListener(null);
        this.s.setClickable(false);
    L21:
        this.s.requestLayout();
        goto L22
    L18:
        if (this.x.getVisibility() != 0) goto L20;
        this.s.setClickable(true);
        this.s.setOnClickListener(new s2(this));
        goto L21
    L14:
        this.v.setVisibility(8);
        goto L15
    L8:
        if (r8.l() <= 0) goto L10;
        this.s.setVisibility(0);
        this.s.setImageResource(r8.l());
        goto L12
    L10:
        this.s.setVisibility(8);
        goto L12
    }
}
