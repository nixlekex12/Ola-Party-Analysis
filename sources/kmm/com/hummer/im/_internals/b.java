package kmm.com.hummer.im._internals;

import android.content.Context;
import android.content.SharedPreferences;
import com.huawei.hms.actions.SearchIntents;
import java.util.Arrays;
import java.util.Locale;
import kmm.com.hummer.im._internals.shared.h;
import kmm.com.hummer.im.model.completion.f;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b implements h {

    @NotNull
    public static final a c = null;

    @Nullable
    private static b d;
    private static int e;
    private static int f;

    @Nullable
    private SharedPreferences a;

    @Nullable
    private kmm.com.hummer.im.model.id.e b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final b a() {
            b r0 = b.a();
            if (r0 != null) goto L6;
            b r1 = new b(null);
            b.b(r1);
            return r1;
        L6:
            return r0;
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.b$b, reason: collision with other inner class name */
    @Metadata
    public interface InterfaceC2747b {
        void a(@NotNull SharedPreferences.Editor r1);
    }

    @Metadata
    public interface c<ResultType> {
        @Nullable
        ResultType a(@Nullable SharedPreferences r1);
    }

    static {
        c = new a(null);
    }

    private b() {
    }

    public /* synthetic */ b(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ b a() {
        return d;
    }

    public static final /* synthetic */ void b(b r0) {
        d = r0;
    }

    private final boolean o() {
        if (this.a != null) goto L5;
    L7:
        return false;
    L5:
        if (kmm.com.hummer.im.d.a.C(this.b) == false) goto L7;
        return true;
    }

    private final String p() {
        StringBuilder r0 = new StringBuilder();
        r0.append("me: ");
        r0.append(kmm.com.hummer.im.d.a.u());
        r0.append(", isRunning: ");
        if (this.a == null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        r0.append(", opening: ");
        r0.append(f);
        r0.append(", closing: ");
        r0.append(e);
        return r0.toString();
    L5:
        r1 = false;
        goto L6
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public kotlin.reflect.c<? extends Object>[] d() {
        return null;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void f() {
        e++;
        kmm.com.hummer.im._internals.log.trace.a.C2753a r0 = kmm.com.hummer.im._internals.log.trace.a.f;
        kmm.com.hummer.im._internals.bridge.h.d("PSTOR", r0.a("close"));
        if (o() == true) goto L6;
        kmm.com.hummer.im._internals.bridge.h.e("PSTOR", r0.a("close").e("Nonsense closing: " + p()));
        return;
    L6:
        this.a = null;
        this.b = null;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public kotlin.reflect.c<? extends Object>[] g() {
        return new kotlin.reflect.c[]{z.b(kmm.com.hummer.im._internals.services.user.a.class)};
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void h() {
    }

    @Nullable
    public final <ResultType> ResultType k(@NotNull c<ResultType> r4) {
        Intrinsics.checkNotNullParameter(r4, SearchIntents.EXTRA_QUERY);
        if (o() == true) goto L6;
        kmm.com.hummer.im._internals.bridge.h.e("PSTOR", kmm.com.hummer.im._internals.log.trace.a.f.a("execute").e("Bad Context :  " + p()));
        return null;
    L6:
        SharedPreferences r0 = this.a;
        if (r0 == null) goto L12;
        ResultType r5 = r4.a(r0);
        if (r5 == null) goto L12;
        return r5;
    L12:
        return null;
    }

    public final void m(@NotNull InterfaceC2747b r5) {
        Intrinsics.checkNotNullParameter(r5, "edit");
        SharedPreferences r0 = this.a;
        if (o() == false) goto L12;
        if (r0 == null) goto L12;
        SharedPreferences.Editor r1 = r0.edit();
        Intrinsics.checkNotNullExpressionValue(r1, "editor");
        r5.a(r1);
        boolean r6 = r1.commit();
        kmm.com.hummer.im._internals.log.trace.a r2 = kmm.com.hummer.im._internals.log.trace.a.f.a("execute");
        StringBuilder r3 = new StringBuilder();
        r3.append("Done -> ");
        if (r6 == false) goto L9;
        String r7 = "success";
    L10:
        r3.append(r7);
        kmm.com.hummer.im._internals.bridge.h.a("PSTOR", r2.e(r3.toString()));
        return;
    L9:
        r7 = "fail";
    L12:
        kmm.com.hummer.im._internals.bridge.h.e("PSTOR", kmm.com.hummer.im._internals.log.trace.a.f.a("execute").e("Bad Context : " + p() + ' '));
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void s(@NotNull f r18) {
        Intrinsics.checkNotNullParameter(r18, "completion");
        f++;
        if (this.b == null) goto L5;
    L36:
        kmm.com.hummer.im._internals.bridge.h.e("PSTOR", kmm.com.hummer.im._internals.log.trace.a.f.a("open").e("Nonsense opening: " + p()));
        return;
    L5:
        if (this.a != null) goto L36;
        kmm.com.hummer.im.d r2 = kmm.com.hummer.im.d.a;
        kmm.com.hummer.im.model.id.e r6 = r2.u();
        this.b = r6;
        if (r6 != null) goto L11;
        kmm.com.hummer.im._internals.bridge.h.b("PrefStorage", kmm.com.hummer.im._internals.log.trace.a.f.a("openService").c("无效的Me对象 | " + p(), r6));
        kmm.com.hummer.im.model.completion.a.a(r18, new kmm.com.hummer.im.f(1011, "User not login."));
        return;
    L11:
        e r3 = r2.v();
        d0 r9 = d0.a;
        Locale r10 = Locale.US;
        Object[] r11 = new Object[3];
        String r12 = "";
        if (r3 == null) goto L15;
        String r13 = r3.b();
        if (r13 == null) goto L15;
    L16:
        r11[0] = r13;
        if (r3 == null) goto L20;
        String r14 = r3.d();
        if (r14 == null) goto L20;
    L21:
        r11[1] = r14;
        if (r3 == null) goto L27;
        String r4 = r3.c();
        if (r4 == null) goto L27;
        r12 = r4;
    L27:
        r11[2] = r12;
        String r15 = String.format(r10, "svc_%s_cim_%s_%s_proxy", Arrays.copyOf(r11, 3));
        Intrinsics.checkNotNullExpressionValue(r15, "format(locale, format, *args)");
        String r5 = String.format(r10, "im_%d_%d_%s", Arrays.copyOf(new Object[]{kmm.com.hummer.im._internals.a.c, Long.valueOf(r6.a()), r15}, 3));
        Intrinsics.checkNotNullExpressionValue(r5, "format(locale, format, *args)");
        Context r7 = kmm.com.hummer.im._internals.a.b;
        if (r7 == null) goto L30;
        SharedPreferences r8 = r7.getSharedPreferences(r5, 0);
    L31:
        this.a = r8;
        kmm.com.hummer.im._internals.log.trace.a.C2753a r16 = kmm.com.hummer.im._internals.log.trace.a.f;
        kmm.com.hummer.im._internals.bridge.h.d("PSTOR", r16.a("open").c("prefName", r5));
        if (this.a != null) goto L34;
        kmm.com.hummer.im._internals.bridge.h.b("PrefStorage", r16.a("openService").c("无法创建Preferences文件 | " + p(), this.a));
    L34:
        kmm.com.hummer.im.model.completion.a.d(r18);
        return;
    L30:
        r8 = null;
    L20:
        r14 = "";
    L15:
        r13 = "";
        goto L16
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public kotlin.reflect.c<? extends Object>[] v() {
        return null;
    }
}
