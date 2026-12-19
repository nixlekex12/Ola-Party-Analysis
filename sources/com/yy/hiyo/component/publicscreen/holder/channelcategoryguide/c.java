package com.yy.hiyo.component.publicscreen.holder.channelcategoryguide;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.categorysettingguide.CategoryStatusKvoData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends BaseVH<CategoryStatusKvoData> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final Function1<CategoryStatusKvoData, Unit> d;

    @NotNull
    private final Function0<Boolean> f;

    @NotNull
    private YYImageView g;

    @NotNull
    private YYTextView h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.holder.channelcategoryguide.c$a$a, reason: collision with other inner class name */
        public static final class C1787a extends BaseItemBinder<CategoryStatusKvoData, c> {
            final /* synthetic */ Function1<CategoryStatusKvoData, Unit> b;
            final /* synthetic */ Function0<Boolean> c;

            /* JADX WARN: Multi-variable type inference failed */
            C1787a(Function1<? super CategoryStatusKvoData, Unit> r1, Function0<Boolean> r2) {
                this.b = r1;
                this.c = r2;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected c q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_channel_category_setting, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new c(r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<CategoryStatusKvoData, c> a(@NotNull Function1<? super CategoryStatusKvoData, Unit> r2, @NotNull Function0<Boolean> r3) {
            Intrinsics.checkNotNullParameter(r2, "onClick");
            Intrinsics.checkNotNullParameter(r3, "hasSetCategory");
            return new C1787a(r2, r3);
        }
    }

    static {
        i = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull View r3, @NotNull Function1<? super CategoryStatusKvoData, Unit> r4, @NotNull Function0<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "onClick");
        Intrinsics.checkNotNullParameter(r5, "hasSetCategory");
        super(r3, null, 2, null);
        this.d = r4;
        this.f = r5;
        View r6 = r3.findViewById(R.id.ivIcon);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.ivIcon)");
        this.g = (YYImageView) r6;
        View r7 = r3.findViewById(R.id.tvCategory);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tvCategory)");
        this.h = (YYTextView) r7;
        r3.setOnClickListener(new b(this));
    }

    public static /* synthetic */ void w(c r0, View r1) {
        x(r0, r1);
    }

    private static final void x(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.f.invoke().booleanValue() == false) goto L5;
        return;
    L5:
        Object r3 = r2.getTag();
        if (r3 == null) goto L9;
        r1.d.invoke((CategoryStatusKvoData) r3);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((CategoryStatusKvoData) r1);
    }

    public void y(@NotNull CategoryStatusKvoData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.itemView.setTag(r4);
        String r1 = "#333333";
        float r2 = 1.0f;
        if (this.f.invoke().booleanValue() == true) goto L5;
        View r0 = this.itemView;
    L9:
        r0.setAlpha(r2);
        YYTextView r3 = this.h;
    L10:
        r3.setTextColor(Color.parseColor(r1));
        GroupChatClassificationData r5 = r4.getCategoryData();
        if (r5 == null) goto L14;
        com.yy.base.imageloader.g.Q(this.g, r5.getItemIcon());
        this.h.setText(r5.getName());
        return;
    L14:
        return;
    L5:
        if (r4.isSelect() == false) goto L7;
        this.itemView.setAlpha(1.0f);
        this.itemView.setBackgroundResource(R.drawable.bg_1affc102_stroke_ffc102_50dp);
        r3 = this.h;
        r1 = "#FFC102";
        goto L10
    L7:
        r0 = this.itemView;
        r2 = 0.4f;
        goto L9
    }
}
