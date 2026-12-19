package com.yy.hiyo.module.handlefileIntent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class a extends RecyclerView.Adapter {
    private ArrayList<o> i;
    private LayoutInflater j;
    private b k;

    /* JADX INFO: renamed from: com.yy.hiyo.module.handlefileIntent.a$a, reason: collision with other inner class name */
    private class C2115a extends RecyclerView.a0 {
        private YYTextView b;
        private CircleImageView c;
        final /* synthetic */ a d;

        /* JADX INFO: renamed from: com.yy.hiyo.module.handlefileIntent.a$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC2116a implements View.OnClickListener {
            final /* synthetic */ o a;
            final /* synthetic */ C2115a b;

            ViewOnClickListenerC2116a(C2115a r1, o r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r2) {
                a.r(this.b.d).a(this.a);
            }
        }

        C2115a(a r1, View r2) {
            this.d = r1;
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.tv_name);
            this.c = (CircleImageView) r2.findViewById(R.id.iv_avatar);
        }

        void s(o r3) {
            this.b.setText(r3.d());
            com.yy.base.imageloader.g.Q(this.c, r3.b());
            this.itemView.setOnClickListener(new ViewOnClickListenerC2116a(this, r3));
        }
    }

    public interface b {
        void a(o r1);
    }

    public a(LayoutInflater r1, ArrayList<o> r2) {
        this.i = r2;
        this.j = r1;
    }

    static /* synthetic */ b r(a r0) {
        return r0.k;
    }

    private o s(int r2) {
        return this.i.get(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 r2, int r3) {
        o r4 = s(r3);
        if ((r2 instanceof C2115a) == false) goto L7;
        ((C2115a) r2).s(r4);
        return;
    L7:
        throw new IllegalStateException("Illegal state Exception onBindviewHolder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup r4, int r5) {
        return new C2115a(this, this.j.inflate(R.layout.handle_image_friends_list_item, r4, false));
    }

    public void t(b r1) {
        this.k = r1;
    }
}
