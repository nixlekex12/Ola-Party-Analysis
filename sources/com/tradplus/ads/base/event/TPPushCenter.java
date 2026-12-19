package com.tradplus.ads.base.event;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.event.timer.TPEventTimer;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;
import com.tradplus.ads.pushcenter.event.request.EventShowEndRequest;
import com.tradplus.ads.pushcenter.event.request.SimplifyEvent;
import com.tradplus.ads.pushcenter.http.PushCenterHttpUtils;
import com.tradplus.ads.pushcenter.reqeust.BaseRequest;
import com.yy.base.taskexecutor.hook.g;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class TPPushCenter {
    private static volatile TPPushCenter instance;
    private boolean enableEvent;
    private ExecutorService executorService;
    private boolean isSimplify;
    private int maxEventNum;
    private ArrayList<Integer> unused_eids;

    private TPPushCenter() {
        this.enableEvent = true;
        this.maxEventNum = 100;
        this.isSimplify = false;
        this.executorService = new g(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), "\u200bcom.tradplus.ads.base.event.TPPushCenter", "com.tradplus.ads.base.event.TPPushCenter#<init>");
    }

    static /* synthetic */ int access$000(TPPushCenter r0) {
        return r0.maxEventNum;
    }

    private boolean filterEvRequest(Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if ((r5 instanceof BaseRequest) == false) goto L9;
        String r6 = ((BaseRequest) r5).getEid();
    L13:
        if (TextUtils.isEmpty(r6) == false) goto L16;
        return true;
    L16:
        if (this.unused_eids != null) goto L18;
        return true;
    L18:
        int r1 = 0;
    L20:
        if (r1 >= this.unused_eids.size()) goto L28;
        Integer r3 = this.unused_eids.get(r1);
        if (r3 == null) goto L27;
        if (TextUtils.equals(r3.toString(), r6) == false) goto L27;
        LogUtil.ownShow("filter ev = " + r6);
        return false;
    L27:
        r1 = r1 + 1;
        goto L20
    L28:
        return true;
    L9:
        if ((r5 instanceof SimplifyEvent) == false) goto L11;
        r6 = ((SimplifyEvent) r5).getEid();
        goto L13
    L11:
        r6 = "";
        goto L13
    }

    public static TPPushCenter getInstance() {
        if (instance != null) goto L15;
        monitor-enter(TPPushCenter.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new TPPushCenter();     // Catch: Throwable -> L11
    L9:
        monitor-exit(TPPushCenter.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public void init(Context r1) {
        PushCenterHttpUtils.init(r1);
        TPEventTimer.getInstance().init();
    }

    public boolean isEnable() {
        return this.enableEvent;
    }

    public boolean isSimplify() {
        return this.isSimplify;
    }

    public void pushAdxEvent() {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass12(this));
    }

    public void pushAdxEvent(final Object r3) {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass10(this, r3));
    }

    public void pushCrossEvent() {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass11(this));
    }

    public void pushCrossEvent(final EventBaseRequest r3) {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass8(this, r3));
    }

    public void pushEvent() {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass14(this));
    }

    public void pushEvent(final SimplifyEvent r3) {
        if (isEnable() == true) goto L5;
        return;
    L5:
        if (this.isSimplify == false) goto L10;
        this.executorService.execute(new AnonymousClass7(this, r3));
        return;
    }

    public void pushEvent(final BaseRequest r3) {
        if (isEnable() == true) goto L5;
        return;
    L5:
        if (this.isSimplify == true) goto L10;
        this.executorService.execute(new AnonymousClass6(this, r3));
        return;
    }

    public void pushSimplifyEvent() {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass15(this));
    }

    public boolean pushTest() {
        pushEvent();
        pushSimplifyEvent();
        pushCrossEvent();
        pushAdxEvent();
        pushTrackToServer();
        return this.enableEvent;
    }

    public void pushTrackEvent(final String r3, final EventShowEndRequest r4) {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass9(this, r4, r3));
    }

    public void pushTrackToServer() {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass13(this));
    }

    public void saveAdxEvent(final Object r3) {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass5(this, r3));
    }

    public void saveCrossEvent(final EventBaseRequest r3) {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass3(this, r3));
    }

    public void saveEvent(final SimplifyEvent r3) {
        if (isEnable() == true) goto L5;
        return;
    L5:
        if (this.isSimplify == true) goto L7;
        return;
    L7:
        if (filterEvRequest(r3) == false) goto L13;
        this.executorService.execute(new AnonymousClass2(this, r3));
        return;
    }

    public void saveEvent(final BaseRequest r3) {
        if (isEnable() == true) goto L5;
        return;
    L5:
        if (this.isSimplify == false) goto L7;
        return;
    L7:
        if (filterEvRequest(r3) == false) goto L13;
        this.executorService.execute(new AnonymousClass1(this, r3));
        return;
    }

    public void saveTrackMessage(final String r3, final EventShowEndRequest r4) {
        if (isEnable() == true) goto L5;
        return;
    L5:
        this.executorService.execute(new AnonymousClass4(this, r4, r3));
    }

    public boolean sendGroupMeesageToServer() {
        if (isEnable() == false) goto L6;
        pushEvent();
        pushSimplifyEvent();
        pushCrossEvent();
        pushAdxEvent();
        pushTrackToServer();
    L6:
        return this.enableEvent;
    }

    public void setEnable(boolean r1) {
        this.enableEvent = r1;
    }

    public void setMaxMessageLength(int r2) {
        if (r2 >= 0) goto L4;
        this.enableEvent = false;
    L4:
        if (r2 != 0) goto L6;
        return;
    L6:
        if (r2 >= 5) goto L8;
        return;
    L8:
        if (r2 > 500) goto L14;
        this.maxEventNum = r2;
        return;
    }

    public void setSimplify(int r1) {
        if (r1 != 0) goto L4;
        boolean r2 = true;
    L5:
        this.isSimplify = r2;
        return;
    L4:
        r2 = false;
        goto L5
    }

    public void setTime(long r4) {
        if (r4 != 0) goto L5;
        return;
    L5:
        if (r4 >= 5000) goto L7;
        return;
    L7:
        if (r4 > 10000000) goto L13;
        TPEventTimer.getInstance().setTime(r4);
        return;
    }

    public void setUnusedEids(ArrayList<Integer> r1) {
        this.unused_eids = r1;
    }
}
