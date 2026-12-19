package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.JoinInviteMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class JoinInviteViewHolder extends d<JoinInviteMsg> {

    @NotNull
    public static final a s = null;

    @NotNull
    private final com.yy.hiyo.component.publicscreen.databinding.d r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        s = new a(null);
    }

    public JoinInviteViewHolder(@NotNull com.yy.hiyo.component.publicscreen.databinding.d r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b(), false);
        this.r = r3;
        r3.d.setMovementMethod(com.yy.appbase.ui.utils.c.a());
    }

    public static /* synthetic */ void e0(JoinInviteViewHolder r0, JoinInviteMsg r1, View r2) {
        h0(r0, r1, r2);
    }

    public static final /* synthetic */ void f0(JoinInviteViewHolder r0, long r1) {
        r0.k0(r1);
    }

    private static final void h0(JoinInviteViewHolder r0, JoinInviteMsg r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.j0(r1);
    }

    private final void j0(JoinInviteMsg r3) {
        if (r3.getInviteStatus() == 0) goto L5;
        return;
    L5:
        r3.setInviteStatus(1);
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.N;
        r0.obj = r3;
        com.yy.hiyo.component.publicscreen.callback.e r4 = this.d;
        if (r4 == null) goto L9;
        r4.b(r0);
        return;
    }

    private final void k0(long r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.k;
        r0.obj = Long.valueOf(r3);
        com.yy.hiyo.component.publicscreen.callback.e r4 = this.d;
        if (r4 == null) goto L6;
        r4.b(r0);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((JoinInviteMsg) r1, r2);
    }

    public void g0(@Nullable final JoinInviteMsg r9, int r10) {
        super.A(r9, r10);
        if (r9 == null) goto L9;
        final long r1 = com.yy.appbase.account.b.n();
        final long r3 = r9.getOwnerUid();
        com.yy.appbase.service.g0 r11 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r11 == null) goto L7;
        r11.O6(kotlin.collections.r.p(new Long[]{Long.valueOf(r1), Long.valueOf(r3)}), new JoinInviteViewHolder$bindView$1(r1, r3, this));
    L7:
        this.q.e(RemoteMessageConst.MessageBody.MSG, r9);
        this.r.c.setOnClickListener(new b4(this, r9));
        return;
    }

    @NotNull
    public final com.yy.hiyo.component.publicscreen.databinding.d i0() {
        return this.r;
    }

    @KvoMethodAnnotation(name = "inviteStatus", sourceClass = JoinInviteMsg.class, thread = 1)
    public final void onInviteStatusChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        Integer r5 = (Integer) r4.o();
        boolean r0 = true;
        if (r5 != null) goto L6;
    L8:
        if (r5 != null) goto L11;
    L13:
        r0 = false;
    L14:
        GradientDrawable r2 = null;
        if (r0 == false) goto L24;
        Drawable r6 = this.r.c.getBackground();
        if ((r6 instanceof GradientDrawable) == false) goto L19;
        r2 = (GradientDrawable) r6;
    L19:
        if (r2 == null) goto L21;
        r2.setColor(-1);
    L21:
        this.r.c.setTextColor(Color.parseColor("#f5a623"));
        YYTextView r7 = this.r.c;
        int r1 = R.string.btn_join;
    L22:
        r7.setText(com.yy.base.utils.x0.k(r1));
        return;
    L24:
        if (r5 != null) goto L27;
        return;
    L27:
        if (r5.intValue() != 2) goto L35;
        Drawable r8 = this.r.c.getBackground();
        if ((r8 instanceof GradientDrawable) == false) goto L31;
        r2 = (GradientDrawable) r8;
    L31:
        if (r2 == null) goto L33;
        r2.setColor(Color.parseColor("#26ffffff"));
    L33:
        this.r.c.setTextColor(-1);
        r7 = this.r.c;
        r1 = R.string.btn_joined;
        goto L22
    L35:
        return;
    L11:
        if (r5.intValue() != 1) goto L13;
    L6:
        if (r5.intValue() != 0) goto L8;
        goto L8
    }
}
