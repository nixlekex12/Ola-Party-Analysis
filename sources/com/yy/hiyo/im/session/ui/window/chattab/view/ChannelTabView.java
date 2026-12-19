package com.yy.hiyo.im.session.ui.window.chattab.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.map.s;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.channelpartyactivity.ChannelActivityModuleData;
import com.yy.hiyo.channel.base.service.channelzone.ChannelZoneModuleData;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.ui.window.chattab.tab.ChannelTab;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChannelTabView extends TabView {

    @NotNull
    private final YYView o;
    private boolean p;
    private boolean q;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.ui.window.chattab.view.ChannelTabView$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1972a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1972a(Function1 r1) {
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
            r4.d(com.yy.hiyo.channel.base.service.channelpartyactivity.b.class, new C1972a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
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

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(l.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @JvmOverloads
    public ChannelTabView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ChannelTabView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View r5 = findViewById(R.id.activity_and_zone_red_point);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.activity_and_zone_red_point)");
        this.o = (YYView) r5;
    }

    public /* synthetic */ ChannelTabView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void B3() {
        YYView r0 = this.o;
        if (this.p == false) goto L5;
    L8:
        int r1 = 0;
    L9:
        r0.setVisibility(r1);
        return;
    L5:
        if (this.q == true) goto L8;
        r1 = 8;
        goto L9
    }

    @Override // com.yy.hiyo.im.session.ui.window.chattab.view.TabView
    protected int getLayoutId() {
        return R.layout.layout_im_channel_tab_item;
    }

    @Override // com.yy.hiyo.im.session.ui.window.chattab.view.TabView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @KvoMethodAnnotation(name = "red_point_map", sourceClass = ChannelActivityModuleData.class)
    public final void onShowRedPointForActivity(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        s r5 = (s) r4.o();
        if (r5 != null) goto L5;
        return;
    L5:
        BaseTab r0 = getData();
        String r2 = null;
        if ((r0 instanceof ChannelTab) == false) goto L8;
        ChannelTab r1 = (ChannelTab) r0;
    L9:
        if (r1 == null) goto L13;
        MyJoinChannelItem r3 = r1.getChannelItem();
        if (r3 == null) goto L13;
        r2 = r3.cid;
    L13:
        if (r2 != null) goto L16;
        r2 = "";
    L16:
        if (h.C(r2) == false) goto L19;
        return;
    L19:
        if (r5.containsKey(r2) == true) goto L21;
        return;
    L21:
        Boolean r6 = (Boolean) r5.get(r2);
        if (r6 != null) goto L24;
        boolean r7 = false;
    L25:
        this.q = r7;
        B3();
        return;
    L24:
        r7 = r6.booleanValue();
        goto L25
    L8:
        r1 = null;
        goto L9
    }

    @KvoMethodAnnotation(name = "show_red_point", sourceClass = ChannelZoneModuleData.class, thread = 1)
    public final void onShowRedPointForZone(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.caseNewValue(false)");
        this.p = ((Boolean) r3).booleanValue();
        B3();
    }

    @Override // com.yy.hiyo.im.session.ui.window.chattab.view.TabView
    protected void t3(@Nullable BaseTab r3) {
        if ((r3 instanceof ChannelTab) == false) goto L5;
        final ChannelTab r4 = (ChannelTab) r3;
    L6:
        if (r4 != null) goto L8;
        return;
    L8:
        ServiceManagerProxy.b(new a(new ChannelTabView$bindKvo$1(this)));
        ServiceManagerProxy.b(new b(new ChannelTabView$bindKvo$2(this, r4)));
        return;
    L5:
        r4 = null;
        goto L6
    }
}
