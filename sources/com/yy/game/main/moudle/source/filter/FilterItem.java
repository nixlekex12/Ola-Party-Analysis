package com.yy.game.main.moudle.source.filter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.main.moudle.source.SourceFilterType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class FilterItem extends YYLinearLayout {
    private RecycleImageView a;
    private RecycleImageView b;
    private TextView c;
    private boolean d;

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

    public FilterItem(@Nullable Context r1) {
        super(r1);
        this.d = true;
        r();
    }

    public FilterItem(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.d = true;
        r();
    }

    public FilterItem(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = true;
        r();
    }

    private final void r() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_game_source_filter_item, this, true);
        int r0 = w0.d(7.5f);
        setPadding(0, r0, 0, r0);
        View r1 = findViewById(R.id.dot);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.dot)");
        this.a = (RecycleImageView) r1;
        View r2 = findViewById(R.id.filter);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.filter)");
        this.b = (RecycleImageView) r2;
        View r3 = findViewById(R.id.source_type);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.source_type)");
        this.c = (TextView) r3;
        z();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final boolean s() {
        return this.d;
    }

    public final void setTypeText(@NotNull SourceFilterType r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        int r5 = a.a[r4.ordinal()];
        TextView r1 = null;
        if (r5 != 1) goto L5;
        TextView r6 = this.c;
        if (r6 != null) goto L22;
        Intrinsics.x("text");
    L23:
        int r7 = R.string.title_filter_size;
    L24:
        r1.setText(x0.k(r7));
        return;
    L22:
        r1 = r6;
        goto L23
    L5:
        if (r5 != 2) goto L7;
        TextView r8 = this.c;
        if (r8 != null) goto L17;
        Intrinsics.x("text");
    L18:
        r7 = R.string.title_filter_last_play;
        goto L24
    L17:
        r1 = r8;
        goto L18
    L7:
        if (r5 != 3) goto L26;
        TextView r9 = this.c;
        if (r9 != null) goto L12;
        Intrinsics.x("text");
    L13:
        r7 = R.string.title_filter_play_count;
        goto L24
    L12:
        r1 = r9;
        goto L13
    }

    public final void u(boolean r4) {
        this.d = r4;
        RecycleImageView r0 = this.a;
        RecycleImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("dot");
        r0 = null;
    L5:
        r0.setSelected(true);
        if (r4 == false) goto L12;
        RecycleImageView r5 = this.b;
        if (r5 != null) goto L10;
        Intrinsics.x("filter");
    L11:
        int r6 = R.drawable.filter_desc;
    L17:
        r1.setImageResource(r6);
        return;
    L10:
        r1 = r5;
        goto L11
    L12:
        RecycleImageView r7 = this.b;
        if (r7 != null) goto L15;
        Intrinsics.x("filter");
    L16:
        r6 = R.drawable.filter_asc;
        goto L17
    L15:
        r1 = r7;
        goto L16
    }

    public final void z() {
        RecycleImageView r0 = this.a;
        RecycleImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("dot");
        r0 = null;
    L5:
        r0.setSelected(false);
        RecycleImageView r2 = this.b;
        if (r2 != null) goto L8;
        Intrinsics.x("filter");
    L9:
        r1.setImageResource(R.drawable.filter_default);
        return;
    L8:
        r1 = r2;
        goto L9
    }
}
