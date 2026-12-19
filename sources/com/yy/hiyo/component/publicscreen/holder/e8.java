package com.yy.hiyo.component.publicscreen.holder;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.cbase.publicscreen.msg.VideoMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class e8 extends e<VideoMsg> {
    private RecycleImageView s;
    private YYTextView t;
    private View[] u;

    public e8(@NotNull View r2, boolean r3) {
        super(r2, r3);
        this.u = new View[2];
        this.s = (RecycleImageView) this.itemView.findViewById(R.id.coverIv);
        this.t = (YYTextView) this.itemView.findViewById(R.id.durationTv);
        View[] r4 = this.u;
        r4[0] = this.itemView;
        RecycleImageView r5 = this.s;
        r4[1] = r5;
        r5.setOnClickListener(new d8(this));
    }

    public static /* synthetic */ void i0(e8 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    private void k0(VideoMsg r5) {
        RecycleImageView r0 = this.s;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        if (r1 == null) goto L18;
        int r2 = r5.getWidth();
        int r6 = r5.getHeight();
        if (r2 == 0) goto L15;
        if (r6 == 0) goto L15;
        float r3 = r2 / r6;
        if (r2 < r6) goto L14;
        int r7 = ChannelDefine.d;
        int r4 = (int) (r7 / r3);
    L16:
        r1.width = r7;
        r1.height = r4;
        return;
    L14:
        r4 = ChannelDefine.d;
        r7 = (int) (r4 * r3);
    L15:
        r7 = ChannelDefine.d;
        r4 = r7;
        goto L16
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void lambda$new$0(View r6) {
        VideoMsg r7 = (VideoMsg) E();
        if (r7 != null) goto L5;
        return;
    L5:
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r0.what = com.yy.appbase.a.A;
        if (com.yy.base.utils.r.e(r7.getVideoUrl()) == false) goto L8;
        r1.putString(RemoteMessageConst.Notification.URL, r7.getLocalPath());
        int r2 = 2;
    L9:
        r1.putInt("dataSource", r2);
        r1.putString("cover_url", r7.getCoverUrl());
        r1.putFloat("width", r7.getWidth());
        r1.putFloat("height", r7.getHeight());
        r1.putBoolean("close_channel", false);
        r0.obj = r1;
        com.yy.framework.core.v.r().v(r0);
        return;
    L8:
        r1.putString(RemoteMessageConst.Notification.URL, r7.getVideoUrl());
        r2 = 100;
        goto L9
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(@NotNull BaseImMsg r1, int r2) {
        j0((VideoMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected View[] F() {
        return this.u;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.e, com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        this.q.a();
    }

    public void j0(@NotNull VideoMsg r1, int r2) {
        super.A(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "dataChange", sourceClass = VideoMsg.class, thread = 1)
    public final void onDataChange(@NotNull com.yy.base.event.kvo.b r7) {
        VideoMsg r8 = (VideoMsg) E();
        if (r8 != null) goto L6;
        return;
    L6:
        if (this.s == null) goto L15;
        k0(r8);
        if (com.yy.base.utils.p1.G(r8.getLocalCoverPath()) == false) goto L11;
        com.yy.base.imageloader.g.R(this.s, r8.getLocalCoverPath(), R.drawable.icon_img1_default);
        return;
    L11:
        String r0 = r8.getCoverUrl();
        if (com.yy.base.utils.p1.G(r0) == false) goto L14;
        r0 = r0 + com.yy.base.utils.x1.s(75);
    L14:
        com.yy.base.imageloader.g.R(this.s, r0, R.drawable.icon_img1_default);
    L15:
        YYTextView r1 = this.t;
        if (r1 == null) goto L19;
        r1.setText(com.yy.hiyo.bbs.base.f.a.e(Integer.valueOf((int) (r8.getDuration() / 1000))));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "localCoverPath", sourceClass = VideoMsg.class, thread = 1)
    public final void onLocalCoverPath(@NotNull com.yy.base.event.kvo.b r2) {
        VideoMsg r3 = (VideoMsg) E();
        if (this.s == null) goto L9;
        if (r3 != null) goto L6;
        return;
    L6:
        if (com.yy.base.utils.p1.G(r3.getLocalCoverPath()) == false) goto L11;
        k0(r3);
        com.yy.base.imageloader.g.Q(this.s, r3.getLocalCoverPath());
        return;
    L11:
        return;
    }
}
