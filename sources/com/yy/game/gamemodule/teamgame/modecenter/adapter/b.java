package com.yy.game.gamemodule.teamgame.modecenter.adapter;

import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.yy.base.ani.g;
import com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.d;
import com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.f;
import com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.j;
import com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b extends RecyclerView.Adapter<com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.b> {
    private List<com.yy.game.gamemodule.teamgame.modecenter.model.a> i;
    private c j;
    private View.OnClickListener k;
    private View.OnTouchListener l;

    class a implements View.OnClickListener {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (r3.getTag() != null) goto L5;
            return;
        L5:
            if ((r3.getTag() instanceof Integer) == false) goto L19;
            Integer r4 = (Integer) r3.getTag();
            if (r4.intValue() >= 0) goto L10;
            return;
        L10:
            if (r4.intValue() < b.r(this.a).size()) goto L13;
            return;
        L13:
            if (b.s(this.a) == null) goto L18;
            com.yy.game.gamemodule.teamgame.modecenter.model.a r5 = (com.yy.game.gamemodule.teamgame.modecenter.model.a) b.r(this.a).get(r4.intValue());
            b.s(this.a).R2(r5);
            return;
        L18:
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.modecenter.adapter.b$b, reason: collision with other inner class name */
    class ViewOnTouchListenerC0932b implements View.OnTouchListener {
        final /* synthetic */ b a;

        ViewOnTouchListenerC0932b(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r2, MotionEvent r3) {
            int r4 = r3.getAction();
            if (r4 != 0) goto L5;
            b.t(this.a, r2);
            return false;
        L5:
            if (r4 != 1) goto L7;
        L9:
            b.u(this.a, r2);
            return false;
        L7:
            if (r4 == 3) goto L9;
            return false;
        }
    }

    public interface c {
        void R2(com.yy.game.gamemodule.teamgame.modecenter.model.a r1);
    }

    public b() {
        this.i = new ArrayList();
        this.k = new a(this);
        this.l = new ViewOnTouchListenerC0932b(this);
    }

    private void B(int r1, View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        r2.setTag(Integer.valueOf(r1));
        r2.setOnClickListener(this.k);
    }

    private void C(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        r2.setOnTouchListener(this.l);
    }

    static /* synthetic */ List r(b r0) {
        return r0.i;
    }

    static /* synthetic */ c s(b r0) {
        return r0.j;
    }

    static /* synthetic */ void t(b r0, View r1) {
        r0.v(r1);
    }

    static /* synthetic */ void u(b r0, View r1) {
        r0.w(r1);
    }

    private void v(View r4) {
        r4.setPivotX(r4.getMeasuredWidth() / 2);
        r4.setPivotY(r4.getMeasuredHeight() / 2);
        ObjectAnimator r0 = g.b(r4, "scaleX", new float[]{1.0f, 0.9f});
        ObjectAnimator r5 = g.b(r4, "scaleY", new float[]{1.0f, 0.9f});
        r0.setDuration(60);
        r5.setDuration(60);
        r0.start();
        r5.start();
    }

    private void w(View r8) {
        r8.setPivotX(r8.getMeasuredWidth() / 2);
        r8.setPivotY(r8.getMeasuredHeight() / 2);
        float r0 = r8.getScaleX();
        float r2 = r8.getScaleY();
        ObjectAnimator r3 = g.b(r8, "scaleX", new float[]{r0, 1.0f});
        ObjectAnimator r9 = g.b(r8, "scaleY", new float[]{r2, 1.0f});
        r3.setDuration(100);
        r9.setDuration(100);
        r3.start();
        r9.start();
    }

    public void A(c r1) {
        this.j = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        if (r2 >= 0) goto L4;
        return -1;
    L4:
        if (r2 < this.i.size()) goto L6;
        return -1;
    L6:
        return this.i.get(r2).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        y((com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return z(r1, r2);
    }

    public void setData(List<com.yy.game.gamemodule.teamgame.modecenter.model.a> r2) {
        this.i.clear();
        if (r2 == null) goto L5;
        this.i.addAll(r2);
    L5:
        notifyDataSetChanged();
    }

    public void x(RecyclerView r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.setLayoutManager(new FlexboxLayoutManager(r3.getContext()));
        r3.setAdapter(this);
    }

    public void y(@NonNull com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.b r3, int r4) {
        if (r4 >= 0) goto L4;
        return;
    L4:
        if (r4 >= this.i.size()) goto L16;
        com.yy.game.gamemodule.teamgame.modecenter.model.a r0 = this.i.get(r4);
        r3.s(r0);
        int r1 = r0.a();
        View r5 = r3.u();
        if (r1 != 1) goto L9;
    L12:
        B(r4, r5);
        C(r5);
        return;
    L9:
        if (r1 == 2) goto L12;
        if (r1 == 3) goto L12;
        return;
    }

    @NonNull
    public com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.b z(@NonNull ViewGroup r2, int r3) {
        if (r3 != 0) goto L6;
        return k.w(r2);
    L6:
        if (r3 != 1) goto L10;
        return f.z(r2);
    L10:
        if (r3 != 2) goto L14;
        return j.z(r2);
    L14:
        if (r3 != 3) goto L18;
        return d.w(r2);
    L18:
        return k.w(r2);
    }
}
