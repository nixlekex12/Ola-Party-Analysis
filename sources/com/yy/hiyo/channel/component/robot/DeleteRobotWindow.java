package com.yy.hiyo.channel.component.robot;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.r;
import com.yy.hiyo.channel.databinding.e4;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DeleteRobotWindow extends DefaultWindow {

    @NotNull
    private final c a;

    @NotNull
    private final e4 b;

    @NotNull
    private final me.drakeet.multitype.f c;

    public static final class a extends BaseItemBinder<r, com.yy.hiyo.channel.component.robot.viewholder.c> {
        final /* synthetic */ DeleteRobotWindow b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.robot.DeleteRobotWindow$a$a, reason: collision with other inner class name */
        public static final class C1340a implements com.yy.hiyo.channel.component.robot.viewholder.c.a {
            final /* synthetic */ DeleteRobotWindow a;
            final /* synthetic */ r b;

            C1340a(DeleteRobotWindow r1, r r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.component.robot.viewholder.c.a
            public void s1(@NotNull r r3) {
                Intrinsics.checkNotNullParameter(r3, "robotInfo");
                c r4 = DeleteRobotWindow.wc(this.a);
                String r0 = this.b.a;
                Intrinsics.checkNotNullExpressionValue(r0, "item.robotId");
                r4.o6(r0);
            }
        }

        a(DeleteRobotWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(DeleteRobotWindow r0, r r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(DeleteRobotWindow r0, r r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            DeleteRobotWindow.wc(r0).jh(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.component.robot.viewholder.c) r1, (r) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, r r2) {
            r((com.yy.hiyo.channel.component.robot.viewholder.c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.component.robot.viewholder.c r3, @NotNull final r r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final DeleteRobotWindow r0 = this.b;
            r3.u(new b(r0, r4));
            r3.y(new C1340a(this.b, r4));
        }

        @NotNull
        protected com.yy.hiyo.channel.component.robot.viewholder.c t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_added_robot);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….layout.item_added_robot)");
            return new com.yy.hiyo.channel.component.robot.viewholder.c(r5);
        }
    }

    public DeleteRobotWindow(@Nullable Context r5, @NotNull c r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r6, "iPresenter");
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
        e4 r11 = e4.c(r2, r8, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(\n        …inding::inflate\n        )");
        this.b = r11;
        this.c = new me.drakeet.multitype.f();
        initView();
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
        r11 = e4.c(r12, r8, r10);
        goto L15
    }

    private final void initView() {
        SimpleTitleBar r0 = this.b.b;
        r0.setLeftTitle(x0.k(R.string.robot_list_channel_group_window_title));
        r0.C3(R.drawable.icon_nav_back, new com.yy.hiyo.channel.component.robot.a(this));
        this.c.w(r.class, new a(this));
        this.b.c.setAdapter(this.c);
        this.b.c.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
    }

    public static /* synthetic */ void uc(DeleteRobotWindow r0, View r1) {
        xc(r0, r1);
    }

    public static final /* synthetic */ c wc(DeleteRobotWindow r0) {
        return r0.a;
    }

    private static final void xc(DeleteRobotWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.lm();
    }

    public final void Ac(@NotNull List<r> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.c.y(r2);
        this.c.notifyDataSetChanged();
    }
}
