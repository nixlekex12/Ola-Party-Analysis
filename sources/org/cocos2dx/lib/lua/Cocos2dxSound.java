package org.cocos2dx.lib.lua;

import android.content.Context;
import android.media.SoundPool;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxSound {
    private final Context mContext;
    private boolean mIsAudioFocus;
    private float mLeftVolume;
    private final Object mLockPathStreamIDsMap;
    private OnLoadCompletedListener mOnLoadCompletedListener;
    private final HashMap<String, Integer> mPathSoundIDMap;
    private final HashMap<String, ArrayList<Integer>> mPathStreamIDsMap;
    private ConcurrentHashMap<Integer, SoundInfoForLoadedCompleted> mPlayWhenLoadedEffects;
    private float mRightVolume;
    private SoundPool mSoundPool;

    public class OnLoadCompletedListener implements SoundPool.OnLoadCompleteListener {
        public final /* synthetic */ Cocos2dxSound this$0;

        public OnLoadCompletedListener(Cocos2dxSound r1) {
            this.this$0 = r1;
        }

        @Override // android.media.SoundPool.OnLoadCompleteListener
        public void onLoadComplete(SoundPool r8, int r9, int r10) {
            if (r10 != 0) goto L13;
            SoundInfoForLoadedCompleted r11 = (SoundInfoForLoadedCompleted) Cocos2dxSound.access$000(this.this$0).get(Integer.valueOf(r9));
            if (r11 == null) goto L16;
            r11.effectID = Cocos2dxSound.access$100(this.this$0, r11.path, r9, r11.isLoop, r11.pitch, r11.pan, r11.gain);
            monitor-enter(r11);
            r11.notifyAll();     // Catch: Throwable -> L10
            monitor-exit(r11);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        L16:
            return;
        }
    }

    public class SoundInfoForLoadedCompleted {
        public int effectID;
        public float gain;
        public boolean isLoop;
        public float pan;
        public String path;
        public float pitch;
        public final /* synthetic */ Cocos2dxSound this$0;

        public SoundInfoForLoadedCompleted(Cocos2dxSound r1, String r2, boolean r3, float r4, float r5, float r6) {
            this.this$0 = r1;
            this.path = r2;
            this.isLoop = r3;
            this.pitch = r4;
            this.pan = r5;
            this.gain = r6;
            this.effectID = -1;
        }
    }

    public Cocos2dxSound(Context r2) {
        this.mIsAudioFocus = true;
        this.mPathStreamIDsMap = new HashMap();
        this.mLockPathStreamIDsMap = new Object();
        this.mPathSoundIDMap = new HashMap();
        this.mPlayWhenLoadedEffects = new ConcurrentHashMap();
        this.mOnLoadCompletedListener = new OnLoadCompletedListener(this);
        this.mContext = r2;
        initData();
    }

    public static /* synthetic */ ConcurrentHashMap access$000(Cocos2dxSound r0) {
        return r0.mPlayWhenLoadedEffects;
    }

    public static /* synthetic */ int access$100(Cocos2dxSound r0, String r1, int r2, boolean r3, float r4, float r5, float r6) {
        return r0.doPlayEffect(r1, r2, r3, r4, r5, r6);
    }

    private float clamp(float r1, float r2, float r3) {
        return Math.max(r2, Math.min(r1, r3));
    }

    private int createSoundIDFromAsset(String r11) {
    L14:
        e = move-exception;
        Log.e("Cocos2dxSound", "error: " + e.getMessage(), e);
    L16:
        int r1 = -1;
    L17:
        if (r1 != 0) goto L20;
        return -1;
    L20:
        return r1;
    L4:
        if (r11.startsWith("@pack") == false) goto L9;
        int[] r2 = new int[2];     // Catch: Exception -> L14
        String r12 = Cocos2dxHelper.nativeGetLZ4FileOffsetAndLength(r11, r2);     // Catch: Exception -> L14
        if (TextUtils.isEmpty(r12) == true) goto L16;
        ParcelFileDescriptor r13 = ParcelFileDescriptor.open(new File(r12), 268435456);     // Catch: Exception -> L14
        r1 = this.mSoundPool.load(r13.getFileDescriptor(), r2[0], r2[1], 0);     // Catch: Exception -> L14
        r13.close();     // Catch: Exception -> L14
        goto L17
    L9:
        if (r11.startsWith("/") == false) goto L12;
        int r14 = this.mSoundPool.load(r11, 0);     // Catch: Exception -> L14
    L11:
        r1 = r14;
        goto L17
    L12:
        r14 = this.mSoundPool.load(this.mContext.getAssets().openFd(r11), 0);     // Catch: Exception -> L14
        goto L11
    }

    private synchronized int doPlayEffect(String r17, int r18, boolean r19, float r20, float r21, float r22) {
        monitor-enter(this);
        float r3 = (this.mLeftVolume * r22) * (1.0f - clamp(r21, 0.0f, 1.0f));     // Catch: Throwable -> L20
        float r6 = (this.mRightVolume * r22) * (1.0f - clamp(-r21, 0.0f, 1.0f));     // Catch: Throwable -> L20
        float r15 = clamp(r20 * 1.0f, 0.5f, 2.0f);     // Catch: Throwable -> L20
        SoundPool r9 = this.mSoundPool;     // Catch: Throwable -> L20
        float r11 = clamp(r3, 0.0f, 1.0f);     // Catch: Throwable -> L20
        float r12 = clamp(r6, 0.0f, 1.0f);     // Catch: Throwable -> L20
        if (r19 == false) goto L7;
        int r14 = -1;
    L8:
        int r2 = r9.play(r18, r11, r12, 1, r14, r15);     // Catch: Throwable -> L20
        Object r4 = this.mLockPathStreamIDsMap;     // Catch: Throwable -> L20
        monitor-enter(r4);     // Catch: Throwable -> L20
        ArrayList<Integer> r5 = this.mPathStreamIDsMap.get(r17);     // Catch: Throwable -> L17
        if (r5 != null) goto L13;
        r5 = new ArrayList();     // Catch: Throwable -> L17
        this.mPathStreamIDsMap.put(r17, r5);     // Catch: Throwable -> L17
    L13:
        r5.add(Integer.valueOf(r2));     // Catch: Throwable -> L17
        monitor-exit(r4);     // Catch: Throwable -> L17
        monitor-exit(this);
        return r2;
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L7:
        r14 = 0;
    L20:
        th = move-exception;
        throw th;
    }

    private void initData() {
        if (AndroidHelper.getDeviceModel().contains("GT-I9100") == false) goto L5;
        SoundPool r0 = new SoundPool(3, 3, 5);
    L6:
        this.mSoundPool = r0;
        this.mSoundPool.setOnLoadCompleteListener(new OnLoadCompletedListener(this));
        this.mLeftVolume = 0.5f;
        this.mRightVolume = 0.5f;
        return;
    L5:
        r0 = new SoundPool(5, 3, 5);
        goto L6
    }

    private void setEffectsVolumeInternal(float r6, float r7) {
        Object r0 = this.mLockPathStreamIDsMap;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.mPathStreamIDsMap.isEmpty() == true) goto L13;
        Iterator<Map.Entry<String, ArrayList<Integer>>> r1 = this.mPathStreamIDsMap.entrySet().iterator();     // Catch: Throwable -> L15
    L8:
        if (r1.hasNext() == false) goto L13;
        Iterator<Integer> r2 = r1.next().getValue().iterator();     // Catch: Throwable -> L15
    L11:
        if (r2.hasNext() == false) goto L8;
        int r3 = r2.next().intValue();     // Catch: Throwable -> L15
        this.mSoundPool.setVolume(r3, r6, r7);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
    }

    public void end() {
        this.mSoundPool.setOnLoadCompleteListener(null);
        this.mOnLoadCompletedListener = null;
        this.mSoundPool.release();
        Object r0 = this.mLockPathStreamIDsMap;
        monitor-enter(r0);
        this.mPathStreamIDsMap.clear();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.mPathSoundIDMap.clear();
        this.mPlayWhenLoadedEffects.clear();
        this.mLeftVolume = 0.5f;
        this.mRightVolume = 0.5f;
        initData();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public float getEffectsVolume() {
        return (this.mLeftVolume + this.mRightVolume) / 2.0f;
    }

    public void onEnterBackground() {
        this.mSoundPool.autoPause();
    }

    public void onEnterForeground() {
        this.mSoundPool.autoResume();
    }

    public void pauseAllEffects() {
        Object r0 = this.mLockPathStreamIDsMap;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.mPathStreamIDsMap.isEmpty() == true) goto L13;
        Iterator<Map.Entry<String, ArrayList<Integer>>> r1 = this.mPathStreamIDsMap.entrySet().iterator();     // Catch: Throwable -> L15
    L8:
        if (r1.hasNext() == false) goto L13;
        Iterator<Integer> r2 = r1.next().getValue().iterator();     // Catch: Throwable -> L15
    L11:
        if (r2.hasNext() == false) goto L8;
        int r3 = r2.next().intValue();     // Catch: Throwable -> L15
        this.mSoundPool.pause(r3);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
    }

    public void pauseEffect(int r2) {
        this.mSoundPool.pause(r2);
    }

    public int playEffect(String r11, boolean r12, float r13, float r14, float r15) {
        Integer r0 = this.mPathSoundIDMap.get(r11);
        if (r0 != null) goto L25;
        Integer r1 = Integer.valueOf(preloadEffect(r11));
        if (r1.intValue() != (-1)) goto L8;
        return -1;
    L8:
        SoundInfoForLoadedCompleted r2 = new SoundInfoForLoadedCompleted(this, r11, r12, r13, r14, r15);
        this.mPlayWhenLoadedEffects.putIfAbsent(r1, r2);
        monitor-enter(r2);
        r2.wait(500);     // Catch: Throwable -> L13 Exception -> L15
    L17:
        monitor-exit(r2);     // Catch: Throwable -> L13
        int r16 = r2.effectID;
        this.mPlayWhenLoadedEffects.remove(r1);
        return r16;
    L13:
        th = move-exception;
        throw th;
    L15:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L13
        goto L17
    L25:
        return doPlayEffect(r11, r0.intValue(), r12, r13, r14, r15);
    }

    public int preloadEffect(String r4) {
        Integer r0 = this.mPathSoundIDMap.get(r4);
        if (r0 != null) goto L8;
        r0 = Integer.valueOf(createSoundIDFromAsset(r4));
        if (r0.intValue() == (-1)) goto L8;
        this.mPathSoundIDMap.put(r4, r0);
    L8:
        return r0.intValue();
    }

    public void resumeAllEffects() {
        Object r0 = this.mLockPathStreamIDsMap;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.mPathStreamIDsMap.isEmpty() == true) goto L13;
        Iterator<Map.Entry<String, ArrayList<Integer>>> r1 = this.mPathStreamIDsMap.entrySet().iterator();     // Catch: Throwable -> L15
    L8:
        if (r1.hasNext() == false) goto L13;
        Iterator<Integer> r2 = r1.next().getValue().iterator();     // Catch: Throwable -> L15
    L11:
        if (r2.hasNext() == false) goto L8;
        int r3 = r2.next().intValue();     // Catch: Throwable -> L15
        this.mSoundPool.resume(r3);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
    }

    public void resumeEffect(int r2) {
        this.mSoundPool.resume(r2);
    }

    public void setAudioFocus(boolean r3) {
        this.mIsAudioFocus = r3;
        float r0 = 0.0f;
        if (r3 == false) goto L5;
        float r1 = this.mLeftVolume;
    L6:
        if (r3 == false) goto L8;
        r0 = this.mRightVolume;
    L8:
        setEffectsVolumeInternal(r1, r0);
        return;
    L5:
        r1 = 0.0f;
        goto L6
    }

    public void setEffectsVolume(float r3) {
        if (r3 >= 0.0f) goto L6;
        r3 = 0.0f;
    L6:
        if (r3 <= 1.0f) goto L8;
        r3 = 1.0f;
    L8:
        this.mRightVolume = r3;
        this.mLeftVolume = r3;
        if (this.mIsAudioFocus == true) goto L11;
        return;
    L11:
        setEffectsVolumeInternal(r3, r3);
    }

    public void stopAllEffects() {
        Object r0 = this.mLockPathStreamIDsMap;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mPathStreamIDsMap.isEmpty() == true) goto L13;
        Iterator<Map.Entry<String, ArrayList<Integer>>> r1 = this.mPathStreamIDsMap.entrySet().iterator();     // Catch: Throwable -> L16
    L8:
        if (r1.hasNext() == false) goto L13;
        Iterator<Integer> r2 = r1.next().getValue().iterator();     // Catch: Throwable -> L16
    L11:
        if (r2.hasNext() == false) goto L8;
        int r3 = r2.next().intValue();     // Catch: Throwable -> L16
        this.mSoundPool.stop(r3);     // Catch: Throwable -> L16
    L13:
        this.mPathStreamIDsMap.clear();     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
    }

    public void stopEffect(int r6) {
        this.mSoundPool.stop(r6);
        Object r0 = this.mLockPathStreamIDsMap;
        monitor-enter(r0);
        Iterator<String> r1 = this.mPathStreamIDsMap.keySet().iterator();     // Catch: Throwable -> L12
    L6:
        if (r1.hasNext() == false) goto L10;
        String r2 = r1.next();     // Catch: Throwable -> L12
        if (this.mPathStreamIDsMap.get(r2).contains(Integer.valueOf(r6)) == false) goto L6;
        this.mPathStreamIDsMap.get(r2).remove(this.mPathStreamIDsMap.get(r2).indexOf(Integer.valueOf(r6)));     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void unloadEffect(String r5) {
        Object r0 = this.mLockPathStreamIDsMap;
        monitor-enter(r0);
        ArrayList<Integer> r1 = this.mPathStreamIDsMap.get(r5);     // Catch: Throwable -> L16
        if (r1 == null) goto L10;
        Iterator<Integer> r2 = r1.iterator();     // Catch: Throwable -> L16
    L8:
        if (r2.hasNext() == false) goto L10;
        Integer r3 = r2.next();     // Catch: Throwable -> L16
        this.mSoundPool.stop(r3.intValue());     // Catch: Throwable -> L16
    L10:
        this.mPathStreamIDsMap.remove(r5);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        Integer r4 = this.mPathSoundIDMap.get(r5);
        if (r4 == null) goto L22;
        this.mSoundPool.unload(r4.intValue());
        this.mPathSoundIDMap.remove(r5);
        return;
    L22:
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
