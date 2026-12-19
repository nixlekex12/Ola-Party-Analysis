package com.yy.hiyo.ktvtool.list.musiclibrary.singers;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.ktvtool.base.bean.g;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class b extends RecyclerView.Adapter<RecyclerView.a0> {
    private Context i;
    private List<g> j;
    private com.yy.hiyo.ktvtool.list.musiclibrary.singers.a k;
    private int l;

    class a implements View.OnClickListener {
        final /* synthetic */ int a;
        final /* synthetic */ b b;

        a(b r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (b.r(this.b) == null) goto L6;
            b.r(this.b).b(((g) b.s(this.b).get(this.a)).b(), b.t(this.b));
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.musiclibrary.singers.b$b, reason: collision with other inner class name */
    static class C1989b extends RecyclerView.a0 {
        private YYTextView b;
        private YYImageView c;

        public C1989b(View r2) {
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.tv_title);
            this.c = (YYImageView) r2.findViewById(R.id.iv_hot);
        }

        static /* synthetic */ YYImageView s(C1989b r0) {
            return r0.c;
        }

        static /* synthetic */ YYTextView t(C1989b r0) {
            return r0.b;
        }
    }

    static class c extends RecyclerView.a0 {
        private CircleImageView b;
        private YYTextView c;
        private View d;
        private View f;

        public c(View r2) {
            super(r2);
            this.f = r2;
            this.b = (CircleImageView) r2.findViewById(R.id.iv_avatar);
            this.c = (YYTextView) r2.findViewById(R.id.tv_name);
            this.d = r2.findViewById(R.id.view_bottom);
        }

        static /* synthetic */ YYTextView s(c r0) {
            return r0.c;
        }

        static /* synthetic */ CircleImageView t(c r0) {
            return r0.b;
        }

        static /* synthetic */ View u(c r0) {
            return r0.f;
        }

        static /* synthetic */ View v(c r0) {
            return r0.d;
        }
    }

    public b(Context r1, List<g> r2, int r3) {
        this.i = r1;
        this.j = r2;
        this.l = r3;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.list.musiclibrary.singers.a r(b r0) {
        return r0.k;
    }

    static /* synthetic */ List s(b r0) {
        return r0.j;
    }

    static /* synthetic */ int t(b r0) {
        return r0.l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        if (this.j.get(r2).c() != 0) goto L5;
        return 0;
    L5:
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.a0 r7, int r8) {
        if (getItemViewType(r8) != 0) goto L10;
        C1989b r9 = (C1989b) r7;
        if (r8 == 0) goto L7;
    L9:
        C1989b.s(r9).setVisibility(8);
        C1989b.t(r9).setVisibility(0);
        C1989b.t(r9).setText(this.j.get(r8).a());
        return;
    L7:
        if (this.l != 1) goto L9;
        C1989b.s(r9).setVisibility(0);
        C1989b.t(r9).setVisibility(8);
        return;
    L10:
        c r10 = (c) r7;
        c.s(r10).setText(this.j.get(r8).b().singer_name);
        com.yy.base.imageloader.g.K(c.t(r10), this.j.get(r8).b().avatar_url + x1.s(75), R.drawable.ktv_singer_default_avatar);
        c.u(r10).setOnClickListener(new a(this, r8));
        int r0 = this.j.size() - 1;
        View r11 = c.v(r10);
        if (r8 != r0) goto L13;
        r11.setVisibility(0);
        return;
    L13:
        r11.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r4, int r5) {
        if (r5 != 0) goto L7;
        return new C1989b(LayoutInflater.from(this.i).inflate(R.layout.item_singers_header_channel, r4, false));
    L7:
        return new c(LayoutInflater.from(this.i).inflate(R.layout.item_singers_normal_channel, r4, false));
    }

    public void u(com.yy.hiyo.ktvtool.list.musiclibrary.singers.a r1) {
        this.k = r1;
    }
}
