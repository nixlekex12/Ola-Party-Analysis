package com.yy.hiyo.ktvtool.list.songlist;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class f extends YYConstraintLayout implements com.yy.hiyo.ktvtool.list.songlist.b, View.OnClickListener, com.yy.hiyo.ktvtool.list.songlist.holder.b {
    private l d;
    private e0 f;
    private YYTextView g;
    private YYTextView h;
    private ConstraintLayout i;
    private CommonStatusLayout j;
    private com.yy.hiyo.ktvtool.base.common.b k;
    private com.yy.framework.core.ui.dialog.frame.h l;
    private RecyclerView m;
    private me.drakeet.multitype.f n;
    private List<KTVRoomSongInfo> o;
    private androidx.recyclerview.widget.l p;
    private com.yy.hiyo.ktvtool.list.songlist.a q;

    class a implements View.OnClickListener {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
        }
    }

    class b extends RecyclerView.q {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView r1, int r2) {
            super.onScrollStateChanged(r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView r1, int r2, int r3) {
            super.onScrolled(r1, r2, r3);
            f.t3(this.a, r1);
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ com.yy.hiyo.ktvtool.list.songlist.holder.e a;
        final /* synthetic */ f b;

        c(f r1, com.yy.hiyo.ktvtool.list.songlist.holder.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            this.a.v().A();
        }
    }

    class d implements Runnable {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.u3(this.a).scrollToPosition(0);
        }
    }

    class e implements h0 {
        final /* synthetic */ KTVRoomSongInfo a;
        final /* synthetic */ f b;

        e(f r1, KTVRoomSongInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            if (f.v3(this.b) == null) goto L6;
            f.v3(this.b).a();
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            f.w3(this.b).Z5(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.songlist.f$f, reason: collision with other inner class name */
    class DialogInterfaceOnCancelListenerC1995f implements DialogInterface.OnCancelListener {
        final /* synthetic */ f a;

        DialogInterfaceOnCancelListenerC1995f(f r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            if (f.v3(this.a) == null) goto L6;
            f.v3(this.a).a();
            return;
        }
    }

    class g extends androidx.recyclerview.widget.l.h {
        private RecyclerView.a0 c;
        private a d;
        final /* synthetic */ h e;
        final /* synthetic */ f f;

        class a {
            final String a;
            final String b;
            final /* synthetic */ g c;

            a(g r1, String r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }
        }

        g(f r1, int r2, int r3, h r4) {
            this.f = r1;
            this.e = r4;
            super(r2, r3);
        }

        private void c() {
            RecyclerView.a0 r0 = this.c;
            if ((r0 instanceof com.yy.hiyo.ktvtool.list.songlist.holder.e) == false) goto L5;
            ((com.yy.hiyo.ktvtool.list.songlist.holder.e) r0).z(false);
        L5:
            a r1 = this.d;
            if (r1 == null) goto L8;
            this.e.a(r1.a, r1.b);
        L8:
            this.c = null;
            this.d = null;
        }

        private void d(RecyclerView.a0 r3) {
            if ((r3 instanceof com.yy.hiyo.ktvtool.list.songlist.holder.e) == true) goto L5;
            return;
        L5:
            if (r3 == f.u3(this.f).findViewHolderForAdapterPosition(0)) goto L9;
            com.yy.hiyo.ktvtool.list.songlist.holder.e r4 = (com.yy.hiyo.ktvtool.list.songlist.holder.e) r3;
            this.c = r4;
            r4.z(true);
            return;
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean canDropOver(@NonNull @NotNull RecyclerView r4, @NonNull @NotNull RecyclerView.a0 r5, @NonNull @NotNull RecyclerView.a0 r6) {
            int r0 = r5.getAdapterPosition();
            int r1 = r6.getAdapterPosition();
            if (r0 == 0) goto L12;
            if (r1 != 0) goto L6;
            return false;
        L6:
            if (r0 != (f.z3(this.f).size() - 1)) goto L8;
            return false;
        L8:
            if (r1 != (f.z3(this.f).size() - 1)) goto L11;
            return false;
        L11:
            return super.canDropOver(r4, r5, r6);
        L12:
            return false;
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean onMove(@NonNull @NotNull RecyclerView r4, @NonNull @NotNull RecyclerView.a0 r5, @NonNull @NotNull RecyclerView.a0 r6) {
            this.d = null;
            this.c = null;
            if (f.y3(this.f) == null) goto L23;
            int r7 = r5.getAdapterPosition();
            int r8 = r6.getAdapterPosition();
            int r1 = f.z3(this.f).size();
            if (r1 <= r7) goto L23;
            if (r1 <= r8) goto L23;
            int r0 = r8 - 1;
            if (r0 < 0) goto L12;
            if (r7 == 0) goto L12;
            this.c = r5;
        L12:
            int r9 = r7;
            if (r7 >= r8) goto L16;
        L14:
            if (r9 >= r8) goto L18;
            int r2 = r9 + 1;
            Collections.swap(f.z3(this.f), r9, r2);
            r9 = r2;
        L18:
            f.y3(this.f).notifyItemMoved(r7, r8);
            if (r0 < 0) goto L26;
            this.d = new a(this, ((KTVRoomSongInfo) f.z3(this.f).get(r0)).getSongId(), ((KTVRoomSongInfo) f.z3(this.f).get(r8)).getSongId());
            return true;
        L26:
            return true;
        L16:
            if (r9 <= r8) goto L18;
            Collections.swap(f.z3(this.f), r9, r9 - 1);
            r9 = r9 - 1;
        L23:
            return false;
        }

        @Override // androidx.recyclerview.widget.l.e
        public void onSelectedChanged(@Nullable @org.jetbrains.annotations.Nullable RecyclerView.a0 r1, int r2) {
            if (r1 == null) goto L4;
            d(r1);
        L5:
            super.onSelectedChanged(r1, r2);
            return;
        L4:
            c();
            goto L5
        }

        @Override // androidx.recyclerview.widget.l.e
        public void onSwiped(@NonNull @NotNull RecyclerView.a0 r1, int r2) {
        }
    }

    private interface h {
        void a(String r1, String r2);
    }

    private f(Context r2) {
        this(r2, null);
    }

    private f(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    private f(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.o = new ArrayList();
        this.p = null;
    }

    public f(@NonNull e0 r2, @NonNull com.yy.hiyo.ktvtool.base.common.b r3) {
        if (r2 == null) goto L4;
        Context r0 = r2.getContext();
    L5:
        this(r0);
        this.f = r2;
        this.k = r3;
        this.l = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        B3();
        return;
    L4:
        r0 = com.yy.base.g.b;
        goto L5
    }

    private void B3() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_ktv_song_list_channel, this);
        this.g = (YYTextView) r0.findViewById(R.id.tv_title);
        this.h = (YYTextView) r0.findViewById(R.id.tv_outside);
        this.m = (RecyclerView) r0.findViewById(R.id.rv_list);
        this.i = (ConstraintLayout) r0.findViewById(R.id.cl_btn_choose_song);
        this.j = (CommonStatusLayout) r0.findViewById(R.id.csl_status);
        this.g.setVisibility(4);
        this.j.showLoading();
        this.j.showNoData(R.drawable.icon_default_no_data, null, getNoDataExtendView());
        this.h.setOnClickListener(this);
        this.i.setOnClickListener(this);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f(this.o);
        this.n = r1;
        r1.v(KTVRoomSongInfo.class).c(new me.drakeet.multitype.d[]{com.yy.hiyo.ktvtool.list.songlist.holder.e.p.a(this, this.k), com.yy.hiyo.ktvtool.list.songlist.holder.a.b.a()}).a(new com.yy.hiyo.ktvtool.list.songlist.d());
        this.m.setLayoutManager(new LinearLayoutManager(getContext()));
        this.m.setAdapter(this.n);
        setOnClickListener(new a(this));
        this.m.addOnScrollListener(new b(this));
    }

    private void C3(h r4) {
        androidx.recyclerview.widget.l r5 = new androidx.recyclerview.widget.l(new g(this, 3, 0, r4));
        this.p = r5;
        r5.d(this.m);
    }

    private static /* synthetic */ int D3(int r0, KTVRoomSongInfo r1) {
        if (r1.isEmpty() == false) goto L6;
        return 1;
    L6:
        return 0;
    }

    private /* synthetic */ void H3(String r2, String r3) {
        com.yy.hiyo.ktvtool.list.songlist.a r0 = this.q;
        if (r0 == null) goto L6;
        r0.Qc(r2, r3);
        return;
    }

    private void J3(RecyclerView r3) {
        if (r3.getChildCount() > 0) goto L5;
        return;
    L5:
        if (((LinearLayoutManager) r3.getLayoutManager()).findFirstVisibleItemPosition() == 0) goto L7;
        return;
    L7:
        if ((r3.findViewHolderForAdapterPosition(0) instanceof com.yy.hiyo.ktvtool.list.songlist.holder.e) == false) goto L15;
        com.yy.hiyo.ktvtool.list.songlist.holder.e r4 = (com.yy.hiyo.ktvtool.list.songlist.holder.e) r3.findViewHolderForAdapterPosition(0);
        if (r4 != null) goto L11;
        return;
    L11:
        i.l(r4.v(), "playing_wave.svga", new c(this, r4));
        return;
    }

    private YYLinearLayout getNoDataExtendView() {
        YYLinearLayout r0 = new YYLinearLayout(getContext());
        r0.setOrientation(1);
        r0.setGravity(1);
        YYTextView r1 = new YYTextView(getContext());
        r1.setIncludeFontPadding(false);
        r1.setGravity(17);
        r1.setTextSize(2, 17.0f);
        r1.setTextColor(x0.b(R.color.color_0b0505));
        r1.setText(x0.k(R.string.short_tips_no_song));
        YYTextView r4 = new YYTextView(getContext());
        r4.setIncludeFontPadding(false);
        r4.setTextSize(2, 15.0f);
        r4.setTextColor(x0.b(R.color.color_999999));
        r4.setText(x0.k(R.string.tips_request_song_first));
        r0.addView(r1);
        r0.addView(r4);
        LinearLayout.LayoutParams r2 = (LinearLayout.LayoutParams) r4.getLayoutParams();
        if (r2 == null) goto L5;
        r2.topMargin = w0.d(9.0f);
    L5:
        return r0;
    }

    public static /* synthetic */ void r3(f r0, String r1, String r2) {
        r0.H3(r1, r2);
    }

    public static /* synthetic */ int s3(int r0, KTVRoomSongInfo r1) {
        return D3(r0, r1);
    }

    private void setData(List<KTVRoomSongInfo> r3) {
        androidx.recyclerview.widget.h.c(new com.yy.hiyo.ktvtool.list.songlist.c(this.o, r3), true).c(this.n);
        this.o.clear();
        this.o.addAll(r3);
    }

    static /* synthetic */ void t3(f r0, RecyclerView r1) {
        r0.J3(r1);
    }

    static /* synthetic */ RecyclerView u3(f r0) {
        return r0.m;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h v3(f r0) {
        return r0.l;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.list.songlist.a w3(f r0) {
        return r0.q;
    }

    static /* synthetic */ me.drakeet.multitype.f y3(f r0) {
        return r0.n;
    }

    static /* synthetic */ List z3(f r0) {
        return r0.o;
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.b
    public void F4() {
        this.n.notifyDataSetChanged();
    }

    public void K3(int r4) {
        if (r4 != 0) goto L4;
        this.g.setVisibility(4);
        return;
    L4:
        this.g.setText(String.format(x0.k(R.string.short_tips_song_list), new Object[]{String.valueOf(r4)}));
        this.g.setVisibility(0);
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.holder.b
    public void b1(KTVRoomSongInfo r9) {
        f0 r7 = new f0(x0.k(R.string.tips_delete_song), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new e(this, r9));
        r7.c(new DialogInterfaceOnCancelListenerC1995f(this));
        this.l.x(r7);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.b
    public void hide() {
        e0 r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.hc() == false) goto L9;
        this.f.lc();
        this.q.stop();
        u.X(new d(this), 300);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.b
    public void ja(@NonNull List<KTVRoomSongInfo> r5) {
        if (r.f(r5) == true) goto L5;
        this.j.hideNoData();
    L6:
        this.j.hideLoading();
        K3(r5.size());
        if (r5.size() <= 0) goto L9;
        r5.add(new KTVRoomSongInfo.b().v(true).o());
    L9:
        setData(r5);
        return;
    L5:
        this.j.showNoData(R.drawable.icon_default_no_data, null, getNoDataExtendView());
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.cl_btn_choose_song) goto L6;
        this.q.ud();
        com.yy.hiyo.ktvtool.report.a.F("3");
        return;
    L6:
        if (r3.getId() != R.id.tv_outside) goto L10;
        hide();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.holder.b
    public void s2(KTVRoomSongInfo r2) {
        this.q.k5(r2);
        com.yy.hiyo.ktvtool.report.a.V();
    }

    /* JADX INFO: renamed from: setPresenter, reason: avoid collision after fix types in other method */
    public void setPresenter2(com.yy.hiyo.ktvtool.list.songlist.a r2) {
        this.q = r2;
        if (r2.lb() == false) goto L5;
        C3(new com.yy.hiyo.ktvtool.list.songlist.e(this));
        return;
    L5:
        androidx.recyclerview.widget.l r3 = this.p;
        if (r3 == null) goto L10;
        r3.d(null);
        return;
    }

    @Override // com.yy.appbase.basecontract.b
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.ktvtool.list.songlist.a r1) {
        setPresenter2(r1);
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.b
    public void show() {
        e0 r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.hc() == true) goto L12;
        this.q.start();
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(12);
        if (this.d != null) goto L9;
        this.d = new l(getContext());
    L9:
        l r2 = this.d;
        r2.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.d;
        r3.setHideAnim(r3.createBottomHideAnimation());
        this.d.setContent(this, r1);
        this.f.xc(this.d, true);
        com.yy.hiyo.ktvtool.report.a.B("9");
        return;
    }
}
