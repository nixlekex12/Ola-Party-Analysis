package com.yy.hiidostatis.defs.obj;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiidostatis.defs.obj.Elem;
import com.yy.hiidostatis.inner.util.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class Info<T extends Elem> implements Serializable {
    private static final long serialVersionUID = 1;
    private List<T> elems;

    public Info() {
        this.elems = new CopyOnWriteArrayList();
    }

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        this.elems = (List) r3.readObject();     // Catch: Throwable -> L5
    L8:
        if (this.elems != null) goto L13;
        com.yy.hiidostatis.inner.util.log.c.a("read elements is null, create an empty array list.", new Object[0]);
        this.elems = new ArrayList();
        return;
    L13:
        return;
    L5:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "Failed to read object from stream for %s", new Object[]{th});
        this.elems = new CopyOnWriteArrayList();
        goto L8
    }

    private void writeObject(ObjectOutputStream r2) throws IOException {
        r2.writeObject(this.elems);
    }

    public void add(Info<T> r2) {
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        addElem(r3.next());
        goto L4
    }

    public void addElem(T r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.elems.add(r2);
    }

    public void clear() {
        this.elems.clear();
    }

    public T getElem(int r2) {
        return this.elems.get(r2);
    }

    public int getElemsCount() {
        return this.elems.size();
    }

    public String getResult() {
        if (n.d(this.elems) == false) goto L6;
        return "";
    L6:
        StringBuilder r0 = new StringBuilder();
        Iterator<T> r1 = this.elems.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r0.append(n.o(r1.next().getStringRep(), HiAnalyticsConstant.REPORT_VAL_SEPARATOR));
        r0.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        goto L8
    L10:
        String r2 = r0.toString();
        if (r2.length() > 1) goto L14;
        return r2;
    L14:
        return r2.substring(0, r2.length() - 1);
    }

    public Iterator<T> iterator() {
        return this.elems.iterator();
    }

    public void removeElem(T r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.elems.remove(r2);
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("[");
        Iterator<T> r1 = this.elems.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.append(r1.next().toString());
        r0.append(" ");
        goto L4
    L6:
        r0.append("]");
        return r0.toString();
    }
}
