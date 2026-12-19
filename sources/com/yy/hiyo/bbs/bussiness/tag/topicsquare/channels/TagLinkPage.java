package com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.bbs.databinding.m2;
import com.yy.hiyo.mvp.base.x;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagLinkPage extends YYFrameLayout implements com.yy.hiyo.mvp.base.g {

    @NotNull
    private final List<a> a;

    @NotNull
    private final m2 b;

    @JvmOverloads
    public TagLinkPage(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public TagLinkPage(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.a = new ArrayList();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        m2 r8 = m2.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Tag…nnelPageBinding::inflate)");
        this.b = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = m2.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ TagLinkPage(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void Ac(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$presenter");
        r0.Xc();
    }

    private final void Bc(final Function1<? super Unit, Unit> r4) {
        RecycleImageView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.createBtn");
        com.yy.weight.extensions.k.E(r0);
        View r1 = LayoutInflater.from(getContext()).inflate(R.layout.tag_link_channel_page_empty, this, false);
        Intrinsics.checkNotNullExpressionValue(r1, "from(context).inflate(R.…_page_empty, this, false)");
        View r2 = r1.findViewById(R.id.emptyCreateBtn);
        r2.setOnClickListener(new f(r4));
        this.b.d.showCustomStatusView(r1);
        int r5 = ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).aA();
        Intrinsics.checkNotNullExpressionValue(r2, "emptyCreateBtn");
        if (r5 != 1) goto L5;
        com.yy.weight.extensions.k.Y(r2);
        return;
    L5:
        com.yy.weight.extensions.k.E(r2);
    }

    private static final void Cc(Function1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$onCreateClick");
        r0.invoke(Unit.a);
    }

    public static /* synthetic */ void gc(b r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void hc(Function1 r0, View r1) {
        Cc(r0, r1);
    }

    public static final /* synthetic */ m2 jc(TagLinkPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ List lc(TagLinkPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void mc(TagLinkPage r0, b r1) {
        r0.uc(r1);
    }

    public static final /* synthetic */ void pc(TagLinkPage r0) {
        r0.showContent();
    }

    public static final /* synthetic */ void qc(TagLinkPage r0, Function1 r1) {
        r0.Bc(r1);
    }

    private final void showContent() {
        RecycleImageView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.createBtn");
        com.yy.weight.extensions.k.E(r0);
        this.b.d.hideAllStatus();
    }

    private final void uc(final b r4) {
        final me.drakeet.multitype.f r0 = new me.drakeet.multitype.f(this.a);
        r0.w(a.class, new TagLinkPage$initAdapter$1(r4, this, r0));
        this.b.b.setAdapter(r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setPresenter(@NotNull final b r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        this.b.c.setOnClickListener(new g(r4));
        r4.s8().j(x.c.a(this), new com.yy.hiyo.mvp.base.a.e(new TagLinkPage$setPresenter$$inlined$observe$1(this, r4)));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((b) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    public final void wc() {
        x.c.a(this).E0(Lifecycle.Event.ON_RESUME);
    }

    public final void xc() {
        x.c.a(this).E0(Lifecycle.Event.ON_STOP);
    }
}
