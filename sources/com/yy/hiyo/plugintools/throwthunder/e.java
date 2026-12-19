package com.yy.hiyo.plugintools.throwthunder;

import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.pushsvc.BuildConfig;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    public static final e a = null;

    @SourceDebugExtension
    public static final class a implements j0 {
        final /* synthetic */ Function1<String, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super String, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@Nullable List<Integer> r3) {
            String r0 = "";
            if (r3 == null) goto L13;
            Integer r4 = (Integer) r.j0(r3);
            if (r4 == null) goto L13;
            int r5 = r4.intValue();
            t.a r6 = ((t) ServiceManagerProxy.getService(t.class)).W3(r5);
            if (r6 == null) goto L9;
            String r7 = r6.a;
        L10:
            if (r7 == null) goto L13;
            Intrinsics.checkNotNullExpressionValue(r7, "serviceOf<IHonorService>…eFromCache(it)?.url ?: \"\"");
            r0 = r7;
            goto L13
        L9:
            r7 = null;
        L13:
            this.a.invoke(r0);
        }
    }

    static {
        a = new e();
    }

    private e() {
    }

    @NotNull
    public final String a(long r12) {
        if (r12 <= 3600) goto L5;
        long r6 = r12 / ((long) BuildConfig.VERSION_CODE);
        StringBuilder r8 = new StringBuilder();
        d0 r9 = d0.a;
        String r7 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r6)}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        r8.append(r7);
        r8.append(':');
        String r10 = r8.toString();
    L6:
        long r11 = 60;
        long r13 = (r12 % ((long) BuildConfig.VERSION_CODE)) / r11;
        long r14 = r12 % r11;
        if (TextUtils.isEmpty(r10) == true) goto L9;
        StringBuilder r0 = new StringBuilder();
        r0.append(r10);
        d0 r15 = d0.a;
        String r16 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r13)}, 1));
        Intrinsics.checkNotNullExpressionValue(r16, "format(format, *args)");
        r0.append(r16);
        r0.append(':');
        String r17 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r14)}, 1));
    L10:
        Intrinsics.checkNotNullExpressionValue(r17, "format(format, *args)");
        r0.append(r17);
        return r0.toString();
    L9:
        r0 = new StringBuilder();
        d0 r18 = d0.a;
        String r19 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r13)}, 1));
        Intrinsics.checkNotNullExpressionValue(r19, "format(format, *args)");
        r0.append(r19);
        r0.append(':');
        r17 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r14)}, 1));
        goto L10
    L5:
        r10 = "";
        goto L6
    }

    public final void b(long r3, @NotNull Function1<? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        ((t) ServiceManagerProxy.getService(t.class)).at(r3, new a(r5));
    }
}
