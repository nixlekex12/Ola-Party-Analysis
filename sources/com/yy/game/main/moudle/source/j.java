package com.yy.game.main.moudle.source;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends RecyclerView.a0 {

    @NotNull
    private final RoundImageView b;

    @NotNull
    private final TextView c;

    @NotNull
    private final TextView d;

    @NotNull
    private final YYTextView f;

    @Nullable
    private GameSourceInfo g;

    @Nullable
    private SourceFilterType h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SourceFilterType.values().length];
            r0[SourceFilterType.SIZE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[SourceFilterType.LAST_PLAY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[SourceFilterType.PLAY_COUNT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public j(@Nullable final r r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4);
        View r0 = r4.findViewById(R.id.game_icon);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.game_icon)");
        this.b = (RoundImageView) r0;
        View r1 = r4.findViewById(R.id.game_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.game_name)");
        this.c = (TextView) r1;
        View r2 = r4.findViewById(R.id.source_des);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.source_des)");
        this.d = (TextView) r2;
        View r5 = r4.findViewById(R.id.remove_tv);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.remove_tv)");
        YYTextView r6 = (YYTextView) r5;
        this.f = r6;
        this.i = new com.yy.base.event.kvo.helper.a(this);
        r4.setOnClickListener(new h(this, r3));
        r6.setOnClickListener(new i(this, r3));
    }

    public static /* synthetic */ void s(j r0, r r1, View r2) {
        u(r0, r1, r2);
    }

    public static /* synthetic */ void t(j r0, r r1, View r2) {
        v(r0, r1, r2);
    }

    private static final void u(j r0, r r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        GameSourceInfo r3 = r0.g;
        if (r3 == null) goto L7;
        if (r1 == null) goto L8;
        r1.eA(r3);
        return;
    L8:
        return;
    }

    private static final void v(j r0, r r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        GameSourceInfo r3 = r0.g;
        if (r3 == null) goto L7;
        if (r1 == null) goto L8;
        r1.uq(r3);
        return;
    L8:
        return;
    }

    @KvoMethodAnnotation(name = "playCount", sourceClass = GameSourceInfo.class, thread = 1)
    public final void onUpdateCount(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        GameSourceInfo r0 = this.g;
        if (r0 == null) goto L13;
        SourceFilterType r1 = this.h;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1 == SourceFilterType.PLAY_COUNT) goto L10;
        return;
    L10:
        if (Intrinsics.c(((GameSourceInfo) r5.t()).getGid(), r0.getGid()) == false) goto L15;
        this.d.setText(x0.l(R.string.title_source_play_count, new Object[]{Integer.valueOf(r0.getPlayCount())}));
        return;
    L15:
        return;
    }

    public final void w(@NotNull SourceFilterType r6, @NotNull GameSourceInfo r7) {
        Intrinsics.checkNotNullParameter(r6, "type");
        Intrinsics.checkNotNullParameter(r7, "info");
        if (r6 != SourceFilterType.PLAY_COUNT) goto L8;
        GameSourceInfo r0 = this.g;
        if (r0 == null) goto L7;
        if (r7 == r0) goto L8;
    L7:
        this.i.d(r7);
    L8:
        this.h = r6;
        this.g = r7;
        com.yy.base.imageloader.g.Q(this.b, r7.getIconUrl());
        this.c.setText(r7.getName());
        int r8 = a.a[r6.ordinal()];
        if (r8 != 1) goto L11;
        TextView r9 = this.d;
        String r10 = x0.l(R.string.title_source_size, new Object[]{Double.valueOf(r7.getFileSize())});
    L18:
        r9.setText(r10);
        return;
    L11:
        if (r8 != 2) goto L13;
        r9 = this.d;
        r10 = x0.l(R.string.title_source_last_play, new Object[]{r7.getPlayTime()});
        goto L18
    L13:
        if (r8 != 3) goto L20;
        r9 = this.d;
        r10 = x0.l(R.string.title_source_play_count, new Object[]{Integer.valueOf(r7.getPlayCount())});
        goto L18
    }
}
