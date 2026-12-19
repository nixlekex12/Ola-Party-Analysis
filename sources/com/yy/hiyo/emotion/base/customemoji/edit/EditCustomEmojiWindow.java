package com.yy.hiyo.emotion.base.customemoji.edit;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class EditCustomEmojiWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final m a;

    @NotNull
    private final com.yy.hiyo.emotion.base.databinding.a b;

    @NotNull
    private me.drakeet.multitype.f c;
    private boolean d;
    private boolean f;

    @Nullable
    private m0 g;

    @Nullable
    private m0 h;

    public static final class a extends BaseItemBinder<com.yy.hiyo.emotion.base.customemoji.edit.b, l> {
        final /* synthetic */ EditCustomEmojiWindow b;

        a(EditCustomEmojiWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(com.yy.hiyo.emotion.base.customemoji.edit.b r0, View r1) {
            t(r0, r1);
        }

        public static /* synthetic */ void r(a r0, l r1, EditCustomEmojiWindow r2, View r3) {
            u(r0, r1, r2, r3);
        }

        private static final void t(com.yy.hiyo.emotion.base.customemoji.edit.b r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "$item");
            r0.c();
        }

        private static final void u(a r0, l r1, EditCustomEmojiWindow r2, View r3) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$holder");
            Intrinsics.checkNotNullParameter(r2, "this$1");
            EditCustomEmojiWindow.Cc(r2, r0.c(r1));
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            s((l) r1, (com.yy.hiyo.emotion.base.customemoji.edit.b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return v(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.emotion.base.customemoji.edit.b r2) {
            s((l) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return v(r1, r2);
        }

        protected void s(@NotNull final l r2, @NotNull final com.yy.hiyo.emotion.base.customemoji.edit.b r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.u(new h(r3));
            final EditCustomEmojiWindow r4 = this.b;
            r2.w(new i(this, r2, r4));
        }

        @NotNull
        protected l v(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_item_custom_emoji_edit);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…t_item_custom_emoji_edit)");
            return new l(r5);
        }
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.emotion.base.customemoji.a, com.yy.hiyo.emotion.base.customemoji.edit.a> {
        final /* synthetic */ EditCustomEmojiWindow b;

        b(EditCustomEmojiWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(EditCustomEmojiWindow r0, View r1) {
            s(r0, r1);
        }

        private static final void s(EditCustomEmojiWindow r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.getCallBacks().lc();
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.emotion.base.customemoji.edit.a) r1, (com.yy.hiyo.emotion.base.customemoji.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.emotion.base.customemoji.a r2) {
            r((com.yy.hiyo.emotion.base.customemoji.edit.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.emotion.base.customemoji.edit.a r2, @NotNull com.yy.hiyo.emotion.base.customemoji.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            final EditCustomEmojiWindow r4 = this.b;
            r2.u(new j(r4));
        }

        @NotNull
        protected com.yy.hiyo.emotion.base.customemoji.edit.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_item_custom_emoji_edit_add);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(\n        …                        )");
            return new com.yy.hiyo.emotion.base.customemoji.edit.a(r5);
        }
    }

    public static final class c implements h0 {
        final /* synthetic */ EditCustomEmojiWindow a;

        c(EditCustomEmojiWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.getCallBacks().ul();
        }
    }

    public EditCustomEmojiWindow(@NotNull Context r5, @NotNull m r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callBacks");
        Intrinsics.checkNotNullParameter(r7, "name");
        super(r5, r6, r7);
        this.a = r6;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = true;
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        com.yy.hiyo.emotion.base.databinding.a r11 = com.yy.hiyo.emotion.base.databinding.a.c(r2, r8, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…ditPagerBinding::inflate)");
        this.b = r11;
        this.c = new me.drakeet.multitype.f();
        setBackgroundColor(x0.b(R.color.white));
        Kc();
        Mc();
        Ic();
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r8 != null) goto L14;
        r10 = false;
    L14:
        r11 = com.yy.hiyo.emotion.base.databinding.a.c(r12, r8, r10);
        goto L15
    }

    public static /* synthetic */ void Ac(DialogInterface r0) {
        bd(r0);
    }

    public static /* synthetic */ void Bc(EditCustomEmojiWindow r0, View r1) {
        Oc(r0, r1);
    }

    public static final /* synthetic */ void Cc(EditCustomEmojiWindow r0, int r1) {
        r0.Tc(r1);
    }

    private final void Ec() {
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.hiyo.emotion.base.customemoji.a(0));
        this.c.y(r0);
        this.c.notifyDataSetChanged();
        this.b.c.setText(x0.k(R.string.btn_playlist_edit));
        YYRelativeLayout r1 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mEmojiDeleteLayout");
        if (r1.getVisibility() == 8) goto L6;
        r1.setVisibility(8);
        return;
    }

    private final void Ic() {
        YYRelativeLayout r0 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mEmojiDeleteLayout");
        if (r0.getVisibility() == 8) goto L5;
        r0.setVisibility(8);
    L5:
        this.b.g.setOnClickListener(new com.yy.hiyo.emotion.base.customemoji.edit.c(this));
    }

    private static final void Jc(EditCustomEmojiWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Yc();
    }

    private final void Kc() {
        this.c.w(com.yy.hiyo.emotion.base.customemoji.edit.b.class, new a(this));
        this.c.w(com.yy.hiyo.emotion.base.customemoji.a.class, new b(this));
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 4);
        int r1 = getResources().getDimensionPixelSize(R.dimen.media_grid_spacing);
        this.b.d.addItemDecoration(new com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.d(4, r1, false));
        this.b.d.setAdapter(this.c);
        this.b.d.setLayoutManager(r0);
    }

    private final void Mc() {
        this.b.b.setOnClickListener(new d(this));
        this.b.c.setOnClickListener(new e(this));
    }

    private static final void Nc(EditCustomEmojiWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.finishWindow();
    }

    private static final void Oc(EditCustomEmojiWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.f == true) goto L6;
        r0.Sc(r0.d);
        return;
    }

    private final void Sc(boolean r5) {
        this.d = !r5;
        List<?> r6 = this.c.s();
        Intrinsics.checkNotNullExpressionValue(r6, "mAdapter.items");
        List<?> r7 = r.X0(r6);
        if (this.d == true) goto L8;
        if ((r7.get(0) instanceof com.yy.hiyo.emotion.base.customemoji.a) == true) goto L10;
        r7.add(0, new com.yy.hiyo.emotion.base.customemoji.a(0));
    L10:
        Iterator<?> r0 = r7.iterator();
    L12:
        if (r0.hasNext() == false) goto L16;
        Object r2 = r0.next();
        if ((r2 instanceof com.yy.hiyo.emotion.base.customemoji.edit.b) == false) goto L12;
        ((com.yy.hiyo.emotion.base.customemoji.edit.b) r2).d(this.d ? 1 : 0);
        goto L12
    L16:
        this.c.y(r7);
        this.c.notifyDataSetChanged();
        YYTextView r8 = this.b.c;
        if (this.d == false) goto L19;
        int r1 = R.string.cancel;
    L20:
        r8.setText(x0.k(r1));
        YYRelativeLayout r9 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.mEmojiDeleteLayout");
        if (this.d == false) goto L26;
        if (r9.getVisibility() == 0) goto L28;
        r9.setVisibility(0);
    L28:
        this.a.KK(this.d);
        if (this.d == false) goto L37;
        id(0);
        return;
    L37:
        return;
    L26:
        if (r9.getVisibility() == 8) goto L28;
        r9.setVisibility(8);
        goto L28
    L19:
        r1 = R.string.btn_playlist_edit;
        goto L20
    L8:
        if ((r7.get(0) instanceof com.yy.hiyo.emotion.base.customemoji.a) == false) goto L10;
        r7.remove(0);
        goto L10
    }

    private final void Tc(int r5) {
        if (r5 < this.c.s().size()) goto L5;
        return;
    L5:
        Object r0 = this.c.s().get(r5);
        if ((r0 instanceof com.yy.hiyo.emotion.base.customemoji.edit.b) == false) goto L12;
        com.yy.hiyo.emotion.base.customemoji.edit.b r1 = (com.yy.hiyo.emotion.base.customemoji.edit.b) r0;
        boolean r2 = true;
        if (r1.c() == false) goto L10;
        r1.d(1);
        r2 = false;
    L11:
        m r3 = this.a;
        String r4 = r1.a().favorID;
        Intrinsics.checkNotNullExpressionValue(r4, "entity.entity.favorID");
        r3.Z9(r2, r4);
        goto L12
    L10:
        r1.d(2);
    L12:
        this.c.notifyItemChanged(r5);
    }

    private final void Yc() {
        getDialogLinkManager().x(f0.b().c(true).e(x0.k(R.string.delete_emoji_tip)).f(x0.k(R.string.button_delete)).d(new c(this)).a());
        this.a.Pn();
    }

    private static final void bd(DialogInterface r0) {
    }

    private final void dd(@StringRes int r5) {
        com.yy.framework.core.ui.dialog.frame.h r0 = getDialogLinkManager();
        k0 r1 = new k0(x0.k(r5), true, new g());
        r1.f(false);
        r0.x(r1);
    }

    private static final void ed() {
    }

    private final void gd(boolean r2) {
        this.b.g.setEnabled(r2);
    }

    public static /* synthetic */ void uc(EditCustomEmojiWindow r0, View r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void wc(EditCustomEmojiWindow r0, View r1) {
        Jc(r0, r1);
    }

    public static /* synthetic */ void xc() {
        ed();
    }

    public final void Fc() {
        if (this.g == null) goto L5;
    L6:
        getDialogLinkManager().a();
        return;
    L5:
        if (this.h != null) goto L6;
    }

    public final void Uc() {
        dd(R.string._create_emoji_failed);
    }

    public final void Vc() {
        com.yy.framework.core.ui.dialog.frame.h r0 = getDialogLinkManager();
        if (this.g != null) goto L5;
        this.g = new m0();
    L5:
        r0.x(this.g);
    }

    public final void ad() {
        com.yy.framework.core.ui.dialog.frame.h r0 = getDialogLinkManager();
        if (this.h != null) goto L5;
        this.h = new m0(x0.k(R.string.tips_source_delete_game), false, false, new f());
    L5:
        r0.x(this.h);
    }

    public final void cd() {
        dd(R.string.emoji_num_limit);
    }

    @NotNull
    public final m getCallBacks() {
        return this.a;
    }

    public final void hd(@NotNull List<Object> r2, boolean r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.c.y(r2);
        this.f = r3;
        if (r3 == false) goto L5;
        Ec();
        return;
    L5:
        this.c.notifyDataSetChanged();
        this.d = r4;
        YYTextView r5 = this.b.c;
        if (r4 == false) goto L8;
        int r6 = R.string.cancel;
    L9:
        r5.setText(x0.k(r6));
        YYRelativeLayout r7 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mEmojiDeleteLayout");
        if (this.d == false) goto L15;
        if (r7.getVisibility() == 0) goto L19;
        r7.setVisibility(0);
        return;
    L19:
        return;
    L15:
        if (r7.getVisibility() == 8) goto L21;
        r7.setVisibility(8);
        return;
    L21:
        return;
    L8:
        r6 = R.string.btn_playlist_edit;
        goto L9
    }

    public final void id(int r3) {
        this.b.f.setText(String.valueOf(r3));
        if (r3 <= 0) goto L5;
        boolean r4 = true;
    L6:
        gd(r4);
        return;
    L5:
        r4 = false;
        goto L6
    }

    public final void kd(@NotNull List<Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        List<?> r0 = this.c.s();
        Intrinsics.checkNotNullExpressionValue(r0, "mAdapter.items");
        List<?> r1 = r.X0(r0);
        r1.addAll(1, r3);
        this.c.y(r1);
        this.c.notifyDataSetChanged();
        if (this.f == false) goto L17;
        this.f = false;
        YYTextView r2 = this.b.c;
        if (this.d == false) goto L7;
        int r4 = R.string.cancel;
    L8:
        r2.setText(x0.k(r4));
        YYRelativeLayout r5 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mEmojiDeleteLayout");
        if (this.d == false) goto L14;
        if (r5.getVisibility() == 0) goto L18;
        r5.setVisibility(0);
        return;
    L18:
        return;
    L14:
        if (r5.getVisibility() == 8) goto L20;
        r5.setVisibility(8);
        return;
    L20:
        return;
    L7:
        r4 = R.string.btn_playlist_edit;
        goto L8
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
