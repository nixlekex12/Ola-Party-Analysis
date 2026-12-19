package com.yy.hiyo.game.service.bean;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private String extendFrom;
    private boolean isSurfaceViewMediaOverlay;
    private boolean isSurfaceViewOnTop;
    private boolean isTrans;
    private boolean isUseTextureView;
    private int mEngineExitType;
    private int mEngineProcessType;
    protected ConcurrentHashMap<String, Object> mExtendData;
    public GameContextDef$JoinFrom mFrom;

    public a(GameContextDef$JoinFrom r2) {
        this.mFrom = GameContextDef$JoinFrom.FROM_DEFAULT;
        this.extendFrom = "";
        this.mEngineProcessType = 1;
        this.mExtendData = new ConcurrentHashMap();
        if (r2 == null) goto L6;
        this.mFrom = r2;
        return;
    }

    public synchronized void addAllExtendValue(Map<String, Object> r2) {
        monitor-enter(this);
        if (r2 != null) goto L11;
    L9:
        monitor-exit(this);
        return;
    L11:
        this.mExtendData.putAll(r2);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void addAllKV(Map<String, String> r2) {
        monitor-enter(this);
        if (r2 != null) goto L11;
    L9:
        monitor-exit(this);
        return;
    L11:
        this.mExtendData.putAll(r2);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void addExtendValue(String r2, Object r3) {
        monitor-enter(this);
        if (r2 == null) goto L15;
        if (r3 == null) goto L15;
    L12:
        th = move-exception;
        throw th;
    L7:
        if (this.mExtendData != null) goto L9;
        this.mExtendData = new ConcurrentHashMap();     // Catch: Throwable -> L12
    L9:
        this.mExtendData.put(r2, r3);     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L15:
        monitor-exit(this);
    }

    public int getEngineProcessType() {
        return this.mEngineProcessType;
    }

    public HashMap<String, Object> getExtendData() {
        return new HashMap(this.mExtendData);
    }

    public String getExtendFrom() {
        return this.extendFrom;
    }

    public synchronized Object getExtendValue(String r2, Object r3) {
        monitor-enter(this);
        ConcurrentHashMap<String, Object> r0 = this.mExtendData;     // Catch: Throwable -> L12
        if (r0 != null) goto L7;
        monitor-exit(this);
        return r3;
    L7:
        Object r4 = r0.get(r2);     // Catch: Throwable -> L12
        monitor-exit(this);
        if (r4 == null) goto L11;
        return r4;
    L11:
        return r3;
    L12:
        th = move-exception;
        throw th;
    }

    public GameContextDef$JoinFrom getFrom() {
        return this.mFrom;
    }

    public boolean isSurfaceViewMediaOverlay() {
        return this.isSurfaceViewMediaOverlay;
    }

    public boolean isSurfaceViewOnTop() {
        return this.isSurfaceViewOnTop;
    }

    public boolean isTrans() {
        return this.isTrans;
    }

    public boolean isUseTextureView() {
        return this.isUseTextureView;
    }

    public void setEngineExitType(int r1) {
        this.mEngineExitType = r1;
    }

    public void setEngineProcessType(int r1) {
        this.mEngineProcessType = r1;
    }

    public void setExtendData(ConcurrentHashMap<String, Object> r1) {
        this.mExtendData = r1;
    }

    public void setExtendFrom(String r1) {
        this.extendFrom = r1;
    }

    public void setTrans(boolean r1) {
        this.isTrans = r1;
    }

    public void setUseTextureView(boolean r1) {
        this.isUseTextureView = r1;
    }

    public void setZOrderMediaOverlay(boolean r1) {
        this.isSurfaceViewMediaOverlay = r1;
        this.isSurfaceViewOnTop = false;
    }

    public void setZOrderOnTop(boolean r1) {
        this.isSurfaceViewOnTop = r1;
        this.isSurfaceViewMediaOverlay = false;
    }
}
