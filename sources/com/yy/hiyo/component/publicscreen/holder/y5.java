package com.yy.hiyo.component.publicscreen.holder;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ViewDimension;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotTextImageMsg;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class y5 extends e<RobotTextImageMsg> {
    private final RoundImageView s;
    private final YYTextView t;
    private final YYTextView u;

    public y5(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "v");
        super(r2, r3);
        this.s = (RoundImageView) this.itemView.findViewById(R.id.mRobotMsgImage);
        this.t = (YYTextView) this.itemView.findViewById(R.id.mRobotMsgContent);
        this.u = (YYTextView) this.itemView.findViewById(R.id.mRobotMsgMentionNickName);
    }

    public static /* synthetic */ void i0(RobotTextImageMsg r0, y5 r1, View r2) {
        l0(r0, r1, r2);
    }

    public static /* synthetic */ void j0(RobotTextImageMsg r0, RobotTextImageMsg r1, View r2) {
        m0(r0, r1, r2);
    }

    private static final void l0(RobotTextImageMsg r2, y5 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == true) goto L8;
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.base.bean.a.k;
        r5.obj = Long.valueOf(r2.uid);
        com.yy.hiyo.component.publicscreen.callback.e r6 = r3.d;
        if (r6 == null) goto L9;
        r6.b(r5);
        return;
    L9:
        return;
    }

    private static final void m0(RobotTextImageMsg r3, RobotTextImageMsg r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "$this_apply");
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.c;
        Bundle r1 = new Bundle();
        r1.putParcelable("view_dimension", new ViewDimension(r5));
        r1.putString("imageUrl", r3.photoURL);
        r1.putString(RemoteMessageConst.MSGID, r4.getMsgId());
        r0.obj = r1;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        k0((RobotTextImageMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    @NotNull
    protected View[] F() {
        View r1 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemView");
        return new View[]{r1};
    }

    public void k0(@Nullable final RobotTextImageMsg r5, int r6) {
        super.A(r5, r6);
        if (r5 == null) goto L30;
        String r7 = r5.photoURL;
        Intrinsics.checkNotNullExpressionValue(r7, "photoURL");
        if (r7.length() != 0) goto L7;
        boolean r8 = true;
    L9:
        if (r8 == false) goto L13;
        RoundImageView r9 = this.s;
        Intrinsics.checkNotNullExpressionValue(r9, "image");
        if (r9.getVisibility() == 8) goto L17;
        r9.setVisibility(8);
    L17:
        this.t.setText(r5.text);
        YYTextView r10 = this.u;
        Intrinsics.checkNotNullExpressionValue(r10, "mentionNameTv");
        if (r5.isShowAt == false) goto L23;
        if (r10.getVisibility() == 0) goto L26;
        r10.setVisibility(0);
    L26:
        if (r5.isShowAt == false) goto L28;
        this.u.setText('@' + r5.mentionNickName);
        this.u.setOnClickListener(new w5(r5, this));
    L28:
        this.s.setOnClickListener(new x5(r5, r5));
        return;
    L23:
        if (r10.getVisibility() == 8) goto L26;
        r10.setVisibility(8);
        goto L26
    L13:
        RoundImageView r11 = this.s;
        Intrinsics.checkNotNullExpressionValue(r11, "image");
        if (r11.getVisibility() == 0) goto L16;
        r11.setVisibility(0);
    L16:
        com.yy.base.imageloader.g.K(this.s, r5.photoURL, R.drawable.icon_default_photo);
        goto L17
    L7:
        r8 = false;
        goto L9
    }
}
