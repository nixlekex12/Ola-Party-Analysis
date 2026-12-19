package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class ChatSessionDBBean implements b {
    private long canShowDuring;
    String draft;
    private long expiredTime;
    String extend;
    String extendMap;
    String extendTwo;

    @Id
    long id;
    boolean isFirstShow;
    boolean isStickTop;
    String lastMsg;
    long lastReqPostTime;
    boolean msgNotExposed;
    boolean notArchiveInStrangerSessionContainer;
    int presentWeight;
    long presentationTime;

    @Index
    String sessionId;
    int sessionType;
    long timestamp;
    long uid;
    int unReadCount;
    int unReadType;

    public ChatSessionDBBean() {
        this.expiredTime = -1;
    }

    public void A(long r1) {
        this.presentationTime = r1;
    }

    public void B(String r1) {
        this.sessionId = r1;
    }

    public void C(int r1) {
        this.sessionType = r1;
    }

    public void D(boolean r1) {
        this.isStickTop = r1;
    }

    public void E(long r1) {
        this.timestamp = r1;
    }

    public void F(long r1) {
        this.uid = r1;
    }

    public void G(int r1) {
        this.unReadCount = r1;
    }

    public void H(int r1) {
        this.unReadType = r1;
    }

    public long a() {
        return this.canShowDuring;
    }

    public long b() {
        return this.expiredTime;
    }

    public String c() {
        return this.extend;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public boolean d() {
        return this.isFirstShow;
    }

    public String e() {
        return this.lastMsg;
    }

    public long f() {
        return this.lastReqPostTime;
    }

    public int g() {
        return this.presentWeight;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return this.sessionId;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public long h() {
        return this.presentationTime;
    }

    public int i() {
        return this.sessionType;
    }

    public long j() {
        return this.timestamp;
    }

    public long k() {
        return this.uid;
    }

    public int l() {
        return this.unReadCount;
    }

    public int m() {
        return this.unReadType;
    }

    public boolean n() {
        return this.msgNotExposed;
    }

    public boolean o() {
        return this.notArchiveInStrangerSessionContainer;
    }

    public boolean p() {
        return this.isStickTop;
    }

    public void q(long r1) {
        this.canShowDuring = r1;
    }

    public void r(String r1) {
        this.draft = r1;
    }

    public void s(long r1) {
        this.expiredTime = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void t(String r1) {
        this.extend = r1;
    }

    public void u(boolean r1) {
        this.isFirstShow = r1;
    }

    public void v(String r1) {
        this.lastMsg = r1;
    }

    public void w(long r1) {
        this.lastReqPostTime = r1;
    }

    public void x(boolean r1) {
        this.msgNotExposed = r1;
    }

    public void y(boolean r1) {
        this.notArchiveInStrangerSessionContainer = r1;
    }

    public void z(int r1) {
        this.presentWeight = r1;
    }
}
