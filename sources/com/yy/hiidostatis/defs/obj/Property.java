package com.yy.hiidostatis.defs.obj;

import com.yy.hiidostatis.inner.util.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class Property implements Serializable {
    private static final long serialVersionUID = -6839046473425691433L;
    private LinkedHashMap<String, PropertyPair> mParams;

    public Property() {
        this.mParams = new LinkedHashMap(30);
    }

    private boolean isOverSize() {
        if (this.mParams.size() < 30) goto L5;
        return true;
    L5:
        return false;
    }

    private void readObject(ObjectInputStream r1) throws IOException, ClassNotFoundException {
        LinkedHashMap<String, PropertyPair> r2 = (LinkedHashMap) r1.readObject();
        this.mParams = r2;
        if (r2 != null) goto L6;
        this.mParams = new LinkedHashMap();
        return;
    }

    private void writeObject(ObjectOutputStream r2) throws IOException {
        r2.writeObject(this.mParams);
    }

    public synchronized void clear() {
        monitor-enter(this);
        this.mParams.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean containsKey(String r2) {
        monitor-enter(this);
        boolean r3 = this.mParams.containsKey(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized Property copy() {
        monitor-enter(this);
        Property r0 = new Property();     // Catch: Throwable -> L8
        LinkedHashMap<String, PropertyPair> r1 = this.mParams;     // Catch: Throwable -> L8
        if (r1 == null) goto L6;
        r0.mParams.putAll(r1);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized String getConnectedPropertys() {
        monitor-enter(this);
        LinkedHashMap<String, PropertyPair> r0 = this.mParams;     // Catch: Throwable -> L23
        if (r0 == null) goto L21;
        if (r0.size() == 0) goto L21;
        if (r0.size() != 1) goto L13;
        String r1 = n.o(r0.values().iterator().next().getConnectedPair(), ",");     // Catch: Throwable -> L23
        monitor-exit(this);
        return r1;
    L13:
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L23
        Iterator<PropertyPair> r3 = r0.values().iterator();     // Catch: Throwable -> L23
    L15:
        if (r3.hasNext() == false) goto L17;
        r2.append(n.o(r3.next().getConnectedPair(), ","));     // Catch: Throwable -> L23
        r2.append(",");     // Catch: Throwable -> L23
        goto L15
    L17:
        r2.replace(r2.length() - 1, r2.length(), "");     // Catch: Throwable -> L23
        String r4 = r2.toString();     // Catch: Throwable -> L23
        monitor-exit(this);
        return r4;
    L21:
        monitor-exit(this);
        return null;
    L23:
        th = move-exception;
        throw th;
    }

    public synchronized void putDouble(String r8, double r9) {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        if (isOverSize() == false) goto L9;
        com.yy.hiidostatis.inner.util.log.c.y(this, "Property max size is %d,now is %d,so get up this inParam:key=[%s],value=[%s]", new Object[]{30, Integer.valueOf(size()), r8 + "", r9 + ""});     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L9:
        if (n.c(r8) == false) goto L14;
        com.yy.hiidostatis.inner.util.log.c.c(this, "key is not allow null.", new Object[0]);     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L14:
        if (r8.getBytes().length <= 256) goto L18;
        com.yy.hiidostatis.inner.util.log.c.y(this, "key[%s] bytes[%d] must under %d bytes", new Object[]{r8, Integer.valueOf(r8.getBytes().length), 256});     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L18:
        this.mParams.put(r8, new PropertyPair(r8, r9));     // Catch: Throwable -> L21
        monitor-exit(this);
    }

    public synchronized void putString(String r9, String r10) {
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L4:
        if (isOverSize() == false) goto L9;
        com.yy.hiidostatis.inner.util.log.c.y(this, "Property max size is %d,now is %d,so get up this inParam:key=[%s],value=[%s]", new Object[]{30, Integer.valueOf(size()), r9 + "", r10 + ""});     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L9:
        if (n.c(r9) == false) goto L14;
        com.yy.hiidostatis.inner.util.log.c.c(this, "key is not allow null.", new Object[0]);     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L14:
        if (r9.getBytes().length <= 256) goto L19;
        com.yy.hiidostatis.inner.util.log.c.y(this, "key[%s] bytes[%d] must under %d bytes", new Object[]{r9, Integer.valueOf(r9.getBytes().length), 256});     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L19:
        if (n.c(r10) == false) goto L21;
    L23:
        this.mParams.put(r9, new PropertyPair(r9, r10));     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L21:
        if (r10.length() <= 256) goto L23;
        int r0 = r10.length();     // Catch: Throwable -> L26
        r10 = r10.substring(0, 256);     // Catch: Throwable -> L26
        com.yy.hiidostatis.inner.util.log.c.y(this, "value length is %d, max length is %d,substring(0,%d)=%s", new Object[]{Integer.valueOf(r0), 256, 256, r10});     // Catch: Throwable -> L26
        goto L23
    }

    public synchronized boolean removeProperty(String r2) {
        monitor-enter(this);
        if (this.mParams.remove(r2) == null) goto L6;
        boolean r3 = true;
    L7:
        monitor-exit(this);
        return r3;
    L6:
        r3 = false;
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized int size() {
        monitor-enter(this);
        int r0 = this.mParams.size();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
