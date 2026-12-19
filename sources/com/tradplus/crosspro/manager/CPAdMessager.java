package com.tradplus.crosspro.manager;

import com.tradplus.crosspro.network.base.CPError;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CPAdMessager {
    public static final String TAG = "CPAdMessager";
    private Map<String, OnEventListener> mEventMap;

    public interface OnEventListener extends Serializable {
        void onClick();

        void onClose();

        void onReward();

        void onShow();

        void onVideoPlayEnd();

        void onVideoPlayStart();

        void onVideoShowFailed(CPError r1);
    }

    static /* synthetic */ class a {
    }

    private static class b {
        private static final CPAdMessager a = null;

        static {
            a = new CPAdMessager(null);
        }

        static /* synthetic */ CPAdMessager a() {
            return a;
        }
    }

    static {
    }

    private CPAdMessager() {
        this.mEventMap = new HashMap(2);
    }

    /* synthetic */ CPAdMessager(a r1) {
        this();
    }

    public static CPAdMessager getInstance() {
        return b.a();
    }

    public OnEventListener getListener(String r2) {
        return this.mEventMap.get(r2);
    }

    public void setListener(String r2, OnEventListener r3) {
        this.mEventMap.put(r2, r3);
    }

    public void unRegister(String r2) {
        this.mEventMap.remove(r2);
    }
}
