package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelState;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;

/* JADX INFO: loaded from: classes5.dex */
public class a4 extends d<JoinChannelGuideMsg> {
    private YYThemeTextView r;
    private com.yy.hiyo.component.publicscreen.helper.c s;

    class a implements View.OnClickListener {
        final /* synthetic */ a4 a;

        a(a4 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (this.a.d == null) goto L6;
            Message r4 = Message.obtain();
            r4.what = com.yy.hiyo.channel.base.bean.a.g;
            JoinChannelState r0 = this.a.E().getJoinChannelState();
            r0.setJoinChannelFrom("71");
            r4.obj = r0;
            this.a.d.b(r4);
            return;
        }
    }

    public a4(@NonNull View r2) {
        super(r2, false);
        YYThemeTextView r3 = (YYThemeTextView) r2.findViewById(R.id.tv_c_join);
        this.r = r3;
        r3.setOnClickListener(new a(this));
        this.s = new com.yy.hiyo.component.publicscreen.helper.c(this.r);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        e0((JoinChannelGuideMsg) r1, r2);
    }

    public void e0(JoinChannelGuideMsg r2, int r3) {
        super.A(r2, r3);
        this.q.e(RemoteMessageConst.MessageBody.MSG, r2);
        this.s.a(this.f, r2.getJoinChannelState());
    }
}
