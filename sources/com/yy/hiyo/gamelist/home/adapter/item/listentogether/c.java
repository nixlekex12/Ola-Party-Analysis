package com.yy.hiyo.gamelist.home.adapter.item.listentogether;

import android.graphics.Bitmap;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.p;
import com.yy.base.utils.x0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.weight.image.RoundConerImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends com.yy.hiyo.gamelist.home.adapter.item.listentogether.a {

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final YYConstraintLayout j;

    @NotNull
    private final RoundConerImageView k;

    public static final class a implements g.d {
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
            c.J(this.a).setImageBitmap(com.yy.base.utils.e.a(r3, 51));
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

    public c(@NotNull View r2, @NotNull Function1<? super ListenTogetherItemData, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "onClickAction");
        super(r2, r3);
        View r4 = r2.findViewById(R.id.tv_song_name);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_song_name)");
        this.h = (YYTextView) r4;
        View r5 = r2.findViewById(R.id.tv_listen_count);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_listen_count)");
        this.i = (YYTextView) r5;
        View r6 = r2.findViewById(R.id.bg_channel);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.bg_channel)");
        this.j = (YYConstraintLayout) r6;
        View r7 = r2.findViewById(R.id.iv_cover);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.iv_cover)");
        this.k = (RoundConerImageView) r7;
    }

    public static final /* synthetic */ RoundConerImageView J(c r0) {
        return r0.k;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        K((ListenTogetherItemData) r1);
    }

    protected void K(@NotNull ListenTogetherItemData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.A(r5);
        this.h.setText(r5.getSongName());
        this.i.setText(r5.getPlayNum() + ' ' + x0.k(R.string.item_listen_together_listening));
        com.yy.weight.extensions.k.Q(this.h);
        this.j.setBackground(p.c(8, i.e(r5.getCoverColor())));
        g.H(com.yy.base.g.b, r5.getAvatar(), new a(this));
    }
}
