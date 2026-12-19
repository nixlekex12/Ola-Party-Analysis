package com.yy.hiyo.channel.creator.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends RecyclerView.Adapter<a> {

    @NotNull
    private List<com.yy.hiyo.share.base.a> i;

    @Nullable
    private SharePlatformView.b j;

    public final class a extends RecyclerView.a0 implements View.OnClickListener {

        @NotNull
        private ImageView b;
        final /* synthetic */ b c;

        public a(@NotNull b r2, View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            this.c = r2;
            super(r3);
            View r4 = r3.findViewById(R.id.imageView);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.imageView)");
            this.b = (ImageView) r4;
            r3.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r4) {
            SharePlatformView.b r5 = this.c.s();
            if (r5 == null) goto L6;
            r5.a(getAdapterPosition(), (com.yy.hiyo.share.base.a) b.r(this.c).get(getAdapterPosition()));
            return;
        }

        @NotNull
        public final ImageView s() {
            return this.b;
        }
    }

    public b() {
        this.i = new ArrayList();
    }

    public static final /* synthetic */ List r(b r0) {
        return r0.i;
    }

    private final int t(com.yy.hiyo.share.base.a r2) {
        int r3 = r2.b();
        if (r3 != 1) goto L5;
        return R.drawable.ico_share_line_trans;
    L5:
        if (r3 != 2) goto L7;
        return R.drawable.ico_share_whatsapp_trans;
    L7:
        if (r3 != 3) goto L9;
        return R.drawable.ico_share_ins_trans;
    L9:
        if (r3 != 5) goto L11;
        return R.drawable.ico_share_facebook_trans;
    L11:
        if (r3 != 6) goto L13;
        return R.drawable.ico_share_messenger_trans;
    L13:
        if (r3 != 7) goto L15;
        return R.drawable.ico_share_snapchat_trans;
    L15:
        if (r3 != 9) goto L17;
        return R.drawable.ico_share_vk_trans;
    L17:
        if (r3 == 11) goto L19;
        return -1;
    L19:
        return R.drawable.ico_share_zalo_trans;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        u((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return v(r1, r2);
    }

    @Nullable
    public final SharePlatformView.b s() {
        return this.j;
    }

    public final void setData(@NotNull List<com.yy.hiyo.share.base.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        this.i = r2;
        notifyDataSetChanged();
    }

    public void u(@NotNull a r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        r2.s().setImageResource(t(this.i.get(r3)));
    }

    @NotNull
    public a v(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r6 = LayoutInflater.from(r4.getContext()).inflate(R.layout.layout_share_platform_item_view, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "from(parent.context).inf…rent, false\n            )");
        return new a(this, r6);
    }

    public final void w(@Nullable SharePlatformView.b r1) {
        this.j = r1;
    }
}
