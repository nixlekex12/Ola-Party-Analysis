package kshark;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class AndroidObjectInspectorsKt {
    public static final /* synthetic */ void a(s r0, r r1, h r2) {
        e(r0, r1, r2);
    }

    public static final /* synthetic */ String b(h r0, String r1) {
        return f(r0, r1);
    }

    public static final /* synthetic */ void c(s r0, HeapObject.HeapInstance r1, HeapObject.HeapInstance r2, String r3) {
        h(r0, r1, r2, r3);
    }

    public static final /* synthetic */ boolean d(HeapObject.HeapInstance r0) {
        return j(r0);
    }

    private static final void e(s r7, r r8, h r9) {
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.c().h() == false) goto L7;
        return;
    L7:
        HeapObject r0 = r9.c().e();
        Intrinsics.e(r0);
        s r1 = new s(r0);
        r8.inspect(r1);
        String r10 = r9.a().q() + '#' + r9.b() + ':';
        LinkedHashSet<String> r11 = r7.b();
        LinkedHashSet<String> r2 = r1.b();
        ArrayList r3 = new ArrayList(kotlin.collections.r.w(r2, 10));
        Iterator<T> r4 = r2.iterator();
    L9:
        if (r4.hasNext() == false) goto L11;
        r3.add(r10 + ' ' + ((String) r4.next()));
        goto L9
    L11:
        kotlin.collections.r.A(r11, r3);
        Set<String> r12 = r7.c();
        Set<String> r5 = r1.c();
        ArrayList r6 = new ArrayList(kotlin.collections.r.w(r5, 10));
        Iterator<T> r13 = r5.iterator();
    L13:
        if (r13.hasNext() == false) goto L15;
        r6.add(r10 + ' ' + ((String) r13.next()));
        goto L13
    L15:
        kotlin.collections.r.A(r12, r6);
        Set<String> r14 = r7.d();
        Set<String> r15 = r1.d();
        ArrayList r16 = new ArrayList(kotlin.collections.r.w(r15, 10));
        Iterator<T> r17 = r15.iterator();
    L17:
        if (r17.hasNext() == false) goto L19;
        r16.add(r10 + ' ' + ((String) r17.next()));
        goto L17
    L19:
        kotlin.collections.r.A(r14, r16);
    }

    private static final String f(h r2, String r3) {
        return r2.a().q() + '#' + r2.b() + " is " + r3;
    }

    @NotNull
    public static final h g(@NotNull HeapObject.HeapInstance r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "declaringClassName");
        Intrinsics.checkNotNullParameter(r5, "fieldName");
        h r0 = r3.l(r4, r5);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException('\n' + r3.r() + " is expected to have a " + r4 + '.' + r5 + " field which cannot be found. \nThis might be due to the app code being obfuscated. If that's the case, then the heap analysis \nis unable to proceed without a mapping file to deobfuscate class names. \nYou can run LeakCanary on obfuscated builds by following the instructions at \nhttps://square.github.io/leakcanary/recipes/#using-leakcanary-with-obfuscated-apps\n      ");
    }

    private static final void h(s r5, HeapObject.HeapInstance r6, HeapObject.HeapInstance r7, String r8) {
        if (r6.t("android.app.Activity") == false) goto L17;
        h r9 = r6.l("android.app.Activity", "mDestroyed");
        if (r9 == null) goto L9;
        j r10 = r9.c();
        if (r10 == null) goto L9;
        Boolean r11 = r10.a();
    L10:
        if (r11 != null) goto L12;
        Set<String> r12 = r5.b();
        StringBuilder r13 = new StringBuilder();
    L25:
        r13.append(r8);
        r13.append(".mOuterContext is an instance of ");
        String r14 = r6.r();
    L19:
        r13.append(r14);
        String r15 = r13.toString();
    L20:
        r12.add(r15);
        return;
    L12:
        if (r11.booleanValue() == false) goto L14;
        r12 = r5.c();
        r13 = new StringBuilder();
        r13.append(r8);
        r13.append(".mOuterContext is an instance of ");
        r13.append(r6.r());
        r14 = " with Activity.mDestroyed true";
        goto L19
    L14:
        r12 = r5.d();
        r13 = new StringBuilder();
        r13.append(r8);
        r13.append(".mOuterContext is an instance of ");
        r13.append(r6.r());
        r14 = " with Activity.mDestroyed false";
    L9:
        r11 = null;
        goto L10
    L17:
        if (r6.t("android.app.Application") == false) goto L21;
        r12 = r5.d();
        r13 = new StringBuilder();
        r13.append(r8);
        r13.append(".mOuterContext is an instance of ");
        r13.append(r6.r());
        r14 = " which extends android.app.Application";
        goto L19
    L21:
        long r0 = r6.g();
        long r3 = r7.g();
        r12 = r5.b();
        if (r0 != r3) goto L24;
        r15 = r8 + ".mOuterContext == ContextImpl.this: not tied to any particular lifecycle";
        goto L20
    L24:
        r13 = new StringBuilder();
        goto L25
    }

    static /* synthetic */ void i(s r0, HeapObject.HeapInstance r1, HeapObject.HeapInstance r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "ContextImpl";
    L5:
        h(r0, r1, r2, r3);
    }

    private static final boolean j(HeapObject.HeapInstance r3) {
        h r4 = r3.l("android.app.ContextImpl", "mOuterContext");
        Intrinsics.e(r4);
        HeapObject.HeapInstance r5 = r4.d();
        Intrinsics.e(r5);
        if (r5.t("android.app.Activity") == false) goto L13;
        h r6 = r5.l("android.app.Activity", "mDestroyed");
        if (r6 == null) goto L9;
        j r7 = r6.c();
        if (r7 == null) goto L9;
        boolean r8 = Intrinsics.c(r7.a(), Boolean.TRUE);
    L10:
        if (r8 == false) goto L14;
        return true;
    L14:
        return false;
    L9:
        r8 = false;
        goto L10
    L13:
        return false;
    }

    @Nullable
    public static final HeapObject.HeapInstance k(@NotNull HeapObject.HeapInstance r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        HeapObject.HeapInstance r2 = l(r1);
        if (r2 != null) goto L5;
    L7:
        return null;
    L5:
        if (r2.t("android.app.Activity") == false) goto L7;
        return r2;
    }

    @Nullable
    public static final HeapObject.HeapInstance l(@NotNull HeapObject.HeapInstance r13) {
        Intrinsics.checkNotNullParameter(r13, "<this>");
        Iterator r0 = kotlin.sequences.k.x(r13.p().l(), AndroidObjectInspectorsKt$unwrapComponentContext$matchingClassName$1.INSTANCE).iterator();
    L4:
        if (r0.hasNext() == false) goto L23;
        Object r1 = r0.next();
        String r9 = (String) r1;
        switch(r9.hashCode()) {
            case -880360069: goto L18;
            case 735120228: goto L15;
            case 762246857: goto L12;
            case 774146168: goto L9;
            default: goto L20;
        };
    L20:
        boolean r10 = false;
    L21:
        if (r10 == false) goto L4;
    L24:
        String r2 = (String) r1;
        if (r2 != null) goto L28;
        return null;
    L28:
        if (Intrinsics.c(r2, "android.content.ContextWrapper") == true) goto L30;
        return r13;
    L30:
        ArrayList r3 = new ArrayList();
    L31:
        boolean r4 = true;
    L32:
        if (r4 == false) goto L80;
        r3.add(Long.valueOf(r13.g()));
        h r5 = r13.l("android.content.ContextWrapper", "mBase");
        Intrinsics.e(r5);
        j r6 = r5.c();
        if (r6.g() == false) goto L79;
        HeapObject r7 = r6.e();
        Intrinsics.e(r7);
        HeapObject.HeapInstance r8 = r7.c();
        Intrinsics.e(r8);
        Iterator r11 = kotlin.sequences.k.x(r8.p().l(), AndroidObjectInspectorsKt$unwrapComponentContext$contextMatchingClassName$1.INSTANCE).iterator();
    L37:
        if (r11.hasNext() == false) goto L56;
        Object r12 = r11.next();
        String r14 = (String) r12;
        switch(r14.hashCode()) {
            case -880360069: goto L51;
            case 735120228: goto L48;
            case 762246857: goto L45;
            case 774146168: goto L42;
            default: goto L53;
        };
    L53:
        boolean r15 = false;
    L54:
        if (r15 == false) goto L37;
    L57:
        String r16 = (String) r12;
        boolean r17 = Intrinsics.c(r16, "android.content.ContextWrapper");
        if (Intrinsics.c(r16, "android.app.Activity") == true) goto L59;
        if (r13.t("com.android.internal.policy.DecorContext") == false) goto L68;
        h r18 = r13.l("com.android.internal.policy.DecorContext", "mPhoneWindow");
        if (r18 == null) goto L68;
        HeapObject.HeapInstance r19 = r18.d();
        Intrinsics.e(r19);
        h r110 = r19.l("android.view.Window", "mContext");
        Intrinsics.e(r110);
        r13 = r110.d();
        Intrinsics.e(r13);
        if (r13.t("android.app.Activity") == true) goto L66;
        r17 = r13.t("android.content.ContextWrapper");
    L70:
        if (Intrinsics.c(r16, "android.app.Service") == true) goto L78;
        if (Intrinsics.c(r16, "android.app.Application") == true) goto L78;
        if (r17 == false) goto L79;
        if (r3.contains(Long.valueOf(r13.g())) == true) goto L79;
    L78:
        return r13;
    L66:
        return r13;
    L68:
        r13 = r8;
        goto L70
    L59:
        return r8;
    L42:
        if (r14.equals("android.content.ContextWrapper") == false) goto L53;
    L52:
        r15 = true;
        goto L54
    L45:
        if (r14.equals("android.app.Service") == true) goto L52;
    L48:
        if (r14.equals("android.app.Application") == true) goto L52;
    L51:
        if (r14.equals("android.app.Activity") == false) goto L53;
    L56:
        r12 = null;
    L79:
        r4 = false;
        goto L32
    L80:
        return null;
    L9:
        if (r9.equals("android.content.ContextWrapper") == false) goto L20;
    L19:
        r10 = true;
        goto L21
    L12:
        if (r9.equals("android.app.Service") == true) goto L19;
    L15:
        if (r9.equals("android.app.Application") == true) goto L19;
    L18:
        if (r9.equals("android.app.Activity") == false) goto L20;
    L23:
        r1 = null;
        goto L24
    }
}
