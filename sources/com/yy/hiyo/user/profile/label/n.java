package com.yy.hiyo.user.profile.label;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.user.profile.adapter.ProfileLabelSelectedAdapter;
import com.yy.hiyo.user.profile.adapter.ProfileLabelUnSelectedAdapter;
import com.yy.hiyo.user.profile.k2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class n extends YYLinearLayout {

    @NotNull
    public static final a i = null;

    @NotNull
    private final ArrayList<ProfileLabel> a;

    @Nullable
    private ProfileLabelUnSelectedAdapter b;

    @Nullable
    private ProfileLabelSelectedAdapter c;

    @Nullable
    private b d;

    @NotNull
    private final ArrayList<ProfileLabel> f;

    @NotNull
    private HashMap<String, Integer> g;

    @NotNull
    private final com.yy.hiyo.user.databinding.h h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void B4(@NotNull ProfileLabel r1);

        void ZG(@NotNull ProfileLabel r1);

        void f();

        void wL();
    }

    public static final class c extends RecyclerView.l {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.top = CommonExtensionsKt.d(8).intValue();
            r2.left = CommonExtensionsKt.d(8).intValue();
        }
    }

    static {
        i = new a(null);
    }

    public n(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "mContext");
        super(r5);
        this.a = new ArrayList();
        this.f = new ArrayList();
        this.g = new HashMap();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.user.databinding.h r7 = com.yy.hiyo.user.databinding.h.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…nalLabelBinding::inflate)");
        this.h = r7;
        this.b = new ProfileLabelUnSelectedAdapter(this.a);
        r7.d.setLayoutManager(new FlexboxLayoutManager(getContext()));
        r7.d.setAdapter(this.b);
        r7.d.addItemDecoration(new c());
        this.c = new ProfileLabelSelectedAdapter(this.f);
        r7.c.setLayoutManager(new FlexboxLayoutManager(getContext()));
        r7.c.setAdapter(this.c);
        r7.c.addItemDecoration(new c());
        ProfileLabelUnSelectedAdapter r0 = this.b;
        if (r0 == null) goto L11;
        r0.setOnItemClickListener(new j(this));
    L11:
        ProfileLabelSelectedAdapter r1 = this.c;
        if (r1 == null) goto L15;
        r1.setOnItemClickListener(new k(this));
    L15:
        r7.f.setOnClickListener(new l(this));
        r7.b.setOnClickListener(new m(this));
        setBackgroundColor(x0.b(R.color.white));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.user.databinding.h.c(r8, this, true);
        goto L7
    }

    private static final void A(n r6, BaseQuickAdapter r7, View r8, int r9) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r6.f.size() < 10) goto L5;
        ToastUtils.q(r6.getContext(), x0.l(R.string.tips_label_count, new Object[]{10}), 1);
        return;
    L5:
        if (r6.a.get(r9).getType() == 0) goto L30;
        ProfileLabel r10 = r6.a.get(r9);
        Intrinsics.checkNotNullExpressionValue(r10, "mDataList[position]");
        ProfileLabel r11 = r10;
        r6.a.remove(r9);
        ProfileLabelUnSelectedAdapter r0 = r6.b;
        if (r0 == null) goto L9;
        r0.notifyItemRemoved(r9);
    L9:
        r6.f.add(r11);
        ProfileLabelSelectedAdapter r12 = r6.c;
        if (r12 == null) goto L12;
        r12.notifyItemInserted(r6.a.size() - 1);
    L12:
        b r13 = r6.d;
        if (r13 == null) goto L15;
        r13.B4(r11);
    L15:
        r6.F();
        Integer r14 = r6.g.get(r11.getCategory());
        if (r14 == null) goto L31;
        Iterator<Map.Entry<String, Integer>> r1 = r6.g.entrySet().iterator();
    L19:
        if (r1.hasNext() == false) goto L24;
        Map.Entry<String, Integer> r2 = r1.next();
        int r3 = r2.getValue().intValue();
        if (r3 <= r14.intValue()) goto L23;
        r6.g.put(r2.getKey(), Integer.valueOf(r3 - 1));
    L23:
        com.yy.base.logger.m.d("ProfileLabelView", r2.getKey() + ':' + r2.getValue().intValue(), new Object[0]);
        goto L19
    L24:
        HashMap<String, Integer> r15 = r6.g;
        String r16 = r11.getCategory();
        Intrinsics.checkNotNullExpressionValue(r16, "profileLabel.category");
        r15.put(r16, Integer.valueOf(r14.intValue() - 1));
        return;
    L31:
        return;
    }

    private static final void B(n r0, BaseQuickAdapter r1, View r2, int r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ProfileLabel r4 = r0.f.get(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "mSelectedDataList[position]");
        ProfileLabel r5 = r4;
        r0.f.remove(r3);
        ProfileLabelSelectedAdapter r6 = r0.c;
        if (r6 == null) goto L5;
        r6.notifyItemRemoved(r3);
    L5:
        int r7 = r0.E(r5);
        r0.a.add(r7, r5);
        ProfileLabelUnSelectedAdapter r8 = r0.b;
        if (r8 == null) goto L8;
        r8.notifyItemInserted(r7);
    L8:
        b r9 = r0.d;
        if (r9 == null) goto L11;
        r9.ZG(r5);
    L11:
        r0.F();
    }

    private static final void C(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.d;
        if (r2 == null) goto L5;
        r2.wL();
    L5:
        k2.k(r0.f.size());
        k2.i(7);
    }

    private static final void D(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.d;
        if (r2 == null) goto L5;
        r2.f();
    L5:
        k2.h(7);
    }

    private final int E(ProfileLabel r9) {
        Integer r0 = this.g.get(r9.getCategory());
        com.yy.base.logger.m.d("ProfileLabelView", "position:" + r0, new Object[0]);
        if (r0 == null) goto L16;
        Integer r1 = r0;
        if (r1.intValue() > this.a.size()) goto L16;
        Iterator<Map.Entry<String, Integer>> r2 = this.g.entrySet().iterator();
    L8:
        if (r2.hasNext() == false) goto L13;
        Map.Entry<String, Integer> r3 = r2.next();
        if (r3.getValue().intValue() <= r1.intValue()) goto L12;
        this.g.put(r3.getKey(), Integer.valueOf(r3.getValue().intValue() + 1));
    L12:
        com.yy.base.logger.m.d("ProfileLabelView", r3.getKey() + ':' + r3.getValue().intValue(), new Object[0]);
        goto L8
    L13:
        HashMap<String, Integer> r4 = this.g;
        String r10 = r9.getCategory();
        Intrinsics.checkNotNullExpressionValue(r10, "profileLabel.category");
        r4.put(r10, Integer.valueOf(r1.intValue() + 1));
        return r1.intValue();
    L16:
        return this.a.size();
    }

    private final void F() {
        this.h.g.setText(x0.l(R.string.profile_label_selected, new Object[]{Integer.valueOf(this.f.size()), 10}));
    }

    public static /* synthetic */ void r(n r0, BaseQuickAdapter r1, View r2, int r3) {
        A(r0, r1, r2, r3);
    }

    public static /* synthetic */ void s(n r0, View r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void u(n r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void z(n r0, BaseQuickAdapter r1, View r2, int r3) {
        B(r0, r1, r2, r3);
    }

    @NotNull
    public final ArrayList<ProfileLabel> getMSelectedDataList() {
        return this.f;
    }

    @NotNull
    public final HashMap<String, Integer> getMap() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCategoryList(@NotNull List<? extends ProfileLabel> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.a.clear();
        this.a.addAll(r2);
        ProfileLabelUnSelectedAdapter r3 = this.b;
        if (r3 == null) goto L6;
        r3.notifyDataSetChanged();
        return;
    }

    public final void setMap(@NotNull HashMap<String, Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void setProfileLabelViewListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }

    public final void setSelectedList(@NotNull List<? extends ProfileLabel> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.f.clear();
        this.f.addAll(r2);
        F();
        ProfileLabelSelectedAdapter r3 = this.c;
        if (r3 == null) goto L6;
        r3.notifyDataSetChanged();
        return;
    }
}
