package com.yy.hiyo.channel.plugins.party3d.setting;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.bubble.BubbleFrameLayout;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SettingMenuView extends BubbleFrameLayout {

    @NotNull
    private final me.drakeet.multitype.f b;

    @NotNull
    private final com.yy.hiyo.channel.plugins.party3d.databinding.o c;

    @Nullable
    private a d;

    public interface a {
        void a();

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();

        void h();
    }

    public static final class b extends BaseItemBinder.a<p> {

        @NotNull
        private final YYImageView b;

        @NotNull
        private final YYTextView c;

        @NotNull
        private final View d;

        public b(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            View r0 = r3.findViewById(R.id.iv_icon);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_icon)");
            this.b = (YYImageView) r0;
            View r1 = r3.findViewById(R.id.tv_text);
            Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_text)");
            this.c = (YYTextView) r1;
            View r4 = r3.findViewById(R.id.red_dot);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.red_dot)");
            this.d = r4;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void setData(Object r1) {
            v((p) r1);
        }

        public void v(@NotNull p r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            super.setData(r3);
            this.b.setImageResource(r3.a());
            this.c.setText(x0.k(r3.c()));
            View r0 = this.d;
            if (r3.b() == false) goto L5;
            int r1 = 0;
        L6:
            r0.setVisibility(r1);
            this.itemView.setEnabled(r3.e());
            if (r3.e() == false) goto L9;
            YYTextView r4 = this.c;
            float r2 = 1.0f;
        L10:
            r4.setAlpha(r2);
            return;
        L9:
            r4 = this.c;
            r2 = 0.3f;
            goto L10
        L5:
            r1 = 8;
            goto L6
        }
    }

    public static final class c extends BaseItemBinder<p, b> {
        final /* synthetic */ SettingMenuView b;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[Type.values().length];
                r0[Type.REPORT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
            L23:
                r0[Type.ROOM_NAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
            L35:
                r0[Type.ROOM_COVER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
            L25:
                r0[Type.MUSIC.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
            L27:
                r0[Type.DEBUG.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
            L21:
                r0[Type.SWITCH_SCENE.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
            L29:
                r0[Type.SOLO_SHOW.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
            L31:
                r0[Type.RESET_SCORE.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
            L11:
                a = r0;
            }
        }

        c(SettingMenuView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(b r0, SettingMenuView r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(b r0, SettingMenuView r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "$this_apply");
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Type r3 = r0.getData().d();
            switch(a.a[r3.ordinal()]) {
                case 1: goto L26;
                case 2: goto L23;
                case 3: goto L20;
                case 4: goto L17;
                case 5: goto L14;
                case 6: goto L11;
                case 7: goto L8;
                case 8: goto L5;
                default: goto L45;
            };
        L5:
            a r4 = r1.getClickListener();
            if (r4 == null) goto L30;
            r4.f();
            return;
        L30:
            return;
        L8:
            a r5 = r1.getClickListener();
            if (r5 == null) goto L32;
            r5.h();
            return;
        L32:
            return;
        L11:
            a r6 = r1.getClickListener();
            if (r6 == null) goto L34;
            r6.c();
            return;
        L34:
            return;
        L14:
            a r7 = r1.getClickListener();
            if (r7 == null) goto L36;
            r7.b();
            return;
        L36:
            return;
        L17:
            a r8 = r1.getClickListener();
            if (r8 == null) goto L38;
            r8.e();
            return;
        L38:
            return;
        L20:
            a r9 = r1.getClickListener();
            if (r9 == null) goto L40;
            r9.g();
            return;
        L40:
            return;
        L23:
            a r10 = r1.getClickListener();
            if (r10 == null) goto L42;
            r10.a();
            return;
        L42:
            return;
        L26:
            a r11 = r1.getClickListener();
            if (r11 == null) goto L44;
            r11.d();
            return;
        L44:
            return;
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
        protected b r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_party3d_setting_menu_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(\n        …                        )");
            final b r0 = new b(r5);
            final SettingMenuView r6 = this.b;
            r0.u(new q(r0, r6));
            return r0;
        }
    }

    @JvmOverloads
    public SettingMenuView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public SettingMenuView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.b = new me.drakeet.multitype.f();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.party3d.databinding.o r8 = com.yy.hiyo.channel.plugins.party3d.databinding.o.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…tingMenuBinding::inflate)");
        this.c = r8;
        jc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.party3d.databinding.o.b(r9, this);
        goto L7
    }

    public /* synthetic */ SettingMenuView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void jc() {
        this.b.w(p.class, new c(this));
        this.c.b.setAdapter(this.b);
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        r0.setOrientation(1);
        this.c.b.setLayoutManager(r0);
    }

    @Nullable
    public final a getClickListener() {
        return this.d;
    }

    @Override // com.yy.weight.bubble.BubbleFrameLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setClickListener(@Nullable a r1) {
        this.d = r1;
    }

    public final void setData(@NotNull List<p> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.b.y(r2);
        this.b.notifyDataSetChanged();
    }
}
