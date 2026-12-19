package kmm.com.hummer.im._internals.chatsvc;

import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kmm.com.hummer.im._internals.bridge.h;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    @JvmStatic
    @Nullable
    public static final kmm.com.hummer.im.model.id.d a(@Nullable String r5, long r6) {
        if (r5 != null) goto L5;
        return null;
    L5:
        List<String> r7 = new Regex("/").split(r5, 0);
        if (r7.isEmpty() == true) goto L16;
        ListIterator<String> r1 = r7.listIterator(r7.size());
    L9:
        if (r1.hasPrevious() == false) goto L16;
        if (r1.previous().length() != 0) goto L13;
        boolean r4 = true;
    L14:
        if (r4 == true) goto L9;
        List r8 = r.N0(r7, r1.nextIndex() + 1);
    L17:
        Object[] r9 = r8.toArray(new String[0]);
        if (r9 == null) goto L49;
        String[] r10 = (String[]) r9;
        if (r10.length > 0) goto L22;
        return null;
    L22:
        String r2 = r10[0].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (r10.length < 2) goto L25;
        String r11 = r10[1];
    L26:
        int r3 = r2.hashCode();
        if (r3 == 96801) goto L42;
        if (r3 == 3599307) goto L38;
        if (r3 == 98629247) goto L34;
        return null;
    L34:
        if (r2.equals("group") == true) goto L55;
        return null;
    L55:
        return new kmm.com.hummer.im.model.id.b(r6);
    L38:
        if (r2.equals("user") == true) goto L56;
        return null;
    L56:
        return new kmm.com.hummer.im.model.id.e(r6);
    L42:
        if (r2.equals("app") == false) goto L61;
        if (r11 != null) goto L47;
        h.b("IdentifiableHelper", kmm.com.hummer.im._internals.log.trace.a.f.a("makeIdentifiable").e("AppSession").c("error", "[Format error]: format should be app/xxx"));
        return null;
    L47:
        return new kmm.com.hummer.im.model.id.a(r11, r6, null);
    L61:
        return null;
    L25:
        r11 = null;
        goto L26
    L49:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    L13:
        r4 = false;
    L16:
        r8 = r.m();
        goto L17
    }

    @JvmStatic
    @Nullable
    public static final String b(@Nullable kmm.com.hummer.im.model.id.d r2) {
        if ((r2 instanceof kmm.com.hummer.im.model.id.e) == false) goto L7;
        return "user";
    L7:
        if ((r2 instanceof kmm.com.hummer.im.model.id.b) == false) goto L11;
        return "group";
    L11:
        if ((r2 instanceof kmm.com.hummer.im.model.id.a) == true) goto L13;
        return null;
    L13:
        return "app/" + ((kmm.com.hummer.im.model.id.a) r2).c();
    }
}
