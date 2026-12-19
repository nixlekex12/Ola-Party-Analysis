package org.cocos2dx.lib.lua.common;

import org.cocos2dx.lib.common.gl.EGLContextFactory;
import org.cocos2dx.lib.common.gl.EGLWindowSurfaceFactory;
import org.cocos2dx.lib.common.gl.GLWrapper;
import org.cocos2dx.lib.common.gl.IEglConfigChooser;
import org.cocos2dx.lib.common.gl.IEglProvider;
import org.cocos2dx.lib.common.gl.SimpleEGLConfigChooser;

/* JADX INFO: loaded from: classes12.dex */
public class DefaultEglProvider implements IEglProvider {
    private IEglConfigChooser mEGLConfigChooser;
    private final DefaultWindowSurfaceFactory mEGLWindowSurfaceFactory;
    private int mEglContextClientVersion;
    private final DefaultEglContextFactory mEglContextFactory;
    private GLWrapper mGLWrapper;
    private boolean mPreserveEGLContextOnPause;

    public DefaultEglProvider() {
        this.mEglContextFactory = new DefaultEglContextFactory();
        this.mEGLWindowSurfaceFactory = new DefaultWindowSurfaceFactory();
        this.mEglContextClientVersion = 2;
    }

    @Override // org.cocos2dx.lib.common.gl.IEglProvider
    public IEglConfigChooser getEglConfigChooser() {
        if (this.mEGLConfigChooser != null) goto L6;
        this.mEGLConfigChooser = new SimpleEGLConfigChooser(true);
    L6:
        return this.mEGLConfigChooser;
    }

    @Override // org.cocos2dx.lib.common.gl.IEglProvider
    public int getEglContextClientVersion() {
        return this.mEglContextClientVersion;
    }

    @Override // org.cocos2dx.lib.common.gl.IEglProvider
    public EGLContextFactory getEglContextFactory() {
        return this.mEglContextFactory;
    }

    @Override // org.cocos2dx.lib.common.gl.IEglProvider
    public EGLWindowSurfaceFactory getEglWindowSurfaceFactory() {
        return this.mEGLWindowSurfaceFactory;
    }

    @Override // org.cocos2dx.lib.common.gl.IEglProvider
    public GLWrapper getEglWrapper() {
        return this.mGLWrapper;
    }

    @Override // org.cocos2dx.lib.common.gl.IEglProvider
    public boolean getPreserveEGLContextOnPause() {
        return this.mPreserveEGLContextOnPause;
    }

    @Override // org.cocos2dx.lib.common.gl.IEglProvider
    public void setEGLContextClientVersion(int r2) {
        this.mEglContextClientVersion = r2;
        this.mEglContextFactory.setEGLContextClientVersion(r2);
    }

    @Override // org.cocos2dx.lib.common.gl.IEglProvider
    public void setEglConfigChooser(IEglConfigChooser r1) {
        this.mEGLConfigChooser = r1;
    }

    public void setGLWrapper(GLWrapper r1) {
        this.mGLWrapper = r1;
    }

    public void setPreserveEGLContextOnPause(boolean r1) {
        this.mPreserveEGLContextOnPause = r1;
    }
}
