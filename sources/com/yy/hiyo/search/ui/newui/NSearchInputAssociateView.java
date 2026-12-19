package com.yy.hiyo.search.ui.newui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import common.Page;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.csearch.SearchWordReq;
import net.ihago.channel.srv.csearch.SearchWordRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"NotifyDataSetChanged"})
public final class NSearchInputAssociateView extends YYLinearLayout {

    @NotNull
    public static final b i = null;

    @NotNull
    private final Map<String, List<String>> a;

    @Nullable
    private a b;

    @NotNull
    private final YYRecyclerView c;

    @NotNull
    private RecyclerView.Adapter<c> d;
    private volatile boolean f;

    @NotNull
    private String g;

    @NotNull
    private ArrayList<String> h;

    public interface a {
        void a(@NotNull String r1);
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c extends RecyclerView.a0 {

        @NotNull
        private final a b;
        private final YYTextView c;

        @Nullable
        private String d;

        public c(@NotNull View r2, @NotNull a r3) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            Intrinsics.checkNotNullParameter(r3, "mClickListener");
            super(r2);
            this.b = r3;
            this.c = (YYTextView) r2.findViewById(R.id.nsai_text);
            r2.setOnClickListener(new h0(this));
        }

        public static /* synthetic */ void s(c r0, View r1) {
            t(r0, r1);
        }

        private static final void t(c r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            String r4 = r2.d;
            if (r4 == null) goto L6;
            r2.b.a(r4);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "search_but_click").p("search_word", r4).p("search_word_type", "2"));
            return;
        }

        public final void u(int r4, @NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r6, "searchKeyWords");
            this.d = r5;
            this.c.setText(com.yy.hiyo.search.base.d.a.d(r5, r6, -15000805, com.yy.base.utils.x0.b(R.color.color_ffc102)));
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<SearchWordRes> {
        final /* synthetic */ String d;
        final /* synthetic */ NSearchInputAssociateView f;

        d(String r1, NSearchInputAssociateView r2) {
            this.d = r1;
            this.f = r2;
        }

        public static /* synthetic */ void m(String r0, NSearchInputAssociateView r1) {
            s(r0, r1);
        }

        public static /* synthetic */ void n(String r0, NSearchInputAssociateView r1) {
            r(r0, r1);
        }

        public static /* synthetic */ void o(long r0, NSearchInputAssociateView r2, String r3, SearchWordRes r4) {
            q(r0, r2, r3, r4);
        }

        private static final void q(long r3, NSearchInputAssociateView r5, String r6, SearchWordRes r7) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            Intrinsics.checkNotNullParameter(r6, "$searchContent");
            Intrinsics.checkNotNullParameter(r7, "$message");
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L10;
            ArrayList r4 = new ArrayList();
            List<String> r1 = r7.system_word;
            Intrinsics.checkNotNullExpressionValue(r1, "message.system_word");
            r4.addAll(r1);
            List<String> r8 = r7.user_word;
            Intrinsics.checkNotNullExpressionValue(r8, "message.user_word");
            r4.addAll(r8);
            NSearchInputAssociateView.D(r5).put(r6, r4);
            if (Intrinsics.c(r6, NSearchInputAssociateView.F(r5)) == false) goto L16;
            NSearchInputAssociateView.E(r5).clear();
            NSearchInputAssociateView.E(r5).addAll(r4);
            NSearchInputAssociateView.C(r5).notifyDataSetChanged();
            if ((!NSearchInputAssociateView.E(r5).isEmpty()) == true) goto L13;
        L14:
            r5.setVisibility(8);
            return;
        L13:
            r5.setVisibility(0);
            return;
        L16:
            return;
        L10:
            if (Intrinsics.c(r6, NSearchInputAssociateView.F(r5)) == true) goto L12;
            return;
        L12:
            if ((!NSearchInputAssociateView.E(r5).isEmpty()) == false) goto L14;
            goto L13
        }

        private static final void r(String r1, NSearchInputAssociateView r2) {
            Intrinsics.checkNotNullParameter(r1, "$searchContent");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (Intrinsics.c(r1, NSearchInputAssociateView.F(r2)) == true) goto L5;
            return;
        L5:
            if ((!NSearchInputAssociateView.E(r2).isEmpty()) == false) goto L7;
            int r3 = 0;
        L8:
            r2.setVisibility(r3);
            return;
        L7:
            r3 = 8;
            goto L8
        }

        private static final void s(String r1, NSearchInputAssociateView r2) {
            Intrinsics.checkNotNullParameter(r1, "$searchContent");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (Intrinsics.c(r1, NSearchInputAssociateView.F(r2)) == true) goto L5;
            return;
        L5:
            if ((!NSearchInputAssociateView.E(r2).isEmpty()) == false) goto L7;
            int r3 = 0;
        L8:
            r2.setVisibility(r3);
            return;
        L7:
            r3 = 8;
            goto L8
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            final String r4 = this.d;
            final NSearchInputAssociateView r5 = this.f;
            com.yy.base.thread.c.b(1, new i0(r4, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            final String r4 = this.d;
            final NSearchInputAssociateView r0 = this.f;
            com.yy.base.thread.c.b(1, new j0(r4, r0));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SearchWordRes r1, long r2, String r4) {
            p(r1, r2, r4);
        }

        public void p(@NotNull final SearchWordRes r8, final long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            super.l(r8, r9, r11);
            final NSearchInputAssociateView r4 = this.f;
            final String r5 = this.d;
            com.yy.base.thread.c.b(1, new k0(r9, r4, r5, r8));
        }
    }

    static {
        i = new b(null);
    }

    public NSearchInputAssociateView(@Nullable Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        this.a = new LinkedHashMap();
        this.g = "";
        this.h = new ArrayList();
        com.yy.hiyo.aab.b r4 = com.yy.hiyo.aab.b.a;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        r4.a(r5, R.layout.layout_n_search_associate_view, this);
        View r6 = findViewById(R.id.lnsav_list);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.lnsav_list)");
        YYRecyclerView r7 = (YYRecyclerView) r6;
        this.c = r7;
        g0 r8 = new g0(this);
        this.d = r8;
        r7.setAdapter(r8);
        setOnClickListener(new d0(this));
    }

    public NSearchInputAssociateView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new LinkedHashMap();
        this.g = "";
        this.h = new ArrayList();
        com.yy.hiyo.aab.b r4 = com.yy.hiyo.aab.b.a;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        r4.a(r5, R.layout.layout_n_search_associate_view, this);
        View r6 = findViewById(R.id.lnsav_list);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.lnsav_list)");
        YYRecyclerView r7 = (YYRecyclerView) r6;
        this.c = r7;
        g0 r8 = new g0(this);
        this.d = r8;
        r7.setAdapter(r8);
        setOnClickListener(new d0(this));
    }

    private final void A(String r3) {
        if (Intrinsics.c(this.g, kotlin.text.h.f1(r3).toString()) == false) goto L5;
        return;
    L5:
        this.g = kotlin.text.h.f1(r3).toString();
        this.h.clear();
        List<String> r4 = this.a.get(this.g);
        if (r4 == null) goto L8;
        this.h.addAll(r4);
    L8:
        this.d.notifyDataSetChanged();
        if ((!this.h.isEmpty()) == false) goto L12;
        setVisibility(0);
    L12:
        if (this.f == false) goto L14;
        return;
    L14:
        this.f = true;
        com.yy.base.taskexecutor.u.X(new f0(this), 100);
    }

    private static final void B(NSearchInputAssociateView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f = false;
        r1.H();
    }

    public static final /* synthetic */ RecyclerView.Adapter C(NSearchInputAssociateView r0) {
        return r0.d;
    }

    public static final /* synthetic */ Map D(NSearchInputAssociateView r0) {
        return r0.a;
    }

    public static final /* synthetic */ ArrayList E(NSearchInputAssociateView r0) {
        return r0.h;
    }

    public static final /* synthetic */ String F(NSearchInputAssociateView r0) {
        return r0.g;
    }

    private final void H() {
        if (this.g.length() >= 2) goto L6;
        this.h.clear();
        this.d.notifyDataSetChanged();
        setVisibility(8);
        return;
    L6:
        String r0 = this.g;
        com.yy.hiyo.proto.r.o().M(new SearchWordReq(r0, new Page.Builder().snap(0L).limit(50L).build()), new d(r0, this));
    }

    private static final void K(NSearchInputAssociateView r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$content");
        r1.A(r2);
    }

    public static /* synthetic */ void r(NSearchInputAssociateView r0) {
        B(r0);
    }

    public static /* synthetic */ void s(NSearchInputAssociateView r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void u(NSearchInputAssociateView r0, String r1) {
        K(r0, r1);
    }

    private static final void z(NSearchInputAssociateView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setVisibility(8);
    }

    public final void J(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        Runnable r0 = new e0(this, r2);
        if (this.c.isComputingLayout() == false) goto L5;
        this.c.post(r0);
        return;
    L5:
        r0.run();
    }

    @Nullable
    public final a getClickListener() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.clear();
        this.h.clear();
        this.d.notifyDataSetChanged();
        this.g = "";
    }

    public final void setClickListener(@Nullable a r1) {
        this.b = r1;
    }
}
