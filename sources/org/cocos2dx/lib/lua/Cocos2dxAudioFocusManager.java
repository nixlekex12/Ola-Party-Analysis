package org.cocos2dx.lib.lua;

import android.content.Context;
import android.media.AudioManager;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxAudioFocusManager {
    private static AudioManager.OnAudioFocusChangeListener sAfChangeListener;

    public static class AudioFocusChangeListener implements AudioManager.OnAudioFocusChangeListener {
        private AudioFocusChangeListener() {
        }

        public /* synthetic */ AudioFocusChangeListener(AnonymousClass1 r1) {
            this();
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int r3) {
            Log.d("AudioFocusManager", "onAudioFocusChange: " + r3 + ", thread: " + Thread.currentThread().getName());
            if (r3 != (-1)) goto L7;
            Log.d("AudioFocusManager", "Pause music by AUDIOFOCUS_LOSS");
            Runnable r4 = new AnonymousClass1(this);
        L5:
            Cocos2dxHelper.runOnGLThread(r4);
            return;
        L7:
            if (r3 != (-2)) goto L10;
            Log.d("AudioFocusManager", "Pause music by AUDIOFOCUS_LOSS_TRANSILENT");
            r4 = new AnonymousClass2(this);
            goto L5
        L10:
            if (r3 != (-3)) goto L13;
            Log.d("AudioFocusManager", "Lower the volume, keep playing by AUDIOFOCUS_LOSS_TRANSILENT_CAN_DUCK");
            r4 = new AnonymousClass3(this);
            goto L5
        L13:
            if (r3 != 1) goto L16;
            Log.d("AudioFocusManager", "Resume music by AUDIOFOCUS_GAIN");
            r4 = new AnonymousClass4(this);
            goto L5
        }
    }

    public Cocos2dxAudioFocusManager() {
    }

    public static native void nativeOnAudioFocusChange(int r0);

    public static boolean registerAudioFocusListener(Context r6) {
        if (r6 != null) goto L16;
        return false;
    L16:
        AudioManager r7 = (AudioManager) r6.getSystemService("audio");     // Catch: Exception -> L12
        if (sAfChangeListener != null) goto L8;
        sAfChangeListener = new AudioFocusChangeListener(null);     // Catch: Exception -> L12
    L8:
        int r2 = !AudioHelper.autoSwitchExternalAppMusic ? 1 : 0;     // Catch: Exception -> L12
        if (r7.requestAudioFocus(sAfChangeListener, 3, r2) != 1) goto L14;
        Log.d("AudioFocusManager", "requestAudioFocus succeed");     // Catch: Exception -> L12
        return true;
    L14:
        Log.e("AudioFocusManager", "requestAudioFocus failed!");
        return false;
    L12:
        e = move-exception;
        e.printStackTrace();
        goto L14
    }

    public static void unregisterAudioFocusListener(Context r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (sAfChangeListener != null) goto L23;
    L20:
        Cocos2dxHelper.runOnGLThread(new AnonymousClass1());
        return;
    L23:
    L15:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L13
    L17:
        sAfChangeListener = null;
    L13:
        th = move-exception;
        sAfChangeListener = null;
        throw th;
    L9:
        if (((AudioManager) r3.getSystemService("audio")).abandonAudioFocus(sAfChangeListener) != 1) goto L11;
        Log.d("AudioFocusManager", "abandonAudioFocus succeed!");     // Catch: Throwable -> L13 Exception -> L15
    L22:
    L11:
        Log.e("AudioFocusManager", "abandonAudioFocus failed!");     // Catch: Throwable -> L13 Exception -> L15
        goto L22
    }
}
