package com.google.firebase.components;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class Component<T> {
    private final Set<Dependency> dependencies;
    private final ComponentFactory<T> factory;
    private final int instantiation;
    private final String name;
    private final Set<Qualified<? super T>> providedInterfaces;
    private final Set<Class<?>> publishedEvents;
    private final int type;

    /* JADX INFO: renamed from: com.google.firebase.components.Component$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder<T> {
        private final Set<Dependency> dependencies;
        private ComponentFactory<T> factory;
        private int instantiation;
        private String name;
        private final Set<Qualified<? super T>> providedInterfaces;
        private final Set<Class<?>> publishedEvents;
        private int type;

        @SafeVarargs
        private Builder(Qualified<T> r4, Qualified<? super T>... r5) {
            HashSet r0 = new HashSet();
            this.providedInterfaces = r0;
            this.dependencies = new HashSet();
            int r1 = 0;
            this.instantiation = 0;
            this.type = 0;
            this.publishedEvents = new HashSet();
            Preconditions.checkNotNull(r4, "Null interface");
            r0.add(r4);
            int r6 = r5.length;
        L3:
            if (r1 >= r6) goto L5;
            Preconditions.checkNotNull(r5[r1], "Null interface");
            r1 = r1 + 1;
            goto L3
        L5:
            Collections.addAll(this.providedInterfaces, r5);
        }

        /* synthetic */ Builder(Qualified r1, Qualified[] r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        @SafeVarargs
        private Builder(Class<T> r5, Class<? super T>... r6) {
            HashSet r0 = new HashSet();
            this.providedInterfaces = r0;
            this.dependencies = new HashSet();
            int r1 = 0;
            this.instantiation = 0;
            this.type = 0;
            this.publishedEvents = new HashSet();
            Preconditions.checkNotNull(r5, "Null interface");
            r0.add(Qualified.unqualified(r5));
            int r7 = r6.length;
        L3:
            if (r1 >= r7) goto L5;
            Class<? super T> r2 = r6[r1];
            Preconditions.checkNotNull(r2, "Null interface");
            this.providedInterfaces.add(Qualified.unqualified(r2));
            r1 = r1 + 1;
            goto L3
        }

        /* synthetic */ Builder(Class r1, Class[] r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        static /* synthetic */ Builder access$200(Builder r0) {
            return r0.intoSet();
        }

        @CanIgnoreReturnValue
        private Builder<T> intoSet() {
            this.type = 1;
            return this;
        }

        @CanIgnoreReturnValue
        private Builder<T> setInstantiation(int r3) {
            if (this.instantiation != 0) goto L5;
            boolean r0 = true;
        L6:
            Preconditions.checkState(r0, "Instantiation type has already been set.");
            this.instantiation = r3;
            return this;
        L5:
            r0 = false;
            goto L6
        }

        private void validateInterface(Qualified<?> r2) {
            Preconditions.checkArgument(!this.providedInterfaces.contains(r2), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        @CanIgnoreReturnValue
        public Builder<T> add(Dependency r2) {
            Preconditions.checkNotNull(r2, "Null dependency");
            validateInterface(r2.getInterface());
            this.dependencies.add(r2);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder<T> alwaysEager() {
            return setInstantiation(1);
        }

        public Component<T> build() {
            if (this.factory == null) goto L5;
            boolean r0 = true;
        L6:
            Preconditions.checkState(r0, "Missing required property: factory.");
            return new Component(this.name, new HashSet(this.providedInterfaces), new HashSet(this.dependencies), this.instantiation, this.type, this.factory, this.publishedEvents, null);
        L5:
            r0 = false;
            goto L6
        }

        @CanIgnoreReturnValue
        public Builder<T> eagerInDefaultApp() {
            return setInstantiation(2);
        }

        @CanIgnoreReturnValue
        public Builder<T> factory(ComponentFactory<T> r2) {
            this.factory = (ComponentFactory) Preconditions.checkNotNull(r2, "Null factory");
            return this;
        }

        public Builder<T> name(@NonNull String r1) {
            this.name = r1;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder<T> publishes(Class<?> r2) {
            this.publishedEvents.add(r2);
            return this;
        }
    }

    private Component(@Nullable String r1, Set<Qualified<? super T>> r2, Set<Dependency> r3, int r4, int r5, ComponentFactory<T> r6, Set<Class<?>> r7) {
        this.name = r1;
        this.providedInterfaces = Collections.unmodifiableSet(r2);
        this.dependencies = Collections.unmodifiableSet(r3);
        this.instantiation = r4;
        this.type = r5;
        this.factory = r6;
        this.publishedEvents = Collections.unmodifiableSet(r7);
    }

    /* synthetic */ Component(String r1, Set r2, Set r3, int r4, int r5, ComponentFactory r6, Set r7, AnonymousClass1 r8) {
        this(r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Object a(Object r0, ComponentContainer r1) {
        return lambda$intoSet$3(r0, r1);
    }

    public static /* synthetic */ Object b(Object r0, ComponentContainer r1) {
        return lambda$intoSet$4(r0, r1);
    }

    public static <T> Builder<T> builder(Qualified<T> r3) {
        return new Builder(r3, new Qualified[0], null);
    }

    @SafeVarargs
    public static <T> Builder<T> builder(Qualified<T> r2, Qualified<? super T>... r3) {
        return new Builder(r2, r3, null);
    }

    public static <T> Builder<T> builder(Class<T> r3) {
        return new Builder(r3, new Class[0], null);
    }

    @SafeVarargs
    public static <T> Builder<T> builder(Class<T> r2, Class<? super T>... r3) {
        return new Builder(r2, r3, null);
    }

    public static /* synthetic */ Object c(Object r0, ComponentContainer r1) {
        return lambda$of$0(r0, r1);
    }

    public static /* synthetic */ Object d(Object r0, ComponentContainer r1) {
        return lambda$of$1(r0, r1);
    }

    public static /* synthetic */ Object e(Object r0, ComponentContainer r1) {
        return lambda$of$2(r0, r1);
    }

    public static <T> Component<T> intoSet(final T r1, Qualified<T> r2) {
        return intoSetBuilder(r2).factory(new c(r1)).build();
    }

    public static <T> Component<T> intoSet(final T r1, Class<T> r2) {
        return intoSetBuilder(r2).factory(new b(r1)).build();
    }

    public static <T> Builder<T> intoSetBuilder(Qualified<T> r0) {
        return Builder.access$200(builder(r0));
    }

    public static <T> Builder<T> intoSetBuilder(Class<T> r0) {
        return Builder.access$200(builder(r0));
    }

    private static /* synthetic */ Object lambda$intoSet$3(Object r0, ComponentContainer r1) {
        return r0;
    }

    private static /* synthetic */ Object lambda$intoSet$4(Object r0, ComponentContainer r1) {
        return r0;
    }

    private static /* synthetic */ Object lambda$of$0(Object r0, ComponentContainer r1) {
        return r0;
    }

    private static /* synthetic */ Object lambda$of$1(Object r0, ComponentContainer r1) {
        return r0;
    }

    private static /* synthetic */ Object lambda$of$2(Object r0, ComponentContainer r1) {
        return r0;
    }

    @Deprecated
    public static <T> Component<T> of(Class<T> r1, final T r2) {
        return builder(r1).factory(new e(r2)).build();
    }

    @SafeVarargs
    public static <T> Component<T> of(final T r0, Qualified<T> r1, Qualified<? super T>... r2) {
        return builder(r1, r2).factory(new d(r0)).build();
    }

    @SafeVarargs
    public static <T> Component<T> of(final T r0, Class<T> r1, Class<? super T>... r2) {
        return builder(r1, r2).factory(new a(r0)).build();
    }

    public Set<Dependency> getDependencies() {
        return this.dependencies;
    }

    public ComponentFactory<T> getFactory() {
        return this.factory;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    public Set<Qualified<? super T>> getProvidedInterfaces() {
        return this.providedInterfaces;
    }

    public Set<Class<?>> getPublishedEvents() {
        return this.publishedEvents;
    }

    public boolean isAlwaysEager() {
        if (this.instantiation == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean isEagerInDefaultApp() {
        if (this.instantiation != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isLazy() {
        if (this.instantiation != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isValue() {
        if (this.type != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.providedInterfaces.toArray()) + ">{" + this.instantiation + ", type=" + this.type + ", deps=" + Arrays.toString(this.dependencies.toArray()) + "}";
    }

    public Component<T> withFactory(ComponentFactory<T> r10) {
        return new Component(this.name, this.providedInterfaces, this.dependencies, this.instantiation, this.type, r10, this.publishedEvents);
    }
}
