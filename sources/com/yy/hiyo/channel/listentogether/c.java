package com.yy.hiyo.channel.listentogether;

import android.graphics.Bitmap;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.base.imageloader.k;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.p;
import com.yy.base.utils.x0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.SongChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends RecyclerView.a0 {

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.f b;

    @NotNull
    private final String[] c;

    @Nullable
    private Function1<? super Integer, Unit> d;

    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            this.a.v().g.setImageBitmap(com.yy.base.utils.e.a(r3, 51));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public c(@NotNull com.yy.hiyo.channel.base.databinding.f r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        super(r5.b());
        this.b = r5;
        this.c = new String[]{"#38D08D", "#42BCFF", "#9586FF", "#FF85A5", "#FFB717"};
        this.itemView.setOnClickListener(new b(this));
    }

    public static /* synthetic */ void s(c r0, View r1) {
        t(r0, r1);
    }

    private static final void t(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<? super Integer, Unit> r3 = r1.d;
        if (r3 == null) goto L8;
        int r4 = r1.getAdapterPosition();
        if (r4 == (-1)) goto L9;
        r3.invoke(Integer.valueOf(r4));
        return;
    L9:
        return;
    }

    public final void u(int r4, @NotNull SongChannel r5) {
        Intrinsics.checkNotNullParameter(r5, "channel");
        this.b.i.setText(r5.song);
        this.b.h.setText(r5.player_num + ' ' + x0.k(R.string.item_listen_together_listening));
        YYTextView r0 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvSongName");
        com.yy.weight.extensions.k.Q(r0);
        this.b.b.setBackground(p.c(8, i.e(this.c[r4 % 5])));
        com.yy.base.imageloader.g.H(com.yy.base.g.b, r5.owner_avatar, new a(this));
    }

    @NotNull
    public final com.yy.hiyo.channel.base.databinding.f v() {
        return this.b;
    }

    public final void w(@Nullable Function1<? super Integer, Unit> r1) {
        this.d = r1;
    }
}
