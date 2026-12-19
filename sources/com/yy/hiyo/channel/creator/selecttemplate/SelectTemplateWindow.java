package com.yy.hiyo.channel.creator.selecttemplate;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.creator.bean.ChannelTemplateData;
import com.yy.hiyo.channel.creator.bean.RoomCreateData;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SelectTemplateWindow extends DefaultWindow {

    @NotNull
    private final g0 a;

    @NotNull
    private final RecycleImageView b;

    @NotNull
    private final DefaultTemplateItemView c;

    @NotNull
    private final YYRecyclerView d;

    @NotNull
    private final List<ChannelTemplateData> f;

    @NotNull
    private final f g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;
    private ChannelTemplateData i;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.selecttemplate.SelectTemplateWindow$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1388a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1388a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.channel.creator.service.c.class, new C1388a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public SelectTemplateWindow(@NotNull Context r10, @NotNull g0 r11) {
        Intrinsics.checkNotNullParameter(r10, "context");
        Intrinsics.checkNotNullParameter(r11, "callbacks");
        super(r10, r11, "SelectTemplateWindow");
        this.a = r11;
        ArrayList r12 = new ArrayList();
        this.f = r12;
        f r0 = new f(r12);
        this.g = r0;
        this.h = new com.yy.base.event.kvo.helper.a(this);
        View r13 = View.inflate(r10, R.layout.window_create_channel_select_template, null);
        getBaseLayer().addView(r13);
        View r14 = findViewById(R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.iv_back)");
        RecycleImageView r2 = (RecycleImageView) r14;
        this.b = r2;
        View r15 = findViewById(R.id.view_default_item);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.view_default_item)");
        DefaultTemplateItemView r3 = (DefaultTemplateItemView) r15;
        this.c = r3;
        View r16 = r13.findViewById(R.id.list_view);
        Intrinsics.checkNotNullExpressionValue(r16, "rootView.findViewById(R.id.list_view)");
        YYRecyclerView r17 = (YYRecyclerView) r16;
        this.d = r17;
        r17.setAdapter(r0);
        r0.w(ChannelTemplateData.class, c.f.a(new AnonymousClass1(this)));
        k.k(r3, 0, new AnonymousClass2(this), 1, null);
        k.k(r2, 0, new AnonymousClass3(this), 1, null);
    }

    public static final /* synthetic */ ChannelTemplateData uc(SelectTemplateWindow r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a wc(SelectTemplateWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ g0 xc(SelectTemplateWindow r0) {
        return r0.getUICallbacks();
    }

    @NotNull
    public final g0 getCallbacks() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        ServiceManagerProxy.b(new a(new C40221(this)));
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.h.a();
    }

    @KvoMethodAnnotation(name = "kvo_channel_template_list", sourceClass = RoomCreateData.class)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onTemplateListUpdate(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.base.event.kvo.list.a r7 = (com.yy.base.event.kvo.list.a) r6.o();
        if (r7 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        return;
    L11:
        List r8 = r.X0(r7);
        Iterator r1 = r8.iterator();
    L12:
        ChannelTemplateData r2 = null;
        if (r1.hasNext() == false) goto L17;
        Object r3 = r1.next();
        if (Intrinsics.c(((ChannelTemplateData) r3).getId(), "default") == false) goto L12;
    L18:
        ChannelTemplateData r4 = (ChannelTemplateData) r3;
        if (r4 != null) goto L21;
        return;
    L21:
        this.i = r4;
        this.c.setData(r4);
        ChannelTemplateData r5 = this.i;
        if (r5 != null) goto L24;
        Intrinsics.x("defaultTemplate");
    L25:
        r8.remove(r2);
        this.f.clear();
        this.f.addAll(r8);
        this.g.notifyDataSetChanged();
        return;
    L24:
        r2 = r5;
        goto L25
    L17:
        r3 = null;
        goto L18
    L5:
        if (r7.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }
}
