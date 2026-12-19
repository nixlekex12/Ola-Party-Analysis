package com.yy.hiyo.channel.plugins.bocai.ui.view.other;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;

/* JADX INFO: loaded from: classes7.dex */
public class a implements f {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.ui.view.other.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC1563a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        ViewOnClickListenerC1563a(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        b(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            this.a.dismiss();
            String r7 = WealthDataService.INSTANCE.getWealthDataModel().i();
            if (TextUtils.isEmpty(r7) == false) goto L6;
            d.b("FTWealth", "NoEnoughDialog roomId null", new Object[0]);
            return;
        L6:
            Message r0 = Message.obtain();
            Bundle r1 = new Bundle();
            r1.putString("gid", "dayingjia");
            r1.putString("gameId", "dayingjia");
            r1.putString("roomId", r7);
            if (TextUtils.isEmpty(r7) == true) goto L11;
            j r2 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r7);
            if (r2 == null) goto L11;
            r1.putInt("plugin_type", r2.R2().yf().mode);
            r1.putBoolean("is_on_seat", r2.T2().W8());
        L11:
            r1.putInt("fromType", 7);
            r1.putInt("recharge_dialog_act_type", 1);
            r0.setData(r1);
            r0.what = com.yy.appbase.a.a;
            v.r().v(r0);
            com.yy.hiyo.channel.plugins.bocai.base.b.e(r7);
        }
    }

    public a() {
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r5) {
        View r0 = View.inflate(r5.getContext(), R.layout.layout_wealth_not_enough_channel, null);
        r5.setContentView(r0);
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        r1.width = w0.j(r0.getContext()) - w0.d(100.0f);
        r0.setLayoutParams(r1);
        ((RecycleImageView) r0.findViewById(R.id.rv_not_enough_close)).setOnClickListener(new ViewOnClickListenerC1563a(this, r5));
        ((TextView) r0.findViewById(R.id.tv_wealth_buy)).setOnClickListener(new b(this, r5));
    }
}
