package com.yy.hiyo.record.common.mtv.lyric.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.hiyo.record.data.g;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class MTVLyricView extends YYFrameLayout {
    private Context a;
    private RecyclerView b;
    private a c;
    private SmoothScrollLinearLayoutManager d;
    private int f;

    private static class a extends RecyclerView.Adapter<C2257a> {
        private List<g> i;
        private Context j;
        private int k;

        /* JADX INFO: renamed from: com.yy.hiyo.record.common.mtv.lyric.widget.MTVLyricView$a$a, reason: collision with other inner class name */
        class C2257a extends RecyclerView.a0 {
            TextView b;
            final /* synthetic */ a c;

            C2257a(a r1, View r2) {
                this.c = r1;
                super(r2);
                this.b = (TextView) r2.findViewById(R.id.lyric_view);
            }
        }

        a(Context r1, List<g> r2) {
            this.i = r2;
            this.j = r1;
        }

        static /* synthetic */ List r(a r0) {
            return r0.i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<g> r0 = this.i;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
            s((C2257a) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
            return t(r1, r2);
        }

        public void s(@NonNull C2257a r4, int r5) {
            r4.b.setText(this.i.get(r5).b());
            int r0 = this.k;
            if (r0 == (-1)) goto L6;
            if (r0 != r5) goto L6;
            TextView r6 = r4.b;
            int r7 = i.e("#FFBE02");
        L7:
            r6.setTextColor(r7);
            return;
        L6:
            r6 = r4.b;
            r7 = i.e("#ffffff");
            goto L7
        }

        @NonNull
        public C2257a t(@NonNull ViewGroup r3, int r4) {
            return new C2257a(this, LayoutInflater.from(this.j).inflate(R.layout.item_mtv_lyric_view, r3, false));
        }

        void u(int r2) {
            if (r2 != 0) goto L5;
            this.k = r2;
            notifyDataSetChanged();
            return;
        L5:
            int r0 = this.k;
            if (r0 == r2) goto L9;
            this.k = r2;
            notifyItemChanged(r0);
            notifyItemChanged(this.k);
            return;
        }
    }

    public MTVLyricView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MTVLyricView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        jc(r1);
    }

    public static /* synthetic */ boolean gc(View r0, MotionEvent r1) {
        return lc(r0, r1);
    }

    private int hc(long r9) {
        a r0 = this.c;
        if (r0 != null) goto L5;
    L19:
        return 0;
    L5:
        if (a.r(r0) == null) goto L19;
        if (a.r(this.c).size() == 0) goto L19;
        List r1 = a.r(this.c);
        int r2 = r1.size();
        int r3 = 0;
    L10:
        if (r3 > r2) goto L19;
        int r4 = (r3 + r2) / 2;
        if (r9 < ((g) r1.get(r4)).c()) goto L13;
        r3 = r4 + 1;
        if (r3 >= r1.size()) goto L18;
        if (r9 >= ((g) r1.get(r3)).c()) goto L10;
    L18:
        return r4;
    L13:
        r2 = r4 - 1;
        goto L10
    }

    private void jc(Context r3) {
        this.a = r3;
        LayoutInflater.from(r3).inflate(R.layout.view_mtv_lyric, this);
        this.b = (RecyclerView) findViewById(R.id.lyric_recyclerview);
        SmoothScrollLinearLayoutManager r0 = new SmoothScrollLinearLayoutManager(r3);
        this.d = r0;
        this.b.setLayoutManager(r0);
    }

    private static /* synthetic */ boolean lc(View r0, MotionEvent r1) {
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void mc() {
        this.f = 2;
        a r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (a.r(r0) == null) goto L12;
        int r1 = a.r(this.c).size();
        int r2 = this.f;
        if (r1 <= r2) goto L13;
        this.d.scrollToPositionWithOffset(r2 - 1, 0);
        this.b.setOnTouchListener(new com.yy.hiyo.record.common.mtv.lyric.widget.a());
        this.c.u(this.f);
        return;
    L13:
        return;
    }

    public void pc(List<g> r7, String r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.size() == 0) goto L9;
        g r0 = new g(0, r8);
        g r9 = new g(0, "");
        g r1 = new g(2147483647L, "");
        r7.add(0, r0);
        r7.add(1, r9);
        r7.add(r1);
        a r10 = new a(this.a, r7);
        this.c = r10;
        this.b.setAdapter(r10);
        return;
    }

    public void qc(long r3) {
        a r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (a.r(r0) != null) goto L7;
        return;
    L7:
        if (a.r(this.c).size() == 0) goto L23;
        int r4 = hc(r3);
        if (this.f < r4) goto L12;
        return;
    L12:
        this.f = r4;
        this.c.u(r4);
        if (r4 != 0) goto L15;
    L18:
        this.b.smoothScrollToPosition(r4);
        return;
    L15:
        if (r4 == (a.r(this.c).size() - 1)) goto L18;
        this.d.scrollToPositionWithOffset(r4, a1.f().b(30));
        return;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void stop() {
        this.f = 0;
        a r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (a.r(r0) == null) goto L12;
        int r1 = a.r(this.c).size();
        int r2 = this.f;
        if (r1 <= r2) goto L13;
        this.b.smoothScrollToPosition(r2);
        this.b.setOnTouchListener(null);
        this.c.u(this.f);
        return;
    L13:
        return;
    }
}
