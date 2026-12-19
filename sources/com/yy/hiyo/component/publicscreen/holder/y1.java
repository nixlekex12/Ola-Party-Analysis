package com.yy.hiyo.component.publicscreen.holder;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Message;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowUserMsg;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class y1 extends d<FollowUserMsg> implements View.OnClickListener {
    private Runnable A;
    protected View r;
    protected RecycleImageView s;
    private CircleImageView t;
    protected YYTextView u;
    protected boolean v;
    protected ObjectAnimator w;
    private RelationInfo x;
    protected boolean y;
    private com.yy.appbase.service.callback.a0 z;

    class a implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ y1 a;

        a(y1 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r3, List<UserInfoKS> r4) {
            if (com.yy.base.utils.r.f(r4) == true) goto L6;
            com.yy.base.imageloader.g.Q(y1.f0(this.a), r4.get(0).avatar + com.yy.base.utils.x1.t(75, true));
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return com.yy.appbase.service.callback.z.a(this);
        }
    }

    class b extends com.yy.appbase.callback.f {
        final /* synthetic */ y1 a;

        b(y1 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
            this.a.h0();
        }
    }

    public y1(@NonNull View r2) {
        super(r2, false);
        this.z = new a(this);
        this.A = new x1(this);
        this.r = r2.findViewById(R.id.ll_follow);
        this.s = (RecycleImageView) r2.findViewById(R.id.iv_follow);
        this.t = (CircleImageView) r2.findViewById(R.id.iv_c_head);
        this.u = (YYTextView) r2.findViewById(R.id.tv_followed);
        this.r.setOnClickListener(this);
        this.t.setOnClickListener(this);
        r2.setBackgroundResource(R.drawable.bg_b3ffb717_4dp);
    }

    public static /* synthetic */ void e0(y1 r0) {
        r0.lambda$new$0();
    }

    static /* synthetic */ CircleImageView f0(y1 r0) {
        return r0.t;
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

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((FollowUserMsg) r1, r2);
    }

    public void g0(FollowUserMsg r6, int r7) {
        super.A(r6, r7);
        this.itemView.setAlpha(1.0f);
        Long r8 = r6.getFollowUid();
        if (r8 != null) goto L5;
    L7:
        this.q.b("relation");
        RelationInfo r9 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).zE(r8.longValue());
        this.x = r9;
        this.q.e("relation", r9);
        return;
    L5:
        if (r8.longValue() <= 0) goto L7;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r6.getFollowUid().longValue(), this.z);
        goto L7
    }

    protected void h0() {
        j0(this.x);
    }

    protected void i0() {
        this.y = true;
        com.yy.base.taskexecutor.u.Z(this.A);
        com.yy.base.taskexecutor.u.X(this.A, 5000);
        this.u.setText(R.string.channel_radio_video_un_follow_tips);
        this.s.setImageResource(R.drawable.icon_radio_following);
        this.s.setBackgroundResource(R.color.transparent);
        this.s.setVisibility(0);
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.s, "rotation", new float[]{0.0f, 360.0f});
        this.w = r0;
        r0.setDuration(1000);
        this.w.setInterpolator(new LinearInterpolator());
        this.w.setRepeatCount(-1);
        this.w.addListener(new b(this));
        this.w.start();
    }

    protected void j0(RelationInfo r6) {
        int r0 = 0;
        this.y = false;
        ObjectAnimator r1 = this.w;
        if (r1 == null) goto L6;
        r1.end();
    L6:
        if (E() == null) goto L15;
        if (r6 == null) goto L16;
        this.r.setEnabled(!r6.isFollow());
        if (r6.isFollow() == false) goto L12;
        com.yy.base.taskexecutor.u.Z(this.A);
        this.u.setText(R.string.btn_follow_user_followed);
        this.v = true;
        this.s.setImageResource(R.drawable.icon_top_video_follow);
        this.s.setBackgroundResource(R.drawable.bg_white_24_corner);
        this.s.setRotation(0.0f);
        RecycleImageView r7 = this.s;
        r0 = 8;
    L13:
        r7.setVisibility(r0);
        return;
    L12:
        this.u.setText(R.string.channel_radio_video_un_follow_tips);
        this.v = false;
        this.s.setImageResource(R.drawable.icon_top_video_follow);
        this.s.setBackgroundResource(R.drawable.bg_white_24_corner);
        this.s.setRotation(0.0f);
        r7 = this.s;
        goto L13
    L16:
        return;
    }

    public void onClick(View r3) {
        if (r3.getId() != R.id.ll_follow) goto L8;
        com.yy.base.logger.m.l("FollowUserHolder", "follow user clicked", new Object[0]);
        if (this.d == null) goto L13;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.j;
        r4.obj = E();
        this.d.b(r4);
        i0();
        return;
    L13:
        return;
    L8:
        if (r3.getId() == R.id.iv_c_head) goto L10;
        return;
    L10:
        if (this.d == null) goto L16;
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.base.bean.a.k;
        r5.obj = E().getFollowUid();
        this.d.b(r5);
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void updateFollowStatus(com.yy.base.event.kvo.b r1) {
        j0((RelationInfo) r1.t());
    }
}
