package com.yy.hiyo.tools.revenue.turntable.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a implements com.yy.framework.core.ui.dialog.frame.f {
    private View a;
    private String b;
    private g c;
    private TurnTableView d;
    private TextView f;

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.turntable.ui.a$a, reason: collision with other inner class name */
    class C2384a implements TurnTableView.d {
        final /* synthetic */ Context a;
        final /* synthetic */ TextView b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.turntable.ui.a$a$a, reason: collision with other inner class name */
        class RunnableC2385a implements Runnable {
            final /* synthetic */ C2384a a;

            RunnableC2385a(C2384a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.a(this.a.c) == null) goto L6;
                a.a(this.a.c).b(a.c(this.a.c));
                return;
            }
        }

        C2384a(a r1, Context r2, TextView r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.TurnTableView.d
        public void a() {
            if (com.yy.base.utils.network.g.N(this.a) == true) goto L7;
            com.yy.base.featurelog.d.b("FTVoiceRoomTurnTable", "go click not network", new Object[0]);
            ToastUtils.l(this.a, R.string.check_network_and_retry);
            return;
        L7:
            if (a.a(this.c) == null) goto L9;
            a.b(this.c).V();
            a.a(this.c).a();
        L9:
            u.X(new RunnableC2385a(this), 8000);
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.TurnTableView.d
        public void onFinished() {
            if (a.a(this.c) == null) goto L5;
            a.a(this.c).onFinished();
        L5:
            this.b.setVisibility(4);
            a.d(this.c).setText(a.c(this.c));
            a.d(this.c).setVisibility(0);
            a r0 = this.c;
            a.e(r0, a.d(r0));
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (a.a(this.a) == null) goto L6;
            a.a(this.a).d(a.c(this.a));
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.a(this.a) == null) goto L6;
            a.a(this.a).b(a.c(this.a));
            return;
        }
    }

    class d implements TurnTableView.d {
        final /* synthetic */ TextView a;
        final /* synthetic */ TurnTableView b;
        final /* synthetic */ TextView c;
        final /* synthetic */ a d;

        d(a r1, TextView r2, TurnTableView r3, TextView r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.TurnTableView.d
        public void a() {
        }

        @Override // com.yy.hiyo.tools.revenue.turntable.ui.TurnTableView.d
        public void onFinished() {
            if (a.a(this.d) == null) goto L5;
            a.a(this.d).onFinished();
        L5:
            this.a.setVisibility(4);
            this.b.V();
            this.c.setText(a.c(this.d));
            this.c.setVisibility(0);
            a.e(this.d, this.c);
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (a.a(this.a) == null) goto L6;
            a.a(this.a).d(a.c(this.a));
            return;
        }
    }

    class f implements DialogInterface.OnDismissListener {
        final /* synthetic */ a a;

        f(a r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            if (a.a(this.a) == null) goto L6;
            a.a(this.a).c();
            return;
        }
    }

    public interface g {
        void a();

        void b(String r1);

        void c();

        void d(String r1);

        void onFinished();
    }

    public a(Context r1, List<com.yy.hiyo.tools.revenue.turntable.b> r2) {
        g(r1, r2);
    }

    public a(Context r1, List<com.yy.hiyo.tools.revenue.turntable.b> r2, int r3, boolean r4) {
        f(r1, r2, r3, r4);
    }

    static /* synthetic */ g a(a r0) {
        return r0.c;
    }

    static /* synthetic */ TurnTableView b(a r0) {
        return r0.d;
    }

    static /* synthetic */ String c(a r0) {
        return r0.b;
    }

    static /* synthetic */ TextView d(a r0) {
        return r0.f;
    }

    static /* synthetic */ void e(a r0, View r1) {
        r0.k(r1);
    }

    private void f(Context r5, List<com.yy.hiyo.tools.revenue.turntable.b> r6, int r7, boolean r8) {
        View r9 = View.inflate(r5, R.layout.layout_turntable_channel, null);
        this.a = r9;
        TextView r10 = (TextView) r9.findViewById(R.id.tv_turntable_result_tips);
        TextView r0 = (TextView) this.a.findViewById(R.id.tv_turntable_title_tips);
        r0.setText(x0.k(R.string.short_tips_turntable_guset_title));
        r0.setIncludeFontPadding(false);
        r10.setIncludeFontPadding(false);
        ImageView r1 = (ImageView) this.a.findViewById(R.id.iv_turntable_close);
        TurnTableView r2 = (TurnTableView) this.a.findViewById(R.id.turntable);
        r2.setContent(r6);
        r2.Y(r8);
        if (r8 == true) goto L5;
        r2.c0(r7);
        u.X(new c(this), 8000);
    L5:
        r2.setOnOperationCallback(new d(this, r0, r2, r10));
        r1.setOnClickListener(new e(this));
    }

    private void g(Context r5, List<com.yy.hiyo.tools.revenue.turntable.b> r6) {
        View r0 = View.inflate(r5, R.layout.layout_turntable_channel, null);
        this.a = r0;
        this.f = (TextView) r0.findViewById(R.id.tv_turntable_result_tips);
        TextView r1 = (TextView) this.a.findViewById(R.id.tv_turntable_title_tips);
        this.f.setIncludeFontPadding(false);
        r1.setIncludeFontPadding(false);
        ImageView r2 = (ImageView) this.a.findViewById(R.id.iv_turntable_close);
        TurnTableView r3 = (TurnTableView) this.a.findViewById(R.id.turntable);
        this.d = r3;
        r3.setContent(r6);
        this.d.setOnOperationCallback(new C2384a(this, r5, r1));
        r2.setOnClickListener(new b(this));
    }

    private void k(View r6) {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r6, "");
        ObjectAnimator r2 = com.yy.base.ani.g.b(r6, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r7 = com.yy.base.ani.g.b(r6, "scaleY", new float[]{0.0f, 1.0f});
        r0.setDuration(300);
        r0.setInterpolator(new DecelerateInterpolator());
        r0.play(r2).with(r7);
        r0.start();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    public void h() {
        TurnTableView r0 = this.d;
        if (r0 == null) goto L6;
        r0.W();
        return;
    }

    public void i(g r1) {
        this.c = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        r4.setCanceledOnTouchOutside(false);
        Window r0 = r4.getWindow();
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 48;
        r1.y = 281;
        r1.alpha = 0.9f;
        r0.setAttributes(r1);
        r4.setContentView(this.a, new ViewGroup.LayoutParams(-1, -1));
        r4.setOnDismissListener(new f(this));
    }

    public void j(String r1) {
        this.b = r1;
    }

    public void l() {
        TurnTableView r0 = this.d;
        if (r0 == null) goto L6;
        r0.b0();
        return;
    }

    public void m(int r2, String r3) {
        this.b = r3;
        TurnTableView r0 = this.d;
        if (r0 == null) goto L5;
        r0.c0(r2);
    L5:
        TextView r4 = this.f;
        if (r4 == null) goto L9;
        r4.setText(r3);
        return;
    }
}
