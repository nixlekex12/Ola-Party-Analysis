package com.yy.hiyo.emotion.base.customemoji;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.q;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.u;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.y;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.DotProgressBar;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.im.srv.emoji.FavorItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class CustomEmojiTab extends YYFrameLayout implements q, t {

    @NotNull
    private final com.yy.hiyo.emotion.base.databinding.b a;

    @Nullable
    private com.yy.hiyo.emotion.base.databinding.c b;

    @NotNull
    private me.drakeet.multitype.f c;

    @Nullable
    private i d;
    private volatile boolean f;

    public static final class a extends BaseItemBinder<FavorItem, h> {
        final /* synthetic */ CustomEmojiTab b;

        a(CustomEmojiTab r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(CustomEmojiTab r0, FavorItem r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(CustomEmojiTab r0, FavorItem r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            i r3 = CustomEmojiTab.lc(r0);
            if (r3 == null) goto L6;
            r3.G(r1);
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((h) r1, (FavorItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, FavorItem r2) {
            r((h) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull h r3, @NotNull final FavorItem r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final CustomEmojiTab r0 = this.b;
            r3.v(new e(r0, r4));
        }

        @NotNull
        protected h t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_item_custom_emoji);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…layout_item_custom_emoji)");
            return new h(r5);
        }
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.emotion.base.customemoji.a, com.yy.hiyo.emotion.base.customemoji.b> {
        final /* synthetic */ CustomEmojiTab b;

        b(CustomEmojiTab r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(CustomEmojiTab r0, View r1) {
            s(r0, r1);
        }

        private static final void s(CustomEmojiTab r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            i r2 = CustomEmojiTab.lc(r0);
            if (r2 == null) goto L6;
            r2.k();
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.emotion.base.customemoji.b) r1, (com.yy.hiyo.emotion.base.customemoji.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.emotion.base.customemoji.a r2) {
            r((com.yy.hiyo.emotion.base.customemoji.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.emotion.base.customemoji.b r2, @NotNull com.yy.hiyo.emotion.base.customemoji.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            final CustomEmojiTab r4 = this.b;
            r2.u(new f(r4));
        }

        @NotNull
        protected com.yy.hiyo.emotion.base.customemoji.b t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_item_custom_emoji_add);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…ut_item_custom_emoji_add)");
            return new com.yy.hiyo.emotion.base.customemoji.b(r5);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ CustomEmojiTab a;

        c(CustomEmojiTab r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            if (this.a.getVisibility() != 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L19;
            if (r5 == null) goto L20;
            SVGADynamicEntity r1 = new SVGADynamicEntity();
            TextPaint r2 = new TextPaint();
            r2.setColor(Color.parseColor("#FFC000"));
            r2.setTextSize(w0.d(9.0f));
            r2.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
            String r3 = x0.k(R.string.add_emoji);
            Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.add_emoji)");
            r1.r(r3, r2, "Star");
            com.opensource.svgaplayer.h r4 = new com.opensource.svgaplayer.h(r5, r1);
            com.yy.hiyo.emotion.base.databinding.c r6 = CustomEmojiTab.jc(this.a);
            if (r6 == null) goto L13;
            YYSvgaImageView r7 = r6.c;
            if (r7 == null) goto L13;
            r7.setImageDrawable(r4);
        L13:
            com.yy.hiyo.emotion.base.databinding.c r8 = CustomEmojiTab.jc(this.a);
            if (r8 == null) goto L21;
            YYSvgaImageView r9 = r8.c;
            if (r9 == null) goto L22;
            r9.A();
            return;
        L22:
            return;
        L21:
            return;
        L20:
            return;
        L19:
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    public CustomEmojiTab(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.emotion.base.databinding.b r6 = com.yy.hiyo.emotion.base.databinding.b.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…mojiPageBinding::inflate)");
        this.a = r6;
        this.c = new me.drakeet.multitype.f();
        uc();
        qc();
        Ac(true);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.emotion.base.databinding.b.b(r7, this);
        goto L7
    }

    public CustomEmojiTab(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.emotion.base.databinding.b r7 = com.yy.hiyo.emotion.base.databinding.b.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…mojiPageBinding::inflate)");
        this.a = r7;
        this.c = new me.drakeet.multitype.f();
        uc();
        qc();
        Ac(true);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.emotion.base.databinding.b.b(r8, this);
        goto L7
    }

    public CustomEmojiTab(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.emotion.base.databinding.b r7 = com.yy.hiyo.emotion.base.databinding.b.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…mojiPageBinding::inflate)");
        this.a = r7;
        this.c = new me.drakeet.multitype.f();
        uc();
        qc();
        Ac(true);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.emotion.base.databinding.b.b(r8, this);
        goto L7
    }

    private final void Ac(boolean r3) {
        DotProgressBar r0 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mEmojiLoadingView");
        if (r3 == false) goto L8;
        if (r0.getVisibility() == 0) goto L11;
        r0.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r0.getVisibility() == 8) goto L13;
        r0.setVisibility(8);
        return;
    }

    private final void Bc() {
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.emotion.base.databinding.c r1 = this.b;
        if (r1 == null) goto L5;
        YYSvgaImageView r2 = r1.c;
    L6:
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.emotion.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r3, "custom_emoji_empty");
        r0.k(r2, r3, new c(this));
        return;
    L5:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void gc(CustomEmojiTab r0, View r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void hc(CustomEmojiTab r0, ViewStub r1, View r2) {
        mc(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.emotion.base.databinding.c jc(CustomEmojiTab r0) {
        return r0.b;
    }

    public static final /* synthetic */ i lc(CustomEmojiTab r0) {
        return r0.d;
    }

    private static final void mc(CustomEmojiTab r0, ViewStub r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b = com.yy.hiyo.emotion.base.databinding.c.a(r2);
    }

    private static final void pc(CustomEmojiTab r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        i r2 = r0.d;
        if (r2 == null) goto L6;
        r2.w(r0);
        return;
    }

    private final void qc() {
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.g0, this);
    }

    private final void uc() {
        this.c.w(FavorItem.class, new a(this));
        this.c.w(com.yy.hiyo.emotion.base.customemoji.a.class, new b(this));
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 4);
        this.a.b.setAdapter(this.c);
        this.a.b.setLayoutManager(r0);
    }

    public final void Cc() {
        if (this.f == false) goto L10;
        com.yy.hiyo.emotion.base.databinding.c r0 = this.b;
        if (r0 == null) goto L11;
        YYSvgaImageView r1 = r0.c;
        if (r1 == null) goto L12;
        r1.I();
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.appbase.service.p
    public void S7(@NotNull List<FavorItem> r5) {
        Intrinsics.checkNotNullParameter(r5, "emojiList");
        Ac(false);
        if (u.j(this.a.c) == false) goto L6;
        return;
    L6:
        if (r5.isEmpty() == false) goto L43;
        monitor-enter(this);
    L40:
        th = move-exception;
        throw th;
    L9:
        if (this.f == true) goto L11;
        this.f = true;     // Catch: Throwable -> L40
        this.a.c.setOnInflateListener(new com.yy.hiyo.emotion.base.customemoji.c(this));     // Catch: Throwable -> L40
        this.a.c.inflate();     // Catch: Throwable -> L40
    L19:
        monitor-exit(this);
        Bc();
        com.yy.hiyo.emotion.base.databinding.c r6 = this.b;
        if (r6 == null) goto L25;
        YYTextView r7 = r6.d;
        if (r7 == null) goto L25;
        TextPaint r8 = r7.getPaint();
    L26:
        if (r8 == null) goto L29;
        r8.setFlags(8);
    L29:
        if (r8 == null) goto L32;
        r8.setAntiAlias(true);
    L32:
        com.yy.hiyo.emotion.base.databinding.c r9 = this.b;
        if (r9 == null) goto L37;
        YYTextView r10 = r9.d;
        if (r10 == null) goto L37;
        r10.setOnClickListener(new d(this));
    L37:
        YYRecyclerView r11 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.mCustomEmijoRcv");
        if (r11.getVisibility() == 8) goto L58;
        r11.setVisibility(8);
        return;
    L58:
        return;
    L25:
        r8 = null;
        goto L26
    L11:
        com.yy.hiyo.emotion.base.databinding.c r12 = this.b;     // Catch: Throwable -> L40
        if (r12 == null) goto L19;
        YYScrollView r13 = r12.b();     // Catch: Throwable -> L40
        if (r13 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue(r13, "root");     // Catch: Throwable -> L40
        if (r13.getVisibility() == 0) goto L18;
        r13.setVisibility(0);     // Catch: Throwable -> L40
    L18:
        Unit r14 = Unit.a;     // Catch: Throwable -> L40
        goto L19
    L43:
        YYRecyclerView r1 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mCustomEmijoRcv");
        if (r1.getVisibility() == 0) goto L47;
        r1.setVisibility(0);
    L47:
        if (this.f == false) goto L55;
        com.yy.hiyo.emotion.base.databinding.c r2 = this.b;
        if (r2 == null) goto L55;
        YYScrollView r3 = r2.b();
        if (r3 == null) goto L55;
        if (r3.getVisibility() == 8) goto L55;
        r3.setVisibility(8);
    L55:
        ArrayList r4 = new ArrayList();
        r4.add(new com.yy.hiyo.emotion.base.customemoji.a(0));
        r4.addAll(r5);
        this.c.y(r4);
        this.c.notifyDataSetChanged();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.service.q
    public void j5(int r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "errorMsg");
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.appbase.notify.a.g0) goto L8;
        i r3 = this.d;
        if (r3 == null) goto L9;
        r3.o(true, this);
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m.l("CustomEmoji", " CustomEmojiTab onDetachedFromWindow", new Object[0]);
        Cc();
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.g0, this);
    }

    public final void wc() {
        i r0 = this.d;
        if (r0 == null) goto L6;
        r0.o(false, this);
        return;
    }

    public final void xc(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "uiCallback");
        this.d = r2;
    }
}
