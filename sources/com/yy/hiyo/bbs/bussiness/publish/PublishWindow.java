package com.yy.hiyo.bbs.bussiness.publish;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.bussiness.common.LiveRoomCardView;
import com.yy.hiyo.bbs.bussiness.common.RoomCardView;
import com.yy.hiyo.bbs.databinding.j3;
import com.yy.hiyo.bbs.databinding.k2;
import com.yy.hiyo.bbs.widget.MaxHeightRecyclerView;
import com.yy.hiyo.bbs.widget.MentionEditText;
import com.yy.hiyo.bbs.widget.ScrollMentionEditText;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PublishWindow extends DefaultWindow implements com.yy.hiyo.bbs.bussiness.publish.b {

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.publish.a a;

    @NotNull
    private final k2 b;

    @Nullable
    private j3 c;

    @NotNull
    private final me.drakeet.multitype.f d;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;

    @Nullable
    private com.yy.appbase.ui.dialog.m0 k;
    private int l;
    private int m;
    private boolean n;

    @NotNull
    private final a o;
    private boolean p;
    private boolean q;
    private int r;

    @NotNull
    private String s;
    private int t;
    private boolean u;
    private boolean v;
    private int w;
    private long x;

    @NotNull
    private final Runnable y;

    @Nullable
    private me.drakeet.multitype.f z;

    public static final class a extends com.yy.appbase.util.n.a {

        @Nullable
        private WeakReference<PublishWindow> k;

        public a(@Nullable PublishWindow r2) {
            super(r2, false);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r2, int r3) {
            WeakReference<PublishWindow> r0 = this.k;
            if (r0 != null) goto L5;
            return;
        L5:
            Intrinsics.e(r0);
            PublishWindow r1 = r0.get();
            if (r1 == null) goto L9;
            r1.xe(r2, r3);
            return;
        }

        public final void g(@Nullable PublishWindow r2) {
            if (r2 != null) goto L4;
            this.k = null;
            return;
        L4:
            this.k = new WeakReference(r2);
        }
    }

    public static final class b extends RecyclerView.l {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.set(0, 0, com.yy.base.utils.w0.d(3.0f), 0);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<com.yy.hiyo.bbs.base.bean.v0> {
        final /* synthetic */ PublishWindow a;
        final /* synthetic */ YYTextView b;

        public static final class a implements com.hiyo.hgimage.api.g {
            final /* synthetic */ YYTextView a;
            final /* synthetic */ com.yy.hiyo.bbs.base.bean.v0 b;

            a(YYTextView r1, com.yy.hiyo.bbs.base.bean.v0 r2) {
                this.a = r1;
                this.b = r2;
            }

            public static /* synthetic */ void a(YYTextView r0) {
                c(r0);
            }

            private static final void c(YYTextView r1) {
                Intrinsics.checkNotNullParameter(r1, "$tvTips");
                r1.setVisibility(8);
            }

            public void b(@Nullable Drawable r3, boolean r4, @Nullable DataSource r5) {
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_pg_tag_guide_pop_show"));
                this.a.setBackground(r3);
                this.a.setText(this.b.b());
                this.a.setVisibility(0);
                final YYTextView r6 = this.a;
                r6.postDelayed(new o1(r6), 3000);
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(@NotNull Exception r4) {
                Intrinsics.checkNotNullParameter(r4, "e");
                com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "initActivityGuideView e:" + r4, new Object[0]);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Object r1, boolean r2, DataSource r3) {
                b((Drawable) r1, r2, r3);
            }
        }

        c(PublishWindow r1, YYTextView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.bbs.base.bean.v0 r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "initActivityGuideView onFail code:" + r3 + ", msg:" + r4, new Object[0]);
        }

        public void a(@Nullable com.yy.hiyo.bbs.base.bean.v0 r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "initActivityGuideView onSuccess:" + r4, new Object[0]);
            if (r4 != null) goto L5;
            return;
        L5:
            if (com.yy.base.utils.p1.G(r4.c()) == false) goto L9;
            com.yy.base.imageloader.g.a0(this.a.getContext(), r4.c(), new a(this.b, r4));
            return;
        }
    }

    public static final class d implements MentionEditText.h {
        final /* synthetic */ PublishWindow a;

        d(PublishWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.widget.MentionEditText.h
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
            if (Intrinsics.c(r3, "#") == false) goto L8;
            if (PublishWindow.od(this.a) == false) goto L8;
            return;
        L8:
            if (Intrinsics.c(r3, "#") == true) goto L10;
            return;
        L10:
            if (PublishWindow.qd(this.a) == false) goto L14;
            PublishWindow.id(this.a).o.y();
            PublishWindow.rd(this.a).onContentTopTag();
            return;
        }
    }

    @SourceDebugExtension
    public static final class e implements MentionEditText.g {
        final /* synthetic */ PublishWindow a;

        e(PublishWindow r1) {
            this.a = r1;
        }

        public static /* synthetic */ void d(PublishWindow r0) {
            e(r0);
        }

        private static final void e(PublishWindow r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            PublishWindow.rd(r1).openAtWindow(2);
        }

        @Override // com.yy.hiyo.bbs.widget.MentionEditText.g
        public void a(@Nullable Editable r4) {
            PublishWindow.rd(this.a).onContentChange();
            if (r4 == null) goto L5;
            String r5 = r4.toString();
        L6:
            if (r5 != null) goto L8;
            return;
        L8:
            if (r5.length() <= 0) goto L10;
            boolean r0 = true;
        L11:
            if (r0 == true) goto L13;
            return;
        L13:
            if (Intrinsics.c("@", String.valueOf(kotlin.text.h.p1(r5))) == false) goto L18;
            com.yy.base.utils.a0.b(this.a.getContext(), PublishWindow.id(this.a).o);
            final PublishWindow r6 = this.a;
            com.yy.base.taskexecutor.u.X(new p1(r6), 200);
            return;
        L18:
            return;
        L10:
            r0 = false;
            goto L11
        L5:
            r5 = null;
            goto L6
        }

        @Override // com.yy.hiyo.bbs.widget.MentionEditText.g
        public void b(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
            int r6 = PublishWindow.id(this.a).o.getMentionTextLength();
            int r0 = PublishWindow.id(this.a).o.getMaxContentLength();
            int r7 = r5 - r6;
            YYTextView r8 = PublishWindow.id(this.a).p;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.mPublishContentNumTextView");
            if (r7 <= 0) goto L5;
            boolean r2 = true;
        L6:
            if (r2 == false) goto L11;
            if (r8.getVisibility() == 0) goto L13;
            r8.setVisibility(0);
        L13:
            if (r7 > r0) goto L19;
            PublishWindow.id(this.a).p.setText(String.valueOf(r7));
            YYTextView r9 = PublishWindow.id(this.a).p;
            if (r7 != r0) goto L17;
            int r10 = com.yy.base.utils.i.e("#e02020");
        L18:
            r9.setTextColor(r10);
            goto L19
        L17:
            r10 = com.yy.base.utils.x0.b(R.color.color_cccccc);
        L19:
            PublishWindow.wd(this.a);
            PublishWindow.vd(this.a);
            return;
        L11:
            if (r8.getVisibility() == 8) goto L13;
            r8.setVisibility(8);
            goto L13
        L5:
            r2 = false;
            goto L6
        }

        @Override // com.yy.hiyo.bbs.widget.MentionEditText.g
        public void c() {
            ToastUtils.p(this.a.getContext(), this.a.getResources().getString(R.string.bbs_publish_line_limit, new Object[]{Integer.valueOf(PublishWindow.kd(this.a))}), 0, 17);
        }
    }

    public static final class f extends BaseItemBinder<TagBean, com.yy.hiyo.bbs.bussiness.publish.hottag.a> {
        final /* synthetic */ PublishWindow b;

        f(PublishWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(PublishWindow r0, TagBean r1, f r2, View r3) {
            s(r0, r1, r2, r3);
        }

        private static final void s(PublishWindow r1, TagBean r2, f r3, View r4) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$item");
            Intrinsics.checkNotNullParameter(r3, "this$1");
            PublishWindow.rd(r1).setTagBean(r2);
            r1.setContentTopic('#' + r2.getMText());
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(r3), "SLECT TAG = " + r2, new Object[0]);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.bbs.bussiness.publish.hottag.a) r1, (TagBean) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, TagBean r2) {
            r((com.yy.hiyo.bbs.bussiness.publish.hottag.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.bbs.bussiness.publish.hottag.a r3, @NotNull final TagBean r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            if (PublishWindow.sd(this.b) != r3.getAdapterPosition()) goto L5;
            boolean r0 = true;
        L6:
            r3.x(r0);
            final PublishWindow r1 = this.b;
            r3.u(new q1(r1, r4, this));
            return;
        L5:
            r0 = false;
            goto L6
        }

        @NotNull
        protected com.yy.hiyo.bbs.bussiness.publish.hottag.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_publish_hot_tag);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…out.item_publish_hot_tag)");
            return new com.yy.hiyo.bbs.bussiness.publish.hottag.a(r5);
        }
    }

    public static final class g extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.publish.data.a, com.yy.hiyo.bbs.bussiness.publish.hottag.c> {
        final /* synthetic */ PublishWindow b;

        g(PublishWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(PublishWindow r0, View r1) {
            s(r0, r1);
        }

        private static final void s(PublishWindow r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            PublishWindow.rd(r0).onMoreTopicClick();
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @NotNull
        protected com.yy.hiyo.bbs.bussiness.publish.hottag.c r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_publish_hot_tag);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…out.item_publish_hot_tag)");
            com.yy.hiyo.bbs.bussiness.publish.hottag.c r0 = new com.yy.hiyo.bbs.bussiness.publish.hottag.c(r5);
            final PublishWindow r6 = this.b;
            r0.u(new r1(r6));
            return r0;
        }
    }

    @SourceDebugExtension
    public static final class h extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.publish.data.b, com.yy.hiyo.bbs.bussiness.publish.hottag.b> {
        final /* synthetic */ PublishWindow b;

        h(PublishWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(PublishWindow r0, View r1) {
            s(r0, r1);
        }

        private static final void s(PublishWindow r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            PublishWindow.rd(r0).onMoreTopicClick();
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @NotNull
        protected com.yy.hiyo.bbs.bussiness.publish.hottag.b r(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            com.yy.hiyo.bbs.databinding.g r8 = com.yy.hiyo.bbs.databinding.g.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
            com.yy.hiyo.bbs.bussiness.publish.hottag.b r9 = new com.yy.hiyo.bbs.bussiness.publish.hottag.b(r8);
            final PublishWindow r10 = this.b;
            r9.u(new s1(r10));
            return r9;
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r11 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
            r8 = com.yy.hiyo.bbs.databinding.g.c(r11, r6, false);
            goto L7
        }
    }

    public static final class i extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.publish.photo.a, com.yy.hiyo.bbs.bussiness.publish.photo.b> {
        final /* synthetic */ PublishWindow b;

        i(PublishWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(PublishWindow r0, View r1) {
            s(r0, r1);
        }

        private static final void s(PublishWindow r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (com.yy.base.utils.xml.a.e(500) == true) goto L6;
            PublishWindow.rd(r2).addMorePhoto();
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.bbs.bussiness.publish.photo.b) r1, (com.yy.hiyo.bbs.bussiness.publish.photo.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.publish.photo.a r2) {
            r((com.yy.hiyo.bbs.bussiness.publish.photo.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.bbs.bussiness.publish.photo.b r2, @NotNull com.yy.hiyo.bbs.bussiness.publish.photo.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            final PublishWindow r4 = this.b;
            r2.u(new t1(r4));
        }

        @NotNull
        protected com.yy.hiyo.bbs.bussiness.publish.photo.b t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_publish_add_photo);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…t.item_publish_add_photo)");
            return new com.yy.hiyo.bbs.bussiness.publish.photo.b(r5);
        }
    }

    public static final class j extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.publish.photo.c, com.yy.hiyo.bbs.bussiness.publish.photo.e> {
        final /* synthetic */ PublishWindow b;

        j(PublishWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(PublishWindow r0, com.yy.hiyo.bbs.bussiness.publish.photo.c r1, View r2) {
            u(r0, r1, r2);
        }

        public static /* synthetic */ void r(PublishWindow r0, com.yy.hiyo.bbs.bussiness.publish.photo.c r1, View r2) {
            t(r0, r1, r2);
        }

        private static final void t(PublishWindow r0, com.yy.hiyo.bbs.bussiness.publish.photo.c r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            PublishWindow.rd(r0).deletePhoto(r1);
        }

        private static final void u(PublishWindow r0, com.yy.hiyo.bbs.bussiness.publish.photo.c r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            PublishWindow.rd(r0).jumpPhotoPreviewPage(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            s((com.yy.hiyo.bbs.bussiness.publish.photo.e) r1, (com.yy.hiyo.bbs.bussiness.publish.photo.c) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return v(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.publish.photo.c r2) {
            s((com.yy.hiyo.bbs.bussiness.publish.photo.e) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return v(r1, r2);
        }

        protected void s(@NotNull com.yy.hiyo.bbs.bussiness.publish.photo.e r3, @NotNull final com.yy.hiyo.bbs.bussiness.publish.photo.c r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final PublishWindow r0 = this.b;
            r3.w(new u1(r0, r4));
            final PublishWindow r1 = this.b;
            r3.u(new v1(r1, r4));
        }

        @NotNull
        protected com.yy.hiyo.bbs.bussiness.publish.photo.e v(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_publish_photo);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…ayout.item_publish_photo)");
            return new com.yy.hiyo.bbs.bussiness.publish.photo.e(r5);
        }
    }

    public static final class k implements Runnable {
        final /* synthetic */ PublishWindow a;

        k(PublishWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PublishWindow.pd(this.a) == true) goto L5;
        L7:
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "window has hiddde", new Object[0]);
            return;
        L5:
            if (PublishWindow.rd(this.a).hasDirectGoToolPage() == true) goto L7;
            YYTextView r0 = PublishWindow.id(this.a).y;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.mPublishSyncChannel");
            Context r2 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r2, "context");
            String r3 = com.yy.base.utils.x0.k(R.string.tips_synchronized_bbs);
            Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_synchronized_bbs)");
            com.yy.appbase.ui.widget.bubble.a.a(r0, r2, r3);
            com.yy.base.utils.d1.u("key_channel_synchronized_bbs", false);
        }
    }

    public PublishWindow(@NotNull Context r5, @NotNull com.yy.hiyo.bbs.bussiness.publish.a r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "mPresenter");
        Intrinsics.checkNotNullParameter(r7, "name");
        super(r5, r6, r7);
        this.a = r6;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        k2 r10 = k2.c(r2, r8, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…MainPageBinding::inflate)");
        this.b = r10;
        this.d = new me.drakeet.multitype.f();
        this.l = 500;
        this.m = 12;
        a r11 = new a(this);
        this.o = r11;
        this.q = true;
        this.s = "";
        this.w = -1;
        this.y = new g1(this);
        r11.g(this);
        Ud();
        ee();
        Gd();
        Zd();
        de();
        se();
        setEnableSwipeGesture(false);
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r8 == null) goto L13;
        boolean r0 = true;
    L14:
        r10 = k2.c(r12, r8, r0);
        goto L15
    L13:
        r0 = false;
        goto L14
    }

    public static /* synthetic */ void Ac(PublishWindow r0) {
        Sd(r0);
    }

    public static /* synthetic */ void Bc(PublishWindow r0, View r1) {
        Qd(r0, r1);
    }

    private final void Bd() {
        if (this.h == false) goto L11;
        j3 r0 = this.c;
        if (r0 == null) goto L11;
        YYConstraintLayout r1 = r0.f;
        if (r1 == null) goto L11;
        if (r1.getVisibility() == 8) goto L11;
        r1.setVisibility(8);
    L11:
        this.i = false;
    }

    private final void Be() {
        RecyclerView.m r0 = this.b.w.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        int r2 = com.yy.base.utils.w0.d(15.0f) + (this.d.s().size() * com.yy.base.utils.w0.d(83.0f));
        if (com.yy.base.utils.w0.j(getContext()) > r2) goto L5;
        boolean r3 = true;
    L6:
        r1.setStackFromEnd(r3);
        return;
    L5:
        r3 = false;
        goto L6
    }

    public static /* synthetic */ void Cc(PublishWindow r0, View r1) {
        lf(r0, r1);
    }

    private final void Cd() {
        this.p = false;
        MaxHeightRecyclerView r0 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mHotTagList");
        if (r0.getVisibility() == 8) goto L6;
        r0.setVisibility(8);
        return;
    }

    private final void De() {
        j3 r0 = this.c;
        if (r0 == null) goto L7;
        YYImageView r1 = r0.c;
        if (r1 == null) goto L7;
        r1.setOnClickListener(new e1(this));
    L7:
        j3 r2 = this.c;
        if (r2 == null) goto L13;
        YYImageView r3 = r2.d;
        if (r3 == null) goto L14;
        r3.setOnClickListener(new f1(this));
        return;
    L14:
        return;
    }

    public static /* synthetic */ void Ec(PublishWindow r0, CompoundButton r1, boolean r2) {
        mf(r0, r1, r2);
    }

    private static final void Ee(PublishWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.deleteAudioRecord();
    }

    public static /* synthetic */ void Fc(PublishWindow r0, View r1) {
        Ee(r0, r1);
    }

    private final void Fd() {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "initActivityGuideView", new Object[0]);
        YYTextView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mActivityTagGuide");
        this.a.getValidActivityTagGuide(new c(this, r0));
    }

    private static final void Fe(PublishWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.saveAudioRecord();
    }

    private final void Gd() {
        this.b.r.setOnClickListener(new v0(this));
        this.b.A.setOnClickListener(new w0(this));
        this.b.D.setOnClickListener(new x0(this));
        this.b.h.setOnClickListener(new y0(this));
    }

    public static /* synthetic */ void Ic(PublishWindow r0) {
        Od(r0);
    }

    private final void Ie() {
        if (this.h == true) goto L5;
        this.b.j.setOnInflateListener(new d1(this));
        this.b.j.inflate();
        androidx.constraintlayout.widget.b r0 = new androidx.constraintlayout.widget.b();
        r0.l(this.b.k);
        r0.o(R.id.mPublishImageIcon, 4, R.id.mPublishAudioLayout, 3, com.yy.base.utils.w0.d(10.0f));
        r0.d(this.b.k);
        De();
        this.h = true;
    L5:
        j3 r1 = this.c;
        if (r1 == null) goto L12;
        YYConstraintLayout r2 = r1.f;
        if (r2 == null) goto L12;
        if (r2.getVisibility() == 0) goto L12;
        r2.setVisibility(0);
    L12:
        this.i = true;
    }

    public static /* synthetic */ void Jc(PublishWindow r0, View r1) {
        ge(r0, r1);
    }

    private static final void Je(PublishWindow r0, ViewStub r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c = j3.a(r2);
    }

    public static /* synthetic */ void Kc(PublishWindow r0) {
        Ld(r0);
    }

    private static final void Kd(final PublishWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == true) goto L6;
        com.yy.base.utils.a0.b(r2.getContext(), r3);
        com.yy.base.taskexecutor.u.X(new a1(r2), 200);
        return;
    }

    private static final void Ld(PublishWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.bbs.bussiness.publish.a.C1113a.a(r2.a, null, 1, null);
    }

    public static /* synthetic */ boolean Mc(PublishWindow r0, View r1, MotionEvent r2) {
        return Vd(r0, r1, r2);
    }

    private static final void Md(final PublishWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.utils.a0.b(r2.getContext(), r3);
        com.yy.base.taskexecutor.u.X(new b1(r2), 200);
    }

    public static /* synthetic */ void Nc(PublishWindow r0, View r1) {
        ce(r0, r1);
    }

    public static /* synthetic */ void Oc(PublishWindow r0, View r1) {
        Md(r0, r1);
    }

    private static final void Od(PublishWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.onContentTopTag();
    }

    private static final void Pd(PublishWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.a.hasVideo() == true) goto L6;
        com.yy.base.utils.a0.b(r1.getContext(), r2);
        r1.Ze(!r1.i);
        return;
    }

    private static final void Qd(final PublishWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.utils.a0.b(r2.getContext(), r3);
        com.yy.base.taskexecutor.u.X(new c1(r2), 200);
    }

    public static /* synthetic */ void Sc(PublishWindow r0, View r1) {
        Fe(r0, r1);
    }

    private static final void Sd(PublishWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.openAtWindow(1);
    }

    private static final void Se(Function0 r2) {
        Intrinsics.checkNotNullParameter(r2, "$save");
        r2.invoke();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "save_draft_but_click"));
    }

    public static /* synthetic */ void Tc(PublishWindow r0, View r1) {
        fe(r0, r1);
    }

    private static final void Te(Function0 r2) {
        Intrinsics.checkNotNullParameter(r2, "$quit");
        r2.invoke();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "save_draft_no_but_click"));
    }

    public static /* synthetic */ void Uc(PublishWindow r0, View r1) {
        re(r0, r1);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void Ud() {
        this.b.o.setOnTouchListener(new j1(this));
        ScrollMentionEditText r0 = this.b.o;
        MentionEditText.b r1 = MentionEditText.u;
        r0.u(r1.b(), r1.a());
        this.b.o.setOnMentionInputListener(new d(this));
        this.b.o.setOnFocusChangeListener(new k1(this));
        this.b.o.setMaxContentLength(this.l);
        this.b.o.setMaxInputLine(this.m);
        this.b.o.setMOnInputListener(new e(this));
        ScrollMentionEditText r2 = this.b.o;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mPublishContent");
        setUpEditText(r2);
        nf(true);
    }

    public static /* synthetic */ void Vc(PublishWindow r0, View r1) {
        ue(r0, r1);
    }

    private static final boolean Vd(PublishWindow r4, View r5, MotionEvent r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r6 != null) goto L5;
    L14:
        return false;
    L5:
        if (r6.getAction() != 0) goto L8;
        r4.x = System.currentTimeMillis();
        goto L14
    L8:
        if (r6.getAction() != 1) goto L14;
        if ((System.currentTimeMillis() - r4.x) >= ViewConfiguration.getLongPressTimeout()) goto L12;
    L13:
        r4.df(false);
        goto L14
    L12:
        if (r4.b.o.hasFocus() == false) goto L14;
        goto L13
    }

    private static final void Wd(PublishWindow r0, View r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 == true) goto L5;
        return;
    L5:
        if (r0.h == true) goto L7;
        return;
    L7:
        if (r0.i == false) goto L12;
        r0.Bd();
        return;
    }

    private final void Xd(List<? extends Object> r5) {
        if (this.u == false) goto L5;
    L9:
        LinearLayoutManager r0 = new LinearLayoutManager(getContext(), 1, false);
        this.b.g.setLayoutManager(r0);
        this.b.g.setMaxHeight(CommonExtensionsKt.d(220).intValue());
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        r1.w(TagBean.class, new f(this));
        r1.w(com.yy.hiyo.bbs.bussiness.publish.data.a.class, new g(this));
        r1.w(com.yy.hiyo.bbs.bussiness.publish.data.b.class, new h(this));
        this.b.g.setAdapter(r1);
        r1.y(r5);
        r1.notifyDataSetChanged();
        this.z = r1;
        if (com.yy.base.utils.r.f(r5) == true) goto L13;
        Fd();
        return;
    L13:
        return;
    L5:
        if (this.v == true) goto L9;
        this.p = true;
        MaxHeightRecyclerView r2 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mHotTagList");
        if (r2.getVisibility() == 0) goto L9;
        r2.setVisibility(0);
        goto L9
    }

    public static /* synthetic */ void Yc(PublishWindow r0, View r1) {
        he(r0, r1);
    }

    private final void Zd() {
        this.b.t.setOnClickListener(new m1(this));
        this.b.s.setOnClickListener(new n1(this));
        com.yy.hiyo.bbs.base.z.b(this.b.t, com.yy.base.utils.w0.d(45.0f));
    }

    public static /* synthetic */ void ad(PublishWindow r0, View r1) {
        be(r0, r1);
    }

    public static /* synthetic */ void bd(PublishWindow r0, ViewStub r1, View r2) {
        Je(r0, r1, r2);
    }

    private static final void be(PublishWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.handleLocation(false);
    }

    public static /* synthetic */ void cd(PublishWindow r0, View r1) {
        Pd(r0, r1);
    }

    private static final void ce(PublishWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.handleLocation(true);
    }

    public static /* synthetic */ void dd(PublishWindow r0, View r1) {
        oe(r0, r1);
    }

    private final void de() {
        if (this.f == true) goto L6;
        this.d.w(com.yy.hiyo.bbs.bussiness.publish.photo.a.class, new i(this));
        this.d.w(com.yy.hiyo.bbs.bussiness.publish.photo.c.class, new j(this));
        LinearLayoutManager r0 = new LinearLayoutManager(getContext(), 0, false);
        this.b.w.setLayoutManager(r0);
        this.b.w.setAdapter(this.d);
        this.b.w.addItemDecoration(new b());
        this.f = true;
        return;
    }

    private final void df(boolean r3) {
        MaxHeightRecyclerView r0 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mHotTagList");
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

    public static /* synthetic */ void ed(Function0 r0) {
        Te(r0);
    }

    private final void ee() {
        this.b.m.setOnClickListener(new q0(this));
        this.b.x.setActivated(false);
        this.b.x.setOnClickListener(new r0(this));
        this.b.n.setOnClickListener(new s0(this));
        gf();
    }

    private static final void fe(PublishWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBackspacePress();
    }

    public static /* synthetic */ void gd(PublishWindow r0, View r1) {
        Kd(r0, r1);
    }

    private static final void ge(PublishWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3.isActivated() == true) goto L5;
        Object r4 = r3.getTag(R.id.mPublishPost);
        if ((r4 instanceof String) == false) goto L12;
        String r5 = (String) r4;
    L13:
        if (r5 == null) goto L19;
        ToastUtils.q(r2.getContext(), r5, 0);
        return;
    L19:
        return;
    L12:
        r5 = null;
        goto L13
    L5:
        if (com.yy.base.utils.xml.a.e(500) == true) goto L16;
        com.yy.base.utils.a0.b(r2.getContext(), r3);
        r2.a.publish(true);
        if (r2.u == false) goto L17;
        com.yy.hiyo.bbs.b1.a.W();
        return;
    L17:
        return;
    }

    private final void gf() {
    }

    public static /* synthetic */ void hd(Function0 r0) {
        Se(r0);
    }

    private static final void he(PublishWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.base.utils.a0.b(r1.getContext(), r2);
        com.yy.hiyo.bbs.b1.a.f0();
    }

    public static final /* synthetic */ k2 id(PublishWindow r0) {
        return r0.b;
    }

    private final void ie() {
        if (this.g == true) goto L6;
        this.b.G.setOnClickListener(new o0(this));
        this.b.B.setOnClickListener(new z0(this));
        this.g = true;
        return;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m717if() {
        if (this.b.o.getMentionTextLength() != 0) goto L5;
        int r0 = -1;
    L6:
        jf(r0);
        return;
    L5:
        r0 = this.a.getTagIndex(this.b.o.getMentionText());
        goto L6
    }

    public static final /* synthetic */ int kd(PublishWindow r0) {
        return r0.m;
    }

    private static final void lf(PublishWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "synchro_but_click"));
        r2.a.setSyncChannel(r2.j);
    }

    private static final void mf(PublishWindow r2, CompoundButton r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4 == false) goto L5;
        int r5 = 0;
    L6:
        r2.r = r5;
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(r2), "channel checked " + r2.r, new Object[0]);
        r2.a.onPublishSyncMethod(r2.r);
        return;
    L5:
        r5 = 4;
        goto L6
    }

    public static final /* synthetic */ boolean od(PublishWindow r0) {
        return r0.u;
    }

    private static final void oe(final PublishWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.utils.a0.b(r2.getContext(), r3);
        com.yy.base.taskexecutor.u.X(new p0(r2), 200);
    }

    public static final /* synthetic */ boolean pd(PublishWindow r0) {
        return r0.mCurWindowShow;
    }

    private static final void pe(PublishWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.goSelectVideoCover();
    }

    public static final /* synthetic */ boolean qd(PublishWindow r0) {
        return r0.q;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.publish.a rd(PublishWindow r0) {
        return r0.a;
    }

    private static final void re(PublishWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.jumpVideoPlayPage();
    }

    public static final /* synthetic */ int sd(PublishWindow r0) {
        return r0.w;
    }

    private final void se() {
        this.b.F.setOnClickListener(new l1(this));
        BubbleTextView r0 = this.b.E;
        r0.setFillColor(com.yy.base.utils.i.e("#00D672"));
        r0.setArrowDirection(BubbleStyle.ArrowDirection.Down);
        r0.setCornerRadius(com.yy.base.utils.w0.d(3.0f));
        r0.setArrowPosPolicy(BubbleStyle.ArrowPosPolicy.SelfBegin);
    }

    private final void setUpEditText(MentionEditText r2) {
        r2.setInputType(131072);
        r2.setGravity(48);
        r2.setSingleLine(false);
        r2.setHorizontallyScrolling(false);
        r2.setMentionTextColor(com.yy.base.utils.x0.b(R.color.c_0091ff));
    }

    public static /* synthetic */ void uc(PublishWindow r0) {
        we(r0);
    }

    private static final void ue(PublishWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ue("");
    }

    public static final /* synthetic */ void vd(PublishWindow r0) {
        r0.gf();
    }

    public static /* synthetic */ void wc(PublishWindow r0) {
        pe(r0);
    }

    public static final /* synthetic */ void wd(PublishWindow r0) {
        r0.m717if();
    }

    private static final void we(PublishWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ue("");
    }

    public static /* synthetic */ void xc(PublishWindow r0, View r1, boolean r2) {
        Wd(r0, r1, r2);
    }

    public void Ae(int r2, int r3) {
        this.d.notifyItemRangeInserted(r2, r3);
        Be();
    }

    public final void Dd() {
        if (this.k == null) goto L6;
        getDialogLinkManager().a();
        return;
    }

    public void Ke(@Nullable String r18, @Nullable String r19, @NotNull List<Object> r20, @Nullable String r21, boolean r22, boolean r23, @NotNull ArrayList<com.yy.hiyo.bbs.base.bean.a> r24, @Nullable String r25) {
        Intrinsics.checkNotNullParameter(r20, "photoList");
        Intrinsics.checkNotNullParameter(r24, "atUserList");
        Boolean r5 = null;
        boolean r7 = false;
        if (r19 != null) goto L5;
        Boolean r9 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r9) == false) goto L33;
        if (com.yy.base.utils.r.e(r25) == false) goto L15;
    L17:
        SpannableString r1 = EmojiManager.INSTANCE.getExpressionString(r19);
        Iterator<T> r4 = r24.iterator();
    L19:
        if (r4.hasNext() == false) goto L27;
        com.yy.hiyo.bbs.base.bean.a r10 = (com.yy.hiyo.bbs.base.bean.a) r4.next();
        Integer r11 = r10.a();
        Intrinsics.e(r11);
        if (r11.intValue() < 0) goto L19;
        Integer r12 = r10.a();
        Intrinsics.e(r12);
        if (r12.intValue() >= r1.length()) goto L19;
        Integer r13 = r10.a();
        Intrinsics.e(r13);
        if ((r13.intValue() + ('@' + r10.b()).length()) >= r1.length()) goto L19;
        ForegroundColorSpan r14 = new ForegroundColorSpan(com.yy.base.utils.i.e("#0091ff"));
        Integer r15 = r10.a();
        Intrinsics.e(r15);
        int r16 = r15.intValue();
        Integer r17 = r10.a();
        Intrinsics.e(r17);
        r1.setSpan(r14, r16, r17.intValue() + ('@' + r10.b()).length(), 33);
        goto L19
    L27:
        Iterator<T> r6 = r24.iterator();
    L29:
        if (r6.hasNext() == false) goto L31;
        com.yy.hiyo.bbs.base.bean.a r8 = (com.yy.hiyo.bbs.base.bean.a) r6.next();
        ScrollMentionEditText r110 = this.b.o;
        Integer r26 = r8.a();
        Intrinsics.e(r26);
        r110.E(r26.intValue(), ('@' + r8.b()).length() + 1, r8.b(), r8.c());
        goto L29
    L31:
        this.b.o.setNeedFreshAtIndex(false);
        this.b.o.setText(r1);
        goto L33
    L15:
        if (Intrinsics.c("#null", r25) == true) goto L17;
        Intrinsics.e(r25);
        setTagFromDraft(r25);
    L33:
        if ((!r20.isEmpty()) == false) goto L35;
        ff(r20);
        af(!r23, !r23);
        return;
    L35:
        if (r21 == null) goto L41;
        if (r21.length() <= 0) goto L39;
        r7 = true;
    L39:
        r5 = Boolean.valueOf(r7);
    L41:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L55;
        Intrinsics.e(r21);
        Xe(r21);
        return;
    L55:
        return;
    L5:
        if (r19.length() <= 0) goto L7;
        boolean r27 = true;
    L8:
        r9 = Boolean.valueOf(r27);
        goto L11
    L7:
        r27 = false;
        goto L8
    }

    public void Le(@NotNull List<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "tagBeanList");
        Xd(r2);
    }

    public final void Oe() {
        if (this.k != null) goto L5;
        this.k = new com.yy.appbase.ui.dialog.m0();
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = getDialogLinkManager();
        com.yy.appbase.ui.dialog.m0 r1 = this.k;
        Intrinsics.e(r1);
        r0.x(r1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void Pe(@Nullable com.yy.hiyo.bbs.base.bean.r0 r11) {
        if (r11 != null) goto L7;
        YYFrameLayout r12 = this.b.f915J;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.publishWindowChannelShareContainer");
        int r0 = 8;
    L5:
        r12.setVisibility(r0);
        return;
    L7:
        this.b.f915J.removeAllViews();
        if ((r11 instanceof com.yy.hiyo.bbs.base.bean.f0) == false) goto L11;
        YYFrameLayout r1 = this.b.f915J;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        LiveRoomCardView r9 = new LiveRoomCardView(r4, null, 0, 6, null);
        r9.set((com.yy.hiyo.bbs.base.bean.f0) r11);
        float r13 = 162;
        r1.addView(r9, com.yy.base.utils.w0.d(r13), com.yy.base.utils.w0.d(r13));
    L13:
        r12 = this.b.f915J;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.publishWindowChannelShareContainer");
        r0 = 0;
        goto L5
    L11:
        if ((r11 instanceof com.yy.hiyo.bbs.base.bean.j0) == false) goto L13;
        YYFrameLayout r2 = this.b.f915J;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        RoomCardView r10 = new RoomCardView(r5, null, 0, 6, null);
        r10.set((com.yy.hiyo.bbs.base.bean.j0) r11);
        r2.addView(r10, -1, -2);
        goto L13
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.b
    public void R1(boolean r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "reason");
        this.b.x.setActivated(r2);
        this.b.x.setTag(R.id.mPublishPost, r3);
    }

    public void Re(@NotNull final Function0<Unit> r8, @NotNull final Function0<Unit> r9) {
        Intrinsics.checkNotNullParameter(r8, "save");
        Intrinsics.checkNotNullParameter(r9, "quit");
        ArrayList r3 = new ArrayList();
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.edit_save), new h1(r8)));
        r3.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.not_save), 2, new i1(r9)));
        getDialogLinkManager().u(com.yy.base.utils.x0.k(R.string.publish_quit_tip), r3, com.yy.base.utils.x0.k(R.string.cancel), true, true);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "save_draft_pop_show"));
    }

    public void Ue(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "waring");
    }

    public void Ve(@NotNull Bitmap r5) {
        Intrinsics.checkNotNullParameter(r5, "bitmap");
        ie();
        CardView r0 = this.b.C;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mPublishVideoLayout");
        if (r0.getVisibility() == 0) goto L6;
        r0.setVisibility(0);
    L6:
        if (this.f == false) goto L10;
        YYRecyclerView r1 = this.b.w;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mPublishPhotos");
        if (r1.getVisibility() == 8) goto L10;
        r1.setVisibility(8);
    L10:
        this.b.B.setImageBitmap(r5);
        this.b.B.setRecycleWhenDetach(false);
        this.b.B.setCanRecycleWhenWindowInvisible(false);
        this.a.onContentChange();
    }

    public void Xe(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "coverUrl");
        ie();
        CardView r0 = this.b.C;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mPublishVideoLayout");
        if (r0.getVisibility() == 0) goto L6;
        r0.setVisibility(0);
    L6:
        if (this.f == false) goto L10;
        YYRecyclerView r1 = this.b.w;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mPublishPhotos");
        if (r1.getVisibility() == 8) goto L10;
        r1.setVisibility(8);
    L10:
        com.yy.base.imageloader.g.K(this.b.B, r4, R.drawable.icon_default_photo);
        this.a.onContentChange();
    }

    public final void Ye(int r1) {
        this.t = r1;
    }

    public void Ze(boolean r1) {
        if (r1 == false) goto L4;
        Ie();
        return;
    L4:
        Bd();
    }

    public void af(boolean r2, boolean r3) {
        this.b.r.setEnabled(r2);
        this.b.D.setEnabled(r3);
    }

    public final void bf(boolean r5) {
        if (r5 == false) goto L5;
        Drawable r6 = com.yy.base.utils.x0.e(R.drawable.bbs_icon_tag_selected);
        r6.setBounds(0, 0, com.yy.base.utils.w0.d(12.0f), com.yy.base.utils.w0.d(12.0f));
        this.b.y.setCompoundDrawables(r6, null, null, null);
        this.b.y.setTextColor(com.yy.base.utils.i.e("#ffc102"));
        return;
    L5:
        this.b.y.setTextColor(com.yy.base.utils.i.e("#cccccc"));
        Drawable r7 = com.yy.base.utils.x0.e(R.drawable.bg_circle_color_cccccc);
        r7.setBounds(0, 0, com.yy.base.utils.w0.d(12.0f), com.yy.base.utils.w0.d(12.0f));
        this.b.y.setCompoundDrawables(r7, null, null, null);
    }

    public void cf(int r1, int r2) {
        this.l = r1;
        this.m = r2;
        this.b.o.setMaxContentLength(r1);
        this.b.o.setMaxInputLine(this.m);
    }

    public void ef(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "city");
        this.b.s.setText(r3);
        this.b.s.setCompoundDrawablePadding(com.yy.base.utils.w0.d(3.0f));
        if (r4 == false) goto L8;
        YYImageView r5 = this.b.t;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mPublishLocationClose");
        if (r5.getVisibility() == 0) goto L7;
        r5.setVisibility(0);
    L7:
        this.b.s.setTextColor(com.yy.base.utils.x0.b(R.color.c_ffc102));
        this.b.s.setCompoundDrawablesRelativeWithIntrinsicBounds(com.yy.base.utils.x0.e(R.drawable.bbs_publish_location_map_enable), null, null, null);
        return;
    L8:
        this.b.s.setTextColor(com.yy.base.utils.x0.b(R.color.color_cccccc));
        this.b.s.setCompoundDrawablesRelativeWithIntrinsicBounds(com.yy.base.utils.x0.e(R.drawable.bbs_publish_location_map_disable), null, null, null);
        YYImageView r6 = this.b.t;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mPublishLocationClose");
        if (r6.getVisibility() == 8) goto L13;
        r6.setVisibility(8);
        return;
    }

    public void ff(@NotNull List<Object> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        de();
        YYRecyclerView r0 = this.b.w;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mPublishPhotos");
        if (r0.getVisibility() == 0) goto L6;
        r0.setVisibility(0);
    L6:
        if (this.g == false) goto L10;
        CardView r1 = this.b.C;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mPublishVideoLayout");
        if (r1.getVisibility() == 8) goto L10;
        r1.setVisibility(8);
    L10:
        this.d.y(r4);
        this.d.notifyDataSetChanged();
        this.a.onContentChange();
        Be();
    }

    @NotNull
    public final List<MentionEditText.a> getEditAtList() {
        return this.b.o.getAtList();
    }

    @NotNull
    public final me.drakeet.multitype.f getMAdapter() {
        return this.d;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        YYTextView r0 = this.b.x;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mPublishPost");
        return r0;
    }

    public boolean getPublishActivatedState() {
        return this.b.x.isActivated();
    }

    @NotNull
    public String getPublishTopicContent() {
        return this.b.o.getContentExclusiveMentionList();
    }

    @NotNull
    public String getTagText() {
        List<String> r0 = this.b.o.z(true);
        if ((true ^ r0.isEmpty()) == true) goto L5;
        return "";
    L5:
        return r0.get(0);
    }

    @NotNull
    public String getTopicContent() {
        Editable r0 = this.b.o.getEditableText();
        if (r0 == null) goto L6;
        String r1 = r0.toString();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @NotNull
    public final String getTopicText() {
        return this.b.o.getTopicText();
    }

    public void hf(@NotNull List<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "tagBeanList");
        me.drakeet.multitype.f r0 = this.z;
        if (r0 == null) goto L6;
        r0.y(r2);
        r0.notifyDataSetChanged();
        m717if();
        return;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    public void jf(int r4) {
        if (this.w != r4) goto L5;
        return;
    L5:
        RecyclerView.Adapter r0 = this.b.g.getAdapter();
        if (r0 == null) goto L8;
        r0.notifyItemChanged(this.w, Boolean.FALSE);
    L8:
        this.w = r4;
        RecyclerView.Adapter r5 = this.b.g.getAdapter();
        if (r5 == null) goto L12;
        r5.notifyItemChanged(this.w, Boolean.TRUE);
        return;
    }

    public final void kf(boolean r6, int r7) {
        if (r6 == true) goto L15;
        if (r7 == 1) goto L7;
    L12:
        Group r8 = this.b.z;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.mPublishSyncView");
        if (r8.getVisibility() == 8) goto L23;
        r8.setVisibility(8);
        return;
    L23:
        return;
    L7:
        if (com.yy.base.utils.d1.g("key_channel_synchronized_bbs", true) == true) goto L9;
    L11:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "synchro_but_show"));
        Drawable r9 = com.yy.base.utils.x0.e(R.drawable.bg_circle_color_cccccc);
        r9.setBounds(0, 0, com.yy.base.utils.w0.d(12.0f), com.yy.base.utils.w0.d(12.0f));
        this.b.y.setCompoundDrawables(r9, null, null, null);
        this.b.y.setOnClickListener(new t0(this));
        goto L12
    L9:
        if (this.b.y.getVisibility() != 0) goto L11;
        com.yy.base.taskexecutor.u.X(new k(this), 1000);
        goto L11
    L15:
        YYTextView r10 = this.b.y;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.mPublishSyncChannel");
        if (r10.getVisibility() == 8) goto L18;
        r10.setVisibility(8);
    L18:
        CheckBox r11 = this.b.I;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.onlySyncChannel");
        if (r11.getVisibility() == 0) goto L21;
        r11.setVisibility(0);
    L21:
        this.b.I.setChecked(true);
        this.r = 0;
        this.a.onPublishSyncMethod(0);
        this.b.I.setOnCheckedChangeListener(new u0(this));
    }

    public void nf(boolean r1) {
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        com.yy.appbase.util.n.d(this.b.o, this.o);
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        com.yy.appbase.util.n.c(this.b.o, this.o);
        this.o.g(null);
        this.o.e();
        com.yy.base.logger.m.l("PublishWindow", "onDetached!", new Object[0]);
    }

    public void setContentTopic(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "topic");
        this.s = r5;
        this.b.o.x();
        if (kotlin.text.h.P(r5, "#", false, 2, null) == false) goto L5;
        ScrollMentionEditText r0 = this.b.o;
        String r1 = String.valueOf(r5);
    L6:
        r0.setTopicText(r1);
        Editable r2 = this.b.o.getText();
        this.b.o.setText(r5 + ' ' + r2);
        this.a.onTagAdded(r5);
        return;
    L5:
        r0 = this.b.o;
        r1 = '#' + r5;
        goto L6
    }

    public void setEnableChangeTag(boolean r3) {
        this.q = r3;
        YYImageView r0 = this.b.A;
        if (r3 == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        this.b.o.setEnableDelRange(r3);
        return;
    L5:
        r1 = 8;
        goto L6
    }

    public final void setHasAlbumEntry(boolean r3) {
        if (r3 == false) goto L5;
        YYFrameLayout r4 = this.b.v;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.mPublishMediaLayout");
        com.yy.weight.extensions.k.Y(r4);
        YYImageView r5 = this.b.r;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mPublishImageIcon");
        com.yy.weight.extensions.k.Y(r5);
        return;
    L5:
        YYFrameLayout r6 = this.b.v;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mPublishMediaLayout");
        com.yy.weight.extensions.k.E(r6);
        YYImageView r7 = this.b.r;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mPublishImageIcon");
        com.yy.weight.extensions.k.J(r7);
    }

    public void setHasDefaultTag(boolean r1) {
        this.v = r1;
    }

    public void setTagFromDraft(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "topic");
        this.s = r5;
        if (kotlin.text.h.P(r5, "#", false, 2, null) == false) goto L5;
        ScrollMentionEditText r0 = this.b.o;
        String r6 = String.valueOf(r5);
    L6:
        r0.setToipcFromDraft(r6);
        return;
    L5:
        r0 = this.b.o;
        r6 = '#' + r5;
        goto L6
    }

    @SuppressLint({"SetTextI18n"})
    public final int xd(long r11, @NotNull String r13, int r14) {
        Intrinsics.checkNotNullParameter(r13, "atNick");
        if (r14 == 2) goto L5;
    L15:
        CharSequence r15 = "";
    L17:
        if (this.b.o.getText() == null) goto L27;
        Editable r2 = this.b.o.getText();
        Intrinsics.e(r2);
        if (r2.length() <= 0) goto L21;
        boolean r3 = true;
    L22:
        if (r3 == false) goto L27;
        if (com.yy.base.utils.r.e(r15) == false) goto L26;
        Editable r4 = this.b.o.getText();
        Intrinsics.e(r4);
        int r5 = r4.length();
    L28:
        this.b.o.E(r5, ('@' + r13).length() + 1, r13, r11);
        this.b.o.setNeedFreshAtIndex(false);
        if (com.yy.base.utils.r.e(r15) == false) goto L31;
        ScrollMentionEditText r12 = this.b.o;
        String r16 = this.b.o.getText() + '@' + r13 + ' ';
    L32:
        r12.setText(r16);
        return r5;
    L31:
        r12 = this.b.o;
        r16 = r15 + '@' + r13 + ' ';
        goto L32
    L26:
        r5 = r15.length();
        goto L28
    L21:
        r3 = false;
    L27:
        r5 = 0;
        goto L28
    L5:
        if (this.b.o.getText() == null) goto L15;
        Editable r17 = this.b.o.getText();
        Intrinsics.e(r17);
        if (r17.length() <= 0) goto L9;
        boolean r18 = true;
    L10:
        if (r18 == false) goto L15;
        Editable r19 = this.b.o.getText();
        Intrinsics.e(r19);
        if (r19.length() <= 1) goto L14;
        Editable r110 = this.b.o.getText();
        Intrinsics.e(r110);
        Editable r6 = this.b.o.getText();
        Intrinsics.e(r6);
        r15 = r110.subSequence(0, r6.length() - 1);
        goto L17
    L14:
        Editable r111 = this.b.o.getText();
        Intrinsics.e(r111);
        r111.clear();
        goto L15
    L9:
        r18 = false;
        goto L10
    }

    public final void xe(boolean r4, int r5) {
        if (getVisibility() != 4) goto L5;
        return;
    L5:
        if (getVisibility() == 8) goto L17;
        this.n = r4;
        k2 r1 = this.b;
        if (r4 == false) goto L10;
        r1.b.fullScroll(130);
        this.b.x.setVisibility(4);
        this.b.n.setVisibility(0);
        this.b.o.requestFocus();
    L12:
        if (this.p == false) goto L16;
        df(!r4);
        return;
    L16:
        return;
    L10:
        r1.x.setVisibility(0);
        this.b.n.setVisibility(4);
        this.b.b.fullScroll(33);
        goto L12
    }

    public void yd(int r2) {
        this.d.notifyItemRemoved(r2);
        Be();
    }

    public void zd() {
        this.u = true;
        setContentTopic('#' + com.yy.base.utils.x0.k(R.string.bbs_mtv_tag_name));
        this.b.A.setVisibility(8);
        this.b.o.setEnableDelRange(false);
        Cd();
        this.a.freshMTVTagBean();
    }

    public final void ze(@Nullable String r2) {
        if (com.yy.base.utils.r.e(r2) == true) goto L6;
        this.b.o.append(r2);
        return;
    }
}
