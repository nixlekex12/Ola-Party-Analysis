package com.yy.appbase.http.adapter.netfactory;

import androidx.annotation.NonNull;
import com.hiyo.grace.Request;
import com.hiyo.grace.RequestMethod;
import com.hiyo.grace.common.d;
import com.hiyo.grace.d0;
import com.hiyo.grace.g;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.hiyo.netlibbase.NetLibDef;
import com.yy.appbase.http.utils.HostUtil;
import com.yy.appbase.http.utils.LogUtil;
import com.yy.base.net.NetworkConnection;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class GraceNetworkConnection implements NetworkConnection, NetworkConnection.a {
    private g<s1> mCall;
    private Request.c mGroup;
    private String mHost;
    private Request<s1> mRequest;

    @NonNull
    private final Request.a<s1> mRequestBuilder;
    private r1<s1> mResponse;
    private Object mTag;

    public GraceNetworkConnection(@NonNull String r3, Request.c r4) {
        LogUtil.i("NetworkConnection", "use OkHttp3NetworkConnection");
        this.mHost = HostUtil.getHostInUrl(r3);
        this.mRequestBuilder = new AnonymousClass1(this).url(r3);
        this.mGroup = r4;
    }

    @Override // com.yy.base.net.NetworkConnection
    public void addHeader(String r2, String r3) {
        this.mRequestBuilder.addHeader(r2, r3);
    }

    @Override // com.yy.base.net.NetworkConnection, com.yy.base.net.NetworkConnection.a
    public void cancel() {
        g<s1> r0 = this.mCall;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Override // com.yy.base.net.NetworkConnection
    public NetworkConnection.a execute() throws IOException {
        Request.a<s1> r0 = this.mRequestBuilder.group(this.mGroup).network(NetLibDef.CRONET.getNetLibName());
        Object r1 = this.mTag;
        if (r1 == null) goto L5;
        this.mRequestBuilder.tag(r1);
    L5:
        this.mRequest = r0.build();
        g<s1> r2 = com.yy.base.okhttp.g.r().S(this.mRequest);
        this.mCall = r2;
        this.mResponse = r2.execute();
        LogUtil.i("NetworkConnection", "OkHttp3  connect execute ");
        return this;
    }

    @Override // com.yy.base.net.NetworkConnection.a
    public long getContentLength() throws IOException {
        r1<s1> r0 = this.mResponse;
        if (r0 == null) goto L11;
        s1 r1 = r0.c();
        if (r1 == null) goto L9;
        return r1.d();
    L9:
        throw new IOException("no body found on mResponse!");
    L11:
        throw new IOException("Please invoke execute first!");
    }

    @Override // com.yy.base.net.NetworkConnection.a
    public InputStream getInputStream() throws IOException {
        r1<s1> r0 = this.mResponse;
        if (r0 == null) goto L15;
        s1 r1 = r0.c();
        if (r1 == null) goto L13;
        d r2 = r1.a();
        if (r2 == null) goto L11;
        return d0.a(r2);
    L11:
        throw new IOException("no body found on mResponse!");
    L13:
        throw new IOException("no body found on mResponse!");
    L15:
        throw new IOException("Please invoke execute first!");
    }

    public Map<String, List<String>> getRequestProperties() {
        Request<s1> r0 = this.mRequest;
        if (r0 != null) goto L5;
        r0 = this.mRequestBuilder.build();
    L5:
        return r0.F().f();
    }

    public String getRequestProperty(String r2) {
        Request<s1> r0 = this.mRequest;
        if (r0 == null) goto L7;
        return r0.E(r2);
    L7:
        return this.mRequestBuilder.build().E(r2);
    }

    @Override // com.yy.base.net.NetworkConnection.a
    public int getResponseCode() throws IOException {
        r1<s1> r0 = this.mResponse;
        if (r0 == null) goto L7;
        return r0.e();
    L7:
        throw new IOException("Please invoke execute first!");
    }

    @Override // com.yy.base.net.NetworkConnection.a
    public String getResponseHeaderField(String r2) {
        r1<s1> r0 = this.mResponse;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.j().e(r2);
    }

    @Override // com.yy.base.net.NetworkConnection.a
    public Map<String, List<String>> getResponseHeaderFields() {
        r1<s1> r0 = this.mResponse;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.j().d();
    }

    @Override // com.yy.base.net.NetworkConnection
    public String host() {
        return this.mHost;
    }

    @Override // com.yy.base.net.NetworkConnection
    public String networkLibType() {
        return "okhttp";
    }

    @Override // com.yy.base.net.NetworkConnection
    public void release() {
        this.mRequest = null;
        r1<s1> r1 = this.mResponse;
        if (r1 != null) goto L5;
    L7:
        this.mResponse = null;
        g<s1> r0 = this.mCall;
        if (r0 == null) goto L11;
        r0.disconnect();
        return;
    L11:
        return;
    L5:
        if (r1.c() == null) goto L7;
        this.mResponse.c().close();
        goto L7
    }

    @Override // com.yy.base.net.NetworkConnection
    public boolean setRequestMethod(@NonNull String r3) {
        this.mRequestBuilder.method(RequestMethod.valueOf(r3), null);
        return true;
    }

    @Override // com.yy.base.net.NetworkConnection
    public void tag(Object r1) {
        this.mTag = r1;
    }
}
