package com.yy.hiyo.emotion.base.container.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.container.EmotionBean;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class f extends BaseItemBinder.ViewHolder<EmotionBean> {

    @NotNull
    public static final a g = null;

    @Nullable
    private final List<EmotionBottomRecy.b> b;

    @NotNull
    private final RecycleImageView c;

    @NotNull
    private final YYView d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.emotion.base.container.widget.f$a$a, reason: collision with other inner class name */
        public static final class C1807a extends BaseItemBinder<EmotionBean, f> {
            final /* synthetic */ List<EmotionBottomRecy.b> b;

            C1807a(List<EmotionBottomRecy.b> r1) {
                this.b = r1;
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
            protected f q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_emotion_bottom, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…on_bottom, parent, false)");
                return new f(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<EmotionBean, f> a(@NotNull Context r2, @Nullable List<EmotionBottomRecy.b> r3) {
            Intrinsics.checkNotNullParameter(r2, "mvpContext");
            return new C1807a(r3);
        }
    }

    static {
        g = new a(null);
    }

    public f(@NotNull View r2, @Nullable List<EmotionBottomRecy.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = r3;
        View r4 = r2.findViewById(R.id.imgEmotion);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.imgEmotion)");
        this.c = (RecycleImageView) r4;
        View r5 = r2.findViewById(R.id.redDot);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.redDot)");
        this.d = (YYView) r5;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        r2.setOnClickListener(new e(this));
    }

    public static /* synthetic */ void s(f r0, View r1) {
        t(r0, r1);
    }

    private static final void t(f r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        List<EmotionBottomRecy.b> r4 = r2.b;
        if (r4 == null) goto L8;
        Iterator<T> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        ((EmotionBottomRecy.b) r5.next()).r9(r2.getData().getPageEntity());
        goto L6
    L10:
        return;
    }

    @KvoMethodAnnotation(name = "key_red_dot", sourceClass = EmotionBean.class, thread = 1)
    public final void onRedDotChange(@Nullable com.yy.base.event.kvo.b r2) {
        if (r2 == null) goto L5;
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L5;
    L7:
        if (r3.booleanValue() == false) goto L9;
        YYView r4 = this.d;
        int r0 = 0;
    L10:
        r4.setVisibility(r0);
        return;
    L9:
        r4 = this.d;
        r0 = 8;
    L5:
        r3 = Boolean.FALSE;
        goto L7
    }

    @KvoMethodAnnotation(name = "key_selected_index", sourceClass = EmotionBean.class, thread = 1)
    public final void onSelectedIndexChange(@Nullable com.yy.base.event.kvo.b r2) {
        if (r2 == null) goto L4;
        Object r3 = (com.yy.hiyo.emotion.base.container.page.c) r2.o();
    L5:
        if (r3 != null) goto L8;
        r3 = -1;
    L8:
        if (Intrinsics.c(r3, getData().getPageEntity()) == false) goto L10;
        View r4 = this.itemView;
        int r0 = android.R.color.white;
    L11:
        r4.setBackgroundColor(x0.b(r0));
        return;
    L10:
        r4 = this.itemView;
        r0 = android.R.color.transparent;
        goto L11
    L4:
        r3 = null;
        goto L5
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(EmotionBean r1) {
        u(r1);
    }

    public void u(@NotNull EmotionBean r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.f.a();
        this.f.d(r3);
        g.R(this.c, r3.getPageEntity().c(), r3.getPageEntity().b());
    }
}
