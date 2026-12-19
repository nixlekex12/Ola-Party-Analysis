package com.google.gson.internal.bind;

import com.google.gson.internal.C$Gson$Types;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements s {
    private final com.google.gson.internal.b a;

    private static final class a<E> extends r<Collection<E>> {
        private final r<E> a;
        private final com.google.gson.internal.f<? extends Collection<E>> b;

        public a(com.google.gson.e r2, Type r3, r<E> r4, com.google.gson.internal.f<? extends Collection<E>> r5) {
            this.a = new m(r2, r4, r3);
            this.b = r5;
        }

        public Collection<E> a(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L6;
            r3.C();
            return null;
        L6:
            Collection<E> r0 = this.b.construct();
            r3.a();
        L8:
            if (r3.j() == false) goto L10;
            r0.add(this.a.read(r3));
            goto L8
        L10:
            r3.g();
            return r0;
        }

        public void b(com.google.gson.stream.b r3, Collection<E> r4) throws IOException {
            if (r4 != null) goto L5;
            r3.p();
            return;
        L5:
            r3.c();
            Iterator<E> r5 = r4.iterator();
        L7:
            if (r5.hasNext() == false) goto L9;
            E r0 = r5.next();
            this.a.write(r3, r0);
            goto L7
        L9:
            r3.g();
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Object read(com.google.gson.stream.a r1) throws IOException {
            return a(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Object r2) throws IOException {
            b(r1, (Collection) r2);
        }
    }

    public b(com.google.gson.internal.b r1) {
        this.a = r1;
    }

    @Override // com.google.gson.s
    public <T> r<T> create(com.google.gson.e r4, com.google.gson.reflect.a<T> r5) {
        Type r0 = r5.getType();
        Class<? super T> r1 = r5.getRawType();
        if (Collection.class.isAssignableFrom(r1) == true) goto L6;
        return null;
    L6:
        Type r2 = C$Gson$Types.getCollectionElementType(r0, r1);
        return new a(r4, r2, r4.n(com.google.gson.reflect.a.get(r2)), this.a.a(r5));
    }
}
