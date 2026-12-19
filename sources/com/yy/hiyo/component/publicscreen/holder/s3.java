package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelInviteMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class s3 extends e<JoinChannelInviteMsg> {
    private YYTextView s;
    private YYTextView t;
    private YYTextView u;
    private YYTextView v;

    class a implements com.yy.hiyo.component.publicscreen.theme.e.a {
        final /* synthetic */ View a;
        final /* synthetic */ s3 b;

        a(s3 r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.component.publicscreen.theme.e.a
        public boolean a(@Nullable com.yy.hiyo.component.publicscreen.theme.h r4) {
            if (this.b.j != 1) goto L13;
            int r0 = r4.b().intValue();
            if (r0 == 0) goto L8;
            s3.k0(this.b).setTextColor(com.yy.base.utils.x0.b(r0));
        L8:
            if (this.a == null) goto L12;
            Drawable r5 = r4.a();
            if (r5 == null) goto L12;
            this.a.setBackground(r5);
        L12:
            return true;
        L13:
            return false;
        }
    }

    public s3(@NotNull View r3) {
        super(r3, false);
        this.s = (YYTextView) this.itemView.findViewById(R.id.tv_c_refuse);
        this.t = (YYTextView) this.itemView.findViewById(R.id.tv_c_join);
        this.u = (YYTextView) this.itemView.findViewById(R.id.tv_c_result);
        View r4 = this.itemView.findViewById(R.id.content_view);
        this.u.setVisibility(8);
        this.v = (YYTextView) this.itemView.findViewById(R.id.tv_c_text);
        this.s.setOnClickListener(new q3(this));
        if (this.d == null) goto L5;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.l;
        r0.obj = E();
        this.d.b(r0);
    L5:
        this.t.setOnClickListener(new r3(this));
        ((com.yy.hiyo.component.publicscreen.theme.e) this.v).setThemeInterceptor(new a(this, r4));
    }

    public static /* synthetic */ void i0(s3 r0, View r1) {
        r0.lambda$new$1(r1);
    }

    public static /* synthetic */ void j0(s3 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    static /* synthetic */ YYTextView k0(s3 r0) {
        return r0.v;
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        if (this.d == null) goto L6;
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.n;
        r3.obj = E();
        this.d.b(r3);
        return;
    }

    private /* synthetic */ void lambda$new$1(View r2) {
        if (this.d == null) goto L6;
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.m;
        r3.obj = E();
        this.d.b(r3);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(@NotNull BaseImMsg r1, int r2) {
        l0((JoinChannelInviteMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.e, com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        this.q.a();
    }

    public void l0(@NotNull JoinChannelInviteMsg r2, int r3) {
        super.A(r2, r3);
        this.q.e(RemoteMessageConst.MessageBody.MSG, r2);
        if (com.yy.base.utils.p1.G(r2.getSetId()) == false) goto L5;
        YYTextView r4 = this.v;
        int r5 = R.string.tips_join_channel;
    L6:
        r4.setText(com.yy.base.utils.x0.k(r5));
        return;
    L5:
        r4 = this.v;
        r5 = R.string.tips_apply_join;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "clickState", sourceClass = JoinChannelInviteMsg.class, thread = 1)
    public void onJoinState(com.yy.base.event.kvo.b r6) {
        JoinChannelInviteMsg r7 = (JoinChannelInviteMsg) E();
        if (r7 == null) goto L23;
        com.yy.base.logger.m.l("InviteJoinChannelHolder", "onJoinState : %d", new Object[]{Integer.valueOf(r7.getClickState())});
        if (r7.getClickState() != 0) goto L12;
        this.u.setVisibility(8);
        this.s.setVisibility(0);
        this.t.setVisibility(0);
        this.s.setEnabled(true);
        this.t.setEnabled(true);
        if (com.yy.base.utils.p1.G(r7.getSetId()) == false) goto L9;
        YYTextView r8 = this.t;
        int r0 = R.string.im_push_join;
    L10:
        r8.setText(com.yy.base.utils.x0.k(r0));
        return;
    L9:
        r8 = this.t;
        r0 = R.string.tips_channel_notice_status_agree;
        goto L10
    L12:
        if (r7.getClickState() != 1) goto L14;
        this.u.setVisibility(8);
        this.s.setVisibility(0);
        this.t.setVisibility(0);
        this.s.setEnabled(false);
        this.t.setEnabled(false);
        return;
    L14:
        this.u.setVisibility(0);
        this.s.setVisibility(8);
        this.t.setVisibility(8);
        this.s.setEnabled(false);
        this.t.setEnabled(false);
        YYTextView r1 = this.u;
        if (r7.getClickState() != 2) goto L18;
        int r9 = R.string.btn_refused;
    L21:
        r1.setText(com.yy.base.utils.x0.k(r9));
        return;
    L18:
        if (r7.getClickState() != 3) goto L20;
        r9 = R.string.btn_agreed;
        goto L21
    L20:
        r9 = R.string.btn_invalid;
        goto L21
    }
}
