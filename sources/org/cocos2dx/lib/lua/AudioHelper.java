package org.cocos2dx.lib.lua;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class AudioHelper {
    private static final String[] GET_PROPERTY_BLACK_LIST_BRAND = null;
    public static boolean autoSwitchExternalAppMusic = true;
    private static boolean isAudioDeviceInfoSet = false;
    public static Cocos2dxMusic sCocos2dMusic = null;
    public static Cocos2dxSound sCocos2dSound = null;
    public static boolean willPlayBackgroundMusicFlag = true;

    static {
        GET_PROPERTY_BLACK_LIST_BRAND = new String[]{"asus", "samsung", "htc"};
    }

    public AudioHelper() {
    }

    private static boolean canGetDeviceAudioPorperty() {
        boolean r0 = isInIgnoreBandList();
        int r1 = Build.VERSION.SDK_INT;
        if (r0 == false) goto L5;
        int r2 = 21;
    L6:
        if (r1 < r2) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == true) goto L11;
        Log.d("AudioHelper", "Can Not getDeviceAudioPorperty: Android version is lower than 17 or in blacklist, backListBrand=" + r0 + " sdkVersion=" + r1);
    L11:
        return r3;
    L8:
        r3 = false;
        goto L9
    L5:
        r2 = 17;
        goto L6
    }

    public static void cleanAudio() {
        end();
        sCocos2dMusic = null;
        sCocos2dSound = null;
    }

    public static void end() {
        Cocos2dxMusic r0 = sCocos2dMusic;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        Cocos2dxSound r1 = sCocos2dSound;
        if (r1 == null) goto L9;
        r1.end();
        return;
    }

    public static float getBackgroundMusicVolume() {
        return getMusic().getBackgroundVolume();
    }

    public static int getDeviceAudioProperty(Activity r3, String r4, int r5) {
        if (r3 != null) goto L4;
        return r5;
    L4:
        AudioManager r6 = (AudioManager) r3.getSystemService("audio");
        if (r6 != null) goto L7;
        return r5;
    L7:
        String r7 = (String) Cocos2dxReflectionHelper.invokeInstanceMethod(r6, "getProperty", new Class[]{String.class}, new Object[]{Cocos2dxReflectionHelper.getConstantValue(AudioManager.class, r4)});
        return Integer.parseInt(r7);
    L10:
        e = move-exception;
        Log.e("AudioHelper", "getDeviceAudioProperty parseInt failed strResult=" + r7, e);
        return r5;
    }

    public static float getEffectsVolume() {
        return getSound().getEffectsVolume();
    }

    public static Cocos2dxMusic getMusic() {
        Cocos2dxMusic r0 = sCocos2dMusic;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Activity r1 = Cocos2dxHelper.getActivity();
        if (r1 != null) goto L9;
        return null;
    L9:
        Cocos2dxMusic r2 = new Cocos2dxMusic(r1);
        sCocos2dMusic = r2;
        return r2;
    }

    public static Cocos2dxSound getSound() {
        Cocos2dxSound r0 = sCocos2dSound;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Activity r1 = Cocos2dxHelper.getActivity();
        if (r1 != null) goto L9;
        return null;
    L9:
        Cocos2dxSound r2 = new Cocos2dxSound(r1);
        sCocos2dSound = r2;
        return r2;
    }

    public static int getSuggestBufferFrame(Activity r2) {
        return getDeviceAudioProperty(r2, "PROPERTY_OUTPUT_FRAMES_PER_BUFFER", 192);
    }

    public static int getSuggestSampleRate(Activity r2) {
        return getDeviceAudioProperty(r2, "PROPERTY_OUTPUT_SAMPLE_RATE", 44100);
    }

    public static void init(Activity r0, boolean r1) {
        initAudioDeviceInfo(r0);
        initAudio(r0, r1);
    }

    public static void initAudio(Context r1, boolean r2) {
        sCocos2dMusic = new Cocos2dxMusic(r1);
        autoSwitchExternalAppMusic = r2;
        Log.d("AudioHelper", "initAudio autoSwitchExternalAppMusic=" + r2);
        if (r2 == false) goto L6;
        willPlayBackgroundMusicFlag = willPlayBackgroundMusic();
        Log.d("AudioHelper", "initAudio willPlayBackgroundMusicFlag=" + willPlayBackgroundMusicFlag);
        return;
    }

    public static void initAudioDeviceInfo(Activity r4) {
        if (isAudioDeviceInfoSet == false) goto L5;
        return;
    L5:
        boolean r0 = isSupportLowLatency(r4);
        int r1 = 44100;
        int r2 = 192;
        if (canGetDeviceAudioPorperty() == false) goto L8;
        r1 = getSuggestSampleRate(r4);
        r2 = getSuggestBufferFrame(r4);
    L8:
        Log.d("AudioHelper", "sampleRate: " + r1 + ", framesPerBuffer: " + r2);
        Cocos2dxHelper.nativeSetAudioDeviceInfo(r0, r1, r2);
        isAudioDeviceInfoSet = true;
    }

    public static boolean isBackgroundMusicPlaying() {
        return getMusic().isBackgroundMusicPlaying();
    }

    private static boolean isInIgnoreBandList() {
        String r0 = Build.BRAND.toLowerCase();
        String[] r1 = GET_PROPERTY_BLACK_LIST_BRAND;
        int r2 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L9;
        if (r0.contains(r1[r4]) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static boolean isSupportLowLatency(Activity r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        PackageManager r3 = r2.getPackageManager();
        if (r3 != null) goto L8;
        return false;
    L8:
        boolean r4 = r3.hasSystemFeature("android.hardware.audio.low_latency");
        Log.d("AudioHelper", "isSupportLowLatency:" + r4);
        return r4;
    }

    public static void onEnterBackground() {
        Cocos2dxSound r0 = sCocos2dSound;
        if (r0 == null) goto L5;
        r0.onEnterBackground();
    L5:
        Cocos2dxMusic r1 = sCocos2dMusic;
        if (r1 == null) goto L9;
        r1.onEnterBackground();
        return;
    }

    public static void onEnterForeground() {
        Cocos2dxSound r0 = sCocos2dSound;
        if (r0 == null) goto L5;
        r0.onEnterForeground();
    L5:
        Cocos2dxMusic r1 = sCocos2dMusic;
        if (r1 == null) goto L9;
        r1.onEnterForeground();
        return;
    }

    public static void pauseAllEffects() {
        getSound().pauseAllEffects();
    }

    public static void pauseBackgroundMusic() {
        getMusic().pauseBackgroundMusic();
    }

    public static void pauseEffect(int r1) {
        getSound().pauseEffect(r1);
    }

    public static void playBackgroundMusic(String r1, boolean r2) {
        getMusic().playBackgroundMusic(r1, r2);
    }

    public static int playEffect(String r6, boolean r7, float r8, float r9, float r10) {
        return getSound().playEffect(r6, r7, r8, r9, r10);
    }

    public static void preloadBackgroundMusic(String r1) {
        getMusic().preloadBackgroundMusic(r1);
    }

    public static void preloadEffect(String r1) {
        getSound().preloadEffect(r1);
    }

    public static void resumeAllEffects() {
        getSound().resumeAllEffects();
    }

    public static void resumeBackgroundMusic() {
        getMusic().resumeBackgroundMusic();
    }

    public static void resumeEffect(int r1) {
        getSound().resumeEffect(r1);
    }

    public static void rewindBackgroundMusic() {
        getMusic().rewindBackgroundMusic();
    }

    public static void setAudioFocus(boolean r1) {
        getMusic().setAudioFocus(r1);
        getSound().setAudioFocus(r1);
    }

    public static void setBackgroundMusicVolume(float r1) {
        getMusic().setBackgroundVolume(r1);
    }

    public static void setEffectsVolume(float r1) {
        getSound().setEffectsVolume(r1);
    }

    public static void stopAllEffects() {
        getSound().stopAllEffects();
    }

    public static void stopBackgroundMusic() {
        getMusic().stopBackgroundMusic();
    }

    public static void stopEffect(int r1) {
        getSound().stopEffect(r1);
    }

    public static void unloadEffect(String r1) {
        getSound().unloadEffect(r1);
    }

    public static boolean willPlayBackgroundMusic() {
        return getMusic().willPlayBackgroundMusic();
    }
}
