package com.yy.voice.debug;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class d extends BaseItemBinder.ViewHolder<com.yy.voice.debug.b> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final YYTextView b;

    @NotNull
    private final View c;

    @NotNull
    private final YYLinearLayout d;

    @NotNull
    private final List<View> f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.voice.debug.d$a$a, reason: collision with other inner class name */
        public static final class C2715a extends BaseItemBinder<com.yy.voice.debug.b, d> {
            final /* synthetic */ Function2<Integer, com.yy.voice.debug.b, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C2715a(Function2<? super Integer, ? super com.yy.voice.debug.b, Unit> r1) {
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
            protected d q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_media_debug_info_view_holder, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…ew_holder, parent, false)");
                return new d(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.voice.debug.b, d> a(@NotNull Function2<? super Integer, ? super com.yy.voice.debug.b, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "onCollapsedListener");
            return new C2715a(r2);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Integer.valueOf(((MediaDebugInfoKey) ((Map.Entry) r1).getKey()).ordinal()), Integer.valueOf(((MediaDebugInfoKey) ((Map.Entry) r2).getKey()).ordinal()));
        }
    }

    static {
        g = new a(null);
    }

    public d(@NotNull View r3, @NotNull final Function2<? super Integer, ? super com.yy.voice.debug.b, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "onCollapsedListener");
        super(r3);
        View r0 = r3.findViewById(R.id.debugInfoItemTitle);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.debugInfoItemTitle)");
        this.b = (YYTextView) r0;
        View r1 = r3.findViewById(R.id.debugInfoItemCollapsedIcon);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.…bugInfoItemCollapsedIcon)");
        this.c = r1;
        View r5 = r3.findViewById(R.id.debugInfoItemParamContainer);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.…ugInfoItemParamContainer)");
        this.d = (YYLinearLayout) r5;
        this.f = new ArrayList();
        r1.setOnClickListener(new c(this, r4));
    }

    public static /* synthetic */ void s(d r0, Function2 r1, View r2) {
        t(r0, r1, r2);
    }

    private static final void t(d r2, Function2 r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$onCollapsedListener");
        com.yy.voice.debug.b r5 = r2.getData();
        if (r5 != null) goto L5;
        return;
    L5:
        Integer r6 = Integer.valueOf(r2.getAdapterPosition());
        if (r6.intValue() == (-1)) goto L8;
        boolean r0 = true;
    L9:
        if (r0 == true) goto L12;
        r6 = null;
    L12:
        if (r6 == null) goto L15;
        r3.invoke(Integer.valueOf(r6.intValue()), r5);
        return;
    L15:
        return;
    L8:
        r0 = false;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.voice.debug.b r1) {
        u(r1);
    }

    public void u(@NotNull com.yy.voice.debug.b r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        this.b.setText(r7.b().get(MediaDebugInfoKey.IDENTITY));
        int r0 = this.d.getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        List<View> r3 = this.f;
        View r4 = this.d.getChildAt(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "paramContainer.getChildAt(i)");
        r3.add(r4);
        r2 = r2 + 1;
        goto L3
    L5:
        this.d.removeAllViews();
        if (r7.a() == true) goto L19;
        this.c.setRotation(0.0f);
        Set<Map.Entry<MediaDebugInfoKey, String>> r8 = r7.b().entrySet();
        Intrinsics.checkNotNullExpressionValue(r8, "data.mediaDebugInfo.entries");
        Iterator r9 = r.J0(r8, new b()).iterator();
    L9:
        if (r9.hasNext() == false) goto L27;
        Map.Entry r1 = (Map.Entry) r9.next();
        if (r1.getKey() == MediaDebugInfoKey.IDENTITY) goto L9;
        List<View> r5 = this.f;
        if (r5.isEmpty() == false) goto L15;
        View r6 = null;
    L16:
        if (r6 != null) goto L18;
        r6 = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.item_media_debug_info_param_view, this.d, false);
    L18:
        YYTextView r10 = (YYTextView) r6.findViewById(R.id.debugInfoParamKey);
        YYTextView r11 = (YYTextView) r6.findViewById(R.id.debugInfoParamValue);
        r10.setText(((MediaDebugInfoKey) r1.getKey()).getKeyName());
        r11.setText((CharSequence) r1.getValue());
        this.d.addView(r6);
        goto L9
    L15:
        r6 = r5.remove(r.o(r5));
        goto L16
    L27:
        return;
    L19:
        this.c.setRotation(180.0f);
    }
}
