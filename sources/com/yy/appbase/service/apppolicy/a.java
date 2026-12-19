package com.yy.appbase.service.apppolicy;

import com.yy.appbase.service.x;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface a extends x<AppPolicyModuleData> {

    /* JADX INFO: renamed from: com.yy.appbase.service.apppolicy.a$a, reason: collision with other inner class name */
    public static final class C0766a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r9, boolean r10, String r11, Function1 r12, Function0 r13, Function0 r14, Function0 r15, int r16, Object r17) {
            if (r17 != null) goto L22;
            if ((r16 & 4) == 0) goto L6;
            Function1 r5 = null;
        L8:
            if ((r16 & 8) == 0) goto L10;
            Function0 r6 = null;
        L12:
            if ((r16 & 16) == 0) goto L14;
            Function0 r7 = null;
        L16:
            if ((r16 & 32) == 0) goto L18;
            Function0 r8 = null;
        L19:
            r9.ei(r10, r11, r5, r6, r7, r8);
            return;
        L18:
            r8 = r15;
            goto L19
        L14:
            r7 = r14;
            goto L16
        L10:
            r6 = r13;
            goto L12
        L6:
            r5 = r12;
            goto L8
        L22:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showAppPolicyView");
        }
    }

    void A9();

    void WG(boolean r1);

    void ei(boolean r1, @NotNull String r2, @Nullable Function1<? super Boolean, Unit> r3, @Nullable Function0<Unit> r4, @Nullable Function0<Unit> r5, @Nullable Function0<Unit> r6);
}
