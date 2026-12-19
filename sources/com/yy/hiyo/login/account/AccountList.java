package com.yy.hiyo.login.account;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class AccountList {
    public List<AccountInfo> accountInfos;

    public AccountList() {
        this.accountInfos = new ArrayList(3);
    }

    private void fillExtendParams(AccountInfo r6, AccountInfo r7) {
        if (r7 == null) goto L20;
        if (r6 != null) goto L5;
        return;
    L5:
        if (p1.G(r7.userName) == false) goto L10;
        if (p1.E(r6.userName) == false) goto L10;
        r6.userName = r7.userName;
    L10:
        if (p1.G(r7.iconUrl) == false) goto L15;
        if (p1.E(r6.iconUrl) == false) goto L15;
        r6.iconUrl = r7.iconUrl;
    L15:
        if (r7.vid > 0) goto L17;
        return;
    L17:
        if (r6.vid > 0) goto L23;
        r6.vid = r7.vid;
        r6.sex = r7.sex;
        return;
    L23:
        return;
    }

    private synchronized ArrayList<AccountInfo> getAccountsInner() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.accountInfos != null) goto L6;
        this.accountInfos = new ArrayList(3);     // Catch: Throwable -> L9
    L6:
        ArrayList<AccountInfo> r0 = (ArrayList) this.accountInfos;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    public synchronized boolean addAccount(AccountInfo r4) {
        monitor-enter(this);
        if (r4 != null) goto L15;
        monitor-exit(this);
        return false;
    L15:
        fillExtendParams(r4, deleteAccount(r4.uuid));     // Catch: Throwable -> L12
        getAccountsInner().add(0, r4);     // Catch: Throwable -> L12
        if (getAccountsInner().size() <= 50) goto L10;
        getAccountsInner().remove(getAccountsInner().size() - 1);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return true;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized boolean clear() {
        monitor-enter(this);
        List<AccountInfo> r0 = this.accountInfos;     // Catch: Throwable -> L13
        if (r0 != null) goto L6;
    L12:
        boolean r1 = false;
    L10:
        monitor-exit(this);
        return r1;
    L6:
        if (r0.size() <= 0) goto L12;
        getAccountsInner().clear();     // Catch: Throwable -> L13
        r1 = true;
    L13:
        th = move-exception;
        throw th;
    }

    public synchronized AccountInfo deleteAccount(long r1) {
        monitor-enter(this);
        AccountInfo r2 = findAccountInfo(r1);     // Catch: Throwable -> L11
        if (r2 == null) goto L9;
        getAccountsInner().remove(r2);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r2;
    L9:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized AccountInfo findAccountInfo(long r7) {
        monitor-enter(this);
        List<AccountInfo> r0 = this.accountInfos;     // Catch: Throwable -> L20
        if (r0 != null) goto L6;
    L18:
        monitor-exit(this);
        return null;
    L6:
        if (r0.size() <= 0) goto L18;
        Iterator<AccountInfo> r1 = this.accountInfos.iterator();     // Catch: Throwable -> L20
    L10:
        if (r1.hasNext() == false) goto L16;
        AccountInfo r2 = r1.next();     // Catch: Throwable -> L20
        if (r2.uuid != r7) goto L10;
        monitor-exit(this);
        return r2;
    L16:
        monitor-exit(this);
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    public synchronized List<AccountInfo> getAccounts() {
        monitor-enter(this);
        List<AccountInfo> r0 = this.accountInfos;     // Catch: Throwable -> L14
        if (r0 != null) goto L6;
    L11:
        ArrayList r1 = new ArrayList(0);     // Catch: Throwable -> L14
        monitor-exit(this);
        return r1;
    L6:
        if (r0.size() <= 0) goto L11;
        ArrayList r2 = new ArrayList(this.accountInfos);     // Catch: Throwable -> L14
        monitor-exit(this);
        return r2;
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized boolean isEmpty() {
        monitor-enter(this);
        List<AccountInfo> r0 = this.accountInfos;     // Catch: Throwable -> L12
        if (r0 == null) goto L11;
        if (r0.size() <= 0) goto L11;
        boolean r1 = false;
    L9:
        monitor-exit(this);
        return r1;
    L11:
        r1 = true;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized boolean updateAccount(AccountInfo r5) {
        monitor-enter(this);
        if (r5 != null) goto L18;
        monitor-exit(this);
        return false;
    L18:
        AccountInfo r1 = findAccountInfo(r5.uuid);     // Catch: Throwable -> L15
        if (r1 == null) goto L10;
        fillExtendParams(r5, r1);     // Catch: Throwable -> L15
        int r0 = getAccountsInner().indexOf(r1);     // Catch: Throwable -> L15
        getAccountsInner().remove(r1);     // Catch: Throwable -> L15
        getAccountsInner().add(r0, r5);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return true;
    L10:
        getAccountsInner().add(0, r5);     // Catch: Throwable -> L15
        if (getAccountsInner().size() <= 50) goto L13;
        getAccountsInner().remove(getAccountsInner().size() - 1);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    public synchronized void updateAccounts(List<AccountInfo> r2) {
        monitor-enter(this);
        if (r2 != null) goto L19;
    L17:
        monitor-exit(this);
        return;
    L19:
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r2.size() <= 0) goto L17;
        Iterator<AccountInfo> r3 = r2.iterator();     // Catch: Throwable -> L14
    L9:
        if (r3.hasNext() == false) goto L12;
        updateAccount(r3.next());     // Catch: Throwable -> L14
        goto L9
    L12:
        monitor-exit(this);
    }
}
