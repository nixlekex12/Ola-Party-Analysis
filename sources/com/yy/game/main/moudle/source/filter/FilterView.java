package com.yy.game.main.moudle.source.filter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.game.main.moudle.source.SourceFilterType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FilterView extends YYLinearLayout {
    private FilterItem a;
    private FilterItem b;
    private FilterItem c;

    @Nullable
    private b d;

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

    public FilterView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        z();
    }

    public FilterView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        z();
    }

    public static /* synthetic */ void r(FilterView r0, SourceFilterType r1, FilterItem r2, View r3) {
        u(r0, r1, r2, r3);
    }

    private final FilterItem s(final SourceFilterType r3) {
        final FilterItem r0 = new FilterItem(getContext());
        r0.setTypeText(r3);
        addView(r0);
        r0.setOnClickListener(new com.yy.game.main.moudle.source.filter.a(this, r3, r0));
        return r0;
    }

    private static final void u(FilterView r0, SourceFilterType r1, FilterItem r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$type");
        Intrinsics.checkNotNullParameter(r2, "$item");
        b r4 = r0.d;
        if (r4 == null) goto L6;
        r4.ez(r1, r2.s());
        return;
    }

    private final void z() {
        setBackgroundResource(R.drawable.bg_ffffffff_round_3dp);
        setMinimumWidth(w0.d(180.0f));
        int r0 = w0.d(7.5f);
        setPadding(0, r0, 0, r0);
        setOrientation(1);
        this.a = s(SourceFilterType.SIZE);
        this.b = s(SourceFilterType.PLAY_COUNT);
        this.c = s(SourceFilterType.LAST_PLAY);
    }

    public final void A(@NotNull SourceFilterType r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r6, "type");
        FilterItem r0 = this.a;
        FilterItem r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("sizeFilter");
        r0 = null;
    L5:
        r0.z();
        FilterItem r1 = this.c;
        if (r1 != null) goto L8;
        Intrinsics.x("timeFilter");
        r1 = null;
    L8:
        r1.z();
        FilterItem r3 = this.b;
        if (r3 != null) goto L11;
        Intrinsics.x("countFilter");
        r3 = null;
    L11:
        r3.z();
        int r8 = a.a[r6.ordinal()];
        if (r8 != 1) goto L14;
        FilterItem r9 = this.a;
        if (r9 != null) goto L27;
        Intrinsics.x("sizeFilter");
    L28:
        r2.u(r7);
        return;
    L27:
        r2 = r9;
        goto L28
    L14:
        if (r8 != 2) goto L16;
        r9 = this.c;
        if (r9 != null) goto L27;
        Intrinsics.x("timeFilter");
        goto L28
    L16:
        if (r8 != 3) goto L30;
        r9 = this.b;
        if (r9 != null) goto L27;
        Intrinsics.x("countFilter");
        goto L28
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }
}
