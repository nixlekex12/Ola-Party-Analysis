package com.yy.hiyo.component.publicscreen.holder;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ViewDimension;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l3 extends e<ImageMsg> {
    private RecycleImageView s;
    private RecycleImageView t;
    private ViewGroup u;
    private YYTextView v;
    private View[] w;

    class a implements com.yy.hiyo.component.publicscreen.reply.a {
        final /* synthetic */ l3 a;

        a(l3 r1) {
            this.a = r1;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.yy.hiyo.channel.publicscreen.BaseImMsg] */
        @Override // com.yy.hiyo.component.publicscreen.reply.a
        @NotNull
        public BaseImMsg a() {
            return this.a.E();
        }

        @Override // com.yy.hiyo.component.publicscreen.reply.a
        @Nullable
        public com.yy.hiyo.mvp.base.h getMvpContext() {
            com.yy.hiyo.component.publicscreen.callback.e r0 = this.a.d;
            if (r0 == null) goto L8;
            Object r1 = r0.c("mvpContext", new Object[0]);
            if ((r1 instanceof com.yy.hiyo.mvp.base.h) == true) goto L7;
            return null;
        L7:
            return (com.yy.hiyo.mvp.base.h) r1;
        L8:
            return null;
        }
    }

    public l3(@NotNull View r2, boolean r3) {
        super(r2, r3);
        this.w = new View[2];
        this.s = (RecycleImageView) this.itemView.findViewById(R.id.iv_c_img);
        this.t = (RecycleImageView) this.itemView.findViewById(R.id.iv_logo);
        this.u = (ViewGroup) this.itemView.findViewById(R.id.layout_reply_count);
        this.v = (YYTextView) this.itemView.findViewById(R.id.tv_reply_count);
        View[] r4 = this.w;
        r4[0] = this.itemView;
        RecycleImageView r5 = this.s;
        r4[1] = r5;
        r5.setOnClickListener(new j3(this));
        ViewGroup r6 = this.u;
        if (r6 == null) goto L6;
        r6.setOnClickListener(new k3(this));
        return;
    }

    public static /* synthetic */ void i0(l3 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void j0(l3 r0, View r1) {
        r0.lambda$new$1(r1);
    }

    private final void l0(ImageMsg r9) {
        RecycleImageView r0 = this.s;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        if (r1 == null) goto L27;
        float r2 = r9.getWidth();
        float r3 = r9.getHigh();
        float r4 = r2 / r3;
        if (r4 < 1.77f) goto L11;
        int r10 = ChannelDefine.c;
        int r5 = (int) (r3 * (r10 / r2));
    L25:
        r1.width = r10;
        r1.height = r5;
        return;
    L11:
        if (r4 > 0.56f) goto L15;
        int r11 = ChannelDefine.c;
        int r6 = (int) (r2 * (r11 / r3));
    L13:
        int r7 = r6;
        r5 = r11;
        r10 = r7;
        goto L25
    L15:
        if (r4 > 1.33f) goto L20;
        if (r4 < 0.75f) goto L20;
    L24:
        r10 = ChannelDefine.b;
        r5 = r10;
    L20:
        if (r4 <= 0.56f) goto L24;
        if (r4 >= 1.77f) goto L24;
        r6 = (int) (com.yy.base.utils.w0.d(r2) * r9.getScale());
        r11 = (int) (com.yy.base.utils.w0.d(r3) * r9.getScale());
        goto L13
    L27:
        return;
    L5:
        r1 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void lambda$new$0(View r5) {
        ImageMsg r0 = (ImageMsg) E();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.d == null) goto L8;
        Message r1 = Message.obtain();
        r1.what = com.yy.hiyo.channel.base.bean.a.c;
        Bundle r2 = new Bundle();
        r2.putParcelable("view_dimension", new ViewDimension(r5));
        r2.putString("localPath", r0.getLocalPath());
        r2.putString("imageUrl", r0.getImageUrl());
        r2.putString(RemoteMessageConst.MSGID, r0.getMsgId());
        r1.obj = r2;
        this.d.b(r1);
    L8:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_click").p("share_content_type", "1"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void lambda$new$1(View r2) {
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.Y0;
        r3.obj = new a(this);
        com.yy.framework.core.v.r().v(r3);
        com.yy.hiyo.component.publicscreen.reply.k.a.b(((ImageMsg) E()).getCid());
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(@NotNull BaseImMsg r1, int r2) {
        k0((ImageMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected View[] F() {
        return this.w;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.e, com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        this.q.a();
    }

    public void k0(@NotNull ImageMsg r3, int r4) {
        super.A(r3, r4);
        RecycleImageView r5 = this.t;
        if (r3.getUrlFrom() != 1) goto L5;
        int r0 = 0;
    L6:
        r5.setVisibility(r0);
        if (r3.isShareImage() == false) goto L10;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_show").p("share_content_type", "1"));
        return;
    L10:
        return;
    L5:
        r0 = 8;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "dataChange", sourceClass = ImageMsg.class, thread = 1)
    public final void onDataChange(@NotNull com.yy.base.event.kvo.b r3) {
        ImageMsg r4 = (ImageMsg) E();
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.s == null) goto L22;
        l0(r4);
        if (com.yy.base.utils.p1.G(r4.getLocalPath()) == false) goto L11;
        com.yy.base.imageloader.g.R(this.s, r4.getLocalPath(), R.drawable.icon_img1_default);
        return;
    L11:
        if (com.yy.base.utils.p1.G(r4.getNanoUrl()) == false) goto L13;
        String r5 = r4.getNanoUrl();
    L15:
        if (com.yy.base.utils.p1.G(r5) == true) goto L17;
    L19:
        com.yy.base.imageloader.g.R(this.s, r5, R.drawable.icon_img1_default);
        return;
    L17:
        if (com.yy.base.imageloader.o.l(r5) == true) goto L19;
        r5 = r5 + com.yy.base.utils.x1.s(75);
        goto L19
    L13:
        r5 = r4.getImageUrl();
        goto L15
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "localPath", sourceClass = ImageMsg.class, thread = 1)
    public final void onLocalPath(@NotNull com.yy.base.event.kvo.b r2) {
        ImageMsg r3 = (ImageMsg) E();
        if (this.s == null) goto L9;
        if (r3 != null) goto L6;
        return;
    L6:
        if (com.yy.base.utils.p1.G(r3.getLocalPath()) == false) goto L11;
        l0(r3);
        com.yy.base.imageloader.g.Q(this.s, r3.getLocalPath());
        return;
    L11:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "kvo_reply_count", sourceClass = ImageMsg.class, thread = 1)
    final void onReplyCount(@NotNull com.yy.base.event.kvo.b r5) {
        if (this.u != null) goto L5;
        return;
    L5:
        int r6 = ((Integer) r5.n(0)).intValue();
        if (r6 > 0) goto L8;
        this.u.setVisibility(8);
        return;
    L8:
        if (this.u.getVisibility() != 8) goto L10;
        com.yy.hiyo.component.publicscreen.reply.k.a.c(((ImageMsg) E()).getCid());
    L10:
        this.u.setVisibility(0);
        this.v.setText(com.yy.base.utils.x0.l(R.string.tip_reply_detail_reply_count, new Object[]{Integer.valueOf(r6)}));
    }
}
