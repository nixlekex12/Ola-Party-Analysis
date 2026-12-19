package com.yy.hiyo.cactivity.setting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.extension.c;
import com.yy.hiyo.cactivity.base.bean.d;
import com.yy.hiyo.cactivity.databinding.k;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.channel.srv.callact.SetBriefSwitchReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActivitySettingWindow extends LifecycleWindow2 {

    @NotNull
    private final k f;

    /* JADX INFO: renamed from: com.yy.hiyo.cactivity.setting.ActivitySettingWindow$2, reason: invalid class name */
    @SourceDebugExtension
    static final class AnonymousClass2 extends Lambda implements Function1<d, Unit> {
        final /* synthetic */ ActivitySettingWindow this$0;

        AnonymousClass2(ActivitySettingWindow r1) {
            this.this$0 = r1;
            super(1);
        }

        public static /* synthetic */ void a(Ref$BooleanRef r0, ActivitySettingWindow r1, View r2) {
            invoke$lambda$0(r0, r1, r2);
        }

        private static final void invoke$lambda$0(final Ref$BooleanRef r3, final ActivitySettingWindow r4, View r5) {
            Intrinsics.checkNotNullParameter(r3, "$isRequesting");
            Intrinsics.checkNotNullParameter(r4, "this$0");
            if (r3.element == false) goto L5;
            return;
        L5:
            r3.element = true;
            p0.a r0 = p0.a;
            Object r1 = net.ihago.channel.srv.callact.a.class.newInstance();
            Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
            SetBriefSwitchReq r6 = new SetBriefSwitchReq.Builder().disable_brief_notify(Boolean.valueOf(true ^ d.c.a().e())).build();
            Intrinsics.checkNotNullExpressionValue(r6, "Builder().disable_brief_….disableFeedback).build()");
            ((net.ihago.channel.srv.callact.a) ((l) r1)).x(r6).a().a(new ActivitySettingWindow$2$1$1(r3, r4)).a(new ActivitySettingWindow$2$1$2(r3));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull d r4) {
            Intrinsics.checkNotNullParameter(r4, "it");
            final Ref$BooleanRef r5 = new Ref$BooleanRef();
            ActivitySettingWindow.Bc(this.this$0).c.setChecked(!d.c.a().e());
            View r0 = ActivitySettingWindow.Bc(this.this$0).b;
            final ActivitySettingWindow r1 = this.this$0;
            r0.setOnClickListener(new b(r5, r1));
        }
    }

    public static final class a implements h0 {
        final /* synthetic */ ActivitySettingWindow a;

        a(ActivitySettingWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            ActivitySettingWindow.Bc(this.a).d.setChecked(false);
            com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "discover_activity_hall_calendar_disagree_click", null, 2, null);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            d1.u("key_activity_calendar_setting_open", true);
            com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "discover_activity_hall_calendar_OK_click", null, 2, null);
        }
    }

    public ActivitySettingWindow(@Nullable final Context r7, @Nullable com.yy.framework.core.ui.g0 r8) {
        super(r7, r8, "ActivitySettingWindow");
        ViewGroup r9 = getBaseLayer();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        boolean r2 = true;
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r5 = true;
    L7:
        k r10 = k.c(r4, r9, r5);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…ngWindowBinding::inflate)");
        this.f = r10;
        boolean r0 = d1.g("key_activity_calendar_setting_open", false);
        r10.d.setChecked(r0);
        r10.d.setOnCheckedChangeListener(new com.yy.hiyo.cactivity.setting.a(r7, this));
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Q().c("", new AnonymousClass2(this));
        return;
    L6:
        r5 = false;
    L9:
        e = move-exception;
        c.b.a(r1, e);
        LayoutInflater r3 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        if (r9 != null) goto L14;
        r2 = false;
    L14:
        r10 = k.c(r3, r9, r2);
        goto L15
    }

    private static final void Ac(Context r2, ActivitySettingWindow r3, CompoundButton r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.cactivity.b r6 = com.yy.hiyo.cactivity.b.a;
        if (r5 == false) goto L5;
        String r0 = "1";
    L6:
        r6.a("discover_activity_hall_calendar_click", j0.e(o.a("switch_statu", r0)));
        if (r5 == false) goto L9;
        new h(r2).x(new f0.e().e(x0.k(R.string.ca_calendar_permission_tip)).d(new a(r3)).a());
        com.yy.hiyo.cactivity.b.b(r6, "discover_activity_hall_calendar_pop_show", null, 2, null);
        return;
    L9:
        d1.u("key_activity_calendar_setting_open", false);
        return;
    L5:
        r0 = "2";
        goto L6
    }

    public static final /* synthetic */ k Bc(ActivitySettingWindow r0) {
        return r0.f;
    }

    public static /* synthetic */ void xc(Context r0, ActivitySettingWindow r1, CompoundButton r2, boolean r3) {
        Ac(r0, r1, r2, r3);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }
}
