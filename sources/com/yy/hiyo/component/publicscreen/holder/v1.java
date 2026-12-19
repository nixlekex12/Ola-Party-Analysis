package com.yy.hiyo.component.publicscreen.holder;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Message;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import biz.ESexType;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowGuideMsg;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public class v1 extends d<FollowGuideMsg> implements View.OnClickListener {
    protected RecycleImageView r;
    private CircleImageView s;
    protected YYTextView t;
    private YYTextView u;
    protected boolean v;
    protected ObjectAnimator w;
    private RelationInfo x;
    protected boolean y;
    private Runnable z;

    class a extends com.yy.appbase.callback.f {
        final /* synthetic */ v1 a;

        a(v1 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
            this.a.g0();
        }
    }

    public v1(@NonNull View r2) {
        super(r2, false);
        this.z = new u1(this);
        this.r = (RecycleImageView) r2.findViewById(R.id.iv_follow);
        this.s = (CircleImageView) r2.findViewById(R.id.iv_c_head);
        this.t = (YYTextView) r2.findViewById(R.id.tv_content);
        this.u = (YYTextView) r2.findViewById(R.id.tv_name);
        this.r.setOnClickListener(this);
        this.s.setOnClickListener(this);
    }

    public static /* synthetic */ void e0(v1 r0) {
        r0.lambda$new$0();
    }

    private void h0() {
        com.yy.base.logger.m.l("FollowUserHolder", "follow user clicked", new Object[0]);
        if (this.y == false) goto L6;
        return;
    L6:
        if (this.d == null) goto L9;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.Y;
        r0.obj = E();
        this.d.b(r0);
        this.y = true;
        m0();
        return;
    }

    private void i0() {
        if (this.d == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.k;
        r0.obj = E().getFollowUid();
        this.d.b(r0);
        return;
    }

    private void j0() {
        com.yy.base.taskexecutor.u.Z(this.z);
        this.v = true;
        this.r.setRotation(0.0f);
        this.r.setVisibility(8);
    }

    private void k0(FollowGuideMsg r7) {
        this.itemView.setAlpha(1.0f);
        if (r7.getFollowSex().intValue() != ESexType.ESTMale.getValue()) goto L5;
        int r0 = R.drawable.icon_avatar_default_male;
    L6:
        com.yy.base.imageloader.g.R(this.s, r7.getFollowAvater() + com.yy.base.utils.x1.t(75, true), r0);
        this.u.setText(r7.getFollowName());
        if (E().getContentType().longValue() != 1) goto L10;
        String r8 = com.yy.base.utils.x0.l(R.string.tip_at_guide_follow_msg, new Object[]{E().getFollowName()});
    L13:
        this.t.setText(r8);
        return;
    L10:
        if (E().getContentType().longValue() != 2) goto L12;
        r8 = com.yy.base.utils.x0.l(R.string.tip_sendgift_guide_follow_msg, new Object[]{E().getFollowName()});
        goto L13
    L12:
        r8 = " ";
        goto L13
    L5:
        r0 = R.drawable.icon_avatar_default_female;
        goto L6
    }

    private void l0() {
        this.v = false;
        this.r.setImageResource(R.drawable.icon_top_video_follow);
        this.r.setBackgroundResource(R.drawable.bg_white_10_corner);
        this.r.setRotation(0.0f);
        this.r.setVisibility(0);
        n0();
    }

    private /* synthetic */ void lambda$new$0() {
        ObjectAnimator r0 = this.w;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isRunning() == false) goto L9;
        this.w.cancel();
        return;
    }

    private void n0() {
        ObjectAnimator r0 = this.w;
        if (r0 == null) goto L6;
        r0.end();
        this.w = null;
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        f0((FollowGuideMsg) r1, r2);
    }

    public void f0(FollowGuideMsg r4, int r5) {
        super.A(r4, r5);
        k0(r4);
        this.q.b("relation");
        Long r6 = r4.getFollowUid();
        RelationInfo r7 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).zE(r6.longValue());
        this.x = r7;
        this.q.e("relation", r7);
    }

    protected void g0() {
        o0(this.x);
    }

    protected void m0() {
        com.yy.base.taskexecutor.u.Z(this.z);
        com.yy.base.taskexecutor.u.X(this.z, 5000);
        this.r.setImageResource(R.drawable.icon_radio_following);
        this.r.setBackgroundResource(R.color.transparent);
        this.r.setVisibility(0);
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.r, "rotation", new float[]{0.0f, 360.0f});
        this.w = r0;
        r0.setDuration(1000);
        this.w.setInterpolator(new LinearInterpolator());
        this.w.setRepeatCount(-1);
        this.w.addListener(new a(this));
        this.w.start();
    }

    protected void o0(RelationInfo r2) {
        this.y = false;
        n0();
        if (E() == null) goto L11;
        if (r2 != null) goto L7;
        return;
    L7:
        if (r2.isFollow() == false) goto L9;
        j0();
        return;
    L9:
        l0();
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.iv_follow) goto L6;
        h0();
        return;
    L6:
        if (r3.getId() != R.id.iv_c_head) goto L10;
        i0();
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void updateFollowStatus(com.yy.base.event.kvo.b r1) {
        o0((RelationInfo) r1.t());
    }
}
