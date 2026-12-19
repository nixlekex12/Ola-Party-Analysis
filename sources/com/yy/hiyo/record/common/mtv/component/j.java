package com.yy.hiyo.record.common.mtv.component;

import android.view.View;
import android.widget.ProgressBar;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.weight.image.RoundConerImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class j extends BaseItemBinder.a<MusicInfo> {

    @Nullable
    private final a b;
    private final RoundConerImageView c;
    private final YYTextView d;
    private final YYTextView f;
    private final YYImageView g;
    private final ProgressBar h;
    private final YYTextView i;

    public interface a {
        void m(@NotNull MusicInfo r1);

        void n(@NotNull MusicInfo r1);
    }

    public j(@NotNull View r2, @Nullable a r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = r3;
        this.c = (RoundConerImageView) r2.findViewById(R.id.song_cover);
        this.d = (YYTextView) r2.findViewById(R.id.tv_name);
        this.f = (YYTextView) r2.findViewById(R.id.tv_singer);
        this.g = (YYImageView) r2.findViewById(R.id.musicPlay);
        this.h = (ProgressBar) r2.findViewById(R.id.musicload);
        this.i = (YYTextView) r2.findViewById(R.id.tv_hotflag);
    }

    private static final void A(j r0, MusicInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        a r3 = r0.b;
        if (r3 == null) goto L6;
        r3.n(r1);
        return;
    }

    public static /* synthetic */ void v(j r0, MusicInfo r1, View r2) {
        z(r0, r1, r2);
    }

    public static /* synthetic */ void w(j r0, MusicInfo r1, View r2) {
        A(r0, r1, r2);
    }

    private static final void z(j r0, MusicInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        a r3 = r0.b;
        if (r3 == null) goto L5;
        r3.m(r1);
    L5:
        com.yy.hiyo.videorecord.utils.a r4 = com.yy.hiyo.videorecord.utils.a.a;
        String r5 = r1.getSongId();
        if (r5 != null) goto L8;
        r5 = "";
    L8:
        r4.m(r5, "1");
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
        com.yy.base.logger.m.l("MusicHolder", "onPartialUpdate", new Object[0]);
        if (getData().getPlayState() != 3) goto L7;
        this.g.setImageLevel(0);
    L5:
        this.g.setVisibility(0);
        this.h.setVisibility(4);
        return;
    L7:
        if (getData().getPlayState() != 2) goto L10;
        this.g.setImageLevel(1);
        goto L5
    L10:
        if (getData().getPlayState() != 1) goto L14;
        this.g.setVisibility(4);
        this.h.setVisibility(0);
        return;
    }

    public void y(@NotNull final MusicInfo r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        com.yy.base.imageloader.g.R(this.c, r8.getCoverImageUrl() + x1.s(75), R.drawable.icon_song_cover_default);
        this.d.setText(r8.getSongName());
        this.f.setText(r8.getArtistName());
        if (r8.getPlayState() != 3) goto L7;
        this.g.setImageLevel(0);
    L5:
        this.g.setVisibility(0);
        this.h.setVisibility(4);
    L12:
        this.itemView.setOnClickListener(new h(this, r8));
        this.c.setOnClickListener(new i(this, r8));
        if (getAdapterPosition() >= 3) goto L15;
        this.i.setVisibility(0);
        return;
    L15:
        this.i.setVisibility(8);
        return;
    L7:
        if (r8.getPlayState() != 2) goto L10;
        this.g.setImageLevel(1);
        goto L5
    L10:
        if (r8.getPlayState() != 1) goto L12;
        this.g.setVisibility(4);
        this.h.setVisibility(0);
        goto L12
    }
}
