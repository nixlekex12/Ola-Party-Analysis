package com.yy.hiyo.record.common.mtv.musiclib.widget;

import android.view.View;
import android.widget.ProgressBar;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.weight.image.RoundConerImageView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MusicLibMusicHolder extends BaseItemBinder.a<MusicInfo> {

    @NotNull
    public static final a l = null;

    @Nullable
    private final b b;
    private final int c;
    private final RoundConerImageView d;
    private final YYTextView f;
    private final YYTextView g;
    private final YYImageView h;
    private final ProgressBar i;
    private final YYImageView j;
    private final YYTextView k;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface MusicLibFromType {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void m(@NotNull MusicInfo r1);

        void n(@NotNull MusicInfo r1);
    }

    static {
        l = new a(null);
    }

    public MusicLibMusicHolder(@NotNull View r2, @Nullable b r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = r3;
        this.c = r4;
        this.d = (RoundConerImageView) r2.findViewById(R.id.song_cover);
        this.f = (YYTextView) r2.findViewById(R.id.tv_name);
        this.g = (YYTextView) r2.findViewById(R.id.tv_singer);
        this.h = (YYImageView) r2.findViewById(R.id.musicPlay);
        this.i = (ProgressBar) r2.findViewById(R.id.musicload);
        this.j = (YYImageView) r2.findViewById(R.id.iv_crown);
        this.k = (YYTextView) r2.findViewById(R.id.tv_ranking);
    }

    private static final void A(MusicLibMusicHolder r0, MusicInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        b r3 = r0.b;
        if (r3 == null) goto L6;
        r3.n(r1);
        return;
    }

    public static /* synthetic */ void v(MusicLibMusicHolder r0, MusicInfo r1, View r2) {
        z(r0, r1, r2);
    }

    public static /* synthetic */ void w(MusicLibMusicHolder r0, MusicInfo r1, View r2) {
        A(r0, r1, r2);
    }

    private static final void z(MusicLibMusicHolder r0, MusicInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        b r3 = r0.b;
        if (r3 == null) goto L6;
        r3.m(r1);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        x((MusicInfo) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((MusicInfo) r1);
    }

    public void x(@NotNull MusicInfo r6, @Nullable List<Object> r7) {
        Intrinsics.checkNotNullParameter(r6, "item");
        super.onPartialUpdate(r6, r7);
        m.l("MusicLibMusicHolder", "onPartialUpdate", new Object[0]);
        if (getData().getPlayState() != 3) goto L7;
        this.h.setImageLevel(0);
    L5:
        this.h.setVisibility(0);
        this.i.setVisibility(4);
        return;
    L7:
        if (getData().getPlayState() != 2) goto L10;
        this.h.setImageLevel(1);
        goto L5
    L10:
        if (getData().getPlayState() != 1) goto L14;
        this.h.setVisibility(4);
        this.i.setVisibility(0);
        return;
    }

    public void y(@NotNull final MusicInfo r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        g.R(this.d, r9.getCoverImageUrl() + x1.s(75), R.drawable.icon_song_cover_default);
        this.f.setText(r9.getSongName());
        this.g.setText(r9.getArtistName());
        if (r9.getPlayState() != 3) goto L7;
        this.h.setImageLevel(0);
    L5:
        this.h.setVisibility(0);
        this.i.setVisibility(4);
    L12:
        this.itemView.setOnClickListener(new d(this, r9));
        this.d.setOnClickListener(new e(this, r9));
        if (this.c == 102) goto L15;
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        return;
    L15:
        if (getAdapterPosition() > 2) goto L23;
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        int r10 = getAdapterPosition();
        if (r10 == 0) goto L21;
        if (r10 == 1) goto L20;
        this.k.setText("3");
        this.k.setBackgroundResource(R.drawable.musiclib_ranking_3);
        YYImageView r11 = this.j;
        int r0 = R.drawable.musiclib_ranking_crown_3;
    L22:
        r11.setImageResource(r0);
    L24:
        m.l("petMusicLibMusicHoldererte", "TYPE_RANKING==== " + getAdapterPosition(), new Object[0]);
        return;
    L20:
        this.k.setText("2");
        this.k.setBackgroundResource(R.drawable.musiclib_ranking_2);
        r11 = this.j;
        r0 = R.drawable.musiclib_ranking_crown_2;
        goto L22
    L21:
        this.k.setText("1");
        this.k.setBackgroundResource(R.drawable.musiclib_ranking_1);
        r11 = this.j;
        r0 = R.drawable.musiclib_ranking_crown_1;
        goto L22
    L23:
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        goto L24
    L7:
        if (r9.getPlayState() != 2) goto L10;
        this.h.setImageLevel(1);
        goto L5
    L10:
        if (r9.getPlayState() != 1) goto L12;
        this.h.setVisibility(4);
        this.i.setVisibility(0);
        goto L12
    }
}
