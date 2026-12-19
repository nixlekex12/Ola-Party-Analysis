package com.yy.hiyo.record.common.mtv.lyric.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.hiyo.record.data.LyricClipInfo;
import com.yy.hiyo.record.data.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ClipLyricView extends YYFrameLayout {
    private float a;
    private float b;
    private float c;
    private NestedScrollView d;
    private ClipHandleView f;
    private ClipHandleView g;
    private CheckBox h;
    private RecyclerView i;
    private d j;
    private Context k;

    class a implements e {
        final /* synthetic */ ClipLyricView a;

        a(ClipLyricView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.record.common.mtv.lyric.widget.ClipLyricView.e
        public void a(float r1) {
            ClipLyricView.gc(this.a);
        }

        @Override // com.yy.hiyo.record.common.mtv.lyric.widget.ClipLyricView.e
        public void b(float r3) {
            ClipLyricView.hc(this.a, true);
            ClipLyricView.jc(this.a).notifyDataSetChanged();
            if (ClipLyricView.lc(this.a).isChecked() == false) goto L5;
            ClipLyricView.lc(this.a).setChecked(false);
        L5:
            HashMap r4 = new HashMap(1);
            r4.put("function_id", "MTV_part_crop_line_click");
            r4.put("Drag_line_type", "1");
            com.yy.hiyo.videorecord.utils.a.a.c(r4);
        }
    }

    class b implements e {
        final /* synthetic */ ClipLyricView a;

        b(ClipLyricView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.record.common.mtv.lyric.widget.ClipLyricView.e
        public void a(float r1) {
            ClipLyricView.gc(this.a);
        }

        @Override // com.yy.hiyo.record.common.mtv.lyric.widget.ClipLyricView.e
        public void b(float r3) {
            ClipLyricView.hc(this.a, false);
            ClipLyricView.jc(this.a).notifyDataSetChanged();
            if (ClipLyricView.lc(this.a).isChecked() == false) goto L5;
            ClipLyricView.lc(this.a).setChecked(false);
        L5:
            HashMap r4 = new HashMap(1);
            r4.put("function_id", "MTV_part_crop_line_click");
            r4.put("Drag_line_type", "2");
            com.yy.hiyo.videorecord.utils.a.a.c(r4);
        }
    }

    class c implements CompoundButton.OnCheckedChangeListener {
        final /* synthetic */ ClipLyricView a;

        c(ClipLyricView r1) {
            this.a = r1;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton r3, boolean r4) {
            if (r4 == false) goto L10;
            List r5 = d.r(ClipLyricView.jc(this.a));
            if (r5 != null) goto L6;
            return;
        L6:
            if (r5.size() == 0) goto L12;
            ClipLyricView.qc(this.a).hc((r5.size() * ClipLyricView.mc(this.a)) + ClipLyricView.pc(this.a));
            ClipLyricView.qc(this.a).lc(ClipLyricView.uc(this.a) + ClipLyricView.pc(this.a), (r5.size() * ClipLyricView.mc(this.a)) + ClipLyricView.pc(this.a));
            ClipLyricView.wc(this.a).hc(ClipLyricView.pc(this.a));
            ClipLyricView.wc(this.a).lc(ClipLyricView.pc(this.a), ClipLyricView.qc(this.a).getCurrentTranY() - ClipLyricView.mc(this.a));
            ClipLyricView.gc(this.a);
            return;
        L12:
            return;
        }
    }

    private static class d extends RecyclerView.Adapter<a> {
        private List<g> i;
        private List<Integer> j;
        private Context k;

        public class a extends RecyclerView.a0 {
            public TextView b;
            final /* synthetic */ d c;

            public a(d r1, View r2) {
                this.c = r1;
                super(r2);
                this.b = (TextView) r2.findViewById(R.id.textview);
            }
        }

        public d(Context r1, List<g> r2) {
            this.i = r2;
            this.k = r1;
        }

        static /* synthetic */ List r(d r0) {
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
            s((a) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
            return t(r1, r2);
        }

        public void s(@NonNull a r3, int r4) {
            r3.b.setText(this.i.get(r4).b());
            List<Integer> r0 = this.j;
            if (r0 != null) goto L5;
        L7:
            TextView r5 = r3.b;
            String r6 = "#7FFFFFFF";
        L8:
            r5.setTextColor(i.e(r6));
            return;
        L5:
            if (r0.contains(Integer.valueOf(r4)) == false) goto L7;
            r5 = r3.b;
            r6 = "#FFB802";
            goto L8
        }

        @NonNull
        public a t(@NonNull ViewGroup r3, int r4) {
            return new a(this, LayoutInflater.from(this.k).inflate(R.layout.item_lyric_view, r3, false));
        }

        public void u(List<Integer> r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.size() != 0) goto L7;
            return;
        L7:
            if (r4.size() != this.i.size()) goto L10;
            this.j = r4;
            notifyDataSetChanged();
            return;
        L10:
            List<Integer> r0 = this.j;
            if (r0 != null) goto L13;
        L14:
            List<Integer> r1 = this.j;
            if (r1 != null) goto L18;
            this.j = r4;
            notifyDataSetChanged();
            return;
        L18:
            if (r1.get(0) != r4.get(0)) goto L20;
            List<Integer> r2 = this.j;
            if (r2.get(r2.size() - 1) != r4.get(r4.size() - 1)) goto L29;
            return;
        L29:
            if (this.j.size() <= r4.size()) goto L31;
            int r3 = r4.get(r4.size() - 1).intValue() + 1;
        L22:
            int r5 = this.j.size();
            int r6 = r4.size();
        L25:
            this.j = r4;
            notifyItemRangeChanged(r3, r5 - r6);
            return;
        L31:
            List<Integer> r7 = this.j;
            r3 = r7.get(r7.size() - 1).intValue() + 1;
        L24:
            r5 = r4.size();
            r6 = this.j.size();
            goto L25
        L20:
            if (this.j.size() <= r4.size()) goto L23;
            r3 = this.j.get(0).intValue();
            goto L22
        L23:
            r3 = r4.get(0).intValue();
            goto L24
        L13:
            if (r0.size() != r4.size()) goto L14;
        }
    }

    public interface e {
        void a(float r1);

        void b(float r1);
    }

    public ClipLyricView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ClipLyricView(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.k = r1;
        Ac(r1);
    }

    private void Ac(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.view_clip_lyric, this);
        this.d = (NestedScrollView) findViewById(R.id.clip_scrollview);
        this.i = (RecyclerView) findViewById(R.id.clip_lyric_list);
        this.f = (ClipHandleView) findViewById(R.id.clip_handle_start);
        this.g = (ClipHandleView) findViewById(R.id.clip_handle_end);
        this.h = (CheckBox) findViewById(R.id.clip_sing_all_check);
        this.a = a1.f().b(30);
        this.b = a1.f().b(30);
        this.c = a1.f().b(20);
        this.i.setNestedScrollingEnabled(false);
        this.i.setLayoutManager(new LinearLayoutManager(r3));
        this.f.setHandleMoveListener(new a(this));
        this.g.setHandleMoveListener(new b(this));
        this.h.setOnCheckedChangeListener(new c(this));
    }

    private void Bc(boolean r7) {
        if (r7 == false) goto L5;
        float r8 = this.f.getCurrentTranY();
        float r2 = this.c;
        float r3 = this.b;
        float r9 = (((int) (((double) ((r8 - r2) / r3)) + 0.5d)) * r3) + r2;
        this.f.jc(r9);
        this.g.lc(r9 + this.b, (this.j.getItemCount() * this.b) + this.a);
        return;
    L5:
        float r10 = this.g.getCurrentTranY();
        float r4 = this.c;
        float r5 = this.b;
        float r11 = (((int) (((double) ((r10 - r4) / r5)) + 0.5d)) * r5) + r4;
        this.g.jc(r11);
        this.f.lc(this.c, r11 - this.b);
    }

    private void Ec() {
        float r0 = this.f.getCurrentTranY();
        int r1 = (int) (((double) ((this.g.getCurrentTranY() - r0) / this.b)) + 0.5d);
        m.l("ClipLyricView", "updateSelectedLyricItems lines: %s", new Object[]{Integer.valueOf(r1)});
        if (r1 <= 0) goto L11;
        int r2 = (int) (((double) ((r0 - a1.f().b(20)) / this.b)) + 0.5d);
        ArrayList r3 = new ArrayList();
        int r4 = r2;
    L6:
        if (r4 >= (r2 + r1)) goto L8;
        r3.add(Integer.valueOf(r4));
        r4 = r4 + 1;
        goto L6
    L8:
        this.j.u(r3);
        return;
    }

    static /* synthetic */ void gc(ClipLyricView r0) {
        r0.Ec();
    }

    static /* synthetic */ void hc(ClipLyricView r0, boolean r1) {
        r0.Bc(r1);
    }

    static /* synthetic */ d jc(ClipLyricView r0) {
        return r0.j;
    }

    static /* synthetic */ CheckBox lc(ClipLyricView r0) {
        return r0.h;
    }

    static /* synthetic */ float mc(ClipLyricView r0) {
        return r0.b;
    }

    static /* synthetic */ float pc(ClipLyricView r0) {
        return r0.c;
    }

    static /* synthetic */ ClipHandleView qc(ClipLyricView r0) {
        return r0.g;
    }

    static /* synthetic */ float uc(ClipLyricView r0) {
        return r0.a;
    }

    static /* synthetic */ ClipHandleView wc(ClipLyricView r0) {
        return r0.f;
    }

    public void Cc(List<g> r4, int r5, int r6) {
        d r0 = new d(this.k, r4);
        this.j = r0;
        this.i.setAdapter(r0);
        int r7 = (r6 - r5) + 1;
        m.l("ClipLyricView", "startLine： " + r5 + "  lines: " + r7, new Object[0]);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.size() < r7) goto L9;
        this.g.hc(((r7 + r5) * this.b) + this.c);
        ClipHandleView r8 = this.g;
        float r9 = r5;
        float r1 = this.b;
        r8.lc(((r9 * r1) + this.c) + r1, (r4.size() * this.b) + this.c);
        this.f.hc((r9 * this.b) + this.c);
        this.f.lc(this.c, this.g.getCurrentTranY() - this.b);
        Ec();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setLyricData(List<g> r4) {
        d r0 = new d(this.k, r4);
        this.j = r0;
        this.i.setAdapter(r0);
        if (r4 != null) goto L5;
    L7:
        this.g.setVisibility(8);
        this.f.setVisibility(8);
        return;
    L5:
        if (r4.size() < 4) goto L7;
        this.g.hc((this.b * 4.0f) + this.c);
        this.g.lc(this.a + this.c, (r4.size() * this.b) + this.c);
        this.f.hc(this.c);
        this.f.lc(this.c, this.g.getCurrentTranY() - this.b);
        Ec();
    }

    public LyricClipInfo xc(long r12) {
        m.l("ClipLyricView", "musicTotalTime: %d", new Object[]{Long.valueOf(r12)});
        LyricClipInfo r1 = new LyricClipInfo();
        float r4 = this.f.getCurrentTranY();
        int r5 = (int) (((double) ((this.g.getCurrentTranY() - r4) / this.b)) + 0.5d);
        if (r5 <= 0) goto L13;
        int r6 = (int) (((double) ((r4 - a1.f().b(20)) / this.b)) + 0.5d);
        List r7 = d.r(this.j);
        if (r7 == null) goto L13;
        int r8 = r5 + r6;
        if (r7.size() < r8) goto L13;
        r1.startTime = ((g) r7.get(r6)).c();
        if (r7.size() != r8) goto L11;
        long r13 = r12 * 1000;
    L12:
        r1.clipTotalTime = r13 - r1.startTime;
        r1.startLine = r6;
        r1.endLine = r8 - 1;
        m.l("ClipLyricView", "clip info " + r1.toString(), new Object[0]);
        goto L13
    L11:
        r13 = ((g) r7.get(r8)).c();
    L13:
        return r1;
    }
}
