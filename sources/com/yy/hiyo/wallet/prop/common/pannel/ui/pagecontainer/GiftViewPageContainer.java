package com.yy.hiyo.wallet.prop.common.pannel.ui.pagecontainer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.data.o;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.databinding.h;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.hiyo.wallet.prop.common.pannel.ui.GiftViewPage;
import com.yy.hiyo.wallet.prop.common.pannel.ui.callback.d;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class GiftViewPageContainer extends YYConstraintLayout implements d {

    @NotNull
    public static final a i = null;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.b d;

    @NotNull
    private final j f;

    @Nullable
    private com.yy.appbase.ui.adapter.c g;

    @NotNull
    private final h h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements GiftViewPage.a {
        final /* synthetic */ GiftViewPageContainer a;

        b(GiftViewPageContainer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.GiftViewPage.a
        public void a(@NotNull o r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "pageEntity");
            com.yy.hiyo.wallet.prop.common.pannel.b r4 = GiftViewPageContainer.v3(this.a);
            if (r4 == null) goto L5;
            GiftPanelData r5 = r4.getData();
        L6:
            if (r5 == null) goto L10;
            r5.setCurrentGiftTabPos(r3);
        L10:
            if (GiftViewPageContainer.u3(this.a) == null) goto L16;
            com.yy.appbase.ui.adapter.c r6 = GiftViewPageContainer.u3(this.a);
            Intrinsics.e(r6);
            if (Intrinsics.c("packet", r6.c().get(r3).a()) == false) goto L14;
            YYImageView r7 = GiftViewPageContainer.t3(this.a).c;
            int r8 = R.drawable.icon_packet_pre;
        L15:
            r7.setImageResource(r8);
            return;
        L14:
            r7 = GiftViewPageContainer.t3(this.a).c;
            r8 = R.drawable.icon_packet_nor;
            goto L15
        L16:
            m.d("GiftPanelContainer", "pageEntityAdapter is null", new Object[0]);
            return;
        L5:
            r5 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ GiftViewPageContainer a;
        final /* synthetic */ int b;

        public c(GiftViewPageContainer r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GiftViewPageContainer.t3(this.a).b.v(this.b, false);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            m.c("GiftPanelContainer", "setCurrentTab", e, new Object[0]);
        }
    }

    static {
        i = new a(null);
    }

    public GiftViewPageContainer(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "attributeSet");
        super(r3, r4);
        this.f = k.b(new GiftViewPageContainer$binder$2(this));
        LayoutInflater r5 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L5
        h r6 = h.b(r5, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …ontainerBinding::inflate)");
        this.h = r6;
        r6.c.setOnClickListener(new com.yy.hiyo.wallet.prop.common.pannel.ui.pagecontainer.a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r7 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = h.b(r7, this);
        goto L7
    }

    private final com.yy.base.event.kvo.helper.a getBinder() {
        return (com.yy.base.event.kvo.helper.a) this.f.getValue();
    }

    public static /* synthetic */ void r3(GiftViewPageContainer r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(GiftViewPageContainer r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.z3();
    }

    private final void setCurrentTab(int r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setCurrentTab ");
        r0.append(r4);
        r0.append(", size:");
        com.yy.hiyo.wallet.prop.common.pannel.b r1 = this.d;
        if (r1 == null) goto L9;
        GiftPanelData r2 = r1.getData();
        if (r2 == null) goto L9;
        List<o> r3 = r2.getTypePageList();
        if (r3 == null) goto L9;
        Integer r5 = Integer.valueOf(r3.size());
    L10:
        r0.append(r5);
        m.l("GiftPanelContainer", r0.toString(), new Object[0]);
        u.X(new c(this, r4), 0);
        return;
    L9:
        r5 = null;
        goto L10
    }

    public static final /* synthetic */ h t3(GiftViewPageContainer r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.appbase.ui.adapter.c u3(GiftViewPageContainer r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.b v3(GiftViewPageContainer r0) {
        return r0.d;
    }

    private final void w3() {
        GiftViewPage r0 = this.h.f;
        com.yy.appbase.ui.adapter.c r1 = this.g;
        Intrinsics.e(r1);
        r0.setAdapter(r1);
        h r2 = this.h;
        r2.b.setViewPager(r2.f);
        this.h.f.t(new b(this));
        m.l("GiftPanelContainer", "initAdapter", new Object[0]);
    }

    private final void y3() {
        com.yy.appbase.ui.adapter.c r0 = this.g;
        if (r0 == null) goto L5;
        r0.notifyDataSetChanged();
    L5:
        this.h.b.r();
    }

    private final void z3() {
        com.yy.appbase.ui.adapter.c r0 = this.g;
        if (r0 != null) goto L6;
        m.d("GiftPanelContainer", "pageEntityAdapter is null", new Object[0]);
        return;
    L6:
        Intrinsics.e(r0);
        setCurrentTab(r0.c().size() - 1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.d
    public void q8(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "tabType");
        com.yy.appbase.ui.adapter.c r0 = this.g;
        if (r0 != null) goto L6;
        m.d("GiftPanelContainer", "pageEntityAdapter is null", new Object[0]);
        return;
    L6:
        Intrinsics.e(r0);
        int r1 = r0.c().size();
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L13;
        com.yy.appbase.ui.adapter.c r4 = this.g;
        Intrinsics.e(r4);
        if (Intrinsics.c(r4.c().get(r3).a(), r6) == true) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        setCurrentTab(r3);
        m.l("GiftPanelContainer", "jumpToTab " + r3, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.callback.a
    public void setPresenter(@NotNull com.yy.hiyo.wallet.prop.common.pannel.b r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.d = r2;
        com.yy.base.event.kvo.helper.a r3 = getBinder();
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.d;
        if (r0 == null) goto L5;
        GiftPanelData r1 = r0.getData();
    L6:
        r3.d(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_type_page_list", sourceClass = GiftPanelData.class)
    public final void updatePageEntityList(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        com.yy.hiyo.wallet.prop.common.pannel.b r5 = this.d;
        boolean r0 = true;
        if (r5 == null) goto L11;
        GiftPanelData r6 = r5.getData();
        if (r6 == null) goto L11;
        List<o> r7 = r6.getTypePageList();
        if (r7 == null) goto L11;
        if ((!r7.isEmpty()) != true) goto L11;
        boolean r8 = true;
    L12:
        if (r8 == true) goto L14;
        return;
    L14:
        if (this.g != null) goto L16;
        this.g = new com.yy.appbase.ui.adapter.c();
    L17:
        com.yy.appbase.ui.adapter.c r9 = this.g;
        Intrinsics.e(r9);
        com.yy.hiyo.wallet.prop.common.pannel.b r2 = this.d;
        if (r2 == null) goto L22;
        GiftPanelData r3 = r2.getData();
        if (r3 == null) goto L22;
        List<o> r10 = r3.getTypePageList();
    L23:
        r9.d(r10);
        if (r0 == false) goto L26;
        w3();
    L26:
        y3();
        com.yy.appbase.ui.adapter.c r11 = this.g;
        Intrinsics.e(r11);
        if (r11.getCount() <= 0) goto L31;
        setCurrentTab(0);
        this.h.f.u(0);
        return;
    L31:
        return;
    L22:
        r10 = null;
        goto L23
    L16:
        r0 = false;
    L11:
        r8 = false;
        goto L12
    }
}
