package com.yy.hiyo.user.profile.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.weight.image.RoundConerImageView;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b extends RecyclerView.Adapter<C2397b> {
    public List<String> i;
    private c j;

    class a implements View.OnClickListener {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (b.r(this.a) == null) goto L6;
            b.r(this.a).a(r3, ((Integer) r3.getTag()).intValue());
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.adapter.b$b, reason: collision with other inner class name */
    class C2397b extends RecyclerView.a0 {
        public YYRelativeLayout b;
        public RoundConerImageView c;
        final /* synthetic */ b d;

        C2397b(b r1, View r2) {
            this.d = r1;
            super(r2);
            this.c = (RoundConerImageView) r2.findViewById(R.id.rviv_photo);
            this.b = (YYRelativeLayout) r2.findViewById(R.id.rlyt_no_photo);
        }
    }

    public interface c {
        void a(View r1, int r2);
    }

    public b(List<String> r1) {
        this.i = r1;
    }

    static /* synthetic */ c r(b r0) {
        return r0.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> r0 = this.i;
        if (r0 != null) goto L6;
        return 1;
    L6:
        if (r0.isEmpty() == false) goto L9;
        return 1;
    L9:
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        s((C2397b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void s(@NonNull C2397b r4, int r5) {
        List<String> r0 = this.i;
        if (r0 != null) goto L5;
    L8:
        r4.b.setVisibility(0);
        r4.c.setVisibility(8);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r4.c.setVisibility(0);
        r4.b.setVisibility(8);
        com.yy.base.imageloader.g.R(r4.c, this.i.get(r5), R.drawable.icon_default_photo);
        r4.c.setTag(Integer.valueOf(r5));
        r4.c.setOnClickListener(new a(this));
    }

    @NonNull
    public C2397b t(@NonNull ViewGroup r4, int r5) {
        return new C2397b(this, LayoutInflater.from(r4.getContext()).inflate(R.layout.item_instagram_photo, r4, false));
    }

    public void u(c r1) {
        this.j = r1;
    }
}
