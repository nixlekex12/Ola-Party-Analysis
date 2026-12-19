package com.yy.hiyo.record.common.music;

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
public final class m extends BaseItemBinder.a<MusicInfo> {

    @Nullable
    private final a b;
    private final RoundConerImageView c;
    private final YYTextView d;
    private final YYTextView f;
    private final YYTextView g;
    private final YYImageView h;
    private final ProgressBar i;

    public interface a {
        void H1(@NotNull MusicInfo r1);

        void m(@NotNull MusicInfo r1);
    }

    public m(@NotNull View r2, @Nullable a r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = r3;
        this.c = (RoundConerImageView) r2.findViewById(R.id.song_cover);
        this.d = (YYTextView) r2.findViewById(R.id.tv_use);
        this.f = (YYTextView) r2.findViewById(R.id.tv_name);
        this.g = (YYTextView) r2.findViewById(R.id.tv_singer);
        this.h = (YYImageView) r2.findViewById(R.id.musicPlay);
        this.i = (ProgressBar) r2.findViewById(R.id.musicload);
    }

    private static final void A(m r0, MusicInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        a r3 = r0.b;
        if (r3 == null) goto L6;
        r3.H1(r1);
        return;
    }

    public static /* synthetic */ void v(m r0, MusicInfo r1, View r2) {
        A(r0, r1, r2);
    }

    public static /* synthetic */ void w(m r0, MusicInfo r1, View r2) {
        z(r0, r1, r2);
    }

    private static final void z(m r0, MusicInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        a r3 = r0.b;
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
        com.yy.base.logger.m.l("MusicHolder", "onPartialUpdate", new Object[0]);
        if (getData().isRequested() == false) goto L5;
        this.d.setVisibility(0);
    L7:
        if (getData().getPlayState() != 3) goto L11;
        this.h.setImageLevel(0);
    L9:
        this.h.setVisibility(0);
        this.i.setVisibility(4);
        return;
    L11:
        if (getData().getPlayState() != 2) goto L14;
        this.h.setImageLevel(1);
        goto L9
    L14:
        if (getData().getPlayState() != 1) goto L18;
        this.h.setVisibility(4);
        this.i.setVisibility(0);
        return;
    L18:
        return;
    L5:
        this.d.setVisibility(4);
        goto L7
    }

    public void y(@NotNull final MusicInfo r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        com.yy.base.imageloader.g.R(this.c, r8.getCoverImageUrl() + x1.s(75), R.drawable.icon_song_cover_default);
        this.f.setText(r8.getSongName());
        this.g.setText(r8.getArtistName());
        if (r8.isRequested() == false) goto L5;
        this.d.setVisibility(0);
    L7:
        if (r8.getPlayState() != 3) goto L11;
        this.h.setImageLevel(0);
    L9:
        this.h.setVisibility(0);
        this.i.setVisibility(4);
    L16:
        this.itemView.setOnClickListener(new k(this, r8));
        this.d.setOnClickListener(new l(this, r8));
        return;
    L11:
        if (r8.getPlayState() != 2) goto L14;
        this.h.setImageLevel(1);
        goto L9
    L14:
        if (r8.getPlayState() != 1) goto L16;
        this.h.setVisibility(4);
        this.i.setVisibility(0);
        goto L16
    L5:
        this.d.setVisibility(4);
        goto L7
    }
}
