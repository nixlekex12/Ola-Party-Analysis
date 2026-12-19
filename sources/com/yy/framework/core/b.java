package com.yy.framework.core;

import android.content.Context;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import com.yy.framework.core.ui.AbstractWindow;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements com.yy.framework.core.ui.g0, t {
    private static a mRestartHandler;
    protected Context mContext;
    protected com.yy.framework.core.ui.t mDeviceMgr;
    private com.yy.base.bridge.c mDialogLinkManager;
    protected m mEnvironment;
    private int mHashCode;
    private ArrayList<Integer> mMessages;
    protected com.yy.framework.core.ui.f mWindowMgr;

    private static class a implements t {
        private final ArrayList<WeakReference<b>> a;

        private a() {
            this.a = new ArrayList();
        }

        /* synthetic */ a(com.yy.framework.core.a r1) {
            this();
        }

        static /* bridge */ /* synthetic */ void a(a r0, b r1) {
            r0.c(r1);
        }

        static /* bridge */ /* synthetic */ void b(a r0, b r1) {
            r0.d(r1);
        }

        private synchronized void c(b r1) {
            monitor-enter(this);
            monitor-exit(this);
        }

        private synchronized void d(b r1) {
            monitor-enter(this);
            monitor-exit(this);
        }

        @Override // com.yy.framework.core.t
        public void notify(y r1) {
        }
    }

    static {
        mRestartHandler = new a(null);
    }

    public b() {
    }

    public b(m r1) {
        onInit(r1);
    }

    private void onInit(m r2) {
        if (r2 == null) goto L4;
        this.mEnvironment = r2;
        this.mContext = r2.getContext();
        this.mDeviceMgr = r2.n0();
        this.mWindowMgr = r2.k2();
    L4:
        a.a(mRestartHandler, this);
    }

    void attachEnvironment(m r1) {
        onInit(r1);
    }

    @Override // com.yy.framework.core.ui.g0
    public void beforeWindowHide(AbstractWindow r1) {
    }

    @Override // com.yy.framework.core.ui.g0
    public void beforeWindowShow(AbstractWindow r1) {
    }

    public void blockAllRequestLayoutTemporary() {
        com.yy.framework.core.ui.f r0 = this.mWindowMgr;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    @Override // com.yy.framework.core.ui.g0
    public void dealWithNewPage(float r1, int r2) {
    }

    public void destroy() {
        a.b(mRestartHandler, this);
    }

    public AbstractWindow getCurrentWindow() {
        return this.mWindowMgr.f();
    }

    public com.yy.base.bridge.c getDialogLinkManager() {
        if (this.mDialogLinkManager != null) goto L6;
        this.mDialogLinkManager = com.yy.framework.bridge.b.c(this.mEnvironment.getActivity());
    L6:
        return this.mDialogLinkManager;
    }

    public m getEnvironment() {
        return this.mEnvironment;
    }

    public void handleMessage(Message r1) {
    }

    public Object handleMessageSync(Message r1) {
        return null;
    }

    public int hashCode() {
        if (this.mHashCode != 0) goto L6;
        this.mHashCode = super.hashCode();
    L6:
        return this.mHashCode;
    }

    public ArrayList<Integer> messages() {
        return this.mMessages;
    }

    public void notify(y r1) {
    }

    protected void onCreate(m r1) {
    }

    @Override // com.yy.framework.core.ui.g0
    public void onDrag(int r1) {
    }

    @Override // com.yy.framework.core.ui.g0
    public View onGetViewBehind(View r2) {
        if ((r2 instanceof AbstractWindow) == true) goto L5;
        return null;
    L5:
        return this.mWindowMgr.h((AbstractWindow) r2);
    }

    protected Object onMessage(int r1, Message r2, boolean r3) {
        if (r3 == true) goto L4;
        handleMessage(r2);
        return null;
    L4:
        return handleMessageSync(r2);
    }

    protected void onNotification(int r1, Message r2) {
    }

    @Override // com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
    }

    protected boolean onWindowBackKeyEvent() {
        return false;
    }

    @Override // com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
    }

    @Override // com.yy.framework.core.ui.g0
    public void onWindowExitEvent(boolean r2) {
        this.mWindowMgr.o(r2);
    }

    @Override // com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r1) {
    }

    @Override // com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r3, KeyEvent r4) {
        if (r3 == 4) goto L5;
    L11:
        return false;
    L5:
        if (r4.getAction() != 1) goto L11;
        if (AbstractWindow.isHaveKeyDownEvent() == true) goto L9;
        return true;
    L9:
        if (onWindowBackKeyEvent() == true) goto L14;
        onWindowExitEvent(true);
        return true;
    L14:
        return true;
    }

    @Override // com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r1) {
    }

    public void registerMessage(int r4) {
        if (this.mMessages != null) goto L5;
        this.mMessages = new ArrayList();
    L5:
        this.mMessages.add(Integer.valueOf(r4));
        if (com.yy.base.a.b == false) goto L8;
        com.yy.base.a.b("AbstractController", "class = " + getClass() + "  Abs = " + this, new Object[0]);
    L8:
        v.r().u(r4, this);
    }

    public void sendMessage(Message r2, long r3) {
        v.r().w(r2, r3);
    }

    public boolean sendMessage(int r2) {
        v.r().a(r2);
        return true;
    }

    public boolean sendMessage(int r2, int r3, int r4) {
        v.r().c(r2, r3, r4);
        return true;
    }

    public boolean sendMessage(int r2, int r3, int r4, Object r5) {
        v.r().d(r2, r3, r4, r5);
        return true;
    }

    public boolean sendMessage(Message r2) {
        v.r().v(r2);
        return true;
    }

    public Object sendMessageSync(int r2) {
        return v.r().i(r2);
    }

    public Object sendMessageSync(int r2, int r3, int r4) {
        return v.r().k(r2, r3, r4);
    }

    public Object sendMessageSync(int r2, Object r3) {
        return v.r().m(r2, r3);
    }

    public Object sendMessageSync(Message r2) {
        return v.r().n(r2);
    }

    public void setEnvironment(m r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.mEnvironment = r2;
        this.mContext = r2.getContext();
        this.mDeviceMgr = r2.n0();
        this.mWindowMgr = r2.k2();
    }

    public void unregisterFromMsgDispatcher() {
        ArrayList<Integer> r0 = this.mMessages;
        if (r0 == null) goto L11;
        Iterator<Integer> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        int r2 = r1.next().intValue();
        v.r().y(r2, this);
        goto L6
    L8:
        this.mMessages.clear();
        this.mMessages = null;
        return;
    }
}
