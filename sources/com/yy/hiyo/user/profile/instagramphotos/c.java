package com.yy.hiyo.user.profile.instagramphotos;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.weight.image.RoundConerImageView;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c extends RecyclerView.Adapter<b> {
    private List<String> i;
    private InterfaceC2408c j;

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (c.r(this.a) == null) goto L6;
            c.r(this.a).a(r3, ((Integer) r3.getTag()).intValue());
            return;
        }
    }

    class b extends RecyclerView.a0 {
        public RoundConerImageView b;
        final /* synthetic */ c c;

        b(c r1, View r2) {
            this.c = r1;
            super(r2);
            this.b = (RoundConerImageView) r2.findViewById(R.id.rviv_photo);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.instagramphotos.c$c, reason: collision with other inner class name */
    public interface InterfaceC2408c {
        void a(View r1, int r2);
    }

    public c(List<String> r1) {
        this.i = r1;
    }

    static /* synthetic */ InterfaceC2408c r(c r0) {
        return r0.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> r0 = this.i;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        s((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void s(@NonNull b r4, int r5) {
        g.R(r4.b, this.i.get(r5), R.drawable.icon_default_photo);
        r4.b.setTag(Integer.valueOf(r5));
        r4.b.setOnClickListener(new a(this));
    }

    @NonNull
    public b t(@NonNull ViewGroup r4, int r5) {
        return new b(this, LayoutInflater.from(r4.getContext()).inflate(R.layout.view_ins_photos_item, r4, false));
    }

    public void u(InterfaceC2408c r1) {
        this.j = r1;
    }
}
