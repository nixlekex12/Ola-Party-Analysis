package com.yy.appbase.http;

import androidx.annotation.Nullable;
import com.hiyo.grace.Request;
import com.hiyo.grace.p1;
import com.hiyo.grace.r1;
import com.yy.base.env.l;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultNullCall implements com.hiyo.grace.g {
    private String url;

    public DefaultNullCall(String r1) {
        this.url = r1;
    }

    @Override // com.hiyo.grace.g
    public void cancel() {
    }

    public com.hiyo.grace.g clone() {
        return new DefaultNullCall(this.url);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m706clone() throws CloneNotSupportedException {
        return clone();
    }

    @Override // com.hiyo.grace.g
    public void disconnect() {
    }

    @Override // com.hiyo.grace.g
    public void enqueue(com.hiyo.grace.h r1) {
    }

    @Override // com.hiyo.grace.g
    public r1 execute() throws IOException {
        if (l.E() == true) goto L7;
        return null;
    L7:
        throw new RuntimeException("DefaultNullCall not real call!");
    }

    @Override // com.hiyo.grace.g
    @Nullable
    public p1 getFinalRequestInfo() {
        return null;
    }

    public String getUrl() {
        String r0 = this.url;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Override // com.hiyo.grace.g
    public boolean isCanceled() {
        return false;
    }

    public boolean isExecuted() {
        return true;
    }

    @Override // com.hiyo.grace.g
    public Request request() {
        if (l.E() == true) goto L7;
        return null;
    L7:
        throw new RuntimeException("DefaultNullCall not real call!");
    }
}
