package com.yy.hiyo.wallet.redpacket.room.presenter.result.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import java.util.List;
import net.ihago.money.api.redpacket.WinnerInfo;

/* JADX INFO: loaded from: classes9.dex */
public class e extends RecyclerView.Adapter<b> {
    private com.yy.hiyo.wallet.redpacket.room.presenter.result.ui.a i;
    Context j;
    List<WinnerInfo> k;

    class a implements View.OnClickListener {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
        }
    }

    protected class b extends RecyclerView.a0 {
        public View b;
        public YYTextView c;
        public HeadFrameImageView d;
        public YYTextView f;
        public YYTextView g;
        final /* synthetic */ e h;

        public b(e r1, View r2) {
            this.h = r1;
            super(r2);
            this.b = r2;
            this.c = (YYTextView) r2.findViewById(R.id.tv_nickname);
            this.d = (HeadFrameImageView) r2.findViewById(R.id.img_avtor);
            this.f = (YYTextView) r2.findViewById(R.id.tv_time);
            this.g = (YYTextView) r2.findViewById(R.id.tv_diamond_count);
        }
    }

    public e(Context r1, List<WinnerInfo> r2, com.yy.hiyo.wallet.redpacket.room.presenter.result.ui.a r3) {
        this.j = r1;
        this.k = r2;
        this.i = r3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        r((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NonNull b r6, int r7) {
        WinnerInfo r8 = this.k.get(r7);
        if (r8 != null) goto L5;
        return;
    L5:
        r6.c.setText(r8.nick);
        r6.g.setText(String.valueOf(r8.diamonds));
        long r0 = r8.timestamp.longValue() * 1000;
        m.o();
        if (r0 > 0) goto L8;
        r0 = System.currentTimeMillis();
    L8:
        r6.f.setText(com.yy.base.utils.d.a.a(r0, "MMdd HHmmss"));
        g.R(r6.d.getCircleImageView(), r8.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(1));
        r6.b.setOnClickListener(new a(this));
    }

    @NonNull
    public b s(@NonNull ViewGroup r4, int r5) {
        return new b(this, LayoutInflater.from(this.j).inflate(R.layout.item_redpackagelist, r4, false));
    }
}
