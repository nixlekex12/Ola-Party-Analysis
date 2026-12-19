package com.google.firebase.components;

import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.u;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.firebase.dynamicloading.ComponentLoader;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class ComponentRuntime implements ComponentContainer, ComponentLoader {
    private static final Provider<Set<Object>> EMPTY_PROVIDER = null;
    private final ComponentRegistrarProcessor componentRegistrarProcessor;
    private final Map<Component<?>, Provider<?>> components;
    private final AtomicReference<Boolean> eagerComponentsInitializedWith;
    private final EventBus eventBus;
    private final Map<Qualified<?>, Provider<?>> lazyInstanceMap;
    private final Map<Qualified<?>, LazySet<?>> lazySetMap;
    private final List<Provider<ComponentRegistrar>> unprocessedRegistrarProviders;

    /* JADX INFO: renamed from: com.google.firebase.components.ComponentRuntime$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private final List<Component<?>> additionalComponents;
        private ComponentRegistrarProcessor componentRegistrarProcessor;
        private final Executor defaultExecutor;
        private final List<Provider<ComponentRegistrar>> lazyRegistrars;

        Builder(Executor r2) {
            this.lazyRegistrars = new ArrayList();
            this.additionalComponents = new ArrayList();
            this.componentRegistrarProcessor = ComponentRegistrarProcessor.NOOP;
            this.defaultExecutor = r2;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar r0) {
            return lambda$addComponentRegistrar$0(r0);
        }

        private static /* synthetic */ ComponentRegistrar lambda$addComponentRegistrar$0(ComponentRegistrar r0) {
            return r0;
        }

        @CanIgnoreReturnValue
        public Builder addComponent(Component<?> r2) {
            this.additionalComponents.add(r2);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder addComponentRegistrar(final ComponentRegistrar r3) {
            this.lazyRegistrars.add(new n(r3));
            return this;
        }

        @CanIgnoreReturnValue
        public Builder addLazyComponentRegistrars(Collection<Provider<ComponentRegistrar>> r2) {
            this.lazyRegistrars.addAll(r2);
            return this;
        }

        public ComponentRuntime build() {
            return new ComponentRuntime(this.defaultExecutor, this.lazyRegistrars, this.additionalComponents, this.componentRegistrarProcessor, null);
        }

        @CanIgnoreReturnValue
        public Builder setProcessor(ComponentRegistrarProcessor r1) {
            this.componentRegistrarProcessor = r1;
            return this;
        }
    }

    static {
        EMPTY_PROVIDER = new m();
    }

    private ComponentRuntime(Executor r6, Iterable<Provider<ComponentRegistrar>> r7, Collection<Component<?>> r8, ComponentRegistrarProcessor r9) {
        this.components = new HashMap();
        this.lazyInstanceMap = new HashMap();
        this.lazySetMap = new HashMap();
        this.eagerComponentsInitializedWith = new AtomicReference();
        EventBus r0 = new EventBus(r6);
        this.eventBus = r0;
        this.componentRegistrarProcessor = r9;
        ArrayList r10 = new ArrayList();
        r10.add(Component.of(r0, EventBus.class, new Class[]{Subscriber.class, Publisher.class}));
        r10.add(Component.of(this, ComponentLoader.class, new Class[0]));
        Iterator<Component<?>> r11 = r8.iterator();
    L4:
        if (r11.hasNext() == false) goto L8;
        Component<?> r12 = r11.next();
        if (r12 == null) goto L4;
        r10.add(r12);
        goto L4
    L8:
        this.unprocessedRegistrarProviders = iterableToList(r7);
        discoverComponents(r10);
    }

    /* synthetic */ ComponentRuntime(Executor r1, Iterable r2, Collection r3, ComponentRegistrarProcessor r4, AnonymousClass1 r5) {
        this(r1, r2, r3, r4);
    }

    @Deprecated
    public ComponentRuntime(Executor r2, Iterable<ComponentRegistrar> r3, Component<?>... r4) {
        this(r2, toProviders(r3), Arrays.asList(r4), ComponentRegistrarProcessor.NOOP);
    }

    public static /* synthetic */ Object a(ComponentRuntime r0, Component r1) {
        return r0.lambda$discoverComponents$0(r1);
    }

    public static /* synthetic */ ComponentRegistrar b(ComponentRegistrar r0) {
        return lambda$toProviders$1(r0);
    }

    public static Builder builder(Executor r1) {
        return new Builder(r1);
    }

    public static /* synthetic */ void c(LazySet r0, Provider r1) {
        lambda$processSetComponents$3(r0, r1);
    }

    public static /* synthetic */ void d(OptionalProvider r0, Provider r1) {
        lambda$processInstanceComponents$2(r0, r1);
    }

    private void discoverComponents(List<Component<?>> r6) {
        ArrayList r0 = new ArrayList();
        monitor-enter(this);
        Iterator<Provider<ComponentRegistrar>> r1 = this.unprocessedRegistrarProviders.iterator();     // Catch: Throwable -> L30
    L6:
        if (r1.hasNext() == false) goto L15;
        ComponentRegistrar r2 = r1.next().get();     // Catch: InvalidRegistrarException -> L12 Throwable -> L30
        if (r2 == null) goto L6;
        r6.addAll(this.componentRegistrarProcessor.processRegistrar(r2));     // Catch: InvalidRegistrarException -> L12 Throwable -> L30
        r1.remove();     // Catch: InvalidRegistrarException -> L12 Throwable -> L30
    L12:
        e = move-exception;
        r1.remove();     // Catch: Throwable -> L30
        Log.w("ComponentDiscovery", "Invalid component registrar.", e);     // Catch: Throwable -> L30
        goto L6
    L15:
        if (this.components.isEmpty() == false) goto L17;
        CycleDetector.detect(r6);     // Catch: Throwable -> L30
    L18:
        Iterator<Component<?>> r3 = r6.iterator();     // Catch: Throwable -> L30
    L20:
        if (r3.hasNext() == false) goto L22;
        final Component<?> r4 = r3.next();     // Catch: Throwable -> L30
        Lazy r5 = new Lazy(new j(this, r4));     // Catch: Throwable -> L30
        this.components.put(r4, r5);     // Catch: Throwable -> L30
        goto L20
    L22:
        r0.addAll(processInstanceComponents(r6));     // Catch: Throwable -> L30
        r0.addAll(processSetComponents());     // Catch: Throwable -> L30
        processDependencies();     // Catch: Throwable -> L30
        monitor-exit(this);     // Catch: Throwable -> L30
        Iterator r7 = r0.iterator();
    L26:
        if (r7.hasNext() == false) goto L28;
        ((Runnable) r7.next()).run();
        goto L26
    L28:
        maybeInitializeEagerComponents();
        return;
    L17:
        ArrayList r8 = new ArrayList(this.components.keySet());     // Catch: Throwable -> L30
        r8.addAll(r6);     // Catch: Throwable -> L30
        CycleDetector.detect(r8);     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        throw th;
    }

    private void doInitializeEagerComponents(Map<Component<?>, Provider<?>> r4, boolean r5) {
        Iterator<Map.Entry<Component<?>, Provider<?>>> r6 = r4.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L11;
        Map.Entry<Component<?>, Provider<?>> r0 = r6.next();
        Component<?> r1 = r0.getKey();
        Provider<?> r2 = r0.getValue();
        if (r1.isAlwaysEager() == true) goto L10;
        if (r1.isEagerInDefaultApp() == false) goto L4;
        if (r5 == false) goto L4;
    L10:
        r2.get();
        goto L4
    L11:
        this.eventBus.enablePublishingAndFlushPending();
    }

    private static <T> List<T> iterableToList(Iterable<T> r2) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(r3.next());
        goto L4
    L6:
        return r0;
    }

    private /* synthetic */ Object lambda$discoverComponents$0(Component r3) {
        return r3.getFactory().create(new RestrictedComponentContainer(r3, this));
    }

    private static /* synthetic */ void lambda$processInstanceComponents$2(OptionalProvider r0, Provider r1) {
        r0.set(r1);
    }

    private static /* synthetic */ void lambda$processSetComponents$3(LazySet r0, Provider r1) {
        r0.add(r1);
    }

    private static /* synthetic */ ComponentRegistrar lambda$toProviders$1(ComponentRegistrar r0) {
        return r0;
    }

    private void maybeInitializeEagerComponents() {
        Boolean r0 = this.eagerComponentsInitializedWith.get();
        if (r0 == null) goto L6;
        doInitializeEagerComponents(this.components, r0.booleanValue());
        return;
    }

    private void processDependencies() {
        Iterator<Component<?>> r0 = this.components.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L23;
        Component<?> r1 = r0.next();
        Iterator<Dependency> r2 = r1.getDependencies().iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        Dependency r3 = r2.next();
        if (r3.isSet() == false) goto L15;
        if (this.lazySetMap.containsKey(r3.getInterface()) == true) goto L15;
        Map r4 = this.lazySetMap;
        Qualified<?> r5 = r3.getInterface();
        Provider r6 = LazySet.fromCollection(Collections.emptySet());
    L13:
        r4.put(r5, r6);
    L15:
        if (this.lazyInstanceMap.containsKey(r3.getInterface()) == true) goto L7;
        if (r3.isRequired() == true) goto L22;
        if (r3.isSet() == true) goto L7;
        r4 = this.lazyInstanceMap;
        r5 = r3.getInterface();
        r6 = OptionalProvider.empty();
        goto L13
    L22:
        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", new Object[]{r1, r3.getInterface()}));
    }

    private List<Runnable> processInstanceComponents(List<Component<?>> r6) {
        ArrayList r0 = new ArrayList();
        Iterator<Component<?>> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L15;
        Component<?> r1 = r7.next();
        if (r1.isValue() == false) goto L4;
        final Provider<?> r2 = this.components.get(r1);
        Iterator<Qualified<? super Object>> r3 = r1.getProvidedInterfaces().iterator();
    L10:
        if (r3.hasNext() == false) goto L4;
        Qualified<? super Object> r4 = r3.next();
        if (this.lazyInstanceMap.containsKey(r4) == false) goto L13;
        final OptionalProvider r5 = (OptionalProvider) this.lazyInstanceMap.get(r4);
        r0.add(new i(r5, r2));
        goto L10
    L13:
        this.lazyInstanceMap.put(r4, r2);
        goto L10
    L15:
        return r0;
    }

    private List<Runnable> processSetComponents() {
        ArrayList r0 = new ArrayList();
        HashMap r1 = new HashMap();
        Iterator<Map.Entry<Component<?>, Provider<?>>> r2 = this.components.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L15;
        Map.Entry<Component<?>, Provider<?>> r3 = r2.next();
        Component<?> r4 = r3.getKey();
        if (r4.isValue() == true) goto L4;
        Provider<?> r5 = r3.getValue();
        Iterator<Qualified<? super Object>> r6 = r4.getProvidedInterfaces().iterator();
    L10:
        if (r6.hasNext() == false) goto L4;
        Qualified<? super Object> r7 = r6.next();
        if (r1.containsKey(r7) == true) goto L14;
        r1.put(r7, new HashSet());
    L14:
        ((Set) r1.get(r7)).add(r5);
        goto L10
    L15:
        Iterator r8 = r1.entrySet().iterator();
    L17:
        if (r8.hasNext() == false) goto L25;
        Map.Entry r9 = (Map.Entry) r8.next();
        if (this.lazySetMap.containsKey(r9.getKey()) == false) goto L20;
        final LazySet<?> r10 = this.lazySetMap.get(r9.getKey());
        Iterator r11 = ((Set) r9.getValue()).iterator();
    L23:
        if (r11.hasNext() == false) goto L17;
        final Provider r12 = (Provider) r11.next();
        r0.add(new k(r10, r12));
        goto L23
    L20:
        this.lazySetMap.put((Qualified) r9.getKey(), LazySet.fromCollection((Collection) r9.getValue()));
        goto L17
    L25:
        return r0;
    }

    private static Iterable<Provider<ComponentRegistrar>> toProviders(Iterable<ComponentRegistrar> r3) {
        ArrayList r0 = new ArrayList();
        Iterator<ComponentRegistrar> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        final ComponentRegistrar r1 = r4.next();
        r0.add(new l(r1));
        goto L4
    L6:
        return r0;
    }

    @Override // com.google.firebase.dynamicloading.ComponentLoader
    public void discoverComponents() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.unprocessedRegistrarProviders.isEmpty() == false) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L7:
        monitor-exit(this);     // Catch: Throwable -> L10
        discoverComponents(new ArrayList());
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* synthetic */ Object get(Qualified r1) {
        return f.a(this, r1);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* synthetic */ Object get(Class r1) {
        return f.b(this, r1);
    }

    @VisibleForTesting
    Collection<Component<?>> getAllComponentsForTest() {
        return this.components.keySet();
    }

    @Override // com.google.firebase.components.ComponentContainer
    public <T> Deferred<T> getDeferred(Qualified<T> r2) {
        Provider<T> r3 = getProvider(r2);
        if (r3 != null) goto L7;
        return OptionalProvider.empty();
    L7:
        if ((r3 instanceof OptionalProvider) == false) goto L11;
        return (OptionalProvider) r3;
    L11:
        return OptionalProvider.of(r3);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* synthetic */ Deferred getDeferred(Class r1) {
        return f.c(this, r1);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public synchronized <T> Provider<T> getProvider(Qualified<T> r2) {
        monitor-enter(this);
        Preconditions.checkNotNull(r2, "Null interface requested.");     // Catch: Throwable -> L6
        Provider<T> r3 = (Provider) this.lazyInstanceMap.get(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* synthetic */ Provider getProvider(Class r1) {
        return f.d(this, r1);
    }

    @RestrictTo
    @VisibleForTesting
    public void initializeAllComponentsForTests() {
        Iterator<Provider<?>> r0 = this.components.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().get();
        goto L4
    }

    public void initializeEagerComponents(boolean r4) {
        if (u.a(this.eagerComponentsInitializedWith, null, Boolean.valueOf(r4)) == true) goto L5;
        return;
    L5:
        monitor-enter(this);
        HashMap r0 = new HashMap(this.components);     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        doInitializeEagerComponents(r0, r4);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* synthetic */ Set setOf(Qualified r1) {
        return f.e(this, r1);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* synthetic */ Set setOf(Class r1) {
        return f.f(this, r1);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public synchronized <T> Provider<Set<T>> setOfProvider(Qualified<T> r2) {
        monitor-enter(this);
        LazySet<?> r3 = this.lazySetMap.get(r2);     // Catch: Throwable -> L10
        if (r3 == null) goto L7;
        monitor-exit(this);
        return r3;
    L7:
        Provider<Set<T>> r4 = (Provider<Set<T>>) EMPTY_PROVIDER;
        monitor-exit(this);
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* synthetic */ Provider setOfProvider(Class r1) {
        return f.g(this, r1);
    }
}
