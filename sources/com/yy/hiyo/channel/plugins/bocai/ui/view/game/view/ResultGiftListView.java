package com.yy.hiyo.channel.plugins.bocai.ui.view.game.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.ani.f;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.plugins.bocai.base.e;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes7.dex */
public class ResultGiftListView extends YYFrameLayout {
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    private static int l;
    private static long m;
    private List<c> a;
    private int b;
    private int c;
    private d d;
    private boolean f;
    private Queue<c> g;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ e a;
        final /* synthetic */ ResultGiftListView b;

        a(ResultGiftListView r1, e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            e r2 = this.a;
            if (r2 == null) goto L6;
            r2.a();
            return;
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ c a;
        final /* synthetic */ e b;
        final /* synthetic */ ResultGiftListView c;

        b(ResultGiftListView r1, c r2, e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            this.a.g();
            e r2 = this.b;
            if (r2 == null) goto L6;
            r2.a();
            return;
        }
    }

    public static class c {
        private View a;
        private RelativeLayout b;
        private RecycleImageView c;
        private TextView d;
        private RoundImageView e;
        private boolean f;

        class a implements t {
            final /* synthetic */ d a;
            final /* synthetic */ c b;

            a(c r1, d r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(@NonNull String r1, long r2) {
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(@NonNull List<UserInfoKS> r4) {
                if (r4.size() != 0) goto L5;
                return;
            L5:
                UserInfoKS r5 = r4.get(0);
                StringBuilder r1 = new StringBuilder();
                r1.append(r5.avatar);
                int r6 = this.a.e;
                r1.append(x1.v(r6, r6, true));
                String r7 = r1.toString();
                if (c.b(this.b) == null) goto L9;
                g.S(c.b(this.b), r7, 0, R.drawable.ic_bocai_default_avatar);
                return;
            }
        }

        class b extends AnimatorListenerAdapter {
            final /* synthetic */ c a;

            b(c r1) {
                this.a = r1;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator r2) {
                if (c.b(this.a) == null) goto L6;
                c.b(this.a).setVisibility(8);
                return;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator r2) {
                if (c.c(this.a) == null) goto L6;
                c.c(this.a).setVisibility(0);
                return;
            }
        }

        public c(@NonNull ViewGroup r4) {
            this.f = true;
            View r5 = LayoutInflater.from(r4.getContext()).inflate(R.layout.layout_bocai_result_gift_item_channel, r4, false);
            this.a = r5;
            this.b = (RelativeLayout) r5.findViewById(R.id.rl_gift_container);
            this.c = (RecycleImageView) this.a.findViewById(R.id.iv_gift);
            this.d = (TextView) this.a.findViewById(R.id.tv_count);
            this.e = (RoundImageView) this.a.findViewById(R.id.iv_leave_avatar);
        }

        public static /* synthetic */ void a(c r0) {
            r0.j();
        }

        static /* synthetic */ RoundImageView b(c r0) {
            return r0.e;
        }

        static /* synthetic */ RelativeLayout c(c r0) {
            return r0.b;
        }

        private void f(d r3) {
            FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.a.getLayoutParams();
            r0.width = r3.a;
            int r1 = r3.b;
            r0.leftMargin = r1;
            r0.rightMargin = r1;
            RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
            int r4 = r3.c;
            r2.width = r4;
            r2.height = r4;
            RelativeLayout.LayoutParams r5 = (RelativeLayout.LayoutParams) this.e.getLayoutParams();
            int r6 = r3.e;
            r5.width = r6;
            r5.height = r6;
            this.e.setBorderRadius(w0.d(r6 / 2));
            this.d.setTextSize(0, r3.d);
        }

        private void j() {
            ObjectAnimator r0 = com.yy.base.ani.g.b(this.e, "scaleX", new float[]{1.0f, 0.0f});
            ObjectAnimator r2 = com.yy.base.ani.g.b(this.e, "scaleY", new float[]{1.0f, 0.0f});
            ObjectAnimator r3 = com.yy.base.ani.g.b(this.b, "scaleX", new float[]{0.0f, 1.0f});
            ObjectAnimator r4 = com.yy.base.ani.g.b(this.b, "scaleY", new float[]{0.0f, 1.0f});
            AnimatorSet r5 = f.a();
            com.yy.base.ani.a.c(r5, this.b, "");
            r5.setDuration(300);
            r5.playTogether(new Animator[]{r0, r2, r3, r4});
            r5.addListener(new b(this));
            r5.start();
        }

        public RecycleImageView d() {
            return this.c;
        }

        public View e() {
            return this.a;
        }

        public void g() {
            if (this.f == true) goto L5;
            return;
        L5:
            RelativeLayout r0 = this.b;
            if (r0 != null) goto L8;
            return;
        L8:
            if (r0.getVisibility() == 0) goto L12;
            u.X(new com.yy.hiyo.channel.plugins.bocai.ui.view.game.view.c(this), 300);
            return;
        }

        public void h(com.yy.hiyo.channel.plugins.bocai.data.bean.c r6, d r7) {
            f(r7);
            this.d.setText(p1.o("x%d", new Object[]{Integer.valueOf(r6.a().b())}));
            StringBuilder r0 = new StringBuilder();
            r0.append(r6.a().c());
            int r2 = r7.c;
            r0.append(x1.v(r2, r2, true));
            g.S(this.c, r0.toString(), 0, R.drawable.icon_gift_default);
            long r1 = r6.a().f();
            if (r6.b() == false) goto L5;
        L8:
            this.b.setVisibility(0);
            this.e.setVisibility(8);
            return;
        L5:
            if (this.f == false) goto L8;
            ((g0) ServiceManagerProxy.getService(g0.class)).EB(r1, new a(this, r7));
            this.b.setVisibility(4);
            this.e.setVisibility(0);
        }

        public void i(boolean r1) {
            this.f = r1;
        }
    }

    static class d {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;

        d() {
        }
    }

    static {
        h = w0.d(36.0f);
        i = w0.d(7.0f);
        j = w0.d(12.0f);
        k = w0.d(25.0f);
        l = w0.d(32.0f);
        m = 300;
    }

    public ResultGiftListView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = new ArrayList();
        this.b = 8;
        this.c = 0;
        this.f = false;
        this.g = new LinkedList();
        init();
    }

    public ResultGiftListView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new ArrayList();
        this.b = 8;
        this.c = 0;
        this.f = false;
        this.g = new LinkedList();
        init();
    }

    public static /* synthetic */ void gc(ResultGiftListView r0) {
        r0.pc();
    }

    private d getHolderViewSize() {
        if (this.d != null) goto L11;
        d r0 = new d();
        this.d = r0;
        int r1 = this.b;
        if (r1 <= 0) goto L11;
        float r2 = this.c;
        int r3 = h;
        int r4 = i;
        float r5 = r2 / (((r4 * 2) + r3) * r1);
        if (r5 <= 1.0f) goto L9;
        r5 = 1.0f;
    L9:
        r0.a = (int) (r3 * r5);
        r0.b = (int) (r4 * r5);
        r0.e = (int) (k * r5);
        r0.c = (int) (l * r5);
        r0.d = (int) (j * r5);
    L11:
        return this.d;
    }

    public static /* synthetic */ void hc(ResultGiftListView r0, c r1) {
        r0.qc(r1);
    }

    private void init() {
    }

    private void lc() {
        if (this.f == false) goto L5;
        return;
    L5:
        final c r0 = this.g.poll();
        if (r0 != null) goto L8;
        return;
    L8:
        this.f = true;
        uc(new com.yy.hiyo.channel.plugins.bocai.ui.view.game.view.a(this, r0));
    }

    private void mc(c r9, e r10) {
        d r0 = getHolderViewSize();
        int r1 = r0.a + (r0.b * 2);
        int r2 = (this.a.size() + 1) * r1;
        int r4 = (((this.c - r2) / 2) + r2) - r1;
        if (e0.i() == false) goto L5;
        r4 = -r4;
    L5:
        addView(r9.e());
        r9.e().setTranslationX(r4);
        r9.e().setTranslationY(getMeasuredHeight());
        ObjectAnimator r3 = com.yy.base.ani.g.b(r9.e(), "translationY", new float[]{getMeasuredHeight(), 0.0f});
        ObjectAnimator r5 = com.yy.base.ani.g.b(r9.e(), "alpha", new float[]{0.0f, 1.0f});
        AnimatorSet r6 = f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.setDuration(m);
        r6.playTogether(new Animator[]{r3, r5});
        r6.addListener(new b(this, r9, r10));
        r6.start();
    }

    private /* synthetic */ void pc() {
        this.f = false;
        lc();
    }

    private /* synthetic */ void qc(c r2) {
        mc(r2, new com.yy.hiyo.channel.plugins.bocai.ui.view.game.view.b(this));
        this.a.add(r2);
    }

    private void uc(e r9) {
        d r0 = getHolderViewSize();
        ArrayList r1 = new ArrayList();
        Iterator<c> r2 = this.a.iterator();
    L4:
        if (r2.hasNext() == false) goto L11;
        c r3 = r2.next();
        float r4 = r3.e().getTranslationX();
        if (e0.i() == false) goto L8;
        float r5 = ((r0.a / 2.0f) + r0.b) + r4;
    L9:
        r1.add(com.yy.base.ani.g.b(r3.e(), "translationX", new float[]{r4, r5}));
        goto L4
    L8:
        r5 = r4 - ((r0.a / 2.0f) + r0.b);
        goto L9
    L11:
        if (r1.size() <= 0) goto L13;
        AnimatorSet r6 = f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.setDuration(m);
        r6.addListener(new a(this, r9));
        r6.playTogether(r1);
        r6.start();
        return;
    L13:
        if (r9 == null) goto L20;
        r9.a();
        return;
    }

    public List<c> getViewHolderList() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void jc(com.yy.hiyo.channel.plugins.bocai.data.bean.c r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.a.size() < this.b) goto L7;
        return;
    L7:
        c r0 = new c(this);
        r0.h(r3, getHolderViewSize());
        this.g.add(r0);
        lc();
    }

    public void setAvailableWidth(int r2) {
        this.c = r2;
        getLayoutParams().width = r2;
        this.d = null;
    }

    public void setItemCount(int r1) {
        this.b = r1;
        this.d = null;
    }

    public void setResultGiftItems(List<com.yy.hiyo.channel.plugins.bocai.data.bean.c> r8) {
        this.a.clear();
        removeAllViews();
        if (r8 != null) goto L5;
        return;
    L5:
        int r0 = r8.size();
        int r1 = this.b;
        if (r0 <= r1) goto L8;
        r8 = r8.subList(0, r1);
    L8:
        d r2 = getHolderViewSize();
        int r3 = r2.a + (r2.b * 2);
        int r4 = (this.c - (r8.size() * r3)) / 2;
        Iterator<com.yy.hiyo.channel.plugins.bocai.data.bean.c> r9 = r8.iterator();
    L10:
        if (r9.hasNext() == false) goto L12;
        com.yy.hiyo.channel.plugins.bocai.data.bean.c r5 = r9.next();
        c r6 = new c(this);
        r6.i(false);
        r6.h(r5, r2);
        r6.e().setTranslationX(r4);
        addView(r6.e());
        this.a.add(r6);
        r4 = r4 + r3;
        goto L10
    }
}
