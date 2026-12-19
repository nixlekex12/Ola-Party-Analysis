package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class CycleDetector {

    /* JADX INFO: renamed from: com.google.firebase.components.CycleDetector$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class ComponentNode {
        private final Component<?> component;
        private final Set<ComponentNode> dependencies;
        private final Set<ComponentNode> dependents;

        ComponentNode(Component<?> r2) {
            this.dependencies = new HashSet();
            this.dependents = new HashSet();
            this.component = r2;
        }

        void addDependency(ComponentNode r2) {
            this.dependencies.add(r2);
        }

        void addDependent(ComponentNode r2) {
            this.dependents.add(r2);
        }

        Component<?> getComponent() {
            return this.component;
        }

        Set<ComponentNode> getDependencies() {
            return this.dependencies;
        }

        boolean isLeaf() {
            return this.dependencies.isEmpty();
        }

        boolean isRoot() {
            return this.dependents.isEmpty();
        }

        void removeDependent(ComponentNode r2) {
            this.dependents.remove(r2);
        }
    }

    private static class Dep {
        private final Qualified<?> anInterface;
        private final boolean set;

        private Dep(Qualified<?> r1, boolean r2) {
            this.anInterface = r1;
            this.set = r2;
        }

        /* synthetic */ Dep(Qualified r1, boolean r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        static /* synthetic */ boolean access$100(Dep r0) {
            return r0.set;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof Dep) == false) goto L10;
            Dep r5 = (Dep) r4;
            if (r5.anInterface.equals(this.anInterface) == true) goto L7;
            return false;
        L7:
            if (r5.set != this.set) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            return ((this.anInterface.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.set).hashCode();
        }
    }

    CycleDetector() {
    }

    static void detect(List<Component<?>> r7) {
        Set<ComponentNode> r0 = toGraph(r7);
        Set<ComponentNode> r1 = getRoots(r0);
        int r2 = 0;
    L4:
        if (r1.isEmpty() == true) goto L12;
        ComponentNode r3 = r1.iterator().next();
        r1.remove(r3);
        r2 = r2 + 1;
        Iterator<ComponentNode> r4 = r3.getDependencies().iterator();
    L7:
        if (r4.hasNext() == false) goto L4;
        ComponentNode r5 = r4.next();
        r5.removeDependent(r3);
        if (r5.isRoot() == false) goto L7;
        r1.add(r5);
        goto L7
    L12:
        if (r2 != r7.size()) goto L14;
        return;
    L14:
        ArrayList r8 = new ArrayList();
        Iterator<ComponentNode> r6 = r0.iterator();
    L16:
        if (r6.hasNext() == false) goto L23;
        ComponentNode r9 = r6.next();
        if (r9.isRoot() == true) goto L16;
        if (r9.isLeaf() == true) goto L16;
        r8.add(r9.getComponent());
        goto L16
    L23:
        throw new DependencyCycleException(r8);
    }

    private static Set<ComponentNode> getRoots(Set<ComponentNode> r3) {
        HashSet r0 = new HashSet();
        Iterator<ComponentNode> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        ComponentNode r1 = r4.next();
        if (r1.isRoot() == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    private static Set<ComponentNode> toGraph(List<Component<?>> r10) {
        HashMap r0 = new HashMap(r10.size());
        Iterator<Component<?>> r11 = r10.iterator();
    L3:
        AnonymousClass1 r2 = null;
        if (r11.hasNext() == false) goto L19;
        Component<?> r1 = r11.next();
        ComponentNode r3 = new ComponentNode(r1);
        Iterator<Qualified<? super Object>> r4 = r1.getProvidedInterfaces().iterator();
    L7:
        if (r4.hasNext() == false) goto L3;
        Qualified<? super Object> r5 = r4.next();
        Dep r6 = new Dep(r5, !r1.isValue(), r2);
        if (r0.containsKey(r6) == true) goto L11;
        r0.put(r6, new HashSet());
    L11:
        Set r7 = (Set) r0.get(r6);
        if (r7.isEmpty() == true) goto L18;
        if (Dep.access$100(r6) == true) goto L18;
        throw new IllegalArgumentException(String.format("Multiple components provide %s.", new Object[]{r5}));
    L18:
        r7.add(r3);
        goto L7
    L19:
        Iterator r12 = r0.values().iterator();
    L21:
        if (r12.hasNext() == false) goto L38;
        Iterator r8 = ((Set) r12.next()).iterator();
    L24:
        if (r8.hasNext() == false) goto L21;
        ComponentNode r9 = (ComponentNode) r8.next();
        Iterator<Dependency> r13 = r9.getComponent().getDependencies().iterator();
    L27:
        if (r13.hasNext() == false) goto L24;
        Dependency r14 = r13.next();
        if (r14.isDirectInjection() == false) goto L27;
        Set r15 = (Set) r0.get(new Dep(r14.getInterface(), r14.isSet(), r2));
        if (r15 == null) goto L27;
        Iterator r16 = r15.iterator();
    L36:
        if (r16.hasNext() == false) goto L27;
        ComponentNode r17 = (ComponentNode) r16.next();
        r9.addDependency(r17);
        r17.addDependent(r9);
        goto L36
    L38:
        HashSet r18 = new HashSet();
        Iterator r19 = r0.values().iterator();
    L40:
        if (r19.hasNext() == false) goto L42;
        r18.addAll((Set) r19.next());
        goto L40
    L42:
        return r18;
    }
}
