package com.yy.hiyo.emotion.base.gif.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.gif.b;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c<P extends com.yy.hiyo.emotion.base.gif.b> extends YYRelativeLayout implements com.yy.hiyo.emotion.base.gif.c<P> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.hiyo.emotion.base.gif.a a;

    @NotNull
    private final com.yy.hiyo.emotion.base.gif.adapter.b b;

    @NotNull
    private final View c;

    @NotNull
    private final View d;

    @NotNull
    private final View f;

    @NotNull
    private final GifRecyclerView g;

    @NotNull
    private final View h;

    @NotNull
    private final TextView i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public c(@NotNull Context r4, @NotNull com.yy.hiyo.emotion.base.gif.a r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "gifConfig");
        super(r4);
        this.a = r5;
        com.yy.hiyo.emotion.base.gif.adapter.b r0 = new com.yy.hiyo.emotion.base.gif.adapter.b();
        this.b = r0;
        LayoutInflater.from(r4).inflate(R.layout.layout_emoticon_gif_result, this, true);
        View r6 = findViewById(R.id.tv_empty);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tv_empty)");
        this.d = r6;
        View r7 = findViewById(R.id.rl_error);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.rl_error)");
        this.c = r7;
        View r8 = findViewById(R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.loading_view)");
        this.f = r8;
        View r9 = findViewById(R.id.fab_search);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.fab_search)");
        this.h = r9;
        View r10 = findViewById(R.id.tv_error);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.tv_error)");
        this.i = (TextView) r10;
        View r11 = findViewById(R.id.gif_gridView);
        GifRecyclerView r1 = (GifRecyclerView) r11;
        r1.setAdapter(r0);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById<GifRecycler… gifGridAdapter\n        }");
        this.g = r1;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "getContext()");
        r1.setLayoutManager(new WrapContentGridLayoutManager(r2, r5.d()));
    }

    private final void V() {
        this.g.setVisibility(8);
        this.d.setVisibility(8);
        setupError(3);
    }

    private final void W() {
        this.g.setVisibility(8);
        this.d.setVisibility(8);
        setupError(1);
    }

    private final void X() {
        this.g.setVisibility(8);
        this.c.setVisibility(8);
        this.d.setVisibility(0);
    }

    private final void setupError(int r3) {
        if (r3 != 1) goto L5;
        this.c.setVisibility(0);
        TextView r4 = this.i;
        int r0 = R.string.tips_gif_load_error_by_network;
    L12:
        r4.setText(x0.k(r0));
        return;
    L5:
        if (r3 != 3) goto L15;
        boolean r5 = this.b.s().isEmpty();
        r0 = R.string.tips_gif_load_error_by_default;
        if (r5 == false) goto L10;
        this.c.setVisibility(0);
        r4 = this.i;
        goto L12
    L10:
        ToastUtils.q(getContext(), x0.k(R.string.tips_gif_load_error_by_default), 0);
        return;
    }

    public void S(int r2) {
        if (r2 != 1) goto L5;
        W();
        return;
    L5:
        if (r2 != 2) goto L7;
        X();
        return;
    L7:
        if (r2 != 3) goto L15;
        V();
        return;
    }

    public void T(@NotNull List<GifSet> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "gifs");
        this.b.v(r2, r3);
        this.g.setVisibility(0);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
    }

    public void U() {
        this.g.setEnd(true);
    }

    @NotNull
    public final View getEmptyView$emotion_base_release() {
        return this.d;
    }

    @NotNull
    public final TextView getErrorTextView$emotion_base_release() {
        return this.i;
    }

    @NotNull
    public final View getErrorView$emotion_base_release() {
        return this.c;
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.gif.a getGifConfig() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.gif.adapter.b getGifGridAdapter$emotion_base_release() {
        return this.b;
    }

    @NotNull
    public final GifRecyclerView getGridView$emotion_base_release() {
        return this.g;
    }

    @NotNull
    public final View getLoadingView$emotion_base_release() {
        return this.f;
    }

    @NotNull
    public abstract /* synthetic */ com.yy.hiyo.emotion.base.gif.b getPresenter();

    @NotNull
    public final View getSearchFab$emotion_base_release() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setLoadingIndicator(boolean r2) {
        if (r2 == false) goto L4;
        View r3 = this.f;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.f;
        r0 = 8;
        goto L5
    }
}
