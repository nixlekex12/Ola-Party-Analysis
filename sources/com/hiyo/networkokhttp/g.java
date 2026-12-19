package com.hiyo.networkokhttp;

import com.hiyo.grace.k0;
import com.hiyo.grace.s1;
import com.hiyo.netlibbase.NetLibDef;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.j0;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class g extends com.hiyo.grace.a {

    @Nullable
    private final Response a;

    @Nullable
    private final String b;

    @NotNull
    private final s1 c;

    @Metadata
    public static final class a extends s1 {
        final /* synthetic */ ResponseBody c;

        a(ResponseBody r1) {
            this.c = r1;
        }

        @Override // com.hiyo.grace.s1
        public long d() {
            ResponseBody r0 = this.c;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.contentLength();
        }

        @Override // com.hiyo.grace.s1
        @Nullable
        public k0 e() {
            ResponseBody r0 = this.c;
            String r1 = "";
            if (r0 == null) goto L11;
            MediaType r2 = r0.contentType();
            if (r2 == null) goto L11;
            String r3 = r2.toString();
            if (r3 == null) goto L11;
            r1 = r3;
        L11:
            return k0.e.b(r1);
        }

        @Override // com.hiyo.grace.s1
        @Nullable
        public BufferedSource i() {
            ResponseBody r0 = this.c;
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.source();
        }
    }

    public g(@Nullable Response r1, @Nullable String r2) {
        this.a = r1;
        this.b = r2;
        if (r1 == null) goto L5;
        ResponseBody r3 = r1.body();
    L6:
        this.c = new a(r3);
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.hiyo.grace.a
    @NotNull
    public s1 a() {
        return this.c;
    }

    @Override // com.hiyo.grace.a
    public void b() {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        this.c.close();     // Catch: Throwable -> L4
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Result.a r1 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
    }

    @Override // com.hiyo.grace.a
    public int c() {
        Response r0 = this.a;
        if (r0 != null) goto L7;
        return 31;
    L7:
        return r0.code();
    }

    @Override // com.hiyo.grace.a
    @NotNull
    public Map<String, List<String>> d() {
        Response r0 = this.a;
        if (r0 == null) goto L9;
        Headers r1 = r0.headers();
        if (r1 == null) goto L9;
        Map<String, List<String>> r2 = r1.toMultimap();
        if (r2 == null) goto L9;
        return r2;
    L9:
        return j0.h();
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String e(@Nullable String r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        Response r1 = this.a;
        if (r1 != null) goto L8;
        return null;
    L8:
        return Response.header$default(r1, r4, null, 2, null);
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String f(@Nullable String r2, @Nullable String r3) {
        if (r2 != null) goto L4;
        return r3;
    L4:
        Response r0 = this.a;
        if (r0 != null) goto L9;
        return null;
    L9:
        return r0.header(r2, r3);
    }

    @Override // com.hiyo.grace.a
    @NotNull
    public String g() {
        Response r0 = this.a;
        if (r0 == null) goto L5;
        Headers r1 = r0.headers();
    L7:
        return String.valueOf(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.hiyo.grace.a
    public boolean h() {
        Response r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isSuccessful();
    }

    @Override // com.hiyo.grace.a
    @NotNull
    public String i() {
        Response r0 = this.a;
        if (r0 == null) goto L5;
        String r1 = r0.message();
    L7:
        return String.valueOf(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.hiyo.grace.a
    @NotNull
    public String j() {
        return NetLibDef.OKHTTP.getNetLibName();
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String k() {
        return this.b;
    }
}
