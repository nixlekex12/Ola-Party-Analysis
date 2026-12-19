package com.joyy.hiyo.setting.security.devicemanage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.EmptyWindow;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.login.security.setting.AccountDevice;
import com.yy.hiyo.login.security.setting.AccountDevices;
import com.yy.weight.SwitchButton;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class DeviceManageV2Window extends EmptyWindow {

    @NotNull
    private final com.joyy.hido.setting.databinding.d b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.devicemanage.DeviceManageV2Window$3, reason: invalid class name */
    static final class AnonymousClass3 extends Lambda implements Function1<com.yy.hiyo.login.security.setting.e, Unit> {
        final /* synthetic */ me.drakeet.multitype.f $adapter;
        final /* synthetic */ List<AccountDevice> $data;
        final /* synthetic */ DeviceManageV2Window this$0;

        AnonymousClass3(DeviceManageV2Window r1, List<AccountDevice> r2, me.drakeet.multitype.f r3) {
            this.this$0 = r1;
            this.$data = r2;
            this.$adapter = r3;
            super(1);
        }

        public static /* synthetic */ void a(DeviceManageV2Window r0, List r1, me.drakeet.multitype.f r2, View r3) {
            invoke$lambda$1(r0, r1, r2, r3);
        }

        public static /* synthetic */ void b(com.yy.hiyo.login.security.setting.e r0, DeviceManageV2Window r1, List r2, me.drakeet.multitype.f r3, SwitchButton r4, boolean r5, boolean r6) {
            invoke$lambda$0(r0, r1, r2, r3, r4, r5, r6);
        }

        public static /* synthetic */ void c(com.yy.hiyo.login.security.setting.e r0, DeviceManageV2Window r1, View r2) {
            invoke$lambda$2(r0, r1, r2);
        }

        private static final void invoke$lambda$0(com.yy.hiyo.login.security.setting.e r0, final DeviceManageV2Window r1, final List r2, final me.drakeet.multitype.f r3, SwitchButton r4, final boolean r5, boolean r6) {
            Intrinsics.checkNotNullParameter(r0, "$this_serviceOf");
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$data");
            Intrinsics.checkNotNullParameter(r3, "$adapter");
            r0.cp(r5, new DeviceManageV2Window$3$1$1(r1, r5, r2, r3));
            Pair[] r7 = new Pair[1];
            if (r5 == false) goto L5;
            String r8 = "1";
        L6:
            r7[0] = o.a("one_tap_login_switch_button_click", r8);
            com.joyy.hiyo.setting.a.a("device_management_pg_one_tap_login_switch_click", r7);
            return;
        L5:
            r8 = "0";
            goto L6
        }

        private static final void invoke$lambda$1(DeviceManageV2Window r2, final List r3, final me.drakeet.multitype.f r4, View r5) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$data");
            Intrinsics.checkNotNullParameter(r4, "$adapter");
            Context r6 = r2.getContext();
            Intrinsics.checkNotNullExpressionValue(r6, "context");
            DeviceManageAddTrustDevicePanel r7 = new DeviceManageAddTrustDevicePanel(r6, null, 2, null);
            r7.setData(new DeviceManageV2Window$3$2$1(r3, r4));
            r7.show();
            com.joyy.hiyo.setting.a.b("add_authorized_device_click", null, 2, null);
        }

        private static final void invoke$lambda$2(final com.yy.hiyo.login.security.setting.e r0, final DeviceManageV2Window r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "$this_serviceOf");
            Intrinsics.checkNotNullParameter(r1, "this$0");
            com.joyy.hiyo.setting.security.internal.a.a(2, new DeviceManageV2Window$3$3$1(r0, r1));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.yy.hiyo.login.security.setting.e r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull final com.yy.hiyo.login.security.setting.e r6) {
            Intrinsics.checkNotNullParameter(r6, "$this$serviceOf");
            DeviceManageV2Window.Ic(this.this$0).d(r6.M());
            SwitchButton r0 = DeviceManageV2Window.Fc(this.this$0).f;
            final DeviceManageV2Window r1 = this.this$0;
            final List<AccountDevice> r2 = this.$data;
            final me.drakeet.multitype.f r3 = this.$adapter;
            r0.setOnCheckedChangeListener(new f(r6, r1, r2, r3));
            YYTextView r4 = DeviceManageV2Window.Fc(this.this$0).b;
            final DeviceManageV2Window r5 = this.this$0;
            final List<AccountDevice> r7 = this.$data;
            final me.drakeet.multitype.f r8 = this.$adapter;
            r4.setOnClickListener(new g(r5, r7, r8));
            View r9 = DeviceManageV2Window.Fc(this.this$0).j;
            final DeviceManageV2Window r10 = this.this$0;
            r9.setOnClickListener(new h(r6, r10));
        }
    }

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.devicemanage.DeviceManageV2Window$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0580a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0580a(Function1 r1) {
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
            r4.d(com.yy.hiyo.login.security.setting.e.class, new C0580a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public DeviceManageV2Window() {
        super("DeviceManageV2", null, null, null, 14, null);
        ViewGroup r1 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = true;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        com.joyy.hido.setting.databinding.d r0 = com.joyy.hido.setting.databinding.d.c(r5, r1, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…V2WindowBinding::inflate)");
        this.b = r0;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        final ArrayList r4 = new ArrayList();
        final me.drakeet.multitype.f r7 = new me.drakeet.multitype.f(r4);
        CommonExtensionsKt.s(r7, AccountDevice.class, new AnonymousClass1(r4, r7));
        r0.h.setAdapter(r7);
        r0.i.setNoDataCallback(new e(this, r4, r7));
        ServiceManagerProxy.b(new a(new AnonymousClass3(this, r4, r7)));
        Kc(r4, r7);
        return;
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r8 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        if (r1 != null) goto L14;
        r3 = false;
    L14:
        r0 = com.joyy.hido.setting.databinding.d.c(r8, r1, r3);
        goto L15
    }

    public static /* synthetic */ void Cc(DeviceManageV2Window r0, List r1, me.drakeet.multitype.f r2) {
        Ec(r0, r1, r2);
    }

    private static final void Ec(DeviceManageV2Window r1, List r2, me.drakeet.multitype.f r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullParameter(r3, "$adapter");
        r1.Kc(r2, r3);
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.d Fc(DeviceManageV2Window r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a Ic(DeviceManageV2Window r0) {
        return r0.c;
    }

    public static final /* synthetic */ void Jc(DeviceManageV2Window r0, List r1, me.drakeet.multitype.f r2) {
        r0.Kc(r1, r2);
    }

    private final void Kc(final List<AccountDevice> r3, final me.drakeet.multitype.f r4) {
        ((com.yy.hiyo.login.security.setting.e) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.e.class)).hd(new DeviceManageV2Window$requestData$1(r3, r4), new DeviceManageV2Window$requestData$2(this));
    }

    @KvoMethodAnnotation(name = "isEnableTrustDevice", sourceClass = AccountDevices.class)
    private final void onLoginAuthChanged(com.yy.base.event.kvo.b r2) {
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "intent.caseNewValue(false)");
        boolean r4 = ((Boolean) r3).booleanValue();
        this.b.f.setChecked(r4);
        YYTextView r0 = this.b.b;
        if (r4 == false) goto L5;
        int r5 = 0;
    L6:
        r0.setVisibility(r5);
        return;
    L5:
        r5 = 8;
        goto L6
    }
}
