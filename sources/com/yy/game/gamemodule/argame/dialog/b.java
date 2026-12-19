package com.yy.game.gamemodule.argame.dialog;

import android.app.Dialog;
import android.graphics.Rect;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.game.gamemodule.argame.p;
import com.yy.hiyo.game.framework.bean.ShareParam;
import com.yy.weight.image.CircleImageView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements f {

    @NotNull
    private final com.yy.hiyo.share.base.c a;

    @Nullable
    private final p b;

    @NotNull
    private final me.drakeet.multitype.f c;

    public final class a extends RecyclerView.l {
        final /* synthetic */ b a;

        public a(b r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if (r4.getChildAdapterPosition(r3) != 0) goto L6;
            r2.left = w0.d(6.0f);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.argame.dialog.b$b, reason: collision with other inner class name */
    public static final class C0872b extends BaseItemBinder<com.yy.hiyo.share.base.a, BaseItemBinder.ViewHolder<com.yy.hiyo.share.base.a>> {
        final /* synthetic */ Dialog b;
        final /* synthetic */ b c;

        C0872b(Dialog r1, b r2) {
            this.b = r1;
            this.c = r2;
        }

        public static /* synthetic */ void q(Dialog r0, b r1, com.yy.hiyo.share.base.a r2, View r3) {
            s(r0, r1, r2, r3);
        }

        private static final void s(Dialog r2, b r3, com.yy.hiyo.share.base.a r4, View r5) {
            Intrinsics.checkNotNullParameter(r2, "$this_apply");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            Intrinsics.checkNotNullParameter(r4, "$item");
            r2.dismiss();
            p r6 = r3.b();
            if (r6 == null) goto L5;
            r6.Sx(r4);
        L5:
            com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20045485").p("function_id", "share_click");
            p r8 = r3.b();
            String r0 = null;
            if (r8 == null) goto L10;
            ShareParam r9 = r8.kA();
            if (r9 == null) goto L10;
            String r10 = r9.getGameId();
        L11:
            com.yy.yylite.commonbase.hiido.a r11 = r7.p("gid", r10);
            p r12 = r3.b();
            if (r12 == null) goto L16;
            ShareParam r13 = r12.kA();
            if (r13 == null) goto L16;
            r0 = Integer.valueOf(r13.getInnerMode()).toString();
        L16:
            i.O(r11.p("source", r0).p("share_click_source", "2").p("share_type", String.valueOf(r4.b())));
            return;
        L10:
            r10 = null;
            goto L11
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((BaseItemBinder.ViewHolder) r1, (com.yy.hiyo.share.base.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return n(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.share.base.a r2) {
            r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NotNull
        protected BaseItemBinder.ViewHolder<com.yy.hiyo.share.base.a> n(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            return new BaseItemBinder.ViewHolder(r3.inflate(R.layout.item_share_platform_with_name, r4, false));
        }

        protected void r(@NotNull BaseItemBinder.ViewHolder<com.yy.hiyo.share.base.a> r4, @NotNull final com.yy.hiyo.share.base.a r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            Intrinsics.checkNotNullParameter(r5, "item");
            super.l(r4, r5);
            CircleImageView r0 = (CircleImageView) r4.itemView.findViewById(R.id.ivIcon);
            if (r0 == null) goto L5;
            r0.setImageResource(com.yy.hiyo.share.base.utils.b.a.a(r5.b()));
        L5:
            YYTextView r1 = (YYTextView) r4.itemView.findViewById(R.id.tvName);
            if (r1 == null) goto L9;
            r1.setText(x0.k(com.yy.hiyo.share.base.utils.b.a.b(r5.b())));
        L9:
            View r6 = r4.itemView;
            final Dialog r2 = this.b;
            final b r3 = this.c;
            r6.setOnClickListener(new c(r2, r3, r5));
        }
    }

    public b(@NotNull com.yy.hiyo.share.base.c r2, @Nullable p r3) {
        Intrinsics.checkNotNullParameter(r2, "service");
        this.a = r2;
        this.b = r3;
        this.c = new me.drakeet.multitype.f();
    }

    public static /* synthetic */ String a() {
        return e();
    }

    private final void c(Dialog r4) {
        Window r0 = r4.getWindow();
        WindowManager.LayoutParams r1 = null;
        if (r0 == null) goto L7;
        WindowManager r2 = r0.getWindowManager();
        if (r2 == null) goto L7;
        Display r3 = r2.getDefaultDisplay();
    L8:
        Window r5 = r4.getWindow();
        if (r5 == null) goto L11;
        r1 = r5.getAttributes();
    L11:
        Intrinsics.e(r1);
        r1.gravity = 80;
        if (r3 == null) goto L14;
        r1.width = r3.getWidth() * 1;
    L14:
        Window r6 = r4.getWindow();
        Intrinsics.e(r6);
        r6.setAttributes(r1);
        Window r7 = r4.getWindow();
        Intrinsics.e(r7);
        r7.clearFlags(131072);
        Window r8 = r4.getWindow();
        Intrinsics.e(r8);
        r8.setSoftInputMode(4);
        return;
    L7:
        r3 = null;
        goto L8
    }

    private final void d() {
        List<com.yy.hiyo.share.base.a> r0 = this.a.r0(new com.yy.game.gamemodule.argame.dialog.a());
        this.c.y(r0);
        this.c.notifyDataSetChanged();
    }

    private static final String e() {
        return "game_video_share";
    }

    @Nullable
    public final p b() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.y0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r5) {
        if (r5 == null) goto L5;
        com.yy.game.databinding.c r0 = com.yy.game.databinding.c.c(r5.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(layoutInflater)");
        r5.setContentView(r0.b());
        c(r5);
        this.c.w(com.yy.hiyo.share.base.a.class, new C0872b(r5, this));
        r0.b.addItemDecoration(new a(this));
        r0.b.setAdapter(this.c);
        d();
        return;
    }
}
