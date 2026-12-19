package org.cocos2dx.lib.lua.data;

import android.text.TextUtils;
import com.yy.webgame.runtime.texture.TextureCompressedType;
import java.util.HashMap;
import java.util.Map;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class GameConfigs {
    private boolean mEnableAutoRestart;
    private boolean mExternalAppMusic;
    private int mFpsLimit;
    private String mGameName;
    private String mGamePath;
    private String mGameURL;
    private boolean mHorizontalScreen;
    private boolean mIsAsyncDestroySLObject;
    private boolean mIsFixFileHashConflict;
    private boolean mIsThreadInspectorEnabled;
    private boolean mIsWaitInWorkThread;
    private String mLanguage;
    private int mMinLogLevel;
    private String[] mPkgList;
    private String mSharedWritableDir;
    private Map<String, Object> mStartConfigCache;
    private TextureCompressedType mTextureCompressedType;
    private boolean mTransparentGLSurfaceView;
    private boolean mUseFixLuaWebSocket;

    public GameConfigs() {
        this.mGameName = null;
        this.mGamePath = null;
        this.mGameURL = null;
        this.mLanguage = null;
        this.mPkgList = null;
        this.mSharedWritableDir = null;
        this.mUseFixLuaWebSocket = false;
        this.mTransparentGLSurfaceView = false;
        this.mHorizontalScreen = false;
        this.mExternalAppMusic = true;
        this.mMinLogLevel = 0;
        this.mIsThreadInspectorEnabled = false;
        this.mIsAsyncDestroySLObject = true;
        this.mIsWaitInWorkThread = false;
        this.mFpsLimit = 60;
        this.mEnableAutoRestart = false;
        this.mTextureCompressedType = TextureCompressedType.DEFAULT;
        this.mIsFixFileHashConflict = false;
        this.mStartConfigCache = new HashMap();
    }

    public boolean getExternalAppMusic() {
        return this.mExternalAppMusic;
    }

    public int getFpsLimit() {
        return this.mFpsLimit;
    }

    public String getGameName() {
        return this.mGameName;
    }

    public String getGamePath() {
        return this.mGamePath;
    }

    public String getGameURL() {
        return this.mGameURL;
    }

    public String getLanguage() {
        return this.mLanguage;
    }

    public int getMinLogLevel() {
        return this.mMinLogLevel;
    }

    public String[] getPkgList() {
        return this.mPkgList;
    }

    public String getSharedWritableDir() {
        return this.mSharedWritableDir;
    }

    public Map<String, Object> getStartConfigCache() {
        return this.mStartConfigCache;
    }

    public TextureCompressedType getTextureCompressedType() {
        TextureCompressedType r0 = this.mTextureCompressedType;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return TextureCompressedType.DEFAULT;
    }

    public boolean isAsyncDestroySLObject() {
        return this.mIsAsyncDestroySLObject;
    }

    public boolean isEnableAutoRestart() {
        return this.mEnableAutoRestart;
    }

    public boolean isHorizontalScreen() {
        return this.mHorizontalScreen;
    }

    public boolean isIsFixFileHashConflict() {
        return this.mIsFixFileHashConflict;
    }

    public boolean isThreadInpectorEnabled() {
        return this.mIsThreadInspectorEnabled;
    }

    public boolean isTransparentGLSurfaceView() {
        return this.mTransparentGLSurfaceView;
    }

    public boolean isUseFixLuaWebSocket() {
        return this.mUseFixLuaWebSocket;
    }

    public boolean isWaitInWorkThread() {
        return this.mIsWaitInWorkThread;
    }

    public boolean parseInitConfig(Map<String, Object> r23) {
        String r2 = (String) r23.get("gameName");
        String r3 = (String) r23.get("gamePath");
        String r4 = (String) r23.get("gameUrl");
        String r5 = (String) r23.get("language");
        String r6 = (String) r23.get("sharedWritableDir");
        if (TextUtils.isEmpty(r2) == false) goto L8;
        String r1 = "StartGame setDataByConfig, gameName is null";
    L5:
        Log.e("EngineData", r1);
        return false;
    L8:
        if (TextUtils.isEmpty(r5) == false) goto L11;
        r1 = "StartGame setDataByConfig, language is null";
        goto L5
    L11:
        if (TextUtils.isEmpty(r6) == false) goto L13;
        r1 = "StartGame setDataByConfig, sharedWritableDir is null";
        goto L5
    L13:
        String[] r7 = null;
        Object r10 = r23.get("pkgList");
        if (r10 != null) goto L16;
    L18:
        Log.d("EngineData", "[Config] gameName: " + r2 + ", gamePath: " + r3 + ", gameUrl: " + r4 + ", language: " + r5 + " haredWritableDir:" + r6);
        Object r11 = r23.get("extAppMusic");
        if (r11 != null) goto L21;
    L23:
        boolean r12 = false;
    L24:
        Log.d("EngineData", "[Config] externalAppMusic=" + r12);
        Object r13 = r23.get("fixLuaWebSocket");
        if (r13 != null) goto L27;
    L29:
        boolean r14 = false;
    L30:
        Log.d("EngineData", "[Config] fixLuaWebSocket=" + r14);
        Object r15 = r23.get("transparentGLSurfaceView");
        if (r15 != null) goto L33;
    L35:
        boolean r16 = false;
    L36:
        Log.d("EngineData", "[Config] transparentGLSurfaceView=" + r16);
        Object r17 = r23.get("horizontalScreen");
        if (r17 != null) goto L39;
    L41:
        boolean r18 = false;
    L42:
        Log.d("EngineData", "[Config] horizontalScreen=" + r18);
        if (r17 == null) goto L45;
        int r8 = ((Integer) r23.get("logLevel")).intValue();
    L46:
        Log.d("EngineData", "[Config] logLevel=" + r8);
        Object r19 = r23.get("enableThreadInspector");
        if (r19 != null) goto L49;
    L51:
        boolean r110 = false;
    L52:
        StringBuilder r111 = new StringBuilder();
        int r112 = r8;
        r111.append("[Config] threadInspectorEnabled=");
        r111.append(r110);
        Log.d("EngineData", r111.toString());
        Object r9 = r23.get("asyncDestroySLObject");
        if (r9 != null) goto L55;
    L57:
        boolean r20 = true;
    L58:
        StringBuilder r113 = new StringBuilder();
        boolean r114 = r110;
        r113.append("[Config] isAsyncDestroySLObject=");
        r113.append(r20);
        Log.d("EngineData", r113.toString());
        Object r115 = r23.get("isWaitInWork");
        if ((r115 instanceof Boolean) == false) goto L61;
        boolean r116 = ((Boolean) r115).booleanValue();
    L62:
        StringBuilder r117 = new StringBuilder();
        boolean r118 = r20;
        r117.append("[Config] isWaitInWorkThread=");
        r117.append(r116);
        Log.d("EngineData", r117.toString());
        Object r21 = r23.get("auto_restart");
        if ((r21 instanceof Boolean) == false) goto L65;
        boolean r22 = ((Boolean) r21).booleanValue();
    L66:
        StringBuilder r119 = new StringBuilder();
        boolean r120 = r116;
        r119.append("[Config] enableAutoRestart=");
        r119.append(r22);
        Log.d("EngineData", r119.toString());
        Object r121 = r23.get("fpsLimit");
        if ((r121 instanceof Integer) == false) goto L69;
        int r122 = ((Integer) r121).intValue();
    L70:
        StringBuilder r123 = new StringBuilder();
        boolean r24 = r22;
        r123.append("[Config] fpsLimit=");
        r123.append(r122);
        Log.d("EngineData", r123.toString());
        TextureCompressedType r25 = TextureCompressedType.NONE;
        Object r124 = r23.get("textureCompressedType");
        if ((r124 instanceof TextureCompressedType) == false) goto L73;
        TextureCompressedType r26 = (TextureCompressedType) r124;
    L74:
        StringBuilder r125 = new StringBuilder();
        int r27 = r122;
        r125.append("[Config] textureCompressedType=");
        r125.append(r26);
        Log.d("EngineData", r125.toString());
        Object r126 = r23.get("fixFileHashConflict");
        if ((r126 instanceof Boolean) == false) goto L77;
        boolean r127 = ((Boolean) r126).booleanValue();
    L78:
        Log.d("EngineData", "[Config] isFixFileHashConflict=" + r127);
        setGameName(r2);
        setGamePath(r3);
        setGameURL(r4);
        setLanguage(r5);
        setPkgList(r7);
        setSharedWritableDir(r6);
        this.mUseFixLuaWebSocket = r14;
        this.mTransparentGLSurfaceView = r16;
        this.mHorizontalScreen = r18;
        this.mExternalAppMusic = r12;
        this.mMinLogLevel = r112;
        this.mIsThreadInspectorEnabled = r114;
        this.mIsAsyncDestroySLObject = r118;
        this.mIsWaitInWorkThread = r120;
        this.mFpsLimit = r27;
        this.mEnableAutoRestart = r24;
        this.mTextureCompressedType = r26;
        this.mIsFixFileHashConflict = r127;
        this.mStartConfigCache.putAll(r23);
        return true;
    L77:
        r127 = false;
        goto L78
    L73:
        r26 = r25;
        goto L74
    L69:
        r122 = 60;
        goto L70
    L65:
        r22 = false;
        goto L66
    L61:
        r116 = true;
        goto L62
    L55:
        if ((r9 instanceof Boolean) == false) goto L57;
        r20 = ((Boolean) r9).booleanValue();
        goto L58
    L49:
        if ((r19 instanceof Boolean) == false) goto L51;
        r110 = ((Boolean) r19).booleanValue();
        goto L52
    L45:
        r8 = 0;
        goto L46
    L39:
        if ((r17 instanceof Boolean) == false) goto L41;
        r18 = ((Boolean) r17).booleanValue();
        goto L42
    L33:
        if ((r15 instanceof Boolean) == false) goto L35;
        r16 = ((Boolean) r15).booleanValue();
        goto L36
    L27:
        if ((r13 instanceof Boolean) == false) goto L29;
        r14 = ((Boolean) r13).booleanValue();
        goto L30
    L21:
        if ((r11 instanceof Boolean) == false) goto L23;
        r12 = ((Boolean) r11).booleanValue();
        goto L24
    L16:
        if ((r10 instanceof String[]) == false) goto L18;
        r7 = (String[]) r10;
        goto L18
    }

    public boolean parseStartGameConfig(Map<String, Object> r4) {
        if (r4.containsKey("gamePath") == false) goto L6;
        setGamePath((String) r4.get("gamePath"));
    L6:
        if (r4.containsKey("pkgList") == false) goto L13;
        String[] r1 = null;
        Object r0 = r4.get("pkgList");
        if (r0 != null) goto L10;
    L12:
        setPkgList(r1);
        goto L13
    L10:
        if ((r0 instanceof String[]) == false) goto L12;
        r1 = (String[]) r0;
    L13:
        this.mStartConfigCache.putAll(r4);
        return true;
    }

    public void setGameName(String r1) {
        this.mGameName = r1;
    }

    public void setGamePath(String r1) {
        this.mGamePath = r1;
    }

    public void setGameURL(String r1) {
        this.mGameURL = r1;
    }

    public void setLanguage(String r1) {
        this.mLanguage = r1;
    }

    public void setPkgList(String[] r1) {
        this.mPkgList = r1;
    }

    public void setSharedWritableDir(String r1) {
        this.mSharedWritableDir = r1;
    }
}
