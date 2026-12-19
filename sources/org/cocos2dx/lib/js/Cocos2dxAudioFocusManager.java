package org.cocos2dx.lib.js;

import android.content.Context;
import android.media.AudioManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxAudioFocusManager {
    private static AudioManager.OnAudioFocusChangeListener sAfChangeListener;
    private static int sAudioFocusSubscribeCount;
    private static final List<Integer> sGameLauncherList = null;

    public static class AudioFocusChangeListener implements AudioManager.OnAudioFocusChangeListener {
        public AudioFocusChangeListener() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int r6) {
            Log.i("AudioFocusManager", "onAudioFocusChange: " + r6 + ", thread: " + Thread.currentThread().getName());
            boolean r0 = false;
            final int r2 = -1;
            if (r6 != (-1)) goto L6;
            Log.i("AudioFocusManager", "Pause music by AUDIOFOCUS_LOSS");
            r0 = true;
            r2 = 1;
        L13:
            if (r0 == false) goto L18;
            Log.i("AudioFocusManager", "nativeOnAudioFocusChange, gameLauncher count: " + Cocos2dxAudioFocusManager.access$000().size());
            Iterator r7 = Cocos2dxAudioFocusManager.access$000().iterator();
        L16:
            if (r7.hasNext() == false) goto L20;
            final Integer r1 = (Integer) r7.next();
            Cocos2dxHelper.runOnEngineLogic(r1.intValue(), new AnonymousClass1(this, r1, r2));
            goto L16
        L20:
            return;
        L18:
            return;
        L6:
            if (r6 != (-2)) goto L9;
            Log.i("AudioFocusManager", "Pause music by AUDIOFOCUS_LOSS_TRANSILENT");
            r0 = true;
            r2 = 2;
            goto L13
        L9:
            if (r6 != (-3)) goto L11;
            Log.i("AudioFocusManager", "Lower the volume, keep playing by AUDIOFOCUS_LOSS_TRANSILENT_CAN_DUCK");
            r0 = true;
            r2 = 3;
            goto L13
        L11:
            if (r6 != 1) goto L13;
            Log.i("AudioFocusManager", "Resume music by AUDIOFOCUS_GAIN");
            r0 = true;
            r2 = 0;
            goto L13
        }
    }

    static {
        sGameLauncherList = new CopyOnWriteArrayList();
        sAfChangeListener = null;
    }

    public Cocos2dxAudioFocusManager() {
    }

    public static /* synthetic */ List access$000() {
        return sGameLauncherList;
    }

    public static /* synthetic */ void access$100(int r0, int r1) {
        nativeOnAudioFocusChange(r0, r1);
    }

    private static native void nativeOnAudioFocusChange(int r0, int r1);

    public static void registerAudioFocusListener(int r4, Context r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (sAfChangeListener != null) goto L16;
        sAfChangeListener = new AudioFocusChangeListener();
    L13:
        e = move-exception;
        e.printStackTrace();
        sAfChangeListener = null;
        Log.e("AudioFocusManager", "requestAudioFocus failed, err: " + e.getMessage());
        return;
    L8:
        if (((AudioManager) r5.getSystemService("audio")).requestAudioFocus(sAfChangeListener, 3, 1) != 1) goto L19;
        Log.i("AudioFocusManager", "requestAudioFocus succeed");     // Catch: Exception -> L13
        List<Integer> r6 = sGameLauncherList;     // Catch: Exception -> L13
        if (r6.contains(Integer.valueOf(r4)) == true) goto L19;
        sAudioFocusSubscribeCount++;     // Catch: Exception -> L13
        r6.add(Integer.valueOf(r4));     // Catch: Exception -> L13
    L19:
        Log.i("AudioFocusManager", "registerAudioFocusListener: " + r4 + ", gameLauncher count: " + sGameLauncherList.size());
        return;
    L16:
        List<Integer> r7 = sGameLauncherList;
        if (r7.contains(Integer.valueOf(r4)) == true) goto L19;
        sAudioFocusSubscribeCount++;
        r7.add(Integer.valueOf(r4));
        Log.i("AudioFocusManager", "Audio focus has already been registered, count: " + sAudioFocusSubscribeCount);
        goto L19
    }

    public static void unregisterAudioFocusListener(final int r4, Context r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        List<Integer> r0 = sGameLauncherList;
        int r1 = r0.indexOf(Integer.valueOf(r4));
        if (r1 != (-1)) goto L8;
        Log.i("AudioFocusManager", "unregisterAudioFocusListener, gameLauncherID: " + r4 + " isn't found!");
        return;
    L8:
        r0.remove(r1);
        Log.i("AudioFocusManager", "unregisterAudioFocusListener: " + r4 + ", gameLauncher count: " + r0.size());
        int r2 = sAudioFocusSubscribeCount - 1;
        sAudioFocusSubscribeCount = r2;
        int r3 = Math.max(r2, 0);
        sAudioFocusSubscribeCount = r3;
        if (r3 == 0) goto L11;
    L25:
        Cocos2dxHelper.runOnEngineLogic(r4, new AnonymousClass1(r4));
        return;
    L11:
        if (sAfChangeListener == null) goto L25;
    L20:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L18
    L22:
        sAfChangeListener = null;
    L18:
        th = move-exception;
        sAfChangeListener = null;
        throw th;
    L14:
        if (((AudioManager) r5.getSystemService("audio")).abandonAudioFocus(sAfChangeListener) != 1) goto L16;
        Log.i("AudioFocusManager", "abandonAudioFocus succeed!");     // Catch: Throwable -> L18 Exception -> L20
    L27:
    L16:
        Log.e("AudioFocusManager", "abandonAudioFocus failed!");     // Catch: Throwable -> L18 Exception -> L20
        goto L27
    }
}
