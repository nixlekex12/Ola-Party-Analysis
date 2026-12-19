package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public class TreeRangeSet<C extends Comparable<?>> extends f<C> implements Serializable {

    @CheckForNull
    private transient Set<Range<C>> asDescendingSetOfRanges;

    @CheckForNull
    private transient Set<Range<C>> asRanges;

    @CheckForNull
    private transient s0<C> complement;

    @VisibleForTesting
    final NavigableMap<Cut<C>, Range<C>> rangesByLowerBound;

    private final class Complement extends TreeRangeSet<C> {
        final /* synthetic */ TreeRangeSet this$0;

        Complement(TreeRangeSet r2) {
            this.this$0 = r2;
            super(new c(r2.rangesByLowerBound), null);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f
        public void add(Range<C> r2) {
            this.this$0.remove(r2);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.s0
        public s0<C> complement() {
            return this.this$0;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f
        public boolean contains(C r2) {
            return !this.this$0.contains(r2);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f
        public void remove(Range<C> r2) {
            this.this$0.add(r2);
        }
    }

    private final class SubRangeSet extends TreeRangeSet<C> {
        private final Range<C> restriction;
        final /* synthetic */ TreeRangeSet this$0;

        SubRangeSet(TreeRangeSet r4, Range<C> r5) {
            this.this$0 = r4;
            a r2 = null;
            super(new e(Range.all(), r5, r4.rangesByLowerBound, r2), r2);
            this.restriction = r5;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f
        public void add(Range<C> r4) {
            com.google.common.base.o.l(this.restriction.encloses(r4), "Cannot add range %s to subRangeSet(%s)", r4, this.restriction);
            this.this$0.add(r4);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f
        public void clear() {
            this.this$0.remove(this.restriction);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f
        public boolean contains(C r2) {
            if (this.restriction.contains(r2) == true) goto L5;
        L7:
            return false;
        L5:
            if (this.this$0.contains(r2) == false) goto L7;
            return true;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.s0
        public boolean encloses(Range<C> r3) {
            if (this.restriction.isEmpty() == false) goto L5;
            return false;
        L5:
            if (this.restriction.encloses(r3) == false) goto L13;
            Range r4 = TreeRangeSet.access$600(this.this$0, r3);
            if (r4 != null) goto L9;
            return false;
        L9:
            if (r4.intersection(this.restriction).isEmpty() == true) goto L15;
            return true;
        L15:
            return false;
        L13:
            return false;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f
        @CheckForNull
        public Range<C> rangeContaining(C r3) {
            if (this.restriction.contains(r3) == true) goto L5;
            return null;
        L5:
            Range<C> r4 = this.this$0.rangeContaining(r3);
            if (r4 != null) goto L9;
            return null;
        L9:
            return r4.intersection(this.restriction);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f
        public void remove(Range<C> r3) {
            if (r3.isConnected(this.restriction) == false) goto L6;
            this.this$0.remove(r3.intersection(this.restriction));
            return;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.s0
        public s0<C> subRangeSet(Range<C> r3) {
            if (r3.encloses(this.restriction) == false) goto L6;
            return this;
        L6:
            if (r3.isConnected(this.restriction) == false) goto L10;
            return new SubRangeSet(this, this.restriction.intersection(r3));
        L10:
            return ImmutableRangeSet.of();
        }
    }

    static /* synthetic */ class a {
    }

    final class b extends s<Range<C>> implements Set<Range<C>> {
        final Collection<Range<C>> a;

        b(TreeRangeSet r1, Collection<Range<C>> r2) {
            this.a = r2;
        }

        @Override // com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.s, com.google.common.collect.z
        protected Collection<Range<C>> delegate() {
            return this.a;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@CheckForNull Object r1) {
            return Sets.a(this, r1);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.b(this);
        }
    }

    private static final class c<C extends Comparable<?>> extends com.google.common.collect.e<Cut<C>, Range<C>> {
        private final NavigableMap<Cut<C>, Range<C>> a;
        private final NavigableMap<Cut<C>, Range<C>> b;
        private final Range<Cut<C>> c;

        class a extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            Cut<C> c;
            final /* synthetic */ Cut d;
            final /* synthetic */ p0 f;
            final /* synthetic */ c g;

            a(c r1, Cut r2, p0 r3) {
                this.g = r1;
                this.d = r2;
                this.f = r3;
                this.c = r2;
            }

            @Override // com.google.common.collect.AbstractIterator
            @CheckForNull
            protected /* bridge */ /* synthetic */ Object a() {
                return d();
            }

            @CheckForNull
            protected Map.Entry<Cut<C>, Range<C>> d() {
                if (c.f(this.g).upperBound.isLessThan(this.c) == true) goto L14;
                if (this.c == Cut.aboveAll()) goto L14;
                if (this.f.hasNext() == false) goto L10;
                Range r0 = (Range) this.f.next();
                Range r1 = Range.create(this.c, r0.lowerBound);
                Cut<C> r2 = r0.upperBound;
            L11:
                this.c = r2;
                return Maps.j(r1.lowerBound, r1);
            L10:
                r1 = Range.create(this.c, Cut.aboveAll());
                r2 = Cut.aboveAll();
            L14:
                return (Map.Entry) b();
            }
        }

        class b extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            Cut<C> c;
            final /* synthetic */ Cut d;
            final /* synthetic */ p0 f;
            final /* synthetic */ c g;

            b(c r1, Cut r2, p0 r3) {
                this.g = r1;
                this.d = r2;
                this.f = r3;
                this.c = r2;
            }

            @Override // com.google.common.collect.AbstractIterator
            @CheckForNull
            protected /* bridge */ /* synthetic */ Object a() {
                return d();
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @CheckForNull
            protected Map.Entry<Cut<C>, Range<C>> d() {
                if (this.c != Cut.belowAll()) goto L7;
                return (Map.Entry) b();
            L7:
                if (this.f.hasNext() == false) goto L13;
                Range r0 = (Range) this.f.next();
                Range r1 = Range.create(r0.upperBound, this.c);
                this.c = r0.lowerBound;
                if (c.f(this.g).lowerBound.isLessThan(r1.lowerBound) == false) goto L17;
                return Maps.j(r1.lowerBound, r1);
            L17:
                return (Map.Entry) b();
            L13:
                if (c.f(this.g).lowerBound.isLessThan(Cut.belowAll()) == false) goto L17;
                Range r2 = Range.create(Cut.belowAll(), this.c);
                this.c = Cut.belowAll();
                return Maps.j(Cut.belowAll(), r2);
            }
        }

        c(NavigableMap<Cut<C>, Range<C>> r2) {
            this(r2, Range.all());
        }

        private c(NavigableMap<Cut<C>, Range<C>> r2, Range<Cut<C>> r3) {
            this.a = r2;
            this.b = new d(r2);
            this.c = r3;
        }

        static /* synthetic */ Range f(c r0) {
            return r0.c;
        }

        private NavigableMap<Cut<C>, Range<C>> j(Range<Cut<C>> r3) {
            if (this.c.isConnected(r3) == false) goto L5;
            Range<C> r4 = r3.intersection(this.c);
            return new c(this.a, r4);
        L5:
            return ImmutableSortedMap.of();
        }

        @Override // com.google.common.collect.Maps.l
        Iterator<Map.Entry<Cut<C>, Range<C>>> a() {
            if (this.c.hasLowerBound() == false) goto L9;
            NavigableMap<Cut<C>, Range<C>> r0 = this.b;
            Cut<C> r1 = (Cut) this.c.lowerEndpoint();
            if (this.c.lowerBoundType() != BoundType.CLOSED) goto L7;
            boolean r2 = true;
        L8:
            NavigableMap<Cut<C>, Range<C>> r3 = r0.tailMap(r1, r2);
        L10:
            p0 r4 = Iterators.p(r3.values().iterator());
            if (this.c.contains(Cut.belowAll()) == false) goto L18;
            if (r4.hasNext() == true) goto L15;
        L16:
            Cut r5 = Cut.belowAll();
        L21:
            return new a(this, r5, r4);
        L15:
            if (((Range) r4.peek()).lowerBound != Cut.belowAll()) goto L16;
        L18:
            if (r4.hasNext() == false) goto L23;
            r5 = ((Range) r4.next()).upperBound;
            goto L21
        L23:
            return Iterators.h();
        L7:
            r2 = false;
            goto L8
        L9:
            r3 = this.b;
            goto L10
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<C>> comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r1) {
            if (g(r1) == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.common.collect.e
        Iterator<Map.Entry<Cut<C>, Range<C>>> d() {
            if (this.c.hasUpperBound() == false) goto L5;
            Cut<C> r0 = (Cut) this.c.upperEndpoint();
        L7:
            if (this.c.hasUpperBound() == true) goto L9;
        L11:
            boolean r1 = false;
        L12:
            p0 r2 = Iterators.p(this.b.headMap(r0, r1).descendingMap().values().iterator());
            if (r2.hasNext() == false) goto L19;
            if (((Range) r2.peek()).upperBound != Cut.aboveAll()) goto L17;
            Cut<C> r3 = ((Range) r2.next()).lowerBound;
        L26:
            return new b(this, (Cut) com.google.common.base.j.a(r3, Cut.aboveAll()), r2);
        L17:
            NavigableMap<Cut<C>, Range<C>> r4 = this.a;
            Cut<C> r5 = ((Range) r2.peek()).upperBound;
        L24:
            r3 = r4.higherKey(r5);
            goto L26
        L19:
            if (this.c.contains(Cut.belowAll()) == false) goto L28;
            if (this.a.containsKey(Cut.belowAll()) == true) goto L28;
            r4 = this.a;
            r5 = Cut.belowAll();
        L28:
            return Iterators.h();
        L9:
            if (this.c.upperBoundType() != BoundType.CLOSED) goto L11;
            r1 = true;
            goto L12
        L5:
            r0 = Cut.aboveAll();
            goto L7
        }

        @CheckForNull
        public Range<C> g(@CheckForNull Object r4) {
            if ((r4 instanceof Cut) == true) goto L12;
        L10:
            return null;
        L12:
            Cut<C> r5 = (Cut) r4;     // Catch: ClassCastException -> L11
            Map.Entry<Cut<C>, Range<C>> r0 = k(r5, true).firstEntry();     // Catch: ClassCastException -> L11
            if (r0 == null) goto L10;
            if (r0.getKey().equals(r5) == false) goto L10;
            return r0.getValue();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1) {
            return g(r1);
        }

        public NavigableMap<Cut<C>, Range<C>> h(Cut<C> r1, boolean r2) {
            return j(Range.upTo(r1, BoundType.forBoolean(r2)));
        }

        @Override // java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap headMap(Object r1, boolean r2) {
            return h((Cut) r1, r2);
        }

        public NavigableMap<Cut<C>, Range<C>> i(Cut<C> r1, boolean r2, Cut<C> r3, boolean r4) {
            return j(Range.range(r1, BoundType.forBoolean(r2), r3, BoundType.forBoolean(r4)));
        }

        public NavigableMap<Cut<C>, Range<C>> k(Cut<C> r1, boolean r2) {
            return j(Range.downTo(r1, BoundType.forBoolean(r2)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.u(a());
        }

        @Override // java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap subMap(Object r1, boolean r2, Object r3, boolean r4) {
            return i((Cut) r1, r2, (Cut) r3, r4);
        }

        @Override // java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap tailMap(Object r1, boolean r2) {
            return k((Cut) r1, r2);
        }
    }

    @VisibleForTesting
    static final class d<C extends Comparable<?>> extends com.google.common.collect.e<Cut<C>, Range<C>> {
        private final NavigableMap<Cut<C>, Range<C>> a;
        private final Range<Cut<C>> b;

        class a extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            final /* synthetic */ Iterator c;
            final /* synthetic */ d d;

            a(d r1, Iterator r2) {
                this.d = r1;
                this.c = r2;
            }

            @Override // com.google.common.collect.AbstractIterator
            @CheckForNull
            protected /* bridge */ /* synthetic */ Object a() {
                return d();
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @CheckForNull
            protected Map.Entry<Cut<C>, Range<C>> d() {
                if (this.c.hasNext() == false) goto L5;
                Range r0 = (Range) this.c.next();
                if (d.f(this.d).upperBound.isLessThan(r0.upperBound) == false) goto L11;
                return (Map.Entry) b();
            L11:
                return Maps.j(r0.upperBound, r0);
            L5:
                return (Map.Entry) b();
            }
        }

        class b extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            final /* synthetic */ p0 c;
            final /* synthetic */ d d;

            b(d r1, p0 r2) {
                this.d = r1;
                this.c = r2;
            }

            @Override // com.google.common.collect.AbstractIterator
            @CheckForNull
            protected /* bridge */ /* synthetic */ Object a() {
                return d();
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @CheckForNull
            protected Map.Entry<Cut<C>, Range<C>> d() {
                if (this.c.hasNext() == false) goto L5;
                Range r0 = (Range) this.c.next();
                if (d.f(this.d).lowerBound.isLessThan(r0.upperBound) == false) goto L10;
                return Maps.j(r0.upperBound, r0);
            L10:
                return (Map.Entry) b();
            L5:
                return (Map.Entry) b();
            }
        }

        d(NavigableMap<Cut<C>, Range<C>> r1) {
            this.a = r1;
            this.b = Range.all();
        }

        private d(NavigableMap<Cut<C>, Range<C>> r1, Range<Cut<C>> r2) {
            this.a = r1;
            this.b = r2;
        }

        static /* synthetic */ Range f(d r0) {
            return r0.b;
        }

        private NavigableMap<Cut<C>, Range<C>> j(Range<Cut<C>> r4) {
            if (r4.isConnected(this.b) == false) goto L7;
            return new d(this.a, r4.intersection(this.b));
        L7:
            return ImmutableSortedMap.of();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.Maps.l
        Iterator<Map.Entry<Cut<C>, Range<C>>> a() {
            if (this.b.hasLowerBound() == true) goto L6;
        L4:
            NavigableMap<Cut<C>, Range<C>> r0 = this.a;
        L14:
            return new a(this, r0.values().iterator());
        L6:
            Map.Entry<Cut<C>, Range<C>> r1 = this.a.lowerEntry((Cut) this.b.lowerEndpoint());
            if (r1 == null) goto L4;
            if (this.b.lowerBound.isLessThan(r1.getValue().upperBound) == false) goto L12;
            r0 = this.a.tailMap(r1.getKey(), true);
            goto L14
        L12:
            r0 = this.a.tailMap((Cut) this.b.lowerEndpoint(), true);
            goto L14
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<C>> comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r1) {
            if (g(r1) == null) goto L5;
            return true;
        L5:
            return false;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.e
        Iterator<Map.Entry<Cut<C>, Range<C>>> d() {
            if (this.b.hasUpperBound() == false) goto L5;
            NavigableMap<Cut<C>, Range<C>> r0 = this.a.headMap((Cut) this.b.upperEndpoint(), false);
        L6:
            p0 r1 = Iterators.p(r0.descendingMap().values().iterator());
            if (r1.hasNext() == false) goto L12;
            if (this.b.upperBound.isLessThan(((Range) r1.peek()).upperBound) == false) goto L12;
            r1.next();
        L12:
            return new b(this, r1);
        L5:
            r0 = this.a;
            goto L6
        }

        @CheckForNull
        public Range<C> g(@CheckForNull Object r4) {
            if ((r4 instanceof Cut) == true) goto L15;
        L13:
            return null;
        L15:
            Cut<C> r5 = (Cut) r4;     // Catch: ClassCastException -> L14
            if (this.b.contains(r5) == true) goto L7;
            return null;
        L7:
            Map.Entry<Cut<C>, Range<C>> r0 = this.a.lowerEntry(r5);     // Catch: ClassCastException -> L14
            if (r0 == null) goto L13;
            if (r0.getValue().upperBound.equals(r5) == false) goto L13;
            return r0.getValue();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1) {
            return g(r1);
        }

        public NavigableMap<Cut<C>, Range<C>> h(Cut<C> r1, boolean r2) {
            return j(Range.upTo(r1, BoundType.forBoolean(r2)));
        }

        @Override // java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap headMap(Object r1, boolean r2) {
            return h((Cut) r1, r2);
        }

        public NavigableMap<Cut<C>, Range<C>> i(Cut<C> r1, boolean r2, Cut<C> r3, boolean r4) {
            return j(Range.range(r1, BoundType.forBoolean(r2), r3, BoundType.forBoolean(r4)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            if (this.b.equals(Range.all()) == false) goto L6;
            return this.a.isEmpty();
        L6:
            if (a().hasNext() == true) goto L8;
            return true;
        L8:
            return false;
        }

        public NavigableMap<Cut<C>, Range<C>> k(Cut<C> r1, boolean r2) {
            return j(Range.downTo(r1, BoundType.forBoolean(r2)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            if (this.b.equals(Range.all()) == false) goto L7;
            return this.a.size();
        L7:
            return Iterators.u(a());
        }

        @Override // java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap subMap(Object r1, boolean r2, Object r3, boolean r4) {
            return i((Cut) r1, r2, (Cut) r3, r4);
        }

        @Override // java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap tailMap(Object r1, boolean r2) {
            return k((Cut) r1, r2);
        }
    }

    private static final class e<C extends Comparable<?>> extends com.google.common.collect.e<Cut<C>, Range<C>> {
        private final Range<Cut<C>> a;
        private final Range<C> b;
        private final NavigableMap<Cut<C>, Range<C>> c;
        private final NavigableMap<Cut<C>, Range<C>> d;

        class a extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            final /* synthetic */ Iterator c;
            final /* synthetic */ Cut d;
            final /* synthetic */ e f;

            a(e r1, Iterator r2, Cut r3) {
                this.f = r1;
                this.c = r2;
                this.d = r3;
            }

            @Override // com.google.common.collect.AbstractIterator
            @CheckForNull
            protected /* bridge */ /* synthetic */ Object a() {
                return d();
            }

            @CheckForNull
            protected Map.Entry<Cut<C>, Range<C>> d() {
                if (this.c.hasNext() == false) goto L5;
                Range r0 = (Range) this.c.next();
                if (this.d.isLessThan(r0.lowerBound) == true) goto L9;
                Range r1 = r0.intersection(e.f(this.f));
                return Maps.j(r1.lowerBound, r1);
            L9:
                return (Map.Entry) b();
            L5:
                return (Map.Entry) b();
            }
        }

        class b extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            final /* synthetic */ Iterator c;
            final /* synthetic */ e d;

            b(e r1, Iterator r2) {
                this.d = r1;
                this.c = r2;
            }

            @Override // com.google.common.collect.AbstractIterator
            @CheckForNull
            protected /* bridge */ /* synthetic */ Object a() {
                return d();
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @CheckForNull
            protected Map.Entry<Cut<C>, Range<C>> d() {
                if (this.c.hasNext() == false) goto L5;
                Range r0 = (Range) this.c.next();
                if (e.f(this.d).lowerBound.compareTo(r0.upperBound) >= 0) goto L9;
                Range r1 = r0.intersection(e.f(this.d));
                if (e.g(this.d).contains(r1.lowerBound) == false) goto L15;
                return Maps.j(r1.lowerBound, r1);
            L15:
                return (Map.Entry) b();
            L9:
                return (Map.Entry) b();
            L5:
                return (Map.Entry) b();
            }
        }

        private e(Range<Cut<C>> r1, Range<C> r2, NavigableMap<Cut<C>, Range<C>> r3) {
            this.a = (Range) com.google.common.base.o.p(r1);
            this.b = (Range) com.google.common.base.o.p(r2);
            this.c = (NavigableMap) com.google.common.base.o.p(r3);
            this.d = new d(r3);
        }

        /* synthetic */ e(Range r1, Range r2, NavigableMap r3, a r4) {
            this(r1, r2, r3);
        }

        static /* synthetic */ Range f(e r0) {
            return r0.b;
        }

        static /* synthetic */ Range g(e r0) {
            return r0.a;
        }

        private NavigableMap<Cut<C>, Range<C>> k(Range<Cut<C>> r4) {
            if (r4.isConnected(this.a) == true) goto L7;
            return ImmutableSortedMap.of();
        L7:
            return new e(this.a.intersection(r4), this.b, this.c);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.Maps.l
        Iterator<Map.Entry<Cut<C>, Range<C>>> a() {
            if (this.b.isEmpty() == false) goto L7;
            return Iterators.h();
        L7:
            if (this.a.upperBound.isLessThan(this.b.lowerBound) == true) goto L9;
            boolean r1 = false;
            if (this.a.lowerBound.isLessThan(this.b.lowerBound) == false) goto L14;
            NavigableMap<Cut<C>, Range<C>> r0 = this.d;
            Cut<C> r2 = this.b.lowerBound;
        L13:
            Iterator<Range<C>> r3 = r0.tailMap(r2, r1).values().iterator();
            return new a(this, r3, (Cut) Ordering.natural().min(this.a.upperBound, Cut.belowValue(this.b.upperBound)));
        L14:
            r0 = this.c;
            r2 = (Cut) this.a.lowerBound.endpoint();
            if (this.a.lowerBoundType() != BoundType.CLOSED) goto L13;
            r1 = true;
            goto L13
        L9:
            return Iterators.h();
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<C>> comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object r1) {
            if (h(r1) == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.common.collect.e
        Iterator<Map.Entry<Cut<C>, Range<C>>> d() {
            if (this.b.isEmpty() == true) goto L5;
            Cut r0 = (Cut) Ordering.natural().min(this.a.upperBound, Cut.belowValue(this.b.upperBound));
            NavigableMap<Cut<C>, Range<C>> r1 = this.c;
            Cut<C> r2 = (Cut) r0.endpoint();
            if (r0.typeAsUpperBound() != BoundType.CLOSED) goto L9;
            boolean r3 = true;
        L11:
            return new b(this, r1.headMap(r2, r3).descendingMap().values().iterator());
        L9:
            r3 = false;
            goto L11
        L5:
            return Iterators.h();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1) {
            return h(r1);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @CheckForNull
        public Range<C> h(@CheckForNull Object r4) {
            if ((r4 instanceof Cut) == true) goto L25;
        L23:
            return null;
        L25:
            Cut<C> r5 = (Cut) r4;     // Catch: ClassCastException -> L24
            if (this.a.contains(r5) == false) goto L23;
            if (r5.compareTo(this.b.lowerBound) < 0) goto L23;
            if (r5.compareTo(this.b.upperBound) >= 0) goto L23;
            if (r5.equals(this.b.lowerBound) == false) goto L19;
            Range r6 = (Range) Maps.M(this.c.floorEntry(r5));     // Catch: ClassCastException -> L24
            if (r6 == null) goto L23;
            if (r6.upperBound.compareTo(this.b.lowerBound) <= 0) goto L23;
            return r6.intersection(this.b);
        L19:
            Range<C> r7 = this.c.get(r5);     // Catch: ClassCastException -> L24
            if (r7 == null) goto L23;
            return r7.intersection(this.b);
        }

        @Override // java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap headMap(Object r1, boolean r2) {
            return i((Cut) r1, r2);
        }

        public NavigableMap<Cut<C>, Range<C>> i(Cut<C> r1, boolean r2) {
            return k(Range.upTo(r1, BoundType.forBoolean(r2)));
        }

        public NavigableMap<Cut<C>, Range<C>> j(Cut<C> r1, boolean r2, Cut<C> r3, boolean r4) {
            return k(Range.range(r1, BoundType.forBoolean(r2), r3, BoundType.forBoolean(r4)));
        }

        public NavigableMap<Cut<C>, Range<C>> l(Cut<C> r1, boolean r2) {
            return k(Range.downTo(r1, BoundType.forBoolean(r2)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.u(a());
        }

        @Override // java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap subMap(Object r1, boolean r2, Object r3, boolean r4) {
            return j((Cut) r1, r2, (Cut) r3, r4);
        }

        @Override // java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap tailMap(Object r1, boolean r2) {
            return l((Cut) r1, r2);
        }
    }

    private TreeRangeSet(NavigableMap<Cut<C>, Range<C>> r1) {
        this.rangesByLowerBound = r1;
    }

    /* synthetic */ TreeRangeSet(NavigableMap r1, a r2) {
        this(r1);
    }

    static /* synthetic */ Range access$600(TreeRangeSet r0, Range r1) {
        return r0.rangeEnclosing(r1);
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create() {
        return new TreeRangeSet(new TreeMap());
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create(s0<C> r1) {
        TreeRangeSet<C> r0 = create();
        r0.addAll(r1);
        return r0;
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create(Iterable<Range<C>> r1) {
        TreeRangeSet<C> r0 = create();
        r0.addAll(r1);
        return r0;
    }

    @CheckForNull
    private Range<C> rangeEnclosing(Range<C> r3) {
        com.google.common.base.o.p(r3);
        Map.Entry<Cut<C>, Range<C>> r0 = this.rangesByLowerBound.floorEntry(r3.lowerBound);
        if (r0 != null) goto L5;
    L7:
        return null;
    L5:
        if (r0.getValue().encloses(r3) == false) goto L7;
        return r0.getValue();
    }

    private void replaceRangeWithSameLowerBound(Range<C> r3) {
        if (r3.isEmpty() == false) goto L5;
        this.rangesByLowerBound.remove(r3.lowerBound);
        return;
    L5:
        this.rangesByLowerBound.put(r3.lowerBound, r3);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.common.collect.f
    public void add(Range<C> r4) {
        com.google.common.base.o.p(r4);
        if (r4.isEmpty() == false) goto L5;
        return;
    L5:
        Cut<C> r0 = r4.lowerBound;
        Cut<C> r5 = r4.upperBound;
        Map.Entry<Cut<C>, Range<C>> r1 = this.rangesByLowerBound.lowerEntry(r0);
        if (r1 == null) goto L13;
        Range<C> r2 = r1.getValue();
        if (r2.upperBound.compareTo(r0) < 0) goto L13;
        if (r2.upperBound.compareTo(r5) < 0) goto L12;
        r5 = r2.upperBound;
    L12:
        r0 = r2.lowerBound;
    L13:
        Map.Entry<Cut<C>, Range<C>> r3 = this.rangesByLowerBound.floorEntry(r5);
        if (r3 == null) goto L18;
        Range<C> r6 = r3.getValue();
        if (r6.upperBound.compareTo(r5) < 0) goto L18;
        r5 = r6.upperBound;
    L18:
        this.rangesByLowerBound.subMap(r0, r5).clear();
        replaceRangeWithSameLowerBound(Range.create(r0, r5));
    }

    @Override // com.google.common.collect.f
    public /* bridge */ /* synthetic */ void addAll(s0 r1) {
        super.addAll(r1);
    }

    @Override // com.google.common.collect.f
    public /* bridge */ /* synthetic */ void addAll(Iterable r1) {
        super.addAll(r1);
    }

    public Set<Range<C>> asDescendingSetOfRanges() {
        Set<Range<C>> r0 = this.asDescendingSetOfRanges;
        if (r0 != null) goto L6;
        b r1 = new b(this, this.rangesByLowerBound.descendingMap().values());
        this.asDescendingSetOfRanges = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.s0
    public Set<Range<C>> asRanges() {
        Set<Range<C>> r0 = this.asRanges;
        if (r0 != null) goto L6;
        b r1 = new b(this, this.rangesByLowerBound.values());
        this.asRanges = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.f
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.s0
    public s0<C> complement() {
        s0<C> r0 = this.complement;
        if (r0 != null) goto L6;
        Complement r1 = new Complement(this);
        this.complement = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.f
    public /* bridge */ /* synthetic */ boolean contains(Comparable r1) {
        return super.contains(r1);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.s0
    public boolean encloses(Range<C> r3) {
        com.google.common.base.o.p(r3);
        Map.Entry<Cut<C>, Range<C>> r0 = this.rangesByLowerBound.floorEntry(r3.lowerBound);
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getValue().encloses(r3) == false) goto L7;
        return true;
    }

    @Override // com.google.common.collect.f
    public /* bridge */ /* synthetic */ boolean enclosesAll(s0 r1) {
        return super.enclosesAll(r1);
    }

    @Override // com.google.common.collect.f
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable r1) {
        return super.enclosesAll(r1);
    }

    @Override // com.google.common.collect.f
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object r1) {
        return super.equals(r1);
    }

    @Override // com.google.common.collect.f
    public boolean intersects(Range<C> r4) {
        com.google.common.base.o.p(r4);
        Map.Entry<Cut<C>, Range<C>> r0 = this.rangesByLowerBound.ceilingEntry(r4.lowerBound);
        if (r0 != null) goto L5;
    L9:
        Map.Entry<Cut<C>, Range<C>> r1 = this.rangesByLowerBound.lowerEntry(r4.lowerBound);
        if (r1 != null) goto L12;
    L16:
        return false;
    L12:
        if (r1.getValue().isConnected(r4) == false) goto L16;
        if (r1.getValue().intersection(r4).isEmpty() == true) goto L16;
        return true;
    L5:
        if (r0.getValue().isConnected(r4) == false) goto L9;
        if (r0.getValue().intersection(r4).isEmpty() == true) goto L9;
        return true;
    }

    @Override // com.google.common.collect.f, com.google.common.collect.s0
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.f
    @CheckForNull
    public Range<C> rangeContaining(C r3) {
        com.google.common.base.o.p(r3);
        Map.Entry<Cut<C>, Range<C>> r0 = this.rangesByLowerBound.floorEntry(Cut.belowValue(r3));
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.getValue().contains(r3) == true) goto L7;
        return null;
    L7:
        return r0.getValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.common.collect.f
    public void remove(Range<C> r4) {
        com.google.common.base.o.p(r4);
        if (r4.isEmpty() == false) goto L5;
        return;
    L5:
        Map.Entry<Cut<C>, Range<C>> r0 = this.rangesByLowerBound.lowerEntry(r4.lowerBound);
        if (r0 == null) goto L15;
        Range<C> r1 = r0.getValue();
        if (r1.upperBound.compareTo(r4.lowerBound) < 0) goto L15;
        if (r4.hasUpperBound() == true) goto L12;
    L14:
        replaceRangeWithSameLowerBound(Range.create(r1.lowerBound, r4.lowerBound));
        goto L15
    L12:
        if (r1.upperBound.compareTo(r4.upperBound) < 0) goto L14;
        replaceRangeWithSameLowerBound(Range.create(r4.upperBound, r1.upperBound));
    L15:
        Map.Entry<Cut<C>, Range<C>> r2 = this.rangesByLowerBound.floorEntry(r4.upperBound);
        if (r2 == null) goto L22;
        Range<C> r3 = r2.getValue();
        if (r4.hasUpperBound() == false) goto L22;
        if (r3.upperBound.compareTo(r4.upperBound) < 0) goto L22;
        replaceRangeWithSameLowerBound(Range.create(r4.upperBound, r3.upperBound));
    L22:
        this.rangesByLowerBound.subMap(r4.lowerBound, r4.upperBound).clear();
    }

    @Override // com.google.common.collect.f, com.google.common.collect.s0
    public /* bridge */ /* synthetic */ void removeAll(s0 r1) {
        super.removeAll(r1);
    }

    @Override // com.google.common.collect.f
    public /* bridge */ /* synthetic */ void removeAll(Iterable r1) {
        super.removeAll(r1);
    }

    public Range<C> span() {
        Map.Entry<Cut<C>, Range<C>> r0 = this.rangesByLowerBound.firstEntry();
        Map.Entry<Cut<C>, Range<C>> r1 = this.rangesByLowerBound.lastEntry();
        if (r0 == null) goto L8;
        if (r1 == null) goto L8;
        return Range.create(r0.getValue().lowerBound, r1.getValue().upperBound);
    L8:
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.s0
    public s0<C> subRangeSet(Range<C> r2) {
        if (r2.equals(Range.all()) == false) goto L6;
        return this;
    L6:
        return new SubRangeSet(this, r2);
    }
}
