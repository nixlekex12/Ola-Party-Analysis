package com.yy.hiyo.component.publicscreen.reply.guide;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.account.b;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.PublicScreenPresenter;
import com.yy.hiyo.component.publicscreen.j;
import com.yy.hiyo.component.publicscreen.msg.ReplyGuideMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ReplyGuidePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a l = null;

    @NotNull
    private final Handler h;
    private boolean i;
    private final int j;
    private final int k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public ReplyGuidePresenter() {
        this.h = new Handler(Looper.getMainLooper(), new com.yy.hiyo.component.publicscreen.reply.guide.a(this));
        this.j = 1;
        this.k = 3;
    }

    public static /* synthetic */ boolean jf(ReplyGuidePresenter r0, Message r1) {
        return mf(r0, r1);
    }

    private final void kf(BaseImMsg r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        PublicScreenPresenter r0 = (PublicScreenPresenter) getPresenter(PublicScreenPresenter.class);
        if (r0 == null) goto L9;
        ReplyGuideMsg r5 = j.O(r4.getMsgId(), e(), getChannel().t3().d4());
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.MessageBody.MSG);
        r0.b8(r5);
        pf();
        return;
    }

    private static final boolean mf(ReplyGuidePresenter r2, Message r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        if (r3.what != 1) goto L10;
        Object r4 = r3.obj;
        if ((r4 instanceof BaseImMsg) == false) goto L7;
        BaseImMsg r5 = (BaseImMsg) r4;
    L8:
        if (r5 == null) goto L10;
        r2.kf(r5);
        goto L10
    L7:
        r5 = null;
    L10:
        return true;
    }

    private final boolean nf(BaseImMsg r7) {
        if (this.i == false) goto L6;
        return false;
    L6:
        if (r7.getFrom() != b.n()) goto L8;
    L22:
        return false;
    L8:
        if ((r7 instanceof PureTextMsg) == true) goto L12;
        if ((r7 instanceof ImageMsg) == false) goto L22;
    L12:
        if (s1.r(d1.m("key_last_reply_guide_showed_time"), System.currentTimeMillis()) == true) goto L15;
        d1.w("key_reply_guide_showed_times_day", 0);
    L15:
        if (d1.l("key_reply_guide_showed_times_day", 0) < this.j) goto L18;
        return false;
    L18:
        if (d1.l("key_reply_guide_showed_times_total", 0) < this.k) goto L20;
        return false;
    L20:
        return true;
    }

    private final void pf() {
        this.i = true;
        d1.w("key_reply_guide_showed_times_day", d1.l("key_reply_guide_showed_times_day", 0) + 1);
        d1.x("key_last_reply_guide_showed_time", System.currentTimeMillis());
        d1.w("key_reply_guide_showed_times_total", d1.l("key_reply_guide_showed_times_total", 0) + 1);
    }

    public final void lf(@NotNull BaseImMsg r4) {
        Intrinsics.checkNotNullParameter(r4, "newMsg");
        this.h.removeMessages(1);
        if (nf(r4) == false) goto L6;
        Message r0 = Message.obtain();
        r0.what = 1;
        r0.obj = r4;
        this.h.sendMessageDelayed(r0, 3000);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h.removeCallbacksAndMessages(null);
    }
}
