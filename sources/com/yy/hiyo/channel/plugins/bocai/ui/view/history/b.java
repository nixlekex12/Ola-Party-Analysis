package com.yy.hiyo.channel.plugins.bocai.ui.view.history;

import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b implements f {
    private List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> a;
    private c b;
    private String c;
    private com.yy.hiyo.channel.plugins.bocai.ui.view.history.a d;

    class a implements com.scwang.smartrefresh.layout.listener.b {
        final /* synthetic */ SmartRefreshLayout a;
        final /* synthetic */ b b;

        a(b r1, SmartRefreshLayout r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NonNull i r2) {
            if (b.a(this.b) == null) goto L5;
            b.a(this.b).d(b.b(this.b));
        L5:
            this.a.r();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.ui.view.history.b$b, reason: collision with other inner class name */
    class ViewOnClickListenerC1562b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ b b;

        ViewOnClickListenerC1562b(b r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    public interface c {
        void d(String r1);
    }

    public b(String r1, List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r2) {
        this.a = r2;
        this.c = r1;
    }

    static /* synthetic */ c a(b r0) {
        return r0.b;
    }

    static /* synthetic */ String b(b r0) {
        return r0.c;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    public void c(List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r3, String r4) {
        this.c = r4;
        com.yy.base.featurelog.d.b("FTWealth", "addHistoryRecord, cursor:%s", new Object[]{r4});
        com.yy.hiyo.channel.plugins.bocai.ui.view.history.a r5 = this.d;
        if (r5 == null) goto L6;
        r5.r(r3);
        return;
    }

    public void d(c r1) {
        this.b = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r8) {
        this.d = new com.yy.hiyo.channel.plugins.bocai.ui.view.history.a(r8.getContext(), this.a);
        View r0 = View.inflate(r8.getContext(), R.layout.layout_wealth_history_channel, null);
        SmartRefreshLayout r1 = (SmartRefreshLayout) r0.findViewById(R.id.srl_wealth_refresh);
        r1.L(false);
        TextView r3 = (TextView) r0.findViewById(R.id.tv_wealth_history_null);
        RecyclerView r4 = (RecyclerView) r0.findViewById(R.id.rv_wealth_content);
        List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r5 = this.a;
        if (r5 != null) goto L5;
    L7:
        r1.setVisibility(8);
        r3.setVisibility(0);
        r4.setVisibility(8);
    L8:
        r1.R(new a(this, r1));
        r4.setAdapter(this.d);
        r4.setLayoutManager(new LinearLayoutManager(r8.getContext()));
        r8.setContentView(r0, new ViewGroup.LayoutParams(w0.d(310.0f), w0.d(450.0f)));
        ((RecycleImageView) r0.findViewById(R.id.rv_wealth_history_close)).setOnClickListener(new ViewOnClickListenerC1562b(this, r8));
        return;
    L5:
        if (r5.size() <= 0) goto L7;
        r1.setVisibility(0);
        r3.setVisibility(8);
        r4.setVisibility(0);
        goto L8
    }
}
