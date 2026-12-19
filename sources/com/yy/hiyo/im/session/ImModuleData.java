package com.yy.hiyo.im.session;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.im.SessionUnread;
import com.yy.appbase.kvomodule.BaseModuleData;
import com.yy.hiyo.im.session.base.interfaces.IChatSession;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ImModuleData extends BaseModuleData {
    public final com.yy.appbase.kvomodule.a<com.yy.hiyo.im.session.base.data.d> gameHistoryChatSessions;
    public final com.yy.appbase.kvomodule.a<List<ChatSession>> gamePublicChatSessions;
    public final SessionUnread mChatPanelUnRead;
    public final SessionUnread mExtUnRead;
    public final SessionUnread mGameHistorySessionUnread;
    public final SessionUnread mGamePublicSessionUnread;
    public final SessionUnread mNormalSessionUnread;
    private HashMap<androidx.lifecycle.u, androidx.lifecycle.u<List<ChatSession>>> mObserverHashMap;
    public final SessionUnread mStrangerSessionUnread;
    public final SessionUnread mTotalListUnRead;
    public final com.yy.appbase.kvomodule.a<List<ChatSession>> normalChatSessions;
    public final com.yy.appbase.kvomodule.a<List<ChatSession>> strangerChatSessions;

    class a implements androidx.lifecycle.u<List<ChatSession>> {
        final /* synthetic */ androidx.lifecycle.u a;
        final /* synthetic */ ImModuleData b;

        a(ImModuleData r1, androidx.lifecycle.u r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@Nullable List<ChatSession> r3) {
            if (this.a == null) goto L16;
            if (r3 != null) goto L6;
        L12:
            androidx.lifecycle.u r4 = this.a;
            ArrayList r0 = new ArrayList(0);
        L13:
            r4.onChanged(r0);
            return;
        L6:
            if (r3.size() <= 0) goto L12;
            r0 = new ArrayList(r3.size());
            Iterator<ChatSession> r5 = r3.iterator();
        L9:
            if (r5.hasNext() == false) goto L11;
            r0.add(r5.next());
            goto L9
        L11:
            r4 = this.a;
            goto L13
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<ChatSession> r1) {
            a(r1);
        }
    }

    public ImModuleData() {
        this.normalChatSessions = new com.yy.appbase.kvomodule.a();
        this.strangerChatSessions = new com.yy.appbase.kvomodule.a();
        this.gamePublicChatSessions = new com.yy.appbase.kvomodule.a();
        this.gameHistoryChatSessions = new com.yy.appbase.kvomodule.a();
        this.mNormalSessionUnread = new SessionUnread();
        this.mStrangerSessionUnread = new SessionUnread();
        this.mGameHistorySessionUnread = new SessionUnread();
        this.mGamePublicSessionUnread = new SessionUnread();
        this.mExtUnRead = new SessionUnread();
        this.mTotalListUnRead = new SessionUnread();
        this.mChatPanelUnRead = new SessionUnread();
    }

    public synchronized void observeNormalChatSessionsForever(@NonNull androidx.lifecycle.u<List<IChatSession>> r3) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.mObserverHashMap != null) goto L6;
        this.mObserverHashMap = new HashMap(2);     // Catch: Throwable -> L9
    L6:
        a r0 = new a(this, r3);     // Catch: Throwable -> L9
        this.mObserverHashMap.put(r3, r0);     // Catch: Throwable -> L9
        this.normalChatSessions.k(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    public synchronized void removeNormalChatSessionsObserver(@NonNull androidx.lifecycle.u<List<IChatSession>> r3) {
        monitor-enter(this);
        HashMap<androidx.lifecycle.u, androidx.lifecycle.u<List<ChatSession>>> r0 = this.mObserverHashMap;     // Catch: Throwable -> L10
        if (r0 != null) goto L6;
    L8:
        monitor-exit(this);
        return;
    L6:
        if (r0.size() <= 0) goto L8;
        this.normalChatSessions.o(this.mObserverHashMap.get(r3));     // Catch: Throwable -> L10
        this.mObserverHashMap.remove(r3);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.kvomodule.BaseModuleData
    public void resetData() {
        super.resetData();
        this.normalChatSessions.q(new ArrayList());
        this.strangerChatSessions.q(new ArrayList());
        this.gamePublicChatSessions.q(new ArrayList());
        this.gameHistoryChatSessions.q(null);
        this.mNormalSessionUnread.reset();
        this.mStrangerSessionUnread.reset();
        this.mGamePublicSessionUnread.reset();
        this.mGameHistorySessionUnread.reset();
        this.mExtUnRead.reset();
        this.mTotalListUnRead.reset();
        this.mChatPanelUnRead.reset();
        com.yy.base.featurelog.d.b("FTChannelNotice", "resetData", new Object[0]);
    }

    @Override // com.yy.appbase.kvomodule.BaseModuleData
    public void resetWhenLogout() {
        super.resetWhenLogout();
        resetData();
    }
}
