package com.yy.im.ui.adapter;

import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.toast.h;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.im.module.room.game.e;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b extends RecyclerView.Adapter<C2638b> {
    private List<GameInfo> i;
    private long j;
    private boolean k;
    protected int l;
    private int m;
    protected Pair<Integer, Integer> n;
    private com.yy.im.interfaces.a o;
    private HashMap<String, Boolean> p;
    private HashMap<String, Boolean> q;

    class a implements View.OnClickListener {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ C2638b b;
        final /* synthetic */ int c;
        final /* synthetic */ b d;

        /* JADX INFO: renamed from: com.yy.im.ui.adapter.b$a$a, reason: collision with other inner class name */
        class RunnableC2637a implements Runnable {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            RunnableC2637a(a r1, View r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.setEnabled(true);
            }
        }

        a(b r1, GameInfo r2, C2638b r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r7) {
            e.a.e(this.a.gid, C2638b.v(this.b));
            if (this.d.F() == true) goto L5;
            return;
        L5:
            GameInfo r0 = (GameInfo) b.r(this.d).get(((Integer) r7.getTag()).intValue());
            if (r0 != null) goto L8;
            return;
        L8:
            int r1 = 1;
            m.l("ImDrawerGameListAdapter", "on pk click! gameId=%s", new Object[]{r0.getGid()});
            if (r0.isBetaTest() == false) goto L12;
            h.c(x0.k(R.string.tips_beta_test_game), 1);
        L20:
            if (b.s(this.d, r0.getGid()) == false) goto L23;
            return;
        L23:
            if (b.t(this.d, r0.getGid()) == false) goto L25;
            return;
        L25:
            r7.setEnabled(false);
            r7.postDelayed(new RunnableC2637a(this, r7), 1000);
            if (b.u(this.d) == null) goto L36;
            if (b.v(this.d) == false) goto L30;
            int r8 = this.c;
            int r3 = (r8 / 4) + 1;
            r1 = 1 + (r8 % 4);
        L34:
            b.u(this.d).N(r0, r3, r1, 2);
            goto L36
        L30:
            int r9 = this.c;
            r3 = (r9 / 2) + 1;
            if ((r9 % 2) == 0) goto L34;
            r1 = 2;
        L36:
            if (b.v(this.d) == true) goto L43;
            com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "sliding_game_invite_click").p("gid", r0.getGid());
            if (b.w(this.d) == false) goto L40;
            String r2 = "2";
        L41:
            i.O(r10.p("more_show_type", r2));
            return;
        L40:
            r2 = "1";
            goto L41
        L43:
            return;
        L12:
            if (r0.isFull() == false) goto L17;
            int r11 = R.string.tips_game_full;
        L14:
            h.c(x0.k(r11), 1);
            return;
        L17:
            if (r0.isFixing() == false) goto L20;
            r11 = R.string.game_maintening;
            goto L14
        }
    }

    /* JADX INFO: renamed from: com.yy.im.ui.adapter.b$b, reason: collision with other inner class name */
    public class C2638b extends BaseItemBinder.ViewHolder<GameInfo> {
        private final View b;
        public View c;
        public RecycleImageView d;
        public YYTextView f;
        public YYTextView g;
        private ProgressBar h;
        private GameDownloadingView i;
        private View j;
        private View k;
        private View l;
        final /* synthetic */ b m;

        C2638b(@NonNull b r4, View r5) {
            this.m = r4;
            super(r5);
            this.b = r5.findViewById(R.id.frameView);
            this.c = r5.findViewById(R.id.rlyt_game_icon);
            this.d = (RecycleImageView) r5.findViewById(R.id.rciv_icon);
            this.f = (YYTextView) r5.findViewById(R.id.tv_game_name);
            this.g = (YYTextView) r5.findViewById(R.id.tv_game_status);
            this.h = (ProgressBar) r5.findViewById(R.id.loading_pb);
            this.i = (GameDownloadingView) r5.findViewById(R.id.game_download_view);
            if (b.v(r4) == true) goto L5;
            this.j = r5.findViewById(R.id.view_top_space);
            this.k = r5.findViewById(R.id.view_left_space);
            this.l = r5.findViewById(R.id.view_right_space);
        L5:
            this.h.setIndeterminateDrawable(x0.e(R.drawable.im_send_game_invite_loading_pb));
            if (r4.C() == false) goto L8;
            int r6 = w0.d(42.0f);
            this.i.setMarkBackground(-1291845632);
            this.i.setType(2);
            this.i.setProgressBarWidth(r6);
            this.i.setDefaultProgressBarWidth(r6);
            this.i.setDefaultLightWidth(r6);
            this.i.setProgressShow(false);
            return;
        L8:
            int r7 = w0.d(75.0f);
            this.i.setProgressTextSize(10.0f);
            this.i.setProgressSizeTextSize(10.0f);
            this.i.setType(2);
            this.i.setProgressBarWidth(r7);
            this.i.setDefaultProgressBarWidth(r7);
            this.i.setMarkBackground(-1291845632);
            this.i.setSimpleProgressSize(true);
            this.i.setDefaultLightWidth(w0.d(195.0f));
        }

        static /* synthetic */ View s(C2638b r0) {
            return r0.k;
        }

        static /* synthetic */ View t(C2638b r0) {
            return r0.l;
        }

        static /* synthetic */ View u(C2638b r0) {
            return r0.j;
        }

        static /* synthetic */ View v(C2638b r0) {
            return r0.b;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public void onViewHide() {
            super.onViewHide();
            e.a.e(getData().getGid(), this.b);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public void onViewShow() {
            super.onViewShow();
            e.a.d(getData().getGid(), this.b, this.c);
        }

        public void w(GameInfo r1, boolean r2) {
            this.i.setGameInfo(r1);
        }

        public void x(GameInfo r4, boolean r5) {
            int r1 = 8;
            if (r4.isFixing() == false) goto L7;
            this.g.setVisibility(0);
            YYTextView r6 = this.g;
            int r0 = R.string.maintaining;
        L5:
            r6.setText(x0.k(r0));
        L10:
            ProgressBar r7 = this.h;
            if (r5 == false) goto L13;
            r1 = 0;
        L13:
            r7.setVisibility(r1);
            return;
        L7:
            if (r4.isFull() == false) goto L9;
            this.g.setVisibility(0);
            r6 = this.g;
            r0 = R.string.btn_full;
            goto L5
        L9:
            this.g.setVisibility(8);
            goto L10
        }
    }

    public b(List<GameInfo> r2) {
        this(r2, 0);
    }

    public b(List<GameInfo> r4, int r5) {
        this.i = new ArrayList(0);
        this.l = A();
        this.m = 0;
        this.n = new Pair(Integer.valueOf(w0.d(100.0f)), Integer.valueOf(w0.d(80.0f)));
        this.p = new HashMap();
        this.q = new HashMap();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.isEmpty() == true) goto L10;
        this.i.addAll(r4);
        this.m = r5;
        return;
    }

    private boolean B(String r2) {
        if (this.p.containsKey(r2) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.p.get(r2).booleanValue() == false) goto L7;
        return true;
    }

    private boolean D() {
        if (this.m == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private boolean E(String r2) {
        if (this.q.containsKey(r2) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.q.get(r2).booleanValue() == false) goto L7;
        return true;
    }

    static /* synthetic */ List r(b r0) {
        return r0.i;
    }

    static /* synthetic */ boolean s(b r0, String r1) {
        return r0.B(r1);
    }

    static /* synthetic */ boolean t(b r0, String r1) {
        return r0.E(r1);
    }

    static /* synthetic */ com.yy.im.interfaces.a u(b r0) {
        return r0.o;
    }

    static /* synthetic */ boolean v(b r0) {
        return r0.D();
    }

    static /* synthetic */ boolean w(b r0) {
        return r0.k;
    }

    private int z(String r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.i.size()) goto L13;
        if (this.i.get(r0) == null) goto L12;
        if (TextUtils.isEmpty(this.i.get(r0).getGid()) == true) goto L12;
        if (this.i.get(r0).getGid().equals(r3) == false) goto L12;
        return r0;
    L12:
        r0 = r0 + 1;
        goto L4
    L13:
        return -1;
    }

    protected int A() {
        return R.layout.item_drawer_game_list;
    }

    protected boolean C() {
        return false;
    }

    protected boolean F() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.j) <= 1000) goto L6;
        this.j = r0;
        return true;
    L6:
        return false;
    }

    public void G(@NonNull C2638b r7, int r8) {
        GameInfo r0 = this.i.get(r8);
        if (r0 != null) goto L5;
        return;
    L5:
        r7.setData(r0);
        if (D() == false) goto L8;
    L23:
        g.Q(r7.d, r0.getImIconUrl() + x1.v(((Integer) this.n.first).intValue(), ((Integer) this.n.second).intValue(), true));
        r7.f.setText(r0.getGname());
        r7.x(r0, E(r0.getGid()));
        r7.w(r0, B(r0.getGid()));
        r7.c.setTag(Integer.valueOf(r8));
        r7.c.setOnClickListener(new a(this, r0, r7, r8));
        return;
    L8:
        if (C2638b.s(r7) == null) goto L23;
        if (C2638b.t(r7) == null) goto L23;
        if (C2638b.u(r7) == null) goto L23;
        if (r8 == 0) goto L18;
        if (r8 == 1) goto L18;
        C2638b.u(r7).setVisibility(8);
    L20:
        if ((r8 % 2) != 0) goto L22;
        C2638b.s(r7).setVisibility(0);
        C2638b.t(r7).setVisibility(8);
        goto L23
    L22:
        C2638b.s(r7).setVisibility(8);
        C2638b.t(r7).setVisibility(0);
    L18:
        C2638b.u(r7).setVisibility(0);
        goto L20
    }

    @NonNull
    public C2638b H(@NonNull ViewGroup r3, int r4) {
        return new C2638b(this, LayoutInflater.from(r3.getContext()).inflate(this.l, r3, false));
    }

    public void I(@NonNull C2638b r1) {
        super.onViewAttachedToWindow(r1);
        r1.onViewAttach();
    }

    public void J(@NonNull C2638b r1) {
        super.onViewDetachedFromWindow(r1);
        r1.onViewDetach();
    }

    public void K(com.yy.im.interfaces.a r1) {
        this.o = r1;
    }

    public void L(String r3, boolean r4) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        int r0 = z(r3);
        if (r0 != (-1)) goto L8;
        return;
    L8:
        this.q.put(r3, Boolean.valueOf(r4));
        notifyItemChanged(r0, 1);
    }

    public void M(GameInfo r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4.getGid()) == true) goto L12;
        int r0 = z(r4.getGid());
        if (r0 != (-1)) goto L9;
        return;
    L9:
        this.p.put(r4.getGid(), Boolean.TRUE);
        notifyItemChanged(r0, 1);
        return;
    }

    public void N(List<GameInfo> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L9;
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<GameInfo> r0 = this.i;
        if (r0 != null) goto L6;
        return 10;
    L6:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        G((C2638b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return H(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewAttachedToWindow(@NonNull RecyclerView.a0 r1) {
        I((C2638b) r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewDetachedFromWindow(@NonNull RecyclerView.a0 r1) {
        J((C2638b) r1);
    }

    public void x(BasicGameInfo r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4.getGid()) == true) goto L12;
        int r0 = z(r4.getGid());
        if (r0 != (-1)) goto L9;
        return;
    L9:
        this.p.put(r4.getGid(), Boolean.FALSE);
        notifyItemChanged(r0, 1);
        return;
    }

    public void y(GameInfo r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4.getGid()) == true) goto L12;
        int r0 = z(r4.getGid());
        if (r0 != (-1)) goto L9;
        return;
    L9:
        this.p.put(r4.getGid(), Boolean.FALSE);
        notifyItemChanged(r0, 1);
        return;
    }
}
