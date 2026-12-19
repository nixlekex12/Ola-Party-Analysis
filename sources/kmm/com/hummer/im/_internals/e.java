package kmm.com.hummer.im._internals;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @NotNull
    public static final a d = null;

    @NotNull
    private static final Map<String, String> e = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "area");
            String r0 = (String) e.a().get(r2);
            if (r0 != null) goto L6;
            return r2;
        L6:
            return r0;
        }

        @JvmStatic
        @NotNull
        public final e b(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "components");
            List<String> r7 = new Regex("/").split(r6, 0);
            if (r7.isEmpty() == true) goto L13;
            ListIterator<String> r0 = r7.listIterator(r7.size());
        L6:
            if (r0.hasPrevious() == false) goto L13;
            if (r0.previous().length() != 0) goto L10;
            boolean r3 = true;
        L11:
            if (r3 == true) goto L6;
            List r8 = r.N0(r7, r0.nextIndex() + 1);
        L14:
            Object[] r9 = r8.toArray(new String[0]);
            if (r9 == null) goto L31;
            String[] r10 = (String[]) r9;
            String[] r1 = {"china", "private", "share"};
            int r4 = 0;
        L18:
            if (r4 >= 3) goto L29;
            if (r10.length <= r4) goto L27;
            if (r10[r4].length() <= 0) goto L24;
            boolean r5 = true;
        L25:
            if (r5 == false) goto L27;
            r1[r4] = r10[r4];
            goto L27
        L24:
            r5 = false;
        L27:
            r4 = r4 + 1;
            goto L18
        L29:
            return new e(r1[0], r1[1], r1[2]);
        L31:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        L10:
            r3 = false;
        L13:
            r8 = r.m();
            goto L14
        }
    }

    static {
        d = new a(null);
        LinkedHashMap r0 = new LinkedHashMap();
        e = r0;
        r0.put("china", "cn");
        r0.put("indonesia", "ap_southeast");
        r0.put("america", "us");
        r0.put("brazil", "sa_east");
        r0.put("india", "ap_south");
    }

    public e(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "area");
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "name");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static final /* synthetic */ Map a() {
        return e;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return this.a + '/' + this.b + '/' + this.c;
    }
}
