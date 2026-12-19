package com.vungle.ads.internal.network.converters;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.p;
import kotlinx.serialization.h;
import kotlinx.serialization.json.m;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class JsonConverter<E> implements com.vungle.ads.internal.network.converters.a<ResponseBody, E> {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final kotlinx.serialization.json.a json = null;

    @NotNull
    private final p kType;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
        json = m.b(null, JsonConverter$Companion$json$1.INSTANCE, 1, null);
    }

    public JsonConverter(@NotNull p r2) {
        Intrinsics.checkNotNullParameter(r2, "kType");
        this.kType = r2;
    }

    @Override // com.vungle.ads.internal.network.converters.a
    public /* bridge */ /* synthetic */ Object convert(ResponseBody r1) {
        return convert2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    public E convert2(@Nullable ResponseBody r6) throws IOException {
        if (r6 != null) goto L17;
    L15:
        kotlin.io.b.a(r6, null);
        return null;
    L17:
        String r1 = r6.string();     // Catch: Throwable -> L10
        if (r1 == null) goto L15;
        E r2 = (E) json.d(h.b(kotlinx.serialization.json.a.d.a(), this.kType), r1);
        kotlin.io.b.a(r6, null);
        return r2;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        kotlin.io.b.a(r6, th);
        throw th;
    }
}
