package com.hiyo.networkcronet;

import android.text.TextUtils;
import com.hiyo.grace.k0;
import com.hiyo.grace.s1;
import com.hiyo.netlibbase.NetLibDef;
import com.yy.hago.cronet.r;
import com.yy.hago.cronet.s;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import okio.BufferedSource;
import org.chromium.net.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class f extends com.hiyo.grace.a {

    @Nullable
    private final Map<String, List<String>> a;

    @NotNull
    private s1 b;

    @Nullable
    private final r c;

    @Nullable
    private final f0.b d;

    @Metadata
    public static final class a extends s1 {
        final /* synthetic */ s c;

        a(s r1) {
            this.c = r1;
        }

        @Override // com.hiyo.grace.s1
        public long d() {
            s r0 = this.c;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.a();
        }

        @Override // com.hiyo.grace.s1
        @Nullable
        public k0 e() {
            s r0 = this.c;
            String r1 = "";
            if (r0 == null) goto L12;
            com.yy.hago.cronet.k r2 = r0.b();
            if (r2 == null) goto L7;
            String r3 = r2.toString();
        L8:
            if (r3 == null) goto L12;
            r1 = r3;
            goto L12
        L7:
            r3 = null;
        L12:
            return k0.e.b(r1);
        }

        @Override // com.hiyo.grace.s1
        @NotNull
        public BufferedSource i() {
            s r0 = this.c;
            if (r0 == null) goto L5;
            BufferedSource r1 = r0.e();
        L6:
            if (r1 == null) goto L9;
            return r1;
        L9:
            throw new IOException("body is null");
        L5:
            r1 = null;
            goto L6
        }
    }

    @Metadata
    public static final class b extends s1 {
        b() {
        }

        @Override // com.hiyo.grace.s1
        public long d() {
            return 0;
        }

        @Override // com.hiyo.grace.s1
        @Nullable
        public k0 e() {
            return null;
        }

        @Override // com.hiyo.grace.s1
        @Nullable
        public BufferedSource i() {
            return null;
        }
    }

    public f(@NotNull r r2) {
        Intrinsics.checkNotNullParameter(r2, "response");
        this.c = r2;
        this.d = null;
        this.a = r2.c();
        this.b = new a(r2.a());
    }

    public f(@NotNull f0.b r5) {
        Intrinsics.checkNotNullParameter(r5, "response");
        this.d = r5;
        this.c = null;
        Map<String, String> r6 = r5.b();
        if (r6 == null) goto L8;
        this.a = new HashMap(r6.size());
        Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();
    L6:
        if (r7.hasNext() == false) goto L9;
        Map.Entry<String, String> r0 = r7.next();
        String r1 = r0.getKey();
        String r2 = r0.getValue();
        Map<String, List<String>> r3 = this.a;
        Intrinsics.checkNotNullExpressionValue(r1, "key");
        r3.put(r1, kotlin.collections.r.e(r2));
    L9:
        this.b = new b();
        return;
    L8:
        this.a = null;
        goto L9
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public s1 a() {
        return this.b;
    }

    @Override // com.hiyo.grace.a
    public void b() throws IOException {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        this.b.close();     // Catch: Throwable -> L4
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Result.a r1 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
    }

    @Override // com.hiyo.grace.a
    public int c() {
        r r0 = this.c;
        if (r0 != null) goto L10;
        f0.b r1 = this.d;
        if (r1 != null) goto L11;
        return -1;
    L11:
        return r1.a();
    L10:
        return r0.b();
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public Map<String, List<String>> d() {
        return this.a;
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String e(@Nullable String r3) {
        Map<String, List<String>> r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.containsKey(r3) == false) goto L15;
        List<String> r4 = r0.get(r3);
        if (r4 != null) goto L14;
        return "";
    L14:
        return r4.get(r4.size() - 1);
    L15:
        return null;
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String f(@Nullable String r2, @Nullable String r3) {
        String r4 = e(r2);
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return r3;
    L6:
        return r4;
    }

    @Override // com.hiyo.grace.a
    @NotNull
    public String g() {
        Map<String, List<String>> r0 = this.a;
        if (r0 == null) goto L6;
        String r1 = r0.toString();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @Override // com.hiyo.grace.a
    public boolean h() {
        r r0 = this.c;
        if (r0 != null) goto L13;
        f0.b r1 = this.d;
        if (r1 == null) goto L14;
        int r2 = r1.a();
        if (200 <= r2) goto L10;
        return false;
    L10:
        if (r2 >= 300) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    L13:
        return r0.e();
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String i() {
        r r0 = this.c;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.f();
    }

    @Override // com.hiyo.grace.a
    @NotNull
    public String j() {
        return NetLibDef.CRONET.getNetLibName();
    }

    @Override // com.hiyo.grace.a
    @Nullable
    public String k() {
        r r0 = this.c;
        if (r0 == null) goto L6;
        String r1 = r0.g();
        if (r1 == null) goto L6;
        return r1;
    L6:
        f0.b r2 = this.d;
        if (r2 != null) goto L12;
        return null;
    L12:
        return r2.c();
    }
}
