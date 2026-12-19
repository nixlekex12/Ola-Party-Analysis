package com.yy.hiyo.channel.component.setting.window;

import android.app.Activity;
import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.o0;
import com.yy.hiyo.channel.databinding.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class CategorySettingWindow extends LifecycleWindow2 implements com.yy.appbase.room.b {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.controller.d.b f;

    @NotNull
    private final v g;
    private final com.yy.hiyo.channel.component.setting.viewmodel.a h;

    @NotNull
    private final CategoryAdapter i;

    @SourceDebugExtension
    private final class CategoryAdapter extends RecyclerView.Adapter<a> {

        @NotNull
        private final List<GroupChatClassificationData> i;
        private int j;
        final /* synthetic */ CategorySettingWindow k;

        public CategoryAdapter(CategorySettingWindow r1) {
            this.k = r1;
            this.i = new ArrayList();
        }

        @NotNull
        public final List<GroupChatClassificationData> getData() {
            return this.i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.i.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            r((a) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NotNull a r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            GroupChatClassificationData r0 = this.i.get(r5);
            boolean r2 = true;
            if (r5 == (this.i.size() - 1)) goto L6;
            r2 = false;
        L6:
            r4.u(r0, r2);
        }

        @NotNull
        public a s(@NotNull ViewGroup r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "parent");
            Context r0 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            o0 r7 = o0.c(r2, r5, false);     // Catch: Exception -> L5
        L7:
            final CategorySettingWindow r8 = this.k;
            Intrinsics.checkNotNullExpressionValue(r7, "it");
            a r1 = new a(r7);
            r1.v(new CategorySettingWindow$CategoryAdapter$onCreateViewHolder$2$1$1(this, r8));
            return r1;
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r0, e);
            LayoutInflater r3 = LayoutInflater.from(r0);
            Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
            r7 = o0.c(r3, r5, false);
            goto L7
        }

        public final void t(int r1) {
            this.j = r1;
        }
    }

    private static final class a extends RecyclerView.a0 {

        @NotNull
        private final o0 b;

        @Nullable
        private Function1<? super Integer, Unit> c;

        public a(@NotNull o0 r2) {
            Intrinsics.checkNotNullParameter(r2, "binding");
            super(r2.b());
            this.b = r2;
            this.itemView.setOnClickListener(new d(this));
        }

        public static /* synthetic */ void s(a r0, View r1) {
            t(r0, r1);
        }

        private static final void t(a r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            int r3 = r1.getAdapterPosition();
            if (r3 == (-1)) goto L8;
            Function1<? super Integer, Unit> r4 = r1.c;
            if (r4 == null) goto L9;
            r4.invoke(Integer.valueOf(r3));
            return;
        L9:
            return;
        }

        public final void u(@NotNull GroupChatClassificationData r4, boolean r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            o0 r0 = this.b;
            int r1 = 4;
            if (r5 == false) goto L5;
            r0.c.setText(Html.fromHtml(x0.k(R.string.channel_change_category_bottom_tip)));
            r0.b.setVisibility(4);
            r0.d.setVisibility(4);
            return;
        L5:
            r0.c.setText(r4.getName());
            YYImageView r6 = r0.b;
            List<GroupChatClassificationData> r7 = r4.getSubClassification();
            if (r7 != null) goto L8;
        L11:
            boolean r8 = true;
        L12:
            if (r8 == true) goto L15;
            r1 = 0;
        L15:
            r6.setVisibility(r1);
            r0.d.setVisibility(0);
            return;
        L8:
            if (r7.isEmpty() == true) goto L11;
            r8 = false;
            goto L12
        }

        public final void v(@Nullable Function1<? super Integer, Unit> r1) {
            this.c = r1;
        }
    }

    public static abstract class b {

        public static final class a extends b {

            @NotNull
            private final List<GroupChatClassificationData> a;
            private final int b;

            public a(@NotNull List<GroupChatClassificationData> r2, int r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                super(null);
                this.a = r2;
                this.b = r3;
            }

            @NotNull
            public final List<GroupChatClassificationData> a() {
                return this.a;
            }

            public final int b() {
                return this.b;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.window.CategorySettingWindow$b$b, reason: collision with other inner class name */
        public static final class C1361b extends b {

            @NotNull
            public static final C1361b a = null;

            static {
                a = new C1361b();
            }

            private C1361b() {
                super(null);
            }
        }

        public static final class c extends b {

            @NotNull
            public static final c a = null;

            static {
                a = new c();
            }

            private c() {
                super(null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public CategorySettingWindow(@NotNull com.yy.hiyo.mvp.base.h r5, @NotNull com.yy.hiyo.channel.component.setting.controller.d r6, @NotNull com.yy.hiyo.channel.component.setting.controller.d.b r7) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        Intrinsics.checkNotNullParameter(r6, "categoryWindowController");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        super(r5, r6, "CategorySettingWindow");
        this.f = r7;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = true;
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        v r11 = v.c(r2, r8, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(\n        …inding::inflate\n        )");
        this.g = r11;
        com.yy.hiyo.channel.component.setting.viewmodel.a r12 = (com.yy.hiyo.channel.component.setting.viewmodel.a) wc(com.yy.hiyo.channel.component.setting.viewmodel.a.class);
        r12.ef(this.f.a(), this.f.b());
        com.yy.hiyo.channel.component.setting.controller.d.b r13 = this.f;
        if ((r13 instanceof com.yy.hiyo.channel.component.setting.controller.d.b.a) == false) goto L19;
        r12.bf();
    L21:
        this.h = r12;
        CategoryAdapter r14 = new CategoryAdapter(this);
        this.i = r14;
        final YYToolBar r0 = r11.d;
        r0.setNavigationOnClickListener(new com.yy.hiyo.channel.component.setting.window.a(r0));
        String r1 = x0.k(R.string.title_channel_group_category_choose);
        com.yy.hiyo.channel.component.setting.controller.d.b r4 = this.f;
        if ((r4 instanceof com.yy.hiyo.channel.component.setting.controller.d.b.a) == false) goto L25;
    L30:
        r0.setTitle(r1);
        YYRecyclerView r15 = r11.b;
        r15.setLayoutManager(new LinearLayoutManager(r15.getContext()));
        r15.setAdapter(r14);
        r12.af().j(this, new com.yy.hiyo.channel.component.setting.window.b(this));
        r12.Ze().j(this, new c(this));
        return;
    L25:
        if ((r4 instanceof com.yy.hiyo.channel.component.setting.controller.d.b.C1351b) == false) goto L33;
        String r16 = ((com.yy.hiyo.channel.component.setting.controller.d.b.C1351b) r4).d();
        if (r16 == null) goto L30;
        r1 = r16;
        goto L30
    L33:
        throw new NoWhenBranchMatchedException();
    L19:
        if ((r13 instanceof com.yy.hiyo.channel.component.setting.controller.d.b.C1351b) == false) goto L21;
        r12.cf(((com.yy.hiyo.channel.component.setting.controller.d.b.C1351b) r13).c(), ((com.yy.hiyo.channel.component.setting.controller.d.b.C1351b) this.f).e());
        goto L21
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r17 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");
        if (r8 != null) goto L14;
        r10 = false;
    L14:
        r11 = v.c(r17, r8, r10);
        goto L15
    }

    public static /* synthetic */ void Ac(YYToolBar r0, View r1) {
        Jc(r0, r1);
    }

    public static /* synthetic */ void Bc(CategorySettingWindow r0, Boolean r1) {
        Ec(r0, r1);
    }

    private static final void Cc(CategorySettingWindow r2, b r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (Intrinsics.c(r3, b.c.a) == false) goto L6;
        r2.g.c.showLoading();
        return;
    L6:
        if (Intrinsics.c(r3, b.C1361b.a) == false) goto L9;
        r2.g.c.showError();
        return;
    L9:
        if ((r3 instanceof b.a) == false) goto L14;
        CategoryAdapter r0 = r2.i;
        b.a r4 = (b.a) r3;
        r0.t(r4.b());
        r0.getData().clear();
        r0.getData().addAll(r4.a());
        r0.getData().add(new GroupChatClassificationData());
        r0.notifyDataSetChanged();
        r2.g.c.showContent();
        return;
    }

    private static final void Ec(CategorySettingWindow r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = Intrinsics.c(r2, Boolean.TRUE);
        com.yy.framework.core.ui.dialog.frame.h r4 = r1.getDialogLinkManager();
        if (r3 == false) goto L5;
        r4.x(new m0());
        return;
    L5:
        r4.a();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.controller.d.b Fc(CategorySettingWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.viewmodel.a Ic(CategorySettingWindow r0) {
        return r0.h;
    }

    private static final void Jc(YYToolBar r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_apply");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        if (r2 == null) goto L6;
        r2.onBackPressed();
        return;
    }

    public static /* synthetic */ void xc(CategorySettingWindow r0, b r1) {
        Cc(r0, r1);
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
