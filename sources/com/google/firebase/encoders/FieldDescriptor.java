package com.google.firebase.encoders;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldDescriptor {
    private final String name;
    private final Map<Class<?>, Object> properties;

    /* JADX INFO: renamed from: com.google.firebase.encoders.FieldDescriptor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private final String name;
        private Map<Class<?>, Object> properties;

        Builder(String r1) {
            this.name = r1;
        }

        @NonNull
        public FieldDescriptor build() {
            String r1 = this.name;
            if (this.properties != null) goto L5;
            Map r2 = Collections.emptyMap();
        L7:
            return new FieldDescriptor(r1, r2, null);
        L5:
            r2 = Collections.unmodifiableMap(new HashMap(this.properties));
            goto L7
        }

        @NonNull
        public <T extends Annotation> Builder withProperty(@NonNull T r3) {
            if (this.properties != null) goto L5;
            this.properties = new HashMap();
        L5:
            this.properties.put(r3.annotationType(), r3);
            return this;
        }
    }

    private FieldDescriptor(String r1, Map<Class<?>, Object> r2) {
        this.name = r1;
        this.properties = r2;
    }

    /* synthetic */ FieldDescriptor(String r1, Map r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    @NonNull
    public static Builder builder(@NonNull String r1) {
        return new Builder(r1);
    }

    @NonNull
    public static FieldDescriptor of(@NonNull String r2) {
        return new FieldDescriptor(r2, Collections.emptyMap());
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FieldDescriptor) == true) goto L8;
        return false;
    L8:
        FieldDescriptor r6 = (FieldDescriptor) r5;
        if (this.name.equals(r6.name) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.properties.equals(r6.properties) == false) goto L13;
        return true;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    @Nullable
    public <T extends Annotation> T getProperty(@NonNull Class<T> r2) {
        return (T) this.properties.get(r2);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.properties.hashCode();
    }

    @NonNull
    public String toString() {
        return "FieldDescriptor{name=" + this.name + ", properties=" + this.properties.values() + "}";
    }
}
