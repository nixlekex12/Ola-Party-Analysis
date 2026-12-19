package org.apache.commons.lang3.event;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.lang3.e;

/* JADX INFO: loaded from: classes10.dex */
public class EventListenerSupport<L> implements Serializable {
    private static final long serialVersionUID = 3593265990380473632L;
    private List<L> listeners;
    private transient L[] prototypeArray;
    private transient L proxy;

    protected class a implements InvocationHandler {
        final /* synthetic */ EventListenerSupport a;

        protected a(EventListenerSupport r1) {
            this.a = r1;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object r2, Method r3, Object[] r4) throws Throwable {
            Iterator r5 = EventListenerSupport.access$000(this.a).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            r3.invoke(r5.next(), r4);
            goto L4
        L6:
            return null;
        }
    }

    private EventListenerSupport() {
        this.listeners = new CopyOnWriteArrayList();
    }

    public EventListenerSupport(Class<L> r2) {
        this(r2, Thread.currentThread().getContextClassLoader());
    }

    public EventListenerSupport(Class<L> r5, ClassLoader r6) {
        this();
        e.i(r5, "Listener interface cannot be null.", new Object[0]);
        e.i(r6, "ClassLoader cannot be null.", new Object[0]);
        e.c(r5.isInterface(), "Class {0} is not an interface", new Object[]{r5.getName()});
        initializeTransientFields(r5, r6);
    }

    static /* synthetic */ List access$000(EventListenerSupport r0) {
        return r0.listeners;
    }

    public static <T> EventListenerSupport<T> create(Class<T> r1) {
        return new EventListenerSupport(r1);
    }

    private void createProxy(Class<L> r3, ClassLoader r4) {
        this.proxy = r3.cast(Proxy.newProxyInstance(r4, new Class[]{r3}, createInvocationHandler()));
    }

    private void initializeTransientFields(Class<L> r2, ClassLoader r3) {
        this.prototypeArray = (L[]) ((Object[]) Array.newInstance(r2, 0));
        createProxy(r2, r3);
    }

    private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
        Object[] r3 = (Object[]) r2.readObject();
        this.listeners = new CopyOnWriteArrayList(r3);
        initializeTransientFields(r3.getClass().getComponentType(), Thread.currentThread().getContextClassLoader());
    }

    private void writeObject(ObjectOutputStream r5) throws IOException {
        ArrayList r0 = new ArrayList();
        ObjectOutputStream r1 = new ObjectOutputStream(new ByteArrayOutputStream());
        Iterator<L> r2 = this.listeners.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        L r3 = r2.next();
        r1.writeObject(r3);     // Catch: IOException -> L8
        r0.add(r3);     // Catch: IOException -> L8
    L8:
        r1 = new ObjectOutputStream(new ByteArrayOutputStream());
        goto L4
    L9:
        r5.writeObject(r0.toArray(this.prototypeArray));
    }

    public void addListener(L r3) {
        e.i(r3, "Listener object cannot be null.", new Object[0]);
        this.listeners.add(r3);
    }

    protected InvocationHandler createInvocationHandler() {
        return new a(this);
    }

    public L fire() {
        return this.proxy;
    }

    int getListenerCount() {
        return this.listeners.size();
    }

    public L[] getListeners() {
        return (L[]) this.listeners.toArray(this.prototypeArray);
    }

    public void removeListener(L r3) {
        e.i(r3, "Listener object cannot be null.", new Object[0]);
        this.listeners.remove(r3);
    }
}
