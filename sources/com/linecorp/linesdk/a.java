package com.linecorp.linesdk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public class a<R> {
    private static final a<?> d = null;

    @NonNull
    private final LineApiResponseCode a;

    @Nullable
    private final R b;

    @NonNull
    private final LineApiError c;

    static {
        d = new a(LineApiResponseCode.SUCCESS, null, LineApiError.DEFAULT);
    }

    private a(@NonNull LineApiResponseCode r1, @Nullable R r2, @NonNull LineApiError r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static <T> a<T> a(@NonNull LineApiResponseCode r2, @NonNull LineApiError r3) {
        return new a(r2, null, r3);
    }

    @NonNull
    public static <T> a<T> b(@Nullable T r3) {
        if (r3 != null) goto L6;
        return (a<T>) d;
    L6:
        return new a(LineApiResponseCode.SUCCESS, r3, LineApiError.DEFAULT);
    }

    @NonNull
    public LineApiError c() {
        return this.c;
    }

    @NonNull
    public LineApiResponseCode d() {
        return this.a;
    }

    @NonNull
    public R e() {
        R r0 = this.b;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new NoSuchElementException("response data is null. Please check result by isSuccess before.");
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L23:
        return false;
    L8:
        if (getClass() != r4.getClass()) goto L23;
        a r5 = (a) r4;
        if (this.a == r5.a) goto L13;
        return false;
    L13:
        R r1 = this.b;
        if (r1 == null) goto L19;
        if (r1.equals(r5.b) == true) goto L22;
    L20:
        return false;
    L22:
        return this.c.equals(r5.c);
    L19:
        if (r5.b == null) goto L22;
        goto L20
    }

    public boolean f() {
        if (this.a != LineApiResponseCode.NETWORK_ERROR) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean g() {
        if (this.a != LineApiResponseCode.SUCCESS) goto L6;
        return true;
    L6:
        return false;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        R r1 = this.b;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return ((r0 + r2) * 31) + this.c.hashCode();
    L5:
        r2 = 0;
        goto L7
    }

    public String toString() {
        return "LineApiResponse{errorData=" + this.c + ", responseCode=" + this.a + ", responseData=" + this.b + '}';
    }
}
