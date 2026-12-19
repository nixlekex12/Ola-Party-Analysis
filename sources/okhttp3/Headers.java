package okhttp3;

import com.google.firebase.heartbeatinfo.e;
import com.tradplus.ads.common.serialization.parser.deserializer.k0;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.internal.c;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.o;
import kotlin.text.h;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Headers implements Iterable<Pair<? extends String, ? extends String>>, kotlin.jvm.internal.markers.a {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final String[] namesAndValues;

    @Metadata
    public static final class Builder {

        @NotNull
        private final List<String> namesAndValues;

        public Builder() {
            this.namesAndValues = new ArrayList(20);
        }

        @NotNull
        public final Builder add(@NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, "line");
            int r0 = h.g0(r8, ':', 0, false, 6, null);
            if (r0 == (-1)) goto L5;
            boolean r3 = true;
        L6:
            if (r3 == false) goto L10;
            String r2 = r8.substring(0, r0);
            Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String…ing(startIndex, endIndex)");
            String r4 = h.f1(r2).toString();
            String r9 = r8.substring(r0 + 1);
            Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).substring(startIndex)");
            add(r4, r9);
            return this;
        L10:
            throw new IllegalArgumentException(Intrinsics.o("Unexpected header: ", r8).toString());
        L5:
            r3 = false;
            goto L6
        }

        @NotNull
        public final Builder add(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            Companion r0 = Headers.Companion;
            Companion.access$checkName(r0, r2);
            Companion.access$checkValue(r0, r3, r2);
            addLenient$okhttp(r2, r3);
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final Builder add(@NotNull String r4, @NotNull Instant r5) {
            Intrinsics.checkNotNullParameter(r4, "name");
            Intrinsics.checkNotNullParameter(r5, "value");
            add(r4, new Date(k0.a(r5)));
            return this;
        }

        @NotNull
        public final Builder add(@NotNull String r2, @NotNull Date r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            add(r2, DatesKt.toHttpDateString(r3));
            return this;
        }

        @NotNull
        public final Builder addAll(@NotNull Headers r5) {
            Intrinsics.checkNotNullParameter(r5, "headers");
            int r0 = r5.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            int r2 = r1 + 1;
            addLenient$okhttp(r5.name(r1), r5.value(r1));
            r1 = r2;
            goto L3
        L5:
            return this;
        }

        @NotNull
        public final Builder addLenient$okhttp(@NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, "line");
            int r0 = h.g0(r8, ':', 1, false, 4, null);
            if (r0 == (-1)) goto L6;
            String r3 = r8.substring(0, r0);
            Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String…ing(startIndex, endIndex)");
            String r9 = r8.substring(r0 + 1);
            Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).substring(startIndex)");
            addLenient$okhttp(r3, r9);
        L9:
            return this;
        L6:
            if (r8.charAt(0) != ':') goto L8;
            r8 = r8.substring(1);
            Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).substring(startIndex)");
        L8:
            addLenient$okhttp("", r8);
            goto L9
        }

        @NotNull
        public final Builder addLenient$okhttp(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            getNamesAndValues$okhttp().add(r2);
            getNamesAndValues$okhttp().add(h.f1(r3).toString());
            return this;
        }

        @NotNull
        public final Builder addUnsafeNonAscii(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            Companion.access$checkName(Headers.Companion, r2);
            addLenient$okhttp(r2, r3);
            return this;
        }

        @NotNull
        public final Headers build() {
            Object[] r1 = this.namesAndValues.toArray(new String[0]);
            if (r1 == null) goto L7;
            return new Headers((String[]) r1, null);
        L7:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        @Nullable
        public final String get(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "name");
            int r0 = this.namesAndValues.size() - 2;
            int r1 = c.c(r0, 0, -2);
            if (r1 > r0) goto L11;
        L4:
            int r2 = r0 - 2;
            if (h.z(r6, this.namesAndValues.get(r0), true) == true) goto L7;
            if (r0 == r1) goto L15;
            r0 = r2;
            goto L4
        L15:
            return null;
        L7:
            return this.namesAndValues.get(r0 + 1);
        L11:
            return null;
        }

        @NotNull
        public final List<String> getNamesAndValues$okhttp() {
            return this.namesAndValues;
        }

        @NotNull
        public final Builder removeAll(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "name");
            int r0 = 0;
        L4:
            if (r0 >= getNamesAndValues$okhttp().size()) goto L9;
            if (h.z(r4, getNamesAndValues$okhttp().get(r0), true) == false) goto L8;
            getNamesAndValues$okhttp().remove(r0);
            getNamesAndValues$okhttp().remove(r0);
            r0 = r0 - 2;
        L8:
            r0 = r0 + 2;
            goto L4
        L9:
            return this;
        }

        @NotNull
        public final Builder set(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            Companion r0 = Headers.Companion;
            Companion.access$checkName(r0, r2);
            Companion.access$checkValue(r0, r3, r2);
            removeAll(r2);
            addLenient$okhttp(r2, r3);
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final Builder set(@NotNull String r4, @NotNull Instant r5) {
            Intrinsics.checkNotNullParameter(r4, "name");
            Intrinsics.checkNotNullParameter(r5, "value");
            return set(r4, new Date(k0.a(r5)));
        }

        @NotNull
        public final Builder set(@NotNull String r2, @NotNull Date r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            set(r2, DatesKt.toHttpDateString(r3));
            return this;
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void access$checkName(Companion r0, String r1) {
            r0.checkName(r1);
        }

        public static final /* synthetic */ void access$checkValue(Companion r0, String r1, String r2) {
            r0.checkValue(r1, r2);
        }

        public static final /* synthetic */ String access$get(Companion r0, String[] r1, String r2) {
            return r0.get(r1, r2);
        }

        private final void checkName(String r8) {
            if (r8.length() <= 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L21;
            int r1 = r8.length();
            int r3 = 0;
        L8:
            if (r3 >= r1) goto L19;
            int r4 = r3 + 1;
            char r5 = r8.charAt(r3);
            if ('!' <= r5) goto L12;
        L14:
            boolean r6 = false;
        L15:
            if (r6 == false) goto L18;
            r3 = r4;
            goto L8
        L18:
            throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(r5), Integer.valueOf(r3), r8}).toString());
        L12:
            if (r5 >= 127) goto L14;
            r6 = true;
            goto L15
        L19:
            return;
        L21:
            throw new IllegalArgumentException("name is empty".toString());
        L5:
            r0 = false;
            goto L6
        }

        private final void checkValue(String r8, String r9) {
            int r0 = r8.length();
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L24;
            int r3 = r2 + 1;
            char r4 = r8.charAt(r2);
            if (r4 != '\t') goto L7;
        L15:
            boolean r5 = true;
        L16:
            if (r5 == false) goto L17;
            r2 = r3;
            goto L3
        L17:
            String r1 = Util.format("Unexpected char %#04x at %d in %s value", new Object[]{Integer.valueOf(r4), Integer.valueOf(r2), r9});
            if (Util.isSensitiveHeader(r9) == false) goto L20;
            String r10 = "";
        L22:
            throw new IllegalArgumentException(Intrinsics.o(r1, r10).toString());
        L20:
            r10 = Intrinsics.o(": ", r8);
            goto L22
        L7:
            if (' ' <= r4) goto L9;
        L11:
            boolean r6 = false;
        L12:
            if (r6 == true) goto L15;
            r5 = false;
            goto L16
        L9:
            if (r4 >= 127) goto L11;
            r6 = true;
            goto L12
        }

        private final String get(String[] r6, String r7) {
            int r0 = r6.length - 2;
            int r1 = c.c(r0, 0, -2);
            if (r1 > r0) goto L11;
        L4:
            int r2 = r0 - 2;
            if (h.z(r7, r6[r0], true) == true) goto L7;
            if (r0 == r1) goto L15;
            r0 = r2;
            goto L4
        L15:
            return null;
        L7:
            return r6[r0 + 1];
        L11:
            return null;
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m890deprecated_of(@NotNull Map<String, String> r2) {
            Intrinsics.checkNotNullParameter(r2, "headers");
            return of(r2);
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m891deprecated_of(@NotNull String... r2) {
            Intrinsics.checkNotNullParameter(r2, "namesAndValues");
            return of((String[]) Arrays.copyOf(r2, r2.length));
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final Headers of(@NotNull Map<String, String> r5) {
            Intrinsics.checkNotNullParameter(r5, "<this>");
            String[] r0 = new String[r5.size() * 2];
            Iterator<Map.Entry<String, String>> r6 = r5.entrySet().iterator();
            int r1 = 0;
        L4:
            if (r6.hasNext() == false) goto L7;
            Map.Entry<String, String> r2 = r6.next();
            String r3 = r2.getKey();
            String r4 = r2.getValue();
            String r7 = h.f1(r3).toString();
            String r8 = h.f1(r4).toString();
            checkName(r7);
            checkValue(r8, r7);
            r0[r1] = r7;
            r0[r1 + 1] = r8;
            r1 = r1 + 2;
            goto L4
        L7:
            return new Headers(r0, null);
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final Headers of(@NotNull String... r9) {
            Intrinsics.checkNotNullParameter(r9, "namesAndValues");
            int r3 = 0;
            if ((r9.length % 2) != 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L26;
            String[] r10 = (String[]) r9.clone();
            int r1 = r10.length;
            int r4 = 0;
        L8:
            if (r4 >= r1) goto L17;
            int r5 = r4 + 1;
            String r6 = r10[r4];
            if (r6 == null) goto L12;
            boolean r7 = true;
        L13:
            if (r7 == false) goto L16;
            r10[r4] = h.f1(r6).toString();
            r4 = r5;
            goto L8
        L16:
            throw new IllegalArgumentException("Headers cannot be null".toString());
        L12:
            r7 = false;
            goto L13
        L17:
            int r2 = c.c(0, r10.length - 1, 2);
            if (r2 < 0) goto L24;
        L19:
            int r8 = r3 + 2;
            String r11 = r10[r3];
            String r12 = r10[r3 + 1];
            checkName(r11);
            checkValue(r12, r11);
            if (r3 == r2) goto L24;
            r3 = r8;
        L24:
            return new Headers(r10, null);
        L26:
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        L5:
            r0 = false;
            goto L6
        }
    }

    static {
        Companion = new Companion(null);
    }

    private Headers(String[] r1) {
        this.namesAndValues = r1;
    }

    public /* synthetic */ Headers(String[] r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final Headers of(@NotNull Map<String, String> r1) {
        return Companion.of(r1);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final Headers of(@NotNull String... r1) {
        return Companion.of(r1);
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m889deprecated_size() {
        return size();
    }

    public final long byteCount() {
        String[] r0 = this.namesAndValues;
        long r1 = r0.length * 2;
        int r2 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r1 = r1 + ((long) this.namesAndValues[r3].length());
        r3 = r3 + 1;
        goto L3
    L5:
        return r1;
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof Headers) == true) goto L5;
    L7:
        return false;
    L5:
        if (Arrays.equals(this.namesAndValues, ((Headers) r2).namesAndValues) == false) goto L7;
        return true;
    }

    @Nullable
    public final String get(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "name");
        return Companion.access$get(Companion, this.namesAndValues, r3);
    }

    @Nullable
    public final Date getDate(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        String r3 = get(r2);
        if (r3 != null) goto L6;
        return null;
    L6:
        return DatesKt.toHttpDateOrNull(r3);
    }

    @IgnoreJRERequirement
    @Nullable
    public final Instant getInstant(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Date r3 = getDate(r2);
        if (r3 != null) goto L6;
        return null;
    L6:
        return e.a(r3);
    }

    public int hashCode() {
        return Arrays.hashCode(this.namesAndValues);
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Pair<? extends String, ? extends String>> iterator() {
        int r0 = size();
        Pair[] r1 = new Pair[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L6;
        r1[r2] = o.a(name(r2), value(r2));
        r2 = r2 + 1;
        goto L3
    L6:
        return kotlin.jvm.internal.h.a(r1);
    }

    @NotNull
    public final String name(int r2) {
        return this.namesAndValues[r2 * 2];
    }

    @NotNull
    public final Set<String> names() {
        TreeSet r0 = new TreeSet(h.B(d0.a));
        int r1 = size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        int r3 = r2 + 1;
        r0.add(name(r2));
        r2 = r3;
        goto L3
    L5:
        Set<String> r4 = Collections.unmodifiableSet(r0);
        Intrinsics.checkNotNullExpressionValue(r4, "unmodifiableSet(result)");
        return r4;
    }

    @NotNull
    public final Builder newBuilder() {
        Builder r0 = new Builder();
        r.B(r0.getNamesAndValues$okhttp(), this.namesAndValues);
        return r0;
    }

    @JvmName
    public final int size() {
        return this.namesAndValues.length / 2;
    }

    @NotNull
    public final Map<String, List<String>> toMultimap() {
        TreeMap r0 = new TreeMap(h.B(d0.a));
        int r1 = size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        int r3 = r2 + 1;
        String r4 = name(r2);
        Locale r5 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r5, "US");
        String r6 = r4.toLowerCase(r5);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toLowerCase(locale)");
        List r7 = (List) r0.get(r6);
        if (r7 != null) goto L7;
        r7 = new ArrayList(2);
        r0.put(r6, r7);
    L7:
        r7.add(value(r2));
        r2 = r3;
        goto L3
    L8:
        return r0;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        int r1 = size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        int r3 = r2 + 1;
        String r4 = name(r2);
        String r5 = value(r2);
        r0.append(r4);
        r0.append(": ");
        if (Util.isSensitiveHeader(r4) == false) goto L7;
        r5 = "██";
    L7:
        r0.append(r5);
        r0.append("\n");
        r2 = r3;
        goto L3
    L8:
        String r6 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "StringBuilder().apply(builderAction).toString()");
        return r6;
    }

    @NotNull
    public final String value(int r2) {
        return this.namesAndValues[(r2 * 2) + 1];
    }

    @NotNull
    public final List<String> values(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "name");
        int r0 = size();
        ArrayList r1 = null;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L10;
        int r3 = r2 + 1;
        if (h.z(r7, name(r2), true) == false) goto L9;
        if (r1 != null) goto L8;
        r1 = new ArrayList(2);
    L8:
        r1.add(value(r2));
    L9:
        r2 = r3;
        goto L3
    L10:
        if (r1 == null) goto L13;
        List<String> r8 = Collections.unmodifiableList(r1);
        Intrinsics.checkNotNullExpressionValue(r8, "{\n      Collections.unmodifiableList(result)\n    }");
        return r8;
    L13:
        return r.m();
    }
}
