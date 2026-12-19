package com.yy.hiidostatis.defs.obj;

import android.text.TextUtils;
import com.yy.hiidostatis.inner.util.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ParamableElem implements Serializable {
    private static final long serialVersionUID = 6761787877387462101L;
    private ArrayList<String> mParams;

    public ParamableElem() {
        this.mParams = new ArrayList();
    }

    private void readObject(ObjectInputStream r1) throws IOException, ClassNotFoundException {
        ArrayList<String> r2 = (ArrayList) r1.readObject();
        this.mParams = r2;
        if (r2 != null) goto L6;
        this.mParams = new ArrayList();
        return;
    }

    private void writeObject(ObjectOutputStream r2) throws IOException {
        r2.writeObject(this.mParams);
    }

    public ParamableElem addParam(String r2) {
        this.mParams.add(n.a(r2));
        return this;
    }

    public ParamableElem addParams(List<String> r2) {
        this.mParams.addAll(r2);
        return this;
    }

    public ParamableElem clearParams() {
        this.mParams.clear();
        return this;
    }

    public String getConnectedParams() {
        ArrayList<String> r0 = this.mParams;
        if (n.d(r0) == false) goto L7;
        return null;
    L7:
        if (r0.size() != 1) goto L11;
        return n.o(r0.get(0), ";");
    L11:
        return n.o(TextUtils.join("@@$$@@", r0.toArray(new String[r0.size()])), ";").replace("@@$$@@", ";");
    }

    public ArrayList<String> getParams() {
        return new ArrayList(this.mParams);
    }

    boolean isSameParams(String... r6) {
        if (this.mParams.isEmpty() == false) goto L10;
        if (r6.length == 0) goto L22;
        return false;
    L22:
        return true;
    L10:
        if (this.mParams.size() == r6.length) goto L12;
        return false;
    L12:
        int r0 = 0;
    L14:
        if (r0 >= r6.length) goto L19;
        if (r6[r0].equals(this.mParams.get(r0)) == false) goto L17;
        r0 = r0 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    }
}
