package org.cocos2dx.lib.lua;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxMusic {
    private MediaPlayer mBackgroundMediaPlayer;
    private final Context mContext;
    private String mCurrentPath;
    private boolean mIsAudioFocus;
    private boolean mIsLoop;
    private float mLeftVolume;
    private boolean mManualPaused;
    private boolean mPaused;
    private float mRightVolume;

    static {
    }

    public Cocos2dxMusic(Context r2) {
        this.mIsLoop = false;
        this.mManualPaused = false;
        this.mIsAudioFocus = true;
        this.mContext = r2;
        initData();
    }

    private MediaPlayer createMediaPlayer(String r8) {
        MediaPlayer r6 = new MediaPlayer();
    L14:
        e = move-exception;
        Log.e("Cocos2dxMusic", "error: " + e.getMessage(), e);
        return null;
    L4:
        if (r8.startsWith("@pack") == false) goto L9;
        int[] r0 = new int[2];     // Catch: Exception -> L14
        String r9 = Cocos2dxHelper.nativeGetLZ4FileOffsetAndLength(r8, r0);     // Catch: Exception -> L14
        if (TextUtils.isEmpty(r9) == true) goto L12;
        ParcelFileDescriptor r10 = ParcelFileDescriptor.open(new File(r9), 268435456);     // Catch: Exception -> L14
        r6.setDataSource(r10.getFileDescriptor(), r0[0], r0[1]);     // Catch: Exception -> L14
        r10.close();     // Catch: Exception -> L14
    L12:
        r6.prepare();     // Catch: Exception -> L14
        r6.setVolume(this.mLeftVolume, this.mRightVolume);     // Catch: Exception -> L14
        return r6;
    L9:
        if (r8.startsWith("/") == false) goto L11;
        FileInputStream r1 = new FileInputStream(r8);     // Catch: Exception -> L14
        r6.setDataSource(r1.getFD());     // Catch: Exception -> L14
        r1.close();     // Catch: Exception -> L14
        goto L12
    L11:
        AssetFileDescriptor r11 = this.mContext.getAssets().openFd(r8);     // Catch: Exception -> L14
        r6.setDataSource(r11.getFileDescriptor(), r11.getStartOffset(), r11.getLength());     // Catch: Exception -> L14
        goto L12
    }

    private void initData() {
        this.mLeftVolume = 0.5f;
        this.mRightVolume = 0.5f;
        this.mBackgroundMediaPlayer = null;
        this.mPaused = false;
        this.mCurrentPath = null;
    }

    public void end() {
        MediaPlayer r0 = this.mBackgroundMediaPlayer;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        initData();
    }

    public float getBackgroundVolume() {
        if (this.mBackgroundMediaPlayer != null) goto L5;
        return 0.0f;
    L5:
        return (this.mLeftVolume + this.mRightVolume) / 2.0f;
    }

    public boolean isBackgroundMusicPlaying() {
        MediaPlayer r1 = this.mBackgroundMediaPlayer;     // Catch: IllegalStateException -> L8
        if (r1 == null) goto L12;
        return r1.isPlaying();
    L12:
        return false;
    L8:
        Log.e("Cocos2dxMusic", "isBackgroundMusicPlaying, IllegalStateException was triggered!");
        return false;
    }

    public void onEnterBackground() {
        MediaPlayer r0 = this.mBackgroundMediaPlayer;     // Catch: IllegalStateException -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isPlaying() == false) goto L13;
        this.mBackgroundMediaPlayer.pause();     // Catch: IllegalStateException -> L8
        this.mPaused = true;     // Catch: IllegalStateException -> L8
        return;
    L13:
        return;
    L8:
        Log.e("Cocos2dxMusic", "onEnterBackground, IllegalStateException was triggered!");
    }

    public void onEnterForeground() {
    L10:
        Log.e("Cocos2dxMusic", "onEnterForeground, IllegalStateException was triggered!");
        return;
    L3:
        if (this.mManualPaused == true) goto L14;
        MediaPlayer r0 = this.mBackgroundMediaPlayer;     // Catch: IllegalStateException -> L10
        if (r0 != null) goto L7;
        return;
    L7:
        if (this.mPaused == false) goto L16;
        r0.start();     // Catch: IllegalStateException -> L10
        this.mPaused = false;     // Catch: IllegalStateException -> L10
        return;
    L16:
        return;
    }

    public void pauseBackgroundMusic() {
        MediaPlayer r0 = this.mBackgroundMediaPlayer;     // Catch: IllegalStateException -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isPlaying() == false) goto L13;
        this.mBackgroundMediaPlayer.pause();     // Catch: IllegalStateException -> L8
        this.mPaused = true;     // Catch: IllegalStateException -> L8
        this.mManualPaused = true;     // Catch: IllegalStateException -> L8
        return;
    L13:
        return;
    L8:
        Log.e("Cocos2dxMusic", "pauseBackgroundMusic, IllegalStateException was triggered!");
    }

    public void playBackgroundMusic(String r4, boolean r5) {
        String r0 = this.mCurrentPath;
        if (r0 != null) goto L6;
    L4:
        this.mBackgroundMediaPlayer = createMediaPlayer(r4);
        this.mCurrentPath = r4;
    L10:
        MediaPlayer r6 = this.mBackgroundMediaPlayer;
        if (r6 != null) goto L25;
        String r7 = "playBackgroundMusic: background media player is null";
    L13:
        Log.e("Cocos2dxMusic", r7);
        return;
    L25:
    L23:
        r7 = "playBackgroundMusic: error state";
        goto L13
    L15:
        if (this.mPaused == false) goto L19;
        r6.seekTo(0);     // Catch: Exception -> L23
    L17:
        this.mBackgroundMediaPlayer.start();     // Catch: Exception -> L23
    L21:
        this.mBackgroundMediaPlayer.setLooping(r5);     // Catch: Exception -> L23
        this.mPaused = false;     // Catch: Exception -> L23
        this.mIsLoop = r5;     // Catch: Exception -> L23
        return;
    L19:
        if (r6.isPlaying() == false) goto L17;
        this.mBackgroundMediaPlayer.seekTo(0);     // Catch: Exception -> L23
        goto L21
    L6:
        if (r0.equals(r4) == true) goto L10;
        MediaPlayer r1 = this.mBackgroundMediaPlayer;
        if (r1 == null) goto L4;
        r1.release();
        goto L4
    }

    public void preloadBackgroundMusic(String r2) {
        String r0 = this.mCurrentPath;
        if (r0 != null) goto L5;
    L6:
        MediaPlayer r1 = this.mBackgroundMediaPlayer;
        if (r1 == null) goto L9;
        r1.release();
    L9:
        this.mBackgroundMediaPlayer = createMediaPlayer(r2);
        this.mCurrentPath = r2;
        return;
    L5:
        if (r0.equals(r2) == false) goto L6;
    }

    public void resumeBackgroundMusic() {
        MediaPlayer r0 = this.mBackgroundMediaPlayer;     // Catch: IllegalStateException -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mPaused == false) goto L13;
        r0.start();     // Catch: IllegalStateException -> L8
        this.mPaused = false;     // Catch: IllegalStateException -> L8
        this.mManualPaused = false;     // Catch: IllegalStateException -> L8
        return;
    L13:
        return;
    L8:
        Log.e("Cocos2dxMusic", "resumeBackgroundMusic, IllegalStateException was triggered!");
    }

    public void rewindBackgroundMusic() {
        if (this.mBackgroundMediaPlayer == null) goto L6;
        playBackgroundMusic(this.mCurrentPath, this.mIsLoop);
        return;
    }

    public void setAudioFocus(boolean r4) {
        this.mIsAudioFocus = r4;
        MediaPlayer r0 = this.mBackgroundMediaPlayer;
        if (r0 == null) goto L12;
        float r1 = 0.0f;
        if (r4 == false) goto L7;
        float r2 = this.mLeftVolume;
    L8:
        if (r4 == false) goto L10;
        r1 = this.mRightVolume;
    L10:
        r0.setVolume(r2, r1);
        return;
    L7:
        r2 = 0.0f;
        goto L8
    }

    public void setBackgroundVolume(float r3) {
        if (r3 >= 0.0f) goto L6;
        r3 = 0.0f;
    L6:
        if (r3 <= 1.0f) goto L8;
        r3 = 1.0f;
    L8:
        this.mRightVolume = r3;
        this.mLeftVolume = r3;
        MediaPlayer r0 = this.mBackgroundMediaPlayer;
        if (r0 != null) goto L11;
        return;
    L11:
        if (this.mIsAudioFocus == false) goto L15;
        r0.setVolume(r3, r3);
        return;
    }

    public void stopBackgroundMusic() {
        MediaPlayer r0 = this.mBackgroundMediaPlayer;
        if (r0 == null) goto L6;
        r0.release();
        this.mBackgroundMediaPlayer = createMediaPlayer(this.mCurrentPath);
        this.mPaused = false;
        return;
    }

    public boolean willPlayBackgroundMusic() {
        return !((AudioManager) this.mContext.getSystemService("audio")).isMusicActive();
    }
}
