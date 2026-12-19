package com.yy.hiyo.login.changebind;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.login.security.route.BaseLoginWindow;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChangeBindOrderDemoWindow extends BaseLoginWindow {

    @NotNull
    private final com.yy.hiyo.login.databinding.f b;

    public ChangeBindOrderDemoWindow(@NotNull ChangedBindAccount.PayPlatform r12) {
        Intrinsics.checkNotNullParameter(r12, "platform");
        super("LoginChangeBindOrderDemo", null, null, null, 14, null);
        ViewGroup r1 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = true;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        com.yy.hiyo.login.databinding.f r0 = com.yy.hiyo.login.databinding.f.c(r5, r1, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…rderDemoBinding::inflate)");
        this.b = r0;
        ChangedBindAccount r4 = ((w) ServiceManagerProxy.getService(w.class)).M().getBoss();
        String r13 = r12.getType();
        int r7 = r13.hashCode();
        if (r7 == (-1922936957)) goto L35;
        if (r7 == (-951781000)) goto L29;
        if (r7 == (-816503921)) goto L23;
    L36:
        String r14 = Cc(r4.getGoogleSnapshotDemo());
        if (r14 == null) goto L39;
        RecycleImageView r8 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r8, "bind.googleSnapshot");
        com.yy.weight.extensions.k.t(r8, r14, 0);
    L39:
        String r15 = Cc(r4.getAppNativeSnapshotDemo());
        if (r15 == null) goto L42;
        RecycleImageView r9 = r0.d;
        Intrinsics.checkNotNullExpressionValue(r9, "bind.inAppSnapshot");
        com.yy.weight.extensions.k.t(r9, r15, 0);
    L42:
        String r16 = Cc(r4.getOtherSnapshotDemo());
        if (r16 == null) goto L54;
    L47:
        RecycleImageView r10 = r0.f;
        Intrinsics.checkNotNullExpressionValue(r10, "bind.otherSnapshot");
    L48:
        com.yy.weight.extensions.k.t(r10, r16, 0);
        return;
    L54:
        return;
    L23:
        if (r13.equals(ChangedBindAccount.PayPlatform.GOOGLE_PAY) == false) goto L36;
        RecycleImageView r17 = r0.f;
        Intrinsics.checkNotNullExpressionValue(r17, "bind.otherSnapshot");
        com.yy.weight.extensions.k.E(r17);
        YYTextView r18 = r0.j;
        Intrinsics.checkNotNullExpressionValue(r18, "bind.titleOtherOrder");
        com.yy.weight.extensions.k.E(r18);
        RecycleImageView r19 = r0.d;
        Intrinsics.checkNotNullExpressionValue(r19, "bind.inAppSnapshot");
        com.yy.weight.extensions.k.E(r19);
        YYTextView r110 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r110, "bind.titleInAppOrder");
        com.yy.weight.extensions.k.E(r110);
        r16 = Cc(r4.getGoogleSnapshotDemo());
        if (r16 == null) goto L52;
        r10 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r10, "bind.googleSnapshot");
        goto L48
    L52:
        return;
    L29:
        if (r13.equals(ChangedBindAccount.PayPlatform.APP_NATIVE) == false) goto L36;
        RecycleImageView r111 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r111, "bind.googleSnapshot");
        com.yy.weight.extensions.k.E(r111);
        YYTextView r112 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r112, "bind.titleGoogleOrder");
        com.yy.weight.extensions.k.E(r112);
        RecycleImageView r113 = r0.f;
        Intrinsics.checkNotNullExpressionValue(r113, "bind.otherSnapshot");
        com.yy.weight.extensions.k.E(r113);
        YYTextView r114 = r0.j;
        Intrinsics.checkNotNullExpressionValue(r114, "bind.titleOtherOrder");
        com.yy.weight.extensions.k.E(r114);
        r16 = Cc(r4.getAppNativeSnapshotDemo());
        if (r16 == null) goto L53;
        r10 = r0.d;
        Intrinsics.checkNotNullExpressionValue(r10, "bind.inAppSnapshot");
        goto L48
    L53:
        return;
    L35:
        if (r13.equals(ChangedBindAccount.PayPlatform.OTHERS) == false) goto L36;
        RecycleImageView r115 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r115, "bind.googleSnapshot");
        com.yy.weight.extensions.k.E(r115);
        YYTextView r116 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r116, "bind.titleGoogleOrder");
        com.yy.weight.extensions.k.E(r116);
        RecycleImageView r117 = r0.d;
        Intrinsics.checkNotNullExpressionValue(r117, "bind.inAppSnapshot");
        com.yy.weight.extensions.k.E(r117);
        YYTextView r118 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r118, "bind.titleInAppOrder");
        com.yy.weight.extensions.k.E(r118);
        r16 = Cc(r4.getOtherSnapshotDemo());
        if (r16 != null) goto L47;
        return;
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r11 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        if (r1 != null) goto L14;
        r3 = false;
    L14:
        r0 = com.yy.hiyo.login.databinding.f.c(r11, r1, r3);
        goto L15
    }

    private final String Cc(Map<String, String> r2) {
        String r0 = r2.get(SystemUtils.f());
        if (r0 != null) goto L8;
        String r1 = r2.get("en");
        if (r1 == null) goto L7;
        return r1;
    L7:
        return (String) kotlin.collections.r.i0(r2.values());
    L8:
        return r0;
    }
}
